.class public final Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;
.super Ljava/lang/Object;
.source "StoriesPagerContainer.kt"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->G(FLB6/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u0017\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0006\u00a8\u0006\n"
    }
    d2 = {
        "com/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k",
        "Landroid/animation/Animator$AnimatorListener;",
        "Landroid/animation/Animator;",
        "animation",
        "Lm6/E;",
        "onAnimationEnd",
        "(Landroid/animation/Animator;)V",
        "onAnimationCancel",
        "onAnimationStart",
        "onAnimationRepeat",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/D;

.field public final synthetic b:J

.field public final synthetic c:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

.field public final synthetic d:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "Lm6/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/D;JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;LB6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/D;",
            "J",
            "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->a:Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->b:J

    .line 4
    .line 5
    iput-object p4, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->c:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 6
    .line 7
    iput-object p5, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->d:LB6/a;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 4

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->a:Lkotlin/jvm/internal/D;

    .line 7
    .line 8
    iget-boolean v0, v0, Lkotlin/jvm/internal/D;->e:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->b:J

    .line 13
    .line 14
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->c:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 15
    .line 16
    invoke-static {v2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->i(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)J

    .line 17
    .line 18
    .line 19
    move-result-wide v2

    .line 20
    cmp-long v0, v0, v2

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->c:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->c:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 31
    .line 32
    const/high16 v1, 0x3f800000    # 1.0f

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->onAnimationEnd(Landroid/animation/Animator;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 4

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->a:Lkotlin/jvm/internal/D;

    .line 7
    .line 8
    iget-boolean p1, p1, Lkotlin/jvm/internal/D;->e:Z

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->b:J

    .line 13
    .line 14
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->c:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->i(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)J

    .line 17
    .line 18
    .line 19
    move-result-wide v2

    .line 20
    cmp-long p1, v0, v2

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->a:Lkotlin/jvm/internal/D;

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p1, Lkotlin/jvm/internal/D;->e:Z

    .line 28
    .line 29
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->c:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-static {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/animation/ValueAnimator;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->c:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->h(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;->d:LB6/a;

    .line 41
    .line 42
    invoke-interface {p1}, LB6/a;->invoke()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
