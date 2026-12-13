.class public final Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;
.super LP1/j;
.source "AppRulesFragment.kt"

# interfaces
.implements LB2/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$a;,
        Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;,
        Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$c;,
        Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$d;,
        Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;,
        Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$f;,
        Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$g;,
        Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$h;,
        Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$i;,
        Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$j;,
        Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$k;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00f0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0018\u00002\u00020\u00012\u00020\u0002:\ntuvwxyz{|}B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\r\u001a\u00020\u00072\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0004J\u001d\u0010\u0011\u001a\u00020\u00102\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"H\u0003\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010&\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"H\u0003\u00a2\u0006\u0004\u0008&\u0010%J\u0017\u0010\'\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"H\u0003\u00a2\u0006\u0004\u0008\'\u0010%J\u0017\u0010(\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"H\u0003\u00a2\u0006\u0004\u0008(\u0010%J\u0017\u0010)\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"H\u0003\u00a2\u0006\u0004\u0008)\u0010%JK\u00102\u001a\u000601R\u00020\u0000*\u0008\u0012\u0004\u0012\u00020+0*2\u0006\u0010-\u001a\u00020,2\u001c\u0008\u0002\u00100\u001a\u0016\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020+0*\u0012\u0004\u0012\u00020/\u0018\u00010.2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u00082\u00103J=\u00106\u001a\u000605R\u00020\u0000*\u0002042\u001c\u0008\u0002\u00100\u001a\u0016\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020+0*\u0012\u0004\u0012\u00020/\u0018\u00010.2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u00086\u00107JI\u0010B\u001a\u00020\u0007\" \u0008\u0000\u0010&*\u00020\u0015*\u000208*\u000209*\u00020:*\u00020;*\u00020<*\u00020=2\u0006\u0010>\u001a\u00028\u00002\u0006\u0010?\u001a\u00020/2\u0006\u0010A\u001a\u00020@H\u0002\u00a2\u0006\u0004\u0008B\u0010CJ\u001f\u0010E\u001a\u00020\u00072\u0006\u0010D\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008E\u0010FJ\u0017\u0010G\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008G\u0010HJ-\u0010O\u001a\u0004\u0018\u00010\u00152\u0006\u0010J\u001a\u00020I2\u0008\u0010L\u001a\u0004\u0018\u00010K2\u0008\u0010N\u001a\u0004\u0018\u00010MH\u0016\u00a2\u0006\u0004\u0008O\u0010PJ!\u0010Q\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00152\u0008\u0010N\u001a\u0004\u0018\u00010MH\u0016\u00a2\u0006\u0004\u0008Q\u0010RJ\u000f\u0010T\u001a\u00020SH\u0016\u00a2\u0006\u0004\u0008T\u0010UJ\u000f\u0010V\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008V\u0010\u0004J\u000f\u0010W\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008W\u0010\u0004J\u000f\u0010X\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008X\u0010\u0004R\'\u0010_\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020Z0Y8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008[\u0010\\\u001a\u0004\u0008]\u0010^R\u001b\u0010d\u001a\u00020`8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008a\u0010\\\u001a\u0004\u0008b\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008f\u0010gR\u0018\u0010k\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008i\u0010jR\u0016\u0010o\u001a\u00020l8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008m\u0010nR\u0016\u0010s\u001a\u00020p8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008q\u0010r\u00a8\u0006~"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;",
        "LP1/j;",
        "LB2/a;",
        "<init>",
        "()V",
        "Landroid/widget/ImageView;",
        "option",
        "Le7/E;",
        "e0",
        "(Landroid/widget/ImageView;)V",
        "LC5/a;",
        "LI2/B$f;",
        "configurationHolder",
        "h0",
        "(LC5/a;)V",
        "j0",
        "LN4/Q;",
        "g0",
        "(LC5/a;)LN4/Q;",
        "LX4/a;",
        "colorStrategy",
        "Landroid/view/View;",
        "sourceView",
        "i0",
        "(LX4/a;Landroid/view/View;)V",
        "screenColorStrategy",
        "",
        "trafficFilteringAllowed",
        "a0",
        "(LX4/a;Z)LX4/a;",
        "",
        "uid",
        "c0",
        "(I)V",
        "Li2/j;",
        "iconState",
        "W",
        "(Li2/j;)I",
        "T",
        "X",
        "U",
        "V",
        "",
        "Lh/d$d;",
        "Ly4/b;",
        "dialog",
        "Lkotlin/Function1;",
        "",
        "getCustomLabel",
        "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;",
        "o0",
        "(Ljava/util/List;Ly4/b;Lkotlin/jvm/functions/Function1;LX4/a;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;",
        "LI2/B$c;",
        "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;",
        "m0",
        "(LI2/B$c;Lkotlin/jvm/functions/Function1;LX4/a;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;",
        "Lp5/g;",
        "Lp5/k;",
        "Lp5/n;",
        "Lp5/h;",
        "Lp5/f;",
        "Lp5/j;",
        "view",
        "label",
        "LI2/B$g;",
        "firewallAppSettings",
        "d0",
        "(Landroid/view/View;Ljava/lang/String;LI2/B$g;)V",
        "privacyUrl",
        "k0",
        "(Ljava/lang/String;Landroid/view/View;)V",
        "l0",
        "(Landroid/view/View;)V",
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
        "Y",
        "()Lz/e;",
        "onResume",
        "onPause",
        "onDestroyView",
        "Lx5/n;",
        "LE5/b;",
        "m",
        "Le7/g;",
        "Z",
        "()Lx5/n;",
        "iconCache",
        "LI2/B;",
        "n",
        "b0",
        "()LI2/B;",
        "vm",
        "LA2/b;",
        "o",
        "LA2/b;",
        "transitiveWarningHandler",
        "p",
        "LN4/Q;",
        "assistant",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "q",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "r",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "preloader",
        "a",
        "b",
        "c",
        "d",
        "e",
        "f",
        "g",
        "h",
        "i",
        "j",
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

.field public o:LA2/b;

.field public p:LN4/Q;

.field public q:Landroidx/recyclerview/widget/RecyclerView;

.field public r:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;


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
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$w;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$w;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->m:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$x;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$x;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$y;

    .line 24
    .line 25
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$y;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 26
    .line 27
    .line 28
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 29
    .line 30
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$z;

    .line 31
    .line 32
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$z;-><init>(Lt7/a;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const-class v3, LI2/B;

    .line 40
    .line 41
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$A;

    .line 46
    .line 47
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$A;-><init>(Le7/g;)V

    .line 48
    .line 49
    .line 50
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$B;

    .line 51
    .line 52
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$B;-><init>(Lt7/a;Le7/g;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->n:Le7/g;

    .line 60
    .line 61
    return-void
.end method

.method public static synthetic B(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->f0(LL4/b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->p:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)Lx5/n;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->Z()Lx5/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->q:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;Z)LX4/a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->a0(LX4/a;Z)LX4/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)LA2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->o:LA2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)LI2/B;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->b0()LI2/B;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->c0(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->p:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Landroid/view/View;Ljava/lang/String;LI2/B$g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->d0(Landroid/view/View;Ljava/lang/String;LI2/B$g;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LC5/a;)LN4/Q;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->g0(LC5/a;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LC5/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->h0(LC5/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic P(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->i0(LX4/a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Q(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->j0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic R(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->k0(Ljava/lang/String;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic S(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->l0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final Z()Lx5/n;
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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->m:Le7/g;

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

.method private final e0(Landroid/widget/ImageView;)V
    .locals 2

    .line 1
    sget v0, Le/h;->f:I

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$n;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$n;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Landroid/widget/ImageView;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0, v1}, LL4/f;->a(Landroid/view/View;ILkotlin/jvm/functions/Function1;)LL4/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Li2/a;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Li2/a;-><init>(LL4/b;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private static final f0(LL4/b;Landroid/view/View;)V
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

.method private final j0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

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
    new-instance v1, La5/h;

    .line 9
    .line 10
    invoke-direct {v1, v0}, La5/h;-><init>(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    sget v0, Le/l;->T8:I

    .line 14
    .line 15
    invoke-virtual {v1, v0}, La5/b;->r(I)La5/b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, La5/h;

    .line 20
    .line 21
    const/4 v1, -0x1

    .line 22
    invoke-virtual {v0, v1}, La5/b;->k(I)La5/b;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, La5/h;

    .line 27
    .line 28
    invoke-virtual {v0}, La5/b;->y()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private final k0(Ljava/lang/String;Landroid/view/View;)V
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
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$u;

    .line 9
    .line 10
    invoke-direct {v4, p0, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$u;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$v;

    .line 14
    .line 15
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$v;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)V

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

.method private final l0(Landroid/view/View;)V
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

.method public static synthetic n0(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LI2/B$c;Lkotlin/jvm/functions/Function1;LX4/a;ILjava/lang/Object;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->m0(LI2/B$c;Lkotlin/jvm/functions/Function1;LX4/a;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic p0(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ljava/util/List;Ly4/b;Lkotlin/jvm/functions/Function1;LX4/a;ILjava/lang/Object;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->o0(Ljava/util/List;Ly4/b;Lkotlin/jvm/functions/Function1;LX4/a;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final T(Li2/j;)I
    .locals 1
    .annotation build Landroidx/annotation/DrawableRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$k;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    sget p1, Le/e;->F0:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Le7/l;

    .line 25
    .line 26
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    sget p1, Le/e;->H0:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    sget p1, Le/e;->E0:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    sget p1, Le/e;->G0:I

    .line 37
    .line 38
    :goto_0
    return p1
.end method

.method public final U(Li2/j;)I
    .locals 1
    .annotation build Landroidx/annotation/DrawableRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$k;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    sget p1, Le/e;->B0:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Le7/l;

    .line 25
    .line 26
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    sget p1, Le/e;->D0:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    sget p1, Le/e;->A0:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    sget p1, Le/e;->C0:I

    .line 37
    .line 38
    :goto_0
    return p1
.end method

.method public final V(Li2/j;)I
    .locals 1
    .annotation build Landroidx/annotation/DrawableRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$k;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    sget p1, Le/e;->u2:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Le7/l;

    .line 25
    .line 26
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    sget p1, Le/e;->w2:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    sget p1, Le/e;->t2:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    sget p1, Le/e;->v2:I

    .line 37
    .line 38
    :goto_0
    return p1
.end method

.method public final W(Li2/j;)I
    .locals 1
    .annotation build Landroidx/annotation/DrawableRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$k;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    sget p1, Le/e;->o3:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Le7/l;

    .line 25
    .line 26
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    sget p1, Le/e;->q3:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    sget p1, Le/e;->n3:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    sget p1, Le/e;->p3:I

    .line 37
    .line 38
    :goto_0
    return p1
.end method

.method public final X(Li2/j;)I
    .locals 1
    .annotation build Landroidx/annotation/DrawableRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$k;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    sget p1, Le/e;->k3:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Le7/l;

    .line 25
    .line 26
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    sget p1, Le/e;->m3:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    sget p1, Le/e;->j3:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    sget p1, Le/e;->l3:I

    .line 37
    .line 38
    :goto_0
    return p1
.end method

.method public Y()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->CustomFirewallRulesScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final a0(LX4/a;Z)LX4/a;
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    sget-object p1, LX4/a;->GrayedOut:LX4/a;

    .line 5
    .line 6
    :goto_0
    return-object p1
.end method

.method public final b0()LI2/B;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/B;

    .line 8
    .line 9
    return-object v0
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->Y()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final c0(I)V
    .locals 3

    .line 1
    sget v0, Le/f;->t:I

    .line 2
    .line 3
    new-instance v1, Landroid/os/Bundle;

    .line 4
    .line 5
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "app_uid_key"

    .line 9
    .line 10
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Le7/E;->a:Le7/E;

    .line 14
    .line 15
    invoke-virtual {p0, v0, v1}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final d0(Landroid/view/View;Ljava/lang/String;LI2/B$g;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ":",
            "Lp5/g;",
            ":",
            "Lp5/k;",
            ":",
            "Lp5/n;",
            ":",
            "Lp5/h;",
            ":",
            "Lp5/f;",
            ":",
            "Lp5/j;",
            ">(TT;",
            "Ljava/lang/String;",
            "LI2/B$g;",
            ")V"
        }
    .end annotation

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lp5/j;

    .line 3
    .line 4
    invoke-interface {v0, p2}, Lp5/j;->setMiddleTitle(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    move-object p2, p1

    .line 8
    check-cast p2, Lp5/g;

    .line 9
    .line 10
    invoke-virtual {p3}, LI2/B$g;->d()Li2/j;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->W(Li2/j;)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x2

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-static {p2, v0, v1, v2, v3}, Lp5/g$a;->a(Lp5/g;IZILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    move-object p2, p1

    .line 25
    check-cast p2, Lp5/k;

    .line 26
    .line 27
    invoke-virtual {p3}, LI2/B$g;->e()Li2/j;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->X(Li2/j;)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-static {p2, v0, v1, v2, v3}, Lp5/k$a;->a(Lp5/k;IZILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    move-object p2, p1

    .line 39
    check-cast p2, Lp5/n;

    .line 40
    .line 41
    invoke-virtual {p3}, LI2/B$g;->a()Li2/j;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->T(Li2/j;)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-static {p2, v0, v1, v2, v3}, Lp5/n$a;->a(Lp5/n;IZILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    move-object p2, p1

    .line 53
    check-cast p2, Lp5/h;

    .line 54
    .line 55
    invoke-virtual {p3}, LI2/B$g;->b()Li2/j;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->U(Li2/j;)I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    invoke-static {p2, v0, v1, v2, v3}, Lp5/h$a;->a(Lp5/h;IZILjava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    check-cast p1, Lp5/f;

    .line 67
    .line 68
    invoke-virtual {p3}, LI2/B$g;->c()Li2/j;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->V(Li2/j;)I

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    invoke-static {p1, p2, v1, v2, v3}, Lp5/f$a;->a(Lp5/f;IZILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final g0(LC5/a;)LN4/Q;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/a<",
            "LI2/B$f;",
            ">;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->q:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const-string v0, "recyclerView"

    .line 7
    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    move-object v0, v1

    .line 12
    :cond_0
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o;

    .line 13
    .line 14
    invoke-direct {v2, p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LC5/a;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-static {v0, v1, v2, p1, v1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final h0(LC5/a;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/a<",
            "LI2/B$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->o:LA2/b;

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
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$p;

    .line 16
    .line 17
    move-object/from16 v3, p1

    .line 18
    .line 19
    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$p;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    new-instance v16, LA2/a;

    .line 23
    .line 24
    sget v3, Le/l;->X8:I

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    new-array v5, v4, [Ljava/lang/Object;

    .line 28
    .line 29
    const/16 v17, 0x0

    .line 30
    .line 31
    if-nez v3, :cond_2

    .line 32
    .line 33
    move-object/from16 v4, v17

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-static {v5, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v1, v3, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const/16 v4, 0x3f

    .line 45
    .line 46
    invoke-static {v3, v4}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    move-object v4, v3

    .line 51
    :goto_0
    sget v3, Le/l;->W8:I

    .line 52
    .line 53
    invoke-virtual {v1, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$q;

    .line 58
    .line 59
    invoke-direct {v6, v2, v0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$q;-><init>(LA7/f;Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)V

    .line 60
    .line 61
    .line 62
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$r;

    .line 63
    .line 64
    invoke-direct {v7, v0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$r;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)V

    .line 65
    .line 66
    .line 67
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$s;

    .line 68
    .line 69
    invoke-direct {v8, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$s;-><init>(LA7/f;)V

    .line 70
    .line 71
    .line 72
    const/16 v14, 0x3e0

    .line 73
    .line 74
    const/4 v15, 0x0

    .line 75
    const/4 v9, 0x0

    .line 76
    const/4 v10, 0x0

    .line 77
    const/4 v11, 0x0

    .line 78
    const/4 v12, 0x0

    .line 79
    const/4 v13, 0x0

    .line 80
    move-object/from16 v3, v16

    .line 81
    .line 82
    invoke-direct/range {v3 .. v15}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 83
    .line 84
    .line 85
    invoke-static/range {v16 .. v16}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getParentFragment()Landroidx/fragment/app/Fragment;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    if-eqz v2, :cond_3

    .line 94
    .line 95
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    if-eqz v2, :cond_3

    .line 100
    .line 101
    new-instance v3, LA2/b;

    .line 102
    .line 103
    invoke-direct {v3, v2, v1}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_3
    move-object/from16 v3, v17

    .line 108
    .line 109
    :goto_1
    iput-object v3, v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->o:LA2/b;

    .line 110
    .line 111
    return-void
.end method

.method public final i0(LX4/a;Landroid/view/View;)V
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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->b0()LI2/B;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, LI2/B;->v()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->b0()LI2/B;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, LI2/B;->u()Ljava/util/Map;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t;

    .line 25
    .line 26
    invoke-direct {v4, v1, p0, p1, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t;-><init>(Ljava/util/List;Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;Ljava/util/Map;)V

    .line 27
    .line 28
    .line 29
    const/4 v5, 0x4

    .line 30
    const/4 v6, 0x0

    .line 31
    const-string v1, "Add a new firewall app rule"

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    move-object v3, p2

    .line 35
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final m0(LI2/B$c;Lkotlin/jvm/functions/Function1;LX4/a;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/B$c;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Lh/d$d;",
            ">;",
            "Ljava/lang/String;",
            ">;",
            "LX4/a;",
            ")",
            "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, LI2/B$c;->a()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/String;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    move-object v4, v0

    .line 19
    goto :goto_2

    .line 20
    :cond_1
    :goto_1
    invoke-virtual/range {p1 .. p1}, LI2/B$c;->a()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v0, v1}, Lg/b;->a(Ljava/util/List;Landroid/content/Context;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_0

    .line 33
    :goto_2
    new-instance v0, LC5/b;

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-direct {v0, v2, v1, v2}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual/range {p1 .. p1}, LI2/B$c;->d()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    invoke-virtual/range {p1 .. p1}, LI2/B$c;->b()LI2/B$g;

    .line 45
    .line 46
    .line 47
    move-result-object v12

    .line 48
    invoke-virtual/range {p1 .. p1}, LI2/B$c;->a()Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    new-instance v13, Ljava/util/ArrayList;

    .line 53
    .line 54
    const/16 v2, 0xa

    .line 55
    .line 56
    invoke-static {v1, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-direct {v13, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 61
    .line 62
    .line 63
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_2

    .line 72
    .line 73
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    check-cast v2, Lh/d$d;

    .line 78
    .line 79
    new-instance v14, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$g;

    .line 80
    .line 81
    invoke-virtual {v2}, Lh/d$d;->a()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    invoke-virtual {v2}, Lh/d$d;->b()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    invoke-virtual {v2}, Lh/d$d;->c()I

    .line 90
    .line 91
    .line 92
    move-result v9

    .line 93
    move-object v5, v14

    .line 94
    move-object v6, p0

    .line 95
    move-object v10, v0

    .line 96
    move-object/from16 v11, p3

    .line 97
    .line 98
    invoke-direct/range {v5 .. v11}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$g;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ljava/lang/String;Ljava/lang/String;ILC5/b;LX4/a;)V

    .line 99
    .line 100
    .line 101
    invoke-interface {v13, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_2
    invoke-virtual/range {p1 .. p1}, LI2/B$c;->c()Z

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;

    .line 110
    .line 111
    move-object v1, v9

    .line 112
    move-object v2, p0

    .line 113
    move-object v5, v12

    .line 114
    move-object v6, v13

    .line 115
    move-object/from16 v8, p3

    .line 116
    .line 117
    invoke-direct/range {v1 .. v8}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILjava/lang/String;LI2/B$g;Ljava/util/List;ZLX4/a;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v9}, LC5/b;->e(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    return-object v9
.end method

.method public final o0(Ljava/util/List;Ly4/b;Lkotlin/jvm/functions/Function1;LX4/a;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lh/d$d;",
            ">;",
            "Ly4/b;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Lh/d$d;",
            ">;",
            "Ljava/lang/String;",
            ">;",
            "LX4/a;",
            ")",
            "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/lang/String;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    move-object v5, v1

    .line 17
    goto :goto_2

    .line 18
    :cond_1
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v0, v1}, Lg/b;->a(Ljava/util/List;Landroid/content/Context;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    goto :goto_0

    .line 27
    :goto_2
    new-instance v1, LC5/b;

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    const/4 v3, 0x0

    .line 31
    invoke-direct {v1, v3, v2, v3}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 32
    .line 33
    .line 34
    invoke-static/range {p1 .. p1}, Lf7/q;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Lh/d$d;

    .line 39
    .line 40
    invoke-virtual {v2}, Lh/d$d;->c()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    new-instance v13, LC5/a;

    .line 45
    .line 46
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 47
    .line 48
    invoke-direct {v13, v2}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance v14, Ljava/util/ArrayList;

    .line 52
    .line 53
    const/16 v2, 0xa

    .line 54
    .line 55
    invoke-static {v0, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    invoke-direct {v14, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 60
    .line 61
    .line 62
    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_2

    .line 71
    .line 72
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Lh/d$d;

    .line 77
    .line 78
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$f;

    .line 79
    .line 80
    invoke-virtual {v2}, Lh/d$d;->a()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    invoke-virtual {v2}, Lh/d$d;->b()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v9

    .line 88
    invoke-virtual {v2}, Lh/d$d;->c()I

    .line 89
    .line 90
    .line 91
    move-result v10

    .line 92
    move-object v6, v3

    .line 93
    move-object v7, p0

    .line 94
    move-object v11, v1

    .line 95
    move-object/from16 v12, p4

    .line 96
    .line 97
    invoke-direct/range {v6 .. v12}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$f;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ljava/lang/String;Ljava/lang/String;ILC5/b;LX4/a;)V

    .line 98
    .line 99
    .line 100
    invoke-interface {v14, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_2
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;

    .line 105
    .line 106
    move-object v2, v0

    .line 107
    move-object v3, p0

    .line 108
    move-object v6, v13

    .line 109
    move-object v7, v14

    .line 110
    move-object/from16 v8, p2

    .line 111
    .line 112
    move-object/from16 v9, p4

    .line 113
    .line 114
    invoke-direct/range {v2 .. v9}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILjava/lang/String;LC5/a;Ljava/util/List;Ly4/b;LX4/a;)V

    .line 115
    .line 116
    .line 117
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
    sget p3, Le/g;->P0:I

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->p:LN4/Q;

    .line 3
    .line 4
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 5
    .line 6
    .line 7
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->o:LA2/b;

    .line 8
    .line 9
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->o:LA2/b;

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
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->b0()LI2/B;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LI2/B;->r()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 6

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
    sget v0, Le/f;->V5:I

    .line 18
    .line 19
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/widget/ImageView;

    .line 24
    .line 25
    sget v1, Le/f;->i7:I

    .line 26
    .line 27
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Landroid/widget/ImageView;

    .line 32
    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-direct {p0, v1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->e0(Landroid/widget/ImageView;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 39
    .line 40
    sget v2, Le/f;->l2:I

    .line 41
    .line 42
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-static {v1, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-static {v2}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    sget v3, Le/f;->V5:I

    .line 59
    .line 60
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    sget v4, Le/f;->z9:I

    .line 65
    .line 66
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    sget v5, Le/f;->m9:I

    .line 71
    .line 72
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    filled-new-array {v3, v4, v5}, [Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {v3}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-static {v1, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-static {v1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {p2, v2, v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 93
    .line 94
    .line 95
    sget v1, Le/f;->U7:I

    .line 96
    .line 97
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    const-string v2, "findViewById(...)"

    .line 102
    .line 103
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    .line 107
    .line 108
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->q:Landroidx/recyclerview/widget/RecyclerView;

    .line 109
    .line 110
    sget v1, Le/f;->u7:I

    .line 111
    .line 112
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 120
    .line 121
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 122
    .line 123
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->b0()LI2/B;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p1}, LI2/B;->l()Lg5/l;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    const-string v2, "getViewLifecycleOwner(...)"

    .line 136
    .line 137
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$l;

    .line 141
    .line 142
    invoke-direct {v2, p0, v0, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$l;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 143
    .line 144
    .line 145
    new-instance p2, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$m;

    .line 146
    .line 147
    invoke-direct {p2, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$m;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1, v1, p2}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->b0()LI2/B;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    const/4 p2, 0x1

    .line 158
    const/4 v0, 0x0

    .line 159
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    return-void
.end method
