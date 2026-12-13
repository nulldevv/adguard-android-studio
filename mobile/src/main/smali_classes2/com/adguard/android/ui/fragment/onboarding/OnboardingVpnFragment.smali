.class public final Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;
.super LU1/a;
.source "OnboardingVpnFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0003R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u0016\u001a\u0004\u0008\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008 \u0010!\u00a8\u0006%"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;",
        "LU1/a;",
        "<init>",
        "()V",
        "Le7/E;",
        "onResume",
        "Landroid/view/View;",
        "view",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "Lz/e;",
        "W",
        "()Lz/e;",
        "Lcom/adguard/android/ui/viewmodel/onboarding/a$b;",
        "configuration",
        "Y",
        "(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;)V",
        "U",
        "Lm3/e;",
        "s",
        "Le7/g;",
        "A",
        "()Lm3/e;",
        "bus",
        "Lm3/N;",
        "t",
        "X",
        "()Lm3/N;",
        "threading",
        "",
        "u",
        "Z",
        "createVpnButtonApplied",
        "v",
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
.field public static final v:Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$a;

.field public static final w:LC3/n;


# instance fields
.field public final s:Le7/g;

.field public final t:Le7/g;

.field public u:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->v:Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->w:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    sget v0, Le/g;->j1:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, LU1/a;-><init>(I)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 7
    .line 8
    new-instance v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$g;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$g;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->s:Le7/g;

    .line 19
    .line 20
    new-instance v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$h;

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$h;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->t:Le7/g;

    .line 30
    .line 31
    return-void
.end method

.method private final A()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->s:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public static synthetic L(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->a0(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroidx/fragment/app/FragmentActivity;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->V(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroidx/fragment/app/FragmentActivity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic N(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->Z(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->U()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic P(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;)Lm3/e;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->A()Lm3/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic Q()LC3/n;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->w:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic R(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Lcom/adguard/android/ui/viewmodel/onboarding/a$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->Y(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic S(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic T(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->u:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final V(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroidx/fragment/app/FragmentActivity;)V
    .locals 7

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$activity"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, Lh5/a;->a:Lh5/a;

    .line 12
    .line 13
    invoke-virtual {p0}, LU1/a;->F()Landroid/widget/Button;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0}, LU1/a;->E()Landroid/widget/Button;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const/4 v3, 0x2

    .line 22
    new-array v3, v3, [Landroid/view/View;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    aput-object v0, v3, v4

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    aput-object v2, v3, v0

    .line 29
    .line 30
    invoke-virtual {p0}, LU1/a;->G()Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    new-array v0, v0, [Landroid/view/View;

    .line 35
    .line 36
    aput-object v2, v0, v4

    .line 37
    .line 38
    new-instance v6, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$b;

    .line 39
    .line 40
    invoke-direct {v6, p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$b;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;)V

    .line 41
    .line 42
    .line 43
    const/4 v4, 0x1

    .line 44
    const/4 v5, 0x0

    .line 45
    move-object v2, v3

    .line 46
    move v3, v4

    .line 47
    move-object v4, v0

    .line 48
    invoke-virtual/range {v1 .. v6}, Lh5/a;->o([Landroid/view/View;Z[Landroid/view/View;ZLt7/a;)Landroid/animation/Animator;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->D(Landroid/content/Context;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method private final X()Lm3/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->t:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/N;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final Z(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->U()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final a0(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroid/view/View;)V
    .locals 1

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
    iput-boolean p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->u:Z

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->X()Lm3/N;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Lm3/N;->getBackground()Lm3/P;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$e;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$e;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, v0}, Lm3/P;->d(Lt7/a;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final U()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v1, LU1/p;

    .line 9
    .line 10
    invoke-direct {v1, p0, v0}, LU1/p;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;Landroidx/fragment/app/FragmentActivity;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public W()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->AllowLocalVpn:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Y(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$c;-><init>(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;)V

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->W()Lz/e;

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
    sget v0, Le/k;->p:I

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
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->u:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;->U()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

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
    invoke-virtual {p0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->y()Lg5/l;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const-string v0, "getViewLifecycleOwner(...)"

    .line 22
    .line 23
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$d;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$d;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;)V

    .line 29
    .line 30
    .line 31
    new-instance v1, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$f;

    .line 32
    .line 33
    invoke-direct {v1, v0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment$f;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p2, v1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, LU1/a;->E()Landroid/widget/Button;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    new-instance p2, LU1/q;

    .line 46
    .line 47
    invoke-direct {p2, p0}, LU1/q;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    invoke-virtual {p0}, LU1/a;->F()Landroid/widget/Button;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-eqz p1, :cond_1

    .line 58
    .line 59
    new-instance p2, LU1/r;

    .line 60
    .line 61
    invoke-direct {p2, p0}, LU1/r;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    invoke-virtual {p0}, LU1/a;->H()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const/4 p2, 0x1

    .line 72
    const/4 v0, 0x0

    .line 73
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method
