.class public final Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;
.super Landroid/widget/ScrollView;
.source "ThumbDraggableVerticalScrollBarScrollView.kt"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "RestrictedApi"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$a;,
        Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u0015\n\u0002\u0008\r\u0008\u0007\u0018\u0000 x2\u00020\u0001:\u0002y\u001fB\'\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0003\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u000eJ\u001f\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008!\u0010\u000eJ\u000f\u0010\"\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\"\u0010\u000cJ\u000f\u0010#\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008#\u0010\u000eJ\u0017\u0010%\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010(\u001a\u00020\u00152\u0006\u0010\'\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008(\u0010&J\u000f\u0010)\u001a\u00020\u0015H\u0003\u00a2\u0006\u0004\u0008)\u0010\u0019J\'\u0010-\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008-\u0010.J\u001f\u00100\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u00080\u00101J\u000f\u00103\u001a\u000202H\u0002\u00a2\u0006\u0004\u00083\u00104J\'\u00107\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u00132\u0006\u00106\u001a\u000202H\u0002\u00a2\u0006\u0004\u00087\u00108J\'\u00109\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u00132\u0006\u00106\u001a\u000202H\u0002\u00a2\u0006\u0004\u00089\u00108J\u000f\u0010:\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008:\u0010\u0019J\u000f\u0010;\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008;\u0010<J\u0017\u0010>\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008A\u0010\u0012J7\u0010C\u001a\u00020\u00152\u0006\u0010B\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008C\u0010DJ\u0017\u0010G\u001a\u00020\u00152\u0006\u0010F\u001a\u00020EH\u0015\u00a2\u0006\u0004\u0008G\u0010HJ/\u0010K\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008K\u0010LJ/\u0010P\u001a\u00020\u00152\u0006\u0010M\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u00062\u0006\u0010O\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008P\u0010LJ\u0017\u0010Q\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008Q\u0010\u0012J\u0017\u0010R\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017\u00a2\u0006\u0004\u0008R\u0010\u0012R\u0016\u0010U\u001a\u0004\u0018\u00010S8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u0010TR\u0016\u0010V\u001a\u0004\u0018\u00010S8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010TR\u0014\u0010Y\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010XR\u0014\u0010Z\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010XR\u0014\u0010[\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010XR\u0014\u0010\\\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010XR\u0016\u0010_\u001a\u00020]8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\"\u0010^R\u0016\u0010`\u001a\u00020]8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008A\u0010^R\u0016\u0010b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010aR\u0016\u0010d\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u0010cR\u0016\u0010e\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010cR\u0016\u0010f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010XR\u0016\u0010g\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010cR\u0016\u0010i\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008h\u0010XR\u0016\u0010j\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010XR\u0016\u0010l\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008k\u0010XR\u0014\u0010p\u001a\u00020m8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008n\u0010oR\u0014\u0010r\u001a\u00020m8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008q\u0010oR*\u0010u\u001a\u00020\n2\u0006\u0010s\u001a\u00020\n8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008t\u0010a\u001a\u0004\u0008u\u0010\u000c\"\u0004\u0008v\u0010w\u00a8\u0006z"
    }
    d2 = {
        "Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;",
        "Landroid/widget/ScrollView;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "",
        "t",
        "()Z",
        "getScrollableRange",
        "()I",
        "Landroid/view/MotionEvent;",
        "ev",
        "n",
        "(Landroid/view/MotionEvent;)Z",
        "",
        "touchY",
        "Le7/E;",
        "u",
        "(F)V",
        "m",
        "()V",
        "currentY",
        "k",
        "getUsableViewHeight",
        "adjustedCurrentY",
        "trackHeight",
        "b",
        "(FI)F",
        "d",
        "o",
        "c",
        "delta",
        "i",
        "(I)V",
        "unconsumedY",
        "l",
        "h",
        "range",
        "extent",
        "viewHeight",
        "f",
        "(III)F",
        "thumbHeight",
        "g",
        "(IF)F",
        "Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;",
        "e",
        "()Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;",
        "thumbY",
        "dimensions",
        "r",
        "(FFLcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;)V",
        "s",
        "q",
        "getScrollFraction",
        "()F",
        "fraction",
        "j",
        "(F)I",
        "event",
        "p",
        "changed",
        "onLayout",
        "(ZIIII)V",
        "Landroid/graphics/Canvas;",
        "canvas",
        "dispatchDraw",
        "(Landroid/graphics/Canvas;)V",
        "oldl",
        "oldt",
        "onScrollChanged",
        "(IIII)V",
        "w",
        "oldw",
        "oldh",
        "onSizeChanged",
        "onInterceptTouchEvent",
        "onTouchEvent",
        "Landroid/graphics/drawable/Drawable;",
        "Landroid/graphics/drawable/Drawable;",
        "thumbNormal",
        "thumbPressed",
        "currentThumbDrawable",
        "I",
        "thumbWidth",
        "thumbPadding",
        "touchThumbWidth",
        "thumbMinHeight",
        "Landroid/graphics/Rect;",
        "Landroid/graphics/Rect;",
        "thumbBounds",
        "touchBounds",
        "Z",
        "isDraggingThumb",
        "F",
        "dragStartY",
        "dragStartFraction",
        "maxOverscroll",
        "currentFraction",
        "v",
        "dragStartTop",
        "dragStartScrollY",
        "x",
        "topOffset",
        "",
        "y",
        "[I",
        "consumed",
        "z",
        "offsetInWindow",
        "value",
        "A",
        "isFastScrollEnabled",
        "setFastScrollEnabled",
        "(Z)V",
        "B",
        "a",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final B:Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$a;


# instance fields
.field public A:Z

.field public final e:Landroid/graphics/drawable/Drawable;

.field public final i:Landroid/graphics/drawable/Drawable;

.field public j:Landroid/graphics/drawable/Drawable;

.field public final k:I

.field public final l:I

.field public final m:I

.field public final n:I

.field public o:Landroid/graphics/Rect;

.field public p:Landroid/graphics/Rect;

.field public q:Z

.field public r:F

.field public s:F

.field public t:I

.field public u:F

.field public v:I

.field public w:I

.field public x:I

.field public final y:[I

.field public final z:[I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->B:Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$a;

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

    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2
    .param p3    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 5
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->o:Landroid/graphics/Rect;

    .line 6
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->p:Landroid/graphics/Rect;

    const/4 v0, 0x2

    .line 7
    new-array v1, v0, [I

    iput-object v1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->y:[I

    .line 8
    new-array v0, v0, [I

    iput-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->z:[I

    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, v0}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    const/4 v0, 0x1

    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->setNestedScrollingEnabled(Z)V

    .line 11
    sget-object v0, Le/n;->V4:[I

    .line 12
    sget v1, Le/m;->j:I

    .line 13
    invoke-virtual {p1, p2, v0, p3, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const-string p2, "obtainStyledAttributes(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    :try_start_0
    sget p2, Le/n;->Y4:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p2

    iput-object p2, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->e:Landroid/graphics/drawable/Drawable;

    .line 15
    sget p3, Le/n;->a5:I

    invoke-virtual {p1, p3}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p3

    iput-object p3, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->i:Landroid/graphics/drawable/Drawable;

    .line 16
    sget p3, Le/n;->c5:I

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v1, Le/d;->c:I

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v0

    .line 18
    invoke-virtual {p1, p3, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->k:I

    .line 19
    sget p3, Le/n;->Z4:I

    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v1, Le/d;->c:I

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v0

    .line 21
    invoke-virtual {p1, p3, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->l:I

    .line 22
    sget p3, Le/n;->b5:I

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v1, Le/d;->a:I

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v0

    .line 24
    invoke-virtual {p1, p3, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->m:I

    .line 25
    sget p3, Le/n;->X4:I

    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget v1, Le/d;->d:I

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v0

    .line 27
    invoke-virtual {p1, p3, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->n:I

    .line 28
    sget p3, Le/n;->W4:I

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    const/high16 v1, 0x43960000    # 300.0f

    mul-float/2addr v0, v1

    invoke-static {v0}, Lv7/a;->d(F)I

    move-result v0

    .line 30
    invoke-virtual {p1, p3, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->t:I

    .line 31
    iput-object p2, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->j:Landroid/graphics/drawable/Drawable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 33
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->isLayoutRequested()Z

    move-result p1

    if-nez p1, :cond_0

    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    move-result p1

    invoke-static {p0, p1}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->a(Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;I)V

    goto :goto_0

    .line 35
    :cond_0
    new-instance p1, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$c;

    invoke-direct {p1, p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$c;-><init>(Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;)V

    invoke-virtual {p0, p1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    :goto_0
    return-void

    :catchall_0
    move-exception p2

    .line 36
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    throw p2
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    .line 2
    sget p3, Le/b;->K:I

    .line 3
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static final synthetic a(Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->v:I

    .line 2
    .line 3
    return-void
.end method

.method private final getScrollFraction()F
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->getScrollableRange()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-gtz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    int-to-float v1, v1

    .line 14
    int-to-float v0, v0

    .line 15
    div-float v0, v1, v0

    .line 16
    .line 17
    :goto_0
    return v0
.end method

.method private final getScrollableRange()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->computeVerticalScrollRange()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->computeVerticalScrollExtent()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v0, v1}, Lz7/l;->c(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method private final getUsableViewHeight()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    sub-int/2addr v0, v1

    .line 15
    return v0
.end method


# virtual methods
.method public final b(FI)F
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->r:F

    .line 2
    .line 3
    sub-float/2addr p1, v0

    .line 4
    int-to-float p2, p2

    .line 5
    div-float/2addr p1, p2

    .line 6
    return p1
.end method

.method public final c()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->u:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpg-float v2, v0, v1

    .line 5
    .line 6
    const/high16 v3, 0x3f800000    # 1.0f

    .line 7
    .line 8
    if-gez v2, :cond_0

    .line 9
    .line 10
    neg-float v0, v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sub-float/2addr v0, v3

    .line 13
    :goto_0
    iget v2, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->t:I

    .line 14
    .line 15
    int-to-float v2, v2

    .line 16
    mul-float/2addr v0, v2

    .line 17
    invoke-static {v0}, Lv7/a;->d(F)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget v2, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->u:F

    .line 22
    .line 23
    cmpg-float v1, v2, v1

    .line 24
    .line 25
    if-gez v1, :cond_1

    .line 26
    .line 27
    neg-int v0, v0

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    cmpl-float v1, v2, v3

    .line 30
    .line 31
    if-lez v1, :cond_2

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    const/4 v0, 0x0

    .line 35
    :goto_1
    return v0
.end method

.method public final d()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->u:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/high16 v2, 0x3f800000    # 1.0f

    .line 5
    .line 6
    invoke-static {v0, v1, v2}, Lz7/l;->i(FFF)F

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->j(F)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    sub-int/2addr v0, v1

    .line 19
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->o()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->c()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    :cond_0
    return v0
.end method

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "RestrictedApi"
        }
    .end annotation

    .line 1
    const-string v0, "canvas"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/view/View;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->t()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    int-to-float v0, v0

    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->j:Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object v1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->o:Landroid/graphics/Rect;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->j:Landroid/graphics/drawable/Drawable;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final e()Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->j:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->k:I

    .line 11
    .line 12
    :goto_0
    const/4 v1, 0x1

    .line 13
    invoke-static {v0, v1}, Lz7/l;->c(II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget v1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->k:I

    .line 18
    .line 19
    iget-object v2, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->i:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/4 v2, 0x0

    .line 29
    :goto_1
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    new-instance v2, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;

    .line 34
    .line 35
    invoke-direct {v2, v0, v1}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;-><init>(II)V

    .line 36
    .line 37
    .line 38
    return-object v2
.end method

.method public final f(III)F
    .locals 0

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    int-to-float p2, p2

    .line 4
    int-to-float p1, p1

    .line 5
    div-float/2addr p2, p1

    .line 6
    int-to-float p1, p3

    .line 7
    mul-float/2addr p2, p1

    .line 8
    iget p1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->n:I

    .line 9
    .line 10
    int-to-float p1, p1

    .line 11
    invoke-static {p2, p1}, Lz7/l;->b(FF)F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    return p1
.end method

.method public final g(IF)F
    .locals 2

    .line 1
    int-to-float p1, p1

    .line 2
    sub-float/2addr p1, p2

    .line 3
    iget-boolean p2, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->q:Z

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iget p2, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->u:F

    .line 9
    .line 10
    const/high16 v1, 0x3f800000    # 1.0f

    .line 11
    .line 12
    invoke-static {p2, v0, v1}, Lz7/l;->i(FFF)F

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-direct {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->getScrollFraction()F

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    int-to-float v1, v1

    .line 26
    mul-float/2addr p1, p2

    .line 27
    invoke-static {p1, v0}, Lz7/l;->b(FF)F

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    add-float/2addr v1, p1

    .line 32
    return v1
.end method

.method public final h()V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "RestrictedApi"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->getUsableViewHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-gtz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->computeVerticalScrollRange()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->computeVerticalScrollExtent()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-direct {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->getScrollableRange()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-lez v3, :cond_2

    .line 21
    .line 22
    iget-boolean v3, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->A:Z

    .line 23
    .line 24
    if-nez v3, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p0, v1, v2, v0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->f(III)F

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->g(IF)F

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iget v2, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->v:I

    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    sub-int/2addr v2, v3

    .line 42
    iput v2, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->x:I

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->e()Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {p0, v0, v1, v2}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->r(FFLcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v0, v1, v2}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->s(FFLcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->o:Landroid/graphics/Rect;

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/graphics/Rect;->setEmpty()V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->p:Landroid/graphics/Rect;

    .line 61
    .line 62
    invoke-virtual {v0}, Landroid/graphics/Rect;->setEmpty()V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final i(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->q()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->y:[I

    .line 5
    .line 6
    iget-object v1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->z:[I

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-virtual {p0, v2, p1, v0, v1}, Landroid/view/View;->dispatchNestedPreScroll(II[I[I)Z

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->y:[I

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    aget v0, v0, v1

    .line 16
    .line 17
    sub-int/2addr p1, v0

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->l(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final j(F)I
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->getScrollableRange()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v1, v0

    .line 6
    mul-float/2addr p1, v1

    .line 7
    invoke-static {p1}, Lv7/a;->d(F)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {p1, v1, v0}, Lz7/l;->j(III)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public final k(F)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->x:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sub-float/2addr p1, v0

    .line 5
    invoke-direct {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->getUsableViewHeight()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_3

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->getScrollableRange()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-gez v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->o:Landroid/graphics/Rect;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    sub-int/2addr v0, v1

    .line 25
    if-gtz v0, :cond_1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    invoke-virtual {p0, p1, v0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->b(FI)F

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iget v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->s:F

    .line 33
    .line 34
    add-float/2addr v0, p1

    .line 35
    iput v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->u:F

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->d()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->i(I)V

    .line 44
    .line 45
    .line 46
    :cond_2
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->h()V

    .line 47
    .line 48
    .line 49
    :cond_3
    :goto_0
    return-void
.end method

.method public final l(I)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v1, p1}, Landroid/view/View;->scrollBy(II)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    sub-int v5, v2, v0

    .line 14
    .line 15
    sub-int v7, p1, v5

    .line 16
    .line 17
    iget-object p1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->y:[I

    .line 18
    .line 19
    aput v1, p1, v1

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    aput v1, p1, v0

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    iget-object v8, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->z:[I

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    move-object v3, p0

    .line 29
    invoke-virtual/range {v3 .. v8}, Landroid/view/View;->dispatchNestedScroll(IIII[I)Z

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final m()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->q:Z

    .line 3
    .line 4
    iput v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->x:I

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    iput v1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->v:I

    .line 11
    .line 12
    iget-object v1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->e:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    iput-object v1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->j:Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->stopNestedScroll()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-interface {v1, v0}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->h()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final n(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->h()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->p(Landroid/view/MotionEvent;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->u(F)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public final o()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->u:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpg-float v1, v0, v1

    .line 5
    .line 6
    if-ltz v1, :cond_1

    .line 7
    .line 8
    const/high16 v1, 0x3f800000    # 1.0f

    .line 9
    .line 10
    cmpl-float v0, v0, v1

    .line 11
    .line 12
    if-lez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 18
    :goto_1
    return v0
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    const-string v0, "ev"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->A:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-super {p0, p1}, Landroid/widget/ScrollView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->n(Landroid/view/MotionEvent;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_1
    invoke-super {p0, p1}, Landroid/widget/ScrollView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1
.end method

.method public onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/ScrollView;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->q:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget p1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->v:I

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    sub-int/2addr p1, p2

    .line 15
    iput p1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->x:I

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->h()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onScrollChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onScrollChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->q:Z

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->h()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/ScrollView;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->h()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .line 1
    const-string v0, "ev"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->A:Z

    .line 7
    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->q:Z

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq v0, v1, :cond_2

    .line 21
    .line 22
    const/4 v2, 0x2

    .line 23
    if-eq v0, v2, :cond_1

    .line 24
    .line 25
    const/4 v2, 0x3

    .line 26
    if-eq v0, v2, :cond_2

    .line 27
    .line 28
    invoke-super {p0, p1}, Landroid/widget/ScrollView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    return p1

    .line 33
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->k(F)V

    .line 38
    .line 39
    .line 40
    return v1

    .line 41
    :cond_2
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->m()V

    .line 42
    .line 43
    .line 44
    return v1

    .line 45
    :cond_3
    :goto_0
    invoke-super {p0, p1}, Landroid/widget/ScrollView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    return p1
.end method

.method public final p(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->p:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Rect;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->p:Landroid/graphics/Rect;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    float-to-int v1, v1

    .line 18
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    float-to-int p1, p1

    .line 23
    invoke-virtual {v0, v1, p1}, Landroid/graphics/Rect;->contains(II)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public final q()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->y:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aput v1, v0, v1

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    aput v1, v0, v2

    .line 8
    .line 9
    iget-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->z:[I

    .line 10
    .line 11
    aput v1, v0, v1

    .line 12
    .line 13
    aput v1, v0, v2

    .line 14
    .line 15
    return-void
.end method

.method public final r(FFLcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p3}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;->a()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    iget v1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->l:I

    .line 11
    .line 12
    sub-int/2addr v0, v1

    .line 13
    iget-object v1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->o:Landroid/graphics/Rect;

    .line 14
    .line 15
    invoke-static {p1}, Lv7/a;->d(F)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {p3}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;->a()I

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    add-int/2addr p3, v0

    .line 24
    add-float/2addr p1, p2

    .line 25
    invoke-static {p1}, Lv7/a;->d(F)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-virtual {v1, v0, v2, p3, p1}, Landroid/graphics/Rect;->set(IIII)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final s(FFLcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->m:I

    .line 6
    .line 7
    invoke-virtual {p3}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView$b;->b()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    invoke-static {v1, p3}, Ljava/lang/Math;->max(II)I

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    sub-int/2addr v0, p3

    .line 16
    iget-object p3, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->p:Landroid/graphics/Rect;

    .line 17
    .line 18
    invoke-static {p1}, Lv7/a;->d(F)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    add-float/2addr p1, p2

    .line 27
    invoke-static {p1}, Lv7/a;->d(F)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-virtual {p3, v0, v1, v2, p1}, Landroid/graphics/Rect;->set(IIII)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final setFastScrollEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->A:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->h()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final t()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->getScrollableRange()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->o:Landroid/graphics/Rect;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-lez v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    return v0
.end method

.method public final u(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->i:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->j:Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->h()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 9
    .line 10
    .line 11
    iput p1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->r:F

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->getScrollFraction()F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->s:F

    .line 18
    .line 19
    iput p1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->u:F

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    iput-boolean p1, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->q:Z

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->v:I

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iput v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->w:I

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    iput v0, p0, Lcom/adguard/android/ui/view/ThumbDraggableVerticalScrollBarScrollView;->x:I

    .line 38
    .line 39
    const/4 v0, 0x2

    .line 40
    invoke-virtual {p0, v0}, Landroid/view/View;->startNestedScroll(I)Z

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_0

    .line 48
    .line 49
    invoke-interface {v0, p1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 50
    .line 51
    .line 52
    :cond_0
    return-void
.end method
