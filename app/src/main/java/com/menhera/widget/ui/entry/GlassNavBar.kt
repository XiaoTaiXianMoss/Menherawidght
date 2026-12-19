package com.menhera.widget.ui.entry

import android.content.Context
import android.content.res.Configuration
import android.graphics.RenderEffect as AndroidRenderEffect
import android.graphics.Shader
import android.os.Build
import android.os.PowerManager
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.menhera.widget.R
import kotlin.math.roundToInt

/** 入口页 4 个导航项(顺序即导航栏内顺序:主页 / 配置 / 设置 / 关于)。 */
enum class EntryTab(val label: String, val iconRes: Int) {
    Home("主页", R.drawable.ic_nav_home),
    Config("配置", R.drawable.ic_nav_config),
    Settings("设置", R.drawable.ic_nav_settings),
    About("关于", R.drawable.ic_nav_about)
}

/**
 * 液态玻璃栏可调节样式(设置页滑块/输入框/±1 调节,共用一套百分比)。
 *
 * 四个百分比均以「基准尺寸 × 百分比」换算:
 *  - lengthPct:长边(横栏=宽 2/3 屏,竖栏=高 240dp)
 *  - widthPct :短边(横栏=高 56dp,竖栏=宽 56dp)
 *  - heightPct:移动玻璃(指示器)高度占比
 *  - sizePct  :图标与文字大小
 * autoScale=true 时长边按屏比例缩放(尺寸随屏);false 用固定 dp 基准。
 */
data class NavBarStyle(
    val lengthPct: Int = 100,
    val widthPct: Int = 100,
    val heightPct: Int = 100,
    val sizePct: Int = 100,
    val alphaPct: Int = 100,      // 玻璃背景透明度:100=默认,越小越透
    val showLabel: Boolean = true,
    val autoScale: Boolean = true
) {
    companion object {
        val DEFAULT = NavBarStyle()
        const val MIN_PCT = 50
        const val MAX_PCT = 200
        const val MIN_ALPHA_PCT = 10    // 透明度下限(10% 近乎全透)
        const val MAX_ALPHA_PCT = 100   // 透明度上限(100% 为默认不透明度)
    }
}

/**
 * 背景录制器:由 MainActivity 持有。
 * - layer:整页滚动内容的 GraphicsLayer 录制(L1 玻璃的采样来源)
 * - tick:背景内容每帧重绘时自增;玻璃凭 tick 判断"内容是否变化"
 */
class GlassBackdrop(val layer: androidx.compose.ui.graphics.layer.GraphicsLayer) {
    var tick: Int = 0
    var cachedTick: Int = -1
    var cachedW: Int = -1
    var cachedH: Int = -1
    var cachedOx: Float = Float.NaN
    var cachedOy: Float = Float.NaN
}

/** 平板横屏判定:最小屏宽 ≥ 600dp 且当前为横屏。 */
@Composable
fun rememberTabletLandscape(): Boolean {
    val configuration = LocalConfiguration.current
    val landscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val tablet = configuration.smallestScreenWidthDp >= 600
    return landscape && tablet
}

// ---- 固定规格(不随设置变化的基准) ----
private val RailCorner = 24.dp
private const val IndicatorScale = 0.9f   // 移动玻璃整体缩小 10%

/** 按样式百分比计算出的各尺寸。 */
data class NavDims(
    val long: Dp,             // 长边:横栏宽 / 竖栏高
    val short: Dp,            // 短边:横栏高 / 竖栏宽
    val indicatorLong: Dp,    // 指示器沿长边尺寸
    val indicatorShort: Dp,   // 指示器沿短边尺寸
    val icon: Dp,             // 图标尺寸
    val text: TextUnit        // 文字大小
)

/** 依据样式与可用屏宽,计算横栏/竖栏的实际尺寸。预览与真实栏共用此计算。 */
fun navDims(style: NavBarStyle, vertical: Boolean, availableLong: Dp): NavDims {
    val lf = style.lengthPct / 100f
    val wf = style.widthPct / 100f
    val hf = style.heightPct / 100f
    val sf = style.sizePct / 100f
    return if (vertical) {
        // 竖栏:长边=高(基准 240dp),短边=宽(基准 56dp)
        val long = 240.dp * lf
        val short = 56.dp * wf
        NavDims(
            long = long,
            short = short,
            indicatorLong = (40.dp * hf) * IndicatorScale,
            indicatorShort = (short - 8.dp) * IndicatorScale,
            icon = 22.dp * sf,
            text = (11 * sf).sp
        )
    } else {
        // 横栏:长边=宽(autoScale 按可用宽 2/3,否则固定 240dp),短边=高(基准 56dp)
        val baseLong = if (style.autoScale) availableLong * (2f / 3f) else 240.dp
        val long = baseLong * lf
        val short = 56.dp * wf
        NavDims(
            long = long,
            short = short,
            indicatorLong = minOf(56.dp, long / 4) * hf * IndicatorScale,
            indicatorShort = 32.dp * hf * IndicatorScale,
            icon = 22.dp * sf,
            text = (11 * sf).sp
        )
    }
}

/**
 * 类小米汽车 App 液态玻璃悬浮导航栏,支持两种形态:
 * 横栏(手机/竖屏,默认)底部居中胶囊;竖栏(平板横屏,[vertical]=true)左上角竖向胶囊。
 * 尺寸全部由 [style] 百分比驱动;L1 玻璃按 1/4 分辨率采样,API<31/省电降 L0。
 */
@Composable
fun GlassNavBar(
    backdrop: GlassBackdrop,
    backdropOffset: Offset,
    dark: Boolean,
    selected: EntryTab,
    onSelect: (EntryTab) -> Unit,
    vertical: Boolean = false,
    style: NavBarStyle = NavBarStyle.DEFAULT,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val blurReady = remember(context) { blurCapable(context) }
    val glassLayer = rememberGraphicsLayer()
    val shape = if (vertical) RoundedCornerShape(RailCorner) else RoundedCornerShape(percent = 50)

    // 透明度系数:alphaPct 越小玻璃越通透;仅作用于玻璃背景与描边,内容保持清晰
    val af = style.alphaPct / 100f
    val containerTint =
        if (dark) Color.Black.copy(alpha = 0.18f * af) else Color.White.copy(alpha = 0.72f * af)
    val indicatorTint =
        if (dark) Color.White.copy(alpha = 0.10f) else Color.Black.copy(alpha = 0.08f)
    val strokeBrush = if (dark) {
        Brush.verticalGradient(
            listOf(Color.White.copy(alpha = 0.22f * af), Color.White.copy(alpha = 0.05f * af))
        )
    } else {
        Brush.verticalGradient(
            listOf(Color.White.copy(alpha = 0.35f * af), Color.White.copy(alpha = 0.05f * af))
        )
    }
    val contentTint = if (dark) Color(0xFFECECF1) else Color(0xFF1C1C22)

    BoxWithConstraints(
        modifier = modifier.drawBehind {
            // 阴影:横栏向下、竖栏向右偏移;黑 0.12 渐隐
            if (vertical) {
                val dx = 6.dp.toPx()
                drawRoundRect(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.12f),
                            Color.Black.copy(alpha = 0f)
                        ),
                        startX = dx,
                        endX = dx + size.width
                    ),
                    topLeft = Offset(dx, 0f),
                    size = size,
                    cornerRadius = CornerRadius(RailCorner.toPx())
                )
            } else {
                val dy = 6.dp.toPx()
                drawRoundRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.12f),
                            Color.Black.copy(alpha = 0f)
                        ),
                        startY = dy,
                        endY = dy + size.height
                    ),
                    topLeft = Offset(0f, dy),
                    size = size,
                    cornerRadius = CornerRadius(size.height / 2f)
                )
            }
        }
            .clip(shape)
            .drawBehind {
                // L1 玻璃:1/4 分辨率采样 → 模糊 → 回贴;内容未变复用缓存
                if (blurReady) {
                    val w = size.width.roundToInt().coerceAtLeast(1)
                    val h = size.height.roundToInt().coerceAtLeast(1)
                    val ox = backdropOffset.x
                    val oy = backdropOffset.y
                    val upToDate = backdrop.cachedTick == backdrop.tick &&
                        backdrop.cachedW == w && backdrop.cachedH == h &&
                        backdrop.cachedOx == ox && backdrop.cachedOy == oy
                    if (!upToDate) {
                        glassLayer.record(
                            this,
                            layoutDirection,
                            IntSize(maxOf(1, w / 4), maxOf(1, h / 4))
                        ) {
                            scale(0.25f, 0.25f, pivot = Offset.Zero) {
                                translate(-ox, -oy) {
                                    drawLayer(backdrop.layer)
                                }
                            }
                        }
                        glassLayer.renderEffect = AndroidRenderEffect
                            .createBlurEffect(10f, 10f, Shader.TileMode.CLAMP)
                            .asComposeRenderEffect()
                        backdrop.cachedTick = backdrop.tick
                        backdrop.cachedW = w
                        backdrop.cachedH = h
                        backdrop.cachedOx = ox
                        backdrop.cachedOy = oy
                    }
                    scale(4f, 4f, pivot = Offset.Zero) {
                        drawLayer(glassLayer)
                    }
                }
            }
            .background(containerTint, shape)
            .border(1.dp, strokeBrush, shape)
    ) {
        // 与宿主使用同一屏幕宽度基准,避免以容器宽度二次缩放长边
        val screenWidthDp = LocalConfiguration.current.screenWidthDp.dp
        val dims = navDims(style, vertical, screenWidthDp)

        if (vertical) {
            // 竖栏:尺寸由 dims 决定(宽=short,高=long)
            Box(modifier = Modifier.width(dims.short).height(dims.long)) {
                val cell = dims.long / 4
                val indH = minOf(dims.indicatorLong, cell)
                val indW = minOf(dims.indicatorShort, dims.short)
                val targetY = cell * selected.ordinal + (cell - indH) / 2
                val animY by animateDpAsState(
                    targetValue = targetY,
                    animationSpec = spring(dampingRatio = 0.7f, stiffness = 400f),
                    label = "railY"
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .offset(y = animY)
                        .size(width = indW, height = indH)
                        .background(indicatorTint, RoundedCornerShape(16.dp))
                )
                Column(modifier = Modifier.fillMaxSize()) {
                    EntryTab.entries.forEach { tab ->
                        NavButton(tab, selected, onSelect, contentTint, dims, style.showLabel,
                            Modifier.weight(1f).fillMaxWidth())
                    }
                }
            }
        } else {
            // 横栏:外层 BoxWithConstraints 尺寸由调用方按 dims 设置(见 GlassNavBarHost)
            val buttonWidth = maxWidth / 4
            val indicatorWidth = minOf(dims.indicatorLong, buttonWidth)
            val targetX = buttonWidth * selected.ordinal + (buttonWidth - indicatorWidth) / 2
            val animX by animateDpAsState(
                targetValue = targetX,
                animationSpec = spring(dampingRatio = 0.7f, stiffness = 400f),
                label = "navX"
            )
            val animW by animateDpAsState(
                targetValue = indicatorWidth,
                animationSpec = spring(dampingRatio = 0.7f, stiffness = 400f),
                label = "navW"
            )
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .offset(x = animX)
                    .size(width = animW, height = dims.indicatorShort)
                    .background(indicatorTint, RoundedCornerShape(16.dp * (dims.indicatorShort / 32.dp)))
            )
            Row(modifier = Modifier.fillMaxSize()) {
                EntryTab.entries.forEach { tab ->
                    NavButton(tab, selected, onSelect, contentTint, dims, style.showLabel,
                        Modifier.weight(1f).fillMaxHeight())
                }
            }
        }
    }
}

/**
 * 承载 GlassNavBar 并施加由样式计算出的容器尺寸。
 * 由 MainActivity 使用:保证 BoxWithConstraints 的 maxWidth 反映长边百分比。
 */
@Composable
fun GlassNavBarHost(
    backdrop: GlassBackdrop,
    backdropOffset: Offset,
    dark: Boolean,
    selected: EntryTab,
    onSelect: (EntryTab) -> Unit,
    vertical: Boolean,
    style: NavBarStyle,
    modifier: Modifier = Modifier
) {
    val screenWidthDp = LocalConfiguration.current.screenWidthDp.dp
    val dims = navDims(style, vertical, screenWidthDp)
    val sizeMod = if (vertical) {
        Modifier.width(dims.short).height(dims.long)
    } else {
        Modifier.width(dims.long).height(dims.short)
    }
    Box(modifier = modifier.then(sizeMod)) {
        GlassNavBar(backdrop, backdropOffset, dark, selected, onSelect, vertical, style, Modifier.fillMaxSize())
    }
}

/** 单个导航项:图标在上、文字在下,选中不透明、未选中 0.55 透明度。 */
@Composable
private fun NavButton(
    tab: EntryTab,
    selected: EntryTab,
    onSelect: (EntryTab) -> Unit,
    contentTint: Color,
    dims: NavDims,
    showLabel: Boolean,
    modifier: Modifier = Modifier
) {
    val isSelected = tab == selected
    val alpha = if (isSelected) 1f else 0.55f
    Column(
        modifier = modifier.clickable { onSelect(tab) },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(tab.iconRes),
            contentDescription = tab.label,
            modifier = Modifier.size(dims.icon),
            colorFilter = ColorFilter.tint(contentTint.copy(alpha = alpha))
        )
        if (showLabel) {
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = tab.label,
                fontSize = dims.text,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Visible,
                color = contentTint.copy(alpha = alpha)
            )
        }
    }
}

/** L1 是否可用:API 31+(RenderEffect 模糊)且当前非省电模式;否则降 L0。 */
private fun blurCapable(context: Context): Boolean {
    if (Build.VERSION.SDK_INT < 31) return false
    val pm = context.getSystemService(Context.POWER_SERVICE) as? PowerManager ?: return true
    return !pm.isPowerSaveMode
}

/**
 * 液态玻璃栏实时预览(设置页用):不采样背景、不交互,按同一套 [style] 计算尺寸绘制。
 * [vertical] 指定预览横栏还是竖栏;外层给固定容器,居中显示。
 */
@Composable
fun NavBarPreview(style: NavBarStyle, vertical: Boolean, dark: Boolean, modifier: Modifier = Modifier) {
    val dims = navDims(style, vertical, 260.dp)
    val shape = if (vertical) RoundedCornerShape(RailCorner) else RoundedCornerShape(percent = 50)
    val af = style.alphaPct / 100f
    val containerTint =
        if (dark) Color.Black.copy(alpha = 0.18f * af) else Color.White.copy(alpha = 0.72f * af)
    val indicatorTint =
        if (dark) Color.White.copy(alpha = 0.10f) else Color.Black.copy(alpha = 0.08f)
    val contentTint = if (dark) Color(0xFFECECF1) else Color(0xFF1C1C22)

    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Box(
            modifier = Modifier
                .then(if (vertical) Modifier.width(dims.short).height(dims.long)
                      else Modifier.width(dims.long).height(dims.short))
                .clip(shape)
                .background(containerTint, shape)
                .border(
                    1.dp,
                    if (dark) Color.White.copy(0.2f * af) else Color.White.copy(0.5f * af),
                    shape
                )
        ) {
            val selected = EntryTab.Home
            if (vertical) {
                val cell = dims.long / 4
                val indH = minOf(dims.indicatorLong, cell)
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .offset(y = (cell - indH) / 2)
                        .size(width = minOf(dims.indicatorShort, dims.short), height = indH)
                        .background(indicatorTint, RoundedCornerShape(16.dp))
                )
                Column(Modifier.fillMaxSize()) {
                    EntryTab.entries.forEach { tab ->
                        NavButton(tab, selected, {}, contentTint, dims, style.showLabel,
                            Modifier.weight(1f).fillMaxWidth())
                    }
                }
            } else {
                val bw = dims.long / 4
                val iw = minOf(dims.indicatorLong, bw)
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .offset(x = (bw - iw) / 2)
                        .size(width = iw, height = dims.indicatorShort)
                        .background(indicatorTint, RoundedCornerShape(16.dp))
                )
                Row(Modifier.fillMaxSize()) {
                    EntryTab.entries.forEach { tab ->
                        NavButton(tab, selected, {}, contentTint, dims, style.showLabel,
                            Modifier.weight(1f).fillMaxHeight())
                    }
                }
            }
        }
    }
}
