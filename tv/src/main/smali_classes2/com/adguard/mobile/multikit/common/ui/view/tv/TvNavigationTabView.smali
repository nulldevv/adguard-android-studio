.class public final Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;
.super Landroid/widget/HorizontalScrollView;
.source "TvNavigationTabView.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0015\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001B1\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0003\u0010\u0008\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ-\u0010\r\u001a\u00020\u000c2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0008\u0008\u0001\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0008\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ-\u0010\u0014\u001a\u00020\u000c2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0008\u0008\u0001\u0010\u0013\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J#\u0010\u001a\u001a\u00020\u000c*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ+\u0010\u001d\u001a\u00020\u000c*\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001b\u0010!\u001a\u00020\u000c*\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J!\u0010&\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00062\u0008\u0010%\u001a\u0004\u0018\u00010$H\u0014\u00a2\u0006\u0004\u0008&\u0010\'J!\u0010(\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00062\u0008\u0010%\u001a\u0004\u0018\u00010$H\u0016\u00a2\u0006\u0004\u0008(\u0010\'J\r\u0010)\u001a\u00020\u0017\u00a2\u0006\u0004\u0008)\u0010*J\u0015\u0010,\u001a\u00020\u000c2\u0006\u0010+\u001a\u00020\u0006\u00a2\u0006\u0004\u0008,\u0010-J\u0015\u0010.\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u0006\u00a2\u0006\u0004\u0008.\u0010-J\u0015\u00101\u001a\u00020\u000c2\u0006\u00100\u001a\u00020/\u00a2\u0006\u0004\u00081\u00102J!\u00105\u001a\u00020\u000c2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000c03\u00a2\u0006\u0004\u00085\u00106R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u0016\u0010M\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR\u0016\u0010O\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008N\u0010LR\u0016\u0010Q\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010LR\u0016\u0010S\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010LR\u0016\u0010U\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008T\u0010LR\u0016\u0010W\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008V\u0010LR\u0016\u0010X\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u00085\u0010LR\u0016\u0010Y\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010LR\u0016\u0010Z\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010LR\u0016\u0010[\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010LR\u0016\u0010\\\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010LR\u0016\u0010]\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u00081\u0010LR\u0018\u0010^\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008)\u0010IR8\u0010d\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110_j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0011``8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008,\u0010a\u0012\u0004\u0008b\u0010cR\u0014\u0010f\u001a\u00020\u001f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010eR\u0014\u0010g\u001a\u00020\u001f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010e\u00a8\u0006h"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;",
        "Landroid/widget/HorizontalScrollView;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "defStyleRes",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;II)V",
        "set",
        "Lm6/E;",
        "w",
        "(Landroid/util/AttributeSet;II)V",
        "",
        "title",
        "Landroid/graphics/drawable/Drawable;",
        "icon",
        "destinationId",
        "t",
        "(Ljava/lang/CharSequence;Landroid/graphics/drawable/Drawable;I)V",
        "Landroid/widget/TextView;",
        "",
        "gainFocus",
        "isEnabled",
        "v",
        "(Landroid/widget/TextView;ZZ)V",
        "Landroid/widget/ImageView;",
        "u",
        "(Landroid/widget/ImageView;ZZI)V",
        "",
        "intArray",
        "B",
        "(Landroid/widget/ImageView;[I)V",
        "direction",
        "Landroid/graphics/Rect;",
        "previouslyFocusedRect",
        "onRequestFocusInDescendants",
        "(ILandroid/graphics/Rect;)Z",
        "requestFocus",
        "y",
        "()Z",
        "index",
        "z",
        "(I)V",
        "A",
        "Landroidx/navigation/NavController;",
        "navController",
        "x",
        "(Landroidx/navigation/NavController;)V",
        "Lkotlin/Function1;",
        "listener",
        "s",
        "(Lkotlin/jvm/functions/Function1;)V",
        "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;",
        "e",
        "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;",
        "tabsContainer",
        "Lr4/a;",
        "i",
        "Lr4/a;",
        "menu",
        "Ls4/j;",
        "j",
        "Ls4/j;",
        "tabFocusHandler",
        "",
        "k",
        "F",
        "tabTitleSize",
        "Landroid/content/res/ColorStateList;",
        "l",
        "Landroid/content/res/ColorStateList;",
        "tabTitleColor",
        "m",
        "I",
        "tabBackground",
        "n",
        "tabVerticalMargin",
        "o",
        "tabHorizontalMargin",
        "p",
        "titleMarginTop",
        "q",
        "titleMarginBottom",
        "r",
        "titleMarginStart",
        "titleMarginEnd",
        "iconMarginTop",
        "iconMarginBottom",
        "iconMarginStart",
        "iconMarginEnd",
        "menuResId",
        "titleColorStateList",
        "Ljava/util/HashMap;",
        "Lkotlin/collections/HashMap;",
        "Ljava/util/HashMap;",
        "getIconImageDrawables$annotations",
        "()V",
        "iconImageDrawables",
        "[I",
        "stateFocusedAndEnabledArray",
        "stateFocusedAndDisabledArray",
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
.field public final A:[I

.field public final B:[I

.field public final e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;

.field public final i:Lr4/a;

.field public final j:Ls4/j;

.field public k:F

.field public l:Landroid/content/res/ColorStateList;

.field public m:I

.field public n:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public o:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public p:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public q:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public r:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public s:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public t:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public u:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public v:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public w:I
    .annotation build Landroidx/annotation/DimenRes;
    .end annotation
.end field

.field public x:I
    .annotation build Landroidx/annotation/MenuRes;
    .end annotation
.end field

.field public y:Landroid/content/res/ColorStateList;

.field public z:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 8

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v6, 0xc

    const/4 v7, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v7}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 3
    .param p4    # I
        .annotation build Landroidx/annotation/StyleRes;
        .end annotation
    .end param

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    new-instance v0, Lr4/a;

    invoke-direct {v0, p1}, Lr4/a;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->i:Lr4/a;

    .line 5
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->z:Ljava/util/HashMap;

    const v1, 0x101009c

    .line 6
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const v2, 0x101009e

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v1, v2}, [Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v2}, Ln6/q;->p([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-static {v2}, Ln6/q;->Y0(Ljava/util/Collection;)[I

    move-result-object v2

    iput-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->A:[I

    const v2, -0x101009e

    .line 7
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v1, v2}, [Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v1}, Ln6/q;->p([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Ln6/q;->Y0(Ljava/util/Collection;)[I

    move-result-object v1

    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->B:[I

    .line 8
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    .line 9
    new-instance v2, Landroid/view/MenuInflater;

    invoke-direct {v2, p1}, Landroid/view/MenuInflater;-><init>(Landroid/content/Context;)V

    .line 10
    invoke-virtual {p0, p2, p3, p4}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->w(Landroid/util/AttributeSet;II)V

    .line 11
    iget p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->x:I

    invoke-virtual {v2, p1, v0}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 12
    sget p1, Ll2/f;->q:I

    invoke-virtual {v1, p1, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 13
    sget p1, Ll2/e;->Y:I

    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    const-string p2, "findViewById(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;

    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;

    .line 14
    new-instance p2, Ls4/j;

    invoke-direct {p2, p1}, Ls4/j;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;)V

    iput-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->j:Ls4/j;

    .line 15
    invoke-virtual {v0}, Lr4/a;->a()Ljava/util/ArrayList;

    move-result-object p1

    .line 16
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lr4/b;

    .line 17
    invoke-virtual {p2}, Lr4/b;->getTitle()Ljava/lang/CharSequence;

    move-result-object p3

    invoke-virtual {p2}, Lr4/b;->getIcon()Landroid/graphics/drawable/Drawable;

    move-result-object p4

    invoke-virtual {p2}, Lr4/b;->getItemId()I

    move-result p2

    invoke-virtual {p0, p3, p4, p2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->t(Ljava/lang/CharSequence;Landroid/graphics/drawable/Drawable;I)V

    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->j:Ls4/j;

    invoke-virtual {p1}, Ls4/j;->f()V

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
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public static final synthetic a(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;Landroid/widget/ImageView;ZZI)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->u(Landroid/widget/ImageView;ZZI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;Landroid/widget/TextView;ZZ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->v(Landroid/widget/TextView;ZZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic c(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->k:F

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic d(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->u:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic e(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->w:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic f(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->v:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic g(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->t:I

    .line 2
    .line 3
    return-void
.end method

.method private static synthetic getIconImageDrawables$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic h(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->x:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->m:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic j(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->o:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic k(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;Landroid/content/res/ColorStateList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->l:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic l(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->k:F

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic m(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->n:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic n(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;Landroid/content/res/ColorStateList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->y:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic o(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->q:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic p(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->s:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic q(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->r:I

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic r(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->p:I

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->j:Ls4/j;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ls4/j;->j(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final B(Landroid/widget/ImageView;[I)V
    .locals 4

    .line 1
    sget-object v0, Ln2/a;->a:Ln2/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ln2/a;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    instance-of v1, v0, Landroid/graphics/drawable/StateListDrawable;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    check-cast v0, Landroid/graphics/drawable/StateListDrawable;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move-object v0, v2

    .line 23
    :goto_0
    if-nez v0, :cond_2

    .line 24
    .line 25
    return-void

    .line 26
    :cond_2
    invoke-static {v0, p2}, Lp4/a;->a(Landroid/graphics/drawable/StateListDrawable;[I)I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    const/4 v3, -0x1

    .line 39
    if-eq v1, v3, :cond_3

    .line 40
    .line 41
    move-object v2, p2

    .line 42
    :cond_3
    if-eqz v2, :cond_5

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    invoke-static {v0, p2}, Lp4/b;->a(Landroid/graphics/drawable/StateListDrawable;I)Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    if-nez p2, :cond_4

    .line 53
    .line 54
    return-void

    .line 55
    :cond_4
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 56
    .line 57
    .line 58
    :cond_5
    return-void
.end method

.method public onRequestFocusInDescendants(ILandroid/graphics/Rect;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public requestFocus(ILandroid/graphics/Rect;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final s(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->j:Ls4/j;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ls4/j;->b(Lkotlin/jvm/functions/Function1;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final t(Ljava/lang/CharSequence;Landroid/graphics/drawable/Drawable;I)V
    .locals 17
    .param p3    # I
        .annotation build Landroidx/annotation/IdRes;
        .end annotation
    .end param

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    sget v4, Ll2/f;->p:I

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    invoke-static {v3, v4, v5}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    instance-of v4, v3, Lcom/adguard/mobile/multikit/common/ui/view/tv/TransparentFocusRequestView;

    .line 19
    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    move-object v5, v3

    .line 23
    check-cast v5, Lcom/adguard/mobile/multikit/common/ui/view/tv/TransparentFocusRequestView;

    .line 24
    .line 25
    :cond_0
    if-nez v5, :cond_1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    invoke-virtual {v5, v2}, Landroid/view/View;->setId(I)V

    .line 29
    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    invoke-virtual {v5, v3}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v5, v3}, Landroid/view/View;->setClickable(Z)V

    .line 36
    .line 37
    .line 38
    iget-object v3, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->j:Ls4/j;

    .line 39
    .line 40
    invoke-virtual {v5, v3}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TransparentFocusRequestView;->setTabFocusHandler(Ls4/j;)V

    .line 41
    .line 42
    .line 43
    sget v3, Ll2/e;->a0:I

    .line 44
    .line 45
    invoke-virtual {v5, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Landroid/widget/TextView;

    .line 50
    .line 51
    move-object/from16 v4, p1

    .line 52
    .line 53
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    iget v8, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->p:I

    .line 57
    .line 58
    iget v10, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->q:I

    .line 59
    .line 60
    iget v7, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->r:I

    .line 61
    .line 62
    iget v9, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->s:I

    .line 63
    .line 64
    invoke-static {v3}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    const/16 v15, 0xf0

    .line 68
    .line 69
    const/16 v16, 0x0

    .line 70
    .line 71
    const/4 v11, 0x0

    .line 72
    const/4 v12, 0x0

    .line 73
    const/4 v13, 0x0

    .line 74
    const/4 v14, 0x0

    .line 75
    move-object v6, v3

    .line 76
    invoke-static/range {v6 .. v16}, LT3/a;->e(Landroid/view/View;IIIIIIIIILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    sget v4, Ll2/e;->v:I

    .line 80
    .line 81
    invoke-virtual {v5, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    check-cast v4, Landroid/widget/ImageView;

    .line 86
    .line 87
    if-eqz v1, :cond_2

    .line 88
    .line 89
    invoke-virtual {v4, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 90
    .line 91
    .line 92
    iget v8, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->t:I

    .line 93
    .line 94
    iget v10, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->u:I

    .line 95
    .line 96
    iget v7, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->v:I

    .line 97
    .line 98
    iget v9, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->w:I

    .line 99
    .line 100
    invoke-static {v4}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    const/16 v15, 0xf0

    .line 104
    .line 105
    const/16 v16, 0x0

    .line 106
    .line 107
    const/4 v11, 0x0

    .line 108
    const/4 v12, 0x0

    .line 109
    const/4 v13, 0x0

    .line 110
    const/4 v14, 0x0

    .line 111
    move-object v6, v4

    .line 112
    invoke-static/range {v6 .. v16}, LT3/a;->e(Landroid/view/View;IIIIIIIIILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    iget-object v7, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->z:Ljava/util/HashMap;

    .line 120
    .line 121
    invoke-interface {v7, v6, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_2
    const/16 v1, 0x8

    .line 126
    .line 127
    invoke-virtual {v4, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 128
    .line 129
    .line 130
    :goto_0
    iget v1, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->m:I

    .line 131
    .line 132
    invoke-virtual {v5, v1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 133
    .line 134
    .line 135
    iget-object v1, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;

    .line 136
    .line 137
    invoke-virtual {v1, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 138
    .line 139
    .line 140
    iget-object v1, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout;

    .line 141
    .line 142
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 143
    .line 144
    .line 145
    iget v9, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->o:I

    .line 146
    .line 147
    iget v10, v0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->n:I

    .line 148
    .line 149
    const/16 v15, 0xf0

    .line 150
    .line 151
    const/16 v16, 0x0

    .line 152
    .line 153
    const/4 v11, 0x0

    .line 154
    const/4 v12, 0x0

    .line 155
    const/4 v13, 0x0

    .line 156
    const/4 v14, 0x0

    .line 157
    move-object v6, v5

    .line 158
    move v7, v9

    .line 159
    move v8, v10

    .line 160
    invoke-static/range {v6 .. v16}, LT3/a;->e(Landroid/view/View;IIIIIIIIILjava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    new-instance v1, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$a;

    .line 164
    .line 165
    invoke-direct {v1, v0, v3, v4, v2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;Landroid/widget/TextView;Landroid/widget/ImageView;I)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v5, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TransparentFocusRequestView;->a(Lkotlin/jvm/functions/Function2;)V

    .line 169
    .line 170
    .line 171
    return-void
.end method

.method public final u(Landroid/widget/ImageView;ZZI)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->z:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {v0, p4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    check-cast p4, Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    if-nez p4, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    if-eqz p2, :cond_1

    .line 17
    .line 18
    if-eqz p3, :cond_1

    .line 19
    .line 20
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->A:[I

    .line 21
    .line 22
    invoke-virtual {p0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->B(Landroid/widget/ImageView;[I)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    if-eqz p2, :cond_2

    .line 27
    .line 28
    if-nez p3, :cond_2

    .line 29
    .line 30
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->B:[I

    .line 31
    .line 32
    invoke-virtual {p0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->B(Landroid/widget/ImageView;[I)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-virtual {p1, p4}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    return-void
.end method

.method public final v(Landroid/widget/TextView;ZZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->y:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz p2, :cond_1

    .line 7
    .line 8
    if-eqz p3, :cond_1

    .line 9
    .line 10
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->A:[I

    .line 11
    .line 12
    invoke-static {p1, v0, p2}, LT3/o;->a(Landroid/widget/TextView;Landroid/content/res/ColorStateList;[I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    if-eqz p2, :cond_2

    .line 17
    .line 18
    if-nez p3, :cond_2

    .line 19
    .line 20
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->B:[I

    .line 21
    .line 22
    invoke-static {p1, v0, p2}, LT3/o;->a(Landroid/widget/TextView;Landroid/content/res/ColorStateList;[I)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public final w(Landroid/util/AttributeSet;II)V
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
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v2, Ll2/i;->z6:[I

    .line 11
    .line 12
    const-string v1, "TvNavigationTabView"

    .line 13
    .line 14
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v5, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;

    .line 18
    .line 19
    invoke-direct {v5, p0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$b;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;)V

    .line 20
    .line 21
    .line 22
    move-object v1, p1

    .line 23
    move v3, p2

    .line 24
    move v4, p3

    .line 25
    invoke-static/range {v0 .. v5}, LB2/j;->c(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final x(Landroidx/navigation/NavController;)V
    .locals 2

    .line 1
    const-string v0, "navController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->j:Ls4/j;

    .line 7
    .line 8
    new-instance v1, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$c;

    .line 9
    .line 10
    invoke-direct {v1, p1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$c;-><init>(Landroidx/navigation/NavController;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ls4/j;->b(Lkotlin/jvm/functions/Function1;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final y()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->j:Ls4/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Ls4/j;->h()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final z(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->j:Ls4/j;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ls4/j;->i(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
