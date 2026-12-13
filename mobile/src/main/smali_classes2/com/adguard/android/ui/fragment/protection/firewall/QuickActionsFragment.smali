.class public final Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;
.super LP1/j;
.source "QuickActionsFragment.kt"

# interfaces
.implements LB2/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;,
        Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$b;,
        Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$c;,
        Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$d;,
        Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$e;,
        Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$f;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0005RSTUVB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\r\u001a\u00020\u00072\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ-\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008%\u0010\tJ\u0013\u0010(\u001a\u00020\'*\u00020&H\u0002\u00a2\u0006\u0004\u0008(\u0010)J-\u00100\u001a\u0004\u0018\u00010\u00052\u0006\u0010+\u001a\u00020*2\u0008\u0010-\u001a\u0004\u0018\u00010,2\u0008\u0010/\u001a\u0004\u0018\u00010.H\u0016\u00a2\u0006\u0004\u00080\u00101J!\u00103\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00052\u0008\u0010/\u001a\u0004\u0018\u00010.H\u0016\u00a2\u0006\u0004\u00083\u00104J\u000f\u00106\u001a\u000205H\u0016\u00a2\u0006\u0004\u00086\u00107J\u000f\u00108\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u00088\u0010\u0004J\u000f\u00109\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u00089\u0010\u0004R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008;\u0010<\u001a\u0004\u0008=\u0010>R\'\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020A0@8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008B\u0010<\u001a\u0004\u0008C\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010O\u00a8\u0006W"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;",
        "LP1/j;",
        "LB2/a;",
        "<init>",
        "()V",
        "Landroid/view/View;",
        "option",
        "Le7/E;",
        "b0",
        "(Landroid/view/View;)V",
        "LC5/b;",
        "LI2/W$e;",
        "configurationHolder",
        "e0",
        "(LC5/b;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "searchView",
        "LN4/Q;",
        "d0",
        "(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q;",
        "Landroid/widget/TextView;",
        "counter",
        "",
        "count",
        "X",
        "(Landroid/widget/TextView;I)V",
        "",
        "time",
        "",
        "V",
        "(J)Ljava/lang/String;",
        "privacyUrl",
        "sourceView",
        "f0",
        "(Ljava/lang/String;Landroid/view/View;)V",
        "g0",
        "LI2/W$f;",
        "Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;",
        "h0",
        "(LI2/W$f;)Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;",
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
        "T",
        "()Lz/e;",
        "onResume",
        "onDestroyView",
        "LI2/W;",
        "m",
        "Le7/g;",
        "W",
        "()LI2/W;",
        "vm",
        "Lx5/n;",
        "LE5/b;",
        "n",
        "U",
        "()Lx5/n;",
        "iconCache",
        "o",
        "LN4/Q;",
        "recyclerAssistant",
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


# static fields
.field public static final r:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$b;


# instance fields
.field public final m:Le7/g;

.field public final n:Le7/g;

.field public o:LN4/Q;

.field public p:LA2/b;

.field public final q:Lg5/q;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->r:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$b;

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
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$u;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$u;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$v;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$v;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$w;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$w;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LI2/W;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$x;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$x;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$y;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$y;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->m:Le7/g;

    .line 47
    .line 48
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 49
    .line 50
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$t;

    .line 51
    .line 52
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$t;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->n:Le7/g;

    .line 60
    .line 61
    new-instance v0, Lg5/q;

    .line 62
    .line 63
    invoke-direct {v0, p0}, Lg5/q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->q:Lg5/q;

    .line 67
    .line 68
    return-void
.end method

.method public static synthetic B(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->Z(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->c0(LL4/b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D(Landroid/widget/TextView;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->Y(Landroid/widget/TextView;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->a0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)Lx5/n;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->U()Lx5/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;J)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->V(J)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)LA2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->p:LA2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)LI2/W;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->W()LI2/W;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;[IILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LZ4/k;->s([IILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroid/widget/TextView;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->X(Landroid/widget/TextView;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->d0(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic P(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LC5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->e0(LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Q(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->f0(Ljava/lang/String;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic R(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->g0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic S(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LI2/W$f;)Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->h0(LI2/W$f;)Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final U()Lx5/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lx5/n<",
            "Ljava/lang/String;",
            "LE5/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lx5/n;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final Y(Landroid/widget/TextView;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p2, "$counter"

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
    const/16 p2, 0x8

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    new-instance p2, Li2/F;

    .line 17
    .line 18
    invoke-direct {p2}, Li2/F;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->W()LI2/W;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, LI2/W;->B()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public static final Z(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public static final a0(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method private final b0(Landroid/view/View;)V
    .locals 2

    .line 1
    sget v0, Le/h;->g:I

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$i;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$i;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0, v1}, LL4/f;->a(Landroid/view/View;ILkotlin/jvm/functions/Function1;)LL4/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Li2/E;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Li2/E;-><init>(LL4/b;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private static final c0(LL4/b;Landroid/view/View;)V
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

.method private final d0(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            "LC5/b<",
            "LI2/W$e;",
            ">;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j;

    .line 2
    .line 3
    invoke-direct {v0, p2, p3, p0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)V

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

.method private final e0(LC5/b;)V
    .locals 31
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/W$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->p:LA2/b;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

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
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$k;

    .line 16
    .line 17
    move-object/from16 v3, p1

    .line 18
    .line 19
    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$k;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    new-instance v15, LA2/a;

    .line 23
    .line 24
    sget v3, Le/l;->Fa:I

    .line 25
    .line 26
    invoke-virtual {v1, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    sget v3, Le/l;->Ea:I

    .line 31
    .line 32
    invoke-virtual {v1, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$l;

    .line 37
    .line 38
    invoke-direct {v6, v0, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$l;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LA7/f;)V

    .line 39
    .line 40
    .line 41
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$m;

    .line 42
    .line 43
    invoke-direct {v7, v0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$m;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)V

    .line 44
    .line 45
    .line 46
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$n;

    .line 47
    .line 48
    invoke-direct {v8, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$n;-><init>(LA7/f;)V

    .line 49
    .line 50
    .line 51
    const/16 v14, 0x3e0

    .line 52
    .line 53
    const/16 v16, 0x0

    .line 54
    .line 55
    const/4 v9, 0x0

    .line 56
    const/4 v10, 0x0

    .line 57
    const/4 v11, 0x0

    .line 58
    const/4 v12, 0x0

    .line 59
    const/4 v13, 0x0

    .line 60
    move-object v3, v15

    .line 61
    move-object/from16 v17, v15

    .line 62
    .line 63
    move-object/from16 v15, v16

    .line 64
    .line 65
    invoke-direct/range {v3 .. v15}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 66
    .line 67
    .line 68
    sget v3, Le/l;->Ga:I

    .line 69
    .line 70
    const/4 v4, 0x0

    .line 71
    new-array v5, v4, [Ljava/lang/Object;

    .line 72
    .line 73
    const/4 v6, 0x0

    .line 74
    if-nez v3, :cond_2

    .line 75
    .line 76
    move-object/from16 v19, v6

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    invoke-static {v5, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v1, v3, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    const/16 v4, 0x3f

    .line 88
    .line 89
    invoke-static {v3, v4}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    move-object/from16 v19, v3

    .line 94
    .line 95
    :goto_0
    sget v3, Le/l;->Ea:I

    .line 96
    .line 97
    invoke-virtual {v1, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 98
    .line 99
    .line 100
    move-result-object v20

    .line 101
    sget v26, Le/e;->e3:I

    .line 102
    .line 103
    new-instance v1, LA2/a;

    .line 104
    .line 105
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$o;

    .line 106
    .line 107
    invoke-direct {v3, v0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$o;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)V

    .line 108
    .line 109
    .line 110
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$p;

    .line 111
    .line 112
    invoke-direct {v4, v0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$p;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)V

    .line 113
    .line 114
    .line 115
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$q;

    .line 116
    .line 117
    invoke-direct {v5, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$q;-><init>(LA7/f;)V

    .line 118
    .line 119
    .line 120
    const/16 v29, 0x360

    .line 121
    .line 122
    const/16 v30, 0x0

    .line 123
    .line 124
    const/16 v24, 0x0

    .line 125
    .line 126
    const/16 v25, 0x0

    .line 127
    .line 128
    const/16 v27, 0x0

    .line 129
    .line 130
    const/16 v28, 0x0

    .line 131
    .line 132
    move-object/from16 v18, v1

    .line 133
    .line 134
    move-object/from16 v21, v3

    .line 135
    .line 136
    move-object/from16 v22, v4

    .line 137
    .line 138
    move-object/from16 v23, v5

    .line 139
    .line 140
    invoke-direct/range {v18 .. v30}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 141
    .line 142
    .line 143
    move-object/from16 v2, v17

    .line 144
    .line 145
    filled-new-array {v2, v1}, [LA2/a;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getParentFragment()Landroidx/fragment/app/Fragment;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    if-eqz v2, :cond_3

    .line 158
    .line 159
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    if-eqz v2, :cond_3

    .line 164
    .line 165
    new-instance v6, LA2/b;

    .line 166
    .line 167
    invoke-direct {v6, v2, v1}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 168
    .line 169
    .line 170
    :cond_3
    iput-object v6, v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->p:LA2/b;

    .line 171
    .line 172
    return-void
.end method

.method private final f0(Ljava/lang/String;Landroid/view/View;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$r;

    .line 9
    .line 10
    invoke-direct {v4, p0, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$r;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$s;

    .line 14
    .line 15
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$s;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)V

    .line 16
    .line 17
    .line 18
    const/16 v7, 0x20

    .line 19
    .line 20
    const/4 v8, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    move-object v0, p0

    .line 23
    move-object v2, p2

    .line 24
    move-object v3, p1

    .line 25
    invoke-static/range {v0 .. v8}, LB2/b;->d(LB2/a;Landroid/app/Activity;Landroid/view/View;Ljava/lang/String;Lt7/a;Lt7/a;Lt7/a;ILjava/lang/Object;)Ly4/d;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private final g0(Landroid/view/View;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/16 v7, 0x3c

    .line 9
    .line 10
    const/4 v8, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v2, p1

    .line 17
    invoke-static/range {v0 .. v8}, LB2/b;->b(LB2/a;Landroid/app/Activity;Landroid/view/View;IIILt7/a;ILjava/lang/Object;)Ly4/d;

    .line 18
    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public T()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->QuickActionsFirewallScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final V(J)Ljava/lang/String;
    .locals 12

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sub-long/2addr v0, p1

    .line 6
    const/16 p1, 0x3e8

    .line 7
    .line 8
    int-to-long p1, p1

    .line 9
    div-long/2addr v0, p1

    .line 10
    const/16 p1, 0x3c

    .line 11
    .line 12
    int-to-long p1, p1

    .line 13
    cmp-long v2, v0, p1

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-gez v2, :cond_0

    .line 17
    .line 18
    sget v5, Le/l;->Ca:I

    .line 19
    .line 20
    new-array v6, v3, [Ljava/lang/Object;

    .line 21
    .line 22
    const/4 v8, 0x4

    .line 23
    const/4 v9, 0x0

    .line 24
    const/4 v7, 0x0

    .line 25
    move-object v4, p0

    .line 26
    invoke-static/range {v4 .. v9}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/16 v2, 0xe10

    .line 32
    .line 33
    int-to-long v4, v2

    .line 34
    cmp-long v2, v0, v4

    .line 35
    .line 36
    if-gez v2, :cond_1

    .line 37
    .line 38
    sget v7, Le/l;->Da:I

    .line 39
    .line 40
    div-long/2addr v0, p1

    .line 41
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    const/4 v10, 0x4

    .line 50
    const/4 v11, 0x0

    .line 51
    const/4 v9, 0x0

    .line 52
    move-object v6, p0

    .line 53
    invoke-static/range {v6 .. v11}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const p1, 0x15180

    .line 59
    .line 60
    .line 61
    int-to-long p1, p1

    .line 62
    cmp-long p1, v0, p1

    .line 63
    .line 64
    if-gez p1, :cond_2

    .line 65
    .line 66
    sget v7, Le/l;->Ba:I

    .line 67
    .line 68
    div-long/2addr v0, v4

    .line 69
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    const/4 v10, 0x4

    .line 78
    const/4 v11, 0x0

    .line 79
    const/4 v9, 0x0

    .line 80
    move-object v6, p0

    .line 81
    invoke-static/range {v6 .. v11}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    goto :goto_0

    .line 86
    :cond_2
    const p1, 0x2a300

    .line 87
    .line 88
    .line 89
    int-to-long p1, p1

    .line 90
    cmp-long p1, v0, p1

    .line 91
    .line 92
    if-gez p1, :cond_3

    .line 93
    .line 94
    sget v5, Le/l;->Ia:I

    .line 95
    .line 96
    new-array v6, v3, [Ljava/lang/Object;

    .line 97
    .line 98
    const/4 v8, 0x4

    .line 99
    const/4 v9, 0x0

    .line 100
    const/4 v7, 0x0

    .line 101
    move-object v4, p0

    .line 102
    invoke-static/range {v4 .. v9}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    goto :goto_0

    .line 107
    :cond_3
    sget v1, Le/l;->qa:I

    .line 108
    .line 109
    new-array v2, v3, [Ljava/lang/Object;

    .line 110
    .line 111
    const/4 v4, 0x4

    .line 112
    const/4 v5, 0x0

    .line 113
    const/4 v3, 0x0

    .line 114
    move-object v0, p0

    .line 115
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    :goto_0
    return-object p1
.end method

.method public final W()LI2/W;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/W;

    .line 8
    .line 9
    return-object v0
.end method

.method public final X(Landroid/widget/TextView;I)V
    .locals 4

    .line 1
    if-lez p2, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "getContext(...)"

    .line 12
    .line 13
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget v2, Le/j;->d:I

    .line 17
    .line 18
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-static {v1, v2, p2, v0, v3}, Ly3/k;->c(Landroid/content/Context;III[Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    new-instance p2, Li2/C;

    .line 34
    .line 35
    invoke-direct {p2, p1, p0}, Li2/C;-><init>(Landroid/widget/TextView;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/16 p2, 0x8

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    new-instance p2, Li2/D;

    .line 48
    .line 49
    invoke-direct {p2}, Li2/D;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->T()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final h0(LI2/W$f;)Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;
    .locals 15

    .line 1
    invoke-virtual/range {p1 .. p1}, LI2/W$f;->d()LI2/W$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$f;->a:[I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 12
    .line 13
    packed-switch v0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    new-instance v0, Le7/l;

    .line 17
    .line 18
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :pswitch_0
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;

    .line 23
    .line 24
    sget v2, Le/e;->p3:I

    .line 25
    .line 26
    sget v3, Le/l;->ua:I

    .line 27
    .line 28
    sget v4, Le/l;->Aa:I

    .line 29
    .line 30
    sget v5, Le/l;->ta:I

    .line 31
    .line 32
    sget v6, Le/e;->D3:I

    .line 33
    .line 34
    invoke-virtual/range {p1 .. p1}, LI2/W$f;->c()LX4/a;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    move-object v1, v0

    .line 39
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;-><init>(IIIIILX4/a;)V

    .line 40
    .line 41
    .line 42
    goto/16 :goto_0

    .line 43
    .line 44
    :pswitch_1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;

    .line 45
    .line 46
    sget v9, Le/e;->G0:I

    .line 47
    .line 48
    sget v10, Le/l;->ua:I

    .line 49
    .line 50
    sget v11, Le/l;->za:I

    .line 51
    .line 52
    sget v12, Le/l;->ta:I

    .line 53
    .line 54
    sget v13, Le/e;->D3:I

    .line 55
    .line 56
    invoke-virtual/range {p1 .. p1}, LI2/W$f;->c()LX4/a;

    .line 57
    .line 58
    .line 59
    move-result-object v14

    .line 60
    move-object v8, v0

    .line 61
    invoke-direct/range {v8 .. v14}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;-><init>(IIIIILX4/a;)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :pswitch_2
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;

    .line 67
    .line 68
    sget v2, Le/e;->G0:I

    .line 69
    .line 70
    sget v3, Le/l;->ua:I

    .line 71
    .line 72
    sget v4, Le/l;->za:I

    .line 73
    .line 74
    sget v5, Le/l;->ra:I

    .line 75
    .line 76
    sget v6, Le/e;->D3:I

    .line 77
    .line 78
    invoke-virtual/range {p1 .. p1}, LI2/W$f;->c()LX4/a;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    move-object v1, v0

    .line 83
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;-><init>(IIIIILX4/a;)V

    .line 84
    .line 85
    .line 86
    goto/16 :goto_0

    .line 87
    .line 88
    :pswitch_3
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;

    .line 89
    .line 90
    sget v9, Le/e;->p3:I

    .line 91
    .line 92
    sget v10, Le/l;->ua:I

    .line 93
    .line 94
    sget v11, Le/l;->Aa:I

    .line 95
    .line 96
    sget v12, Le/l;->ra:I

    .line 97
    .line 98
    sget v13, Le/e;->D3:I

    .line 99
    .line 100
    invoke-virtual/range {p1 .. p1}, LI2/W$f;->c()LX4/a;

    .line 101
    .line 102
    .line 103
    move-result-object v14

    .line 104
    move-object v8, v0

    .line 105
    invoke-direct/range {v8 .. v14}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;-><init>(IIIIILX4/a;)V

    .line 106
    .line 107
    .line 108
    goto/16 :goto_0

    .line 109
    .line 110
    :pswitch_4
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;

    .line 111
    .line 112
    sget v2, Le/e;->E0:I

    .line 113
    .line 114
    sget v3, Le/l;->Ha:I

    .line 115
    .line 116
    sget v4, Le/l;->xa:I

    .line 117
    .line 118
    sget v5, Le/l;->va:I

    .line 119
    .line 120
    sget v6, Le/e;->E3:I

    .line 121
    .line 122
    invoke-virtual/range {p1 .. p1}, LI2/W$f;->c()LX4/a;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    move-object v1, v0

    .line 127
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;-><init>(IIIIILX4/a;)V

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :pswitch_5
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;

    .line 132
    .line 133
    sget v9, Le/e;->n3:I

    .line 134
    .line 135
    sget v10, Le/l;->Ha:I

    .line 136
    .line 137
    sget v11, Le/l;->ya:I

    .line 138
    .line 139
    sget v12, Le/l;->va:I

    .line 140
    .line 141
    sget v13, Le/e;->E3:I

    .line 142
    .line 143
    invoke-virtual/range {p1 .. p1}, LI2/W$f;->c()LX4/a;

    .line 144
    .line 145
    .line 146
    move-result-object v14

    .line 147
    move-object v8, v0

    .line 148
    invoke-direct/range {v8 .. v14}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;-><init>(IIIIILX4/a;)V

    .line 149
    .line 150
    .line 151
    goto :goto_0

    .line 152
    :pswitch_6
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;

    .line 153
    .line 154
    sget v2, Le/e;->G0:I

    .line 155
    .line 156
    sget v3, Le/l;->ua:I

    .line 157
    .line 158
    sget v4, Le/l;->za:I

    .line 159
    .line 160
    sget v5, Le/l;->sa:I

    .line 161
    .line 162
    sget v6, Le/e;->D3:I

    .line 163
    .line 164
    invoke-virtual/range {p1 .. p1}, LI2/W$f;->c()LX4/a;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    move-object v1, v0

    .line 169
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;-><init>(IIIIILX4/a;)V

    .line 170
    .line 171
    .line 172
    goto :goto_0

    .line 173
    :pswitch_7
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;

    .line 174
    .line 175
    sget v9, Le/e;->p3:I

    .line 176
    .line 177
    sget v10, Le/l;->ua:I

    .line 178
    .line 179
    sget v11, Le/l;->Aa:I

    .line 180
    .line 181
    sget v12, Le/l;->sa:I

    .line 182
    .line 183
    sget v13, Le/e;->D3:I

    .line 184
    .line 185
    invoke-virtual/range {p1 .. p1}, LI2/W$f;->c()LX4/a;

    .line 186
    .line 187
    .line 188
    move-result-object v14

    .line 189
    move-object v8, v0

    .line 190
    invoke-direct/range {v8 .. v14}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;-><init>(IIIIILX4/a;)V

    .line 191
    .line 192
    .line 193
    goto :goto_0

    .line 194
    :pswitch_8
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;

    .line 195
    .line 196
    sget v2, Le/e;->E0:I

    .line 197
    .line 198
    sget v3, Le/l;->Ha:I

    .line 199
    .line 200
    sget v4, Le/l;->xa:I

    .line 201
    .line 202
    sget v5, Le/l;->wa:I

    .line 203
    .line 204
    sget v6, Le/e;->E3:I

    .line 205
    .line 206
    invoke-virtual/range {p1 .. p1}, LI2/W$f;->c()LX4/a;

    .line 207
    .line 208
    .line 209
    move-result-object v7

    .line 210
    move-object v1, v0

    .line 211
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;-><init>(IIIIILX4/a;)V

    .line 212
    .line 213
    .line 214
    goto :goto_0

    .line 215
    :pswitch_9
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;

    .line 216
    .line 217
    sget v9, Le/e;->n3:I

    .line 218
    .line 219
    sget v10, Le/l;->Ha:I

    .line 220
    .line 221
    sget v11, Le/l;->ya:I

    .line 222
    .line 223
    sget v12, Le/l;->wa:I

    .line 224
    .line 225
    sget v13, Le/e;->E3:I

    .line 226
    .line 227
    invoke-virtual/range {p1 .. p1}, LI2/W$f;->c()LX4/a;

    .line 228
    .line 229
    .line 230
    move-result-object v14

    .line 231
    move-object v8, v0

    .line 232
    invoke-direct/range {v8 .. v14}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;-><init>(IIIIILX4/a;)V

    .line 233
    .line 234
    .line 235
    :goto_0
    return-object v0

    .line 236
    nop

    .line 237
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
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
    sget p3, Le/g;->S0:I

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
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->o:LN4/Q;

    .line 3
    .line 4
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->p:LA2/b;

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->p:LA2/b;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->W()LI2/W;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LI2/W;->z()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 13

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
    iget-object p2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->q:Lg5/q;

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
    sget p2, Le/f;->U7:I

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    move-object v5, p2

    .line 34
    check-cast v5, Landroidx/recyclerview/widget/RecyclerView;

    .line 35
    .line 36
    sget p2, Le/f;->z8:I

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    move-object v6, p2

    .line 43
    check-cast v6, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 44
    .line 45
    sget p2, Le/f;->u7:I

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
    check-cast v8, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 53
    .line 54
    sget p2, Le/f;->V6:I

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    move-object v11, p2

    .line 61
    check-cast v11, Landroid/widget/TextView;

    .line 62
    .line 63
    sget p2, Le/f;->w8:I

    .line 64
    .line 65
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    move-object v9, p2

    .line 70
    check-cast v9, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 71
    .line 72
    sget p2, Le/f;->k2:I

    .line 73
    .line 74
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    move-object v12, p2

    .line 79
    check-cast v12, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 80
    .line 81
    sget p2, Le/f;->m2:I

    .line 82
    .line 83
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    move-object v10, p2

    .line 88
    check-cast v10, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 89
    .line 90
    sget p2, Le/f;->V5:I

    .line 91
    .line 92
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    move-object v3, p2

    .line 97
    check-cast v3, Landroid/widget/ImageView;

    .line 98
    .line 99
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    const/4 v0, 0x0

    .line 104
    if-eqz p2, :cond_1

    .line 105
    .line 106
    const-string v2, "search query"

    .line 107
    .line 108
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    if-eqz p2, :cond_1

    .line 113
    .line 114
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    if-eqz v4, :cond_0

    .line 119
    .line 120
    invoke-virtual {v4, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    :cond_0
    move-object v7, p2

    .line 124
    goto :goto_0

    .line 125
    :cond_1
    move-object v7, v0

    .line 126
    :goto_0
    sget p2, Le/f;->i7:I

    .line 127
    .line 128
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->b0(Landroid/view/View;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->W()LI2/W;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {p1}, LI2/W;->v()Lg5/l;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    const-string v1, "getViewLifecycleOwner(...)"

    .line 151
    .line 152
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;

    .line 156
    .line 157
    move-object v2, v1

    .line 158
    move-object v4, p0

    .line 159
    invoke-direct/range {v2 .. v12}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;-><init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/lang/String;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/widget/TextView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V

    .line 160
    .line 161
    .line 162
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$h;

    .line 163
    .line 164
    invoke-direct {v2, v1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$h;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1, p2, v2}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->W()LI2/W;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    const/4 p2, 0x1

    .line 175
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    return-void
.end method
