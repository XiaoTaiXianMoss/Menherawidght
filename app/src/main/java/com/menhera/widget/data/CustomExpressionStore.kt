package com.menhera.widget.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Locale

/**
 * 自定义表情仓库:用户从相册选的图片,压缩后存 app 私有目录(filesDir/custom_emoji/)。
 *
 * - 文件名格式 "custom_<序号>.png",序号递增,保证切换顺序稳定;列表存 DataStore。
 * - 上传时统一缩放到 512×512 居中裁剪的 PNG:RemoteViews 的 bitmap 走 Binder 传输,
 *   必须控制体积(实测过大事务会 TransactionTooLargeException),512 足够桌面小组件清晰显示。
 * - 读取/写入全部在 Dispatchers.IO,不阻塞主线程;异常一律回退,不让小组件崩。
 */
class CustomExpressionStore(private val context: Context) {

    companion object {
        const val TARGET_SIZE = 512
        private const val DIR = "custom_emoji"
        private const val PREFIX = "custom_"
    }

    private val dir: File
        get() = File(context.filesDir, DIR).apply { if (!exists()) mkdirs() }

    private val repo = WidgetPreferencesRepository(context)

    /** 已上传的文件名(有序)。 */
    suspend fun list(): List<String> = withContext(Dispatchers.IO) {
        runCatching { repo.getCustomEmojis() }.getOrDefault(emptyList())
    }

    /** 返回文件绝对路径;文件不存在返回 null。 */
    suspend fun pathOf(name: String): String? = withContext(Dispatchers.IO) {
        val file = File(dir, name)
        if (file.exists()) file.absolutePath else null
    }

    /**
     * 从相册 URI 导入一张图片:居中裁剪为方形并缩放到 [TARGET_SIZE],存为 PNG。
     * 返回新文件名;失败返回 null。
     */
    suspend fun add(uri: Uri): String? = withContext(Dispatchers.IO) {
        runCatching {
            val bitmap = decodeSquare(uri, TARGET_SIZE) ?: return@withContext null
            val names = repo.getCustomEmojis().toMutableList()
            // 序号 = 现有最大序号 + 1,避免删除后重名
            val nextSeq = names.mapNotNull { it.removePrefix(PREFIX).substringBefore('.').toIntOrNull() }
                .maxOrNull()?.plus(1) ?: 0
            val name = String.format(Locale.US, "%s%03d.png", PREFIX, nextSeq)
            val file = File(dir, name)
            file.outputStream().use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
            }
            bitmap.recycle()
            names.add(name)
            repo.setCustomEmojis(names.toSet())
            name
        }.getOrDefault(null)
    }

    /** 删除一张:先删文件再更新列表。 */
    suspend fun remove(name: String) = withContext(Dispatchers.IO) {
        runCatching {
            File(dir, name).delete()
            val names = repo.getCustomEmojis().toMutableList().also { it.remove(name) }
            repo.setCustomEmojis(names.toSet())
        }
    }

    /** 删除全部(设置页"清空自定义表情"用)。 */
    suspend fun clear() = withContext(Dispatchers.IO) {
        runCatching {
            dir.listFiles()?.forEach { it.delete() }
            repo.setCustomEmojis(emptySet())
        }
    }

    /** 读取位图(供配置页网格预览与 RemoteViews 使用);失败返回 null。 */
    suspend fun loadBitmap(name: String): Bitmap? = withContext(Dispatchers.IO) {
        runCatching {
            val path = pathOf(name) ?: return@withContext null
            BitmapFactory.decodeFile(path, BitmapFactory.Options().apply { inSampleSize = 1 })
        }.getOrDefault(null)
    }

    /** 从 URI 解码并居中裁剪为 size×size 的位图,避免内存峰值过大。 */
    private fun decodeSquare(uri: Uri, size: Int): Bitmap? {
        val resolver = context.contentResolver
        // 先取尺寸,按较短边采样,避免直接解码超大原图
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, bounds) }
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null

        val minSide = minOf(bounds.outWidth, bounds.outHeight)
        var sample = 1
        while (minSide / sample / 2 >= size) sample *= 2
        val decodeOpts = BitmapFactory.Options().apply { inSampleSize = sample }
        val src = resolver.openInputStream(uri)?.use {
            BitmapFactory.decodeStream(it, null, decodeOpts)
        } ?: return null

        // 居中裁剪成正方形,再缩放到目标尺寸
        val side = minOf(src.width, src.height)
        val left = (src.width - side) / 2
        val top = (src.height - side) / 2
        val cropped = Bitmap.createBitmap(src, left, top, side, side)
        if (cropped !== src) src.recycle()
        val scaled = Bitmap.createScaledBitmap(cropped, size, size, true)
        if (scaled !== cropped) cropped.recycle()
        return scaled
    }
}
