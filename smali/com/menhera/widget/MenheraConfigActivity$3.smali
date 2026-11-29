.class Lcom/menhera/widget/MenheraConfigActivity$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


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

.field final synthetic val$wp:Lcom/menhera/widget/WidgetPrefs;


# direct methods
.method public constructor <init>(Lcom/menhera/widget/MenheraConfigActivity;Lcom/menhera/widget/WidgetPrefs;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/menhera/widget/MenheraConfigActivity$3;->this$0:Lcom/menhera/widget/MenheraConfigActivity;

    iput-object p2, p0, Lcom/menhera/widget/MenheraConfigActivity$3;->val$wp:Lcom/menhera/widget/WidgetPrefs;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lcom/menhera/widget/MenheraConfigActivity$3;->this$0:Lcom/menhera/widget/MenheraConfigActivity;

    iget-object v0, p0, Lcom/menhera/widget/MenheraConfigActivity$3;->val$wp:Lcom/menhera/widget/WidgetPrefs;

    invoke-static {p1, v0}, Lcom/menhera/widget/MenheraConfigActivity;->access$200(Lcom/menhera/widget/MenheraConfigActivity;Lcom/menhera/widget/WidgetPrefs;)V

    return-void
.end method
