.class public final Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;
.super Landroid/widget/FrameLayout;
.source "StoriesPagerContainer.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$a;,
        Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;,
        Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;,
        Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0018\u0000 X2\u00020\u0001:\u0003qrsB\'\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ%\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000b2\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u001cH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\"\u0010!J\u000f\u0010#\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008#\u0010!J\u0017\u0010$\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008$\u0010\u0016J\u001f\u0010\u000c\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\u001aJ\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008%\u0010\u0016J\u000f\u0010&\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008&\u0010!J\u000f\u0010\'\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\'\u0010!J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0002\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010-\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008-\u0010!J\u000f\u0010.\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008.\u0010!J\u0017\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u00080\u0010\u0016J\u0017\u00101\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u00081\u00102J%\u00104\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000b2\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u001cH\u0002\u00a2\u0006\u0004\u00084\u0010\u001fJ\u000f\u00105\u001a\u00020\u000fH\u0014\u00a2\u0006\u0004\u00085\u0010!J\u000f\u00106\u001a\u00020\u000fH\u0014\u00a2\u0006\u0004\u00086\u0010!J\u0015\u00109\u001a\u00020\u000f2\u0006\u00108\u001a\u000207\u00a2\u0006\u0004\u00089\u0010:J\u000f\u0010;\u001a\u00020\u000fH\u0014\u00a2\u0006\u0004\u0008;\u0010!J\u0015\u0010=\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\r\u00a2\u0006\u0004\u0008=\u00102J\u0015\u0010>\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\r\u00a2\u0006\u0004\u0008>\u00102J\u000f\u0010?\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008?\u0010@J\u000f\u0010A\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008A\u0010@J\u0017\u0010D\u001a\u00020\r2\u0006\u0010C\u001a\u00020BH\u0016\u00a2\u0006\u0004\u0008D\u0010EJ\u0017\u0010G\u001a\u00020\r2\u0006\u0010F\u001a\u00020BH\u0016\u00a2\u0006\u0004\u0008G\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010IR\u0016\u0010O\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u0014\u0010R\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR\u0016\u0010Y\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\u0016\u0010Z\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010XR\u0016\u0010[\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010XR\u0016\u0010\\\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u0010XR\u0016\u0010]\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010NR\u0016\u0010^\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010NR\u0016\u0010_\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010NR\u0016\u0010`\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010QR\u0016\u0010a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\"\u0010QR\u0016\u0010b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010QR\u0016\u0010c\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008 \u0010XR\u0018\u0010f\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010eR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010eR\u0018\u0010i\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010hR\u0016\u0010k\u001a\u00020*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u0010jR\u0016\u0010l\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010NR\u0016\u0010m\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u0010NR\u0016\u0010o\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008n\u0010QR\u0016\u0010p\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010Q\u00a8\u0006t"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;",
        "Landroid/widget/FrameLayout;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "direction",
        "",
        "x",
        "",
        "canDrag",
        "Lm6/E;",
        "q",
        "(IFZ)V",
        "B",
        "(I)V",
        "deltaX",
        "o",
        "(F)V",
        "velocityX",
        "cancelled",
        "y",
        "(FZ)V",
        "targetX",
        "Lkotlin/Function0;",
        "onEnd",
        "E",
        "(FLB6/a;)V",
        "w",
        "()V",
        "u",
        "C",
        "n",
        "settleBoundaryToPosition",
        "t",
        "v",
        "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;",
        "type",
        "",
        "r",
        "(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;)J",
        "z",
        "s",
        "translationY",
        "p",
        "A",
        "(Z)V",
        "targetY",
        "G",
        "onAttachedToWindow",
        "onFinishInflate",
        "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;",
        "listener",
        "setListener",
        "(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;)V",
        "onDetachedFromWindow",
        "has",
        "setHasPrev",
        "setHasNext",
        "getCurrentPageContainer",
        "()Landroid/widget/FrameLayout;",
        "getAdjacentPageContainer",
        "Landroid/view/MotionEvent;",
        "ev",
        "onInterceptTouchEvent",
        "(Landroid/view/MotionEvent;)Z",
        "event",
        "onTouchEvent",
        "e",
        "Landroid/widget/FrameLayout;",
        "currentPage",
        "i",
        "adjacentPage",
        "j",
        "Z",
        "disposed",
        "k",
        "I",
        "touchSlop",
        "Landroid/view/VelocityTracker;",
        "l",
        "Landroid/view/VelocityTracker;",
        "velocityTracker",
        "m",
        "F",
        "downX",
        "downY",
        "lastX",
        "dragStartY",
        "isDragging",
        "isVerticalDragging",
        "isBoundaryDragging",
        "dragDirection",
        "boundaryDirection",
        "activePointerId",
        "lastVerticalTranslation",
        "Landroid/animation/ValueAnimator;",
        "Landroid/animation/ValueAnimator;",
        "settleAnimator",
        "verticalSettleAnimator",
        "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;",
        "interaction",
        "J",
        "interactionGeneration",
        "hasPrev",
        "hasNext",
        "D",
        "sysLeftEdgePx",
        "sysRightEdgePx",
        "a",
        "b",
        "c",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final F:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$a;


# instance fields
.field public A:J

.field public B:Z

.field public C:Z

.field public D:I

.field public E:I

.field public e:Landroid/widget/FrameLayout;

.field public i:Landroid/widget/FrameLayout;

.field public j:Z

.field public final k:I

.field public l:Landroid/view/VelocityTracker;

.field public m:F

.field public n:F

.field public o:F

.field public p:F

.field public q:Z

.field public r:Z

.field public s:Z

.field public t:I

.field public u:I

.field public v:I

.field public w:F

.field public x:Landroid/animation/ValueAnimator;

.field public y:Landroid/animation/ValueAnimator;

.field public z:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->F:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p1

    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->k:I

    const/4 p1, -0x1

    .line 5
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->v:I

    const/16 p1, 0x18

    int-to-float p1, p1

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p2

    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p2, p1

    float-to-int p2, p2

    iput p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->D:I

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p2

    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, p2

    float-to-int p1, p1

    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->E:I

    .line 8
    new-instance p1, LZ3/c;

    invoke-direct {p1, p0}, LZ3/c;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V

    invoke-static {p0, p1}, Landroidx/core/view/ViewCompat;->setOnApplyWindowInsetsListener(Landroid/view/View;Landroidx/core/view/OnApplyWindowInsetsListener;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const/4 p3, 0x0

    .line 2
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static final D(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/widget/FrameLayout;FFFLandroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$curr"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "animator"

    .line 12
    .line 13
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-wide v0, p2, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:J

    .line 17
    .line 18
    cmp-long p0, p0, v0

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-virtual {p7}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string p1, "null cannot be cast to non-null type kotlin.Float"

    .line 28
    .line 29
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast p0, Ljava/lang/Float;

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    sub-float/2addr p5, p4

    .line 39
    mul-float/2addr p5, p0

    .line 40
    add-float/2addr p4, p5

    .line 41
    invoke-virtual {p3, p4}, Landroid/view/View;->setTranslationX(F)V

    .line 42
    .line 43
    .line 44
    const/high16 p1, 0x3f800000    # 1.0f

    .line 45
    .line 46
    sub-float/2addr p1, p6

    .line 47
    mul-float/2addr p1, p0

    .line 48
    add-float/2addr p6, p1

    .line 49
    invoke-virtual {p3, p6}, Landroid/view/View;->setAlpha(F)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public static final F(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFLandroid/widget/FrameLayout;Landroid/widget/FrameLayout;ILandroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$curr"

    .line 7
    .line 8
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$adj"

    .line 12
    .line 13
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "animator"

    .line 17
    .line 18
    invoke-static {p8, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-wide v0, p2, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:J

    .line 22
    .line 23
    cmp-long p0, p0, v0

    .line 24
    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-virtual {p8}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string p1, "null cannot be cast to non-null type kotlin.Float"

    .line 33
    .line 34
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    check-cast p0, Ljava/lang/Float;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    sub-float/2addr p4, p3

    .line 44
    mul-float/2addr p4, p0

    .line 45
    add-float/2addr p3, p4

    .line 46
    invoke-virtual {p5, p3}, Landroid/view/View;->setTranslationX(F)V

    .line 47
    .line 48
    .line 49
    const/4 p0, -0x1

    .line 50
    if-ne p7, p0, :cond_1

    .line 51
    .line 52
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    int-to-float p0, p0

    .line 57
    add-float/2addr p3, p0

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    int-to-float p0, p0

    .line 64
    sub-float/2addr p3, p0

    .line 65
    :goto_0
    invoke-virtual {p6, p3}, Landroid/view/View;->setTranslationX(F)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public static final H(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFFFLandroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "animator"

    .line 7
    .line 8
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-wide v0, p2, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:J

    .line 12
    .line 13
    cmp-long p0, p0, v0

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p7}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string p1, "null cannot be cast to non-null type kotlin.Float"

    .line 23
    .line 24
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast p0, Ljava/lang/Float;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    sub-float/2addr p4, p3

    .line 34
    mul-float/2addr p4, p0

    .line 35
    add-float/2addr p3, p4

    .line 36
    invoke-virtual {p2, p3}, Landroid/view/View;->setTranslationY(F)V

    .line 37
    .line 38
    .line 39
    sub-float/2addr p6, p5

    .line 40
    mul-float/2addr p6, p0

    .line 41
    add-float/2addr p5, p6

    .line 42
    invoke-virtual {p2, p5}, Landroid/view/View;->setAlpha(F)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public static synthetic a(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/widget/FrameLayout;FFFLandroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->D(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/widget/FrameLayout;FFFLandroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFLandroid/widget/FrameLayout;Landroid/widget/FrameLayout;ILandroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->F(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFLandroid/widget/FrameLayout;Landroid/widget/FrameLayout;ILandroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFFFLandroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->H(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFFFLandroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final e(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "<anonymous parameter 0>"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "insets"

    .line 12
    .line 13
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Landroidx/core/view/WindowInsetsCompat$Type;->systemGestures()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-virtual {p2, p1}, Landroidx/core/view/WindowInsetsCompat;->getInsets(I)Landroidx/core/graphics/Insets;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v0, "getInsets(...)"

    .line 25
    .line 26
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget v0, p1, Landroidx/core/graphics/Insets;->left:I

    .line 30
    .line 31
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->D:I

    .line 32
    .line 33
    iget p1, p1, Landroidx/core/graphics/Insets;->right:I

    .line 34
    .line 35
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->E:I

    .line 36
    .line 37
    return-object p2
.end method

.method public static final synthetic f(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic g(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->w()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic h(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->z()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic j(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0
.end method

.method public static final synthetic k(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic l(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->x:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic m(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->y:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    return-void
.end method

.method private final settleBoundaryToPosition(F)V
    .locals 13

    .line 1
    iget-object v8, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-nez v8, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v8}, Landroid/view/View;->getTranslationX()F

    .line 7
    .line 8
    .line 9
    move-result v5

    .line 10
    invoke-virtual {v8}, Landroid/view/View;->getAlpha()F

    .line 11
    .line 12
    .line 13
    move-result v7

    .line 14
    iget-wide v9, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:J

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    new-array v0, v0, [F

    .line 18
    .line 19
    fill-array-data v0, :array_0

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 23
    .line 24
    .line 25
    move-result-object v11

    .line 26
    const-wide/16 v0, 0xfa

    .line 27
    .line 28
    invoke-virtual {v11, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 29
    .line 30
    .line 31
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 32
    .line 33
    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v11, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 37
    .line 38
    .line 39
    new-instance v12, LZ3/e;

    .line 40
    .line 41
    move-object v0, v12

    .line 42
    move-wide v1, v9

    .line 43
    move-object v3, p0

    .line 44
    move-object v4, v8

    .line 45
    move v6, p1

    .line 46
    invoke-direct/range {v0 .. v7}, LZ3/e;-><init>(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/widget/FrameLayout;FFF)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v11, v12}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 50
    .line 51
    .line 52
    new-instance v1, Lkotlin/jvm/internal/D;

    .line 53
    .line 54
    invoke-direct {v1}, Lkotlin/jvm/internal/D;-><init>()V

    .line 55
    .line 56
    .line 57
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$i;

    .line 58
    .line 59
    move-object v0, p1

    .line 60
    move-wide v2, v9

    .line 61
    move-object v4, p0

    .line 62
    move-object v5, v8

    .line 63
    invoke-direct/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$i;-><init>(Lkotlin/jvm/internal/D;JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/widget/FrameLayout;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v11, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v11}, Landroid/animation/ValueAnimator;->start()V

    .line 70
    .line 71
    .line 72
    iput-object v11, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->x:Landroid/animation/ValueAnimator;

    .line 73
    .line 74
    return-void

    .line 75
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method


# virtual methods
.method public final A(Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-lez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    int-to-float v2, v2

    .line 17
    div-float/2addr v0, v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v0, v1

    .line 20
    :goto_0
    if-nez p1, :cond_1

    .line 21
    .line 22
    const p1, 0x3e19999a    # 0.15f

    .line 23
    .line 24
    .line 25
    cmpl-float p1, v0, p1

    .line 26
    .line 27
    if-lez p1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    int-to-float p1, p1

    .line 34
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$g;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$g;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->G(FLB6/a;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$h;

    .line 44
    .line 45
    invoke-direct {p1, p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$h;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v1, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->G(FLB6/a;)V

    .line 49
    .line 50
    .line 51
    :goto_1
    return-void
.end method

.method public final B(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->i:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    if-ne p1, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    int-to-float p1, p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    int-to-float p1, p1

    .line 23
    neg-float p1, p1

    .line 24
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final C()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 8
    .line 9
    .line 10
    :goto_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->i:Landroid/widget/FrameLayout;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const/4 v2, 0x4

    .line 15
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 19
    .line 20
    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t:I

    .line 23
    .line 24
    return-void
.end method

.method public final E(FLB6/a;)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object v9, p0

    .line 2
    iget-object v6, v9, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e:Landroid/widget/FrameLayout;

    .line 3
    .line 4
    if-nez v6, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget-object v7, v9, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->i:Landroid/widget/FrameLayout;

    .line 8
    .line 9
    if-nez v7, :cond_1

    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    invoke-virtual {v6}, Landroid/view/View;->getTranslationX()F

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    iget-wide v10, v9, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:J

    .line 17
    .line 18
    iget v8, v9, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t:I

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    new-array v0, v0, [F

    .line 22
    .line 23
    fill-array-data v0, :array_0

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 27
    .line 28
    .line 29
    move-result-object v12

    .line 30
    const-wide/16 v0, 0xfa

    .line 31
    .line 32
    invoke-virtual {v12, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 33
    .line 34
    .line 35
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 36
    .line 37
    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v12, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 41
    .line 42
    .line 43
    new-instance v13, LZ3/f;

    .line 44
    .line 45
    move-object v0, v13

    .line 46
    move-wide v1, v10

    .line 47
    move-object v3, p0

    .line 48
    move v5, p1

    .line 49
    invoke-direct/range {v0 .. v8}, LZ3/f;-><init>(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFLandroid/widget/FrameLayout;Landroid/widget/FrameLayout;I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v12, v13}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 53
    .line 54
    .line 55
    new-instance v1, Lkotlin/jvm/internal/D;

    .line 56
    .line 57
    invoke-direct {v1}, Lkotlin/jvm/internal/D;-><init>()V

    .line 58
    .line 59
    .line 60
    new-instance v6, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$j;

    .line 61
    .line 62
    move-object v0, v6

    .line 63
    move-wide v2, v10

    .line 64
    move-object v4, p0

    .line 65
    move-object/from16 v5, p2

    .line 66
    .line 67
    invoke-direct/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$j;-><init>(Lkotlin/jvm/internal/D;JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;LB6/a;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v12, v6}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v12}, Landroid/animation/ValueAnimator;->start()V

    .line 74
    .line 75
    .line 76
    iput-object v12, v9, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->x:Landroid/animation/ValueAnimator;

    .line 77
    .line 78
    return-void

    .line 79
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final G(FLB6/a;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 2
    .line 3
    .line 4
    move-result v4

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    .line 6
    .line 7
    .line 8
    move-result v6

    .line 9
    const/4 v0, 0x0

    .line 10
    cmpl-float v1, p1, v0

    .line 11
    .line 12
    const/high16 v2, 0x3f800000    # 1.0f

    .line 13
    .line 14
    if-lez v1, :cond_0

    .line 15
    .line 16
    move v7, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v7, v2

    .line 19
    :goto_0
    iget-wide v8, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:J

    .line 20
    .line 21
    const/4 v0, 0x2

    .line 22
    new-array v0, v0, [F

    .line 23
    .line 24
    fill-array-data v0, :array_0

    .line 25
    .line 26
    .line 27
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 28
    .line 29
    .line 30
    move-result-object v10

    .line 31
    const-wide/16 v0, 0xc8

    .line 32
    .line 33
    invoke-virtual {v10, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 34
    .line 35
    .line 36
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 37
    .line 38
    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v10, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 42
    .line 43
    .line 44
    new-instance v11, LZ3/d;

    .line 45
    .line 46
    move-object v0, v11

    .line 47
    move-wide v1, v8

    .line 48
    move-object v3, p0

    .line 49
    move v5, p1

    .line 50
    invoke-direct/range {v0 .. v7}, LZ3/d;-><init>(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFFF)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v10, v11}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 54
    .line 55
    .line 56
    new-instance v1, Lkotlin/jvm/internal/D;

    .line 57
    .line 58
    invoke-direct {v1}, Lkotlin/jvm/internal/D;-><init>()V

    .line 59
    .line 60
    .line 61
    new-instance v6, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;

    .line 62
    .line 63
    move-object v0, v6

    .line 64
    move-wide v2, v8

    .line 65
    move-object v4, p0

    .line 66
    move-object v5, p2

    .line 67
    invoke-direct/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;-><init>(Lkotlin/jvm/internal/D;JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;LB6/a;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v10, v6}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v10}, Landroid/animation/ValueAnimator;->start()V

    .line 74
    .line 75
    .line 76
    iput-object v10, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->y:Landroid/animation/ValueAnimator;

    .line 77
    .line 78
    return-void

    .line 79
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final getAdjacentPageContainer()Landroid/widget/FrameLayout;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->i:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getCurrentPageContainer()Landroid/widget/FrameLayout;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n(F)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/high16 v1, 0x3e800000    # 0.25f

    .line 7
    .line 8
    mul-float/2addr p1, v1

    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getTranslationX()F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-float/2addr v1, p1

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    int-to-float p1, p1

    .line 19
    const v2, 0x3e99999a    # 0.3f

    .line 20
    .line 21
    .line 22
    mul-float/2addr p1, v2

    .line 23
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

    .line 24
    .line 25
    const/4 v3, -0x1

    .line 26
    const/4 v4, 0x0

    .line 27
    if-ne v2, v3, :cond_1

    .line 28
    .line 29
    neg-float v2, p1

    .line 30
    invoke-static {v1, v2, v4}, LH6/l;->h(FFF)F

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-static {v1, v4, p1}, LH6/l;->h(FFF)F

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 40
    .line 41
    .line 42
    cmpl-float v2, p1, v4

    .line 43
    .line 44
    if-lez v2, :cond_2

    .line 45
    .line 46
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    div-float v4, v1, p1

    .line 51
    .line 52
    :cond_2
    const/high16 p1, 0x3f000000    # 0.5f

    .line 53
    .line 54
    mul-float/2addr v4, p1

    .line 55
    const/high16 v1, 0x3f800000    # 1.0f

    .line 56
    .line 57
    sub-float v2, v1, v4

    .line 58
    .line 59
    invoke-static {v2, p1, v1}, LH6/l;->h(FFF)F

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final o(F)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->i:Landroid/widget/FrameLayout;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getTranslationX()F

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    add-float/2addr v2, p1

    .line 16
    iget p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t:I

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, -0x1

    .line 20
    if-ne p1, v4, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    int-to-float p1, p1

    .line 27
    neg-float p1, p1

    .line 28
    invoke-static {v2, p1, v3}, LH6/l;->h(FFF)F

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    int-to-float p1, p1

    .line 38
    invoke-static {v2, v3, p1}, LH6/l;->h(FFF)F

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 43
    .line 44
    .line 45
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t:I

    .line 46
    .line 47
    if-ne v0, v4, :cond_3

    .line 48
    .line 49
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    int-to-float v0, v0

    .line 54
    add-float/2addr p1, v0

    .line 55
    goto :goto_1

    .line 56
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    int-to-float v0, v0

    .line 61
    sub-float/2addr p1, v0

    .line 62
    :goto_1
    invoke-virtual {v1, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->requestApplyInsets()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onFinishInflate()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/View;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/widget/FrameLayout;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    sget v1, Ll2/e;->V:I

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 19
    .line 20
    const/4 v2, -0x1

    .line 21
    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e:Landroid/widget/FrameLayout;

    .line 28
    .line 29
    new-instance v0, Landroid/widget/FrameLayout;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-direct {v0, v1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    sget v1, Ll2/e;->U:I

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    .line 41
    .line 42
    .line 43
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 44
    .line 45
    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 49
    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->i:Landroid/widget/FrameLayout;

    .line 56
    .line 57
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e:Landroid/widget/FrameLayout;

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 11

    .line 1
    const-string v0, "ev"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Z

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_11

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    if-eq v0, v2, :cond_e

    .line 20
    .line 21
    const/4 v3, 0x2

    .line 22
    if-eq v0, v3, :cond_1

    .line 23
    .line 24
    const/4 p1, 0x3

    .line 25
    if-eq v0, p1, :cond_e

    .line 26
    .line 27
    goto/16 :goto_3

    .line 28
    .line 29
    :cond_1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:Landroid/view/VelocityTracker;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:F

    .line 41
    .line 42
    sub-float/2addr v0, v3

    .line 43
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    iget v4, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->n:F

    .line 48
    .line 49
    sub-float/2addr v3, v4

    .line 50
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    iget v6, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:F

    .line 59
    .line 60
    iget v7, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->D:I

    .line 61
    .line 62
    int-to-float v7, v7

    .line 63
    cmpg-float v7, v6, v7

    .line 64
    .line 65
    if-ltz v7, :cond_4

    .line 66
    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    iget v8, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->E:I

    .line 72
    .line 73
    sub-int/2addr v7, v8

    .line 74
    int-to-float v7, v7

    .line 75
    cmpl-float v6, v6, v7

    .line 76
    .line 77
    if-lez v6, :cond_3

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    move v6, v1

    .line 81
    goto :goto_1

    .line 82
    :cond_4
    :goto_0
    move v6, v2

    .line 83
    :goto_1
    iget v7, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->k:I

    .line 84
    .line 85
    int-to-float v8, v7

    .line 86
    cmpl-float v8, v4, v8

    .line 87
    .line 88
    const/4 v9, 0x0

    .line 89
    const/high16 v10, 0x3fc00000    # 1.5f

    .line 90
    .line 91
    if-lez v8, :cond_a

    .line 92
    .line 93
    mul-float v8, v5, v10

    .line 94
    .line 95
    cmpl-float v8, v4, v8

    .line 96
    .line 97
    if-lez v8, :cond_a

    .line 98
    .line 99
    if-eqz v6, :cond_5

    .line 100
    .line 101
    return v1

    .line 102
    :cond_5
    cmpg-float v0, v0, v9

    .line 103
    .line 104
    const/4 v3, -0x1

    .line 105
    if-gez v0, :cond_6

    .line 106
    .line 107
    move v0, v3

    .line 108
    goto :goto_2

    .line 109
    :cond_6
    move v0, v2

    .line 110
    :goto_2
    if-ne v0, v3, :cond_7

    .line 111
    .line 112
    iget-boolean v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->C:Z

    .line 113
    .line 114
    if-nez v3, :cond_8

    .line 115
    .line 116
    :cond_7
    if-ne v0, v2, :cond_9

    .line 117
    .line 118
    iget-boolean v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:Z

    .line 119
    .line 120
    if-eqz v3, :cond_9

    .line 121
    .line 122
    :cond_8
    move v1, v2

    .line 123
    :cond_9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    invoke-virtual {p0, v0, p1, v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->q(IFZ)V

    .line 128
    .line 129
    .line 130
    return v2

    .line 131
    :cond_a
    int-to-float v0, v7

    .line 132
    cmpl-float v0, v3, v0

    .line 133
    .line 134
    if-lez v0, :cond_10

    .line 135
    .line 136
    mul-float/2addr v4, v10

    .line 137
    cmpl-float v0, v5, v4

    .line 138
    .line 139
    if-lez v0, :cond_10

    .line 140
    .line 141
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->v:I

    .line 142
    .line 143
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-gez v0, :cond_b

    .line 148
    .line 149
    return v1

    .line 150
    :cond_b
    iput-boolean v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r:Z

    .line 151
    .line 152
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 153
    .line 154
    .line 155
    move-result p1

    .line 156
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->p:F

    .line 157
    .line 158
    iput v9, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->w:F

    .line 159
    .line 160
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;->Vertical:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;

    .line 161
    .line 162
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;)J

    .line 163
    .line 164
    .line 165
    move-result-wide v0

    .line 166
    iget-wide v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:J

    .line 167
    .line 168
    cmp-long p1, v0, v3

    .line 169
    .line 170
    if-eqz p1, :cond_c

    .line 171
    .line 172
    return v2

    .line 173
    :cond_c
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    if-eqz p1, :cond_d

    .line 178
    .line 179
    invoke-interface {p1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 180
    .line 181
    .line 182
    :cond_d
    return v2

    .line 183
    :cond_e
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:Landroid/view/VelocityTracker;

    .line 184
    .line 185
    if-eqz p1, :cond_f

    .line 186
    .line 187
    invoke-virtual {p1}, Landroid/view/VelocityTracker;->recycle()V

    .line 188
    .line 189
    .line 190
    :cond_f
    const/4 p1, 0x0

    .line 191
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:Landroid/view/VelocityTracker;

    .line 192
    .line 193
    :cond_10
    :goto_3
    return v1

    .line 194
    :cond_11
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t()V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->v()V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->v:I

    .line 208
    .line 209
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:F

    .line 214
    .line 215
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->n:F

    .line 220
    .line 221
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->o:F

    .line 226
    .line 227
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->q:Z

    .line 228
    .line 229
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r:Z

    .line 230
    .line 231
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s:Z

    .line 232
    .line 233
    iput v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t:I

    .line 234
    .line 235
    iput v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

    .line 236
    .line 237
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:Landroid/view/VelocityTracker;

    .line 238
    .line 239
    if-eqz v0, :cond_12

    .line 240
    .line 241
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 242
    .line 243
    .line 244
    :cond_12
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:Landroid/view/VelocityTracker;

    .line 249
    .line 250
    if-eqz v0, :cond_13

    .line 251
    .line 252
    invoke-virtual {v0, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 253
    .line 254
    .line 255
    :cond_13
    return v1
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Z

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:Landroid/view/VelocityTracker;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x3

    .line 25
    const/4 v4, 0x1

    .line 26
    if-eq v0, v4, :cond_6

    .line 27
    .line 28
    const/4 v5, 0x2

    .line 29
    if-eq v0, v5, :cond_2

    .line 30
    .line 31
    if-eq v0, v3, :cond_6

    .line 32
    .line 33
    goto/16 :goto_4

    .line 34
    .line 35
    :cond_2
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->q:Z

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iget v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->o:F

    .line 44
    .line 45
    sub-float/2addr v0, v1

    .line 46
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->o:F

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->o(F)V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_4

    .line 56
    .line 57
    :cond_3
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s:Z

    .line 58
    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    iget v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->o:F

    .line 66
    .line 67
    sub-float/2addr v0, v1

    .line 68
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->o:F

    .line 73
    .line 74
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->n(F)V

    .line 75
    .line 76
    .line 77
    goto/16 :goto_4

    .line 78
    .line 79
    :cond_4
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r:Z

    .line 80
    .line 81
    if-eqz v0, :cond_12

    .line 82
    .line 83
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->v:I

    .line 84
    .line 85
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-gez v0, :cond_5

    .line 90
    .line 91
    return v4

    .line 92
    :cond_5
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->p:F

    .line 97
    .line 98
    sub-float/2addr p1, v0

    .line 99
    invoke-static {p1, v2}, LH6/l;->b(FF)F

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->w:F

    .line 104
    .line 105
    const v1, 0x3e99999a    # 0.3f

    .line 106
    .line 107
    .line 108
    mul-float/2addr v0, v1

    .line 109
    const v1, 0x3f333333    # 0.7f

    .line 110
    .line 111
    .line 112
    mul-float/2addr p1, v1

    .line 113
    add-float/2addr v0, p1

    .line 114
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->w:F

    .line 115
    .line 116
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->p(F)V

    .line 117
    .line 118
    .line 119
    goto/16 :goto_4

    .line 120
    .line 121
    :cond_6
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->q:Z

    .line 122
    .line 123
    const/16 v5, 0x3e8

    .line 124
    .line 125
    if-eqz v0, :cond_a

    .line 126
    .line 127
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:Landroid/view/VelocityTracker;

    .line 128
    .line 129
    if-eqz v0, :cond_7

    .line 130
    .line 131
    invoke-virtual {v0, v5}, Landroid/view/VelocityTracker;->computeCurrentVelocity(I)V

    .line 132
    .line 133
    .line 134
    :cond_7
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:Landroid/view/VelocityTracker;

    .line 135
    .line 136
    if-eqz v0, :cond_8

    .line 137
    .line 138
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->getXVelocity()F

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    :cond_8
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    if-ne p1, v3, :cond_9

    .line 147
    .line 148
    move p1, v4

    .line 149
    goto :goto_0

    .line 150
    :cond_9
    move p1, v1

    .line 151
    :goto_0
    invoke-virtual {p0, v2, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->y(FZ)V

    .line 152
    .line 153
    .line 154
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->q:Z

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_a
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s:Z

    .line 158
    .line 159
    if-eqz v0, :cond_e

    .line 160
    .line 161
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:Landroid/view/VelocityTracker;

    .line 162
    .line 163
    if-eqz v0, :cond_b

    .line 164
    .line 165
    invoke-virtual {v0, v5}, Landroid/view/VelocityTracker;->computeCurrentVelocity(I)V

    .line 166
    .line 167
    .line 168
    :cond_b
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:Landroid/view/VelocityTracker;

    .line 169
    .line 170
    if-eqz v0, :cond_c

    .line 171
    .line 172
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->getXVelocity()F

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    :cond_c
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    if-ne p1, v3, :cond_d

    .line 181
    .line 182
    move p1, v4

    .line 183
    goto :goto_1

    .line 184
    :cond_d
    move p1, v1

    .line 185
    :goto_1
    invoke-virtual {p0, v2, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->x(FZ)V

    .line 186
    .line 187
    .line 188
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s:Z

    .line 189
    .line 190
    goto :goto_3

    .line 191
    :cond_e
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r:Z

    .line 192
    .line 193
    if-eqz v0, :cond_10

    .line 194
    .line 195
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    if-ne p1, v3, :cond_f

    .line 200
    .line 201
    move p1, v4

    .line 202
    goto :goto_2

    .line 203
    :cond_f
    move p1, v1

    .line 204
    :goto_2
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A(Z)V

    .line 205
    .line 206
    .line 207
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r:Z

    .line 208
    .line 209
    :cond_10
    :goto_3
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:Landroid/view/VelocityTracker;

    .line 210
    .line 211
    if-eqz p1, :cond_11

    .line 212
    .line 213
    invoke-virtual {p1}, Landroid/view/VelocityTracker;->recycle()V

    .line 214
    .line 215
    .line 216
    :cond_11
    const/4 p1, 0x0

    .line 217
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:Landroid/view/VelocityTracker;

    .line 218
    .line 219
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    if-eqz p1, :cond_12

    .line 224
    .line 225
    invoke-interface {p1, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 226
    .line 227
    .line 228
    :cond_12
    :goto_4
    return v4
.end method

.method public final p(F)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    int-to-float v0, v0

    .line 15
    div-float/2addr p1, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    const v0, 0x3f333333    # 0.7f

    .line 19
    .line 20
    .line 21
    mul-float/2addr p1, v0

    .line 22
    const/high16 v0, 0x3f800000    # 1.0f

    .line 23
    .line 24
    sub-float p1, v0, p1

    .line 25
    .line 26
    const v1, 0x3e99999a    # 0.3f

    .line 27
    .line 28
    .line 29
    invoke-static {p1, v1, v0}, LH6/l;->h(FFF)F

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final q(IFZ)V
    .locals 4

    .line 1
    iput-boolean p3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->q:Z

    .line 2
    .line 3
    xor-int/lit8 v0, p3, 0x1

    .line 4
    .line 5
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    move v1, p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v1, v0

    .line 13
    :goto_0
    iput v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t:I

    .line 14
    .line 15
    if-eqz p3, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    move v0, p1

    .line 19
    :goto_1
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

    .line 20
    .line 21
    iput p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->o:F

    .line 22
    .line 23
    if-eqz p3, :cond_2

    .line 24
    .line 25
    sget-object p2, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;->Horizontal:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_2
    sget-object p2, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;->Boundary:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;

    .line 29
    .line 30
    :goto_2
    invoke-virtual {p0, p2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;)J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    iget-wide v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:J

    .line 35
    .line 36
    cmp-long p2, v0, v2

    .line 37
    .line 38
    if-eqz p2, :cond_3

    .line 39
    .line 40
    return-void

    .line 41
    :cond_3
    if-eqz p3, :cond_4

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B(I)V

    .line 44
    .line 45
    .line 46
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_5

    .line 51
    .line 52
    const/4 p2, 0x1

    .line 53
    invoke-interface {p1, p2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 54
    .line 55
    .line 56
    :cond_5
    return-void
.end method

.method public final r(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;)J
    .locals 4

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->z:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;

    .line 2
    .line 3
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:J

    .line 4
    .line 5
    const-wide/16 v2, 0x1

    .line 6
    .line 7
    add-long/2addr v0, v2

    .line 8
    iput-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:J

    .line 9
    .line 10
    return-wide v0
.end method

.method public final s()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->z:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->z()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->x:Landroid/animation/ValueAnimator;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->y:Landroid/animation/ValueAnimator;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    iput-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->x:Landroid/animation/ValueAnimator;

    .line 12
    .line 13
    iput-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->y:Landroid/animation/ValueAnimator;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 18
    .line 19
    .line 20
    :cond_0
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->cancel()V

    .line 23
    .line 24
    .line 25
    :cond_1
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->removeAllUpdateListeners()V

    .line 28
    .line 29
    .line 30
    :cond_2
    if-eqz v1, :cond_3

    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/animation/Animator;->removeAllListeners()V

    .line 33
    .line 34
    .line 35
    :cond_3
    if-eqz v2, :cond_4

    .line 36
    .line 37
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->removeAllUpdateListeners()V

    .line 38
    .line 39
    .line 40
    :cond_4
    if-eqz v2, :cond_5

    .line 41
    .line 42
    invoke-virtual {v2}, Landroid/animation/Animator;->removeAllListeners()V

    .line 43
    .line 44
    .line 45
    :cond_5
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:Landroid/view/VelocityTracker;

    .line 46
    .line 47
    if-eqz v1, :cond_6

    .line 48
    .line 49
    invoke-virtual {v1}, Landroid/view/VelocityTracker;->recycle()V

    .line 50
    .line 51
    .line 52
    :cond_6
    iput-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:Landroid/view/VelocityTracker;

    .line 53
    .line 54
    const/4 v1, -0x1

    .line 55
    iput v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->v:I

    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    iput v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    iput v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->w:F

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->C()V

    .line 64
    .line 65
    .line 66
    iget-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e:Landroid/widget/FrameLayout;

    .line 67
    .line 68
    const/high16 v4, 0x3f800000    # 1.0f

    .line 69
    .line 70
    if-nez v3, :cond_7

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_7
    invoke-virtual {v3, v4}, Landroid/view/View;->setAlpha(F)V

    .line 74
    .line 75
    .line 76
    :goto_0
    invoke-virtual {p0, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v4}, Landroid/view/View;->setAlpha(F)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    if-eqz v2, :cond_8

    .line 87
    .line 88
    invoke-interface {v2, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 89
    .line 90
    .line 91
    :cond_8
    if-nez v0, :cond_9

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_9
    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$d;->a:[I

    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    aget v0, v1, v0

    .line 101
    .line 102
    :goto_1
    return-void
.end method

.method public final setHasNext(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->C:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHasPrev(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setListener(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Z

    .line 8
    .line 9
    return-void
.end method

.method public final t()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->x:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->x:Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    return-void
.end method

.method public final u()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->z()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->C()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final v()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->y:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->y:Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    return-void
.end method

.method public final w()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->z()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->C()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final x(FZ)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    if-ne p2, v0, :cond_0

    .line 7
    .line 8
    const/high16 p2, -0x3bb80000    # -800.0f

    .line 9
    .line 10
    cmpg-float p1, p1, p2

    .line 11
    .line 12
    :cond_0
    iget-wide p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:J

    .line 13
    .line 14
    cmp-long p1, p1, p1

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    invoke-direct {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->settleBoundaryToPosition(F)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final y(FZ)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getTranslationX()F

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    int-to-float v1, v1

    .line 15
    const v2, 0x3e99999a    # 0.3f

    .line 16
    .line 17
    .line 18
    mul-float/2addr v1, v2

    .line 19
    if-nez p2, :cond_4

    .line 20
    .line 21
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    cmpl-float p2, p2, v1

    .line 26
    .line 27
    const/4 v0, -0x1

    .line 28
    if-gtz p2, :cond_2

    .line 29
    .line 30
    iget p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t:I

    .line 31
    .line 32
    if-ne p2, v0, :cond_1

    .line 33
    .line 34
    const/high16 v1, -0x3c380000    # -400.0f

    .line 35
    .line 36
    cmpg-float v1, p1, v1

    .line 37
    .line 38
    if-ltz v1, :cond_2

    .line 39
    .line 40
    :cond_1
    const/4 v1, 0x1

    .line 41
    if-ne p2, v1, :cond_4

    .line 42
    .line 43
    const/high16 p2, 0x43c80000    # 400.0f

    .line 44
    .line 45
    cmpl-float p1, p1, p2

    .line 46
    .line 47
    if-lez p1, :cond_4

    .line 48
    .line 49
    :cond_2
    iget p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t:I

    .line 50
    .line 51
    if-ne p1, v0, :cond_3

    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    int-to-float p1, p1

    .line 58
    neg-float p1, p1

    .line 59
    goto :goto_0

    .line 60
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    int-to-float p1, p1

    .line 65
    :goto_0
    new-instance p2, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$e;

    .line 66
    .line 67
    invoke-direct {p2, p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$e;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->E(FLB6/a;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_4
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$f;

    .line 75
    .line 76
    invoke-direct {p1, p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$f;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V

    .line 77
    .line 78
    .line 79
    const/4 p2, 0x0

    .line 80
    invoke-virtual {p0, p2, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->E(FLB6/a;)V

    .line 81
    .line 82
    .line 83
    :goto_1
    return-void
.end method

.method public final z()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->z:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;

    .line 3
    .line 4
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    add-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:J

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->q:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s:Z

    .line 15
    .line 16
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r:Z

    .line 17
    .line 18
    return-void
.end method
