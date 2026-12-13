.class public final Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;
.super LU1/a;
.source "OnboardingYoutubeFragment.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J!\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0003\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;",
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
        "N",
        "()Lz/e;",
        "onResume",
        "P",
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
    sget v0, Le/g;->l1:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, LU1/a;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic L(Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;->O(Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final O(Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;->P()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public N()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->TuneAppYoutubeAdBlockingScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final P()V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment$a;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LU1/a;->I(Lt7/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;->N()Lz/e;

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
    sget v0, Le/k;->q:I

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
    new-instance p2, LU1/x;

    .line 16
    .line 17
    invoke-direct {p2, p0}, LU1/x;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingYoutubeFragment;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/4 p2, 0x1

    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
