.class public abstract LC1/c;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "BaseSplashActivity.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC1/c$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008&\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0014\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u0003J\u001f\u0010\u0010\u001a\u00020\u00082\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00082\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u001b\u0010\r\u001a\u00020\u000c8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u0017\u001a\u0004\u0008\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008 \u0010\u0017\u001a\u0004\u0008!\u0010\"R\u0016\u0010&\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010%R\u0014\u0010)\u001a\u00020\u000e8$X\u00a4\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\'\u0010(\u00a8\u0006,"
    }
    d2 = {
        "LC1/c;",
        "Landroidx/appcompat/app/AppCompatActivity;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "w",
        "()Landroid/os/Bundle;",
        "savedInstanceState",
        "Lm6/E;",
        "onCreate",
        "(Landroid/os/Bundle;)V",
        "onResume",
        "LZ1/b;",
        "viewModel",
        "",
        "recreated",
        "q",
        "(LZ1/b;Z)V",
        "LZ1/a;",
        "step",
        "r",
        "(LZ1/a;)V",
        "e",
        "Lm6/g;",
        "v",
        "()LZ1/b;",
        "LD1/b;",
        "i",
        "s",
        "()LD1/b;",
        "redirector",
        "Lp2/M;",
        "j",
        "u",
        "()Lp2/M;",
        "threading",
        "k",
        "Z",
        "stepExecuted",
        "t",
        "()Z",
        "systemSplashShown",
        "l",
        "a",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final l:LC1/c$a;

.field public static final m:LF2/n;


# instance fields
.field public final e:Lm6/g;

.field public final i:Lm6/g;

.field public final j:Lm6/g;

.field public k:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LC1/c$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LC1/c$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LC1/c;->l:LC1/c$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-string v1, "SplashActivity"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LF2/q;->a(Ljava/lang/String;)LF2/n;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, LC1/c;->m:LF2/n;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 5
    .line 6
    new-instance v0, LC1/c$g;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, LC1/c$g;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, LC1/c;->e:Lm6/g;

    .line 17
    .line 18
    new-instance v0, LC1/c$h;

    .line 19
    .line 20
    invoke-direct {v0, v1}, LC1/c$h;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, LC1/c;->i:Lm6/g;

    .line 28
    .line 29
    new-instance v0, LC1/c$i;

    .line 30
    .line 31
    invoke-direct {v0, v1}, LC1/c$i;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, LC1/c;->j:Lm6/g;

    .line 39
    .line 40
    return-void
.end method

.method public static synthetic j(Lkotlin/jvm/internal/F;Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;Landroidx/core/splashscreen/SplashScreenViewProvider;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LC1/c;->y(Lkotlin/jvm/internal/F;Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;Landroidx/core/splashscreen/SplashScreenViewProvider;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)Z
    .locals 0

    .line 1
    invoke-static {p0}, LC1/c;->x(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic l(LC1/c;LZ1/b;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LC1/c;->q(LZ1/b;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic m(LC1/c;LZ1/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC1/c;->r(LZ1/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic n()LF2/n;
    .locals 1

    .line 1
    sget-object v0, LC1/c;->m:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic o(LC1/c;)LD1/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, LC1/c;->s()LD1/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic p(LC1/c;)LZ1/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, LC1/c;->v()LZ1/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final x(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/lottie/LottieAnimationView;->getComposition()Lcom/airbnb/lottie/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    :goto_0
    return p0
.end method

.method public static final y(Lkotlin/jvm/internal/F;Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;Landroidx/core/splashscreen/SplashScreenViewProvider;)V
    .locals 1

    .line 1
    const-string v0, "$splashScreenView"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "it"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Landroidx/core/splashscreen/SplashScreenViewProvider;->getView()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iput-object p2, p0, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;->G()V

    .line 18
    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    sget-object v0, Ln2/a;->a:Ln2/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ln2/a;->h()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    sget-object v1, Landroidx/core/splashscreen/SplashScreen;->Companion:Landroidx/core/splashscreen/SplashScreen$Companion;

    .line 10
    .line 11
    invoke-virtual {v1, p0}, Landroidx/core/splashscreen/SplashScreen$Companion;->installSplashScreen(Landroid/app/Activity;)Landroidx/core/splashscreen/SplashScreen;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 18
    .line 19
    .line 20
    sget v2, Le/f;->a:I

    .line 21
    .line 22
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Lkotlin/jvm/internal/F;

    .line 26
    .line 27
    invoke-direct {v2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 28
    .line 29
    .line 30
    sget v3, Le/e;->T0:I

    .line 31
    .line 32
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 37
    .line 38
    sget v4, Le/i;->b:I

    .line 39
    .line 40
    invoke-virtual {v3, v4}, Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;->setAnimation(I)V

    .line 41
    .line 42
    .line 43
    new-instance v4, LC1/c$d;

    .line 44
    .line 45
    invoke-direct {v4, v2}, LC1/c$d;-><init>(Lkotlin/jvm/internal/F;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3, v4}, Lcom/airbnb/lottie/LottieAnimationView;->g(Landroid/animation/Animator$AnimatorListener;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, LC1/c;->t()Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-eqz v4, :cond_3

    .line 56
    .line 57
    if-nez v1, :cond_1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    invoke-virtual {v0}, Ln2/a;->i()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_2

    .line 65
    .line 66
    new-instance v0, LC1/a;

    .line 67
    .line 68
    invoke-direct {v0, v3}, LC1/a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v0}, Landroidx/core/splashscreen/SplashScreen;->setKeepOnScreenCondition(Landroidx/core/splashscreen/SplashScreen$KeepOnScreenCondition;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3}, Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;->G()V

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_2
    new-instance v0, LC1/b;

    .line 79
    .line 80
    invoke-direct {v0, v2, v3}, LC1/b;-><init>(Lkotlin/jvm/internal/F;Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1, v0}, Landroidx/core/splashscreen/SplashScreen;->setOnExitAnimationListener(Landroidx/core/splashscreen/SplashScreen$OnExitAnimationListener;)V

    .line 84
    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_3
    :goto_1
    invoke-virtual {v3}, Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;->G()V

    .line 88
    .line 89
    .line 90
    :goto_2
    invoke-virtual {p0}, LC1/c;->u()Lp2/M;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-interface {v0}, Lp2/M;->getBackground()Lp2/O;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    new-instance v1, LC1/c$e;

    .line 99
    .line 100
    invoke-direct {v1, p0, p1}, LC1/c$e;-><init>(LC1/c;Landroid/os/Bundle;)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 104
    .line 105
    .line 106
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, v1}, Landroidx/core/view/WindowCompat;->setDecorFitsSystemWindows(Landroid/view/Window;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final q(LZ1/b;Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p1}, LZ1/b;->o()Lc4/h;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, LC1/c$b;

    .line 19
    .line 20
    invoke-direct {v1, p0}, LC1/c$b;-><init>(LC1/c;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, LC1/c$f;

    .line 24
    .line 25
    invoke-direct {v2, v1}, LC1/c$f;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p0, v2}, Lc4/h;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 29
    .line 30
    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    invoke-virtual {p1}, LZ1/b;->m()Z

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    if-eqz p2, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, LZ1/b;->n()LZ1/a;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0, p1}, LC1/c;->r(LZ1/a;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-virtual {p1}, LZ1/b;->u()V

    .line 50
    .line 51
    .line 52
    :cond_2
    :goto_0
    return-void
.end method

.method public final r(LZ1/a;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, LC1/c;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LC1/c;->k:Z

    .line 8
    .line 9
    invoke-virtual {p0}, LC1/c;->u()Lp2/M;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Lp2/M;->getBackground()Lp2/O;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, LC1/c$c;

    .line 18
    .line 19
    invoke-direct {v1, p1, p0}, LC1/c$c;-><init>(LZ1/a;LC1/c;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final s()LD1/b;
    .locals 1

    .line 1
    iget-object v0, p0, LC1/c;->i:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LD1/b;

    .line 8
    .line 9
    return-object v0
.end method

.method public abstract t()Z
.end method

.method public final u()Lp2/M;
    .locals 1

    .line 1
    iget-object v0, p0, LC1/c;->j:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lp2/M;

    .line 8
    .line 9
    return-object v0
.end method

.method public final v()LZ1/b;
    .locals 1

    .line 1
    iget-object v0, p0, LC1/c;->e:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LZ1/b;

    .line 8
    .line 9
    return-object v0
.end method

.method public w()Landroid/os/Bundle;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
