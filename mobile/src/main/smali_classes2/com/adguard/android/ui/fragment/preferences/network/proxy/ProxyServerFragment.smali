.class public final Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;
.super LP1/j;
.source "ProxyServerFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$a;,
        Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;,
        Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$c;,
        Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001:\u0003ABCB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\u000c2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u000c2\u0006\u0010\u0018\u001a\u00020\u00152\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0002\u00a2\u0006\u0004\u0008!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008*\u0010%\u001a\u0004\u0008+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?\u00a8\u0006D"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "LC5/b;",
        "LI2/V$a;",
        "configurationHolder",
        "LN4/Q;",
        "O",
        "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;",
        "Le7/E;",
        "P",
        "(LC5/b;)V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Landroid/view/View;",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "view",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "onDestroyView",
        "",
        "v",
        "()Z",
        "Lcom/adguard/corelibs/network/OutboundProxyMode;",
        "",
        "Q",
        "(Lcom/adguard/corelibs/network/OutboundProxyMode;)Ljava/lang/String;",
        "LD1/h;",
        "m",
        "Le7/g;",
        "L",
        "()LD1/h;",
        "links",
        "LI2/V;",
        "n",
        "M",
        "()LI2/V;",
        "vm",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "o",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "searchView",
        "Landroid/widget/ImageView;",
        "p",
        "Landroid/widget/ImageView;",
        "infoButton",
        "q",
        "LN4/Q;",
        "recyclerAssistant",
        "LA2/b;",
        "r",
        "LA2/b;",
        "transitiveWarningHandler",
        "Lg5/q;",
        "s",
        "Lg5/q;",
        "softInputModeAssistant",
        "a",
        "b",
        "c",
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
.field public final m:Le7/g;

.field public final n:Le7/g;

.field public o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public p:Landroid/widget/ImageView;

.field public q:LN4/Q;

.field public r:LA2/b;

.field public final s:Lg5/q;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$l;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$l;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->m:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$m;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$m;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$n;

    .line 24
    .line 25
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$n;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 26
    .line 27
    .line 28
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 29
    .line 30
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$o;

    .line 31
    .line 32
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$o;-><init>(Lt7/a;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const-class v3, LI2/V;

    .line 40
    .line 41
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$p;

    .line 46
    .line 47
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$p;-><init>(Le7/g;)V

    .line 48
    .line 49
    .line 50
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$q;

    .line 51
    .line 52
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$q;-><init>(Lt7/a;Le7/g;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->n:Le7/g;

    .line 60
    .line 61
    new-instance v0, Lg5/q;

    .line 62
    .line 63
    invoke-direct {v0, p0}, Lg5/q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->s:Lg5/q;

    .line 67
    .line 68
    return-void
.end method

.method public static synthetic B(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->N(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->q:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)LA2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->r:LA2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)LI2/V;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->M()LI2/V;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->q:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->O(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LC5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->P(LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Lcom/adguard/corelibs/network/OutboundProxyMode;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->Q(Lcom/adguard/corelibs/network/OutboundProxyMode;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final L()LD1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LD1/h;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final N(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Landroid/view/View;)V
    .locals 7

    .line 1
    const-string p2, "$this_apply"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "this$0"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 18
    .line 19
    invoke-direct {p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->L()LD1/h;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p1}, LD1/h;->y()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const/16 v5, 0x8

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v4, 0x0

    .line 31
    move-object v3, p0

    .line 32
    invoke-static/range {v0 .. v6}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method private final O(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "LC5/b<",
            "LI2/V$a;",
            ">;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LC5/b;)V

    .line 4
    .line 5
    .line 6
    const/4 p2, 0x2

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {p1, v1, v0, p2, v1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method private final P(LC5/b;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/V$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$h;

    .line 11
    .line 12
    invoke-direct {v2, v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$h;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)V

    .line 13
    .line 14
    .line 15
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->r:LA2/b;

    .line 16
    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    invoke-interface {v2}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    new-instance v3, LA2/a;

    .line 24
    .line 25
    sget v4, Le/l;->jr:I

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    new-array v6, v5, [Ljava/lang/Object;

    .line 29
    .line 30
    const/16 v17, 0x0

    .line 31
    .line 32
    if-nez v4, :cond_2

    .line 33
    .line 34
    move-object/from16 v5, v17

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-static {v6, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v1, v4, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    const/16 v5, 0x3f

    .line 46
    .line 47
    invoke-static {v4, v5}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    move-object v5, v4

    .line 52
    :goto_0
    sget v4, Le/l;->ir:I

    .line 53
    .line 54
    invoke-virtual {v1, v4}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    new-instance v7, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$i;

    .line 59
    .line 60
    invoke-direct {v7, v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$i;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)V

    .line 61
    .line 62
    .line 63
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$j;

    .line 64
    .line 65
    invoke-direct {v8, v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$j;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)V

    .line 66
    .line 67
    .line 68
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$k;

    .line 69
    .line 70
    move-object/from16 v1, p1

    .line 71
    .line 72
    invoke-direct {v9, v1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$k;-><init>(LC5/b;)V

    .line 73
    .line 74
    .line 75
    const/16 v15, 0x3e0

    .line 76
    .line 77
    const/16 v16, 0x0

    .line 78
    .line 79
    const/4 v10, 0x0

    .line 80
    const/4 v11, 0x0

    .line 81
    const/4 v12, 0x0

    .line 82
    const/4 v13, 0x0

    .line 83
    const/4 v14, 0x0

    .line 84
    move-object v4, v3

    .line 85
    invoke-direct/range {v4 .. v16}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 86
    .line 87
    .line 88
    invoke-static {v3}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 93
    .line 94
    if-eqz v3, :cond_3

    .line 95
    .line 96
    new-instance v4, LA2/b;

    .line 97
    .line 98
    invoke-direct {v4, v3, v1}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    move-object/from16 v4, v17

    .line 103
    .line 104
    :goto_1
    iput-object v4, v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->r:LA2/b;

    .line 105
    .line 106
    invoke-interface {v2}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    return-void
.end method


# virtual methods
.method public final M()LI2/V;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/V;

    .line 8
    .line 9
    return-object v0
.end method

.method public final Q(Lcom/adguard/corelibs/network/OutboundProxyMode;)Ljava/lang/String;
    .locals 6

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$d;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    new-instance p1, Le7/l;

    .line 14
    .line 15
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 16
    .line 17
    .line 18
    throw p1

    .line 19
    :pswitch_0
    sget p1, Le/l;->or:I

    .line 20
    .line 21
    new-array v2, v1, [Ljava/lang/Object;

    .line 22
    .line 23
    const/4 v4, 0x4

    .line 24
    const/4 v5, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    move-object v0, p0

    .line 27
    move v1, p1

    .line 28
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    goto :goto_0

    .line 33
    :pswitch_1
    sget p1, Le/l;->nr:I

    .line 34
    .line 35
    new-array v2, v1, [Ljava/lang/Object;

    .line 36
    .line 37
    const/4 v4, 0x4

    .line 38
    const/4 v5, 0x0

    .line 39
    const/4 v3, 0x0

    .line 40
    move-object v0, p0

    .line 41
    move v1, p1

    .line 42
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    goto :goto_0

    .line 47
    :pswitch_2
    sget p1, Le/l;->mr:I

    .line 48
    .line 49
    new-array v2, v1, [Ljava/lang/Object;

    .line 50
    .line 51
    const/4 v4, 0x4

    .line 52
    const/4 v5, 0x0

    .line 53
    const/4 v3, 0x0

    .line 54
    move-object v0, p0

    .line 55
    move v1, p1

    .line 56
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    goto :goto_0

    .line 61
    :pswitch_3
    sget p1, Le/l;->mr:I

    .line 62
    .line 63
    new-array v2, v1, [Ljava/lang/Object;

    .line 64
    .line 65
    const/4 v4, 0x4

    .line 66
    const/4 v5, 0x0

    .line 67
    const/4 v3, 0x0

    .line 68
    move-object v0, p0

    .line 69
    move v1, p1

    .line 70
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    goto :goto_0

    .line 75
    :pswitch_4
    sget p1, Le/l;->lr:I

    .line 76
    .line 77
    new-array v2, v1, [Ljava/lang/Object;

    .line 78
    .line 79
    const/4 v4, 0x4

    .line 80
    const/4 v5, 0x0

    .line 81
    const/4 v3, 0x0

    .line 82
    move-object v0, p0

    .line 83
    move v1, p1

    .line 84
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    goto :goto_0

    .line 89
    :pswitch_5
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    :goto_0
    return-object p1

    .line 94
    nop

    .line 95
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Le/g;->K1:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->q:LN4/Q;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->r:LA2/b;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, LA2/b;->b()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->r:LA2/b;

    .line 15
    .line 16
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 11

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, LP1/j;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->s:Lg5/q;

    .line 10
    .line 11
    sget v0, Le/f;->U7:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "findViewById(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 23
    .line 24
    invoke-virtual {p2, v0}, Lg5/q;->A(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 25
    .line 26
    .line 27
    sget p2, Le/f;->x7:I

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    move-object v4, p2

    .line 34
    check-cast v4, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 35
    .line 36
    sget p2, Le/f;->U7:I

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    move-object v3, p2

    .line 43
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView;

    .line 44
    .line 45
    sget p2, Le/f;->z8:I

    .line 46
    .line 47
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 52
    .line 53
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 54
    .line 55
    sget p2, Le/f;->c6:I

    .line 56
    .line 57
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    check-cast p2, Landroid/widget/ImageView;

    .line 62
    .line 63
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->p:Landroid/widget/ImageView;

    .line 64
    .line 65
    sget p2, Le/f;->k2:I

    .line 66
    .line 67
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    move-object v8, p2

    .line 72
    check-cast v8, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 73
    .line 74
    sget p2, Le/f;->m2:I

    .line 75
    .line 76
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    move-object v6, p2

    .line 81
    check-cast v6, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 82
    .line 83
    sget p2, Le/f;->V5:I

    .line 84
    .line 85
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    move-object v1, p2

    .line 90
    check-cast v1, Landroid/widget/ImageView;

    .line 91
    .line 92
    iget-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->p:Landroid/widget/ImageView;

    .line 93
    .line 94
    if-eqz p2, :cond_0

    .line 95
    .line 96
    new-instance v0, La2/i;

    .line 97
    .line 98
    invoke-direct {v0, p2, p0}, La2/i;-><init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 102
    .line 103
    .line 104
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->M()LI2/V;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-virtual {p2}, LI2/V;->c()Lg5/l;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    const-string v0, "getViewLifecycleOwner(...)"

    .line 117
    .line 118
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;

    .line 122
    .line 123
    move-object v0, v9

    .line 124
    move-object v2, p0

    .line 125
    move-object v5, v6

    .line 126
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;-><init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 127
    .line 128
    .line 129
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$f;

    .line 130
    .line 131
    invoke-direct {v0, v9}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$f;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p2, v7, v0}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 135
    .line 136
    .line 137
    sget-object v5, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;

    .line 138
    .line 139
    sget p2, Le/f;->z8:I

    .line 140
    .line 141
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    move-object v7, p1

    .line 146
    check-cast v7, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 147
    .line 148
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 149
    .line 150
    sget p2, Le/f;->z9:I

    .line 151
    .line 152
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    sget v0, Le/f;->V5:I

    .line 157
    .line 158
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    sget v1, Le/f;->w8:I

    .line 163
    .line 164
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    sget v2, Le/f;->m9:I

    .line 169
    .line 170
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    filled-new-array {p2, v0, v1, v2}, [Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    invoke-static {p2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    invoke-static {p1, p2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    invoke-static {p2}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 187
    .line 188
    .line 189
    move-result-object v9

    .line 190
    sget p2, Le/f;->k2:I

    .line 191
    .line 192
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    sget v0, Le/f;->l2:I

    .line 197
    .line 198
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    filled-new-array {p2, v0}, [Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    invoke-static {p2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    invoke-static {p1, p2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    invoke-static {p1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 215
    .line 216
    .line 217
    move-result-object v10

    .line 218
    invoke-virtual/range {v5 .. v10}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/util/Map;Ljava/util/Map;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->M()LI2/V;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    invoke-virtual {p1}, LI2/V;->d()V

    .line 226
    .line 227
    .line 228
    return-void
.end method

.method public v()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->t()Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-super {p0}, LZ4/k;->v()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    :goto_0
    return v0
.end method
