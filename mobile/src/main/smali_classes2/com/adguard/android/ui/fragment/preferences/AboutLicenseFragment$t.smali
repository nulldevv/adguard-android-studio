.class public final Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;
.super Lkotlin/jvm/internal/r;
.source "AboutLicenseFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->Q0(LI2/b$d$d$i;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

.field public final synthetic i:LI2/b$d$d$i;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;LI2/b$d$d$i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->i:LI2/b$d$d$i;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->M(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;->e()V

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->K(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)V

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->i:LI2/b$d$d$i;

    invoke-virtual {v1}, LI2/b$d$d$i;->g()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->S(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->i:LI2/b$d$d$i;

    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->T(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;LI2/b$d$d;)V

    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->i:LI2/b$d$d$i;

    invoke-virtual {v1}, LI2/b$d$d$i;->h()LN0/k$m;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->I(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;LN0/k$m;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->L(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;)V

    return-void

    .line 7
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$d;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->i:LI2/b$d$d$i;

    invoke-virtual {v2}, LI2/b$d$d$i;->e()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$d;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->V(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;)V

    .line 8
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->i:LI2/b$d$d$i;

    invoke-virtual {v1}, LI2/b$d$d$i;->i()Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v1, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d$b;->a:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d$b;

    goto :goto_0

    :cond_2
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d$d;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->i:LI2/b$d$d$i;

    invoke-virtual {v2}, LI2/b$d$d$i;->j()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d$d;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->W(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$d;)V

    .line 9
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    sget-object v1, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b$b;->a:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b$b;

    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->U(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$b;)V

    .line 10
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->i:LI2/b$d$d$i;

    invoke-virtual {v1}, LI2/b$d$d$i;->a()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->i:LI2/b$d$d$i;

    invoke-virtual {v2}, LI2/b$d$d$i;->f()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->R(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->e:Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$t;->i:LI2/b$d$d$i;

    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;->X(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;LI2/b$d$d;)V

    return-void
.end method
