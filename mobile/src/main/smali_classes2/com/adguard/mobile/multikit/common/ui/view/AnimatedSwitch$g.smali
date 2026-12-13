.class public final Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$g;
.super Lkotlin/jvm/internal/r;
.source "AnimatedSwitch.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->y(Ll5/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$g;->e:Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$g;->e:Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;

    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->getAnimationStrategy$common_release()Ll5/e;

    move-result-object v1

    invoke-virtual {v1}, Ll5/e;->c()F

    move-result v1

    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;F)F

    move-result v1

    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$g;->e:Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;

    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->getAnimationStrategy$common_release()Ll5/e;

    move-result-object v3

    invoke-virtual {v3}, Ll5/e;->a()F

    move-result v3

    invoke-static {v2, v3}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;F)F

    move-result v2

    new-instance v3, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$g$a;

    iget-object v4, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$g;->e:Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;

    invoke-direct {v3, v4}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$g$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V

    invoke-static {v0, v1, v2, v3}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->f(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;FFLt7/a;)Landroid/animation/ValueAnimator;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->h(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Landroid/animation/ValueAnimator;)V

    return-void
.end method
