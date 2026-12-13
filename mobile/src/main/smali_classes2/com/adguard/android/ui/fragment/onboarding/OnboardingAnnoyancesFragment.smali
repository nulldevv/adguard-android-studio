.class public final Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;
.super LU1/a;
.source "OnboardingAnnoyancesFragment.kt"

# interfaces
.implements Lu2/f;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;",
        "LU1/a;",
        "Lu2/f;",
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
        "P",
        "()Lz/e;",
        "onResume",
        "",
        "blockAnnoyances",
        "S",
        "(Z)V",
        "Lp0/a;",
        "s",
        "Le7/g;",
        "Q",
        "()Lp0/a;",
        "localizationManager",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final s:Le7/g;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    sget v0, Le/g;->d1:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, LU1/a;-><init>(I)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 7
    .line 8
    new-instance v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$e;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$e;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;->s:Le7/g;

    .line 19
    .line 20
    return-void
.end method

.method public static synthetic L(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;->R(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;)Lp0/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;->Q()Lp0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;->S(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final R(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, Lz/d;->SkipAnnoyanceBlockingClick:Lz/d;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;->P()Lz/e;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p1, v0, v1}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;->S(Z)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public P()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->TuneAppAnnoyanceBlockingScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Q()Lp0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;->s:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lp0/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final S(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->J(Z)V

    .line 6
    .line 7
    .line 8
    new-instance p1, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$d;

    .line 9
    .line 10
    invoke-direct {p1, p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$d;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, LU1/a;->I(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;->P()Lz/e;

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
    sget v0, Le/k;->a:I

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
    .locals 3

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
    invoke-virtual {p0}, LU1/a;->E()Landroid/widget/Button;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    new-instance p2, LU1/b;

    .line 16
    .line 17
    invoke-direct {p2, p0}, LU1/b;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;)V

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
    invoke-virtual {p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->B()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->r()Lg5/l;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    const-string v0, "getViewLifecycleOwner(...)"

    .line 43
    .line 44
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    new-instance v1, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$a;

    .line 48
    .line 49
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$a;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;)V

    .line 50
    .line 51
    .line 52
    new-instance v2, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$c;

    .line 53
    .line 54
    invoke-direct {v2, v1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$c;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, p2, v2}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->m()Lg5/l;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    new-instance v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$b;

    .line 76
    .line 77
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$b;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;)V

    .line 78
    .line 79
    .line 80
    new-instance v1, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$c;

    .line 81
    .line 82
    invoke-direct {v1, v0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$c;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, p2, v1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    const/4 p2, 0x1

    .line 93
    const/4 v0, 0x0

    .line 94
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    return-void
.end method
