.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;
.super LZ4/m;
.source "DnsServersListFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$a;,
        Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;,
        Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;,
        Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;,
        Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u00002\u00020\u0001:\u0005XYZ[\\B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ%\u0010%\u001a\u00020$2\u0006\u0010 \u001a\u00020\u001f2\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\"0!H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u0019\u0010)\u001a\u00020\u000e2\u0008\u0010(\u001a\u0004\u0018\u00010\'H\u0002\u00a2\u0006\u0004\u0008)\u0010*J!\u0010+\u001a\u00020\u000e*\u00020\n2\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\"0!H\u0002\u00a2\u0006\u0004\u0008+\u0010,J\u001f\u00100\u001a\u00060/R\u00020\u0000*\u00020\"2\u0006\u0010.\u001a\u00020-H\u0002\u00a2\u0006\u0004\u00080\u00101J%\u00104\u001a\u000c\u0012\u0008\u0012\u000603R\u00020\u000002*\u00020\"2\u0006\u0010.\u001a\u00020-H\u0002\u00a2\u0006\u0004\u00084\u00105J%\u00106\u001a\u000c\u0012\u0008\u0012\u000603R\u00020\u000002*\u00020\"2\u0006\u0010.\u001a\u00020-H\u0002\u00a2\u0006\u0004\u00086\u00105J%\u00108\u001a\u000c\u0012\u0008\u0012\u000607R\u00020\u000002*\u00020\"2\u0006\u0010.\u001a\u00020-H\u0002\u00a2\u0006\u0004\u00088\u00105R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008C\u0010D\u001a\u0004\u0008E\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008I\u0010D\u001a\u0004\u0008J\u0010KR\u001b\u0010Q\u001a\u00020M8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008N\u0010D\u001a\u0004\u0008O\u0010PR$\u0010W\u001a\u0012\u0012\u0004\u0012\u00020S0Rj\u0008\u0012\u0004\u0012\u00020S`T8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008U\u0010V\u00a8\u0006]"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;",
        "LZ4/m;",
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
        "R",
        "()Lz/e;",
        "onResume",
        "onPause",
        "onDestroyView",
        "Lh2/b;",
        "dnsServerEvent",
        "X",
        "(Lh2/b;)V",
        "Lh2/a;",
        "dnsServerData",
        "W",
        "(Lh2/a;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "LC5/b;",
        "LL2/f$e;",
        "configurationHolder",
        "LN4/Q;",
        "Z",
        "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;",
        "",
        "serverName",
        "b0",
        "(Ljava/lang/String;)V",
        "a0",
        "(Landroid/view/View;LC5/b;)V",
        "",
        "warningIsShown",
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;",
        "Q",
        "(LL2/f$e;Z)Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;",
        "",
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;",
        "P",
        "(LL2/f$e;Z)Ljava/util/List;",
        "U",
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;",
        "S",
        "k",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "l",
        "LN4/Q;",
        "assistant",
        "LA2/b;",
        "m",
        "LA2/b;",
        "transitiveWarningHandler",
        "Lm3/e;",
        "n",
        "Le7/g;",
        "w",
        "()Lm3/e;",
        "bus",
        "LL2/f;",
        "o",
        "V",
        "()LL2/f;",
        "vm",
        "LF5/f;",
        "p",
        "T",
        "()LF5/f;",
        "localization",
        "Ljava/util/ArrayList;",
        "Lp3/a;",
        "Lkotlin/collections/ArrayList;",
        "q",
        "Ljava/util/ArrayList;",
        "subscriptions",
        "a",
        "b",
        "c",
        "d",
        "e",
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
.field public k:Landroidx/recyclerview/widget/RecyclerView;

.field public l:LN4/Q;

.field public m:LA2/b;

.field public final n:Le7/g;

.field public final o:Le7/g;

.field public final p:Le7/g;

.field public final q:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lp3/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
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
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$B;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$B;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->n:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$D;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$D;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$E;

    .line 24
    .line 25
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$E;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 26
    .line 27
    .line 28
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 29
    .line 30
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$F;

    .line 31
    .line 32
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$F;-><init>(Lt7/a;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const-class v3, LL2/f;

    .line 40
    .line 41
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$G;

    .line 46
    .line 47
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$G;-><init>(Le7/g;)V

    .line 48
    .line 49
    .line 50
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$H;

    .line 51
    .line 52
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$H;-><init>(Lt7/a;Le7/g;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->o:Le7/g;

    .line 60
    .line 61
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$C;

    .line 62
    .line 63
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$C;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->p:Le7/g;

    .line 71
    .line 72
    new-instance v0, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 75
    .line 76
    .line 77
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->q:Ljava/util/ArrayList;

    .line 78
    .line 79
    return-void
.end method

.method public static final synthetic A(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LL2/f$e;Z)Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->Q(LL2/f$e;Z)Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LL2/f$e;Z)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->S(LL2/f$e;Z)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)LF5/f;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->T()LF5/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LL2/f$e;Z)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->U(LL2/f$e;Z)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)LA2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->m:LA2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)LL2/f;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->V()LL2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;[IILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LZ4/k;->s([IILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Lh2/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->W(Lh2/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Lh2/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->X(Lh2/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->l:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->Z(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroid/view/View;LC5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->a0(Landroid/view/View;LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->b0(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final T()LF5/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->p:Le7/g;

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

.method public static final Y(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->h(Landroidx/fragment/app/Fragment;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final Z(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "LC5/b<",
            "LL2/f$e;",
            ">;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j;

    .line 2
    .line 3
    invoke-direct {v0, p2, p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V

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

.method private final a0(Landroid/view/View;LC5/b;)V
    .locals 41
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LC5/b<",
            "LL2/f$e;",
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
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->m:LA2/b;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$x;

    .line 13
    .line 14
    invoke-direct {v3, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$x;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V

    .line 15
    .line 16
    .line 17
    new-instance v15, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$y;

    .line 18
    .line 19
    invoke-direct {v15, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$y;-><init>(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    new-instance v14, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$w;

    .line 23
    .line 24
    invoke-direct {v14, v0, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$w;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LC5/b;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    const-string v13, "getContext(...)"

    .line 32
    .line 33
    invoke-static {v4, v13}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance v29, LA2/a;

    .line 37
    .line 38
    sget v5, Le/l;->Wu:I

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
    const/16 v30, 0x0

    .line 46
    .line 47
    if-nez v5, :cond_1

    .line 48
    .line 49
    move-object/from16 v17, v30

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
    move-result-object v5

    .line 60
    invoke-static {v5, v11}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    move-object/from16 v17, v5

    .line 65
    .line 66
    :goto_0
    sget v5, Le/l;->Tu:I

    .line 67
    .line 68
    invoke-virtual {v4, v5}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 69
    .line 70
    .line 71
    move-result-object v18

    .line 72
    new-instance v4, Lh2/P;

    .line 73
    .line 74
    invoke-direct {v4, v0}, Lh2/P;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V

    .line 75
    .line 76
    .line 77
    new-instance v5, Lh2/Q;

    .line 78
    .line 79
    invoke-direct {v5, v0}, Lh2/Q;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V

    .line 80
    .line 81
    .line 82
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$k;

    .line 83
    .line 84
    invoke-direct {v6, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$k;-><init>(LC5/b;)V

    .line 85
    .line 86
    .line 87
    const/16 v27, 0x3e0

    .line 88
    .line 89
    const/16 v28, 0x0

    .line 90
    .line 91
    const/16 v22, 0x0

    .line 92
    .line 93
    const/16 v23, 0x0

    .line 94
    .line 95
    const/16 v24, 0x0

    .line 96
    .line 97
    const/16 v25, 0x0

    .line 98
    .line 99
    const/16 v26, 0x0

    .line 100
    .line 101
    move-object/from16 v16, v29

    .line 102
    .line 103
    move-object/from16 v19, v4

    .line 104
    .line 105
    move-object/from16 v20, v5

    .line 106
    .line 107
    move-object/from16 v21, v6

    .line 108
    .line 109
    invoke-direct/range {v16 .. v28}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-static {v4, v13}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    new-instance v31, LA2/a;

    .line 120
    .line 121
    sget v5, Le/l;->Wu:I

    .line 122
    .line 123
    new-array v6, v12, [Ljava/lang/Object;

    .line 124
    .line 125
    if-nez v5, :cond_2

    .line 126
    .line 127
    move-object/from16 v17, v30

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_2
    invoke-static {v6, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-virtual {v4, v5, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    invoke-static {v5, v11}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    move-object/from16 v17, v5

    .line 143
    .line 144
    :goto_1
    sget v5, Le/l;->Tu:I

    .line 145
    .line 146
    invoke-virtual {v4, v5}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 147
    .line 148
    .line 149
    move-result-object v18

    .line 150
    new-instance v4, Lh2/P;

    .line 151
    .line 152
    invoke-direct {v4, v0}, Lh2/P;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V

    .line 153
    .line 154
    .line 155
    new-instance v5, Lh2/Q;

    .line 156
    .line 157
    invoke-direct {v5, v0}, Lh2/Q;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V

    .line 158
    .line 159
    .line 160
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$l;

    .line 161
    .line 162
    invoke-direct {v6, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$l;-><init>(LC5/b;)V

    .line 163
    .line 164
    .line 165
    const/16 v27, 0x3e0

    .line 166
    .line 167
    const/16 v28, 0x0

    .line 168
    .line 169
    const/16 v22, 0x0

    .line 170
    .line 171
    const/16 v23, 0x0

    .line 172
    .line 173
    const/16 v24, 0x0

    .line 174
    .line 175
    const/16 v25, 0x0

    .line 176
    .line 177
    const/16 v26, 0x0

    .line 178
    .line 179
    move-object/from16 v16, v31

    .line 180
    .line 181
    move-object/from16 v19, v4

    .line 182
    .line 183
    move-object/from16 v20, v5

    .line 184
    .line 185
    move-object/from16 v21, v6

    .line 186
    .line 187
    invoke-direct/range {v16 .. v28}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    invoke-static {v4, v13}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    new-instance v32, LA2/a;

    .line 198
    .line 199
    sget v5, Le/l;->Wu:I

    .line 200
    .line 201
    new-array v6, v12, [Ljava/lang/Object;

    .line 202
    .line 203
    if-nez v5, :cond_3

    .line 204
    .line 205
    move-object/from16 v17, v30

    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_3
    invoke-static {v6, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    invoke-virtual {v4, v5, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    invoke-static {v5, v11}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    move-object/from16 v17, v5

    .line 221
    .line 222
    :goto_2
    sget v5, Le/l;->Tu:I

    .line 223
    .line 224
    invoke-virtual {v4, v5}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 225
    .line 226
    .line 227
    move-result-object v18

    .line 228
    new-instance v4, Lh2/P;

    .line 229
    .line 230
    invoke-direct {v4, v0}, Lh2/P;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V

    .line 231
    .line 232
    .line 233
    new-instance v5, Lh2/Q;

    .line 234
    .line 235
    invoke-direct {v5, v0}, Lh2/Q;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V

    .line 236
    .line 237
    .line 238
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$m;

    .line 239
    .line 240
    invoke-direct {v6, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$m;-><init>(LC5/b;)V

    .line 241
    .line 242
    .line 243
    const/16 v27, 0x3e0

    .line 244
    .line 245
    const/16 v28, 0x0

    .line 246
    .line 247
    const/16 v22, 0x0

    .line 248
    .line 249
    const/16 v23, 0x0

    .line 250
    .line 251
    const/16 v24, 0x0

    .line 252
    .line 253
    const/16 v25, 0x0

    .line 254
    .line 255
    const/16 v26, 0x0

    .line 256
    .line 257
    move-object/from16 v16, v32

    .line 258
    .line 259
    move-object/from16 v19, v4

    .line 260
    .line 261
    move-object/from16 v20, v5

    .line 262
    .line 263
    move-object/from16 v21, v6

    .line 264
    .line 265
    invoke-direct/range {v16 .. v28}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    invoke-static {v4, v13}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    new-instance v33, LA2/a;

    .line 276
    .line 277
    sget v5, Le/l;->Wu:I

    .line 278
    .line 279
    new-array v6, v12, [Ljava/lang/Object;

    .line 280
    .line 281
    if-nez v5, :cond_4

    .line 282
    .line 283
    move-object/from16 v17, v30

    .line 284
    .line 285
    goto :goto_3

    .line 286
    :cond_4
    invoke-static {v6, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v6

    .line 290
    invoke-virtual {v4, v5, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v5

    .line 294
    invoke-static {v5, v11}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 295
    .line 296
    .line 297
    move-result-object v5

    .line 298
    move-object/from16 v17, v5

    .line 299
    .line 300
    :goto_3
    sget v5, Le/l;->Tu:I

    .line 301
    .line 302
    invoke-virtual {v4, v5}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 303
    .line 304
    .line 305
    move-result-object v18

    .line 306
    new-instance v4, Lh2/P;

    .line 307
    .line 308
    invoke-direct {v4, v0}, Lh2/P;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V

    .line 309
    .line 310
    .line 311
    new-instance v5, Lh2/Q;

    .line 312
    .line 313
    invoke-direct {v5, v0}, Lh2/Q;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V

    .line 314
    .line 315
    .line 316
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$n;

    .line 317
    .line 318
    invoke-direct {v6, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$n;-><init>(LC5/b;)V

    .line 319
    .line 320
    .line 321
    const/16 v27, 0x3e0

    .line 322
    .line 323
    const/16 v28, 0x0

    .line 324
    .line 325
    const/16 v22, 0x0

    .line 326
    .line 327
    const/16 v23, 0x0

    .line 328
    .line 329
    const/16 v24, 0x0

    .line 330
    .line 331
    const/16 v25, 0x0

    .line 332
    .line 333
    const/16 v26, 0x0

    .line 334
    .line 335
    move-object/from16 v16, v33

    .line 336
    .line 337
    move-object/from16 v19, v4

    .line 338
    .line 339
    move-object/from16 v20, v5

    .line 340
    .line 341
    move-object/from16 v21, v6

    .line 342
    .line 343
    invoke-direct/range {v16 .. v28}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 347
    .line 348
    .line 349
    move-result-object v4

    .line 350
    invoke-static {v4, v13}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    new-instance v34, LA2/a;

    .line 354
    .line 355
    sget v5, Le/l;->Xu:I

    .line 356
    .line 357
    new-array v6, v12, [Ljava/lang/Object;

    .line 358
    .line 359
    if-nez v5, :cond_5

    .line 360
    .line 361
    move-object/from16 v5, v30

    .line 362
    .line 363
    goto :goto_4

    .line 364
    :cond_5
    invoke-static {v6, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v6

    .line 368
    invoke-virtual {v4, v5, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v5

    .line 372
    invoke-static {v5, v11}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 373
    .line 374
    .line 375
    move-result-object v5

    .line 376
    :goto_4
    sget v6, Le/l;->Uu:I

    .line 377
    .line 378
    invoke-virtual {v4, v6}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$o;

    .line 383
    .line 384
    invoke-direct {v9, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$o;-><init>(LC5/b;)V

    .line 385
    .line 386
    .line 387
    const/16 v16, 0x3e0

    .line 388
    .line 389
    const/16 v17, 0x0

    .line 390
    .line 391
    const/4 v10, 0x0

    .line 392
    const/16 v18, 0x0

    .line 393
    .line 394
    const/16 v19, 0x0

    .line 395
    .line 396
    const/16 v20, 0x0

    .line 397
    .line 398
    const/16 v21, 0x0

    .line 399
    .line 400
    move-object/from16 v4, v34

    .line 401
    .line 402
    move-object v7, v3

    .line 403
    move-object v8, v3

    .line 404
    move-object/from16 v11, v18

    .line 405
    .line 406
    move/from16 v12, v19

    .line 407
    .line 408
    move-object/from16 v37, v13

    .line 409
    .line 410
    move/from16 v13, v20

    .line 411
    .line 412
    move-object/from16 v20, v14

    .line 413
    .line 414
    move/from16 v14, v21

    .line 415
    .line 416
    move-object/from16 v38, v15

    .line 417
    .line 418
    move/from16 v15, v16

    .line 419
    .line 420
    move-object/from16 v16, v17

    .line 421
    .line 422
    invoke-direct/range {v4 .. v16}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 423
    .line 424
    .line 425
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 426
    .line 427
    .line 428
    move-result-object v4

    .line 429
    move-object/from16 v15, v37

    .line 430
    .line 431
    invoke-static {v4, v15}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 432
    .line 433
    .line 434
    new-instance v37, LA2/a;

    .line 435
    .line 436
    sget v5, Le/l;->Xu:I

    .line 437
    .line 438
    const/4 v14, 0x0

    .line 439
    new-array v6, v14, [Ljava/lang/Object;

    .line 440
    .line 441
    if-nez v5, :cond_6

    .line 442
    .line 443
    move-object/from16 v5, v30

    .line 444
    .line 445
    const/16 v13, 0x3f

    .line 446
    .line 447
    goto :goto_5

    .line 448
    :cond_6
    invoke-static {v6, v14}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v6

    .line 452
    invoke-virtual {v4, v5, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v5

    .line 456
    const/16 v13, 0x3f

    .line 457
    .line 458
    invoke-static {v5, v13}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 459
    .line 460
    .line 461
    move-result-object v5

    .line 462
    :goto_5
    sget v6, Le/l;->Uu:I

    .line 463
    .line 464
    invoke-virtual {v4, v6}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 465
    .line 466
    .line 467
    move-result-object v6

    .line 468
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$p;

    .line 469
    .line 470
    invoke-direct {v9, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$p;-><init>(LC5/b;)V

    .line 471
    .line 472
    .line 473
    const/16 v16, 0x3e0

    .line 474
    .line 475
    const/16 v17, 0x0

    .line 476
    .line 477
    const/4 v10, 0x0

    .line 478
    const/4 v11, 0x0

    .line 479
    const/4 v12, 0x0

    .line 480
    const/16 v18, 0x0

    .line 481
    .line 482
    const/16 v19, 0x0

    .line 483
    .line 484
    move-object/from16 v4, v37

    .line 485
    .line 486
    move-object v7, v3

    .line 487
    move-object v8, v3

    .line 488
    move/from16 v13, v18

    .line 489
    .line 490
    move/from16 v14, v19

    .line 491
    .line 492
    move-object/from16 v39, v15

    .line 493
    .line 494
    move/from16 v15, v16

    .line 495
    .line 496
    move-object/from16 v16, v17

    .line 497
    .line 498
    invoke-direct/range {v4 .. v16}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 499
    .line 500
    .line 501
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 502
    .line 503
    .line 504
    move-result-object v4

    .line 505
    move-object/from16 v15, v39

    .line 506
    .line 507
    invoke-static {v4, v15}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 508
    .line 509
    .line 510
    new-instance v35, LA2/a;

    .line 511
    .line 512
    sget v5, Le/l;->Xu:I

    .line 513
    .line 514
    const/4 v14, 0x0

    .line 515
    new-array v6, v14, [Ljava/lang/Object;

    .line 516
    .line 517
    if-nez v5, :cond_7

    .line 518
    .line 519
    move-object/from16 v5, v30

    .line 520
    .line 521
    const/16 v13, 0x3f

    .line 522
    .line 523
    goto :goto_6

    .line 524
    :cond_7
    invoke-static {v6, v14}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 525
    .line 526
    .line 527
    move-result-object v6

    .line 528
    invoke-virtual {v4, v5, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v5

    .line 532
    const/16 v13, 0x3f

    .line 533
    .line 534
    invoke-static {v5, v13}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 535
    .line 536
    .line 537
    move-result-object v5

    .line 538
    :goto_6
    sget v6, Le/l;->Uu:I

    .line 539
    .line 540
    invoke-virtual {v4, v6}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 541
    .line 542
    .line 543
    move-result-object v6

    .line 544
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$q;

    .line 545
    .line 546
    invoke-direct {v9, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$q;-><init>(LC5/b;)V

    .line 547
    .line 548
    .line 549
    const/16 v16, 0x3e0

    .line 550
    .line 551
    const/16 v17, 0x0

    .line 552
    .line 553
    const/4 v10, 0x0

    .line 554
    const/4 v11, 0x0

    .line 555
    const/4 v12, 0x0

    .line 556
    const/16 v18, 0x0

    .line 557
    .line 558
    const/16 v19, 0x0

    .line 559
    .line 560
    move-object/from16 v4, v35

    .line 561
    .line 562
    move-object v7, v3

    .line 563
    move-object v8, v3

    .line 564
    move/from16 v13, v18

    .line 565
    .line 566
    move/from16 v14, v19

    .line 567
    .line 568
    move-object/from16 v40, v15

    .line 569
    .line 570
    move/from16 v15, v16

    .line 571
    .line 572
    move-object/from16 v16, v17

    .line 573
    .line 574
    invoke-direct/range {v4 .. v16}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 575
    .line 576
    .line 577
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 578
    .line 579
    .line 580
    move-result-object v4

    .line 581
    move-object/from16 v15, v40

    .line 582
    .line 583
    invoke-static {v4, v15}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 584
    .line 585
    .line 586
    new-instance v36, LA2/a;

    .line 587
    .line 588
    sget v5, Le/l;->Xu:I

    .line 589
    .line 590
    const/4 v14, 0x0

    .line 591
    new-array v6, v14, [Ljava/lang/Object;

    .line 592
    .line 593
    if-nez v5, :cond_8

    .line 594
    .line 595
    move-object/from16 v5, v30

    .line 596
    .line 597
    const/16 v13, 0x3f

    .line 598
    .line 599
    goto :goto_7

    .line 600
    :cond_8
    invoke-static {v6, v14}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 601
    .line 602
    .line 603
    move-result-object v6

    .line 604
    invoke-virtual {v4, v5, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object v5

    .line 608
    const/16 v13, 0x3f

    .line 609
    .line 610
    invoke-static {v5, v13}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 611
    .line 612
    .line 613
    move-result-object v5

    .line 614
    :goto_7
    sget v6, Le/l;->Uu:I

    .line 615
    .line 616
    invoke-virtual {v4, v6}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 617
    .line 618
    .line 619
    move-result-object v6

    .line 620
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$r;

    .line 621
    .line 622
    invoke-direct {v9, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$r;-><init>(LC5/b;)V

    .line 623
    .line 624
    .line 625
    const/16 v16, 0x3e0

    .line 626
    .line 627
    const/16 v17, 0x0

    .line 628
    .line 629
    const/4 v10, 0x0

    .line 630
    const/4 v11, 0x0

    .line 631
    const/4 v12, 0x0

    .line 632
    const/16 v18, 0x0

    .line 633
    .line 634
    const/16 v19, 0x0

    .line 635
    .line 636
    move-object/from16 v4, v36

    .line 637
    .line 638
    move-object v7, v3

    .line 639
    move-object v8, v3

    .line 640
    move v3, v13

    .line 641
    move/from16 v13, v18

    .line 642
    .line 643
    move v3, v14

    .line 644
    move/from16 v14, v19

    .line 645
    .line 646
    move-object v3, v15

    .line 647
    move/from16 v15, v16

    .line 648
    .line 649
    move-object/from16 v16, v17

    .line 650
    .line 651
    invoke-direct/range {v4 .. v16}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 652
    .line 653
    .line 654
    new-instance v39, LA2/a;

    .line 655
    .line 656
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 657
    .line 658
    .line 659
    move-result-object v4

    .line 660
    invoke-static {v4, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 661
    .line 662
    .line 663
    sget v5, Le/l;->dv:I

    .line 664
    .line 665
    const/4 v6, 0x0

    .line 666
    new-array v7, v6, [Ljava/lang/Object;

    .line 667
    .line 668
    if-nez v5, :cond_9

    .line 669
    .line 670
    move-object/from16 v17, v30

    .line 671
    .line 672
    goto :goto_8

    .line 673
    :cond_9
    invoke-static {v7, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 674
    .line 675
    .line 676
    move-result-object v7

    .line 677
    invoke-virtual {v4, v5, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object v4

    .line 681
    const/16 v5, 0x3f

    .line 682
    .line 683
    invoke-static {v4, v5}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 684
    .line 685
    .line 686
    move-result-object v4

    .line 687
    move-object/from16 v17, v4

    .line 688
    .line 689
    :goto_8
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 690
    .line 691
    .line 692
    move-result-object v4

    .line 693
    sget v5, Le/l;->av:I

    .line 694
    .line 695
    invoke-virtual {v4, v5}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 696
    .line 697
    .line 698
    move-result-object v18

    .line 699
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$z;

    .line 700
    .line 701
    invoke-direct {v4, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$z;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V

    .line 702
    .line 703
    .line 704
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$A;

    .line 705
    .line 706
    invoke-direct {v5, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$A;-><init>(LC5/b;)V

    .line 707
    .line 708
    .line 709
    const/16 v27, 0x3e0

    .line 710
    .line 711
    const/16 v28, 0x0

    .line 712
    .line 713
    const/16 v22, 0x0

    .line 714
    .line 715
    const/16 v23, 0x0

    .line 716
    .line 717
    const/16 v24, 0x0

    .line 718
    .line 719
    const/16 v25, 0x0

    .line 720
    .line 721
    const/16 v26, 0x0

    .line 722
    .line 723
    move-object/from16 v16, v39

    .line 724
    .line 725
    move-object/from16 v19, v4

    .line 726
    .line 727
    move-object/from16 v21, v5

    .line 728
    .line 729
    invoke-direct/range {v16 .. v28}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 730
    .line 731
    .line 732
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 733
    .line 734
    .line 735
    move-result-object v4

    .line 736
    invoke-static {v4, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 737
    .line 738
    .line 739
    new-instance v25, LA2/a;

    .line 740
    .line 741
    sget v5, Le/l;->Yu:I

    .line 742
    .line 743
    const/4 v6, 0x0

    .line 744
    new-array v7, v6, [Ljava/lang/Object;

    .line 745
    .line 746
    if-nez v5, :cond_a

    .line 747
    .line 748
    move-object/from16 v5, v30

    .line 749
    .line 750
    goto :goto_9

    .line 751
    :cond_a
    invoke-static {v7, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 752
    .line 753
    .line 754
    move-result-object v7

    .line 755
    invoke-virtual {v4, v5, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 756
    .line 757
    .line 758
    move-result-object v5

    .line 759
    const/16 v6, 0x3f

    .line 760
    .line 761
    invoke-static {v5, v6}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 762
    .line 763
    .line 764
    move-result-object v5

    .line 765
    :goto_9
    sget v6, Le/l;->Vu:I

    .line 766
    .line 767
    invoke-virtual {v4, v6}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 768
    .line 769
    .line 770
    move-result-object v6

    .line 771
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$s;

    .line 772
    .line 773
    invoke-direct {v9, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$s;-><init>(LC5/b;)V

    .line 774
    .line 775
    .line 776
    const/16 v15, 0x3e0

    .line 777
    .line 778
    const/16 v16, 0x0

    .line 779
    .line 780
    const/4 v10, 0x0

    .line 781
    const/4 v11, 0x0

    .line 782
    const/4 v12, 0x0

    .line 783
    const/4 v13, 0x0

    .line 784
    const/4 v14, 0x0

    .line 785
    move-object/from16 v4, v25

    .line 786
    .line 787
    move-object/from16 v7, v38

    .line 788
    .line 789
    move-object/from16 v8, v38

    .line 790
    .line 791
    invoke-direct/range {v4 .. v16}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 792
    .line 793
    .line 794
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 795
    .line 796
    .line 797
    move-result-object v4

    .line 798
    invoke-static {v4, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 799
    .line 800
    .line 801
    new-instance v26, LA2/a;

    .line 802
    .line 803
    sget v5, Le/l;->Yu:I

    .line 804
    .line 805
    const/4 v6, 0x0

    .line 806
    new-array v7, v6, [Ljava/lang/Object;

    .line 807
    .line 808
    if-nez v5, :cond_b

    .line 809
    .line 810
    move-object/from16 v5, v30

    .line 811
    .line 812
    goto :goto_a

    .line 813
    :cond_b
    invoke-static {v7, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 814
    .line 815
    .line 816
    move-result-object v7

    .line 817
    invoke-virtual {v4, v5, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 818
    .line 819
    .line 820
    move-result-object v5

    .line 821
    const/16 v6, 0x3f

    .line 822
    .line 823
    invoke-static {v5, v6}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 824
    .line 825
    .line 826
    move-result-object v5

    .line 827
    :goto_a
    sget v6, Le/l;->Vu:I

    .line 828
    .line 829
    invoke-virtual {v4, v6}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 830
    .line 831
    .line 832
    move-result-object v6

    .line 833
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$t;

    .line 834
    .line 835
    invoke-direct {v9, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$t;-><init>(LC5/b;)V

    .line 836
    .line 837
    .line 838
    const/16 v15, 0x3e0

    .line 839
    .line 840
    const/16 v16, 0x0

    .line 841
    .line 842
    const/4 v10, 0x0

    .line 843
    const/4 v11, 0x0

    .line 844
    const/4 v12, 0x0

    .line 845
    const/4 v13, 0x0

    .line 846
    const/4 v14, 0x0

    .line 847
    move-object/from16 v4, v26

    .line 848
    .line 849
    move-object/from16 v7, v38

    .line 850
    .line 851
    move-object/from16 v8, v38

    .line 852
    .line 853
    invoke-direct/range {v4 .. v16}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 854
    .line 855
    .line 856
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 857
    .line 858
    .line 859
    move-result-object v4

    .line 860
    invoke-static {v4, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 861
    .line 862
    .line 863
    new-instance v27, LA2/a;

    .line 864
    .line 865
    sget v5, Le/l;->Yu:I

    .line 866
    .line 867
    const/4 v6, 0x0

    .line 868
    new-array v7, v6, [Ljava/lang/Object;

    .line 869
    .line 870
    if-nez v5, :cond_c

    .line 871
    .line 872
    move-object/from16 v5, v30

    .line 873
    .line 874
    goto :goto_b

    .line 875
    :cond_c
    invoke-static {v7, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 876
    .line 877
    .line 878
    move-result-object v7

    .line 879
    invoke-virtual {v4, v5, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 880
    .line 881
    .line 882
    move-result-object v5

    .line 883
    const/16 v6, 0x3f

    .line 884
    .line 885
    invoke-static {v5, v6}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 886
    .line 887
    .line 888
    move-result-object v5

    .line 889
    :goto_b
    sget v6, Le/l;->Vu:I

    .line 890
    .line 891
    invoke-virtual {v4, v6}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 892
    .line 893
    .line 894
    move-result-object v6

    .line 895
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$u;

    .line 896
    .line 897
    invoke-direct {v9, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$u;-><init>(LC5/b;)V

    .line 898
    .line 899
    .line 900
    const/16 v15, 0x3e0

    .line 901
    .line 902
    const/16 v16, 0x0

    .line 903
    .line 904
    const/4 v10, 0x0

    .line 905
    const/4 v11, 0x0

    .line 906
    const/4 v12, 0x0

    .line 907
    const/4 v13, 0x0

    .line 908
    const/4 v14, 0x0

    .line 909
    move-object/from16 v4, v27

    .line 910
    .line 911
    move-object/from16 v7, v38

    .line 912
    .line 913
    move-object/from16 v8, v38

    .line 914
    .line 915
    invoke-direct/range {v4 .. v16}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 916
    .line 917
    .line 918
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 919
    .line 920
    .line 921
    move-result-object v4

    .line 922
    invoke-static {v4, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 923
    .line 924
    .line 925
    new-instance v28, LA2/a;

    .line 926
    .line 927
    sget v3, Le/l;->Yu:I

    .line 928
    .line 929
    const/4 v5, 0x0

    .line 930
    new-array v6, v5, [Ljava/lang/Object;

    .line 931
    .line 932
    if-nez v3, :cond_d

    .line 933
    .line 934
    move-object/from16 v5, v30

    .line 935
    .line 936
    goto :goto_c

    .line 937
    :cond_d
    invoke-static {v6, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 938
    .line 939
    .line 940
    move-result-object v5

    .line 941
    invoke-virtual {v4, v3, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 942
    .line 943
    .line 944
    move-result-object v3

    .line 945
    const/16 v5, 0x3f

    .line 946
    .line 947
    invoke-static {v3, v5}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 948
    .line 949
    .line 950
    move-result-object v3

    .line 951
    move-object v5, v3

    .line 952
    :goto_c
    sget v3, Le/l;->Vu:I

    .line 953
    .line 954
    invoke-virtual {v4, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 955
    .line 956
    .line 957
    move-result-object v6

    .line 958
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$v;

    .line 959
    .line 960
    invoke-direct {v9, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$v;-><init>(LC5/b;)V

    .line 961
    .line 962
    .line 963
    const/16 v15, 0x3e0

    .line 964
    .line 965
    const/16 v16, 0x0

    .line 966
    .line 967
    const/4 v10, 0x0

    .line 968
    const/4 v11, 0x0

    .line 969
    const/4 v12, 0x0

    .line 970
    const/4 v13, 0x0

    .line 971
    const/4 v14, 0x0

    .line 972
    move-object/from16 v4, v28

    .line 973
    .line 974
    move-object/from16 v7, v38

    .line 975
    .line 976
    move-object/from16 v8, v38

    .line 977
    .line 978
    invoke-direct/range {v4 .. v16}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 979
    .line 980
    .line 981
    move-object/from16 v16, v29

    .line 982
    .line 983
    move-object/from16 v17, v31

    .line 984
    .line 985
    move-object/from16 v18, v32

    .line 986
    .line 987
    move-object/from16 v19, v33

    .line 988
    .line 989
    move-object/from16 v20, v34

    .line 990
    .line 991
    move-object/from16 v21, v37

    .line 992
    .line 993
    move-object/from16 v22, v35

    .line 994
    .line 995
    move-object/from16 v23, v36

    .line 996
    .line 997
    move-object/from16 v24, v39

    .line 998
    .line 999
    filled-new-array/range {v16 .. v28}, [LA2/a;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v2

    .line 1003
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v2

    .line 1007
    new-instance v3, LA2/b;

    .line 1008
    .line 1009
    invoke-direct {v3, v1, v2}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 1010
    .line 1011
    .line 1012
    iput-object v3, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->m:LA2/b;

    .line 1013
    .line 1014
    return-void
.end method

.method private final w()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->n:Le7/g;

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

.method public static synthetic x(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->Y(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic y(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LL2/f$e;Z)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->P(LL2/f$e;Z)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic z(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->l:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final P(LL2/f$e;Z)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL2/f$e;",
            "Z)",
            "Ljava/util/List<",
            "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LL2/f$e;->a()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    const/16 v2, 0xa

    .line 8
    .line 9
    invoke-static {v0, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_3

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    move-object v5, v2

    .line 31
    check-cast v5, LI3/a;

    .line 32
    .line 33
    invoke-virtual {v5}, LI3/a;->g()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    instance-of v3, v2, Ljava/util/Collection;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    if-eqz v3, :cond_0

    .line 41
    .line 42
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_0

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_2

    .line 58
    .line 59
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, LI3/e;

    .line 64
    .line 65
    invoke-virtual {p1}, LL2/f$e;->k()LL2/f$g;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    instance-of v6, v6, LL2/f$g$a;

    .line 70
    .line 71
    if-eqz v6, :cond_1

    .line 72
    .line 73
    invoke-virtual {p1}, LL2/f$e;->k()LL2/f$g;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    check-cast v6, LL2/f$g$a;

    .line 78
    .line 79
    invoke-virtual {v6}, LL2/f$g$a;->a()I

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    invoke-virtual {v3}, LI3/b;->a()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-ne v6, v3, :cond_1

    .line 88
    .line 89
    const/4 v4, 0x1

    .line 90
    :cond_2
    :goto_1
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;

    .line 91
    .line 92
    new-instance v6, LC5/a;

    .line 93
    .line 94
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-direct {v6, v3}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, LL2/f$e;->b()LX4/a;

    .line 102
    .line 103
    .line 104
    move-result-object v8

    .line 105
    move-object v3, v2

    .line 106
    move-object v4, p0

    .line 107
    move v7, p2

    .line 108
    invoke-direct/range {v3 .. v8}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LI3/a;LC5/a;ZLX4/a;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_3
    return-object v1
.end method

.method public final Q(LL2/f$e;Z)Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;
    .locals 9

    .line 1
    invoke-virtual {p1}, LL2/f$e;->k()LL2/f$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LL2/f$g$b;->a:LL2/f$g$b;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;

    .line 12
    .line 13
    new-instance v5, LC5/a;

    .line 14
    .line 15
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v5, v1}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, LL2/f$e;->f()Z

    .line 23
    .line 24
    .line 25
    move-result v6

    .line 26
    invoke-virtual {p1}, LL2/f$e;->b()LX4/a;

    .line 27
    .line 28
    .line 29
    move-result-object v8

    .line 30
    move-object v2, v0

    .line 31
    move-object v3, p0

    .line 32
    move v7, p2

    .line 33
    invoke-direct/range {v2 .. v8}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;ZLC5/a;ZZLX4/a;)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public R()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->DnsServerScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final S(LL2/f$e;Z)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL2/f$e;",
            "Z)",
            "Ljava/util/List<",
            "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LL2/f$e;->c()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    const/16 v2, 0xa

    .line 8
    .line 9
    invoke-static {v0, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    move-object v5, v2

    .line 31
    check-cast v5, LI3/b;

    .line 32
    .line 33
    invoke-virtual {p1}, LL2/f$e;->k()LL2/f$g;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    instance-of v2, v2, LL2/f$g$c;

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    invoke-virtual {v5}, LI3/b;->a()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    invoke-virtual {p1}, LL2/f$e;->k()LL2/f$g;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    check-cast v4, LL2/f$g$c;

    .line 51
    .line 52
    invoke-virtual {v4}, LL2/f$g$c;->a()I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-ne v2, v4, :cond_0

    .line 57
    .line 58
    const/4 v3, 0x1

    .line 59
    :cond_0
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;

    .line 60
    .line 61
    new-instance v6, LC5/a;

    .line 62
    .line 63
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-direct {v6, v3}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, LL2/f$e;->b()LX4/a;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    move-object v3, v2

    .line 75
    move-object v4, p0

    .line 76
    move v7, p2

    .line 77
    invoke-direct/range {v3 .. v8}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LI3/b;LC5/a;ZLX4/a;)V

    .line 78
    .line 79
    .line 80
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    return-object v1
.end method

.method public final U(LL2/f$e;Z)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL2/f$e;",
            "Z)",
            "Ljava/util/List<",
            "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LL2/f$e;->h()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    const/16 v2, 0xa

    .line 8
    .line 9
    invoke-static {v0, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_3

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    move-object v5, v2

    .line 31
    check-cast v5, LI3/a;

    .line 32
    .line 33
    invoke-virtual {v5}, LI3/a;->g()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    instance-of v3, v2, Ljava/util/Collection;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    if-eqz v3, :cond_0

    .line 41
    .line 42
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_0

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_2

    .line 58
    .line 59
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, LI3/e;

    .line 64
    .line 65
    invoke-virtual {p1}, LL2/f$e;->k()LL2/f$g;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    instance-of v6, v6, LL2/f$g$d;

    .line 70
    .line 71
    if-eqz v6, :cond_1

    .line 72
    .line 73
    invoke-virtual {p1}, LL2/f$e;->k()LL2/f$g;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    check-cast v6, LL2/f$g$d;

    .line 78
    .line 79
    invoke-virtual {v6}, LL2/f$g$d;->a()I

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    invoke-virtual {v3}, LI3/b;->a()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-ne v6, v3, :cond_1

    .line 88
    .line 89
    const/4 v4, 0x1

    .line 90
    :cond_2
    :goto_1
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;

    .line 91
    .line 92
    new-instance v6, LC5/a;

    .line 93
    .line 94
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-direct {v6, v3}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, LL2/f$e;->b()LX4/a;

    .line 102
    .line 103
    .line 104
    move-result-object v8

    .line 105
    move-object v3, v2

    .line 106
    move-object v4, p0

    .line 107
    move v7, p2

    .line 108
    invoke-direct/range {v3 .. v8}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LI3/a;LC5/a;ZLX4/a;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_3
    return-object v1
.end method

.method public final V()LL2/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->o:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LL2/f;

    .line 8
    .line 9
    return-object v0
.end method

.method public final W(Lh2/a;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->V()LL2/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lh2/a;->a()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, LL2/f;->E(Ljava/lang/String;)LL2/f$f;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    instance-of v1, v0, LL2/f$f$b;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    check-cast v0, LL2/f$f$b;

    .line 18
    .line 19
    invoke-virtual {v0}, LL2/f$f$b;->a()LI3/a;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->T()LF5/f;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, v0}, LI3/a;->f(LF5/f;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->b0(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    instance-of v1, v0, LL2/f$f$a;

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    check-cast v0, LL2/f$f$a;

    .line 40
    .line 41
    invoke-virtual {v0}, LL2/f$f$a;->a()LI3/b;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, LI3/b;->b()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->b0(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    sget-object v1, LL2/f$f$c;->a:LL2/f$f$c;

    .line 54
    .line 55
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    sget v0, Le/f;->o:I

    .line 62
    .line 63
    new-instance v1, Landroid/os/Bundle;

    .line 64
    .line 65
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string v2, "server_upstream"

    .line 69
    .line 70
    invoke-virtual {p1}, Lh2/a;->a()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    const-string v2, "server_name"

    .line 78
    .line 79
    invoke-virtual {p1}, Lh2/a;->b()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    sget-object p1, Le7/E;->a:Le7/E;

    .line 87
    .line 88
    invoke-virtual {p0, v0, v1}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 89
    .line 90
    .line 91
    :cond_2
    :goto_0
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->w()Lm3/e;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    const-class v0, Lh2/a;

    .line 96
    .line 97
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-interface {p1, v0}, Lm3/e;->d(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public final X(Lh2/b;)V
    .locals 3

    .line 1
    sget v0, Le/f;->o:I

    .line 2
    .line 3
    new-instance v1, Landroid/os/Bundle;

    .line 4
    .line 5
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->V()LL2/f;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p1}, Lh2/b;->a()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v2, p1}, LL2/f;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v2, "server_upstream"

    .line 21
    .line 22
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget-object p1, Le7/E;->a:Le7/E;

    .line 26
    .line 27
    invoke-virtual {p0, v0, v1}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->w()Lm3/e;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const-class v0, Lh2/b;

    .line 35
    .line 36
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {p1, v0}, Lm3/e;->d(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final b0(Ljava/lang/String;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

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
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    new-instance v2, La5/h;

    .line 16
    .line 17
    invoke-direct {v2, v1}, La5/h;-><init>(Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    sget v1, Le/e;->a1:I

    .line 21
    .line 22
    const/4 v3, 0x2

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    invoke-static {v2, v1, v5, v3, v4}, La5/j$a;->b(La5/j;IZILjava/lang/Object;)La5/j;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, La5/h;

    .line 30
    .line 31
    sget v2, Le/l;->Pu:I

    .line 32
    .line 33
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {v0, v2, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const-string v0, "getString(...)"

    .line 42
    .line 43
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p1}, La5/b;->v(Ljava/lang/String;)La5/b;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, La5/h;

    .line 51
    .line 52
    invoke-virtual {p1}, La5/b;->y()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->R()Lz/e;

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
    sget p3, Le/g;->F0:I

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->m:LA2/b;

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->m:LA2/b;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->l:LN4/Q;

    .line 15
    .line 16
    return-void
.end method

.method public onPause()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->w()Lm3/e;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->q:Ljava/util/ArrayList;

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-static {v0, v1, v4, v2, v3}, Lm3/e$a;->c(Lm3/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onResume()V
    .locals 7

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->V()LL2/f;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LL2/f;->z()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->q:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->w()Lm3/e;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$f;

    .line 18
    .line 19
    invoke-direct {v6, p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$f;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    const-class v2, Lh2/b;

    .line 23
    .line 24
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const/4 v3, 0x1

    .line 29
    const/4 v4, 0x1

    .line 30
    const/4 v5, 0x1

    .line 31
    invoke-interface/range {v1 .. v6}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->q:Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->w()Lm3/e;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$g;

    .line 45
    .line 46
    invoke-direct {v6, p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$g;-><init>(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    const-class v2, Lh2/a;

    .line 50
    .line 51
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-interface/range {v1 .. v6}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 4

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
    sget p2, Le/f;->m2:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 16
    .line 17
    sget v0, Le/f;->n1:I

    .line 18
    .line 19
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    new-instance v1, Lh2/K;

    .line 26
    .line 27
    invoke-direct {v1, p0}, Lh2/K;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 34
    .line 35
    sget v1, Le/f;->l2:I

    .line 36
    .line 37
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    sget v2, Le/f;->z9:I

    .line 54
    .line 55
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    sget v3, Le/f;->m9:I

    .line 60
    .line 61
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    filled-new-array {v2, v3}, [Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {v0, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {p2, v1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 82
    .line 83
    .line 84
    sget p2, Le/f;->f3:I

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 91
    .line 92
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->V()LL2/f;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {p2}, LL2/f;->v()Lg5/l;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    const-string v1, "getViewLifecycleOwner(...)"

    .line 107
    .line 108
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$h;

    .line 112
    .line 113
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$h;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Landroid/view/View;)V

    .line 114
    .line 115
    .line 116
    new-instance p1, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$i;

    .line 117
    .line 118
    invoke-direct {p1, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$i;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p2, v0, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->V()LL2/f;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    const/4 p2, 0x1

    .line 129
    const/4 v0, 0x0

    .line 130
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    return-void
.end method
