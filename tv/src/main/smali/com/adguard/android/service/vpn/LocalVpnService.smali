.class public final Lcom/adguard/android/service/vpn/LocalVpnService;
.super LV2/a;
.source "LocalVpnService.kt"

# interfaces
.implements Ln1/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/service/vpn/LocalVpnService$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u0000 {2\u00020\u00012\u00020\u0002:\u0001&B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u0004J\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0004J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u00152\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001bH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0013\u0010 \u001a\u00020\u0007*\u00020\u001fH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008#\u0010\u0004J\u0017\u0010&\u001a\u00020\u00152\u0006\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J)\u0010,\u001a\u00020$2\u0008\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0015H\u0014\u00a2\u0006\u0004\u0008/\u00100R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00082\u00103\u001a\u0004\u00084\u00105R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00088\u00103\u001a\u0004\u00089\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008=\u00103\u001a\u0004\u0008>\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008B\u00103\u001a\u0004\u0008C\u0010DR\u001b\u0010I\u001a\u00020F8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0012\u00103\u001a\u0004\u0008G\u0010HR\u001b\u0010M\u001a\u00020J8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000e\u00103\u001a\u0004\u0008K\u0010LR\u001b\u0010Q\u001a\u00020N8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008K\u00103\u001a\u0004\u0008O\u0010PR\u001b\u0010U\u001a\u00020R8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008G\u00103\u001a\u0004\u0008S\u0010TR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008W\u00103\u001a\u0004\u0008X\u0010YR\u001b\u0010^\u001a\u00020[8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00084\u00103\u001a\u0004\u0008\\\u0010]R\u001b\u0010b\u001a\u00020_8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00089\u00103\u001a\u0004\u0008`\u0010aR\u001b\u0010e\u001a\u00020c8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0018\u00103\u001a\u0004\u0008W\u0010dR\u001b\u0010i\u001a\u00020f8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008C\u00103\u001a\u0004\u0008g\u0010hR\u0014\u0010l\u001a\u00020j8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008S\u0010kR\u0018\u0010n\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008X\u0010mR\u0018\u0010q\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\\\u0010pR\u0018\u0010t\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010sR\u0018\u0010w\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010vR$\u0010}\u001a\u00020x2\u0006\u0010y\u001a\u00020x8\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008O\u0010z\"\u0004\u0008{\u0010|R\u0018\u0010\u007f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008g\u0010~R\u0018\u0010\u0081\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u001d\u0010\u0080\u0001R*\u0010\u0086\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u0083\u00010\u0082\u0001j\n\u0012\u0005\u0012\u00030\u0083\u0001`\u0084\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0008\u0010\u0085\u0001R,\u0010\u008c\u0001\u001a\u0018\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u0001\u0012\u0005\u0012\u00030\u0089\u00010\u0087\u0001j\u0003`\u008a\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\n\u0010\u008b\u0001R,\u0010\u008d\u0001\u001a\u0018\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u0001\u0012\u0005\u0012\u00030\u0089\u00010\u0087\u0001j\u0003`\u008a\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0014\u0010\u008b\u0001\u00a8\u0006\u008e\u0001"
    }
    d2 = {
        "Lcom/adguard/android/service/vpn/LocalVpnService;",
        "LV2/a;",
        "Ln1/k;",
        "<init>",
        "()V",
        "Ln1/a;",
        "event",
        "Lm6/E;",
        "D",
        "(Ln1/a;)V",
        "E",
        "Ln1/g;",
        "configuration",
        "Landroid/os/ParcelFileDescriptor;",
        "n",
        "(Ln1/g;)Landroid/os/ParcelFileDescriptor;",
        "Lcom/adguard/android/service/vpn/b$a;",
        "cause",
        "m",
        "(Lcom/adguard/android/service/vpn/b$a;)V",
        "F",
        "",
        "writePcap",
        "Ljava/io/File;",
        "t",
        "(Z)Ljava/io/File;",
        "Ljava/lang/Exception;",
        "Lkotlin/Exception;",
        "e",
        "C",
        "(Ljava/lang/Exception;)Z",
        "Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;",
        "H",
        "(Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;)V",
        "onCreate",
        "onDestroy",
        "",
        "fd",
        "a",
        "(I)Z",
        "Landroid/content/Intent;",
        "intent",
        "flags",
        "startId",
        "onStartCommand",
        "(Landroid/content/Intent;II)I",
        "revokeBySystem",
        "c",
        "(Z)V",
        "LE/l;",
        "i",
        "Lm6/g;",
        "r",
        "()LE/l;",
        "filteringLogManager",
        "LF/x;",
        "j",
        "s",
        "()LF/x;",
        "firewallManager",
        "LW0/d;",
        "k",
        "z",
        "()LW0/d;",
        "statisticsManager",
        "Lh/m;",
        "l",
        "u",
        "()Lh/m;",
        "pcapManager",
        "Ls1/a;",
        "p",
        "()Ls1/a;",
        "configurations",
        "Lp2/e;",
        "o",
        "()Lp2/e;",
        "bus",
        "Lt4/t;",
        "A",
        "()Lt4/t;",
        "threader",
        "LN0/g;",
        "v",
        "()LN0/g;",
        "protectionManager",
        "LS0/a;",
        "q",
        "w",
        "()LS0/a;",
        "protectionSettingsManager",
        "LU0/a;",
        "x",
        "()LU0/a;",
        "settingsManager",
        "Ln1/l;",
        "y",
        "()Ln1/l;",
        "socketProtectorHolder",
        "Ln1/c;",
        "()Ln1/c;",
        "connectionIdFinderHolder",
        "Lp2/M;",
        "B",
        "()Lp2/M;",
        "threading",
        "",
        "Ljava/lang/Object;",
        "sync",
        "Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;",
        "nativeStack",
        "Lcom/adguard/android/service/vpn/a;",
        "Lcom/adguard/android/service/vpn/a;",
        "nativeStackRun",
        "Ljava/util/concurrent/ExecutorService;",
        "Ljava/util/concurrent/ExecutorService;",
        "nativeStackEventsSingleThread",
        "Ln1/b;",
        "Ln1/b;",
        "connectionFilter",
        "Lcom/adguard/android/service/vpn/b;",
        "value",
        "Lcom/adguard/android/service/vpn/b;",
        "G",
        "(Lcom/adguard/android/service/vpn/b;)V",
        "stateInfo",
        "Landroid/os/ParcelFileDescriptor;",
        "fileDescriptor",
        "Z",
        "destroyed",
        "Ljava/util/ArrayList;",
        "Ls2/a;",
        "Lkotlin/collections/ArrayList;",
        "Ljava/util/ArrayList;",
        "subscriptions",
        "Lkotlin/Function1;",
        "Ljava/net/InetSocketAddress;",
        "",
        "Lcom/adguard/android/service/vpn/ConnectionIdFinder;",
        "Lkotlin/jvm/functions/Function1;",
        "tcpFinder",
        "udpFinder",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final G:Lcom/adguard/android/service/vpn/LocalVpnService$a;


# instance fields
.field public A:Lcom/adguard/android/service/vpn/b;

.field public B:Landroid/os/ParcelFileDescriptor;

.field public volatile C:Z

.field public final D:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ls2/a;",
            ">;"
        }
    .end annotation
.end field

.field public final E:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/net/InetSocketAddress;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final F:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/net/InetSocketAddress;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Lm6/g;

.field public final j:Lm6/g;

.field public final k:Lm6/g;

.field public final l:Lm6/g;

.field public final m:Lm6/g;

.field public final n:Lm6/g;

.field public final o:Lm6/g;

.field public final p:Lm6/g;

.field public final q:Lm6/g;

.field public final r:Lm6/g;

.field public final s:Lm6/g;

.field public final t:Lm6/g;

.field public final u:Lm6/g;

.field public final v:Ljava/lang/Object;

.field public w:Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;

.field public x:Lcom/adguard/android/service/vpn/a;

.field public y:Ljava/util/concurrent/ExecutorService;

.field public z:Ln1/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, LV2/a;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$i;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService$i;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->i:Lm6/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$j;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService$j;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->j:Lm6/g;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$k;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService$k;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->k:Lm6/g;

    .line 39
    .line 40
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$l;

    .line 41
    .line 42
    invoke-direct {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService$l;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->l:Lm6/g;

    .line 50
    .line 51
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$m;

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService$m;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->m:Lm6/g;

    .line 61
    .line 62
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$n;

    .line 63
    .line 64
    invoke-direct {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService$n;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->n:Lm6/g;

    .line 72
    .line 73
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$o;

    .line 74
    .line 75
    invoke-direct {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService$o;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->o:Lm6/g;

    .line 83
    .line 84
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$p;

    .line 85
    .line 86
    invoke-direct {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService$p;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->p:Lm6/g;

    .line 94
    .line 95
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$q;

    .line 96
    .line 97
    invoke-direct {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService$q;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->q:Lm6/g;

    .line 105
    .line 106
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$e;

    .line 107
    .line 108
    invoke-direct {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService$e;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->r:Lm6/g;

    .line 116
    .line 117
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$f;

    .line 118
    .line 119
    invoke-direct {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService$f;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->s:Lm6/g;

    .line 127
    .line 128
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$g;

    .line 129
    .line 130
    invoke-direct {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService$g;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->t:Lm6/g;

    .line 138
    .line 139
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$h;

    .line 140
    .line 141
    invoke-direct {v0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService$h;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->u:Lm6/g;

    .line 149
    .line 150
    new-instance v0, Ljava/lang/Object;

    .line 151
    .line 152
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 153
    .line 154
    .line 155
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->v:Ljava/lang/Object;

    .line 156
    .line 157
    new-instance v0, Lcom/adguard/android/service/vpn/b;

    .line 158
    .line 159
    sget-object v2, Lcom/adguard/android/service/vpn/b$b;->Stopped:Lcom/adguard/android/service/vpn/b$b;

    .line 160
    .line 161
    const/4 v3, 0x2

    .line 162
    invoke-direct {v0, v2, v1, v3, v1}, Lcom/adguard/android/service/vpn/b;-><init>(Lcom/adguard/android/service/vpn/b$b;Lcom/adguard/android/service/vpn/b$a;ILkotlin/jvm/internal/h;)V

    .line 163
    .line 164
    .line 165
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->A:Lcom/adguard/android/service/vpn/b;

    .line 166
    .line 167
    new-instance v0, Ljava/util/ArrayList;

    .line 168
    .line 169
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 170
    .line 171
    .line 172
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->D:Ljava/util/ArrayList;

    .line 173
    .line 174
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$s;

    .line 175
    .line 176
    invoke-direct {v0, p0}, Lcom/adguard/android/service/vpn/LocalVpnService$s;-><init>(Lcom/adguard/android/service/vpn/LocalVpnService;)V

    .line 177
    .line 178
    .line 179
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->E:Lkotlin/jvm/functions/Function1;

    .line 180
    .line 181
    new-instance v0, Lcom/adguard/android/service/vpn/LocalVpnService$t;

    .line 182
    .line 183
    invoke-direct {v0, p0}, Lcom/adguard/android/service/vpn/LocalVpnService$t;-><init>(Lcom/adguard/android/service/vpn/LocalVpnService;)V

    .line 184
    .line 185
    .line 186
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->F:Lkotlin/jvm/functions/Function1;

    .line 187
    .line 188
    return-void
.end method

.method public static final synthetic d(Lcom/adguard/android/service/vpn/LocalVpnService;Lcom/adguard/android/service/vpn/b$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/vpn/LocalVpnService;->m(Lcom/adguard/android/service/vpn/b$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic e(Lcom/adguard/android/service/vpn/LocalVpnService;)Lp2/e;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->o()Lp2/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Lcom/adguard/android/service/vpn/LocalVpnService;)Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->w:Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(Lcom/adguard/android/service/vpn/LocalVpnService;)LN0/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->v()LN0/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic h(Lcom/adguard/android/service/vpn/LocalVpnService;)LS0/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->w()LS0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic i(Lcom/adguard/android/service/vpn/LocalVpnService;)LU0/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->x()LU0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic j(Lcom/adguard/android/service/vpn/LocalVpnService;)Lcom/adguard/android/service/vpn/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->A:Lcom/adguard/android/service/vpn/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic k(Lcom/adguard/android/service/vpn/LocalVpnService;Ln1/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/vpn/LocalVpnService;->D(Ln1/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic l(Lcom/adguard/android/service/vpn/LocalVpnService;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->E()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A()Lt4/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->o:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lt4/t;

    .line 8
    .line 9
    return-object v0
.end method

.method public final B()Lp2/M;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->u:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lp2/M;

    .line 8
    .line 9
    return-object v0
.end method

.method public final C(Ljava/lang/Exception;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Ljava/lang/SecurityException;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Landroid/os/UserManager;->supportsMultipleUsers()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const-string v0, "android.permission.INTERACT_ACROSS_USERS"

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-static {p1, v0, v1}, LV7/o;->N(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-ne p1, v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v1, 0x0

    .line 28
    :goto_0
    return v1
.end method

.method public final D(Ln1/a;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->o()Lp2/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->A:Lcom/adguard/android/service/vpn/b;

    .line 6
    .line 7
    const-class v1, Lcom/adguard/android/service/vpn/b;

    .line 8
    .line 9
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {p1, v1, v0}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final E()V
    .locals 25

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    iget-object v10, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->v:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v10

    .line 8
    :try_start_0
    iget-boolean v2, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->C:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    monitor-exit v10

    .line 13
    return-void

    .line 14
    :cond_0
    :try_start_1
    sget-object v11, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 15
    .line 16
    invoke-static {v11}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const-string v3, "Request \'process starting\' received"

    .line 21
    .line 22
    invoke-virtual {v2, v3}, LF2/a;->info(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->A:Lcom/adguard/android/service/vpn/b;

    .line 26
    .line 27
    invoke-virtual {v2}, Lcom/adguard/android/service/vpn/b;->b()Lcom/adguard/android/service/vpn/b$b;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sget-object v12, Lcom/adguard/android/service/vpn/b$b;->Started:Lcom/adguard/android/service/vpn/b$b;

    .line 32
    .line 33
    if-ne v2, v12, :cond_1

    .line 34
    .line 35
    invoke-static {v11}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v1, "VPN service is already started, let\'s only post the actual state"

    .line 40
    .line 41
    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->o()Lp2/e;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v1, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->A:Lcom/adguard/android/service/vpn/b;

    .line 49
    .line 50
    const-class v2, Lcom/adguard/android/service/vpn/b;

    .line 51
    .line 52
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-interface {v0, v2, v1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    .line 58
    .line 59
    monitor-exit v10

    .line 60
    return-void

    .line 61
    :catchall_0
    move-exception v0

    .line 62
    goto/16 :goto_6

    .line 63
    .line 64
    :cond_1
    :try_start_2
    iget-object v2, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->w:Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;

    .line 65
    .line 66
    if-nez v2, :cond_2

    .line 67
    .line 68
    iget-object v2, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->z:Ln1/b;

    .line 69
    .line 70
    if-nez v2, :cond_2

    .line 71
    .line 72
    iget-object v2, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->B:Landroid/os/ParcelFileDescriptor;

    .line 73
    .line 74
    if-eqz v2, :cond_6

    .line 75
    .line 76
    :cond_2
    invoke-static {v11}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    iget-object v3, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->A:Lcom/adguard/android/service/vpn/b;

    .line 81
    .line 82
    iget-object v4, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->w:Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;

    .line 83
    .line 84
    if-eqz v4, :cond_3

    .line 85
    .line 86
    move v4, v0

    .line 87
    goto :goto_0

    .line 88
    :cond_3
    move v4, v1

    .line 89
    :goto_0
    iget-object v5, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->z:Ln1/b;

    .line 90
    .line 91
    if-eqz v5, :cond_4

    .line 92
    .line 93
    move v5, v0

    .line 94
    goto :goto_1

    .line 95
    :cond_4
    move v5, v1

    .line 96
    :goto_1
    iget-object v6, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->B:Landroid/os/ParcelFileDescriptor;

    .line 97
    .line 98
    if-eqz v6, :cond_5

    .line 99
    .line 100
    move v6, v0

    .line 101
    goto :goto_2

    .line 102
    :cond_5
    move v6, v1

    .line 103
    :goto_2
    new-instance v7, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 106
    .line 107
    .line 108
    const-string v8, "Releasing leftover VPN resources before starting, state="

    .line 109
    .line 110
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v3, ", stack="

    .line 117
    .line 118
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string v3, ", filter="

    .line 125
    .line 126
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v3, ", tun="

    .line 133
    .line 134
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-virtual {v2, v3}, LF2/a;->warn(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->F()V

    .line 148
    .line 149
    .line 150
    :cond_6
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->o()Lp2/e;

    .line 151
    .line 152
    .line 153
    move-result-object v13

    .line 154
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->B()Lp2/M;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-interface {v2}, Lp2/M;->getBackground()Lp2/O;

    .line 159
    .line 160
    .line 161
    move-result-object v14

    .line 162
    const-class v2, Ln1/g;

    .line 163
    .line 164
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    new-array v0, v0, [Lkotlin/reflect/KClass;

    .line 169
    .line 170
    aput-object v2, v0, v1

    .line 171
    .line 172
    const-string v18, "Start sending the \'VPN is prepared\' event"

    .line 173
    .line 174
    new-instance v1, Lcom/adguard/android/service/vpn/LocalVpnService$d;

    .line 175
    .line 176
    invoke-direct {v1, v9}, Lcom/adguard/android/service/vpn/LocalVpnService$d;-><init>(Lcom/adguard/android/service/vpn/LocalVpnService;)V

    .line 177
    .line 178
    .line 179
    const/16 v23, 0xe0

    .line 180
    .line 181
    const/16 v24, 0x0

    .line 182
    .line 183
    const-wide/16 v15, 0x2710

    .line 184
    .line 185
    const/16 v19, 0x0

    .line 186
    .line 187
    const/16 v20, 0x0

    .line 188
    .line 189
    const/16 v21, 0x0

    .line 190
    .line 191
    move-object/from16 v17, v0

    .line 192
    .line 193
    move-object/from16 v22, v1

    .line 194
    .line 195
    invoke-static/range {v13 .. v24}, Lp2/g;->b(Lp2/e;Lp2/O;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LB6/a;ILjava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    check-cast v0, Ln1/g;

    .line 200
    .line 201
    if-nez v0, :cond_7

    .line 202
    .line 203
    sget-object v0, Lcom/adguard/android/service/vpn/b$a;->ConfigurationNotReceived:Lcom/adguard/android/service/vpn/b$a;

    .line 204
    .line 205
    invoke-virtual {v9, v0}, Lcom/adguard/android/service/vpn/LocalVpnService;->m(Lcom/adguard/android/service/vpn/b$a;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 206
    .line 207
    .line 208
    monitor-exit v10

    .line 209
    return-void

    .line 210
    :cond_7
    :try_start_3
    iget-boolean v1, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->C:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 211
    .line 212
    if-eqz v1, :cond_8

    .line 213
    .line 214
    monitor-exit v10

    .line 215
    return-void

    .line 216
    :cond_8
    :try_start_4
    invoke-virtual {v0}, Ln1/g;->d()LB6/a;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-interface {v1}, LB6/a;->invoke()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    move-object v15, v1

    .line 225
    check-cast v15, Ln1/b;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 226
    .line 227
    :try_start_5
    iput-object v15, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->z:Ln1/b;

    .line 228
    .line 229
    invoke-virtual {v9, v0}, Lcom/adguard/android/service/vpn/LocalVpnService;->n(Ln1/g;)Landroid/os/ParcelFileDescriptor;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    if-nez v1, :cond_9

    .line 234
    .line 235
    sget-object v0, Lcom/adguard/android/service/vpn/b$a;->CannotCreateTunInterface:Lcom/adguard/android/service/vpn/b$a;

    .line 236
    .line 237
    invoke-virtual {v9, v0}, Lcom/adguard/android/service/vpn/LocalVpnService;->m(Lcom/adguard/android/service/vpn/b$a;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 238
    .line 239
    .line 240
    monitor-exit v10

    .line 241
    return-void

    .line 242
    :catch_0
    move-exception v0

    .line 243
    goto :goto_3

    .line 244
    :cond_9
    :try_start_6
    iput-object v1, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->B:Landroid/os/ParcelFileDescriptor;

    .line 245
    .line 246
    new-instance v6, Ln1/h;

    .line 247
    .line 248
    invoke-virtual {v0}, Ln1/g;->c()Lr/c;

    .line 249
    .line 250
    .line 251
    move-result-object v14

    .line 252
    invoke-virtual {v0}, Ln1/g;->p()Ljava/util/List;

    .line 253
    .line 254
    .line 255
    move-result-object v16

    .line 256
    invoke-virtual {v0}, Ln1/g;->r()LN0/f;

    .line 257
    .line 258
    .line 259
    move-result-object v17

    .line 260
    invoke-virtual {v0}, Ln1/g;->b()LW2/a;

    .line 261
    .line 262
    .line 263
    move-result-object v18

    .line 264
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->r()LE/l;

    .line 265
    .line 266
    .line 267
    move-result-object v19

    .line 268
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->s()LF/x;

    .line 269
    .line 270
    .line 271
    move-result-object v20

    .line 272
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->z()LW0/d;

    .line 273
    .line 274
    .line 275
    move-result-object v21

    .line 276
    move-object v13, v6

    .line 277
    invoke-direct/range {v13 .. v21}, Ln1/h;-><init>(Lr/c;Ln1/b;Ljava/util/List;LN0/f;LW2/a;LE/l;LF/x;LW0/d;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->B()Lp2/M;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    const-string/jumbo v2, "tcpip-stack-events"

    .line 285
    .line 286
    .line 287
    invoke-interface {v1, v2}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    invoke-static {v1}, Lp2/t;->a(Lp2/O;)Ljava/util/concurrent/ExecutorService;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    iput-object v1, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->y:Ljava/util/concurrent/ExecutorService;

    .line 296
    .line 297
    new-instance v13, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

    .line 298
    .line 299
    iget-object v2, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->B:Landroid/os/ParcelFileDescriptor;

    .line 300
    .line 301
    invoke-virtual {v0}, Ln1/g;->o()I

    .line 302
    .line 303
    .line 304
    move-result v3

    .line 305
    invoke-virtual {v0}, Ln1/g;->s()Z

    .line 306
    .line 307
    .line 308
    move-result v1

    .line 309
    invoke-virtual {v9, v1}, Lcom/adguard/android/service/vpn/LocalVpnService;->t(Z)Ljava/io/File;

    .line 310
    .line 311
    .line 312
    move-result-object v4

    .line 313
    invoke-virtual {v0}, Ln1/g;->q()Lcom/adguard/corelibs/network/OutboundProxyConfig;

    .line 314
    .line 315
    .line 316
    move-result-object v5

    .line 317
    iget-object v7, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->y:Ljava/util/concurrent/ExecutorService;

    .line 318
    .line 319
    move-object v1, v13

    .line 320
    move-object/from16 v8, p0

    .line 321
    .line 322
    invoke-direct/range {v1 .. v8}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;-><init>(Landroid/os/ParcelFileDescriptor;ILjava/io/File;Lcom/adguard/corelibs/network/OutboundProxyConfig;Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;Ljava/util/concurrent/ExecutorService;Landroid/net/VpnService;)V

    .line 323
    .line 324
    .line 325
    iput-object v13, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->w:Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;

    .line 326
    .line 327
    invoke-virtual {v9, v13}, Lcom/adguard/android/service/vpn/LocalVpnService;->H(Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;)V

    .line 328
    .line 329
    .line 330
    new-instance v0, Lcom/adguard/android/service/vpn/b;

    .line 331
    .line 332
    const/4 v1, 0x2

    .line 333
    const/4 v2, 0x0

    .line 334
    invoke-direct {v0, v12, v2, v1, v2}, Lcom/adguard/android/service/vpn/b;-><init>(Lcom/adguard/android/service/vpn/b$b;Lcom/adguard/android/service/vpn/b$a;ILkotlin/jvm/internal/h;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v9, v0}, Lcom/adguard/android/service/vpn/LocalVpnService;->G(Lcom/adguard/android/service/vpn/b;)V

    .line 338
    .line 339
    .line 340
    invoke-static {v11}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    const-string v1, "VPN service has started successfully"

    .line 345
    .line 346
    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 347
    .line 348
    .line 349
    goto :goto_5

    .line 350
    :goto_3
    :try_start_7
    sget-object v1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 351
    .line 352
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    const-string v2, "Failed to start VPN with the cloned network filter"

    .line 357
    .line 358
    invoke-virtual {v1, v2, v0}, LF2/a;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v9, v0}, Lcom/adguard/android/service/vpn/LocalVpnService;->C(Ljava/lang/Exception;)Z

    .line 362
    .line 363
    .line 364
    move-result v0

    .line 365
    if-eqz v0, :cond_a

    .line 366
    .line 367
    sget-object v0, Lcom/adguard/android/service/vpn/b$a;->RestrictedUser:Lcom/adguard/android/service/vpn/b$a;

    .line 368
    .line 369
    goto :goto_4

    .line 370
    :cond_a
    iget-object v0, v9, Lcom/adguard/android/service/vpn/LocalVpnService;->B:Landroid/os/ParcelFileDescriptor;

    .line 371
    .line 372
    if-nez v0, :cond_b

    .line 373
    .line 374
    sget-object v0, Lcom/adguard/android/service/vpn/b$a;->CannotCreateTunInterface:Lcom/adguard/android/service/vpn/b$a;

    .line 375
    .line 376
    goto :goto_4

    .line 377
    :cond_b
    sget-object v0, Lcom/adguard/android/service/vpn/b$a;->NativeStackFinishedUnexpectedly:Lcom/adguard/android/service/vpn/b$a;

    .line 378
    .line 379
    :goto_4
    invoke-virtual {v9, v0}, Lcom/adguard/android/service/vpn/LocalVpnService;->m(Lcom/adguard/android/service/vpn/b$a;)V

    .line 380
    .line 381
    .line 382
    :goto_5
    sget-object v0, Lm6/E;->a:Lm6/E;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 383
    .line 384
    monitor-exit v10

    .line 385
    return-void

    .line 386
    :catch_1
    move-exception v0

    .line 387
    :try_start_8
    sget-object v1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 388
    .line 389
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 390
    .line 391
    .line 392
    move-result-object v1

    .line 393
    const-string v2, "Failed to create the VPN connection filter"

    .line 394
    .line 395
    invoke-virtual {v1, v2, v0}, LF2/a;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 396
    .line 397
    .line 398
    sget-object v0, Lcom/adguard/android/service/vpn/b$a;->CannotCreateConnectionFilter:Lcom/adguard/android/service/vpn/b$a;

    .line 399
    .line 400
    invoke-virtual {v9, v0}, Lcom/adguard/android/service/vpn/LocalVpnService;->m(Lcom/adguard/android/service/vpn/b$a;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 401
    .line 402
    .line 403
    monitor-exit v10

    .line 404
    return-void

    .line 405
    :goto_6
    monitor-exit v10

    .line 406
    throw v0
.end method

.method public final F()V
    .locals 5

    .line 1
    sget-object v0, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->w:Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-interface {v1}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;->stop()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    const-string v2, "Failed to stop the native stack"

    .line 17
    .line 18
    invoke-interface {v0, v2, v1}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    :goto_0
    sget-object v0, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :try_start_1
    iget-object v1, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->x:Lcom/adguard/android/service/vpn/a;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 32
    .line 33
    const-wide/16 v3, 0x6

    .line 34
    .line 35
    invoke-virtual {v1, v3, v4, v2}, Lcom/adguard/android/service/vpn/a;->c(JLjava/util/concurrent/TimeUnit;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catchall_1
    move-exception v1

    .line 40
    const-string v2, "Failed to await the native stack thread"

    .line 41
    .line 42
    invoke-interface {v0, v2, v1}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_1
    const/4 v0, 0x0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->x:Lcom/adguard/android/service/vpn/a;

    .line 47
    .line 48
    sget-object v1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 49
    .line 50
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    :try_start_2
    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->w:Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;

    .line 55
    .line 56
    if-eqz v2, :cond_2

    .line 57
    .line 58
    invoke-interface {v2}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :catchall_2
    move-exception v2

    .line 63
    const-string v3, "Failed to close the native stack"

    .line 64
    .line 65
    invoke-interface {v1, v3, v2}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    :cond_2
    :goto_2
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->w:Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;

    .line 69
    .line 70
    sget-object v1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 71
    .line 72
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    :try_start_3
    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->y:Ljava/util/concurrent/ExecutorService;

    .line 77
    .line 78
    if-eqz v2, :cond_3

    .line 79
    .line 80
    invoke-interface {v2}, Ljava/util/concurrent/ExecutorService;->shutdown()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 81
    .line 82
    .line 83
    goto :goto_3

    .line 84
    :catchall_3
    move-exception v2

    .line 85
    const-string v3, "Failed to shut down native stack events"

    .line 86
    .line 87
    invoke-interface {v1, v3, v2}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :cond_3
    :goto_3
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->y:Ljava/util/concurrent/ExecutorService;

    .line 91
    .line 92
    sget-object v1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 93
    .line 94
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    :try_start_4
    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->z:Ln1/b;

    .line 99
    .line 100
    if-eqz v2, :cond_4

    .line 101
    .line 102
    invoke-virtual {v2}, Ln1/b;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 103
    .line 104
    .line 105
    goto :goto_4

    .line 106
    :catchall_4
    move-exception v2

    .line 107
    const-string v3, "Failed to close the network filter"

    .line 108
    .line 109
    invoke-interface {v1, v3, v2}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    :cond_4
    :goto_4
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->z:Ln1/b;

    .line 113
    .line 114
    sget-object v1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 115
    .line 116
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    :try_start_5
    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->B:Landroid/os/ParcelFileDescriptor;

    .line 121
    .line 122
    if-eqz v2, :cond_5

    .line 123
    .line 124
    invoke-virtual {v2}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 125
    .line 126
    .line 127
    goto :goto_5

    .line 128
    :catchall_5
    move-exception v2

    .line 129
    const-string v3, "Failed to close the TUN descriptor"

    .line 130
    .line 131
    invoke-interface {v1, v3, v2}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 132
    .line 133
    .line 134
    :cond_5
    :goto_5
    iput-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->B:Landroid/os/ParcelFileDescriptor;

    .line 135
    .line 136
    return-void
.end method

.method public final G(Lcom/adguard/android/service/vpn/b;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->A:Lcom/adguard/android/service/vpn/b;

    .line 8
    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v3, "VPN State changed, old: "

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, ", new: "

    .line 23
    .line 24
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->A:Lcom/adguard/android/service/vpn/b;

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->o()Lp2/e;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-class v1, Lcom/adguard/android/service/vpn/b;

    .line 44
    .line 45
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v0, v1, p1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final H(Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->x:Lcom/adguard/android/service/vpn/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-wide/16 v1, 0x6

    .line 6
    .line 7
    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2, v3}, Lcom/adguard/android/service/vpn/a;->c(JLjava/util/concurrent/TimeUnit;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/adguard/android/service/vpn/a;->c:Lcom/adguard/android/service/vpn/a$a;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->B()Lp2/M;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string/jumbo v2, "tcpip-stack-run"

    .line 19
    .line 20
    .line 21
    invoke-interface {v1, v2}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v2, Lcom/adguard/android/service/vpn/LocalVpnService$r;

    .line 26
    .line 27
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/service/vpn/LocalVpnService$r;-><init>(Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;Lcom/adguard/android/service/vpn/LocalVpnService;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Lcom/adguard/android/service/vpn/a$a;->a(Lp2/K;LB6/a;)Lcom/adguard/android/service/vpn/a;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->x:Lcom/adguard/android/service/vpn/a;

    .line 35
    .line 36
    return-void
.end method

.method public a(I)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    move v1, v0

    .line 3
    :goto_0
    const/16 v2, 0x15

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    if-ge v1, v2, :cond_2

    .line 7
    .line 8
    iget-boolean v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->C:Z

    .line 9
    .line 10
    const-string v4, " is not protected"

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    sget-object v0, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v2, "The VPN service is destroyed, the socket "

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {v0, p1}, LF2/a;->warn(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return v3

    .line 44
    :cond_0
    invoke-virtual {p0, p1}, Landroid/net/VpnService;->protect(I)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_1

    .line 49
    .line 50
    sget-object v1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 51
    .line 52
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    new-instance v2, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    const-string v3, "The socket with descriptor "

    .line 62
    .line 63
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string p1, " has been protected successfully"

    .line 70
    .line 71
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {v1, p1}, LF2/a;->debug(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    return v0

    .line 82
    :cond_1
    const/16 v2, 0x14

    .line 83
    .line 84
    if-eq v1, v2, :cond_2

    .line 85
    .line 86
    :try_start_0
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->A()Lt4/t;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    const-wide/16 v5, 0xfa

    .line 91
    .line 92
    invoke-interface {v2, v5, v6}, Lt4/t;->b(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    .line 94
    .line 95
    add-int/lit8 v1, v1, 0x1

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :catch_0
    move-exception v0

    .line 99
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    .line 104
    .line 105
    .line 106
    sget-object v1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 107
    .line 108
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    new-instance v2, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    const-string v5, "Interrupted between the protection tries, the socket "

    .line 118
    .line 119
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {v1, p1, v0}, LF2/a;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 133
    .line 134
    .line 135
    return v3

    .line 136
    :cond_2
    sget-object p1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 137
    .line 138
    invoke-static {p1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    const-string v0, "VPN service cannot protect socket after 20 tries"

    .line 143
    .line 144
    invoke-virtual {p1, v0}, LF2/a;->warn(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    return v3
.end method

.method public c(Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->v:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 5
    .line 6
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    iget-object v3, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->A:Lcom/adguard/android/service/vpn/b;

    .line 11
    .line 12
    new-instance v4, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v5, "Request \'stop service internal\' received, revokeBySystem="

    .line 18
    .line 19
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v5, ", current state info="

    .line 26
    .line 27
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v2, v3}, LF2/a;->info(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->A:Lcom/adguard/android/service/vpn/b;

    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/adguard/android/service/vpn/b;->b()Lcom/adguard/android/service/vpn/b$b;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    sget-object v3, Lcom/adguard/android/service/vpn/b$b;->Stopped:Lcom/adguard/android/service/vpn/b$b;

    .line 47
    .line 48
    if-ne v2, v3, :cond_0

    .line 49
    .line 50
    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->z:Ln1/b;

    .line 51
    .line 52
    if-nez v2, :cond_0

    .line 53
    .line 54
    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->w:Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;

    .line 55
    .line 56
    if-nez v2, :cond_0

    .line 57
    .line 58
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const-string v1, "VPN service has already been stopped, let\'s only post the actual state"

    .line 63
    .line 64
    invoke-virtual {p1, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->o()Lp2/e;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iget-object v1, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->A:Lcom/adguard/android/service/vpn/b;

    .line 72
    .line 73
    const-class v2, Lcom/adguard/android/service/vpn/b;

    .line 74
    .line 75
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-interface {p1, v2, v1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    .line 81
    .line 82
    monitor-exit v0

    .line 83
    return-void

    .line 84
    :catchall_0
    move-exception p1

    .line 85
    goto :goto_1

    .line 86
    :cond_0
    if-eqz p1, :cond_1

    .line 87
    .line 88
    :try_start_1
    sget-object p1, Lcom/adguard/android/service/vpn/b$a;->VpnRevokedBySystem:Lcom/adguard/android/service/vpn/b$a;

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    sget-object p1, Lcom/adguard/android/service/vpn/b$a;->Unknown:Lcom/adguard/android/service/vpn/b$a;

    .line 92
    .line 93
    :goto_0
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/vpn/LocalVpnService;->m(Lcom/adguard/android/service/vpn/b$a;)V

    .line 94
    .line 95
    .line 96
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    const-string v1, "The VPN service is stopped"

    .line 101
    .line 102
    invoke-virtual {p1, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    sget-object p1, Lm6/E;->a:Lm6/E;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 106
    .line 107
    monitor-exit v0

    .line 108
    return-void

    .line 109
    :goto_1
    monitor-exit v0

    .line 110
    throw p1
.end method

.method public final m(Lcom/adguard/android/service/vpn/b$a;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->v:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->F()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 5
    .line 6
    .line 7
    :try_start_1
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 8
    .line 9
    .line 10
    :try_start_2
    new-instance v1, Lcom/adguard/android/service/vpn/b;

    .line 11
    .line 12
    sget-object v2, Lcom/adguard/android/service/vpn/b$b;->Stopped:Lcom/adguard/android/service/vpn/b$b;

    .line 13
    .line 14
    invoke-direct {v1, v2, p1}, Lcom/adguard/android/service/vpn/b;-><init>(Lcom/adguard/android/service/vpn/b$b;Lcom/adguard/android/service/vpn/b$a;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v1}, Lcom/adguard/android/service/vpn/LocalVpnService;->G(Lcom/adguard/android/service/vpn/b;)V

    .line 18
    .line 19
    .line 20
    sget-object p1, Lm6/E;->a:Lm6/E;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 21
    .line 22
    monitor-exit v0

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_0

    .line 26
    :catchall_1
    move-exception v1

    .line 27
    :try_start_3
    new-instance v2, Lcom/adguard/android/service/vpn/b;

    .line 28
    .line 29
    sget-object v3, Lcom/adguard/android/service/vpn/b$b;->Stopped:Lcom/adguard/android/service/vpn/b$b;

    .line 30
    .line 31
    invoke-direct {v2, v3, p1}, Lcom/adguard/android/service/vpn/b;-><init>(Lcom/adguard/android/service/vpn/b$b;Lcom/adguard/android/service/vpn/b$a;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v2}, Lcom/adguard/android/service/vpn/LocalVpnService;->G(Lcom/adguard/android/service/vpn/b;)V

    .line 35
    .line 36
    .line 37
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 38
    :catchall_2
    move-exception v1

    .line 39
    :try_start_4
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 40
    .line 41
    .line 42
    :try_start_5
    new-instance v2, Lcom/adguard/android/service/vpn/b;

    .line 43
    .line 44
    sget-object v3, Lcom/adguard/android/service/vpn/b$b;->Stopped:Lcom/adguard/android/service/vpn/b$b;

    .line 45
    .line 46
    invoke-direct {v2, v3, p1}, Lcom/adguard/android/service/vpn/b;-><init>(Lcom/adguard/android/service/vpn/b$b;Lcom/adguard/android/service/vpn/b$a;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v2}, Lcom/adguard/android/service/vpn/LocalVpnService;->G(Lcom/adguard/android/service/vpn/b;)V

    .line 50
    .line 51
    .line 52
    throw v1

    .line 53
    :catchall_3
    move-exception v1

    .line 54
    new-instance v2, Lcom/adguard/android/service/vpn/b;

    .line 55
    .line 56
    sget-object v3, Lcom/adguard/android/service/vpn/b$b;->Stopped:Lcom/adguard/android/service/vpn/b$b;

    .line 57
    .line 58
    invoke-direct {v2, v3, p1}, Lcom/adguard/android/service/vpn/b;-><init>(Lcom/adguard/android/service/vpn/b$b;Lcom/adguard/android/service/vpn/b$a;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v2}, Lcom/adguard/android/service/vpn/LocalVpnService;->G(Lcom/adguard/android/service/vpn/b;)V

    .line 62
    .line 63
    .line 64
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 65
    :goto_0
    monitor-exit v0

    .line 66
    throw p1
.end method

.method public final n(Ln1/g;)Landroid/os/ParcelFileDescriptor;
    .locals 4

    .line 1
    new-instance v0, Landroid/net/VpnService$Builder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroid/net/VpnService$Builder;-><init>(Landroid/net/VpnService;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->p()Ls1/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Ls1/a;->i()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Landroid/net/VpnService$Builder;->setSession(Ljava/lang/String;)Landroid/net/VpnService$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1}, Ln1/g;->o()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {v0, v1}, Landroid/net/VpnService$Builder;->setMtu(I)Landroid/net/VpnService$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "setMtu(...)"

    .line 27
    .line 28
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, Ln1/e;->j(Landroid/net/VpnService$Builder;)Landroid/net/VpnService$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Ln1/e;->k(Landroid/net/VpnService$Builder;)Landroid/net/VpnService$Builder;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v2, "getApplicationContext(...)"

    .line 44
    .line 45
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v0, v1, p1}, Ln1/e;->c(Landroid/net/VpnService$Builder;Landroid/content/Context;Ln1/g;)Landroid/net/VpnService$Builder;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v0, p1}, Ln1/e;->d(Landroid/net/VpnService$Builder;Ln1/g;)Landroid/net/VpnService$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p1}, Ln1/g;->f()LW2/a;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {v0, v1}, Ln1/e;->a(Landroid/net/VpnService$Builder;LW2/a;)Landroid/net/VpnService$Builder;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v1}, Ln1/e;->f(Landroid/content/Context;)Landroid/app/PendingIntent;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v0, v1}, Landroid/net/VpnService$Builder;->setConfigureIntent(Landroid/app/PendingIntent;)Landroid/net/VpnService$Builder;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const-string v1, "setConfigureIntent(...)"

    .line 80
    .line 81
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Ln1/g;->e()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    invoke-static {v0, p1}, Ln1/e;->b(Landroid/net/VpnService$Builder;Z)Landroid/net/VpnService$Builder;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p1}, Landroid/net/VpnService$Builder;->establish()Landroid/os/ParcelFileDescriptor;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    sget-object v0, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 97
    .line 98
    invoke-static {v0}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    if-eqz p1, :cond_0

    .line 103
    .line 104
    const/4 v1, 0x1

    .line 105
    goto :goto_0

    .line 106
    :cond_0
    const/4 v1, 0x0

    .line 107
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 110
    .line 111
    .line 112
    const-string v3, "TUN interface establishment result: "

    .line 113
    .line 114
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    return-object p1
.end method

.method public final o()Lp2/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->n:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lp2/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public onCreate()V
    .locals 7

    .line 1
    invoke-super {p0}, LV2/a;->onCreate()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->y()Ln1/l;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p0}, Ln1/l;->b(Ln1/k;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->q()Ln1/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->E:Lkotlin/jvm/functions/Function1;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->F:Lkotlin/jvm/functions/Function1;

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, Ln1/c;->c(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->D:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->o()Lp2/e;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v6, Lcom/adguard/android/service/vpn/LocalVpnService$b;

    .line 29
    .line 30
    invoke-direct {v6, p0}, Lcom/adguard/android/service/vpn/LocalVpnService$b;-><init>(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    const-class v2, Ln1/a;

    .line 34
    .line 35
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const/4 v3, 0x0

    .line 40
    const/4 v4, 0x0

    .line 41
    const/4 v5, 0x1

    .line 42
    invoke-interface/range {v1 .. v6}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public onDestroy()V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->C:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->y()Ln1/l;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p0}, Ln1/l;->c(Ln1/k;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->q()Ln1/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->E:Lkotlin/jvm/functions/Function1;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->F:Lkotlin/jvm/functions/Function1;

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, Ln1/c;->d(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    const/4 v1, 0x2

    .line 24
    const/4 v2, 0x0

    .line 25
    :try_start_0
    invoke-super {p0}, LV2/a;->onDestroy()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->o()Lp2/e;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    iget-object v4, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->D:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-static {v3, v4, v2, v1, v0}, Lp2/e$a;->b(Lp2/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception v3

    .line 39
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->o()Lp2/e;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    iget-object v5, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->D:Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-static {v4, v5, v2, v1, v0}, Lp2/e$a;->b(Lp2/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    throw v3
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, LV2/a;->b(Landroid/content/Intent;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->B()Lp2/M;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Lp2/M;->getBackground()Lp2/O;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v2, Lcom/adguard/android/service/vpn/LocalVpnService$c;

    .line 18
    .line 19
    invoke-direct {v2, p0, p1, p2, p3}, Lcom/adguard/android/service/vpn/LocalVpnService$c;-><init>(Lcom/adguard/android/service/vpn/LocalVpnService;Landroid/content/Intent;II)V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v2}, Lp2/O;->a(LB6/a;)V

    .line 23
    .line 24
    .line 25
    return v1
.end method

.method public final p()Ls1/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->m:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ls1/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final q()Ln1/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->t:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ln1/c;

    .line 8
    .line 9
    return-object v0
.end method

.method public final r()LE/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->i:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LE/l;

    .line 8
    .line 9
    return-object v0
.end method

.method public final s()LF/x;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->j:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LF/x;

    .line 8
    .line 9
    return-object v0
.end method

.method public final t(Z)Ljava/io/File;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    sget-object p1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v1, "PCAP file should not be written, do nothing"

    .line 11
    .line 12
    invoke-virtual {p1, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    :try_start_0
    new-instance p1, Ljava/io/File;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService;->u()Lh/m;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Lh/m;->a()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-direct {p1, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    move-object v0, p1

    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception p1

    .line 32
    sget-object v1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    .line 33
    .line 34
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LF2/a;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v2, "The error occurred while getting a PCAP file"

    .line 39
    .line 40
    invoke-virtual {v1, v2, p1}, LF2/a;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    return-object v0
.end method

.method public final u()Lh/m;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->l:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lh/m;

    .line 8
    .line 9
    return-object v0
.end method

.method public final v()LN0/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->p:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LN0/g;

    .line 8
    .line 9
    return-object v0
.end method

.method public final w()LS0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->q:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LS0/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final x()LU0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->r:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LU0/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final y()Ln1/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->s:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ln1/l;

    .line 8
    .line 9
    return-object v0
.end method

.method public final z()LW0/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService;->k:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LW0/d;

    .line 8
    .line 9
    return-object v0
.end method
