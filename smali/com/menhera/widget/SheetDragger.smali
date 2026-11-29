.class public Lcom/menhera/widget/SheetDragger;
.super Ljava/lang/Object;
.source "SheetDragger.java"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field private lastY:F
.field private maxH:I
.field private minH:I
.field private final panel:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/menhera/widget/SheetDragger;->panel:Landroid/view/View;

    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 6

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    if-eqz v0, :cond_down

    const/4 v1, 0x2

    if-eq v0, v1, :cond_move

    # UP / CANCEL / 其他：结束手势
    const/4 v0, 0x1

    return v0

    :cond_down
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    move-result v0

    iput v0, p0, Lcom/menhera/widget/SheetDragger;->lastY:F

    # 首次触摸时锁定可调范围：min = 初始高度(45%)的 2/3 即 30%，max = 屏幕高度
    iget v0, p0, Lcom/menhera/widget/SheetDragger;->minH:I

    if-eqz v0, :cond_init

    const/4 v0, 0x1

    return v0

    :cond_init
    iget-object v0, p0, Lcom/menhera/widget/SheetDragger;->panel:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    if-lez v0, :fb_init

    goto :set_bounds

    :fb_init
    const/16 v0, 0x384

    :set_bounds
    const/4 v1, 0x2

    mul-int/2addr v0, v1

    const/4 v1, 0x3

    div-int/2addr v0, v1

    iput v0, p0, Lcom/menhera/widget/SheetDragger;->minH:I

    iget-object v0, p0, Lcom/menhera/widget/SheetDragger;->panel:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    iput v0, p0, Lcom/menhera/widget/SheetDragger;->maxH:I

    const/4 v0, 0x1

    return v0

    :cond_move
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    move-result v0

    # dy = lastY - y，上滑为正 → 面板变高
    iget v1, p0, Lcom/menhera/widget/SheetDragger;->lastY:F

    sub-float/2addr v1, v0

    iput v0, p0, Lcom/menhera/widget/SheetDragger;->lastY:F

    iget-object v0, p0, Lcom/menhera/widget/SheetDragger;->panel:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout$LayoutParams;

    # 基准高度：固定高度模式下用 height，weight 模式下用当前实测高度
    iget v2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    if-lez v2, :conv_base

    int-to-float v2, v2

    goto :calc_h

    :conv_base
    iget-object v2, p0, Lcom/menhera/widget/SheetDragger;->panel:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    move-result v2

    int-to-float v2, v2

    :calc_h
    add-float/2addr v2, v1

    float-to-int v2, v2

    # clamp 到 [minH, maxH]
    iget v3, p0, Lcom/menhera/widget/SheetDragger;->minH:I

    if-lt v2, v3, :fix_min

    iget v3, p0, Lcom/menhera/widget/SheetDragger;->maxH:I

    if-le v2, v3, :apply

    iget v2, p0, Lcom/menhera/widget/SheetDragger;->maxH:I

    goto :apply

    :fix_min
    iget v2, p0, Lcom/menhera/widget/SheetDragger;->minH:I

    :apply
    # 转为固定像素高度模式（weight 清零），并应用
    const/4 v3, 0x0

    iput v3, v0, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    iget-object v4, p0, Lcom/menhera/widget/SheetDragger;->panel:Landroid/view/View;

    invoke-virtual {v4, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 v0, 0x1

    return v0
.end method
