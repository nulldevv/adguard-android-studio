.class public final Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;
.super Landroid/view/View;
.source "StoryProgressView.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000i\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0014\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0008\u0005*\u0001M\u0018\u00002\u00020\u0001B\'\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000c2\u0006\u0010\u0011\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000c2\u0006\u0010\u0014\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0015\u0010\u0013J\u0015\u0010\u0018\u001a\u00020\u000c2\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u000c2\u0006\u0010\u001b\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001f\u0010\u0010J\u001f\u0010!\u001a\u00020\u000c2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010#\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008#\u0010\u0010J\u000f\u0010$\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008$\u0010\u0010J\u001f\u0010\'\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\'\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008+\u0010,R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u0010-R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u0010-R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00106R\u0014\u00109\u001a\u0002048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00106R\u0016\u0010;\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010-R\u0016\u0010>\u001a\u00020<8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010=R\u0016\u0010@\u001a\u00020<8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010=R\u0016\u0010C\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008A\u0010BR\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010BR\u0016\u0010\u001c\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u001a\u0010L\u001a\u00020G8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008H\u0010I\u001a\u0004\u0008J\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010O\u00a8\u0006Q"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;",
        "Landroid/view/View;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "Landroid/graphics/Canvas;",
        "canvas",
        "Le7/E;",
        "onDraw",
        "(Landroid/graphics/Canvas;)V",
        "onDetachedFromWindow",
        "()V",
        "n",
        "setSegmentsCount",
        "(I)V",
        "index",
        "setCurrent",
        "",
        "fraction",
        "setProgress",
        "(F)V",
        "",
        "durationMs",
        "startFraction",
        "d",
        "(JF)V",
        "c",
        "remainingMs",
        "e",
        "(FJ)V",
        "i",
        "f",
        "attribute",
        "fallback",
        "h",
        "(II)I",
        "Landroid/content/res/TypedArray;",
        "attributes",
        "g",
        "(Landroid/content/res/TypedArray;II)I",
        "I",
        "segmentsCount",
        "current",
        "",
        "j",
        "[F",
        "progresses",
        "Landroid/graphics/Paint;",
        "k",
        "Landroid/graphics/Paint;",
        "backgroundPaint",
        "l",
        "fillPaint",
        "m",
        "gapPx",
        "",
        "Z",
        "isPlaying",
        "o",
        "isPaused",
        "p",
        "J",
        "startedAtMs",
        "q",
        "r",
        "F",
        "Landroid/content/res/ColorStateList;",
        "s",
        "Landroid/content/res/ColorStateList;",
        "getCloseIconTint$common_release",
        "()Landroid/content/res/ColorStateList;",
        "closeIconTint",
        "com/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a",
        "t",
        "Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;",
        "progressFrame",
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
.field public e:I

.field public i:I

.field public j:[F

.field public final k:Landroid/graphics/Paint;

.field public final l:Landroid/graphics/Paint;

.field public m:I

.field public n:Z

.field public o:Z

.field public p:J

.field public q:J

.field public r:F

.field public final s:Landroid/content/res/ColorStateList;

.field public final t:Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;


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

    invoke-direct/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 8

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v0, 0x0

    .line 4
    new-array v1, v0, [F

    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->j:[F

    .line 5
    new-instance v1, Landroid/graphics/Paint;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->k:Landroid/graphics/Paint;

    .line 6
    new-instance v3, Landroid/graphics/Paint;

    invoke-direct {v3, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->l:Landroid/graphics/Paint;

    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    sget v4, Li3/d;->a:I

    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    iput v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->m:I

    .line 8
    new-instance v2, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;

    invoke-direct {v2, p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;)V

    iput-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->t:Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;

    const v2, 0x1010030

    .line 9
    invoke-virtual {p0, v2, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->h(II)I

    move-result v2

    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v4

    const v5, 0x1010033

    filled-new-array {v5}, [I

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v4

    const-string v5, "obtainStyledAttributes(...)"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/high16 v6, 0x3f800000    # 1.0f

    .line 11
    invoke-virtual {v4, v0, v6}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    const/4 v7, 0x0

    invoke-static {v0, v7, v6}, Lz7/l;->i(FFF)F

    move-result v0

    .line 12
    invoke-virtual {v4}, Landroid/content/res/TypedArray;->recycle()V

    .line 13
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    move-result v4

    int-to-float v4, v4

    mul-float/2addr v4, v0

    invoke-static {v4}, Lv7/a;->d(F)I

    move-result v0

    invoke-static {v2, v0}, Landroidx/core/graphics/ColorUtils;->setAlphaComponent(II)I

    move-result v0

    .line 14
    sget v4, Li3/b;->Y:I

    invoke-virtual {p0, v4, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->h(II)I

    move-result v0

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 15
    sget v0, Li3/b;->X:I

    invoke-virtual {p0, v0, v2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->h(II)I

    move-result v0

    invoke-virtual {v3, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 16
    sget v0, Li3/b;->W:I

    invoke-virtual {p0, v0, v2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->h(II)I

    move-result v0

    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    const-string v2, "valueOf(...)"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->s:Landroid/content/res/ColorStateList;

    .line 17
    sget-object v0, Li3/j;->v5:[I

    sget v2, Li3/i;->l:I

    invoke-virtual {p1, p2, v0, p3, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    invoke-static {p1, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    sget p2, Li3/j;->y5:I

    invoke-virtual {v1}, Landroid/graphics/Paint;->getColor()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->g(Landroid/content/res/TypedArray;II)I

    move-result p2

    invoke-virtual {v1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 19
    sget p2, Li3/j;->x5:I

    invoke-virtual {v3}, Landroid/graphics/Paint;->getColor()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->g(Landroid/content/res/TypedArray;II)I

    move-result p2

    invoke-virtual {v3, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 20
    sget p2, Li3/j;->w5:I

    iget p3, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->m:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    iput p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->m:I

    .line 21
    sget-object p2, Le7/E;->a:Le7/E;

    .line 22
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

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
    invoke-direct {p0, p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static final synthetic a(Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->n:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic b(Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->i()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->n:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->i()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->f()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->o:Z

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final d(JF)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->c()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/high16 v1, 0x3f800000    # 1.0f

    .line 6
    .line 7
    invoke-static {p3, v0, v1}, Lz7/l;->i(FFF)F

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 12
    .line 13
    float-to-double v2, p3

    .line 14
    sub-double/2addr v0, v2

    .line 15
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    invoke-static {p1, p2, v2, v3}, Lz7/l;->d(JJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide p1

    .line 21
    long-to-double p1, p1

    .line 22
    mul-double/2addr v0, p1

    .line 23
    invoke-static {v0, v1}, Lv7/a;->e(D)J

    .line 24
    .line 25
    .line 26
    move-result-wide p1

    .line 27
    invoke-virtual {p0, p3, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->e(FJ)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final e(FJ)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->o:Z

    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->setProgress(F)V

    .line 5
    .line 6
    .line 7
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->e:I

    .line 8
    .line 9
    iget v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->i:I

    .line 10
    .line 11
    if-ltz v1, :cond_0

    .line 12
    .line 13
    if-ge v1, v0, :cond_0

    .line 14
    .line 15
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->r:F

    .line 16
    .line 17
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    invoke-static {p2, p3, v0, v1}, Lz7/l;->d(JJ)J

    .line 20
    .line 21
    .line 22
    move-result-wide p1

    .line 23
    iput-wide p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->q:J

    .line 24
    .line 25
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 26
    .line 27
    .line 28
    move-result-wide p1

    .line 29
    iput-wide p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->p:J

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    iput-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->n:Z

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->i()V

    .line 35
    .line 36
    .line 37
    iget-boolean p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->n:Z

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->t:Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method

.method public final f()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->n:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->t:Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final g(Landroid/content/res/TypedArray;II)I
    .locals 2

    .line 1
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return p3

    .line 8
    :cond_0
    iget v0, v0, Landroid/util/TypedValue;->type:I

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 15
    .line 16
    .line 17
    move-result p3

    .line 18
    :goto_0
    return p3
.end method

.method public final getCloseIconTint$common_release()Landroid/content/res/ColorStateList;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->s:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h(II)I
    .locals 3

    .line 1
    new-instance v0, Landroid/util/TypedValue;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-virtual {v1, p1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    return p2

    .line 22
    :cond_0
    iget p1, v0, Landroid/util/TypedValue;->type:I

    .line 23
    .line 24
    const/16 v1, 0x1c

    .line 25
    .line 26
    if-gt v1, p1, :cond_1

    .line 27
    .line 28
    const/16 v1, 0x20

    .line 29
    .line 30
    if-ge p1, v1, :cond_1

    .line 31
    .line 32
    iget p2, v0, Landroid/util/TypedValue;->data:I

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget p1, v0, Landroid/util/TypedValue;->resourceId:I

    .line 36
    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iget p2, v0, Landroid/util/TypedValue;->resourceId:I

    .line 44
    .line 45
    invoke-static {p1, p2}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    :cond_2
    :goto_0
    return p2
.end method

.method public final i()V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    iget-wide v3, v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->p:J

    .line 8
    .line 9
    sub-long/2addr v1, v3

    .line 10
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    invoke-static {v1, v2, v3, v4}, Lz7/l;->d(JJ)J

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    iget-wide v5, v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->q:J

    .line 17
    .line 18
    cmp-long v3, v5, v3

    .line 19
    .line 20
    const/high16 v4, 0x3f800000    # 1.0f

    .line 21
    .line 22
    if-nez v3, :cond_0

    .line 23
    .line 24
    move v3, v4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget v3, v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->r:F

    .line 27
    .line 28
    float-to-double v7, v3

    .line 29
    sub-float v3, v4, v3

    .line 30
    .line 31
    float-to-double v9, v3

    .line 32
    long-to-double v11, v1

    .line 33
    long-to-double v5, v5

    .line 34
    div-double v13, v11, v5

    .line 35
    .line 36
    const-wide/16 v15, 0x0

    .line 37
    .line 38
    const-wide/high16 v17, 0x3ff0000000000000L    # 1.0

    .line 39
    .line 40
    invoke-static/range {v13 .. v18}, Lz7/l;->h(DDD)D

    .line 41
    .line 42
    .line 43
    move-result-wide v5

    .line 44
    mul-double/2addr v9, v5

    .line 45
    add-double/2addr v7, v9

    .line 46
    double-to-float v3, v7

    .line 47
    :goto_0
    iget v5, v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->e:I

    .line 48
    .line 49
    iget v6, v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->i:I

    .line 50
    .line 51
    if-ltz v6, :cond_1

    .line 52
    .line 53
    if-ge v6, v5, :cond_1

    .line 54
    .line 55
    iget-object v5, v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->j:[F

    .line 56
    .line 57
    const/4 v7, 0x0

    .line 58
    invoke-static {v3, v7, v4}, Lz7/l;->i(FFF)F

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    aput v3, v5, v6

    .line 63
    .line 64
    :cond_1
    iget-wide v3, v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->q:J

    .line 65
    .line 66
    cmp-long v1, v1, v3

    .line 67
    .line 68
    if-ltz v1, :cond_2

    .line 69
    .line 70
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->f()V

    .line 71
    .line 72
    .line 73
    :cond_2
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->c()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 12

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
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->e:I

    .line 10
    .line 11
    if-gtz v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->n:Z

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->i()V

    .line 19
    .line 20
    .line 21
    :cond_1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->m:I

    .line 22
    .line 23
    iget v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->e:I

    .line 24
    .line 25
    add-int/lit8 v1, v1, -0x1

    .line 26
    .line 27
    mul-int/2addr v0, v1

    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    sub-int/2addr v1, v0

    .line 33
    int-to-float v0, v1

    .line 34
    iget v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->e:I

    .line 35
    .line 36
    int-to-float v1, v1

    .line 37
    div-float/2addr v0, v1

    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    int-to-float v1, v1

    .line 43
    iget v8, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->e:I

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    const/4 v3, 0x0

    .line 47
    move v10, v2

    .line 48
    move v9, v3

    .line 49
    :goto_0
    if-ge v9, v8, :cond_2

    .line 50
    .line 51
    add-float v11, v10, v0

    .line 52
    .line 53
    const/4 v4, 0x0

    .line 54
    iget-object v7, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->k:Landroid/graphics/Paint;

    .line 55
    .line 56
    move-object v2, p1

    .line 57
    move v3, v10

    .line 58
    move v5, v11

    .line 59
    move v6, v1

    .line 60
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 61
    .line 62
    .line 63
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->j:[F

    .line 64
    .line 65
    aget v2, v2, v9

    .line 66
    .line 67
    mul-float/2addr v2, v0

    .line 68
    add-float v5, v10, v2

    .line 69
    .line 70
    iget-object v7, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->l:Landroid/graphics/Paint;

    .line 71
    .line 72
    move-object v2, p1

    .line 73
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 74
    .line 75
    .line 76
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->m:I

    .line 77
    .line 78
    int-to-float v2, v2

    .line 79
    add-float v10, v11, v2

    .line 80
    .line 81
    add-int/lit8 v9, v9, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    return-void
.end method

.method public final setCurrent(I)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->e:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-gtz v0, :cond_0

    .line 5
    .line 6
    move p1, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 9
    .line 10
    invoke-static {p1, v1, v0}, Lz7/l;->j(III)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    :goto_0
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->i:I

    .line 15
    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->c()V

    .line 19
    .line 20
    .line 21
    :cond_1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->i:I

    .line 22
    .line 23
    iget p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->e:I

    .line 24
    .line 25
    :goto_1
    if-ge v1, p1, :cond_4

    .line 26
    .line 27
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->j:[F

    .line 28
    .line 29
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->i:I

    .line 30
    .line 31
    if-ge v1, v2, :cond_2

    .line 32
    .line 33
    const/high16 v2, 0x3f800000    # 1.0f

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/4 v3, 0x0

    .line 37
    if-ne v1, v2, :cond_3

    .line 38
    .line 39
    if-ltz v1, :cond_3

    .line 40
    .line 41
    invoke-static {v0}, Lf7/i;->K([F)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-gt v1, v2, :cond_3

    .line 46
    .line 47
    aget v2, v0, v1

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_3
    move v2, v3

    .line 51
    :goto_2
    aput v2, v0, v1

    .line 52
    .line 53
    add-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final setProgress(F)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->e:I

    .line 2
    .line 3
    iget v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->i:I

    .line 4
    .line 5
    if-ltz v1, :cond_0

    .line 6
    .line 7
    if-ge v1, v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->j:[F

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/high16 v3, 0x3f800000    # 1.0f

    .line 13
    .line 14
    invoke-static {p1, v2, v3}, Lz7/l;->i(FFF)F

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    aput p1, v0, v1

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final setSegmentsCount(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->c()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->e:I

    .line 5
    .line 6
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->i:I

    .line 7
    .line 8
    add-int/lit8 v1, p1, -0x1

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {v1, v2}, Lz7/l;->c(II)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v0, v2, v1}, Lz7/l;->j(III)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->i:I

    .line 20
    .line 21
    new-array v0, p1, [F

    .line 22
    .line 23
    :goto_0
    if-ge v2, p1, :cond_1

    .line 24
    .line 25
    iget v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->i:I

    .line 26
    .line 27
    if-ge v2, v1, :cond_0

    .line 28
    .line 29
    const/high16 v1, 0x3f800000    # 1.0f

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    const/4 v1, 0x0

    .line 33
    :goto_1
    aput v1, v0, v2

    .line 34
    .line 35
    add-int/lit8 v2, v2, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;->j:[F

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 41
    .line 42
    .line 43
    return-void
.end method
