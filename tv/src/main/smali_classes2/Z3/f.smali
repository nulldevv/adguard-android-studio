.class public final synthetic LZ3/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:Landroid/widget/FrameLayout;

.field public final synthetic f:Landroid/widget/FrameLayout;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFLandroid/widget/FrameLayout;Landroid/widget/FrameLayout;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LZ3/f;->a:J

    .line 5
    .line 6
    iput-object p3, p0, LZ3/f;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 7
    .line 8
    iput p4, p0, LZ3/f;->c:F

    .line 9
    .line 10
    iput p5, p0, LZ3/f;->d:F

    .line 11
    .line 12
    iput-object p6, p0, LZ3/f;->e:Landroid/widget/FrameLayout;

    .line 13
    .line 14
    iput-object p7, p0, LZ3/f;->f:Landroid/widget/FrameLayout;

    .line 15
    .line 16
    iput p8, p0, LZ3/f;->g:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 9

    .line 1
    iget-wide v0, p0, LZ3/f;->a:J

    .line 2
    .line 3
    iget-object v2, p0, LZ3/f;->b:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 4
    .line 5
    iget v3, p0, LZ3/f;->c:F

    .line 6
    .line 7
    iget v4, p0, LZ3/f;->d:F

    .line 8
    .line 9
    iget-object v5, p0, LZ3/f;->e:Landroid/widget/FrameLayout;

    .line 10
    .line 11
    iget-object v6, p0, LZ3/f;->f:Landroid/widget/FrameLayout;

    .line 12
    .line 13
    iget v7, p0, LZ3/f;->g:I

    .line 14
    .line 15
    move-object v8, p1

    .line 16
    invoke-static/range {v0 .. v8}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->b(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFLandroid/widget/FrameLayout;Landroid/widget/FrameLayout;ILandroid/animation/ValueAnimator;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
