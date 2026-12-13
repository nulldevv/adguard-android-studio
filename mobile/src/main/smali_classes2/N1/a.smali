.class public final synthetic LN1/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/core/splashscreen/SplashScreen$KeepOnScreenCondition;


# instance fields
.field public final synthetic a:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;


# direct methods
.method public synthetic constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN1/a;->a:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final shouldKeepOnScreen()Z
    .locals 1

    .line 1
    iget-object v0, p0, LN1/a;->a:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 2
    .line 3
    invoke-static {v0}, LN1/c;->r(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
