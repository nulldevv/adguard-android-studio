.class public final Lcom/adguard/android/ui/view/ConstructTTTS;
.super Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;
.source "ConstructTTTS.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\r\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0010\t\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00022\u00020\u00022\u00020\u0002B1\u0008\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0003\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u000e2\u0014\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000c\u0012\u0004\u0012\u00020\u000e0\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000e2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\u0017\u0010\u0010J!\u0010\u001c\u001a\u00020\u000e2\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0014\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008#\u0010!J\u0019\u0010&\u001a\u00020\u000e2\u0008\u0010%\u001a\u0004\u0018\u00010$H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u0019\u0010(\u001a\u00020\u000e2\u0008\u0010%\u001a\u0004\u0018\u00010$H\u0016\u00a2\u0006\u0004\u0008(\u0010\'J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008)\u0010!J\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008*\u0010!J\u0019\u0010+\u001a\u00020\u000e2\u0008\u0010%\u001a\u0004\u0018\u00010$H\u0016\u00a2\u0006\u0004\u0008+\u0010\'J\u0019\u0010,\u001a\u00020\u000e2\u0008\u0010%\u001a\u0004\u0018\u00010$H\u0016\u00a2\u0006\u0004\u0008,\u0010\'J\u0017\u0010-\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008-\u0010!J\u0017\u0010.\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008.\u0010!J\u0019\u0010/\u001a\u00020\u000e2\u0008\u0010%\u001a\u0004\u0018\u00010$H\u0016\u00a2\u0006\u0004\u0008/\u0010\'J\u0019\u00100\u001a\u00020\u000e2\u0008\u0010%\u001a\u0004\u0018\u00010$H\u0016\u00a2\u0006\u0004\u00080\u0010\'J\'\u00105\u001a\u00020\u000e2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u0002012\u0006\u00104\u001a\u000201H\u0016\u00a2\u0006\u0004\u00085\u00106J-\u00108\u001a\u00020\u000e2\u0008\u00107\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0001\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0001\u0010\t\u001a\u00020\u0007H\u0014\u00a2\u0006\u0004\u00088\u00109R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008C\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008G\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR&\u0010N\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000c\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u0010M\u00a8\u0006O"
    }
    d2 = {
        "Lcom/adguard/android/ui/view/ConstructTTTS;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;",
        "",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "defStyleRes",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;II)V",
        "LF2/g;",
        "item",
        "Le7/E;",
        "z",
        "(LF2/g;)V",
        "B",
        "()V",
        "Lkotlin/Function1;",
        "listener",
        "setOnItemSelectedListener",
        "(Lkotlin/jvm/functions/Function1;)V",
        "setItemSelectedQuietly",
        "Landroid/view/View$OnClickListener;",
        "onClickListener",
        "Landroid/view/View;",
        "v",
        "q",
        "(Landroid/view/View$OnClickListener;Landroid/view/View;)V",
        "",
        "title",
        "setStartTitle",
        "(Ljava/lang/CharSequence;)V",
        "summary",
        "setStartSummary",
        "",
        "enabled",
        "setStartTitleCustomEnabled",
        "(Ljava/lang/Boolean;)V",
        "setStartSummaryCustomEnabled",
        "setMiddleTitle",
        "setMiddleSummary",
        "setMiddleTitleCustomEnabled",
        "setMiddleSummaryCustomEnabled",
        "setEndTitle",
        "setEndSummary",
        "setEndTitleCustomEnabled",
        "setEndSummaryCustomEnabled",
        "",
        "start",
        "middle",
        "end",
        "A",
        "(JJJ)V",
        "set",
        "p",
        "(Landroid/util/AttributeSet;II)V",
        "LH2/i;",
        "k",
        "LH2/i;",
        "startTextBlockWrapper",
        "LH2/b;",
        "l",
        "LH2/b;",
        "middleTextBlockWrapper",
        "LH2/a;",
        "m",
        "LH2/a;",
        "endTextBlockWrapper",
        "LH2/g;",
        "n",
        "LH2/g;",
        "stackedBarChartWrapper",
        "o",
        "LF2/g;",
        "selectedItemHandler",
        "Lkotlin/jvm/functions/Function1;",
        "itemSelectedListener",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public k:LH2/i;

.field public l:LH2/b;

.field public m:LH2/a;

.field public n:LH2/g;

.field public o:LF2/g;

.field public p:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LF2/g;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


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

    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/view/ConstructTTTS;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 7
    .param p4    # I
        .annotation build Landroidx/annotation/StyleRes;
        .end annotation
    .end param

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget v2, Le/g;->x5:I

    move-object v1, p0

    move-object v3, p1

    move-object v4, p2

    move v5, p3

    move v6, p4

    invoke-direct/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;-><init>(ILandroid/content/Context;Landroid/util/AttributeSet;II)V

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
    sget p3, Le/b;->f:I

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 3
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/view/ConstructTTTS;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method private final B()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->k:LH2/i;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const-string v0, "startTextBlockWrapper"

    .line 7
    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    move-object v0, v1

    .line 12
    :cond_0
    iget-object v2, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->o:LF2/g;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x1

    .line 16
    if-eqz v2, :cond_2

    .line 17
    .line 18
    sget-object v5, LF2/g;->Start:LF2/g;

    .line 19
    .line 20
    if-ne v2, v5, :cond_1

    .line 21
    .line 22
    move v2, v4

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move v2, v3

    .line 25
    :goto_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move-object v2, v1

    .line 31
    :goto_1
    invoke-virtual {v0, v2}, LH2/l;->m(Ljava/lang/Boolean;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->l:LH2/b;

    .line 35
    .line 36
    if-nez v0, :cond_3

    .line 37
    .line 38
    const-string v0, "middleTextBlockWrapper"

    .line 39
    .line 40
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    move-object v0, v1

    .line 44
    :cond_3
    iget-object v2, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->o:LF2/g;

    .line 45
    .line 46
    if-eqz v2, :cond_5

    .line 47
    .line 48
    sget-object v5, LF2/g;->Middle:LF2/g;

    .line 49
    .line 50
    if-ne v2, v5, :cond_4

    .line 51
    .line 52
    move v2, v4

    .line 53
    goto :goto_2

    .line 54
    :cond_4
    move v2, v3

    .line 55
    :goto_2
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    goto :goto_3

    .line 60
    :cond_5
    move-object v2, v1

    .line 61
    :goto_3
    invoke-virtual {v0, v2}, LH2/l;->m(Ljava/lang/Boolean;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->m:LH2/a;

    .line 65
    .line 66
    if-nez v0, :cond_6

    .line 67
    .line 68
    const-string v0, "endTextBlockWrapper"

    .line 69
    .line 70
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    move-object v0, v1

    .line 74
    :cond_6
    iget-object v2, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->o:LF2/g;

    .line 75
    .line 76
    if-eqz v2, :cond_8

    .line 77
    .line 78
    sget-object v1, LF2/g;->End:LF2/g;

    .line 79
    .line 80
    if-ne v2, v1, :cond_7

    .line 81
    .line 82
    move v3, v4

    .line 83
    :cond_7
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    :cond_8
    invoke-virtual {v0, v1}, LH2/l;->m(Ljava/lang/Boolean;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public static final synthetic r(Lcom/adguard/android/ui/view/ConstructTTTS;)LH2/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->m:LH2/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic s(Lcom/adguard/android/ui/view/ConstructTTTS;)LH2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->l:LH2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic t(Lcom/adguard/android/ui/view/ConstructTTTS;)LH2/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->k:LH2/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic u(Lcom/adguard/android/ui/view/ConstructTTTS;LF2/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/view/ConstructTTTS;->z(LF2/g;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic v(Lcom/adguard/android/ui/view/ConstructTTTS;LH2/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->m:LH2/a;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic w(Lcom/adguard/android/ui/view/ConstructTTTS;LH2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->l:LH2/b;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic x(Lcom/adguard/android/ui/view/ConstructTTTS;LH2/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->n:LH2/g;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic y(Lcom/adguard/android/ui/view/ConstructTTTS;LH2/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->k:LH2/i;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public A(JJJ)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->n:LH2/g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "stackedBarChartWrapper"

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :cond_0
    move-object v1, v0

    .line 12
    move-wide v2, p1

    .line 13
    move-wide v4, p3

    .line 14
    move-wide v6, p5

    .line 15
    invoke-virtual/range {v1 .. v7}, LH2/g;->j(JJJ)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public p(Landroid/util/AttributeSet;II)V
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
    sget-object v2, Le/n;->d1:[I

    .line 11
    .line 12
    const-string v1, "ConstructTTTS"

    .line 13
    .line 14
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v5, Lcom/adguard/android/ui/view/ConstructTTTS$a;

    .line 18
    .line 19
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/view/ConstructTTTS$a;-><init>(Lcom/adguard/android/ui/view/ConstructTTTS;)V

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

.method public q(Landroid/view/View$OnClickListener;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "v"

    .line 2
    .line 3
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setEndSummary(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    const-string v0, "summary"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->m:LH2/a;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const-string v0, "endTextBlockWrapper"

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, LH2/a;->n(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public setEndSummaryCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->m:LH2/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "endTextBlockWrapper"

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :cond_0
    invoke-virtual {v0, p1}, LH2/a;->o(Ljava/lang/Boolean;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setEndTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->m:LH2/a;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const-string v0, "endTextBlockWrapper"

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, LH2/a;->p(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public setEndTitleCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->m:LH2/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "endTextBlockWrapper"

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :cond_0
    invoke-virtual {v0, p1}, LH2/a;->q(Ljava/lang/Boolean;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setItemSelectedQuietly(LF2/g;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->p:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->p:Lkotlin/jvm/functions/Function1;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/view/ConstructTTTS;->z(LF2/g;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->p:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    return-void
.end method

.method public setMiddleSummary(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    const-string v0, "summary"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->l:LH2/b;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const-string v0, "middleTextBlockWrapper"

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, LH2/b;->n(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public setMiddleSummaryCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->l:LH2/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "middleTextBlockWrapper"

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :cond_0
    invoke-virtual {v0, p1}, LH2/b;->o(Ljava/lang/Boolean;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setMiddleTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->l:LH2/b;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const-string v0, "middleTextBlockWrapper"

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, LH2/b;->p(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public setMiddleTitleCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->l:LH2/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "middleTextBlockWrapper"

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :cond_0
    invoke-virtual {v0, p1}, LH2/b;->q(Ljava/lang/Boolean;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setOnItemSelectedListener(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LF2/g;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->p:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    return-void
.end method

.method public setStartSummary(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    const-string v0, "summary"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->k:LH2/i;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const-string v0, "startTextBlockWrapper"

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, LH2/i;->n(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public setStartSummaryCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->k:LH2/i;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "startTextBlockWrapper"

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :cond_0
    invoke-virtual {v0, p1}, LH2/i;->o(Ljava/lang/Boolean;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setStartTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->k:LH2/i;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const-string v0, "startTextBlockWrapper"

    .line 11
    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, LH2/i;->p(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public setStartTitleCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->k:LH2/i;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "startTextBlockWrapper"

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :cond_0
    invoke-virtual {v0, p1}, LH2/i;->q(Ljava/lang/Boolean;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final z(LF2/g;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->o:LF2/g;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/adguard/android/ui/view/ConstructTTTS;->B()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/view/ConstructTTTS;->p:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
