.class public final synthetic LC1/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/core/splashscreen/SplashScreen$OnExitAnimationListener;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/F;

.field public final synthetic b:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/F;Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC1/b;->a:Lkotlin/jvm/internal/F;

    .line 5
    .line 6
    iput-object p2, p0, LC1/b;->b:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onSplashScreenExit(Landroidx/core/splashscreen/SplashScreenViewProvider;)V
    .locals 2

    .line 1
    iget-object v0, p0, LC1/b;->a:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iget-object v1, p0, LC1/b;->b:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, LC1/c;->j(Lkotlin/jvm/internal/F;Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;Landroidx/core/splashscreen/SplashScreenViewProvider;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
