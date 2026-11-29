.class public Lcom/menhera/widget/MenheraBootReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p2

    const-string v0, "android.intent.action.BOOT_COMPLETED"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "android.intent.action.MY_PACKAGE_REPLACED"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    :cond_0
    invoke-static {p1}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->startTickAlarm(Landroid/content/Context;)V

    new-instance p2, Lcom/menhera/widget/WidgetPrefs;

    invoke-direct {p2, p1}, Lcom/menhera/widget/WidgetPrefs;-><init>(Landroid/content/Context;)V

    invoke-virtual {p2}, Lcom/menhera/widget/WidgetPrefs;->isCycleEnabled()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-static {p1}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->startCycleAlarm(Landroid/content/Context;)V

    :cond_1
    return-void
.end method
