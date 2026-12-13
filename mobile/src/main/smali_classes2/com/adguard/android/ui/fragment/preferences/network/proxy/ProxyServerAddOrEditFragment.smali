.class public final Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;
.super LP1/j;
.source "ProxyServerAddOrEditFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$a;,
        Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;,
        Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$c;,
        Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$d;,
        Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0018\u0000 m2\u00020\u0001:\u0004nopqB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0003J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u0016H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u0013H\u0002\u00a2\u0006\u0004\u0008#\u0010\u0015J\u000f\u0010$\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008$\u0010\u0003J\u0017\u0010\'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%H\u0002\u00a2\u0006\u0004\u0008\'\u0010(JE\u0010-\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010!*\u00020%2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00028\u00000)2\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010*0)H\u0002\u00a2\u0006\u0004\u0008-\u0010.J\u001b\u00101\u001a\u00020\u000e*\u00020\n2\u0006\u00100\u001a\u00020/H\u0002\u00a2\u0006\u0004\u00081\u00102J%\u00106\u001a\u00020%*\u00020\n2\u0006\u00104\u001a\u0002032\u0008\u00105\u001a\u0004\u0018\u00010*H\u0002\u00a2\u0006\u0004\u00086\u00107J%\u00109\u001a\u000208*\u00020\n2\u0006\u00104\u001a\u0002032\u0008\u00105\u001a\u0004\u0018\u00010\u001fH\u0002\u00a2\u0006\u0004\u00089\u0010:J\u0013\u0010;\u001a\u00020\u000e*\u00020\nH\u0002\u00a2\u0006\u0004\u0008;\u0010<J\u0013\u0010=\u001a\u00020\u000e*\u00020%H\u0002\u00a2\u0006\u0004\u0008=\u0010(J\u0013\u0010>\u001a\u00020\u000e*\u00020\nH\u0002\u00a2\u0006\u0004\u0008>\u0010<R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008@\u0010A\u001a\u0004\u0008B\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010IR\u0018\u0010P\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008O\u0010IR\u0018\u0010R\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Q\u0010IR\u0018\u0010U\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u0018\u0010W\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008V\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008X\u0010TR\u0018\u0010[\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Z\u0010TR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008]\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010^R\u0018\u0010c\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008b\u0010^R\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008e\u0010fR\u0018\u0010i\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008h\u0010IR\u0018\u0010l\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008j\u0010k\u00a8\u0006r"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;",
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
        "onResume",
        "onDestroyView",
        "LI0/c;",
        "O",
        "()LI0/c;",
        "LC5/b;",
        "LS2/f$a;",
        "configurationHolder",
        "Z",
        "(Landroid/view/View;LC5/b;)V",
        "LS2/f$b;",
        "result",
        "b0",
        "(LS2/f$b;)V",
        "",
        "enabled",
        "T",
        "(Z)V",
        "P",
        "R",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "input",
        "c0",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V",
        "Lkotlin/Function1;",
        "",
        "converter",
        "cleverValidator",
        "d0",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;",
        "proxyType",
        "S",
        "(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;)V",
        "",
        "id",
        "value",
        "M",
        "(Landroid/view/View;ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;",
        "N",
        "(Landroid/view/View;ILjava/lang/Boolean;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;",
        "U",
        "(Landroid/view/View;)V",
        "Y",
        "a0",
        "LS2/f;",
        "m",
        "Le7/g;",
        "Q",
        "()LS2/f;",
        "vm",
        "n",
        "LI0/c;",
        "currentProxy",
        "o",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "nameInput",
        "p",
        "hostInput",
        "q",
        "portInput",
        "r",
        "usernameInput",
        "s",
        "passwordInput",
        "t",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;",
        "filterDnsRequestsSwitch",
        "u",
        "trustAnyCertHttpsSwitch",
        "v",
        "udpThroughSocks5Switch",
        "w",
        "useFakeDnsSwitch",
        "Landroid/widget/Button;",
        "x",
        "Landroid/widget/Button;",
        "checkConnectionButton",
        "y",
        "saveButton",
        "z",
        "deleteButton",
        "LA2/b;",
        "A",
        "LA2/b;",
        "transitiveWarningHandler",
        "B",
        "proxyTypeInput",
        "C",
        "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;",
        "selectedOutboundProxyType",
        "D",
        "a",
        "b",
        "c",
        "d",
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
.field public static final D:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$a;


# instance fields
.field public A:LA2/b;

.field public B:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public C:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

.field public final m:Le7/g;

.field public n:LI0/c;

.field public o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public t:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

.field public u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

.field public v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

.field public w:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

.field public x:Landroid/widget/Button;

.field public y:Landroid/widget/Button;

.field public z:Landroid/widget/Button;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->D:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$a;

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
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$v;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$v;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$w;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$w;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$x;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$x;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LS2/f;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$y;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$y;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$z;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$z;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->m:Le7/g;

    .line 47
    .line 48
    return-void
.end method

.method public static synthetic B(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;ZLandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->W(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;ZLandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->V(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D(LI0/c;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->X(LI0/c;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)LA2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->A:LA2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->w:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)LS2/f;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->Q()LS2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->S(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;LC5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->Z(Landroid/view/View;LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;LS2/f$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->b0(LS2/f$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->c0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final V(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->P()LI0/c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->R()V

    .line 13
    .line 14
    .line 15
    new-instance v1, La5/h;

    .line 16
    .line 17
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v1, p1}, La5/h;-><init>(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    sget p1, Le/l;->dr:I

    .line 24
    .line 25
    invoke-virtual {v1, p1}, La5/b;->r(I)La5/b;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, La5/h;

    .line 30
    .line 31
    invoke-virtual {p1}, La5/b;->y()V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->T(Z)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->Q()LS2/f;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0, v0}, LS2/f;->c(LI0/c;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public static final W(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;ZLandroid/view/View;)V
    .locals 1

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->P()LI0/c;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->Q()LS2/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p2, p1}, LS2/f;->k(LI0/c;Z)V

    .line 18
    .line 19
    .line 20
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->h(Landroidx/fragment/app/Fragment;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static final X(LI0/c;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p2, "$proxy"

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
    invoke-virtual {p0}, LI0/c;->e()Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->Q()LS2/f;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p2, p0}, LS2/f;->j(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->h(Landroidx/fragment/app/Fragment;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private final Z(Landroid/view/View;LC5/b;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LC5/b<",
            "LS2/f$a;",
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
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$q;

    .line 11
    .line 12
    invoke-direct {v2, v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$q;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)V

    .line 13
    .line 14
    .line 15
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->A:LA2/b;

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
    sget v3, Le/l;->Zj:I

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    new-array v5, v4, [Ljava/lang/Object;

    .line 27
    .line 28
    if-nez v3, :cond_2

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    :goto_0
    move-object v5, v3

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    invoke-static {v5, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v1, v3, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    const/16 v4, 0x3f

    .line 42
    .line 43
    invoke-static {v3, v4}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    goto :goto_0

    .line 48
    :goto_1
    if-nez v5, :cond_3

    .line 49
    .line 50
    invoke-interface {v2}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_3
    new-instance v3, LA2/a;

    .line 55
    .line 56
    sget v4, Le/l;->Yj:I

    .line 57
    .line 58
    invoke-virtual {v1, v4}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    new-instance v7, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$r;

    .line 63
    .line 64
    invoke-direct {v7, v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$r;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)V

    .line 65
    .line 66
    .line 67
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$s;

    .line 68
    .line 69
    invoke-direct {v8, v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$s;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)V

    .line 70
    .line 71
    .line 72
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$t;

    .line 73
    .line 74
    move-object/from16 v1, p2

    .line 75
    .line 76
    invoke-direct {v9, v1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$t;-><init>(LC5/b;)V

    .line 77
    .line 78
    .line 79
    const/16 v15, 0x3e0

    .line 80
    .line 81
    const/16 v16, 0x0

    .line 82
    .line 83
    const/4 v10, 0x0

    .line 84
    const/4 v11, 0x0

    .line 85
    const/4 v12, 0x0

    .line 86
    const/4 v13, 0x0

    .line 87
    const/4 v14, 0x0

    .line 88
    move-object v4, v3

    .line 89
    invoke-direct/range {v4 .. v16}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v3}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    new-instance v3, LA2/b;

    .line 97
    .line 98
    move-object/from16 v4, p1

    .line 99
    .line 100
    invoke-direct {v3, v4, v1}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 101
    .line 102
    .line 103
    iput-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->A:LA2/b;

    .line 104
    .line 105
    invoke-interface {v2}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    return-void
.end method


# virtual methods
.method public final M(Landroid/view/View;ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    move-object p2, p1

    .line 6
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 7
    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    invoke-virtual {p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    const-string p3, "apply(...)"

    .line 14
    .line 15
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p2
.end method

.method public final N(Landroid/view/View;ILjava/lang/Boolean;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    move-object p2, p1

    .line 6
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 7
    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    invoke-virtual {p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setCheckedQuietly(Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    const-string p3, "also(...)"

    .line 18
    .line 19
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object p2
.end method

.method public final O()LI0/c;
    .locals 15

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
    const-string v1, "current_proxy_id"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->Q()LS2/f;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1, v0}, LS2/f;->g(I)LI0/c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/4 v1, 0x0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    const-string v2, "tor_config"

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    instance-of v2, v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$d;

    .line 40
    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    check-cast v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$d;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move-object v0, v1

    .line 47
    :goto_0
    if-eqz v0, :cond_2

    .line 48
    .line 49
    new-instance v1, LI0/c;

    .line 50
    .line 51
    const/16 v7, 0xf

    .line 52
    .line 53
    const/4 v8, 0x0

    .line 54
    const/4 v3, 0x0

    .line 55
    const/4 v4, 0x0

    .line 56
    const/4 v5, 0x0

    .line 57
    const/4 v6, 0x0

    .line 58
    move-object v2, v1

    .line 59
    invoke-direct/range {v2 .. v8}, LI0/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;LI0/c$a;ZILkotlin/jvm/internal/h;)V

    .line 60
    .line 61
    .line 62
    const/4 v2, 0x1

    .line 63
    invoke-virtual {v1, v2}, LI0/c;->k(Z)V

    .line 64
    .line 65
    .line 66
    sget v4, Le/l;->ak:I

    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    new-array v5, v2, [Ljava/lang/Object;

    .line 70
    .line 71
    const/4 v7, 0x4

    .line 72
    const/4 v6, 0x0

    .line 73
    move-object v3, p0

    .line 74
    invoke-static/range {v3 .. v8}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v1, v2}, LI0/c;->j(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    new-instance v2, LI0/c$a;

    .line 82
    .line 83
    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$d;->a()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$d;->c()I

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$d;->b()Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    const/16 v13, 0x1f8

    .line 96
    .line 97
    const/4 v14, 0x0

    .line 98
    const/4 v7, 0x0

    .line 99
    const/4 v9, 0x0

    .line 100
    const/4 v10, 0x0

    .line 101
    const/4 v11, 0x0

    .line 102
    const/4 v12, 0x0

    .line 103
    move-object v3, v2

    .line 104
    invoke-direct/range {v3 .. v14}, LI0/c$a;-><init>(Ljava/lang/String;ILcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/String;ZZZZILkotlin/jvm/internal/h;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v2}, LI0/c;->l(LI0/c$a;)V

    .line 108
    .line 109
    .line 110
    :cond_2
    move-object v0, v1

    .line 111
    :goto_1
    return-object v0
.end method

.method public final P()LI0/c;
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->C:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 8
    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    sget-object v3, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$j;

    .line 12
    .line 13
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$k;

    .line 14
    .line 15
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$k;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v2, v3, v4}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->d0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Ljava/lang/String;

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-static {v2}, LN8/o;->m(Ljava/lang/String;)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move-object v2, v1

    .line 32
    :goto_0
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 33
    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    sget-object v4, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$f;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$f;

    .line 37
    .line 38
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$g;

    .line 39
    .line 40
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$g;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v3, v4, v5}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->d0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Ljava/lang/String;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move-object v3, v1

    .line 51
    :goto_1
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 52
    .line 53
    if-eqz v4, :cond_3

    .line 54
    .line 55
    sget-object v5, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$h;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$h;

    .line 56
    .line 57
    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$i;

    .line 58
    .line 59
    invoke-direct {v6, p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$i;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v4, v5, v6}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->d0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Ljava/lang/String;

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    move-object v4, v1

    .line 70
    :goto_2
    if-eqz v4, :cond_f

    .line 71
    .line 72
    if-eqz v3, :cond_f

    .line 73
    .line 74
    if-nez v2, :cond_4

    .line 75
    .line 76
    goto/16 :goto_8

    .line 77
    .line 78
    :cond_4
    new-instance v12, LI0/c;

    .line 79
    .line 80
    const/16 v10, 0xf

    .line 81
    .line 82
    const/4 v11, 0x0

    .line 83
    const/4 v6, 0x0

    .line 84
    const/4 v7, 0x0

    .line 85
    const/4 v8, 0x0

    .line 86
    const/4 v9, 0x0

    .line 87
    move-object v5, v12

    .line 88
    invoke-direct/range {v5 .. v11}, LI0/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;LI0/c$a;ZILkotlin/jvm/internal/h;)V

    .line 89
    .line 90
    .line 91
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->n:LI0/c;

    .line 92
    .line 93
    if-eqz v5, :cond_5

    .line 94
    .line 95
    invoke-virtual {v5}, LI0/c;->e()Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    :cond_5
    invoke-virtual {v12, v1}, LI0/c;->i(Ljava/lang/Integer;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v12, v4}, LI0/c;->j(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->n:LI0/c;

    .line 106
    .line 107
    const/4 v4, 0x0

    .line 108
    if-eqz v1, :cond_6

    .line 109
    .line 110
    invoke-virtual {v1}, LI0/c;->g()Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    goto :goto_3

    .line 115
    :cond_6
    move v1, v4

    .line 116
    :goto_3
    invoke-virtual {v12, v1}, LI0/c;->k(Z)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v12}, LI0/c;->h()LI0/c$a;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v1, v3}, LI0/c$a;->q(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v12}, LI0/c;->h()LI0/c$a;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    invoke-virtual {v1, v2}, LI0/c$a;->s(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v12}, LI0/c;->h()LI0/c$a;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;->getType()Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {v1, v2}, LI0/c$a;->r(Lcom/adguard/corelibs/network/OutboundProxyMode;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v12}, LI0/c;->h()LI0/c$a;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 153
    .line 154
    const-string v3, ""

    .line 155
    .line 156
    if-eqz v2, :cond_7

    .line 157
    .line 158
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    if-nez v2, :cond_8

    .line 163
    .line 164
    :cond_7
    move-object v2, v3

    .line 165
    :cond_8
    invoke-virtual {v1, v2}, LI0/c$a;->v(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v12}, LI0/c;->h()LI0/c$a;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 173
    .line 174
    if-eqz v2, :cond_a

    .line 175
    .line 176
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    if-nez v2, :cond_9

    .line 181
    .line 182
    goto :goto_4

    .line 183
    :cond_9
    move-object v3, v2

    .line 184
    :cond_a
    :goto_4
    invoke-virtual {v1, v3}, LI0/c$a;->p(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v12}, LI0/c;->h()LI0/c$a;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->t:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 192
    .line 193
    const/4 v3, 0x1

    .line 194
    if-eqz v2, :cond_b

    .line 195
    .line 196
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->isChecked()Z

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    if-ne v2, v3, :cond_b

    .line 201
    .line 202
    move v2, v3

    .line 203
    goto :goto_5

    .line 204
    :cond_b
    move v2, v4

    .line 205
    :goto_5
    invoke-virtual {v1, v2}, LI0/c$a;->o(Z)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v12}, LI0/c;->h()LI0/c$a;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    sget-object v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;->HTTPS:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

    .line 213
    .line 214
    if-ne v0, v2, :cond_c

    .line 215
    .line 216
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 217
    .line 218
    if-eqz v2, :cond_c

    .line 219
    .line 220
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->isChecked()Z

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    if-ne v2, v3, :cond_c

    .line 225
    .line 226
    move v2, v3

    .line 227
    goto :goto_6

    .line 228
    :cond_c
    move v2, v4

    .line 229
    :goto_6
    invoke-virtual {v1, v2}, LI0/c$a;->t(Z)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v12}, LI0/c;->h()LI0/c$a;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    sget-object v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;->SOCKS5:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

    .line 237
    .line 238
    if-ne v0, v2, :cond_d

    .line 239
    .line 240
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 241
    .line 242
    if-eqz v2, :cond_d

    .line 243
    .line 244
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->isChecked()Z

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-ne v2, v3, :cond_d

    .line 249
    .line 250
    move v2, v3

    .line 251
    goto :goto_7

    .line 252
    :cond_d
    move v2, v4

    .line 253
    :goto_7
    invoke-virtual {v1, v2}, LI0/c$a;->u(Z)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v12}, LI0/c;->h()LI0/c$a;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    sget-object v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;->SOCKS4:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

    .line 261
    .line 262
    if-eq v0, v2, :cond_e

    .line 263
    .line 264
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->w:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 265
    .line 266
    if-eqz v0, :cond_e

    .line 267
    .line 268
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->isChecked()Z

    .line 269
    .line 270
    .line 271
    move-result v0

    .line 272
    if-ne v0, v3, :cond_e

    .line 273
    .line 274
    move v4, v3

    .line 275
    :cond_e
    invoke-virtual {v1, v4}, LI0/c$a;->n(Z)V

    .line 276
    .line 277
    .line 278
    return-object v12

    .line 279
    :cond_f
    :goto_8
    return-object v1
.end method

.method public final Q()LS2/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LS2/f;

    .line 8
    .line 9
    return-object v0
.end method

.method public final R()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->v()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->v()V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->v()V

    .line 20
    .line 21
    .line 22
    :cond_2
    return-void
.end method

.method public final S(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->B:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->C:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

    .line 13
    .line 14
    const-string v0, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 15
    .line 16
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast p1, Landroid/view/ViewGroup;

    .line 20
    .line 21
    invoke-static {p1}, Landroid/transition/TransitionManager;->beginDelayedTransition(Landroid/view/ViewGroup;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    const/16 v1, 0x8

    .line 28
    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    sget-object v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;->SOCKS4:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

    .line 33
    .line 34
    if-ne p2, v2, :cond_2

    .line 35
    .line 36
    move v2, v1

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move v2, v0

    .line 39
    :goto_0
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    :goto_1
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 43
    .line 44
    if-nez p1, :cond_3

    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_3
    sget-object v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;->SOCKS4:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

    .line 48
    .line 49
    if-ne p2, v2, :cond_4

    .line 50
    .line 51
    move v2, v1

    .line 52
    goto :goto_2

    .line 53
    :cond_4
    move v2, v0

    .line 54
    :goto_2
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    :goto_3
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 58
    .line 59
    if-nez p1, :cond_5

    .line 60
    .line 61
    goto :goto_5

    .line 62
    :cond_5
    sget-object v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;->SOCKS5:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

    .line 63
    .line 64
    if-eq p2, v2, :cond_6

    .line 65
    .line 66
    move v2, v1

    .line 67
    goto :goto_4

    .line 68
    :cond_6
    move v2, v0

    .line 69
    :goto_4
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    :goto_5
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 73
    .line 74
    if-nez p1, :cond_7

    .line 75
    .line 76
    goto :goto_7

    .line 77
    :cond_7
    sget-object v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;->HTTPS:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

    .line 78
    .line 79
    if-eq p2, v2, :cond_8

    .line 80
    .line 81
    move v2, v1

    .line 82
    goto :goto_6

    .line 83
    :cond_8
    move v2, v0

    .line 84
    :goto_6
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 85
    .line 86
    .line 87
    :goto_7
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->w:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 88
    .line 89
    if-nez p1, :cond_9

    .line 90
    .line 91
    goto :goto_8

    .line 92
    :cond_9
    sget-object v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;->SOCKS4:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

    .line 93
    .line 94
    if-ne p2, v2, :cond_a

    .line 95
    .line 96
    move v0, v1

    .line 97
    :cond_a
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 98
    .line 99
    .line 100
    :goto_8
    return-void
.end method

.method public final T(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->y:Landroid/widget/Button;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 7
    .line 8
    .line 9
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->z:Landroid/widget/Button;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_1
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 15
    .line 16
    .line 17
    :goto_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->x:Landroid/widget/Button;

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_2
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 23
    .line 24
    .line 25
    :goto_2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 26
    .line 27
    if-nez v0, :cond_3

    .line 28
    .line 29
    goto :goto_3

    .line 30
    :cond_3
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEnabled(Z)V

    .line 31
    .line 32
    .line 33
    :goto_3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 34
    .line 35
    if-nez v0, :cond_4

    .line 36
    .line 37
    goto :goto_4

    .line 38
    :cond_4
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEnabled(Z)V

    .line 39
    .line 40
    .line 41
    :goto_4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 42
    .line 43
    if-nez v0, :cond_5

    .line 44
    .line 45
    goto :goto_5

    .line 46
    :cond_5
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEnabled(Z)V

    .line 47
    .line 48
    .line 49
    :goto_5
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->B:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 50
    .line 51
    if-nez v0, :cond_6

    .line 52
    .line 53
    goto :goto_6

    .line 54
    :cond_6
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEnabled(Z)V

    .line 55
    .line 56
    .line 57
    :goto_6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 58
    .line 59
    if-nez v0, :cond_7

    .line 60
    .line 61
    goto :goto_7

    .line 62
    :cond_7
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEnabled(Z)V

    .line 63
    .line 64
    .line 65
    :goto_7
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 66
    .line 67
    if-nez v0, :cond_8

    .line 68
    .line 69
    goto :goto_8

    .line 70
    :cond_8
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEnabled(Z)V

    .line 71
    .line 72
    .line 73
    :goto_8
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->t:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 74
    .line 75
    if-nez v0, :cond_9

    .line 76
    .line 77
    goto :goto_9

    .line 78
    :cond_9
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setEnabled(Z)V

    .line 79
    .line 80
    .line 81
    :goto_9
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 82
    .line 83
    if-nez v0, :cond_a

    .line 84
    .line 85
    goto :goto_a

    .line 86
    :cond_a
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setEnabled(Z)V

    .line 87
    .line 88
    .line 89
    :goto_a
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 90
    .line 91
    if-nez v0, :cond_b

    .line 92
    .line 93
    goto :goto_b

    .line 94
    :cond_b
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setEnabled(Z)V

    .line 95
    .line 96
    .line 97
    :goto_b
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->w:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 98
    .line 99
    if-nez v0, :cond_c

    .line 100
    .line 101
    goto :goto_c

    .line 102
    :cond_c
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setEnabled(Z)V

    .line 103
    .line 104
    .line 105
    :goto_c
    return-void
.end method

.method public final U(Landroid/view/View;)V
    .locals 3

    .line 1
    sget v0, Le/f;->Z1:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/widget/Button;

    .line 8
    .line 9
    new-instance v1, La2/f;

    .line 10
    .line 11
    invoke-direct {v1, p0}, La2/f;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->x:Landroid/widget/Button;

    .line 18
    .line 19
    sget v0, Le/f;->v8:I

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/Button;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->n:LI0/c;

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {v1}, LI0/c;->e()Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v1, 0x0

    .line 37
    :goto_0
    if-nez v1, :cond_1

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/4 v1, 0x0

    .line 42
    :goto_1
    if-eqz v1, :cond_2

    .line 43
    .line 44
    sget v2, Le/l;->Vg:I

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    sget v2, Le/l;->Wj:I

    .line 48
    .line 49
    :goto_2
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(I)V

    .line 50
    .line 51
    .line 52
    new-instance v2, La2/g;

    .line 53
    .line 54
    invoke-direct {v2, p0, v1}, La2/g;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Z)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->y:Landroid/widget/Button;

    .line 61
    .line 62
    sget v0, Le/f;->L2:I

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Landroid/widget/Button;

    .line 69
    .line 70
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->z:Landroid/widget/Button;

    .line 71
    .line 72
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->n:LI0/c;

    .line 73
    .line 74
    if-eqz v0, :cond_3

    .line 75
    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    new-instance v1, La2/h;

    .line 79
    .line 80
    invoke-direct {v1, v0, p0}, La2/h;-><init>(LI0/c;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 84
    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_3
    if-eqz p1, :cond_4

    .line 88
    .line 89
    const/16 v0, 0x8

    .line 90
    .line 91
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 92
    .line 93
    .line 94
    :cond_4
    :goto_3
    return-void
.end method

.method public final Y(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V
    .locals 3

    .line 1
    sget v0, Le/h;->p:I

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$p;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$p;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0, v1}, LL4/f;->a(Landroid/view/View;ILkotlin/jvm/functions/Function1;)LL4/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$c;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$c;-><init>(LL4/b;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$o;

    .line 27
    .line 28
    invoke-direct {v1, v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$o;-><init>(LL4/b;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEndIconClickListener(Lt7/a;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->C:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

    .line 35
    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;->SOCKS5:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

    .line 39
    .line 40
    :cond_1
    invoke-virtual {p0, p1, v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->S(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final a0(Landroid/view/View;)V
    .locals 6

    .line 1
    sget v0, Le/f;->z9:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/widget/TextView;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->n:LI0/c;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    sget v1, Le/l;->Wg:I

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget v1, Le/l;->Xj:I

    .line 17
    .line 18
    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->n:LI0/c;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, LI0/c;->h()LI0/c$a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object v0, v1

    .line 32
    :goto_1
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, LI0/c$a;->f()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/4 v2, 0x1

    .line 40
    :goto_2
    sget v3, Le/f;->K7:I

    .line 41
    .line 42
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->n:LI0/c;

    .line 43
    .line 44
    if-eqz v4, :cond_3

    .line 45
    .line 46
    invoke-virtual {v4}, LI0/c;->f()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    move-object v4, v1

    .line 52
    :goto_3
    invoke-virtual {p0, p1, v3, v4}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->M(Landroid/view/View;ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    iput-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 57
    .line 58
    sget v3, Le/f;->J7:I

    .line 59
    .line 60
    if-eqz v0, :cond_4

    .line 61
    .line 62
    invoke-virtual {v0}, LI0/c$a;->h()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    goto :goto_4

    .line 67
    :cond_4
    move-object v4, v1

    .line 68
    :goto_4
    invoke-virtual {p0, p1, v3, v4}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->M(Landroid/view/View;ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    iput-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 73
    .line 74
    sget v3, Le/f;->M7:I

    .line 75
    .line 76
    if-eqz v0, :cond_5

    .line 77
    .line 78
    invoke-virtual {v0}, LI0/c$a;->j()I

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-virtual {v4}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    goto :goto_5

    .line 91
    :cond_5
    move-object v4, v1

    .line 92
    :goto_5
    invoke-virtual {p0, p1, v3, v4}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->M(Landroid/view/View;ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    iput-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 97
    .line 98
    sget v3, Le/f;->P7:I

    .line 99
    .line 100
    if-eqz v0, :cond_6

    .line 101
    .line 102
    invoke-virtual {v0}, LI0/c$a;->m()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    goto :goto_6

    .line 107
    :cond_6
    move-object v4, v1

    .line 108
    :goto_6
    invoke-virtual {p0, p1, v3, v4}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->M(Landroid/view/View;ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    iput-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 113
    .line 114
    sget v3, Le/f;->L7:I

    .line 115
    .line 116
    if-eqz v0, :cond_7

    .line 117
    .line 118
    invoke-virtual {v0}, LI0/c$a;->g()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    goto :goto_7

    .line 123
    :cond_7
    move-object v4, v1

    .line 124
    :goto_7
    invoke-virtual {p0, p1, v3, v4}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->M(Landroid/view/View;ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    const-string v5, "getInstance(...)"

    .line 133
    .line 134
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v3, v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 138
    .line 139
    .line 140
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$u;

    .line 141
    .line 142
    invoke-direct {v4, p0, v3}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$u;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v3, v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEndIconClickListener(Lt7/a;)V

    .line 146
    .line 147
    .line 148
    iput-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 149
    .line 150
    sget v3, Le/f;->K3:I

    .line 151
    .line 152
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {p0, p1, v3, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->N(Landroid/view/View;ILjava/lang/Boolean;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    iput-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->t:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 161
    .line 162
    sget v2, Le/f;->U5:I

    .line 163
    .line 164
    if-eqz v0, :cond_8

    .line 165
    .line 166
    invoke-virtual {v0}, LI0/c$a;->k()Z

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    goto :goto_8

    .line 175
    :cond_8
    move-object v3, v1

    .line 176
    :goto_8
    invoke-virtual {p0, p1, v2, v3}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->N(Landroid/view/View;ILjava/lang/Boolean;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    iput-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 181
    .line 182
    sget v2, Le/f;->J9:I

    .line 183
    .line 184
    if-eqz v0, :cond_9

    .line 185
    .line 186
    invoke-virtual {v0}, LI0/c$a;->l()Z

    .line 187
    .line 188
    .line 189
    move-result v3

    .line 190
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    goto :goto_9

    .line 195
    :cond_9
    move-object v3, v1

    .line 196
    :goto_9
    invoke-virtual {p0, p1, v2, v3}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->N(Landroid/view/View;ILjava/lang/Boolean;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    iput-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 201
    .line 202
    sget v2, Le/f;->P9:I

    .line 203
    .line 204
    if-eqz v0, :cond_a

    .line 205
    .line 206
    invoke-virtual {v0}, LI0/c$a;->e()Z

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    :cond_a
    invoke-virtual {p0, p1, v2, v1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->N(Landroid/view/View;ILjava/lang/Boolean;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->w:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 219
    .line 220
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->Q()LS2/f;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-virtual {v0}, LS2/f;->d()Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    const/4 v1, 0x0

    .line 229
    if-eqz v0, :cond_c

    .line 230
    .line 231
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->t:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 232
    .line 233
    if-nez v0, :cond_b

    .line 234
    .line 235
    goto :goto_a

    .line 236
    :cond_b
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 237
    .line 238
    .line 239
    :cond_c
    :goto_a
    sget v0, Le/f;->O7:I

    .line 240
    .line 241
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 246
    .line 247
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    if-nez v0, :cond_d

    .line 252
    .line 253
    goto :goto_b

    .line 254
    :cond_d
    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 255
    .line 256
    .line 257
    :goto_b
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->B:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 258
    .line 259
    if-eqz p1, :cond_e

    .line 260
    .line 261
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->Y(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V

    .line 262
    .line 263
    .line 264
    :cond_e
    return-void
.end method

.method public final b0(LS2/f$b;)V
    .locals 3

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
    instance-of v0, p1, LS2/f$b$a;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    sget p1, Le/l;->er:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    instance-of v0, p1, LS2/f$b$b;

    .line 22
    .line 23
    if-eqz v0, :cond_5

    .line 24
    .line 25
    check-cast p1, LS2/f$b$b;

    .line 26
    .line 27
    invoke-virtual {p1}, LS2/f$b$b;->a()LS2/f$b$b$a;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$e;->a:[I

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    aget p1, v0, p1

    .line 38
    .line 39
    if-eq p1, v2, :cond_4

    .line 40
    .line 41
    const/4 v0, 0x2

    .line 42
    if-eq p1, v0, :cond_3

    .line 43
    .line 44
    const/4 v0, 0x3

    .line 45
    if-ne p1, v0, :cond_2

    .line 46
    .line 47
    sget p1, Le/l;->cr:I

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    new-instance p1, Le7/l;

    .line 51
    .line 52
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :cond_3
    sget p1, Le/l;->gr:I

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_4
    sget p1, Le/l;->fr:I

    .line 60
    .line 61
    :goto_0
    invoke-virtual {v1, p1}, La5/b;->r(I)La5/b;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, La5/h;

    .line 66
    .line 67
    invoke-virtual {p1}, La5/b;->y()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->T(Z)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_5
    new-instance p1, Le7/l;

    .line 75
    .line 76
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 77
    .line 78
    .line 79
    throw p1
.end method

.method public final c0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Landroid/text/method/PasswordTransformationMethod;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x2

    .line 9
    const/4 v3, 0x0

    .line 10
    const-string v4, "getInstance(...)"

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Landroid/text/method/HideReturnsTransformationMethod;->getInstance()Landroid/text/method/HideReturnsTransformationMethod;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 22
    .line 23
    .line 24
    sget v0, Le/e;->h1:I

    .line 25
    .line 26
    invoke-static {p1, v0, v3, v2, v1}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 38
    .line 39
    .line 40
    sget v0, Le/e;->g1:I

    .line 41
    .line 42
    invoke-static {p1, v0, v3, v2, v1}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getText()Landroid/text/Editable;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-static {p1, v0}, Landroid/text/Selection;->setSelection(Landroid/text/Spannable;I)V

    .line 56
    .line 57
    .line 58
    :cond_1
    return-void
.end method

.method public final d0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "+TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/String;",
            ">;)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-interface {p3, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    check-cast p3, Ljava/lang/String;

    .line 20
    .line 21
    if-nez p3, :cond_1

    .line 22
    .line 23
    return-object p2

    .line 24
    :cond_1
    const/4 p2, 0x1

    .line 25
    invoke-virtual {p1, p3, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->z(Ljava/lang/CharSequence;I)V

    .line 26
    .line 27
    .line 28
    :cond_2
    :goto_0
    return-object v1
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
    sget p3, Le/g;->L1:I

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->A:LA2/b;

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->A:LA2/b;

    .line 13
    .line 14
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->Q()LS2/f;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LS2/f;->h()V

    .line 9
    .line 10
    .line 11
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
    invoke-super {p0, p1, p2}, LP1/j;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->O()LI0/c;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->n:LI0/c;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p2}, LI0/c;->h()LI0/c$a;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2}, LI0/c$a;->i()Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;->Companion:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b$a;

    .line 30
    .line 31
    invoke-virtual {v0, p2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b$a;->a(Lcom/adguard/corelibs/network/OutboundProxyMode;)Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 p2, 0x0

    .line 37
    :goto_0
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->C:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->a0(Landroid/view/View;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->U(Landroid/view/View;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->Q()LS2/f;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p2}, LS2/f;->e()Lg5/l;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v1, "getViewLifecycleOwner(...)"

    .line 58
    .line 59
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$l;

    .line 63
    .line 64
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$l;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)V

    .line 65
    .line 66
    .line 67
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$n;

    .line 68
    .line 69
    invoke-direct {v3, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$n;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p2, v0, v3}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;->Q()LS2/f;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p2}, LS2/f;->f()Lg5/l;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$m;

    .line 91
    .line 92
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$m;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;Landroid/view/View;)V

    .line 93
    .line 94
    .line 95
    new-instance p1, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$n;

    .line 96
    .line 97
    invoke-direct {p1, v1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$n;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p2, v0, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 101
    .line 102
    .line 103
    return-void
.end method
