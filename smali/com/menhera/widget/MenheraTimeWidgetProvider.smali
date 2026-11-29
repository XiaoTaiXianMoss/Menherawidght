.class public Lcom/menhera/widget/MenheraTimeWidgetProvider;
.super Lcom/menhera/widget/MenheraBaseWidgetProvider;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;-><init>()V

    return-void
.end method


# virtual methods
.method public getLayoutId()I
    .locals 1

    sget v0, Lcom/menhera/widget/R$layout;->widget_menhera_time:I

    return v0
.end method

.method public showTime()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
