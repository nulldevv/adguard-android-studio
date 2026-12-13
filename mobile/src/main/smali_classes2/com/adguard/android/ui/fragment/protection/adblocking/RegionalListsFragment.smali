.class public final Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;
.super LP1/j;
.source "RegionalListsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$a;,
        Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$b;,
        Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 G2\u00020\u0001:\u0003HIJB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J-\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008$\u0010%J\u000f\u0010&\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008&\u0010\u0003J\u000f\u0010\'\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\'\u0010\u0003J%\u0010-\u001a\u00020+2\u0006\u0010)\u001a\u00020(2\u000c\u0010,\u001a\u0008\u0012\u0004\u0012\u00020+0*H\u0002\u00a2\u0006\u0004\u0008-\u0010.J\u0017\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u00080\u00101R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008:\u0010;\u001a\u0004\u0008<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010E\u00a8\u0006K"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "Landroid/view/View;",
        "view",
        "LC5/b;",
        "LI2/X$a;",
        "configuration",
        "Le7/E;",
        "S",
        "(Landroid/view/View;LC5/b;)V",
        "Landroid/widget/ImageView;",
        "option",
        "P",
        "(Landroid/widget/ImageView;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "configurationHolder",
        "LN4/Q;",
        "R",
        "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "Lz/e;",
        "M",
        "()Lz/e;",
        "",
        "v",
        "()Z",
        "onResume",
        "onDestroyView",
        "Landroid/content/Context;",
        "context",
        "",
        "",
        "locales",
        "N",
        "(Landroid/content/Context;Ljava/util/List;)Ljava/lang/String;",
        "sourceView",
        "T",
        "(Landroid/view/View;)V",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "m",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "searchView",
        "n",
        "LN4/Q;",
        "recyclerAssistant",
        "LI2/X;",
        "o",
        "Le7/g;",
        "O",
        "()LI2/X;",
        "vm",
        "LA2/b;",
        "p",
        "LA2/b;",
        "transitiveWarningHandler",
        "Lg5/q;",
        "q",
        "Lg5/q;",
        "softInputModeAssistant",
        "r",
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


# static fields
.field public static final r:Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$a;


# instance fields
.field public m:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public n:LN4/Q;

.field public final o:Le7/g;

.field public p:LA2/b;

.field public final q:Lg5/q;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->r:Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$n;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$n;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$o;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$o;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$p;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$p;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LI2/X;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$q;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$q;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$r;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$r;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->o:Le7/g;

    .line 47
    .line 48
    new-instance v0, Lg5/q;

    .line 49
    .line 50
    invoke-direct {v0, p0}, Lg5/q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->q:Lg5/q;

    .line 54
    .line 55
    return-void
.end method

.method public static synthetic B(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->Q(LL4/b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/content/Context;Ljava/util/List;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->N(Landroid/content/Context;Ljava/util/List;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->n:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)LA2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->p:LA2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)LI2/X;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->O()LI2/X;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->n:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->R(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/view/View;LC5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->S(Landroid/view/View;LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->T(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final P(Landroid/widget/ImageView;)V
    .locals 2

    .line 1
    sget v0, Le/h;->r:I

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$h;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$h;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/widget/ImageView;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0, v1}, LL4/f;->a(Landroid/view/View;ILkotlin/jvm/functions/Function1;)LL4/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Le2/o;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Le2/o;-><init>(LL4/b;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private static final Q(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "$popup"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LL4/b;->show()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final R(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "LC5/b<",
            "LI2/X$a;",
            ">;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$i;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$i;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;LC5/b;)V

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

.method private final S(Landroid/view/View;LC5/b;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LC5/b<",
            "LI2/X$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->p:LA2/b;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v2, LA2/a;

    .line 11
    .line 12
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    const-string v4, "getContext(...)"

    .line 17
    .line 18
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget v4, Le/l;->g0:I

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    new-array v6, v5, [Ljava/lang/Object;

    .line 25
    .line 26
    if-nez v4, :cond_1

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    :goto_0
    move-object v4, v3

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-static {v6, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-virtual {v3, v4, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    const/16 v4, 0x3f

    .line 40
    .line 41
    invoke-static {v3, v4}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    goto :goto_0

    .line 46
    :goto_1
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    sget v5, Le/l;->f0:I

    .line 51
    .line 52
    invoke-virtual {v3, v5}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$j;

    .line 57
    .line 58
    invoke-direct {v6, v0, v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$j;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$k;

    .line 62
    .line 63
    invoke-direct {v7, v0}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$k;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)V

    .line 64
    .line 65
    .line 66
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$l;

    .line 67
    .line 68
    move-object/from16 v3, p2

    .line 69
    .line 70
    invoke-direct {v8, v3}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$l;-><init>(LC5/b;)V

    .line 71
    .line 72
    .line 73
    const/16 v14, 0x2e0

    .line 74
    .line 75
    const/4 v15, 0x0

    .line 76
    const/4 v9, 0x0

    .line 77
    const/4 v10, 0x0

    .line 78
    const/4 v11, 0x0

    .line 79
    const/4 v12, 0x1

    .line 80
    const/4 v13, 0x0

    .line 81
    move-object v3, v2

    .line 82
    invoke-direct/range {v3 .. v15}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 83
    .line 84
    .line 85
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    new-instance v3, LA2/b;

    .line 90
    .line 91
    invoke-direct {v3, v1, v2}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 92
    .line 93
    .line 94
    iput-object v3, v0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->p:LA2/b;

    .line 95
    .line 96
    return-void
.end method


# virtual methods
.method public M()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->LanguageSpecificAdBlockingScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final N(Landroid/content/Context;Ljava/util/List;)Ljava/lang/String;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget v2, Le/l;->Mf:I

    .line 3
    .line 4
    new-array v3, v0, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v5, 0x4

    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    move-object/from16 v1, p0

    .line 10
    .line 11
    invoke-static/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v8

    .line 15
    new-instance v13, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$d;

    .line 16
    .line 17
    move-object/from16 v6, p0

    .line 18
    .line 19
    move-object/from16 v1, p1

    .line 20
    .line 21
    invoke-direct {v13, v6, v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    const/16 v14, 0x1e

    .line 25
    .line 26
    const/4 v15, 0x0

    .line 27
    const/4 v9, 0x0

    .line 28
    const/4 v10, 0x0

    .line 29
    const/4 v11, 0x0

    .line 30
    const/4 v12, 0x0

    .line 31
    move-object/from16 v7, p2

    .line 32
    .line 33
    invoke-static/range {v7 .. v15}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    sget v2, Le/l;->k0:I

    .line 38
    .line 39
    new-array v3, v0, [Ljava/lang/Object;

    .line 40
    .line 41
    const/4 v5, 0x4

    .line 42
    const/4 v8, 0x0

    .line 43
    const/4 v4, 0x0

    .line 44
    move-object/from16 v1, p0

    .line 45
    .line 46
    move-object v6, v8

    .line 47
    invoke-static/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const/4 v2, 0x2

    .line 52
    const/4 v3, 0x0

    .line 53
    invoke-static {v7, v1, v0, v2, v3}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    move-object v7, v1

    .line 60
    goto :goto_0

    .line 61
    :catchall_0
    sget v2, Le/l;->k0:I

    .line 62
    .line 63
    new-array v3, v0, [Ljava/lang/Object;

    .line 64
    .line 65
    const/4 v5, 0x4

    .line 66
    const/4 v6, 0x0

    .line 67
    const/4 v4, 0x0

    .line 68
    move-object/from16 v1, p0

    .line 69
    .line 70
    invoke-static/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    :cond_0
    :goto_0
    return-object v7
.end method

.method public final O()LI2/X;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->o:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/X;

    .line 8
    .line 9
    return-object v0
.end method

.method public final T(Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$m;

    .line 9
    .line 10
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$m;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "RegionalLists Disable all dialog"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p1

    .line 19
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->M()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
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
    sget p3, Le/g;->b0:I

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->n:LN4/Q;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->p:LA2/b;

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->p:LA2/b;

    .line 15
    .line 16
    return-void
.end method

.method public onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->O()LI2/X;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$e;

    .line 15
    .line 16
    invoke-direct {v2, p0, v0}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, LI2/X;->i(Lkotlin/jvm/functions/Function1;)V

    .line 20
    .line 21
    .line 22
    :cond_0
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
    iget-object p2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->q:Lg5/q;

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
    sget p2, Le/f;->u7:I

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    move-object v6, p2

    .line 34
    check-cast v6, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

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
    move-object v5, p2

    .line 43
    check-cast v5, Landroidx/recyclerview/widget/RecyclerView;

    .line 44
    .line 45
    sget p2, Le/f;->k2:I

    .line 46
    .line 47
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    move-object v8, p2

    .line 52
    check-cast v8, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 53
    .line 54
    sget p2, Le/f;->z8:I

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 61
    .line 62
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 63
    .line 64
    sget p2, Le/f;->m2:I

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    move-object v7, p2

    .line 71
    check-cast v7, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 72
    .line 73
    sget p2, Le/f;->V5:I

    .line 74
    .line 75
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    move-object v1, p2

    .line 80
    check-cast v1, Landroid/widget/ImageView;

    .line 81
    .line 82
    sget p2, Le/f;->A6:I

    .line 83
    .line 84
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    move-object v2, p2

    .line 89
    check-cast v2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 90
    .line 91
    sget p2, Le/l;->v0:I

    .line 92
    .line 93
    invoke-virtual {v2, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setSwitchTalkback(I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->O()LI2/X;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-virtual {p2}, LI2/X;->g()Lg5/l;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 105
    .line 106
    .line 107
    move-result-object v9

    .line 108
    const-string v0, "getViewLifecycleOwner(...)"

    .line 109
    .line 110
    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    new-instance v10, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;

    .line 114
    .line 115
    move-object v0, v10

    .line 116
    move-object v3, p0

    .line 117
    move-object v4, p1

    .line 118
    invoke-direct/range {v0 .. v8}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;-><init>(Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V

    .line 119
    .line 120
    .line 121
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$g;

    .line 122
    .line 123
    invoke-direct {v0, v10}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$g;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p2, v9, v0}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 127
    .line 128
    .line 129
    sget p2, Le/f;->i7:I

    .line 130
    .line 131
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    check-cast p1, Landroid/widget/ImageView;

    .line 136
    .line 137
    if-eqz p1, :cond_0

    .line 138
    .line 139
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->P(Landroid/widget/ImageView;)V

    .line 140
    .line 141
    .line 142
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->O()LI2/X;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    const/4 p2, 0x1

    .line 147
    const/4 v0, 0x0

    .line 148
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    return-void
.end method

.method public v()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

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
