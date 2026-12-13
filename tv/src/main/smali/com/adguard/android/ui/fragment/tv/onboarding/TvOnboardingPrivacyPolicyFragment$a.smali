.class public final Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment$a;
.super Lkotlin/jvm/internal/r;
.source "TvOnboardingPrivacyPolicyFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/String;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "privacyPolicy",
        "Lm6/E;",
        "a",
        "(Ljava/lang/String;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {v0}, LN5/e;->a(Landroid/content/Context;)LN5/e$a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment$a$a;

    .line 15
    .line 16
    invoke-direct {v1}, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment$a$a;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v1}, LN5/e$a;->a(LN5/i;)LN5/e$a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, LN5/e$a;->build()LN5/e;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment;

    .line 28
    .line 29
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment;->m(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment;)Landroid/widget/TextView;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {v0, p1}, LN5/e;->b(Ljava/lang/String;)Lm8/r;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v0, p1}, LN5/e;->c(Lm8/r;)Landroid/text/Spanned;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment;->m(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment;)Landroid/widget/TextView;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    if-eqz v4, :cond_3

    .line 56
    .line 57
    sget-object v2, Ld4/a;->a:Ld4/a;

    .line 58
    .line 59
    const/4 v6, 0x4

    .line 60
    const/4 v7, 0x0

    .line 61
    const/4 v5, 0x0

    .line 62
    invoke-static/range {v2 .. v7}, Ld4/a;->o(Ld4/a;Landroid/view/View;Landroid/view/View;LB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 63
    .line 64
    .line 65
    :cond_3
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingPrivacyPolicyFragment$a;->a(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
