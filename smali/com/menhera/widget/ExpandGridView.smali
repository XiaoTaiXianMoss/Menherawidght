.class public Lcom/menhera/widget/ExpandGridView;
.super Landroid/widget/GridView;
.source "ExpandGridView.java"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroid/widget/GridView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method


# virtual methods
.method protected onMeasure(II)V
    .locals 2

    # 展开为完整内容高度：MeasureSpec.makeMeasureSpec(Integer.MAX_VALUE >> 2, AT_MOST)
    const v0, 0x1fffffff

    sget v1, Landroid/view/View$MeasureSpec;->AT_MOST:I

    invoke-static {v0, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v0

    invoke-super {p0, p1, v0}, Landroid/widget/GridView;->onMeasure(II)V

    return-void
.end method
