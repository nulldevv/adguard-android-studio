.class public final Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$b;
.super Lkotlin/jvm/internal/r;
.source "OnboardingAnnoyancesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/android/ui/viewmodel/onboarding/a$a;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lcom/adguard/android/ui/viewmodel/onboarding/a$a;",
        "config",
        "Le7/E;",
        "b",
        "(Lcom/adguard/android/ui/viewmodel/onboarding/a$a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$b;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Lcom/adguard/android/ui/viewmodel/onboarding/a$a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$b;->c(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Lcom/adguard/android/ui/viewmodel/onboarding/a$a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Lcom/adguard/android/ui/viewmodel/onboarding/a$a;Landroid/view/View;)V
    .locals 11

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$config"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lz/d;->EnableAnnoyanceBlockingClick:Lz/d;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;->P()Lz/e;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, v1, v2}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a$a;->b()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {p0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->C()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance v1, LC5/c;

    .line 43
    .line 44
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-direct {v1, v0}, LC5/c;-><init>(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a$a;->b()Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a$a;->a()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;->M(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;)Lp0/a;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-static {p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    new-instance v6, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$b$a;

    .line 67
    .line 68
    invoke-direct {v6, p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$b$a;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;)V

    .line 69
    .line 70
    .line 71
    new-instance v8, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$b$b;

    .line 72
    .line 73
    invoke-direct {v8, p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$b$b;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;)V

    .line 74
    .line 75
    .line 76
    const/16 v9, 0x40

    .line 77
    .line 78
    const/4 v10, 0x0

    .line 79
    const/4 v7, 0x0

    .line 80
    move-object v0, p0

    .line 81
    move-object v5, p2

    .line 82
    invoke-static/range {v0 .. v10}, Lu2/g;->f(Lu2/f;LC5/c;Ljava/util/List;Ljava/lang/String;Lp0/a;Landroid/view/View;Lt7/a;Lt7/a;Lt7/a;ILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :goto_0
    return-void
.end method


# virtual methods
.method public final b(Lcom/adguard/android/ui/viewmodel/onboarding/a$a;)V
    .locals 3

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$b;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;

    .line 7
    .line 8
    invoke-virtual {v0}, LU1/a;->F()Landroid/widget/Button;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$b;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;

    .line 15
    .line 16
    new-instance v2, LU1/c;

    .line 17
    .line 18
    invoke-direct {v2, v1, p1}, LU1/c;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;Lcom/adguard/android/ui/viewmodel/onboarding/a$a;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/android/ui/viewmodel/onboarding/a$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment$b;->b(Lcom/adguard/android/ui/viewmodel/onboarding/a$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
