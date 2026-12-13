.class public final Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$a$a$a$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "AllowListFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$a$a$a$a$a;->b(LD4/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

.field public final synthetic i:LD4/j;

.field public final synthetic j:Ly4/b;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;LD4/j;Ly4/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$a$a$a$a$a$a;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$a$a$a$a$a$a;->i:LD4/j;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$a$a$a$a$a$a;->j:Ly4/b;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$a$a$a$a$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$a$a$a$a$a$a;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->H(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)LI2/g;

    move-result-object v0

    invoke-virtual {v0}, LI2/g;->m()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$a$a$a$a$a$a;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->F(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)LN4/Q;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LN4/Q;->a()V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$a$a$a$a$a$a;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->M(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)V

    .line 3
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$a$a$a$a$a$a;->i:LD4/j;

    invoke-interface {v0}, LD4/j;->stop()V

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$a$a$a$a$a$a;->j:Ly4/b;

    invoke-interface {v0}, Ly4/d;->dismiss()V

    return-void
.end method
