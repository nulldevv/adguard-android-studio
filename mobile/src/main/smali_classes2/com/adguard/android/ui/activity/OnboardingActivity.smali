.class public final Lcom/adguard/android/ui/activity/OnboardingActivity;
.super LZ4/l;
.source "OnboardingActivity.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/activity/OnboardingActivity$a;,
        Lcom/adguard/android/ui/activity/OnboardingActivity$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/OnboardingActivity;",
        "LZ4/l;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Le7/E;",
        "r",
        "(Landroid/os/Bundle;)V",
        "",
        "navGraphId",
        "Q",
        "(I)V",
        "Lcom/adguard/android/ui/viewmodel/onboarding/a;",
        "v",
        "Le7/g;",
        "R",
        "()Lcom/adguard/android/ui/viewmodel/onboarding/a;",
        "vm",
        "w",
        "a",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final w:Lcom/adguard/android/ui/activity/OnboardingActivity$a;


# instance fields
.field public final v:Le7/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/activity/OnboardingActivity$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/OnboardingActivity$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/activity/OnboardingActivity;->w:Lcom/adguard/android/ui/activity/OnboardingActivity$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    sget v0, Le/i;->e:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-direct {p0, v0, v1, v2, v3}, LZ4/l;-><init>(IIILkotlin/jvm/internal/h;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/adguard/android/ui/activity/OnboardingActivity$c;

    .line 10
    .line 11
    invoke-direct {v0, v3}, Lcom/adguard/android/ui/activity/OnboardingActivity$c;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v1, Landroidx/lifecycle/ViewModelLazy;

    .line 15
    .line 16
    const-class v2, Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 17
    .line 18
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v4, Lcom/adguard/android/ui/activity/OnboardingActivity$d;

    .line 23
    .line 24
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/activity/OnboardingActivity$d;-><init>(Landroidx/activity/ComponentActivity;)V

    .line 25
    .line 26
    .line 27
    new-instance v5, Lcom/adguard/android/ui/activity/OnboardingActivity$e;

    .line 28
    .line 29
    invoke-direct {v5, v3, p0}, Lcom/adguard/android/ui/activity/OnboardingActivity$e;-><init>(Lt7/a;Landroidx/activity/ComponentActivity;)V

    .line 30
    .line 31
    .line 32
    invoke-direct {v1, v2, v4, v0, v5}, Landroidx/lifecycle/ViewModelLazy;-><init>(Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)V

    .line 33
    .line 34
    .line 35
    iput-object v1, p0, Lcom/adguard/android/ui/activity/OnboardingActivity;->v:Le7/g;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public Q(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getNavInflater()Landroidx/navigation/NavInflater;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1, p1}, Landroidx/navigation/NavInflater;->inflate(I)Landroidx/navigation/NavGraph;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/OnboardingActivity;->R()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->w()Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sget-object v2, Lcom/adguard/android/ui/activity/OnboardingActivity$b;->a:[I

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    aget v1, v2, v1

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eq v1, v2, :cond_2

    .line 33
    .line 34
    const/4 v2, 0x2

    .line 35
    if-eq v1, v2, :cond_1

    .line 36
    .line 37
    const/4 v2, 0x3

    .line 38
    if-ne v1, v2, :cond_0

    .line 39
    .line 40
    sget v1, Le/f;->d7:I

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    new-instance p1, Le7/l;

    .line 44
    .line 45
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 46
    .line 47
    .line 48
    throw p1

    .line 49
    :cond_1
    sget v1, Le/f;->c7:I

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    sget v1, Le/f;->d7:I

    .line 53
    .line 54
    :goto_0
    invoke-virtual {p1, v1}, Landroidx/navigation/NavGraph;->setStartDestination(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, p1}, Landroidx/navigation/NavController;->setGraph(Landroidx/navigation/NavGraph;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    return-void
.end method

.method public final R()Lcom/adguard/android/ui/viewmodel/onboarding/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/OnboardingActivity;->v:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public r(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, LT4/d;->r(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/OnboardingActivity;->R()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->Base:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->getCode()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const-string v2, "display_strategy_code"

    .line 19
    .line 20
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-virtual {p1, v0}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->S(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/OnboardingActivity;->R()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const-string v1, "navigated_from_preferences"

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    invoke-virtual {p1, v0}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->N(Z)V

    .line 43
    .line 44
    .line 45
    sget p1, Le/g;->O4:I

    .line 46
    .line 47
    invoke-virtual {p0, p1}, LT4/d;->setContentView(I)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
