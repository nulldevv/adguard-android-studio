.class public final Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;
.super Landroid/widget/FrameLayout;
.source "StoriesTouchOverlay.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0010\u0018\u00002\u00020\u0001B\'\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000c2\u0006\u0010\u001a\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u000eJ\'\u0010\u001e\u001a\u00020\u000c2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010!R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0016\u0010+\u001a\u00020&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010(R\u0016\u0010.\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u0016\u00100\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u0010-R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u00104\u00a8\u00066"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;",
        "Landroid/widget/FrameLayout;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "Landroid/view/MotionEvent;",
        "ev",
        "",
        "onInterceptTouchEvent",
        "(Landroid/view/MotionEvent;)Z",
        "event",
        "onTouchEvent",
        "Lc5/q;",
        "listener",
        "Le7/E;",
        "setTapListener",
        "(Lc5/q;)V",
        "Landroid/view/ViewGroup;",
        "container",
        "setContentContainer",
        "(Landroid/view/ViewGroup;)V",
        "e",
        "group",
        "x",
        "y",
        "d",
        "(Landroid/view/ViewGroup;II)Z",
        "Landroid/view/GestureDetector;",
        "Landroid/view/GestureDetector;",
        "gestureDetector",
        "i",
        "I",
        "touchSlop",
        "",
        "j",
        "F",
        "downX",
        "k",
        "downY",
        "l",
        "Z",
        "allow",
        "m",
        "longPressTriggered",
        "n",
        "Lc5/q;",
        "o",
        "Landroid/view/ViewGroup;",
        "contentContainer",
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
.field public final e:Landroid/view/GestureDetector;

.field public final i:I

.field public j:F

.field public k:F

.field public l:Z

.field public m:Z

.field public n:Lc5/q;

.field public o:Landroid/view/ViewGroup;


# direct methods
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

    invoke-direct/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    new-instance p2, Landroid/view/GestureDetector;

    new-instance p3, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay$a;

    invoke-direct {p3, p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;)V

    invoke-direct {p2, p1, p3}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    iput-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->e:Landroid/view/GestureDetector;

    .line 5
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p1

    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->i:I

    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->l:Z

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
    invoke-direct {p0, p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static final synthetic a(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;)Lc5/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->n:Lc5/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->e(Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic c(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->m:Z

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/ViewGroup;II)Z
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    if-ge v2, v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v3}, Landroid/view/View;->isShown()Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-eqz v4, :cond_2

    .line 18
    .line 19
    new-instance v4, Landroid/graphics/Rect;

    .line 20
    .line 21
    invoke-direct {v4}, Landroid/graphics/Rect;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3, v4}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4, p2, p3}, Landroid/graphics/Rect;->contains(II)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_2

    .line 32
    .line 33
    invoke-virtual {v3}, Landroid/view/View;->isClickable()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    const/4 v5, 0x1

    .line 38
    if-nez v4, :cond_1

    .line 39
    .line 40
    invoke-virtual {v3}, Landroid/view/View;->isLongClickable()Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-nez v4, :cond_1

    .line 45
    .line 46
    invoke-virtual {v3}, Landroid/view/View;->hasOnClickListeners()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_0

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_0
    instance-of v4, v3, Landroid/view/ViewGroup;

    .line 54
    .line 55
    if-eqz v4, :cond_2

    .line 56
    .line 57
    check-cast v3, Landroid/view/ViewGroup;

    .line 58
    .line 59
    invoke-virtual {p0, v3, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->d(Landroid/view/ViewGroup;II)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    :cond_1
    :goto_1
    return v5

    .line 66
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    return v1
.end method

.method public final e(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->o:Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    float-to-int v1, v1

    .line 12
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    float-to-int p1, p1

    .line 17
    invoke-virtual {p0, v0, v1, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->d(Landroid/view/ViewGroup;II)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    const-string v0, "ev"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->j:F

    .line 22
    .line 23
    sub-float/2addr v0, v2

    .line 24
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->k:F

    .line 33
    .line 34
    sub-float/2addr p1, v2

    .line 35
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->i:I

    .line 40
    .line 41
    int-to-float v3, v2

    .line 42
    cmpl-float v0, v0, v3

    .line 43
    .line 44
    if-gtz v0, :cond_2

    .line 45
    .line 46
    int-to-float v0, v2

    .line 47
    cmpl-float p1, p1, v0

    .line 48
    .line 49
    if-lez p1, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    :goto_0
    iget-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->l:Z

    .line 53
    .line 54
    return p1

    .line 55
    :cond_2
    :goto_1
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->l:Z

    .line 56
    .line 57
    return v1

    .line 58
    :cond_3
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->e(Landroid/view/MotionEvent;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    xor-int/lit8 v0, v0, 0x1

    .line 63
    .line 64
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->l:Z

    .line 65
    .line 66
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->j:F

    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->k:F

    .line 77
    .line 78
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->m:Z

    .line 79
    .line 80
    iget-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->l:Z

    .line 81
    .line 82
    return p1
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->l:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    return p1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->e:Landroid/view/GestureDetector;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x1

    .line 22
    if-eq v0, v1, :cond_2

    .line 23
    .line 24
    const/4 p1, 0x3

    .line 25
    if-eq v0, p1, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->n:Lc5/q;

    .line 29
    .line 30
    if-eqz p1, :cond_5

    .line 31
    .line 32
    invoke-interface {p1}, Lc5/q;->c()V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->j:F

    .line 41
    .line 42
    sub-float/2addr v0, v2

    .line 43
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    iget v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->k:F

    .line 52
    .line 53
    sub-float/2addr v2, v3

    .line 54
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    iget v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->i:I

    .line 59
    .line 60
    int-to-float v4, v3

    .line 61
    cmpg-float v0, v0, v4

    .line 62
    .line 63
    if-gez v0, :cond_4

    .line 64
    .line 65
    int-to-float v0, v3

    .line 66
    cmpg-float v0, v2, v0

    .line 67
    .line 68
    if-gez v0, :cond_4

    .line 69
    .line 70
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->m:Z

    .line 71
    .line 72
    if-nez v0, :cond_4

    .line 73
    .line 74
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->e(Landroid/view/MotionEvent;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-nez v0, :cond_4

    .line 79
    .line 80
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    int-to-float v0, v0

    .line 89
    const/high16 v2, 0x40000000    # 2.0f

    .line 90
    .line 91
    div-float/2addr v0, v2

    .line 92
    cmpg-float p1, p1, v0

    .line 93
    .line 94
    if-gez p1, :cond_3

    .line 95
    .line 96
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->n:Lc5/q;

    .line 97
    .line 98
    if-eqz p1, :cond_4

    .line 99
    .line 100
    invoke-interface {p1}, Lc5/q;->b()V

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_3
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->n:Lc5/q;

    .line 105
    .line 106
    if-eqz p1, :cond_4

    .line 107
    .line 108
    invoke-interface {p1}, Lc5/q;->d()V

    .line 109
    .line 110
    .line 111
    :cond_4
    :goto_0
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->n:Lc5/q;

    .line 112
    .line 113
    if-eqz p1, :cond_5

    .line 114
    .line 115
    invoke-interface {p1}, Lc5/q;->c()V

    .line 116
    .line 117
    .line 118
    :cond_5
    :goto_1
    return v1
.end method

.method public final setContentContainer(Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    const-string v0, "container"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->o:Landroid/view/ViewGroup;

    .line 7
    .line 8
    return-void
.end method

.method public final setTapListener(Lc5/q;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;->n:Lc5/q;

    .line 7
    .line 8
    return-void
.end method
