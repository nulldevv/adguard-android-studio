.class public final Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;
.super Lcom/google/android/material/appbar/AppBarLayout;
.source "CollapsingView.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$a;,
        Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;,
        Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;,
        Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001:\u0003STUB1\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0003\u0010\u0008\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0014\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\'\u0010\u0016\u001a\u00020\u000b2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u0013\u00a2\u0006\u0004\u0008\u0016\u0010\u0017JA\u0010\u001d\u001a\u00020\u000b2\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u001a0\u00182\u0018\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u001a0\u0018\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u001f\u0010 J\r\u0010!\u001a\u00020\u0006\u00a2\u0006\u0004\u0008!\u0010\"J\u0015\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000e\u00a2\u0006\u0004\u0008$\u0010%J\u000f\u0010&\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008&\u0010\rJ1\u0010\'\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\'\u0010\nJ\u0017\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(H\u0002\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010,\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008,\u0010\rJ!\u0010.\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(2\u0008\u0008\u0001\u0010-\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008.\u0010/J!\u00100\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(2\u0008\u0008\u0001\u0010-\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u00080\u0010/R0\u00106\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020201j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u000202`38\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0018\u00109\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010;R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010=R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010FR\u0016\u0010J\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010IR\u0016\u0010L\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010=R\u0016\u0010N\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010=R\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010Q\u00a8\u0006V"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;",
        "Lcom/google/android/material/appbar/AppBarLayout;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "defStyleRes",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;II)V",
        "Le7/E;",
        "onAttachedToWindow",
        "()V",
        "",
        "expanded",
        "animate",
        "setExpanded",
        "(ZZ)V",
        "Lkotlin/Function2;",
        "",
        "listener",
        "j",
        "(Lkotlin/jvm/functions/Function2;)V",
        "",
        "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;",
        "",
        "collapsingViewsStrategies",
        "expandedViewsStrategies",
        "i",
        "(Ljava/util/Map;Ljava/util/Map;)V",
        "o",
        "()Z",
        "getOffset",
        "()I",
        "collapsible",
        "setCollapsible",
        "(Z)V",
        "p",
        "k",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "n",
        "(Landroid/view/LayoutInflater;)V",
        "q",
        "layoutId",
        "m",
        "(Landroid/view/LayoutInflater;I)V",
        "l",
        "Ljava/util/HashMap;",
        "Landroid/view/View;",
        "Lkotlin/collections/HashMap;",
        "e",
        "Ljava/util/HashMap;",
        "views",
        "Lcom/google/android/material/appbar/CollapsingToolbarLayout;",
        "Lcom/google/android/material/appbar/CollapsingToolbarLayout;",
        "collapsingToolbarLayout",
        "Landroidx/appcompat/widget/Toolbar;",
        "Landroidx/appcompat/widget/Toolbar;",
        "toolbar",
        "I",
        "toolbarVerticalAlign",
        "",
        "F",
        "parallaxMultiplier",
        "Landroid/widget/FrameLayout;",
        "Landroid/widget/FrameLayout;",
        "expandedStateWrapper",
        "collapsedStateWrapper",
        "Ljava/lang/Integer;",
        "scrollFlags",
        "defaultScrollFlags",
        "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;",
        "fadeAnimationStrategy",
        "r",
        "expandedStateLayoutId",
        "s",
        "collapsedStateLayoutId",
        "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;",
        "t",
        "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;",
        "offsetListener",
        "a",
        "FadeStrategy",
        "b",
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
.field public final e:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public i:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

.field public j:Landroidx/appcompat/widget/Toolbar;

.field public k:I

.field public l:F

.field public m:Landroid/widget/FrameLayout;

.field public n:Landroid/widget/FrameLayout;

.field public o:Ljava/lang/Integer;

.field public p:Ljava/lang/Integer;

.field public q:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

.field public r:I

.field public s:I

.field public final t:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;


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

    invoke-direct/range {v1 .. v7}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2
    .param p4    # I
        .annotation build Landroidx/annotation/StyleRes;
        .end annotation
    .end param

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/material/appbar/AppBarLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->e:Ljava/util/HashMap;

    const/16 v0, 0x30

    .line 5
    iput v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->k:I

    .line 6
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->q:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 7
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;

    invoke-direct {v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;-><init>()V

    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->t:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;

    .line 8
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    .line 9
    sget v1, Li3/g;->I:I

    invoke-virtual {v0, v1, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 10
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->p()V

    .line 11
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->k(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->n(Landroid/view/LayoutInflater;)V

    .line 13
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->q()V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_1

    move p3, v0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    move p4, v0

    .line 2
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public static final synthetic c(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->s:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic d(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->r:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic e(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->q:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic f(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->l:F

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic g(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->o:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic h(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->k:I

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final getOffset()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->m:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getY()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    float-to-int v0, v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public final i(Ljava/util/Map;Ljava/util/Map;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;>;",
            "Ljava/util/Map<",
            "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "collapsingViewsStrategies"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "expandedViewsStrategies"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x1

    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x3

    .line 26
    const/4 v4, 0x2

    .line 27
    const/16 v5, 0xa

    .line 28
    .line 29
    if-eqz v0, :cond_4

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Ljava/util/Map$Entry;

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    check-cast v6, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Ljava/util/List;

    .line 48
    .line 49
    sget-object v7, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$c;->a:[I

    .line 50
    .line 51
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    aget v6, v7, v6

    .line 56
    .line 57
    if-eq v6, v4, :cond_2

    .line 58
    .line 59
    if-eq v6, v3, :cond_0

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->t:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;

    .line 63
    .line 64
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    new-instance v4, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-static {v0, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_1

    .line 86
    .line 87
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    check-cast v5, Ljava/lang/Number;

    .line 92
    .line 93
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$a;

    .line 106
    .line 107
    invoke-direct {v0, v3, v4, v2}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$a;-><init>(Ljava/util/List;Ljava/util/List;Z)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;->a(Lkotlin/jvm/functions/Function2;)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_2
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->t:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;

    .line 115
    .line 116
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    new-instance v4, Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-static {v0, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 127
    .line 128
    .line 129
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    if-eqz v5, :cond_3

    .line 138
    .line 139
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v5

    .line 143
    check-cast v5, Ljava/lang/Number;

    .line 144
    .line 145
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 146
    .line 147
    .line 148
    move-result v5

    .line 149
    invoke-virtual {p0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_3
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$a;

    .line 158
    .line 159
    invoke-direct {v0, v3, v4, v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$a;-><init>(Ljava/util/List;Ljava/util/List;Z)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;->a(Lkotlin/jvm/functions/Function2;)V

    .line 163
    .line 164
    .line 165
    goto/16 :goto_0

    .line 166
    .line 167
    :cond_4
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 176
    .line 177
    .line 178
    move-result p2

    .line 179
    if-eqz p2, :cond_9

    .line 180
    .line 181
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object p2

    .line 185
    check-cast p2, Ljava/util/Map$Entry;

    .line 186
    .line 187
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 192
    .line 193
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object p2

    .line 197
    check-cast p2, Ljava/util/List;

    .line 198
    .line 199
    sget-object v6, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$c;->a:[I

    .line 200
    .line 201
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    aget v0, v6, v0

    .line 206
    .line 207
    if-eq v0, v4, :cond_7

    .line 208
    .line 209
    if-eq v0, v3, :cond_5

    .line 210
    .line 211
    goto :goto_3

    .line 212
    :cond_5
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->t:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;

    .line 213
    .line 214
    new-instance v6, Ljava/util/ArrayList;

    .line 215
    .line 216
    invoke-static {p2, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 217
    .line 218
    .line 219
    move-result v7

    .line 220
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 221
    .line 222
    .line 223
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    :goto_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 228
    .line 229
    .line 230
    move-result v7

    .line 231
    if-eqz v7, :cond_6

    .line 232
    .line 233
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v7

    .line 237
    check-cast v7, Ljava/lang/Number;

    .line 238
    .line 239
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 240
    .line 241
    .line 242
    move-result v7

    .line 243
    invoke-virtual {p0, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 244
    .line 245
    .line 246
    move-result-object v7

    .line 247
    invoke-interface {v6, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    goto :goto_4

    .line 251
    :cond_6
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    new-instance v7, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$a;

    .line 256
    .line 257
    invoke-direct {v7, v6, p2, v2}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$a;-><init>(Ljava/util/List;Ljava/util/List;Z)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v0, v7}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;->a(Lkotlin/jvm/functions/Function2;)V

    .line 261
    .line 262
    .line 263
    goto :goto_3

    .line 264
    :cond_7
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->t:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;

    .line 265
    .line 266
    new-instance v6, Ljava/util/ArrayList;

    .line 267
    .line 268
    invoke-static {p2, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 269
    .line 270
    .line 271
    move-result v7

    .line 272
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 273
    .line 274
    .line 275
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 276
    .line 277
    .line 278
    move-result-object p2

    .line 279
    :goto_5
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 280
    .line 281
    .line 282
    move-result v7

    .line 283
    if-eqz v7, :cond_8

    .line 284
    .line 285
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v7

    .line 289
    check-cast v7, Ljava/lang/Number;

    .line 290
    .line 291
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 292
    .line 293
    .line 294
    move-result v7

    .line 295
    invoke-virtual {p0, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 296
    .line 297
    .line 298
    move-result-object v7

    .line 299
    invoke-interface {v6, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    goto :goto_5

    .line 303
    :cond_8
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 304
    .line 305
    .line 306
    move-result-object p2

    .line 307
    new-instance v7, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$a;

    .line 308
    .line 309
    invoke-direct {v7, v6, p2, v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$a;-><init>(Ljava/util/List;Ljava/util/List;Z)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v0, v7}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;->a(Lkotlin/jvm/functions/Function2;)V

    .line 313
    .line 314
    .line 315
    goto/16 :goto_3

    .line 316
    .line 317
    :cond_9
    return-void
.end method

.method public final j(Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Double;",
            "-",
            "Ljava/lang/Integer;",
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
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->t:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;->a(Lkotlin/jvm/functions/Function2;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final k(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 6

    .line 1
    sget-object v2, Li3/j;->J:[I

    .line 2
    .line 3
    const-string v0, "CollapsingView"

    .line 4
    .line 5
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v5, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$d;

    .line 9
    .line 10
    invoke-direct {v5, p0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$d;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 11
    .line 12
    .line 13
    move-object v0, p1

    .line 14
    move-object v1, p2

    .line 15
    move v3, p3

    .line 16
    move v4, p4

    .line 17
    invoke-static/range {v0 .. v5}, Ly3/j;->d(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final l(Landroid/view/LayoutInflater;I)V
    .locals 2
    .param p2    # I
        .annotation build Landroidx/annotation/LayoutRes;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    const/4 v1, -0x2

    .line 10
    invoke-direct {p2, v0, v1}, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;-><init>(II)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->n:Landroid/widget/FrameLayout;

    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->j:Landroidx/appcompat/widget/Toolbar;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public final m(Landroid/view/LayoutInflater;I)V
    .locals 3
    .param p2    # I
        .annotation build Landroidx/annotation/LayoutRes;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    new-instance p2, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;

    .line 7
    .line 8
    const/4 v1, -0x1

    .line 9
    const/4 v2, -0x2

    .line 10
    invoke-direct {p2, v1, v2}, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;-><init>(II)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 14
    .line 15
    .line 16
    iget p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->l:F

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    cmpg-float p2, p2, v1

    .line 20
    .line 21
    if-nez p2, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->m:Landroid/widget/FrameLayout;

    .line 25
    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move-object p2, v0

    .line 34
    :goto_0
    instance-of v1, p2, Lcom/google/android/material/appbar/CollapsingToolbarLayout$LayoutParams;

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    move-object v0, p2

    .line 39
    check-cast v0, Lcom/google/android/material/appbar/CollapsingToolbarLayout$LayoutParams;

    .line 40
    .line 41
    :cond_2
    if-nez v0, :cond_3

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_3
    iget p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->l:F

    .line 45
    .line 46
    invoke-virtual {v0, p2}, Lcom/google/android/material/appbar/CollapsingToolbarLayout$LayoutParams;->setParallaxMultiplier(F)V

    .line 47
    .line 48
    .line 49
    :goto_1
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->m:Landroid/widget/FrameLayout;

    .line 50
    .line 51
    if-eqz p2, :cond_4

    .line 52
    .line 53
    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    :cond_4
    return-void
.end method

.method public final n(Landroid/view/LayoutInflater;)V
    .locals 4

    .line 1
    sget v0, Li3/f;->g:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v0, v1

    .line 20
    :goto_0
    instance-of v2, v0, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    check-cast v0, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move-object v0, v1

    .line 28
    :goto_1
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;->getScrollFlags()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move-object v0, v1

    .line 40
    :goto_2
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->p:Ljava/lang/Integer;

    .line 41
    .line 42
    sget v0, Li3/f;->p:I

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Landroid/widget/FrameLayout;

    .line 49
    .line 50
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->m:Landroid/widget/FrameLayout;

    .line 51
    .line 52
    sget v0, Li3/f;->f:I

    .line 53
    .line 54
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Landroid/widget/FrameLayout;

    .line 59
    .line 60
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->n:Landroid/widget/FrameLayout;

    .line 61
    .line 62
    sget v0, Li3/f;->d0:I

    .line 63
    .line 64
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Landroidx/appcompat/widget/Toolbar;

    .line 69
    .line 70
    if-eqz v0, :cond_5

    .line 71
    .line 72
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    instance-of v3, v2, Lcom/google/android/material/appbar/CollapsingToolbarLayout$LayoutParams;

    .line 77
    .line 78
    if-eqz v3, :cond_3

    .line 79
    .line 80
    move-object v1, v2

    .line 81
    check-cast v1, Lcom/google/android/material/appbar/CollapsingToolbarLayout$LayoutParams;

    .line 82
    .line 83
    :cond_3
    if-nez v1, :cond_4

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_4
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->k:I

    .line 87
    .line 88
    iput v2, v1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 89
    .line 90
    :goto_3
    move-object v1, v0

    .line 91
    :cond_5
    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->j:Landroidx/appcompat/widget/Toolbar;

    .line 92
    .line 93
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->r:I

    .line 94
    .line 95
    invoke-virtual {p0, p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->m(Landroid/view/LayoutInflater;I)V

    .line 96
    .line 97
    .line 98
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->s:I

    .line 99
    .line 100
    invoke-virtual {p0, p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->l(Landroid/view/LayoutInflater;I)V

    .line 101
    .line 102
    .line 103
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->n:Landroid/widget/FrameLayout;

    .line 104
    .line 105
    if-eqz p1, :cond_7

    .line 106
    .line 107
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_6

    .line 112
    .line 113
    invoke-virtual {p1}, Landroid/view/View;->isLayoutRequested()Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-nez v0, :cond_6

    .line 118
    .line 119
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    invoke-virtual {p1, v0}, Landroid/view/View;->setMinimumHeight(I)V

    .line 124
    .line 125
    .line 126
    goto :goto_4

    .line 127
    :cond_6
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$e;

    .line 128
    .line 129
    invoke-direct {v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$e;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 133
    .line 134
    .line 135
    :cond_7
    :goto_4
    return-void
.end method

.method public final o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->t:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public onAttachedToWindow()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/google/android/material/appbar/AppBarLayout;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->o:Ljava/lang/Integer;

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v1, v2

    .line 23
    :goto_0
    instance-of v3, v1, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;

    .line 24
    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    move-object v2, v1

    .line 28
    check-cast v2, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;

    .line 29
    .line 30
    :cond_1
    if-nez v2, :cond_2

    .line 31
    .line 32
    return-void

    .line 33
    :cond_2
    invoke-virtual {v2, v0}, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;->setScrollFlags(I)V

    .line 34
    .line 35
    .line 36
    :cond_3
    return-void
.end method

.method public final p()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, Li3/c;->a:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getColor(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p0, v0}, Landroid/view/View;->setStateListAnimator(Landroid/animation/StateListAnimator;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final q()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->q:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$c;->a:[I

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    aget v0, v1, v0

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    if-eq v0, v2, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$a;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->m:Landroid/widget/FrameLayout;

    .line 23
    .line 24
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->n:Landroid/widget/FrameLayout;

    .line 29
    .line 30
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$a;-><init>(Ljava/util/List;Ljava/util/List;Z)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    new-instance v0, Le7/l;

    .line 40
    .line 41
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 42
    .line 43
    .line 44
    throw v0

    .line 45
    :cond_1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$a;

    .line 46
    .line 47
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->m:Landroid/widget/FrameLayout;

    .line 48
    .line 49
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    iget-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->n:Landroid/widget/FrameLayout;

    .line 54
    .line 55
    invoke-static {v3}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-direct {v0, v2, v3, v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$a;-><init>(Ljava/util/List;Ljava/util/List;Z)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const/4 v0, 0x0

    .line 64
    :goto_0
    if-eqz v0, :cond_3

    .line 65
    .line 66
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->t:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;->a(Lkotlin/jvm/functions/Function2;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->t:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$b;

    .line 72
    .line 73
    invoke-virtual {p0, v0}, Lcom/google/android/material/appbar/AppBarLayout;->addOnOffsetChangedListener(Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final setCollapsible(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, v1

    .line 12
    :goto_0
    instance-of v2, v0, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;

    .line 18
    .line 19
    :cond_1
    if-nez v1, :cond_2

    .line 20
    .line 21
    return-void

    .line 22
    :cond_2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->o:Ljava/lang/Integer;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    goto :goto_2

    .line 31
    :cond_3
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->p:Ljava/lang/Integer;

    .line 32
    .line 33
    if-eqz v0, :cond_5

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :goto_2
    invoke-virtual {v1}, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;->getScrollFlags()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz p1, :cond_4

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_4
    const/4 v0, 0x0

    .line 44
    :goto_3
    invoke-virtual {v1, v0}, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;->setScrollFlags(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Lcom/google/android/material/appbar/AppBarLayout$LayoutParams;->getScrollFlags()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eq v2, p1, :cond_5

    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 54
    .line 55
    .line 56
    :cond_5
    return-void
.end method

.method public setExpanded(ZZ)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/google/android/material/appbar/AppBarLayout;->setExpanded(ZZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
