.class public final Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$c;
.super Lkotlin/jvm/internal/r;
.source "OnboardingSecurityFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;->T(Z)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$c;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 10

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$c;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;

    invoke-virtual {v0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->v()Z

    move-result v0

    if-nez v0, :cond_1

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$c;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v2

    if-nez v2, :cond_0

    return-void

    .line 4
    :cond_0
    sget-object v1, Lg5/k;->a:Lg5/k;

    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$c;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;

    .line 5
    const-string v3, "promo_shown"

    const/4 v5, 0x1

    invoke-virtual {v4, v3, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 6
    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;->Q()Lz/e;

    move-result-object v0

    invoke-static {v4, v0}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 7
    sget-object v0, Le7/E;->a:Le7/E;

    const/16 v8, 0x38

    const/4 v9, 0x0

    .line 8
    const-class v3, Lcom/adguard/android/ui/activity/PromoActivity;

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v1 .. v9}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 9
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$c;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    :cond_2
    return-void
.end method
