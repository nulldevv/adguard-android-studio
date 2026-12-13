.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;
.super LZ4/m;
.source "DnsFiltersFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$a;,
        Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$b;,
        Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;,
        Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$d;,
        Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$e;,
        Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$f;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0018\u0000 J2\u00020\u0001:\u0006KLMNOPB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\r*\u00020\u000c2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ-\u0010\u0016\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000c2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010\u0003J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008#\u0010$JQ\u0010,\u001a\u00020\r2\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010\"0%2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\'0%2\u000c\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\r0)2\u0008\u0010+\u001a\u0004\u0018\u00010\u000cH\u0002\u00a2\u0006\u0004\u0008,\u0010-R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008/\u00100\u001a\u0004\u00081\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00085\u00100\u001a\u0004\u00086\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008:\u00100\u001a\u0004\u0008;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008?\u00100\u001a\u0004\u0008@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008G\u0010H\u00a8\u0006Q"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;",
        "LZ4/m;",
        "<init>",
        "()V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "LC5/b;",
        "LL2/c$b;",
        "configurationHolder",
        "LN4/Q;",
        "P",
        "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;",
        "Landroid/view/View;",
        "Le7/E;",
        "Q",
        "(Landroid/view/View;LC5/b;)V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "view",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "Lz/e;",
        "K",
        "()Lz/e;",
        "onResume",
        "onDestroyView",
        "",
        "url",
        "Ly/b;",
        "O",
        "(Ljava/lang/String;)Ly/b;",
        "Lkotlin/Function1;",
        "getFilterInfo",
        "",
        "addCustomFilter",
        "Lkotlin/Function0;",
        "showErrorSnack",
        "sourceView",
        "R",
        "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Landroid/view/View;)V",
        "Lm3/e;",
        "k",
        "Le7/g;",
        "w",
        "()Lm3/e;",
        "bus",
        "Lm3/N;",
        "l",
        "M",
        "()Lm3/N;",
        "threading",
        "LL2/c;",
        "m",
        "N",
        "()LL2/c;",
        "vm",
        "LF5/f;",
        "n",
        "L",
        "()LF5/f;",
        "localization",
        "LA2/b;",
        "o",
        "LA2/b;",
        "transitiveWarningHandler",
        "p",
        "LN4/Q;",
        "recyclerAssistant",
        "q",
        "a",
        "b",
        "c",
        "d",
        "e",
        "f",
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
.field public static final q:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$b;

.field public static final r:LC3/a;


# instance fields
.field public final k:Le7/g;

.field public final l:Le7/g;

.field public final m:Le7/g;

.field public final n:Le7/g;

.field public o:LA2/b;

.field public p:LN4/Q;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->q:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$b;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->r:LC3/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LZ4/m;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$v;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$v;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->k:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$w;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$w;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->l:Le7/g;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$y;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$y;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$z;

    .line 35
    .line 36
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$z;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 37
    .line 38
    .line 39
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 40
    .line 41
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$A;

    .line 42
    .line 43
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$A;-><init>(Lt7/a;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const-class v3, LL2/c;

    .line 51
    .line 52
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$B;

    .line 57
    .line 58
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$B;-><init>(Le7/g;)V

    .line 59
    .line 60
    .line 61
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$C;

    .line 62
    .line 63
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$C;-><init>(Lt7/a;Le7/g;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->m:Le7/g;

    .line 71
    .line 72
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$x;

    .line 73
    .line 74
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$x;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->n:Le7/g;

    .line 82
    .line 83
    return-void
.end method

.method public static final synthetic A(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)Lm3/N;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->M()Lm3/N;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)LA2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->o:LA2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)LL2/c;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->N()LL2/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;[IILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LZ4/k;->s([IILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Ljava/lang/String;)Ly/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->O(Ljava/lang/String;)Ly/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->p:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->P(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Landroid/view/View;LC5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->Q(Landroid/view/View;LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->R(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final L()LF5/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LF5/f;

    .line 8
    .line 9
    return-object v0
.end method

.method private final M()Lm3/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->l:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/N;

    .line 8
    .line 9
    return-object v0
.end method

.method private final P(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "LC5/b<",
            "LL2/c$b;",
            ">;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$j;

    .line 2
    .line 3
    invoke-direct {v0, p2, p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$j;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)V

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

.method private final Q(Landroid/view/View;LC5/b;)V
    .locals 33
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LC5/b<",
            "LL2/c$b;",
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
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->o:LA2/b;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$l;

    .line 13
    .line 14
    invoke-direct {v8, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$l;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$m;

    .line 18
    .line 19
    invoke-direct {v3, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$m;-><init>(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    new-instance v15, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$k;

    .line 23
    .line 24
    invoke-direct {v15, v0, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$k;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;LC5/b;)V

    .line 25
    .line 26
    .line 27
    new-instance v14, LA2/a;

    .line 28
    .line 29
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    const-string v13, "getContext(...)"

    .line 34
    .line 35
    invoke-static {v4, v13}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    sget v5, Le/l;->nu:I

    .line 39
    .line 40
    const/4 v12, 0x0

    .line 41
    new-array v6, v12, [Ljava/lang/Object;

    .line 42
    .line 43
    const/16 v11, 0x3f

    .line 44
    .line 45
    const/16 v29, 0x0

    .line 46
    .line 47
    if-nez v5, :cond_1

    .line 48
    .line 49
    move-object/from16 v17, v29

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-static {v6, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    invoke-virtual {v4, v5, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-static {v4, v11}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    move-object/from16 v17, v4

    .line 65
    .line 66
    :goto_0
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    sget v5, Le/l;->ku:I

    .line 71
    .line 72
    invoke-virtual {v4, v5}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 73
    .line 74
    .line 75
    move-result-object v18

    .line 76
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$n;

    .line 77
    .line 78
    invoke-direct {v4, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$n;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)V

    .line 79
    .line 80
    .line 81
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$o;

    .line 82
    .line 83
    invoke-direct {v5, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$o;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)V

    .line 84
    .line 85
    .line 86
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$p;

    .line 87
    .line 88
    invoke-direct {v6, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$p;-><init>(LC5/b;)V

    .line 89
    .line 90
    .line 91
    const/16 v27, 0x2e0

    .line 92
    .line 93
    const/16 v28, 0x0

    .line 94
    .line 95
    const/16 v22, 0x0

    .line 96
    .line 97
    const/16 v23, 0x0

    .line 98
    .line 99
    const/16 v24, 0x0

    .line 100
    .line 101
    const/16 v25, 0x1

    .line 102
    .line 103
    const/16 v26, 0x0

    .line 104
    .line 105
    move-object/from16 v16, v14

    .line 106
    .line 107
    move-object/from16 v19, v4

    .line 108
    .line 109
    move-object/from16 v20, v5

    .line 110
    .line 111
    move-object/from16 v21, v6

    .line 112
    .line 113
    invoke-direct/range {v16 .. v28}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 114
    .line 115
    .line 116
    new-instance v10, LA2/a;

    .line 117
    .line 118
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    invoke-static {v4, v13}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    sget v5, Le/l;->ou:I

    .line 126
    .line 127
    new-array v6, v12, [Ljava/lang/Object;

    .line 128
    .line 129
    if-nez v5, :cond_2

    .line 130
    .line 131
    move-object/from16 v5, v29

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_2
    invoke-static {v6, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    invoke-virtual {v4, v5, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    invoke-static {v4, v11}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    move-object v5, v4

    .line 147
    :goto_1
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    sget v6, Le/l;->lu:I

    .line 152
    .line 153
    invoke-virtual {v4, v6}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$q;

    .line 158
    .line 159
    invoke-direct {v9, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$q;-><init>(LC5/b;)V

    .line 160
    .line 161
    .line 162
    const/16 v16, 0x2e0

    .line 163
    .line 164
    const/16 v17, 0x0

    .line 165
    .line 166
    const/16 v18, 0x0

    .line 167
    .line 168
    const/16 v19, 0x0

    .line 169
    .line 170
    const/16 v20, 0x0

    .line 171
    .line 172
    const/16 v21, 0x1

    .line 173
    .line 174
    const/16 v22, 0x0

    .line 175
    .line 176
    move-object v4, v10

    .line 177
    move-object v7, v8

    .line 178
    move-object/from16 v30, v10

    .line 179
    .line 180
    move-object/from16 v10, v18

    .line 181
    .line 182
    move-object/from16 v11, v19

    .line 183
    .line 184
    move/from16 v12, v20

    .line 185
    .line 186
    move-object/from16 v31, v13

    .line 187
    .line 188
    move/from16 v13, v21

    .line 189
    .line 190
    move-object/from16 v32, v14

    .line 191
    .line 192
    move/from16 v14, v22

    .line 193
    .line 194
    move-object/from16 v22, v15

    .line 195
    .line 196
    move/from16 v15, v16

    .line 197
    .line 198
    move-object/from16 v16, v17

    .line 199
    .line 200
    invoke-direct/range {v4 .. v16}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 201
    .line 202
    .line 203
    new-instance v4, LA2/a;

    .line 204
    .line 205
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    move-object/from16 v6, v31

    .line 210
    .line 211
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    sget v7, Le/l;->pu:I

    .line 215
    .line 216
    const/4 v8, 0x0

    .line 217
    new-array v9, v8, [Ljava/lang/Object;

    .line 218
    .line 219
    if-nez v7, :cond_3

    .line 220
    .line 221
    move-object/from16 v10, v29

    .line 222
    .line 223
    const/16 v7, 0x3f

    .line 224
    .line 225
    goto :goto_2

    .line 226
    :cond_3
    invoke-static {v9, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v9

    .line 230
    invoke-virtual {v5, v7, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    const/16 v7, 0x3f

    .line 235
    .line 236
    invoke-static {v5, v7}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    move-object v10, v5

    .line 241
    :goto_2
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    sget v9, Le/l;->mu:I

    .line 246
    .line 247
    invoke-virtual {v5, v9}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 248
    .line 249
    .line 250
    move-result-object v11

    .line 251
    new-instance v14, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$r;

    .line 252
    .line 253
    invoke-direct {v14, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$r;-><init>(LC5/b;)V

    .line 254
    .line 255
    .line 256
    const/16 v20, 0x2e0

    .line 257
    .line 258
    const/16 v21, 0x0

    .line 259
    .line 260
    const/4 v15, 0x0

    .line 261
    const/16 v16, 0x0

    .line 262
    .line 263
    const/16 v17, 0x0

    .line 264
    .line 265
    const/16 v18, 0x1

    .line 266
    .line 267
    const/16 v19, 0x0

    .line 268
    .line 269
    move-object v9, v4

    .line 270
    move-object v12, v3

    .line 271
    move-object v13, v3

    .line 272
    invoke-direct/range {v9 .. v21}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 273
    .line 274
    .line 275
    new-instance v3, LA2/a;

    .line 276
    .line 277
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 278
    .line 279
    .line 280
    move-result-object v5

    .line 281
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    sget v6, Le/l;->dv:I

    .line 285
    .line 286
    new-array v9, v8, [Ljava/lang/Object;

    .line 287
    .line 288
    if-nez v6, :cond_4

    .line 289
    .line 290
    move-object/from16 v10, v29

    .line 291
    .line 292
    goto :goto_3

    .line 293
    :cond_4
    invoke-static {v9, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v8

    .line 297
    invoke-virtual {v5, v6, v8}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    invoke-static {v5, v7}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 302
    .line 303
    .line 304
    move-result-object v5

    .line 305
    move-object v10, v5

    .line 306
    :goto_3
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 307
    .line 308
    .line 309
    move-result-object v5

    .line 310
    sget v6, Le/l;->av:I

    .line 311
    .line 312
    invoke-virtual {v5, v6}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 313
    .line 314
    .line 315
    move-result-object v11

    .line 316
    new-instance v12, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$s;

    .line 317
    .line 318
    invoke-direct {v12, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$s;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)V

    .line 319
    .line 320
    .line 321
    new-instance v14, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$t;

    .line 322
    .line 323
    invoke-direct {v14, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$t;-><init>(LC5/b;)V

    .line 324
    .line 325
    .line 326
    const/16 v20, 0x3e0

    .line 327
    .line 328
    const/16 v21, 0x0

    .line 329
    .line 330
    const/4 v15, 0x0

    .line 331
    const/16 v16, 0x0

    .line 332
    .line 333
    const/16 v17, 0x0

    .line 334
    .line 335
    const/16 v18, 0x0

    .line 336
    .line 337
    const/16 v19, 0x0

    .line 338
    .line 339
    move-object v9, v3

    .line 340
    move-object/from16 v13, v22

    .line 341
    .line 342
    invoke-direct/range {v9 .. v21}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 343
    .line 344
    .line 345
    move-object/from16 v5, v30

    .line 346
    .line 347
    move-object/from16 v2, v32

    .line 348
    .line 349
    filled-new-array {v2, v5, v4, v3}, [LA2/a;

    .line 350
    .line 351
    .line 352
    move-result-object v2

    .line 353
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    new-instance v3, LA2/b;

    .line 358
    .line 359
    invoke-direct {v3, v1, v2}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 360
    .line 361
    .line 362
    iput-object v3, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->o:LA2/b;

    .line 363
    .line 364
    return-void
.end method

.method private final w()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->k:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final synthetic x()LC3/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->r:LC3/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic y(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)LF5/f;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->L()LF5/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic z(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->p:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public K()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->DnsFiltersScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final N()LL2/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LL2/c;

    .line 8
    .line 9
    return-object v0
.end method

.method public final O(Ljava/lang/String;)Ly/b;
    .locals 12

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->w()Lm3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->M()Lm3/N;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Lm3/N;->getBackground()Lm3/P;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-class v2, Ly/c$b;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const/4 v3, 0x1

    .line 20
    new-array v4, v3, [Lkotlin/reflect/KClass;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    aput-object v2, v4, v3

    .line 24
    .line 25
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v3, "Start getting a DNS filter info for \'"

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v3, "\'"

    .line 39
    .line 40
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$h;

    .line 48
    .line 49
    invoke-direct {v9, p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$h;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const/16 v10, 0xe0

    .line 53
    .line 54
    const/4 v11, 0x0

    .line 55
    const-wide/32 v2, 0x186a0

    .line 56
    .line 57
    .line 58
    const/4 v6, 0x0

    .line 59
    const/4 v7, 0x0

    .line 60
    const/4 v8, 0x0

    .line 61
    invoke-static/range {v0 .. v11}, Lm3/h;->b(Lm3/e;Lm3/P;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;ILjava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Ly/c$b;

    .line 66
    .line 67
    if-eqz p1, :cond_0

    .line 68
    .line 69
    invoke-virtual {p1}, Ly/c$b;->a()Ly/b;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    goto :goto_0

    .line 74
    :cond_0
    const/4 p1, 0x0

    .line 75
    :goto_0
    return-object p1
.end method

.method public final R(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Landroid/view/View;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Ly/b;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ly/b;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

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
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u;

    .line 9
    .line 10
    invoke-direct {v4, p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$u;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Add a new DNS filter"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p4

    .line 19
    invoke-static/range {v0 .. v6}, LC4/i;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->K()Lz/e;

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
    sget p3, Le/g;->R4:I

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
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->o:LA2/b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LA2/b;->b()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->o:LA2/b;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->p:LN4/Q;

    .line 15
    .line 16
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->N()LL2/c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LL2/c;->q()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, LZ4/m;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->N()LL2/c;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p2}, LL2/c;->l()Lg5/l;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "getViewLifecycleOwner(...)"

    .line 22
    .line 23
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$g;

    .line 27
    .line 28
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$g;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    new-instance p1, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$i;

    .line 32
    .line 33
    invoke-direct {p1, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$i;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2, v0, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->N()LL2/c;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/4 p2, 0x0

    .line 44
    const/4 v0, 0x1

    .line 45
    invoke-static {p0, p1, p2, v0, p2}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method
