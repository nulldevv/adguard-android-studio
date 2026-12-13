.class public final Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;
.super Landroid/view/View;
.source "ChartView.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B1\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0003\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0003\u0010\u0008\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J-\u0010\u001a\u001a\u00020\r2\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0008\u0008\u0001\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0008\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ%\u0010#\u001a\u00020\r2\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008#\u0010$J%\u0010%\u001a\u00020\r2\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008%\u0010$R0\u0010-\u001a\u0010\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u0003\u0018\u00010&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*\"\u0004\u0008+\u0010,R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010/R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u00102R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00102R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u0016\u0010=\u001a\u0002088\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010:R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0014\u0010D\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010C\u00a8\u0006E"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;",
        "Landroid/view/View;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "defStyleRes",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;II)V",
        "Landroid/graphics/Canvas;",
        "canvas",
        "Le7/E;",
        "onDraw",
        "(Landroid/graphics/Canvas;)V",
        "widthMeasureSpec",
        "heightMeasureSpec",
        "onMeasure",
        "(II)V",
        "Landroid/view/MotionEvent;",
        "event",
        "",
        "onTouchEvent",
        "(Landroid/view/MotionEvent;)Z",
        "set",
        "i",
        "(Landroid/util/AttributeSet;II)V",
        "Landroid/graphics/Rect;",
        "rect",
        "h",
        "(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V",
        "",
        "Lm5/f;",
        "lines",
        "g",
        "(Ljava/util/List;Landroid/graphics/Rect;)V",
        "f",
        "Lm5/d;",
        "e",
        "Lm5/d;",
        "getAdapter",
        "()Lm5/d;",
        "setAdapter",
        "(Lm5/d;)V",
        "adapter",
        "Landroid/graphics/Bitmap;",
        "Landroid/graphics/Bitmap;",
        "cachedGridBitmap",
        "j",
        "I",
        "gridWidthCount",
        "k",
        "gridHeightCount",
        "l",
        "gridColor",
        "",
        "m",
        "F",
        "gridStrokeWidth",
        "n",
        "gridCenterLinesVerticalOffset",
        "Landroid/graphics/Paint;",
        "o",
        "Landroid/graphics/Paint;",
        "gridPaint",
        "p",
        "Landroid/graphics/Rect;",
        "fullDrawingRect",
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
.field public e:Lm5/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm5/d<",
            "***>;"
        }
    .end annotation
.end field

.field public i:Landroid/graphics/Bitmap;

.field public j:I

.field public k:I

.field public l:I
    .annotation build Landroidx/annotation/ColorInt;
    .end annotation
.end field

.field public m:F
    .annotation build Landroidx/annotation/Px;
    .end annotation
.end field

.field public n:F
    .annotation build Landroidx/annotation/Px;
    .end annotation
.end field

.field public final o:Landroid/graphics/Paint;

.field public final p:Landroid/graphics/Rect;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 8

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v6, 0xc

    const/4 v7, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v7}, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1
    .param p3    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/StyleRes;
        .end annotation
    .end param

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    invoke-virtual {p0, p2, p3, p4}, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->i(Landroid/util/AttributeSet;II)V

    .line 6
    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    .line 7
    iget p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->l:I

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 8
    sget-object p2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 9
    iget p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->m:F

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 10
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->o:Landroid/graphics/Paint;

    .line 11
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->p:Landroid/graphics/Rect;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    .line 2
    sget p3, Li3/b;->d:I

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 3
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public static final synthetic a(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->n:F

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic b(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->l:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic c(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->k:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic d(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->m:F

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic e(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->j:I

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final f(Ljava/util/List;Landroid/graphics/Rect;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lm5/f;",
            ">;",
            "Landroid/graphics/Rect;",
            ")V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->k:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-gt v0, v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    sub-int/2addr v0, v1

    .line 8
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    iget v3, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->k:I

    .line 13
    .line 14
    div-int/2addr v2, v3

    .line 15
    if-gt v1, v0, :cond_1

    .line 16
    .line 17
    :goto_0
    new-instance v3, Lm5/f;

    .line 18
    .line 19
    new-instance v4, Lm5/e;

    .line 20
    .line 21
    iget v5, p2, Landroid/graphics/Rect;->left:I

    .line 22
    .line 23
    iget v6, p2, Landroid/graphics/Rect;->top:I

    .line 24
    .line 25
    mul-int v7, v2, v1

    .line 26
    .line 27
    add-int/2addr v6, v7

    .line 28
    invoke-direct {v4, v5, v6}, Lm5/e;-><init>(II)V

    .line 29
    .line 30
    .line 31
    new-instance v5, Lm5/e;

    .line 32
    .line 33
    iget v6, p2, Landroid/graphics/Rect;->right:I

    .line 34
    .line 35
    iget v8, p2, Landroid/graphics/Rect;->top:I

    .line 36
    .line 37
    add-int/2addr v8, v7

    .line 38
    invoke-direct {v5, v6, v8}, Lm5/e;-><init>(II)V

    .line 39
    .line 40
    .line 41
    invoke-direct {v3, v4, v5}, Lm5/f;-><init>(Lm5/e;Lm5/e;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    if-eq v1, v0, :cond_1

    .line 48
    .line 49
    add-int/lit8 v1, v1, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    return-void
.end method

.method public final g(Ljava/util/List;Landroid/graphics/Rect;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lm5/f;",
            ">;",
            "Landroid/graphics/Rect;",
            ")V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->j:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-gt v0, v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->j:I

    .line 13
    .line 14
    rem-int/lit8 v3, v2, 0x2

    .line 15
    .line 16
    if-nez v3, :cond_1

    .line 17
    .line 18
    div-int/lit8 v2, v2, 0x2

    .line 19
    .line 20
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    div-int/lit8 v2, v2, 0x2

    .line 29
    .line 30
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->j:I

    .line 38
    .line 39
    div-int/lit8 v2, v2, 0x2

    .line 40
    .line 41
    add-int/2addr v2, v1

    .line 42
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    :goto_0
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    iget v3, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->j:I

    .line 54
    .line 55
    div-int/2addr v2, v3

    .line 56
    sub-int/2addr v3, v1

    .line 57
    if-gt v1, v3, :cond_3

    .line 58
    .line 59
    :goto_1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_2

    .line 68
    .line 69
    const/4 v4, 0x0

    .line 70
    goto :goto_2

    .line 71
    :cond_2
    iget v4, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->n:F

    .line 72
    .line 73
    :goto_2
    new-instance v5, Lm5/f;

    .line 74
    .line 75
    new-instance v6, Lm5/e;

    .line 76
    .line 77
    mul-int v7, v2, v1

    .line 78
    .line 79
    iget v8, p2, Landroid/graphics/Rect;->top:I

    .line 80
    .line 81
    int-to-float v8, v8

    .line 82
    add-float/2addr v8, v4

    .line 83
    invoke-direct {v6, v7, v8}, Lm5/e;-><init>(IF)V

    .line 84
    .line 85
    .line 86
    new-instance v8, Lm5/e;

    .line 87
    .line 88
    iget v9, p2, Landroid/graphics/Rect;->bottom:I

    .line 89
    .line 90
    int-to-float v9, v9

    .line 91
    sub-float/2addr v9, v4

    .line 92
    invoke-direct {v8, v7, v9}, Lm5/e;-><init>(IF)V

    .line 93
    .line 94
    .line 95
    invoke-direct {v5, v6, v8}, Lm5/f;-><init>(Lm5/e;Lm5/e;)V

    .line 96
    .line 97
    .line 98
    invoke-interface {p1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    if-eq v1, v3, :cond_3

    .line 102
    .line 103
    add-int/lit8 v1, v1, 0x1

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_3
    return-void
.end method

.method public final getAdapter()Lm5/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm5/d<",
            "***>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->e:Lm5/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->i:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    const-string v1, "cachedGridBitmap"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {v1}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    move-object v0, v3

    .line 15
    :cond_0
    invoke-virtual {p1, v0, v2, v2, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getWidth()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getHeight()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 28
    .line 29
    invoke-static {v0, v4, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v4, "createBitmap(...)"

    .line 34
    .line 35
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->i:Landroid/graphics/Bitmap;

    .line 39
    .line 40
    new-instance v0, Landroid/graphics/Canvas;

    .line 41
    .line 42
    iget-object v4, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->i:Landroid/graphics/Bitmap;

    .line 43
    .line 44
    if-nez v4, :cond_2

    .line 45
    .line 46
    invoke-static {v1}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    move-object v4, v3

    .line 50
    :cond_2
    invoke-direct {v0, v4}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 51
    .line 52
    .line 53
    new-instance v4, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v4, p2}, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->g(Ljava/util/List;Landroid/graphics/Rect;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v4, p2}, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->f(Ljava/util/List;Landroid/graphics/Rect;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_3

    .line 73
    .line 74
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    check-cast v4, Lm5/f;

    .line 79
    .line 80
    invoke-virtual {v4}, Lm5/f;->b()Lm5/e;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-virtual {v5}, Lm5/a;->a()Ljava/lang/Number;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    invoke-virtual {v4}, Lm5/f;->b()Lm5/e;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    invoke-virtual {v5}, Lm5/a;->b()Ljava/lang/Number;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    invoke-virtual {v4}, Lm5/f;->a()Lm5/e;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    invoke-virtual {v5}, Lm5/a;->a()Ljava/lang/Number;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    invoke-virtual {v4}, Lm5/f;->a()Lm5/e;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-virtual {v4}, Lm5/a;->b()Ljava/lang/Number;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 125
    .line 126
    .line 127
    move-result v9

    .line 128
    iget-object v10, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->o:Landroid/graphics/Paint;

    .line 129
    .line 130
    move-object v5, v0

    .line 131
    invoke-virtual/range {v5 .. v10}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_3
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->i:Landroid/graphics/Bitmap;

    .line 136
    .line 137
    if-nez p2, :cond_4

    .line 138
    .line 139
    invoke-static {v1}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    move-object p2, v3

    .line 143
    :cond_4
    invoke-virtual {p1, p2, v2, v2, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 144
    .line 145
    .line 146
    return-void
.end method

.method public final i(Landroid/util/AttributeSet;II)V
    .locals 6
    .param p2    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/StyleRes;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getContext(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v2, Li3/j;->B:[I

    .line 11
    .line 12
    const-string v1, "ChartView"

    .line 13
    .line 14
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v5, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView$a;

    .line 18
    .line 19
    invoke-direct {v5, p0}, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;)V

    .line 20
    .line 21
    .line 22
    move-object v1, p1

    .line 23
    move v3, p2

    .line 24
    move v4, p3

    .line 25
    invoke-static/range {v0 .. v5}, Ly3/j;->d(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 2

    .line 1
    const-string v0, "canvas"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getWidth()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-lez v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getHeight()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-gtz v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->p:Landroid/graphics/Rect;

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->p:Landroid/graphics/Rect;

    .line 34
    .line 35
    invoke-virtual {p0, p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->h(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->e:Lm5/d;

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->p:Landroid/graphics/Rect;

    .line 43
    .line 44
    invoke-virtual {v0, p1, v1}, Lm5/d;->d(Landroid/graphics/Canvas;Landroid/graphics/Rect;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    const/4 v0, 0x1

    .line 49
    if-ne p1, v0, :cond_1

    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_0
    return-void
.end method

.method public onMeasure(II)V
    .locals 2

    .line 1
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/high16 v1, -0x80000000

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iget p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->j:I

    .line 20
    .line 21
    div-int p2, p1, p2

    .line 22
    .line 23
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->k:I

    .line 24
    .line 25
    mul-int/2addr p2, v0

    .line 26
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->e:Lm5/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    int-to-float v1, v1

    .line 10
    invoke-virtual {v0, p1, v1}, Lm5/d;->j(Landroid/view/MotionEvent;F)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 18
    .line 19
    .line 20
    return v1

    .line 21
    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    return p1
.end method

.method public final setAdapter(Lm5/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm5/d<",
            "***>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->e:Lm5/d;

    .line 2
    .line 3
    return-void
.end method
