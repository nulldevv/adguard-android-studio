.class public final Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;
.super Lkotlin/jvm/internal/r;
.source "OnboardingVpnFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->Y(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/viewmodel/onboarding/a$b;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;->e:Lcom/adguard/android/ui/viewmodel/onboarding/a$b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;->i:Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;->e:Lcom/adguard/android/ui/viewmodel/onboarding/a$b;

    invoke-virtual {v0}, Lcom/adguard/android/ui/viewmodel/onboarding/a$b;->a()Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lk3/a;->a:Lk3/a;

    invoke-virtual {v0}, Lk3/a;->g()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;->i:Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;

    sget v1, Le/f;->b0:I

    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;->i:Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;

    invoke-virtual {v3}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->W()Lz/e;

    move-result-object v3

    invoke-static {v2, v3}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->S(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;ILandroid/os/Bundle;)V

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;->i:Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;

    invoke-virtual {v0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->w()Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    move-result-object v0

    sget-object v1, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->Base:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    if-ne v0, v1, :cond_1

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;->i:Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;

    invoke-virtual {v0}, LU1/a;->D()V

    goto :goto_0

    .line 4
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;->i:Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;

    sget v1, Le/f;->c0:I

    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;->i:Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;

    invoke-virtual {v3}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->W()Lz/e;

    move-result-object v3

    invoke-static {v2, v3}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->S(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;ILandroid/os/Bundle;)V

    .line 5
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;->i:Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->T(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Z)V

    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;->i:Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;

    invoke-virtual {v0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->F()V

    return-void
.end method
