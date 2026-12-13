.class public final synthetic LP1/u;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:Lcom/adguard/android/model/Card;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/HomeFragment;

.field public final synthetic j:LN4/P$b;

.field public final synthetic k:LN4/e0$a;


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/android/model/Card;Lcom/adguard/android/ui/fragment/HomeFragment;LN4/P$b;LN4/e0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP1/u;->e:Lcom/adguard/android/model/Card;

    .line 5
    .line 6
    iput-object p2, p0, LP1/u;->i:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 7
    .line 8
    iput-object p3, p0, LP1/u;->j:LN4/P$b;

    .line 9
    .line 10
    iput-object p4, p0, LP1/u;->k:LN4/e0$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, LP1/u;->e:Lcom/adguard/android/model/Card;

    .line 2
    .line 3
    iget-object v1, p0, LP1/u;->i:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 4
    .line 5
    iget-object v2, p0, LP1/u;->j:LN4/P$b;

    .line 6
    .line 7
    iget-object v3, p0, LP1/u;->k:LN4/e0$a;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$g$a;->a(Lcom/adguard/android/model/Card;Lcom/adguard/android/ui/fragment/HomeFragment;LN4/P$b;LN4/e0$a;Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
