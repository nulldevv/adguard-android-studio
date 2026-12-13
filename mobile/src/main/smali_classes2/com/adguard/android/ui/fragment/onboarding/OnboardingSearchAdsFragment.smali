.class public final Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;
.super LU1/a;
.source "OnboardingSearchAdsFragment.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J!\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;",
        "LU1/a;",
        "<init>",
        "()V",
        "Landroid/view/View;",
        "view",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Le7/E;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "Lz/e;",
        "O",
        "()Lz/e;",
        "onResume",
        "",
        "filterSearchAds",
        "R",
        "(Z)V",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    sget v0, Le/g;->g1:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, LU1/a;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic L(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;->Q(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;->P(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final P(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;->R(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static final Q(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;->R(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public O()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->TuneAppAdBlockingScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final R(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->M(Z)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    sget-object p1, Lz/d;->EnableAdBlockingClick:Lz/d;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object p1, Lz/d;->SkipAdBlockingClick:Lz/d;

    .line 18
    .line 19
    :goto_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;->O()Lz/e;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, p1, v1}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 24
    .line 25
    .line 26
    new-instance p1, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment$a;

    .line 27
    .line 28
    invoke-direct {p1, p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1}, LU1/a;->I(Lt7/a;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;->O()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public onResume()V
    .locals 1

    .line 1
    sget v0, Le/k;->l:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LU1/a;->J(I)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, LU1/a;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, LU1/a;->F()Landroid/widget/Button;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    new-instance p2, LU1/j;

    .line 16
    .line 17
    invoke-direct {p2, p0}, LU1/j;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0}, LU1/a;->E()Landroid/widget/Button;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    new-instance p2, LU1/k;

    .line 30
    .line 31
    invoke-direct {p2, p0}, LU1/k;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSearchAdsFragment;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    invoke-virtual {p0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const/4 p2, 0x1

    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method
