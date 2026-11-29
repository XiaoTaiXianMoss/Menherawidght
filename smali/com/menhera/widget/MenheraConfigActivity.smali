.class public Lcom/menhera/widget/MenheraConfigActivity;
.super Landroid/app/Activity;
.source "SourceFile"


# instance fields
.field private appWidgetId:I

.field private cbCycle:Landroid/widget/CompoundButton;

.field private cbEdit:Landroid/widget/CompoundButton;

.field private cbShowTime:Landroid/widget/CompoundButton;

.field private gv:Landroid/widget/GridView;

.field private isTime:Z

.field private rgClick:Landroid/widget/RadioGroup;

.field private rgColor:Landroid/widget/RadioGroup;

.field private selectedIndex:I

.field private etInterval:Landroid/widget/EditText;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/menhera/widget/MenheraConfigActivity;->appWidgetId:I

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/menhera/widget/MenheraConfigActivity;->isTime:Z

    iput v0, p0, Lcom/menhera/widget/MenheraConfigActivity;->selectedIndex:I

    return-void
.end method

.method public static synthetic access$000(Lcom/menhera/widget/MenheraConfigActivity;)I
    .locals 0

    iget p0, p0, Lcom/menhera/widget/MenheraConfigActivity;->selectedIndex:I

    return p0
.end method

.method public static synthetic access$002(Lcom/menhera/widget/MenheraConfigActivity;I)I
    .locals 0

    iput p1, p0, Lcom/menhera/widget/MenheraConfigActivity;->selectedIndex:I

    return p1
.end method

.method public static synthetic access$100(Lcom/menhera/widget/MenheraConfigActivity;)Landroid/widget/GridView;
    .locals 0

    iget-object p0, p0, Lcom/menhera/widget/MenheraConfigActivity;->gv:Landroid/widget/GridView;

    return-object p0
.end method

.method public static synthetic access$200(Lcom/menhera/widget/MenheraConfigActivity;Lcom/menhera/widget/WidgetPrefs;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/menhera/widget/MenheraConfigActivity;->save(Lcom/menhera/widget/WidgetPrefs;)V

    return-void
.end method

.method private save(Lcom/menhera/widget/WidgetPrefs;)V
    .locals 5

    iget v0, p0, Lcom/menhera/widget/MenheraConfigActivity;->appWidgetId:I

    iget v1, p0, Lcom/menhera/widget/MenheraConfigActivity;->selectedIndex:I

    invoke-virtual {p1, v0, v1}, Lcom/menhera/widget/WidgetPrefs;->setIndex(II)V

    iget v0, p0, Lcom/menhera/widget/MenheraConfigActivity;->appWidgetId:I

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Lcom/menhera/widget/WidgetPrefs;->setConfigured(IZ)V

    iget-boolean v0, p0, Lcom/menhera/widget/MenheraConfigActivity;->isTime:Z

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    iget v0, p0, Lcom/menhera/widget/MenheraConfigActivity;->appWidgetId:I

    iget-object v3, p0, Lcom/menhera/widget/MenheraConfigActivity;->cbShowTime:Landroid/widget/CompoundButton;

    invoke-virtual {v3}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result v3

    invoke-virtual {p1, v0, v3}, Lcom/menhera/widget/WidgetPrefs;->setShowTime(IZ)V

    iget v0, p0, Lcom/menhera/widget/MenheraConfigActivity;->appWidgetId:I

    iget-object v3, p0, Lcom/menhera/widget/MenheraConfigActivity;->rgColor:Landroid/widget/RadioGroup;

    invoke-virtual {v3}, Landroid/widget/RadioGroup;->getCheckedRadioButtonId()I

    move-result v3

    sget v4, Lcom/menhera/widget/R$id;->rb_black:I

    if-ne v3, v4, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    invoke-virtual {p1, v0, v3}, Lcom/menhera/widget/WidgetPrefs;->setTimeColor(II)V

    :cond_1
    sget v0, Lcom/menhera/widget/R$id;->cb_24h:I

    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/CompoundButton;

    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result v0

    invoke-virtual {p1, v0}, Lcom/menhera/widget/WidgetPrefs;->set24Hour(Z)V

    iget-object v0, p0, Lcom/menhera/widget/MenheraConfigActivity;->cbCycle:Landroid/widget/CompoundButton;

    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result v0

    invoke-virtual {p1, v0}, Lcom/menhera/widget/WidgetPrefs;->setCycleEnabled(Z)V

    # persist the "show edit button" toggle
    iget-object v0, p0, Lcom/menhera/widget/MenheraConfigActivity;->cbEdit:Landroid/widget/CompoundButton;

    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result v0

    invoke-virtual {p1, v0}, Lcom/menhera/widget/WidgetPrefs;->setEditButtonEnabled(Z)V

    # re-render every widget so the gear shows/hides immediately
    invoke-static {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->forceRefreshAll(Landroid/content/Context;)V

    iget-object v0, p0, Lcom/menhera/widget/MenheraConfigActivity;->rgClick:Landroid/widget/RadioGroup;

    invoke-virtual {v0}, Landroid/widget/RadioGroup;->getCheckedRadioButtonId()I

    move-result v0

    sget v3, Lcom/menhera/widget/R$id;->rb_random:I

    if-ne v0, v3, :cond_2

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :goto_1
    invoke-virtual {p1, v1}, Lcom/menhera/widget/WidgetPrefs;->setRandom(Z)V

    :try_start_0
    iget-object v0, p0, Lcom/menhera/widget/MenheraConfigActivity;->etInterval:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :iv_check

    :catch_0
    const/16 v0, 0x1e

    :iv_check
    if-lez v0, :iv_def

    const/16 v1, 0x5a0

    if-le v0, v1, :iv_ok

    move v0, v1

    goto :iv_ok

    :iv_def
    const/16 v0, 0x1e

    :iv_ok
    invoke-virtual {p1, v0}, Lcom/menhera/widget/WidgetPrefs;->setCycleIntervalMin(I)V

    iget-object p1, p0, Lcom/menhera/widget/MenheraConfigActivity;->cbCycle:Landroid/widget/CompoundButton;

    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-static {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->startCycleAlarm(Landroid/content/Context;)V

    goto :goto_3

    :cond_3
    invoke-static {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->stopCycleAlarm(Landroid/content/Context;)V

    :goto_3
    invoke-static {p0}, Lcom/menhera/widget/MenheraBaseWidgetProvider;->startTickAlarm(Landroid/content/Context;)V

    new-instance p1, Landroid/content/ComponentName;

    iget-boolean v0, p0, Lcom/menhera/widget/MenheraConfigActivity;->isTime:Z

    if-eqz v0, :cond_4

    const-class v0, Lcom/menhera/widget/MenheraTimeWidgetProvider;

    goto :goto_4

    :cond_4
    const-class v0, Lcom/menhera/widget/MenheraPlainWidgetProvider;

    :goto_4
    invoke-direct {p1, p0, v0}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.appwidget.action.APPWIDGET_UPDATE"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    iget p1, p0, Lcom/menhera/widget/MenheraConfigActivity;->appWidgetId:I

    filled-new-array {p1}, [I

    move-result-object p1

    const-string v1, "appWidgetIds"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[I)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    const-string v0, "appWidgetId"

    iget v1, p0, Lcom/menhera/widget/MenheraConfigActivity;->appWidgetId:I

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const/4 v0, -0x1

    invoke-virtual {p0, v0, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method


# virtual methods
.method public toggleDrawer(Landroid/view/View;)V
    .locals 5

    # clicked header is child 0 of the card; body is child 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    # state label is child 1 of the header
    move-object v0, p1

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    move-result v4

    # VISIBLE(0) -> collapse ; GONE(8) -> expand
    if-eqz v4, :drawer_collapse

    # currently hidden -> EXPAND
    const/4 v0, 0x0

    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    const-string v0, "收起"

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void

    :drawer_collapse
    const/16 v0, 0x8

    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    const-string v0, "展开"

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 5

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/app/Activity;->setResult(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "appWidgetId"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/menhera/widget/MenheraConfigActivity;->appWidgetId:I

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void

    :cond_0
    invoke-static {p0}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    move-result-object v0

    const/4 v1, 0x1

    :try_start_0
    iget v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->appWidgetId:I

    invoke-virtual {v0, v2}, Landroid/appwidget/AppWidgetManager;->getAppWidgetInfo(I)Landroid/appwidget/AppWidgetProviderInfo;

    move-result-object v0

    iget-object v0, v0, Landroid/appwidget/AppWidgetProviderInfo;->provider:Landroid/content/ComponentName;

    invoke-virtual {v0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    move-result-object v0

    const-string v2, "Time"

    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/menhera/widget/MenheraConfigActivity;->isTime:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    iput-boolean v1, p0, Lcom/menhera/widget/MenheraConfigActivity;->isTime:Z

    :goto_0
    new-instance v0, Lcom/menhera/widget/WidgetPrefs;

    invoke-direct {v0, p0}, Lcom/menhera/widget/WidgetPrefs;-><init>(Landroid/content/Context;)V

    iget v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->appWidgetId:I

    invoke-virtual {v0, v2}, Lcom/menhera/widget/WidgetPrefs;->isConfigured(I)Z

    move-result v2

    if-eqz v2, :cond_1

    iget v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->appWidgetId:I

    sget-object v3, Lcom/menhera/widget/MenheraBaseWidgetProvider;->EXPRESSIONS:[I

    array-length v3, v3

    invoke-virtual {v0, v2, v3}, Lcom/menhera/widget/WidgetPrefs;->getIndex(II)I

    move-result v2

    iput v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->selectedIndex:I

    :cond_1
    sget v2, Lcom/menhera/widget/R$layout;->activity_config:I

    invoke-virtual {p0, v2}, Landroid/app/Activity;->setContentView(I)V


    sget v2, Lcom/menhera/widget/R$id;->gv_expr:I

    invoke-virtual {p0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/GridView;

    iput-object v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->gv:Landroid/widget/GridView;

    sget v2, Lcom/menhera/widget/R$id;->cb_show_time:I

    invoke-virtual {p0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/CompoundButton;

    iput-object v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->cbShowTime:Landroid/widget/CompoundButton;

    sget v2, Lcom/menhera/widget/R$id;->cb_cycle:I

    invoke-virtual {p0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/CompoundButton;

    iput-object v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->cbCycle:Landroid/widget/CompoundButton;

    sget v2, Lcom/menhera/widget/R$id;->cb_edit:I

    invoke-virtual {p0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/CompoundButton;

    iput-object v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->cbEdit:Landroid/widget/CompoundButton;

    sget v2, Lcom/menhera/widget/R$id;->rg_color:I

    invoke-virtual {p0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RadioGroup;

    iput-object v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->rgColor:Landroid/widget/RadioGroup;

    sget v2, Lcom/menhera/widget/R$id;->rg_click:I

    invoke-virtual {p0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/RadioGroup;

    iput-object v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->rgClick:Landroid/widget/RadioGroup;

    sget v2, Lcom/menhera/widget/R$id;->sp_interval:I

    invoke-virtual {p0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/EditText;

    iput-object v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->etInterval:Landroid/widget/EditText;

    sget-object v2, Lcom/menhera/widget/MenheraBaseWidgetProvider;->EXPRESSIONS:[I

    iget-object v3, p0, Lcom/menhera/widget/MenheraConfigActivity;->gv:Landroid/widget/GridView;

    new-instance v4, Lcom/menhera/widget/MenheraConfigActivity$1;

    invoke-direct {v4, p0, v2}, Lcom/menhera/widget/MenheraConfigActivity$1;-><init>(Lcom/menhera/widget/MenheraConfigActivity;[I)V

    invoke-virtual {v3, v4}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    # empty-list placeholder view
    sget v2, Lcom/menhera/widget/R$id;->tv_expr_empty:I

    invoke-virtual {p0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/menhera/widget/MenheraConfigActivity;->gv:Landroid/widget/GridView;

    invoke-virtual {v3, v2}, Landroid/widget/AdapterView;->setEmptyView(Landroid/view/View;)V

    iget-object v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->gv:Landroid/widget/GridView;

    new-instance v3, Lcom/menhera/widget/MenheraConfigActivity$2;

    invoke-direct {v3, p0}, Lcom/menhera/widget/MenheraConfigActivity$2;-><init>(Lcom/menhera/widget/MenheraConfigActivity;)V

    invoke-virtual {v2, v3}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    sget v2, Lcom/menhera/widget/R$id;->row_time:I

    invoke-virtual {p0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    iget-boolean v3, p0, Lcom/menhera/widget/MenheraConfigActivity;->isTime:Z

    if-eqz v3, :cond_2

    const/4 v3, 0x0

    goto :goto_1

    :cond_2
    const/16 v3, 0x8

    :goto_1
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    iget-object v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->cbShowTime:Landroid/widget/CompoundButton;

    iget v3, p0, Lcom/menhera/widget/MenheraConfigActivity;->appWidgetId:I

    invoke-virtual {v0, v3, v1}, Lcom/menhera/widget/WidgetPrefs;->getShowTime(IZ)Z

    move-result v3

    invoke-virtual {v2, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    iget-object v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->rgColor:Landroid/widget/RadioGroup;

    iget v3, p0, Lcom/menhera/widget/MenheraConfigActivity;->appWidgetId:I

    invoke-virtual {v0, v3}, Lcom/menhera/widget/WidgetPrefs;->getTimeColor(I)I

    move-result v3

    if-ne v3, v1, :cond_3

    sget v3, Lcom/menhera/widget/R$id;->rb_black:I

    goto :goto_2

    :cond_3
    sget v3, Lcom/menhera/widget/R$id;->rb_white:I

    :goto_2
    invoke-virtual {v2, v3}, Landroid/widget/RadioGroup;->check(I)V

    iget-object v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->cbCycle:Landroid/widget/CompoundButton;

    invoke-virtual {v0}, Lcom/menhera/widget/WidgetPrefs;->isCycleEnabled()Z

    move-result v3

    invoke-virtual {v2, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    iget-object v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->cbEdit:Landroid/widget/CompoundButton;

    invoke-virtual {v0}, Lcom/menhera/widget/WidgetPrefs;->isEditButtonEnabled()Z

    move-result v3

    invoke-virtual {v2, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    iget-object v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->rgClick:Landroid/widget/RadioGroup;

    invoke-virtual {v0}, Lcom/menhera/widget/WidgetPrefs;->isRandom()Z

    move-result v3

    if-eqz v3, :cond_4

    sget v3, Lcom/menhera/widget/R$id;->rb_random:I

    goto :goto_3

    :cond_4
    sget v3, Lcom/menhera/widget/R$id;->rb_seq:I

    :goto_3
    invoke-virtual {v2, v3}, Landroid/widget/RadioGroup;->check(I)V

    sget v2, Lcom/menhera/widget/R$id;->cb_24h:I

    invoke-virtual {p0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/CompoundButton;

    invoke-virtual {v0}, Lcom/menhera/widget/WidgetPrefs;->is24Hour()Z

    move-result v3

    invoke-virtual {v2, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    iget-object v2, p0, Lcom/menhera/widget/MenheraConfigActivity;->etInterval:Landroid/widget/EditText;

    invoke-virtual {v0}, Lcom/menhera/widget/WidgetPrefs;->getCycleIntervalMin()I

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    sget p1, Lcom/menhera/widget/R$id;->btn_ok:I

    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    new-instance v1, Lcom/menhera/widget/MenheraConfigActivity$3;

    invoke-direct {v1, p0, v0}, Lcom/menhera/widget/MenheraConfigActivity$3;-><init>(Lcom/menhera/widget/MenheraConfigActivity;Lcom/menhera/widget/WidgetPrefs;)V

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget p1, Lcom/menhera/widget/R$id;->btn_cancel:I

    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    new-instance v0, Lcom/menhera/widget/MenheraConfigActivity$4;

    invoke-direct {v0, p0}, Lcom/menhera/widget/MenheraConfigActivity$4;-><init>(Lcom/menhera/widget/MenheraConfigActivity;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    # 手柄拖动调节面板高度
    sget v2, Lcom/menhera/widget/R$id;->sheet_panel:I

    invoke-virtual {p0, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    sget v3, Lcom/menhera/widget/R$id;->sheet_handle:I

    invoke-virtual {p0, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v3

    new-instance v4, Lcom/menhera/widget/SheetDragger;

    invoke-direct {v4, v2}, Lcom/menhera/widget/SheetDragger;-><init>(Landroid/view/View;)V

    invoke-virtual {v3, v4}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    return-void
.end method

.method public onDimClick(Landroid/view/View;)V
    .locals 0

    # 点按面板上方空白处，关闭弹层（不保存）
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method
