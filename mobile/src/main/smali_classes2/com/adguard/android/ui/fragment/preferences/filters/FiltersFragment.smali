.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;
.super LP1/j;
.source "FiltersFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$a;,
        Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$b;,
        Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 C2\u00020\u0001:\u0003DEFB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0003J-\u0010!\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J5\u0010%\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030$0#*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030$0#2\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002\u00a2\u0006\u0004\u0008%\u0010&J#\u0010*\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\'2\n\u0010)\u001a\u0006\u0012\u0002\u0008\u00030$H\u0002\u00a2\u0006\u0004\u0008*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u0018\u00109\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u00107R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010A\u00a8\u0006G"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;",
        "LP1/j;",
        "<init>",
        "()V",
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
        "Le7/E;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "Lz/e;",
        "M",
        "()Lz/e;",
        "",
        "v",
        "()Z",
        "onDestroyView",
        "K",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "searchView",
        "LC5/b;",
        "LI2/A$a;",
        "holder",
        "LN4/Q;",
        "O",
        "(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q;",
        "",
        "LN4/S;",
        "P",
        "(Ljava/util/List;LC5/b;)Ljava/util/List;",
        "",
        "query",
        "recyclerEntity",
        "L",
        "(Ljava/lang/String;LN4/S;)Z",
        "Lo2/u;",
        "m",
        "Lo2/u;",
        "catalogHost",
        "LI2/A;",
        "n",
        "Le7/g;",
        "N",
        "()LI2/A;",
        "vm",
        "o",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "p",
        "collapsedSearchView",
        "q",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "r",
        "LN4/Q;",
        "recyclerAssistant",
        "Lg5/q;",
        "s",
        "Lg5/q;",
        "softInputModeAssistant",
        "t",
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
.field public static final t:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$a;


# instance fields
.field public final m:Lo2/u;

.field public final n:Le7/g;

.field public o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public q:Landroidx/recyclerview/widget/RecyclerView;

.field public r:LN4/Q;

.field public final s:Lg5/q;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->t:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 8

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v7, Lo2/u;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->M()Lz/e;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$d;

    .line 11
    .line 12
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$d;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    const/4 v5, 0x2

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v0, v7

    .line 19
    move-object v1, p0

    .line 20
    invoke-direct/range {v0 .. v6}, Lo2/u;-><init>(LZ4/k;Lp2/c;LJ3/k;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/h;)V

    .line 21
    .line 22
    .line 23
    iput-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->m:Lo2/u;

    .line 24
    .line 25
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$i;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$i;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$j;

    .line 32
    .line 33
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$j;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 34
    .line 35
    .line 36
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 37
    .line 38
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$k;

    .line 39
    .line 40
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$k;-><init>(Lt7/a;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const-class v3, LI2/A;

    .line 48
    .line 49
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$l;

    .line 54
    .line 55
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$l;-><init>(Le7/g;)V

    .line 56
    .line 57
    .line 58
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$m;

    .line 59
    .line 60
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$m;-><init>(Lt7/a;Le7/g;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->n:Le7/g;

    .line 68
    .line 69
    new-instance v0, Lg5/q;

    .line 70
    .line 71
    invoke-direct {v0, p0}, Lg5/q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 72
    .line 73
    .line 74
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->s:Lg5/q;

    .line 75
    .line 76
    return-void
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->K()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;Ljava/lang/String;LN4/S;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->L(Ljava/lang/String;LN4/S;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;)Lo2/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->m:Lo2/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->r:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->r:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->O(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;Ljava/util/List;LC5/b;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->P(Ljava/util/List;LC5/b;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final K()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v1, "filter_ids"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final L(Ljava/lang/String;LN4/S;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LN4/S<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    instance-of v0, p2, Lo2/D0;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    check-cast p2, Lo2/D0;

    .line 13
    .line 14
    invoke-interface {p2}, Lo2/D0;->b()Lo2/y0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lo2/y0;->e()Lo2/A0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    instance-of v0, v0, Lo2/A0$b;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    sget-object v0, LX1/t;->a:LX1/t;

    .line 27
    .line 28
    invoke-virtual {v0, p2, p1}, LX1/t;->c(Lo2/D0;Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    move v1, v2

    .line 36
    :goto_0
    return v1
.end method

.method public M()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->FiltersScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final N()LI2/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/A;

    .line 8
    .line 9
    return-object v0
.end method

.method public final O(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            "LC5/b<",
            "LI2/A$a;",
            ">;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h;

    .line 2
    .line 3
    invoke-direct {v0, p2, p3, p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$h;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;)V

    .line 4
    .line 5
    .line 6
    const/4 p2, 0x2

    .line 7
    const/4 p3, 0x0

    .line 8
    invoke-static {p1, p3, v0, p2, p3}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final P(Ljava/util/List;LC5/b;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LN4/S<",
            "*>;>;",
            "LC5/b<",
            "LI2/A$a;",
            ">;)",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_d

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LN4/S;

    .line 21
    .line 22
    invoke-virtual {p2}, LC5/b;->a()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, LI2/A$a;

    .line 27
    .line 28
    if-nez v2, :cond_0

    .line 29
    .line 30
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    goto/16 :goto_8

    .line 35
    .line 36
    :cond_0
    instance-of v3, v1, Lo2/D0;

    .line 37
    .line 38
    const/4 v4, 0x0

    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    check-cast v1, Lo2/D0;

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move-object v1, v4

    .line 45
    :goto_1
    if-eqz v1, :cond_2

    .line 46
    .line 47
    invoke-interface {v1}, Lo2/D0;->b()Lo2/y0;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    invoke-virtual {v1}, Lo2/y0;->e()Lo2/A0;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    move-object v1, v4

    .line 59
    :goto_2
    instance-of v3, v1, Lo2/A0$c;

    .line 60
    .line 61
    if-eqz v3, :cond_3

    .line 62
    .line 63
    check-cast v1, Lo2/A0$c;

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    move-object v1, v4

    .line 67
    :goto_3
    if-nez v1, :cond_4

    .line 68
    .line 69
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    goto/16 :goto_8

    .line 74
    .line 75
    :cond_4
    new-instance v3, Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2}, LI2/A$a;->b()Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    :cond_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    if-eqz v6, :cond_6

    .line 93
    .line 94
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    move-object v7, v6

    .line 99
    check-cast v7, Lo2/k;

    .line 100
    .line 101
    invoke-virtual {v7}, Lo2/k;->a()Lo2/y0;

    .line 102
    .line 103
    .line 104
    move-result-object v7

    .line 105
    invoke-virtual {v7}, Lo2/y0;->e()Lo2/A0;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    invoke-static {v7, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    if-eqz v7, :cond_5

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_6
    move-object v6, v4

    .line 117
    :goto_4
    check-cast v6, Lo2/k;

    .line 118
    .line 119
    if-eqz v6, :cond_7

    .line 120
    .line 121
    invoke-virtual {v6}, Lo2/k;->a()Lo2/y0;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    if-eqz v5, :cond_7

    .line 126
    .line 127
    invoke-virtual {v5}, Lo2/y0;->j()Lo2/F0;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    goto :goto_5

    .line 132
    :cond_7
    move-object v5, v4

    .line 133
    :goto_5
    instance-of v6, v5, Lo2/F0$g;

    .line 134
    .line 135
    if-eqz v6, :cond_8

    .line 136
    .line 137
    move-object v4, v5

    .line 138
    check-cast v4, Lo2/F0$g;

    .line 139
    .line 140
    :cond_8
    if-eqz v4, :cond_9

    .line 141
    .line 142
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c;

    .line 143
    .line 144
    invoke-virtual {v4}, Lo2/F0$g;->f()I

    .line 145
    .line 146
    .line 147
    move-result v4

    .line 148
    invoke-direct {v5, v4}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$c;-><init>(I)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    :cond_9
    invoke-virtual {v2}, LI2/A$a;->b()Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    new-instance v4, Ljava/util/ArrayList;

    .line 159
    .line 160
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    :cond_a
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 168
    .line 169
    .line 170
    move-result v5

    .line 171
    if-eqz v5, :cond_b

    .line 172
    .line 173
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    move-object v6, v5

    .line 178
    check-cast v6, Lo2/k;

    .line 179
    .line 180
    invoke-virtual {v6}, Lo2/k;->a()Lo2/y0;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    invoke-virtual {v7}, Lo2/y0;->b()Lo2/v0;

    .line 185
    .line 186
    .line 187
    move-result-object v7

    .line 188
    invoke-virtual {v7}, Lo2/v0;->a()Lo2/A0;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    invoke-static {v7, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v7

    .line 196
    if-eqz v7, :cond_a

    .line 197
    .line 198
    invoke-virtual {v6}, Lo2/k;->a()Lo2/y0;

    .line 199
    .line 200
    .line 201
    move-result-object v6

    .line 202
    invoke-virtual {v6}, Lo2/y0;->e()Lo2/A0;

    .line 203
    .line 204
    .line 205
    move-result-object v6

    .line 206
    instance-of v6, v6, Lo2/A0$b;

    .line 207
    .line 208
    if-eqz v6, :cond_a

    .line 209
    .line 210
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    goto :goto_6

    .line 214
    :cond_b
    new-instance v1, Ljava/util/ArrayList;

    .line 215
    .line 216
    const/16 v2, 0xa

    .line 217
    .line 218
    invoke-static {v4, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 219
    .line 220
    .line 221
    move-result v2

    .line 222
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 223
    .line 224
    .line 225
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 230
    .line 231
    .line 232
    move-result v4

    .line 233
    if-eqz v4, :cond_c

    .line 234
    .line 235
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v4

    .line 239
    check-cast v4, Lo2/k;

    .line 240
    .line 241
    invoke-virtual {v4}, Lo2/k;->a()Lo2/y0;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->m:Lo2/u;

    .line 246
    .line 247
    invoke-virtual {v4}, Lo2/k;->b()Lo2/s0;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    invoke-static {v5, v6, v4}, Lo2/q;->a(Lo2/y0;Lo2/z0;Lo2/s0;)LN4/S;

    .line 252
    .line 253
    .line 254
    move-result-object v4

    .line 255
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    goto :goto_7

    .line 259
    :cond_c
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 260
    .line 261
    .line 262
    move-object v1, v3

    .line 263
    :goto_8
    invoke-static {v0, v1}, Lf7/q;->C(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 264
    .line 265
    .line 266
    goto/16 :goto_0

    .line 267
    .line 268
    :cond_d
    return-object v0
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->M()Lz/e;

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
    sget p3, Le/g;->M0:I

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
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->r:LN4/Q;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->q:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 16

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v0, "view"

    .line 6
    .line 7
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-super/range {p0 .. p2}, LP1/j;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, v7, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->s:Lg5/q;

    .line 14
    .line 15
    sget v1, Le/f;->U7:I

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v3, "findViewById(...)"

    .line 22
    .line 23
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lg5/q;->A(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const/4 v8, 0x0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    const-string v1, "filter_ids"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getIntegerArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    invoke-static {v0}, Lf7/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    move-object v0, v8

    .line 52
    :goto_0
    sget v1, Le/f;->U7:I

    .line 53
    .line 54
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    move-object v5, v1

    .line 59
    check-cast v5, Landroidx/recyclerview/widget/RecyclerView;

    .line 60
    .line 61
    iput-object v5, v7, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->q:Landroidx/recyclerview/widget/RecyclerView;

    .line 62
    .line 63
    sget v1, Le/f;->z8:I

    .line 64
    .line 65
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 70
    .line 71
    iput-object v1, v7, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 72
    .line 73
    sget v1, Le/f;->k2:I

    .line 74
    .line 75
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 80
    .line 81
    iput-object v1, v7, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 82
    .line 83
    sget v1, Le/f;->u7:I

    .line 84
    .line 85
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    move-object v3, v1

    .line 90
    check-cast v3, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 91
    .line 92
    sget v1, Le/f;->K8:I

    .line 93
    .line 94
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    sget v1, Le/f;->m2:I

    .line 99
    .line 100
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    move-object v6, v1

    .line 105
    check-cast v6, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 106
    .line 107
    const/4 v15, 0x1

    .line 108
    invoke-virtual {v6, v15}, Lcom/google/android/material/appbar/AppBarLayout;->setExpanded(Z)V

    .line 109
    .line 110
    .line 111
    sget-object v9, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;

    .line 112
    .line 113
    iget-object v11, v7, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 114
    .line 115
    iget-object v12, v7, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 116
    .line 117
    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 118
    .line 119
    sget v10, Le/f;->z9:I

    .line 120
    .line 121
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object v10

    .line 125
    sget v13, Le/f;->V5:I

    .line 126
    .line 127
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    .line 129
    .line 130
    move-result-object v13

    .line 131
    sget v14, Le/f;->K8:I

    .line 132
    .line 133
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v14

    .line 137
    filled-new-array {v10, v13, v14}, [Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    invoke-static {v10}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v10

    .line 145
    invoke-static {v1, v10}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 146
    .line 147
    .line 148
    move-result-object v10

    .line 149
    invoke-static {v10}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 150
    .line 151
    .line 152
    move-result-object v13

    .line 153
    sget v10, Le/f;->k2:I

    .line 154
    .line 155
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 156
    .line 157
    .line 158
    move-result-object v10

    .line 159
    sget v14, Le/f;->l2:I

    .line 160
    .line 161
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v14

    .line 165
    filled-new-array {v10, v14}, [Ljava/lang/Integer;

    .line 166
    .line 167
    .line 168
    move-result-object v10

    .line 169
    invoke-static {v10}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 170
    .line 171
    .line 172
    move-result-object v10

    .line 173
    invoke-static {v1, v10}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-static {v1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 178
    .line 179
    .line 180
    move-result-object v14

    .line 181
    move-object v10, v6

    .line 182
    invoke-virtual/range {v9 .. v14}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/util/Map;Ljava/util/Map;)V

    .line 183
    .line 184
    .line 185
    if-eqz v0, :cond_2

    .line 186
    .line 187
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-eqz v1, :cond_1

    .line 192
    .line 193
    goto :goto_1

    .line 194
    :cond_1
    iget-object v1, v7, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 195
    .line 196
    if-eqz v1, :cond_2

    .line 197
    .line 198
    sget-object v9, LX1/t;->a:LX1/t;

    .line 199
    .line 200
    invoke-virtual {v9, v0}, LX1/t;->a(Ljava/util/List;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-virtual {v1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 205
    .line 206
    .line 207
    :cond_2
    :goto_1
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->N()LI2/A;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-virtual {v0}, LI2/A;->g()Lg5/l;

    .line 212
    .line 213
    .line 214
    move-result-object v9

    .line 215
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 216
    .line 217
    .line 218
    move-result-object v10

    .line 219
    const-string v0, "getViewLifecycleOwner(...)"

    .line 220
    .line 221
    invoke-static {v10, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    new-instance v11, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;

    .line 225
    .line 226
    move-object v0, v11

    .line 227
    move-object/from16 v1, p0

    .line 228
    .line 229
    move-object/from16 v2, p1

    .line 230
    .line 231
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$e;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 232
    .line 233
    .line 234
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$g;

    .line 235
    .line 236
    invoke-direct {v0, v11}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$g;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v9, v10, v0}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 240
    .line 241
    .line 242
    iget-object v0, v7, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 243
    .line 244
    iget-object v1, v7, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 245
    .line 246
    filled-new-array {v0, v1}, [Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-static {v0}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    if-eqz v1, :cond_3

    .line 263
    .line 264
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 269
    .line 270
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$f;

    .line 271
    .line 272
    invoke-direct {v2, v7, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment$f;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEndIconClickListener(Lt7/a;)V

    .line 276
    .line 277
    .line 278
    goto :goto_2

    .line 279
    :cond_3
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->N()LI2/A;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-static {v7, v0, v8, v15, v8}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->N()LI2/A;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    invoke-virtual {v0}, LI2/p;->f()V

    .line 291
    .line 292
    .line 293
    return-void
.end method

.method public v()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->K()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->t()Ljava/lang/Boolean;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->t()Ljava/lang/Boolean;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    :cond_1
    invoke-super {p0}, LZ4/k;->v()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    :cond_2
    const/4 v0, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    const/4 v0, 0x0

    .line 45
    :goto_0
    return v0
.end method
