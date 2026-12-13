.class public final synthetic LR1/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:Landroid/view/View;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Landroid/view/View;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR1/c;->e:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, LR1/c;->i:Landroid/view/View;

    .line 7
    .line 8
    iput-object p3, p0, LR1/c;->j:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, LR1/c;->e:Landroid/view/View;

    .line 2
    .line 3
    iget-object v1, p0, LR1/c;->i:Landroid/view/View;

    .line 4
    .line 5
    iget-object v2, p0, LR1/c;->j:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment$c$a;->a(Landroid/view/View;Landroid/view/View;Ljava/lang/String;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
