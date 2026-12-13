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
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0007\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0018\u0000 62\u00020\u0001:\u0003stuB\'\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0012\u0010\u000cJ\u000f\u0010\u0013\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\u0013\u0010\u000cJ\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\n\u00a2\u0006\u0004\u0008\u001c\u0010\u000cJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\"\u0010 J\u0015\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0006\u00a2\u0006\u0004\u0008$\u0010%J\'\u0010)\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010\'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010+\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008+\u0010%J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008-\u0010.J\u001f\u00101\u001a\u00020\n2\u0006\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u00081\u00102J%\u00106\u001a\u00020\n2\u0006\u00103\u001a\u00020&2\u000c\u00105\u001a\u0008\u0012\u0004\u0012\u00020\n04H\u0002\u00a2\u0006\u0004\u00086\u00107J\u000f\u0010\'\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\'\u0010\u000cJ\u000f\u00108\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00088\u0010\u000cJ\u000f\u00109\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00089\u0010\u000cJ\u0017\u0010:\u001a\u00020\n2\u0006\u0010,\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008:\u0010.J\u001f\u0010;\u001a\u00020\n2\u0006\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008;\u00102J\u0017\u0010<\u001a\u00020\n2\u0006\u00103\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008<\u0010.J\u000f\u0010=\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008=\u0010\u000cJ\u000f\u0010>\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008>\u0010\u000cJ\u0017\u0010B\u001a\u00020A2\u0006\u0010@\u001a\u00020?H\u0002\u00a2\u0006\u0004\u0008B\u0010CJ\u000f\u0010D\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008D\u0010\u000cJ\u000f\u0010E\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008E\u0010\u000cJ\u0017\u0010G\u001a\u00020\n2\u0006\u0010F\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008G\u0010.J\u0017\u0010H\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008H\u0010\u0017J%\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020&2\u000c\u00105\u001a\u0008\u0012\u0004\u0012\u00020\n04H\u0002\u00a2\u0006\u0004\u0008J\u00107R\u0018\u0010M\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008N\u0010LR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u0016\u0010T\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010SR\u0014\u0010V\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008U\u0010JR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008X\u0010YR\u0016\u0010\\\u001a\u00020&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010[R\u0016\u0010]\u001a\u00020&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010[R\u0016\u0010^\u001a\u00020&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010[R\u0016\u0010_\u001a\u00020&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008G\u0010[R\u0016\u0010`\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008)\u0010SR\u0016\u0010a\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008B\u0010SR\u0016\u0010b\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010SR\u0016\u0010c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010JR\u0016\u0010d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u0010JR\u0016\u0010e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010JR\u0016\u0010f\u001a\u00020&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010[R\u0018\u0010i\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010hR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010hR\u0018\u0010l\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u0010kR\u0016\u0010n\u001a\u00020A8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010mR\u0016\u0010o\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u0010SR\u0016\u0010p\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010SR\u0016\u0010q\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010JR\u0016\u0010r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008[\u0010J\u00a8\u0006v"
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
        "Le7/E;",
        "onAttachedToWindow",
        "()V",
        "onFinishInflate",
        "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;",
        "listener",
        "setListener",
        "(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;)V",
        "y",
        "onDetachedFromWindow",
        "",
        "has",
        "setHasPrev",
        "(Z)V",
        "setHasNext",
        "getCurrentPageContainer",
        "()Landroid/widget/FrameLayout;",
        "getAdjacentPageContainer",
        "K",
        "Landroid/view/MotionEvent;",
        "ev",
        "onInterceptTouchEvent",
        "(Landroid/view/MotionEvent;)Z",
        "event",
        "onTouchEvent",
        "direction",
        "n",
        "(I)V",
        "",
        "x",
        "canDrag",
        "r",
        "(IFZ)V",
        "D",
        "deltaX",
        "p",
        "(F)V",
        "velocityX",
        "cancelled",
        "A",
        "(FZ)V",
        "targetX",
        "Lkotlin/Function0;",
        "onEnd",
        "G",
        "(FLt7/a;)V",
        "v",
        "E",
        "o",
        "z",
        "settleBoundaryToPosition",
        "u",
        "w",
        "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;",
        "type",
        "",
        "s",
        "(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;)J",
        "B",
        "t",
        "translationY",
        "q",
        "C",
        "targetY",
        "I",
        "e",
        "Landroid/widget/FrameLayout;",
        "currentPage",
        "i",
        "adjacentPage",
        "j",
        "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;",
        "k",
        "Z",
        "disposed",
        "l",
        "touchSlop",
        "Landroid/view/VelocityTracker;",
        "m",
        "Landroid/view/VelocityTracker;",
        "velocityTracker",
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
.field public static final G:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$a;


# instance fields
.field public A:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;

.field public B:J

.field public C:Z

.field public D:Z

.field public E:I

.field public F:I

.field public e:Landroid/widget/FrameLayout;

.field public i:Landroid/widget/FrameLayout;

.field public j:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

.field public k:Z

.field public final l:I

.field public m:Landroid/view/VelocityTracker;

.field public n:F

.field public o:F

.field public p:F

.field public q:F

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:I

.field public v:I

.field public w:I

.field public x:F

.field public y:Landroid/animation/ValueAnimator;

.field public z:Landroid/animation/ValueAnimator;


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
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->G:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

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

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p1

    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:I

    const/4 p1, -0x1

    .line 5
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->w:I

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

    iput p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->E:I

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p2

    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, p2

    float-to-int p1, p1

    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->F:I

    .line 8
    new-instance p1, Lc5/d;

    invoke-direct {p1, p0}, Lc5/d;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V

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

.method public static final F(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/widget/FrameLayout;FFFLandroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$curr"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "animator"

    .line 12
    .line 13
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-wide v0, p2, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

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
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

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

.method public static final H(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFLandroid/widget/FrameLayout;Landroid/widget/FrameLayout;ILandroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$curr"

    .line 7
    .line 8
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$adj"

    .line 12
    .line 13
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "animator"

    .line 17
    .line 18
    invoke-static {p8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-wide v0, p2, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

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
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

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

.method public static final J(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFFFLandroid/animation/ValueAnimator;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "animator"

    .line 7
    .line 8
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-wide v0, p2, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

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
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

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
    invoke-static/range {p0 .. p7}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->F(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/widget/FrameLayout;FFFLandroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFLandroid/widget/FrameLayout;Landroid/widget/FrameLayout;ILandroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->H(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFLandroid/widget/FrameLayout;Landroid/widget/FrameLayout;ILandroid/animation/ValueAnimator;)V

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
    invoke-static/range {p0 .. p7}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->J(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFFFLandroid/animation/ValueAnimator;)V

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
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "<anonymous parameter 0>"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "insets"

    .line 12
    .line 13
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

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
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget v0, p1, Landroidx/core/graphics/Insets;->left:I

    .line 30
    .line 31
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->E:I

    .line 32
    .line 33
    iget p1, p1, Landroidx/core/graphics/Insets;->right:I

    .line 34
    .line 35
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->F:I

    .line 36
    .line 37
    return-object p2
.end method

.method public static final synthetic f(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->v()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic g(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->x()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic h(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic j(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic k(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->v:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic l(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->y:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic m(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->z:Landroid/animation/ValueAnimator;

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
    iget-wide v9, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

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
    new-instance v12, Lc5/f;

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
    invoke-direct/range {v0 .. v7}, Lc5/f;-><init>(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/widget/FrameLayout;FFF)V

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
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$j;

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
    invoke-direct/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$j;-><init>(Lkotlin/jvm/internal/D;JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/widget/FrameLayout;)V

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
    iput-object v11, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->y:Landroid/animation/ValueAnimator;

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
.method public final A(FZ)V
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
    iget p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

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
    iget p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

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
    new-instance p2, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$f;

    .line 66
    .line 67
    invoke-direct {p2, p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$f;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->G(FLt7/a;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_4
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$g;

    .line 75
    .line 76
    invoke-direct {p1, p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$g;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V

    .line 77
    .line 78
    .line 79
    const/4 p2, 0x0

    .line 80
    invoke-virtual {p0, p2, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->G(FLt7/a;)V

    .line 81
    .line 82
    .line 83
    :goto_1
    return-void
.end method

.method public final B()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;

    .line 3
    .line 4
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    add-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t:Z

    .line 15
    .line 16
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s:Z

    .line 17
    .line 18
    return-void
.end method

.method public final C(Z)V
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
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$h;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$h;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->I(FLt7/a;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$i;

    .line 44
    .line 45
    invoke-direct {p1, p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$i;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v1, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->I(FLt7/a;)V

    .line 49
    .line 50
    .line 51
    :goto_1
    return-void
.end method

.method public final D(I)V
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

.method public final E()V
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
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

    .line 23
    .line 24
    return-void
.end method

.method public final G(FLt7/a;)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Lt7/a<",
            "Le7/E;",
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
    iget-wide v10, v9, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

    .line 17
    .line 18
    iget v8, v9, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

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
    new-instance v13, Lc5/g;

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
    invoke-direct/range {v0 .. v8}, Lc5/g;-><init>(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFLandroid/widget/FrameLayout;Landroid/widget/FrameLayout;I)V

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
    new-instance v6, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;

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
    invoke-direct/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$k;-><init>(Lkotlin/jvm/internal/D;JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Lt7/a;)V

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
    iput-object v12, v9, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->y:Landroid/animation/ValueAnimator;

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

.method public final I(FLt7/a;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Lt7/a<",
            "Le7/E;",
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
    iget-wide v8, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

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
    new-instance v11, Lc5/e;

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
    invoke-direct/range {v0 .. v7}, Lc5/e;-><init>(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFFF)V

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
    new-instance v6, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$l;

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
    invoke-direct/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$l;-><init>(Lkotlin/jvm/internal/D;JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Lt7/a;)V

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
    iput-object v10, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->z:Landroid/animation/ValueAnimator;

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

.method public final K()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->i:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e:Landroid/widget/FrameLayout;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e:Landroid/widget/FrameLayout;

    .line 12
    .line 13
    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->i:Landroid/widget/FrameLayout;

    .line 14
    .line 15
    invoke-static {v0}, LW4/r;->c(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationX(F)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/view/View;->bringToFront()V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-static {v1, v4, v0, v3}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/view/View;->setTranslationX(F)V

    .line 32
    .line 33
    .line 34
    return-void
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

.method public final n(I)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e:Landroid/widget/FrameLayout;

    .line 7
    .line 8
    if-eqz v0, :cond_5

    .line 9
    .line 10
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->i:Landroid/widget/FrameLayout;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t()V

    .line 16
    .line 17
    .line 18
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

    .line 19
    .line 20
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;->Horizontal:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;)J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    invoke-interface {v2, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;->f(I)V

    .line 31
    .line 32
    .line 33
    :cond_2
    iget-wide v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

    .line 34
    .line 35
    cmp-long v0, v0, v2

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    return-void

    .line 40
    :cond_3
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->D(I)V

    .line 41
    .line 42
    .line 43
    const/4 v0, -0x1

    .line 44
    if-ne p1, v0, :cond_4

    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    int-to-float p1, p1

    .line 51
    neg-float p1, p1

    .line 52
    goto :goto_0

    .line 53
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    int-to-float p1, p1

    .line 58
    :goto_0
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$e;

    .line 59
    .line 60
    invoke-direct {v0, p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$e;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p1, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->G(FLt7/a;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_5
    :goto_1
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

    .line 68
    .line 69
    if-eqz p1, :cond_6

    .line 70
    .line 71
    invoke-interface {p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;->e()V

    .line 72
    .line 73
    .line 74
    :cond_6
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
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->v:I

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
    invoke-static {v1, v2, v4}, Lz7/l;->i(FFF)F

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-static {v1, v4, p1}, Lz7/l;->i(FFF)F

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
    invoke-static {v2, p1, v1}, Lz7/l;->i(FFF)F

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
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t()V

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
    sget v1, Li3/f;->T:I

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
    sget v1, Li3/f;->S:I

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
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->k:Z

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
    if-eqz v0, :cond_12

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    if-eq v0, v2, :cond_f

    .line 20
    .line 21
    const/4 v3, 0x2

    .line 22
    if-eq v0, v3, :cond_1

    .line 23
    .line 24
    const/4 p1, 0x3

    .line 25
    if-eq v0, p1, :cond_f

    .line 26
    .line 27
    goto/16 :goto_3

    .line 28
    .line 29
    :cond_1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:Landroid/view/VelocityTracker;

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
    iget v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->n:F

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
    iget v4, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->o:F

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
    iget v6, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->n:F

    .line 59
    .line 60
    iget v7, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->E:I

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
    iget v8, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->F:I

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
    iget v7, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->l:I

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
    iget-boolean v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->D:Z

    .line 113
    .line 114
    if-nez v3, :cond_8

    .line 115
    .line 116
    :cond_7
    if-ne v0, v2, :cond_9

    .line 117
    .line 118
    iget-boolean v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->C:Z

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
    invoke-virtual {p0, v0, p1, v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r(IFZ)V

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
    if-lez v0, :cond_11

    .line 135
    .line 136
    mul-float/2addr v4, v10

    .line 137
    cmpl-float v0, v5, v4

    .line 138
    .line 139
    if-lez v0, :cond_11

    .line 140
    .line 141
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->w:I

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
    iput-boolean v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s:Z

    .line 151
    .line 152
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    .line 153
    .line 154
    .line 155
    move-result p1

    .line 156
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->q:F

    .line 157
    .line 158
    iput v9, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->x:F

    .line 159
    .line 160
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;->Vertical:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;

    .line 161
    .line 162
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;)J

    .line 163
    .line 164
    .line 165
    move-result-wide v0

    .line 166
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

    .line 167
    .line 168
    if-eqz p1, :cond_c

    .line 169
    .line 170
    invoke-interface {p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;->b()V

    .line 171
    .line 172
    .line 173
    :cond_c
    iget-wide v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

    .line 174
    .line 175
    cmp-long p1, v0, v3

    .line 176
    .line 177
    if-eqz p1, :cond_d

    .line 178
    .line 179
    return v2

    .line 180
    :cond_d
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    if-eqz p1, :cond_e

    .line 185
    .line 186
    invoke-interface {p1, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 187
    .line 188
    .line 189
    :cond_e
    return v2

    .line 190
    :cond_f
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:Landroid/view/VelocityTracker;

    .line 191
    .line 192
    if-eqz p1, :cond_10

    .line 193
    .line 194
    invoke-virtual {p1}, Landroid/view/VelocityTracker;->recycle()V

    .line 195
    .line 196
    .line 197
    :cond_10
    const/4 p1, 0x0

    .line 198
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:Landroid/view/VelocityTracker;

    .line 199
    .line 200
    :cond_11
    :goto_3
    return v1

    .line 201
    :cond_12
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u()V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->w()V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t()V

    .line 208
    .line 209
    .line 210
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->w:I

    .line 215
    .line 216
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->n:F

    .line 221
    .line 222
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->o:F

    .line 227
    .line 228
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->p:F

    .line 233
    .line 234
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r:Z

    .line 235
    .line 236
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s:Z

    .line 237
    .line 238
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t:Z

    .line 239
    .line 240
    iput v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

    .line 241
    .line 242
    iput v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->v:I

    .line 243
    .line 244
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:Landroid/view/VelocityTracker;

    .line 245
    .line 246
    if-eqz v0, :cond_13

    .line 247
    .line 248
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 249
    .line 250
    .line 251
    :cond_13
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:Landroid/view/VelocityTracker;

    .line 256
    .line 257
    if-eqz v0, :cond_14

    .line 258
    .line 259
    invoke-virtual {v0, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 260
    .line 261
    .line 262
    :cond_14
    return v1
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->k:Z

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
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:Landroid/view/VelocityTracker;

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
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r:Z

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
    iget v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->p:F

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
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->p:F

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->p(F)V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_4

    .line 56
    .line 57
    :cond_3
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t:Z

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
    iget v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->p:F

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
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->p:F

    .line 73
    .line 74
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->o(F)V

    .line 75
    .line 76
    .line 77
    goto/16 :goto_4

    .line 78
    .line 79
    :cond_4
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s:Z

    .line 80
    .line 81
    if-eqz v0, :cond_12

    .line 82
    .line 83
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->w:I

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
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->q:F

    .line 97
    .line 98
    sub-float/2addr p1, v0

    .line 99
    invoke-static {p1, v2}, Lz7/l;->b(FF)F

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->x:F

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
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->x:F

    .line 115
    .line 116
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->q(F)V

    .line 117
    .line 118
    .line 119
    goto/16 :goto_4

    .line 120
    .line 121
    :cond_6
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r:Z

    .line 122
    .line 123
    const/16 v5, 0x3e8

    .line 124
    .line 125
    if-eqz v0, :cond_a

    .line 126
    .line 127
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:Landroid/view/VelocityTracker;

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
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:Landroid/view/VelocityTracker;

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
    invoke-virtual {p0, v2, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A(FZ)V

    .line 152
    .line 153
    .line 154
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r:Z

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_a
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t:Z

    .line 158
    .line 159
    if-eqz v0, :cond_e

    .line 160
    .line 161
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:Landroid/view/VelocityTracker;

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
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:Landroid/view/VelocityTracker;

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
    invoke-virtual {p0, v2, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->z(FZ)V

    .line 186
    .line 187
    .line 188
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t:Z

    .line 189
    .line 190
    goto :goto_3

    .line 191
    :cond_e
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s:Z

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
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->C(Z)V

    .line 205
    .line 206
    .line 207
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s:Z

    .line 208
    .line 209
    :cond_10
    :goto_3
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:Landroid/view/VelocityTracker;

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
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:Landroid/view/VelocityTracker;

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
    iget p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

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
    invoke-static {v2, p1, v3}, Lz7/l;->i(FFF)F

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
    invoke-static {v2, v3, p1}, Lz7/l;->i(FFF)F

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
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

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

.method public final q(F)V
    .locals 4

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
    div-float v0, p1, v0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    const v1, 0x3f333333    # 0.7f

    .line 20
    .line 21
    .line 22
    mul-float/2addr v1, v0

    .line 23
    const/high16 v2, 0x3f800000    # 1.0f

    .line 24
    .line 25
    sub-float v1, v2, v1

    .line 26
    .line 27
    const v3, 0x3e99999a    # 0.3f

    .line 28
    .line 29
    .line 30
    invoke-static {v1, v3, v2}, Lz7/l;->i(FFF)F

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {p0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-interface {v1, p1, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;->g(FF)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method

.method public final r(IFZ)V
    .locals 4

    .line 1
    iput-boolean p3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->r:Z

    .line 2
    .line 3
    xor-int/lit8 v0, p3, 0x1

    .line 4
    .line 5
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t:Z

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
    iput v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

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
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->v:I

    .line 20
    .line 21
    iput p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->p:F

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
    invoke-virtual {p0, p2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->s(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;)J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

    .line 35
    .line 36
    if-eqz p2, :cond_3

    .line 37
    .line 38
    invoke-interface {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;->f(I)V

    .line 39
    .line 40
    .line 41
    :cond_3
    iget-wide v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

    .line 42
    .line 43
    cmp-long p2, v0, v2

    .line 44
    .line 45
    if-eqz p2, :cond_4

    .line 46
    .line 47
    return-void

    .line 48
    :cond_4
    if-eqz p3, :cond_5

    .line 49
    .line 50
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->D(I)V

    .line 51
    .line 52
    .line 53
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-eqz p1, :cond_6

    .line 58
    .line 59
    const/4 p2, 0x1

    .line 60
    invoke-interface {p1, p2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 61
    .line 62
    .line 63
    :cond_6
    return-void
.end method

.method public final s(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;)J
    .locals 4

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;

    .line 2
    .line 3
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

    .line 4
    .line 5
    const-wide/16 v2, 0x1

    .line 6
    .line 7
    add-long/2addr v0, v2

    .line 8
    iput-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

    .line 9
    .line 10
    return-wide v0
.end method

.method public final setHasNext(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->D:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHasPrev(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->C:Z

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
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->k:Z

    .line 8
    .line 9
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

    .line 10
    .line 11
    return-void
.end method

.method public final t()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->A:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->y:Landroid/animation/ValueAnimator;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->z:Landroid/animation/ValueAnimator;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    iput-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->y:Landroid/animation/ValueAnimator;

    .line 12
    .line 13
    iput-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->z:Landroid/animation/ValueAnimator;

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
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:Landroid/view/VelocityTracker;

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
    iput-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->m:Landroid/view/VelocityTracker;

    .line 53
    .line 54
    const/4 v1, -0x1

    .line 55
    iput v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->w:I

    .line 56
    .line 57
    const/4 v2, 0x0

    .line 58
    iput v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->v:I

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    iput v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->x:F

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->E()V

    .line 64
    .line 65
    .line 66
    iget-object v4, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->e:Landroid/widget/FrameLayout;

    .line 67
    .line 68
    const/high16 v5, 0x3f800000    # 1.0f

    .line 69
    .line 70
    if-nez v4, :cond_7

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_7
    invoke-virtual {v4, v5}, Landroid/view/View;->setAlpha(F)V

    .line 74
    .line 75
    .line 76
    :goto_0
    invoke-virtual {p0, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v5}, Landroid/view/View;->setAlpha(F)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    if-eqz v3, :cond_8

    .line 87
    .line 88
    invoke-interface {v3, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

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
    aget v1, v1, v0

    .line 101
    .line 102
    :goto_1
    const/4 v0, 0x1

    .line 103
    if-eq v1, v0, :cond_b

    .line 104
    .line 105
    const/4 v0, 0x2

    .line 106
    if-eq v1, v0, :cond_b

    .line 107
    .line 108
    const/4 v0, 0x3

    .line 109
    if-eq v1, v0, :cond_a

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_a
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

    .line 113
    .line 114
    if-eqz v0, :cond_c

    .line 115
    .line 116
    invoke-interface {v0, v2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;->d(Z)V

    .line 117
    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_b
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

    .line 121
    .line 122
    if-eqz v0, :cond_c

    .line 123
    .line 124
    invoke-interface {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;->e()V

    .line 125
    .line 126
    .line 127
    :cond_c
    :goto_2
    return-void
.end method

.method public final u()V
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

.method public final v()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->E()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;->e()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final w()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->z:Landroid/animation/ValueAnimator;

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
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->z:Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    return-void
.end method

.method public final x()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->u:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->E()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v1, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;->a(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final y()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->k:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->t()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

    .line 9
    .line 10
    return-void
.end method

.method public final z(FZ)V
    .locals 2

    .line 1
    if-nez p2, :cond_1

    .line 2
    .line 3
    iget p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->v:I

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne p2, v0, :cond_0

    .line 8
    .line 9
    const/high16 v0, -0x3bb80000    # -800.0f

    .line 10
    .line 11
    cmpg-float v0, p1, v0

    .line 12
    .line 13
    if-ltz v0, :cond_2

    .line 14
    .line 15
    :cond_0
    if-ne p2, v1, :cond_1

    .line 16
    .line 17
    const/high16 p2, 0x44480000    # 800.0f

    .line 18
    .line 19
    cmpl-float p1, p1, p2

    .line 20
    .line 21
    if-lez p1, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v1, 0x0

    .line 25
    :cond_2
    :goto_0
    iget-wide p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

    .line 26
    .line 27
    if-eqz v1, :cond_3

    .line 28
    .line 29
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->j:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    iget v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->v:I

    .line 34
    .line 35
    invoke-interface {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;->c(I)V

    .line 36
    .line 37
    .line 38
    :cond_3
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->B:J

    .line 39
    .line 40
    cmp-long p1, p1, v0

    .line 41
    .line 42
    if-eqz p1, :cond_4

    .line 43
    .line 44
    return-void

    .line 45
    :cond_4
    const/4 p1, 0x0

    .line 46
    invoke-direct {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->settleBoundaryToPosition(F)V

    .line 47
    .line 48
    .line 49
    return-void
.end method
