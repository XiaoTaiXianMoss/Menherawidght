.class Lcom/menhera/widget/MenheraConfigActivity$1;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/menhera/widget/MenheraConfigActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/menhera/widget/MenheraConfigActivity;

.field final synthetic val$res:[I


# direct methods
.method public constructor <init>(Lcom/menhera/widget/MenheraConfigActivity;[I)V
    .locals 0

    iput-object p1, p0, Lcom/menhera/widget/MenheraConfigActivity$1;->this$0:Lcom/menhera/widget/MenheraConfigActivity;

    iput-object p2, p0, Lcom/menhera/widget/MenheraConfigActivity$1;->val$res:[I

    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    iget-object v0, p0, Lcom/menhera/widget/MenheraConfigActivity$1;->val$res:[I

    array-length v0, v0

    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/menhera/widget/MenheraConfigActivity$1;->val$res:[I

    aget p1, v0, p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 6

    check-cast p2, Landroid/widget/ImageView;

    # ---- 格子高度随窗口列宽自适应 ----
    # v0 = density
    iget-object v0, p0, Lcom/menhera/widget/MenheraConfigActivity$1;->this$0:Lcom/menhera/widget/MenheraConfigActivity;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    # v3 = 列宽 * 0.55（float px）
    check-cast p3, Landroid/widget/GridView;

    invoke-virtual {p3}, Landroid/widget/GridView;->getColumnWidth()I

    move-result v1

    int-to-float v1, v1

    const v2, 0x3f0ccccd    # 0.55f

    mul-float v3, v1, v2

    # v4 = 52dp（下限，保证点按面积）
    const/high16 v1, 0x42500000    # 52.0f

    mul-float v4, v0, v1

    # v5 = 96dp（上限，宽屏不过高）
    const/high16 v1, 0x42c00000    # 96.0f

    mul-float v5, v0, v1

    # 列宽未就绪(<=0) 或小于下限 → 用下限；超出上限 → 用上限
    const/4 v1, 0x0

    cmpl-float v1, v3, v1

    if-lez v1, :cond_min

    cmpg-float v1, v3, v4

    if-gez v1, :cond_maxchk

    :cond_min
    move v3, v4

    goto :cond_hok

    :cond_maxchk
    cmpl-float v1, v3, v5

    if-lez v1, :cond_hok

    move v3, v5

    :cond_hok
    float-to-int v3, v3

    # ---- 创建 / 复用 ----
    if-nez p2, :cond_0

    new-instance p2, Landroid/widget/ImageView;

    iget-object v1, p0, Lcom/menhera/widget/MenheraConfigActivity$1;->this$0:Lcom/menhera/widget/MenheraConfigActivity;

    invoke-direct {p2, v1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    new-instance v1, Landroid/widget/AbsListView$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {v1, v2, v3}, Landroid/widget/AbsListView$LayoutParams;-><init>(II)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    sget-object v1, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {p2, v1}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    const/16 v1, 0x6

    invoke-virtual {p2, v1, v1, v1, v1}, Landroid/view/View;->setPadding(IIII)V

    :cond_0
    # 复用格子：窗口宽度变化后同步刷新高度
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    iget v2, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    if-eq v2, v3, :cond_img

    iput v3, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    invoke-virtual {p2, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    :cond_img
    iget-object v1, p0, Lcom/menhera/widget/MenheraConfigActivity$1;->val$res:[I

    aget v1, v1, p1

    invoke-virtual {p2, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v1, p0, Lcom/menhera/widget/MenheraConfigActivity$1;->this$0:Lcom/menhera/widget/MenheraConfigActivity;

    invoke-static {v1}, Lcom/menhera/widget/MenheraConfigActivity;->access$000(Lcom/menhera/widget/MenheraConfigActivity;)I

    move-result v1

    if-ne p1, v1, :cond_1

    const v1, 0x7f020015

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p2, v1}, Landroid/view/View;->setBackgroundResource(I)V

    return-object p2
.end method
