.class public abstract Lcom/menhera/widget/MenheraBaseWidgetProvider;
.super Landroid/appwidget/AppWidgetProvider;
.source "SourceFile"


# static fields
.field public static final ACTION_CYCLE:Ljava/lang/String; = "com.menhera.widget.CYCLE"

.field public static final ACTION_NEXT:Ljava/lang/String; = "com.menhera.widget.NEXT"

.field public static final ACTION_TICK:Ljava/lang/String; = "com.menhera.widget.TICK"

.field static final EXPRESSIONS:[I


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    const/16 v0, 0x1f

    new-array v0, v0, [I
    # 18 expressions total: 13 original + 5 new (express_14..18)

    const/4 v1, 0x0

    sget v2, Lcom/menhera/widget/R$drawable;->express_01:I

    aput v2, v0, v1

    const/4 v1, 0x1

    sget v2, Lcom/menhera/widget/R$drawable;->express_02:I

    aput v2, v0, v1

    const/4 v1, 0x2

    sget v2, Lcom/menhera/widget/R$drawable;->express_03:I

    aput v2, v0, v1

    const/4 v1, 0x3

    sget v2, Lcom/menhera/widget/R$drawable;->express_04:I

    aput v2, v0, v1

    const/4 v1, 0x4

    sget v2, Lcom/menhera/widget/R$drawable;->express_05:I

    aput v2, v0, v1

    const/4 v1, 0x5

    sget v2, Lcom/menhera/widget/R$drawable;->express_06:I

    aput v2, v0, v1

    const/4 v1, 0x6

    sget v2, Lcom/menhera/widget/R$drawable;->express_07:I

    aput v2, v0, v1

    const/4 v1, 0x7

    sget v2, Lcom/menhera/widget/R$drawable;->express_08:I

    aput v2, v0, v1

    const/16 v1, 0x8

    sget v2, Lcom/menhera/widget/R$drawable;->express_09:I

    aput v2, v0, v1

    const/16 v1, 0x9

    sget v2, Lcom/menhera/widget/R$drawable;->express_10:I

    aput v2, v0, v1

    const/16 v1, 0xa

    sget v2, Lcom/menhera/widget/R$drawable;->express_11:I

    aput v2, v0, v1

    const/16 v1, 0xb

    sget v2, Lcom/menhera/widget/R$drawable;->express_12:I

    aput v2, v0, v1

    const/16 v1, 0xc

    sget v2, Lcom/menhera/widget/R$drawable;->express_13:I

    aput v2, v0, v1

    const/16 v1, 0xd

    sget v2, Lcom/menhera/widget/R$drawable;->express_14:I

    aput v2, v0, v1

    const/16 v1, 0xe

    sget v2, Lcom/menhera/widget/R$drawable;->express_15:I

    aput v2, v0, v1

    const/16 v1, 0xf

    sget v2, Lcom/menhera/widget/R$drawable;->express_16:I

    aput v2, v0, v1

    const/16 v1, 0x10

    sget v2, Lcom/menhera/widget/R$drawable;->express_17:I

    aput v2, v0, v1

    const/16 v1, 0x11

    sget v2, Lcom/menhera/widget/R$drawable;->express_18:I

    aput v2, v0, v1

    const/16 v1, 0x12

    sget v2, Lcom/menhera/widget/R$drawable;->express_19:I

    aput v2, v0, v1

    const/16 v1, 0x13

    sget v2, Lcom/menhera/widget/R$drawable;->express_20:I

    aput v2, v0, v1

    const/16 v1, 0x14

    sget v2, Lcom/menhera/widget/R$drawable;->express_21:I

    aput v2, v0, v1

    const/16 v1, 0x15

    sget v2, Lcom/menhera/widget/R$drawable;->express_22:I

    aput v2, v0, v1

    const/16 v1, 0x16

    sget v2, Lcom/menhera/widget/R$drawable;->express_23:I

    aput v2, v0, v1

    const/16 v1, 0x17

    sget v2, Lcom/menhera/widget/R$drawable;->express_24:I

    aput v2, v0, v1

    const/16 v1, 0x18

    sget v2, Lcom/menhera/widget/R$drawable;->express_25:I

    aput v2, v0, v1

    const/16 v1, 0x19

    sget v2, Lcom/menhera/widget/R$drawable;->express_26:I

    aput v2, v0, v1

    const/16 v1, 0x1a

    sget v2, Lcom/menhera/widget/R$drawable;->express_27:I

    aput v2, v0, v1

    const/16 v1, 0x1b

    sget v2, Lcom/menhera/widget/R$drawable;->express_28:I

    aput v2, v0, v1

    const/16 v1, 0x1c

    sget v2, Lcom/menhera/widget/R$drawable;->express_29:I

    aput v2, v0, v1

    const/16 v1, 0x1d

    sget v2, Lcom/menhera/widget/R$drawable;->express_30:I

    aput v2, v0, v1

    const/16 v1, 0x1e

    sget v2, Lcom/menhera/widget/R$drawable;->express_31:I

    aput v2, v0, v1

    sput-object v0, Lcom/menhera/widget/MenheraBaseWidgetProvider;->EXPRESSIONS:[I

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/appwidget/AppWidgetProvider;-><init>()V

    return-void
.end method

.method private advance(Landroid/content/Context;I)V
    .locals 6

    new-instance v0, Lcom/menhera/widget/WidgetPrefs;

    invoke-direct {v0, p1}, Lcom/menhera/widget/WidgetPrefs;-><init>(Landroid/content/Context;)V

    sget-object p1, Lcom/menhera/widget/MenheraBaseWidgetProvider;->EXPRESSIONS:[I

    array-length v1, p1

    invoke-virtual {v0, p2, v1}, Lcom/menhera/widget/WidgetPrefs;->getIndex(II)I

    move-result v1

    array-length p1, p1

    invoke-virtual {v0}, Lcom/menhera/widget/WidgetPrefs;->isRandom()Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    if-le p1, v3, :cond_2

    :cond_0
    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v2

    int-to-double v4, p1

    mul-double v2, v2, v4

    double-to-int v2, v2

    if-eq v2, v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_1
    add-int/2addr v1, v3

    rem-int/2addr v1, p1

    :cond_2
    :goto_0
    invoke-virtual {v0, p2, v1}, Lcom/menhera/widget/WidgetPrefs;->setIndex(II)V

    return-void
.end method

.method private static flag()I
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_0

    const/high16 v0, 0xc000000

    goto :goto_0

    :cond_0
    const/high16 v0, 0x8000000

    :goto_0
    return v0
.end method

.method public static forceRefreshAll(Landroid/content/Context;)V
    .locals 6

    invoke-static {p0}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    move-result-object v0

    # refresh time widgets
    new-instance v1, Lcom/menhera/widget/MenheraTimeWidgetProvider;

    invoke-direct {v1}, Lcom/menhera/widget/MenheraTimeWidgetProvider;-><init>()V

    new-instance v2, Landroid/content/ComponentName;

    const-class v3, Lcom/menhera/widget/MenheraTimeWidgetProvider;

    invoke-direct {v2, p0, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v2}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    move-result-object v2

    array-length v3, v2

    const/4 v4, 0x0

    :fr_time_loop
    if-ge v4, v3, :fr_time_done

    aget v5, v2, v4

    invoke-direct {v1, p0, v0, v5}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->render(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;I)V

    add-int/lit8 v4, v4, 0x1

    goto :fr_time_loop

    :fr_time_done
    # refresh plain widgets
    new-instance v1, Lcom/menhera/widget/MenheraPlainWidgetProvider;

    invoke-direct {v1}, Lcom/menhera/widget/MenheraPlainWidgetProvider;-><init>()V

    new-instance v2, Landroid/content/ComponentName;

    const-class v3,Lcom/menhera/widget/MenheraPlainWidgetProvider;

    invoke-direct {v2, p0, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v2}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    move-result-object v2

    array-length v3, v2

    const/4 v4, 0x0

    :fr_plain_loop
    if-ge v4, v3, :fr_plain_done

    aget v5, v2, v4

    invoke-direct {v1, p0, v0, v5}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->render(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;I)V

    add-int/lit8 v4, v4, 0x1

    goto :fr_plain_loop

    :fr_plain_done
    return-void
.end method

.method private static getEditPi(Landroid/content/Context;I)Landroid/app/PendingIntent;
    .locals 3

    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/menhera/widget/MenheraConfigActivity;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "com.menhera.widget.EDIT_CONFIG"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    const-string v1, "appWidgetId"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    invoke-static {}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->flag()I

    move-result v2

    invoke-static {p0, p1, v0, v2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    return-object p0
.end method

.method private static getCyclePi(Landroid/content/Context;)Landroid/app/PendingIntent;
    .locals 3

    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/menhera/widget/MenheraTimeWidgetProvider;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "com.menhera.widget.CYCLE"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const/4 v1, 0x1

    invoke-static {}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->flag()I

    move-result v2

    invoke-static {p0, v1, v0, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    return-object p0
.end method

.method private static getTickPi(Landroid/content/Context;)Landroid/app/PendingIntent;
    .locals 3

    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/menhera/widget/MenheraTimeWidgetProvider;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "com.menhera.widget.TICK"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const/4 v1, 0x0

    invoke-static {}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->flag()I

    move-result v2

    invoke-static {p0, v1, v0, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    return-object p0
.end method

.method public static maybeStopAlarms(Landroid/content/Context;)V
    .locals 4

    invoke-static {p0}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    move-result-object v0

    new-instance v1, Landroid/content/ComponentName;

    const-class v2, Lcom/menhera/widget/MenheraTimeWidgetProvider;

    invoke-direct {v1, p0, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v1}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    move-result-object v1

    array-length v1, v1

    new-instance v2, Landroid/content/ComponentName;

    const-class v3, Lcom/menhera/widget/MenheraPlainWidgetProvider;

    invoke-direct {v2, p0, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v2}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    move-result-object v0

    array-length v0, v0

    if-nez v1, :cond_0

    if-nez v0, :cond_0

    invoke-static {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->stopTickAlarm(Landroid/content/Context;)V

    invoke-static {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->stopCycleAlarm(Landroid/content/Context;)V

    :cond_0
    return-void
.end method

.method private static nextMinuteBoundary()J
    .locals 6

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const-wide/32 v2, 0xea60

    div-long/2addr v0, v2

    const-wide/16 v4, 0x1

    add-long/2addr v0, v4

    mul-long v0, v0, v2

    return-wide v0
.end method

.method private render(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;I)V
    .locals 10

    new-instance v0, Lcom/menhera/widget/WidgetPrefs;

    invoke-direct {v0, p1}, Lcom/menhera/widget/WidgetPrefs;-><init>(Landroid/content/Context;)V

    new-instance v1, Landroid/widget/RemoteViews;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->getLayoutId()I

    move-result v3

    invoke-direct {v1, v2, v3}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    sget v2, Lcom/menhera/widget/R$id;->widget_image:I

    sget-object v3, Lcom/menhera/widget/MenheraBaseWidgetProvider;->EXPRESSIONS:[I

    array-length v4, v3

    invoke-virtual {v0, p3, v4}, Lcom/menhera/widget/WidgetPrefs;->getIndex(II)I

    move-result v4

    aget v3, v3, v4

    invoke-virtual {v1, v2, v3}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    invoke-virtual {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->showTime()Z

    move-result v2

    if-eqz v2, :cond_2

    const/4 v2, 0x1

    invoke-virtual {v0, p3, v2}, Lcom/menhera/widget/WidgetPrefs;->getShowTime(IZ)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {v0}, Lcom/menhera/widget/WidgetPrefs;->is24Hour()Z

    move-result v3

    if-eqz v3, :init_12

    const-string v4, "HH:mm"

    goto :init_fmt

    :init_12
    const-string v4, "h:mm"

    :init_fmt
    new-instance v3, Ljava/text/SimpleDateFormat;

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v5

    invoke-direct {v3, v4, v5}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v4, Ljava/util/Date;

    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    invoke-virtual {v3, v4}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v3

    sget v4, Lcom/menhera/widget/R$id;->tv_time:I

    const/4 v5, 0x0

    invoke-virtual {v1, v4, v5}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    sget v4, Lcom/menhera/widget/R$id;->tv_time:I

    invoke-virtual {v1, v4, v3}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    # adaptive time text size based on current widget size
    invoke-virtual {p2, p3}, Landroid/appwidget/AppWidgetManager;->getAppWidgetOptions(I)Landroid/os/Bundle;

    move-result-object v6

    const/16 v7, 0x6e

    const/16 v8, 0x6e

    const/4 v9, 0x0

    if-eqz v6, :asz_calc

    const-string v9, "appWidgetMinWidth"

    invoke-virtual {v6, v9, v7}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v7

    const-string v9, "appWidgetMinHeight"

    invoke-virtual {v6, v9, v8}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v8

    const-string v9, "appWidgetMaxWidth"

    invoke-virtual {v6, v9, v7}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v9

    if-ge v9, v7, :asz_use_w

    move v9, v7

    :asz_use_w
    move v7, v9

    const-string v9, "appWidgetMaxHeight"

    invoke-virtual {v6, v9, v8}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v9

    if-ge v9, v8, :asz_use_h

    move v9, v8

    :asz_use_h
    move v8, v9

    :asz_calc
    # keep raw width for the date row limit
    move v5, v7

    const/16 v9, 0x18

    mul-int/2addr v7, v9

    div-int/lit8 v7, v7, 0x64

    const/16 v9, 0x1e

    mul-int/2addr v8, v9

    div-int/lit8 v8, v8, 0x64

    if-le v7, v8, :asz_min_ok

    move v7, v8

    :asz_min_ok
    const/16 v8, 0xf

    if-lt v7, v8, :asz_low

    const/16 v9, 0x40

    if-le v7, v9, :asz_apply

    move v7, v9

    goto :asz_apply

    :asz_low
    move v7, v8

    :asz_apply
    move v6, v7

    int-to-float v7, v7

    sget v8, Lcom/menhera/widget/R$id;->tv_time:I

    const/4 v9, 0x1

    invoke-virtual {v1, v8, v9, v7}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    # date row: follows time size but must never exceed the widget width
    const/16 v7, 0x22

    mul-int/2addr v6, v7

    div-int/lit8 v6, v6, 0x64

    const/16 v7, 0x7

    mul-int/2addr v5, v7

    div-int/lit8 v5, v5, 0x64

    if-le v6, v5, :d_w_ok

    move v6, v5

    :d_w_ok
    const/16 v7, 0x8

    if-lt v6, v7, :d_low

    const/16 v8, 0x12

    if-le v6, v8, :d_set

    move v6, v8

    goto :d_set

    :d_low
    move v6, v7

    :d_set
    int-to-float v6, v6

    sget v7, Lcom/menhera/widget/R$id;->tv_date:I

    const/4 v8, 0x1

    invoke-virtual {v1, v7, v8, v6}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    sget v6, Lcom/menhera/widget/R$id;->tv_date:I

    const/4 v7, 0x0

    invoke-virtual {v1, v6, v7}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    # choose 12/24 hour format: the time row must stay on one line
    invoke-virtual {v0}, Lcom/menhera/widget/WidgetPrefs;->is24Hour()Z

    move-result v6

    if-eqz v6, :fmt_12

    const-string v6, "HH:mm"

    goto :fmt_ready

    :fmt_12
    const-string v6, "h:mm"

    :fmt_ready
    sget v7, Lcom/menhera/widget/R$id;->tv_time:I

    const-string v8, "setFormat12Hour"

    invoke-virtual {v1, v7, v8, v6}, Landroid/widget/RemoteViews;->setCharSequence(ILjava/lang/String;Ljava/lang/CharSequence;)V

    sget v7, Lcom/menhera/widget/R$id;->tv_time:I

    const-string v8, "setFormat24Hour"

    invoke-virtual {v1, v7, v8, v6}, Landroid/widget/RemoteViews;->setCharSequence(ILjava/lang/String;Ljava/lang/CharSequence;)V

    # the date row carries the AM/PM marker in 12 hour mode
    invoke-virtual {v0}, Lcom/menhera/widget/WidgetPrefs;->is24Hour()Z

    move-result v6

    if-eqz v6, :dfmt_12

    const-string v6, "yy 年 MM 月 dd 日"

    goto :dfmt_ready

    :dfmt_12
    const-string v6, "yy 年 MM 月 dd 日"

    :dfmt_ready
    sget v7, Lcom/menhera/widget/R$id;->tv_date:I

    const-string v8, "setFormat12Hour"

    invoke-virtual {v1, v7, v8, v6}, Landroid/widget/RemoteViews;->setCharSequence(ILjava/lang/String;Ljava/lang/CharSequence;)V

    sget v7, Lcom/menhera/widget/R$id;->tv_date:I

    const-string v8, "setFormat24Hour"

    invoke-virtual {v1, v7, v8, v6}, Landroid/widget/RemoteViews;->setCharSequence(ILjava/lang/String;Ljava/lang/CharSequence;)V

    # tap the time text to toggle 12/24 hour format
    new-instance v6, Landroid/content/Intent;

    const-class v7, Lcom/menhera/widget/MenheraTimeWidgetProvider;

    invoke-direct {v6, p1, v7}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v7, "com.menhera.widget.FORMAT"

    invoke-virtual {v6, v7}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const/16 v7, 0x2

    invoke-static {}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->flag()I

    move-result v8

    invoke-static {p1, v7, v6, v8}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v6

    sget v7, Lcom/menhera/widget/R$id;->box_time:I

    invoke-virtual {v1, v7, v6}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    sget v7, Lcom/menhera/widget/R$id;->tv_time:I

    invoke-virtual {v1, v7, v6}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    sget v7, Lcom/menhera/widget/R$id;->tv_date:I

    invoke-virtual {v1, v7, v6}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    sget v3, Lcom/menhera/widget/R$id;->tv_time:I

    invoke-virtual {v0, p3}, Lcom/menhera/widget/WidgetPrefs;->getTimeColor(I)I

    move-result v0

    if-ne v0, v2, :cond_0

    const/high16 v0, -0x1000000

    goto :goto_0

    :cond_0
    const/4 v0, -0x1

    :goto_0
    invoke-virtual {v1, v3, v0}, Landroid/widget/RemoteViews;->setTextColor(II)V

    goto :goto_1

    :cond_1
    sget v0, Lcom/menhera/widget/R$id;->box_time:I

    const/16 v2, 0x8

    invoke-virtual {v1, v0, v2}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    :cond_2
    :goto_1
    # gear visibility: enabled -> VISIBLE(0), disabled -> GONE(8), default OFF
    new-instance v2, Lcom/menhera/widget/WidgetPrefs;
    invoke-direct {v2, p1}, Lcom/menhera/widget/WidgetPrefs;-><init>(Landroid/content/Context;)V
    invoke-virtual {v2}, Lcom/menhera/widget/WidgetPrefs;->isEditButtonEnabled()Z
    move-result v2
    if-eqz v2, :gear_hide
    const/4 v2, 0x0
    goto :gear_vis
    :gear_hide
    const/16 v2, 0x8
    :gear_vis
    sget v3, Lcom/menhera/widget/R$id;->btn_edit:I
    invoke-virtual {v1, v3, v2}, Landroid/widget/RemoteViews;->setViewVisibility(II)V
    # tap the edit (gear) icon to open config activity for reconfigure
    invoke-static {p1, p3}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->getEditPi(Landroid/content/Context;I)Landroid/app/PendingIntent;

    move-result-object v0

    sget v2, Lcom/menhera/widget/R$id;->btn_edit:I

    invoke-virtual {v1, v2, v0}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    new-instance v0, Landroid/content/Intent;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-direct {v0, p1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v2, "com.menhera.widget.NEXT"

    invoke-virtual {v0, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const-string v2, "appWidgetId"

    invoke-virtual {v0, v2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    invoke-static {}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->flag()I

    move-result v2

    invoke-static {p1, p3, v0, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p1

    sget v0, Lcom/menhera/widget/R$id;->widget_image:I

    invoke-virtual {v1, v0, p1}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    invoke-virtual {p2, p3, v1}, Landroid/appwidget/AppWidgetManager;->updateAppWidget(ILandroid/widget/RemoteViews;)V

    return-void
.end method

.method private refreshAll(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;)V
    .locals 6

    new-instance v0, Landroid/content/ComponentName;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-direct {v0, p1, v1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p2, v0}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :asz_loop
    if-ge v2, v1, :asz_done

    aget v3, v0, v2

    invoke-direct {p0, p1, p2, v3}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->render(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;I)V

    add-int/lit8 v2, v2, 0x1

    goto :asz_loop

    :asz_done
    if-eqz v1, :asz_no_widget

    invoke-static {p1}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->startTickAlarm(Landroid/content/Context;)V

    :asz_no_widget
    return-void
.end method

.method private static scheduleExact(Landroid/app/AlarmManager;JLandroid/app/PendingIntent;)V
    .locals 9

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    invoke-static {p0}, Lcom/menhera/widget/a;->a(Landroid/app/AlarmManager;)Z

    move-result v1

    if-nez v1, :cond_0

    const/4 v3, 0x0

    const-wide/16 v6, 0x7d0

    move-object v2, p0

    move-wide v4, p1

    move-object v8, p3

    invoke-virtual/range {v2 .. v8}, Landroid/app/AlarmManager;->setWindow(IJJLandroid/app/PendingIntent;)V

    goto :goto_0

    :cond_0
    const/16 v1, 0x17

    if-lt v0, v1, :cond_1

    invoke-static {p0, p1, p2, p3}, Lcom/menhera/widget/b;->a(Landroid/app/AlarmManager;JLandroid/app/PendingIntent;)V

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    invoke-virtual {p0, v0, p1, p2, p3}, Landroid/app/AlarmManager;->setExact(IJLandroid/app/PendingIntent;)V

    :goto_0
    return-void
.end method

.method private static scheduleNextCycle(Landroid/content/Context;)V
    .locals 7

    new-instance v0, Lcom/menhera/widget/WidgetPrefs;

    invoke-direct {v0, p0}, Lcom/menhera/widget/WidgetPrefs;-><init>(Landroid/content/Context;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    # record cycle timestamp so the TICK-driven fallback can resume rotation if this alarm gets killed
    invoke-virtual {v0, v1, v2}, Lcom/menhera/widget/WidgetPrefs;->setLastCycleAt(J)V

    invoke-virtual {v0}, Lcom/menhera/widget/WidgetPrefs;->getCycleIntervalMin()I

    move-result v0

    int-to-long v3, v0

    const-wide/32 v5, 0xea60

    mul-long v3, v3, v5

    add-long/2addr v3, v1

    const-string v0, "alarm"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/AlarmManager;

    invoke-static {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->getCyclePi(Landroid/content/Context;)Landroid/app/PendingIntent;

    move-result-object p0

    invoke-static {v0, v3, v4, p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->scheduleExact(Landroid/app/AlarmManager;JLandroid/app/PendingIntent;)V

    return-void
.end method

.method private static scheduleNextTick(Landroid/content/Context;)V
    .locals 3

    const-string v0, "alarm"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/AlarmManager;

    invoke-static {}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->nextMinuteBoundary()J

    move-result-wide v1

    invoke-static {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->getTickPi(Landroid/content/Context;)Landroid/app/PendingIntent;

    move-result-object p0

    invoke-static {v0, v1, v2, p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->scheduleExact(Landroid/app/AlarmManager;JLandroid/app/PendingIntent;)V

    return-void
.end method

.method public static startCycleAlarm(Landroid/content/Context;)V
    .locals 0

    invoke-static {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->scheduleNextCycle(Landroid/content/Context;)V

    return-void
.end method

.method public static startTickAlarm(Landroid/content/Context;)V
    .locals 3

    const-string v0, "alarm"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/AlarmManager;

    invoke-static {}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->nextMinuteBoundary()J

    move-result-wide v1

    invoke-static {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->getTickPi(Landroid/content/Context;)Landroid/app/PendingIntent;

    move-result-object p0

    invoke-static {v0, v1, v2, p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->scheduleExact(Landroid/app/AlarmManager;JLandroid/app/PendingIntent;)V

    return-void
.end method

.method public static stopCycleAlarm(Landroid/content/Context;)V
    .locals 1

    const-string v0, "alarm"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/AlarmManager;

    invoke-static {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->getCyclePi(Landroid/content/Context;)Landroid/app/PendingIntent;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V

    invoke-virtual {p0}, Landroid/app/PendingIntent;->cancel()V

    return-void
.end method

.method public static stopTickAlarm(Landroid/content/Context;)V
    .locals 1

    const-string v0, "alarm"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/AlarmManager;

    invoke-static {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->getTickPi(Landroid/content/Context;)Landroid/app/PendingIntent;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V

    invoke-virtual {p0}, Landroid/app/PendingIntent;->cancel()V

    return-void
.end method


# virtual methods
.method public abstract getLayoutId()I
.end method

.method public onDisabled(Landroid/content/Context;)V
    .locals 0

    invoke-super {p0, p1}, Landroid/appwidget/AppWidgetProvider;->onDisabled(Landroid/content/Context;)V

    invoke-static {p1}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->maybeStopAlarms(Landroid/content/Context;)V

    return-void
.end method

.method public onEnabled(Landroid/content/Context;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/appwidget/AppWidgetProvider;->onEnabled(Landroid/content/Context;)V

    invoke-static {p1}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->startTickAlarm(Landroid/content/Context;)V

    new-instance v0, Lcom/menhera/widget/WidgetPrefs;

    invoke-direct {v0, p1}, Lcom/menhera/widget/WidgetPrefs;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Lcom/menhera/widget/WidgetPrefs;->isCycleEnabled()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p1}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->startCycleAlarm(Landroid/content/Context;)V

    :cond_0
    return-void
.end method

.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 11

    invoke-super {p0, p1, p2}, Landroid/appwidget/AppWidgetProvider;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V

    invoke-static {p1}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    move-result-object v0

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v1

    const-string v2, "com.menhera.widget.FORMAT"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :fmt_continue

    new-instance v2, Lcom/menhera/widget/WidgetPrefs;

    invoke-direct {v2, p1}, Lcom/menhera/widget/WidgetPrefs;-><init>(Landroid/content/Context;)V

    invoke-virtual {v2}, Lcom/menhera/widget/WidgetPrefs;->is24Hour()Z

    move-result v3

    if-eqz v3, :fmt_was_on

    # currently 24h -> switch to 12h
    const/4 v3, 0x0

    goto :fmt_write

    :fmt_was_on
    # currently 12h -> switch to 24h
    const/4 v3, 0x1

    :fmt_write
    invoke-virtual {v2, v3}, Lcom/menhera/widget/WidgetPrefs;->set24Hour(Z)V

    invoke-direct {p0, p1, v0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->refreshAll(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;)V

    return-void

    :fmt_continue
    const-string v2, "com.menhera.widget.TICK"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    const-class v3, Lcom/menhera/widget/MenheraTimeWidgetProvider;

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    new-instance p2, Landroid/content/ComponentName;

    invoke-direct {p2, p1, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p2}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    move-result-object p2

    array-length v1, p2

    :goto_0
    if-ge v4, v1, :cond_0

    aget v2, p2, v4

    invoke-direct {p0, p1, v0, v2}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->render(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;I)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    # ---- cycle fallback: if the cycle alarm was killed by aggressive ROM
    # battery optimization, resume rotation from the per-minute TICK ----
    new-instance v1, Lcom/menhera/widget/WidgetPrefs;

    invoke-direct {v1, p1}, Lcom/menhera/widget/WidgetPrefs;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1}, Lcom/menhera/widget/WidgetPrefs;->isCycleEnabled()Z

    move-result v2

    if-eqz v2, :fb_done

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    invoke-virtual {v1}, Lcom/menhera/widget/WidgetPrefs;->getLastCycleAt()J

    move-result-wide v9

    sub-long v9, v7, v9

    invoke-virtual {v1}, Lcom/menhera/widget/WidgetPrefs;->getCycleIntervalMin()I

    move-result v2

    const/4 v3, 0x1

    if-lt v2, v3, :fb_iv_small

    goto :fb_iv_ok

    :fb_iv_small
    const/4 v2, 0x1

    :fb_iv_ok
    int-to-long v2, v2

    const-wide/32 v4, 0xea60

    mul-long/2addr v2, v4

    cmp-long v6, v9, v2

    if-gez v6, :fb_fire

    goto :fb_done

    :fb_fire
    new-instance v2, Landroid/content/ComponentName;

    const-class v3, Lcom/menhera/widget/MenheraTimeWidgetProvider;

    invoke-direct {v2, p1, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v2}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    move-result-object v2

    array-length v3, v2

    const/4 v4, 0x0

    :fb_t_loop
    if-ge v4, v3, :fb_t_done

    aget v5, v2, v4

    invoke-direct {p0, p1, v5}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->advance(Landroid/content/Context;I)V

    invoke-direct {p0, p1, v0, v5}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->render(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;I)V

    add-int/lit8 v4, v4, 0x1

    goto :fb_t_loop

    :fb_t_done
    new-instance v2, Landroid/content/ComponentName;

    const-class v3, Lcom/menhera/widget/MenheraPlainWidgetProvider;

    invoke-direct {v2, p1, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v2}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    move-result-object v2

    array-length v3, v2

    const/4 v4, 0x0

    :fb_p_loop
    if-ge v4, v3, :fb_p_done

    aget v5, v2, v4

    invoke-direct {p0, p1, v5}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->advance(Landroid/content/Context;I)V

    new-instance v6, Lcom/menhera/widget/MenheraPlainWidgetProvider;

    invoke-direct {v6}, Lcom/menhera/widget/MenheraPlainWidgetProvider;-><init>()V

    invoke-direct {v6, p1, v0, v5}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->render(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;I)V

    add-int/lit8 v4, v4, 0x1

    goto :fb_p_loop

    :fb_p_done
    invoke-virtual {v1, v7, v8}, Lcom/menhera/widget/WidgetPrefs;->setLastCycleAt(J)V

    :fb_done
    invoke-static {p1}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->scheduleNextTick(Landroid/content/Context;)V

    goto :goto_3

    :cond_1
    const-string v2, "com.menhera.widget.CYCLE"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    new-instance p2, Lcom/menhera/widget/WidgetPrefs;

    invoke-direct {p2, p1}, Lcom/menhera/widget/WidgetPrefs;-><init>(Landroid/content/Context;)V

    invoke-virtual {p2}, Lcom/menhera/widget/WidgetPrefs;->isCycleEnabled()Z

    move-result p2

    if-eqz p2, :cond_4

    new-instance p2, Landroid/content/ComponentName;

    invoke-direct {p2, p1, v3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p2}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    move-result-object p2

    new-instance v1, Landroid/content/ComponentName;

    const-class v2, Lcom/menhera/widget/MenheraPlainWidgetProvider;

    invoke-direct {v1, p1, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v1}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    move-result-object v1

    array-length v2, p2

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v2, :cond_2

    aget v5, p2, v3

    invoke-direct {p0, p1, v5}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->advance(Landroid/content/Context;I)V

    invoke-direct {p0, p1, v0, v5}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->render(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;I)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_2
    # plain widgets must be rendered by the plain provider, otherwise the
    # time layout would replace them and they would turn into the "with text" style
    new-instance v5, Lcom/menhera/widget/MenheraPlainWidgetProvider;

    invoke-direct {v5}, Lcom/menhera/widget/MenheraPlainWidgetProvider;-><init>()V

    array-length p2, v1

    :goto_2
    if-ge v4, p2, :cond_3

    aget v2, v1, v4

    invoke-direct {p0, p1, v2}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->advance(Landroid/content/Context;I)V

    invoke-direct {v5, p1, v0, v2}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->render(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;I)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_3
    invoke-static {p1}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->scheduleNextCycle(Landroid/content/Context;)V

    goto :goto_3

    :cond_4
    invoke-static {p1}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->stopCycleAlarm(Landroid/content/Context;)V

    goto :goto_3

    :cond_5
    const-string v2, "com.menhera.widget.NEXT"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const-string v1, "appWidgetId"

    invoke-virtual {p2, v1, v4}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p2

    if-eqz p2, :cond_6

    invoke-direct {p0, p1, p2}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->advance(Landroid/content/Context;I)V

    invoke-direct {p0, p1, v0, p2}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->render(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;I)V

    :cond_6
    # fallback refresh on any other broadcast (also restarts the tick chain if widgets exist)
    invoke-direct {p0, p1, v0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->refreshAll(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;)V

    :goto_3
    return-void
.end method

.method public onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V
    .locals 3

    array-length v0, p3

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget v2, p3, v1

    invoke-direct {p0, p1, p2, v2}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->render(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->startTickAlarm(Landroid/content/Context;)V

    return-void
.end method

.method public onAppWidgetOptionsChanged(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;ILandroid/os/Bundle;)V
    .locals 3

    invoke-super {p0, p1, p2, p3, p4}, Landroid/appwidget/AppWidgetProvider;->onAppWidgetOptionsChanged(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;ILandroid/os/Bundle;)V

    invoke-direct {p0, p1, p2, p3}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->render(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;I)V

    invoke-static {p1}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->startTickAlarm(Landroid/content/Context;)V

    return-void
.end method

.method public abstract showTime()Z
.end method
