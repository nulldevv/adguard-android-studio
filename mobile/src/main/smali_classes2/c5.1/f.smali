.class public final synthetic Lc5/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

.field public final synthetic c:Landroid/widget/FrameLayout;

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:F


# direct methods
.method public synthetic constructor <init>(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/widget/FrameLayout;FFF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lc5/f;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lc5/f;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 7
    .line 8
    iput-object p4, p0, Lc5/f;->c:Landroid/widget/FrameLayout;

    .line 9
    .line 10
    iput p5, p0, Lc5/f;->d:F

    .line 11
    .line 12
    iput p6, p0, Lc5/f;->e:F

    .line 13
    .line 14
    iput p7, p0, Lc5/f;->f:F

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 8

    .line 1
    iget-wide v0, p0, Lc5/f;->a:J

    .line 2
    .line 3
    iget-object v2, p0, Lc5/f;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 4
    .line 5
    iget-object v3, p0, Lc5/f;->c:Landroid/widget/FrameLayout;

    .line 6
    .line 7
    iget v4, p0, Lc5/f;->d:F

    .line 8
    .line 9
    iget v5, p0, Lc5/f;->e:F

    .line 10
    .line 11
    iget v6, p0, Lc5/f;->f:F

    .line 12
    .line 13
    move-object v7, p1

    .line 14
    invoke-static/range {v0 .. v7}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->a(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/widget/FrameLayout;FFFLandroid/animation/ValueAnimator;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
