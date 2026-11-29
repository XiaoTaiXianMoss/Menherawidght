.class Lcom/menhera/widget/MenheraConfigActivity$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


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


# direct methods
.method public constructor <init>(Lcom/menhera/widget/MenheraConfigActivity;)V
    .locals 0

    iput-object p1, p0, Lcom/menhera/widget/MenheraConfigActivity$2;->this$0:Lcom/menhera/widget/MenheraConfigActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    iget-object p1, p0, Lcom/menhera/widget/MenheraConfigActivity$2;->this$0:Lcom/menhera/widget/MenheraConfigActivity;

    invoke-static {p1, p3}, Lcom/menhera/widget/MenheraConfigActivity;->access$002(Lcom/menhera/widget/MenheraConfigActivity;I)I

    iget-object p1, p0, Lcom/menhera/widget/MenheraConfigActivity$2;->this$0:Lcom/menhera/widget/MenheraConfigActivity;

    invoke-static {p1}, Lcom/menhera/widget/MenheraConfigActivity;->access$100(Lcom/menhera/widget/MenheraConfigActivity;)Landroid/widget/GridView;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/GridView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object p1

    check-cast p1, Landroid/widget/BaseAdapter;

    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    return-void
.end method
