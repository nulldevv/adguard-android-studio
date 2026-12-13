.class public final LY0/f;
.super Ljava/lang/Object;
.source "ProtectionSettingsManagerImpl.kt"

# interfaces
.implements LY0/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY0/f$b;,
        LY0/f$c;,
        LY0/f$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008A\u0018\u0000 \u00a5\u00012\u00020\u0001:\u0003\u00a6\u0001`B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u0019J\u0017\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008!\u0010\"JE\u0010)\u001a\u00020&2\u000c\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u00170#2\u0012\u0010\'\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020&0%2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100%H\u0002\u00a2\u0006\u0004\u0008)\u0010*J/\u0010,\u001a\u00020&2\u0008\u0010$\u001a\u0004\u0018\u00010+2\u0014\u0010(\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0004\u0012\u00020\u00100%H\u0002\u00a2\u0006\u0004\u0008,\u0010-J+\u0010/\u001a\u00020&2\u0006\u0010$\u001a\u00020.2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00100%H\u0002\u00a2\u0006\u0004\u0008/\u00100J\u000f\u00102\u001a\u000201H\u0016\u00a2\u0006\u0004\u00082\u00103J\u0019\u00104\u001a\u00020\u00102\u0008\u0010$\u001a\u0004\u0018\u00010+H\u0016\u00a2\u0006\u0004\u00084\u00105J\u0019\u00106\u001a\u00020\u00102\u0008\u0010$\u001a\u0004\u0018\u00010+H\u0016\u00a2\u0006\u0004\u00086\u00105J\u001d\u00108\u001a\u00020\u00102\u000c\u0010$\u001a\u0008\u0012\u0004\u0012\u0002070#H\u0016\u00a2\u0006\u0004\u00088\u00109J\u001d\u0010;\u001a\u00020:2\u000c\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u00170#H\u0016\u00a2\u0006\u0004\u0008;\u0010<J\u001d\u0010=\u001a\u00020&2\u000c\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u00170#H\u0016\u00a2\u0006\u0004\u0008=\u0010>J\u001d\u0010?\u001a\u00020&2\u000c\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u00170#H\u0016\u00a2\u0006\u0004\u0008?\u0010>J\u0019\u0010@\u001a\u00020&2\u0008\u0010$\u001a\u0004\u0018\u00010+H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ\u0019\u0010B\u001a\u00020&2\u0008\u0010$\u001a\u0004\u0018\u00010+H\u0016\u00a2\u0006\u0004\u0008B\u0010AJ\u0017\u0010C\u001a\u00020&2\u0006\u0010$\u001a\u00020.H\u0016\u00a2\u0006\u0004\u0008C\u0010DJ\u0017\u0010E\u001a\u00020&2\u0006\u0010$\u001a\u00020.H\u0016\u00a2\u0006\u0004\u0008E\u0010DJ\u000f\u0010F\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008F\u0010\"J\u000f\u0010G\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008G\u0010\"J\u000f\u0010H\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008H\u0010\"J\u000f\u0010I\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008I\u0010\"J\u000f\u0010J\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008J\u0010\"J\u000f\u0010K\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008K\u0010\"J\u000f\u0010L\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008L\u0010\"J\u000f\u0010M\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008M\u0010\"J\u000f\u0010N\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008N\u0010\"J\u000f\u0010O\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008O\u0010\"J\u000f\u0010P\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008P\u0010\"J\u000f\u0010Q\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008Q\u0010\"J\u000f\u0010R\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008R\u0010\"J\u000f\u0010S\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008S\u0010\"J\u000f\u0010T\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008T\u0010\"J\u000f\u0010U\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008U\u0010\"J\u000f\u0010W\u001a\u00020VH\u0016\u00a2\u0006\u0004\u0008W\u0010XJ\u0017\u0010Z\u001a\u00020\u00102\u0006\u0010Y\u001a\u00020VH\u0016\u00a2\u0006\u0004\u0008Z\u0010[J\u0017\u0010^\u001a\u00020\u00102\u0006\u0010]\u001a\u00020\\H\u0016\u00a2\u0006\u0004\u0008^\u0010_R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008`\u0010aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008g\u0010hR\u001a\u0010l\u001a\u0008\u0012\u0004\u0012\u0002070#8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008j\u0010kR$\u0010q\u001a\u00020&2\u0006\u0010$\u001a\u00020&8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008m\u0010n\"\u0004\u0008o\u0010pR$\u0010t\u001a\u00020&2\u0006\u0010$\u001a\u00020&8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008r\u0010n\"\u0004\u0008s\u0010pR$\u0010x\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00178V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008u\u0010\u0019\"\u0004\u0008v\u0010wR$\u0010{\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00178V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008y\u0010\u0019\"\u0004\u0008z\u0010wR\u0014\u0010}\u001a\u00020\u00178VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008|\u0010\u0019R\'\u0010\u0082\u0001\u001a\u00020.2\u0006\u0010$\u001a\u00020.8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0004\u0008~\u0010\u007f\"\u0006\u0008\u0080\u0001\u0010\u0081\u0001R)\u0010\u0087\u0001\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u00138V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0083\u0001\u0010\u0084\u0001\"\u0006\u0008\u0085\u0001\u0010\u0086\u0001R\'\u0010\u008a\u0001\u001a\u00020&2\u0006\u0010$\u001a\u00020&8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0088\u0001\u0010n\"\u0005\u0008\u0089\u0001\u0010pR\'\u0010\u008d\u0001\u001a\u00020&2\u0006\u0010$\u001a\u00020&8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u008b\u0001\u0010n\"\u0005\u0008\u008c\u0001\u0010pR\u0017\u0010\u0090\u0001\u001a\u00020+8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u008e\u0001\u0010\u008f\u0001R\u0017\u0010\u0092\u0001\u001a\u00020+8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0091\u0001\u0010\u008f\u0001R\'\u0010\u0095\u0001\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00178V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0093\u0001\u0010\u0019\"\u0005\u0008\u0094\u0001\u0010wR\'\u0010\u0098\u0001\u001a\u00020&2\u0006\u0010$\u001a\u00020&8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0096\u0001\u0010n\"\u0005\u0008\u0097\u0001\u0010pR\'\u0010\u009b\u0001\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00178V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0099\u0001\u0010\u0019\"\u0005\u0008\u009a\u0001\u0010wR\'\u0010\u009e\u0001\u001a\u00020&2\u0006\u0010$\u001a\u00020&8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u009c\u0001\u0010n\"\u0005\u0008\u009d\u0001\u0010pR(\u0010\u00a1\u0001\u001a\u00020.2\u0006\u0010$\u001a\u00020.8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u009f\u0001\u0010\u007f\"\u0006\u0008\u00a0\u0001\u0010\u0081\u0001R(\u0010\u00a4\u0001\u001a\u00020.2\u0006\u0010$\u001a\u00020.8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00a2\u0001\u0010\u007f\"\u0006\u0008\u00a3\u0001\u0010\u0081\u0001\u00a8\u0006\u00a7\u0001"
    }
    d2 = {
        "LY0/f;",
        "LY0/c;",
        "LE1/P;",
        "storage",
        "La1/a;",
        "settingsManager",
        "LY0/d;",
        "assistant",
        "Lm3/e;",
        "bus",
        "Lm3/N;",
        "threading",
        "<init>",
        "(LE1/P;La1/a;LY0/d;Lm3/e;Lm3/N;)V",
        "Le4/b;",
        "event",
        "Le7/E;",
        "N6",
        "(Le4/b;)V",
        "Lcom/adguard/android/storage/RoutingMode;",
        "requestedMode",
        "Cb",
        "(Lcom/adguard/android/storage/RoutingMode;)Lcom/adguard/android/storage/RoutingMode;",
        "",
        "O2",
        "()Ljava/lang/String;",
        "S2",
        "c2",
        "e2",
        "LY0/f$c;",
        "list",
        "A5",
        "(LY0/f$c;)Ljava/lang/String;",
        "zb",
        "()V",
        "",
        "value",
        "Lkotlin/Function1;",
        "",
        "isValid",
        "write",
        "C7",
        "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z",
        "",
        "o7",
        "(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z",
        "",
        "s6",
        "(ILkotlin/jvm/functions/Function1;)Z",
        "LY0/c$b;",
        "R2",
        "()LY0/c$b;",
        "Ab",
        "(Ljava/lang/Long;)V",
        "Bb",
        "Lz1/o;",
        "wb",
        "(Ljava/util/List;)V",
        "LY0/a;",
        "Y8",
        "(Ljava/util/List;)LY0/a;",
        "b8",
        "(Ljava/util/List;)Z",
        "na",
        "q8",
        "(Ljava/lang/Long;)Z",
        "fb",
        "q7",
        "(I)Z",
        "c7",
        "x8",
        "y5",
        "i9",
        "w6",
        "La",
        "Q9",
        "S9",
        "d4",
        "O4",
        "Ra",
        "O7",
        "U9",
        "F7",
        "Ya",
        "Ba",
        "X8",
        "Le0/a;",
        "K1",
        "()Le0/a;",
        "params",
        "U0",
        "(Le0/a;)V",
        "LY0/b;",
        "protectionSettingsFromLink",
        "ma",
        "(LY0/b;)V",
        "c",
        "LE1/P;",
        "d",
        "La1/a;",
        "e",
        "LY0/d;",
        "Lm3/L;",
        "f",
        "Lm3/L;",
        "singleThread",
        "x",
        "()Ljava/util/List;",
        "portRanges",
        "Q1",
        "()Z",
        "m8",
        "(Z)V",
        "removedHtmlLogEnabled",
        "T1",
        "N9",
        "scriptletsDebuggingEnabled",
        "L1",
        "b2",
        "(Ljava/lang/String;)V",
        "excludedPackagesAndUids",
        "X",
        "w0",
        "quicBypassPackages",
        "f2",
        "certificatesCacheDir",
        "y0",
        "()I",
        "v4",
        "(I)V",
        "proxyPort",
        "w3",
        "()Lcom/adguard/android/storage/RoutingMode;",
        "b3",
        "(Lcom/adguard/android/storage/RoutingMode;)V",
        "routingMode",
        "u0",
        "ra",
        "reconfigureAutoProxyOnNetworkChange",
        "d0",
        "I6",
        "lastTimeProtectionEnabled",
        "h3",
        "()J",
        "vpnRevocationRecoveryDelay",
        "h1",
        "vpnRevocationRecoveryRescheduleDelay",
        "s1",
        "T9",
        "excludedIPv4Routes",
        "F1",
        "G9",
        "ipv6FilteringEnabled",
        "v0",
        "fa",
        "excludedIPv6Routes",
        "O",
        "T3",
        "tcpKeepAliveProbes",
        "K0",
        "xb",
        "tcpKeepAliveIdleTimeSeconds",
        "V",
        "yb",
        "tcpKeepAliveTimeoutSeconds",
        "g",
        "b",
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
.field public static final g:LY0/f$b;

.field public static final h:LC3/n;


# instance fields
.field public final c:LE1/P;

.field public final d:La1/a;

.field public final e:LY0/d;

.field public final f:Lm3/L;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LY0/f$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LY0/f$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LY0/f;->g:LY0/f$b;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LY0/c;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LY0/f;->h:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(LE1/P;La1/a;LY0/d;Lm3/e;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "storage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "settingsManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "assistant"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "bus"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "threading"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LY0/f;->c:LE1/P;

    .line 30
    .line 31
    iput-object p2, p0, LY0/f;->d:La1/a;

    .line 32
    .line 33
    iput-object p3, p0, LY0/f;->e:LY0/d;

    .line 34
    .line 35
    const-string p1, "protection-settings-manager-initialization"

    .line 36
    .line 37
    invoke-interface {p5, p1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p0, LY0/f;->f:Lm3/L;

    .line 42
    .line 43
    new-instance p2, LY0/f$a;

    .line 44
    .line 45
    invoke-direct {p2, p0, p4}, LY0/f$a;-><init>(LY0/f;Lm3/e;)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p1, p2}, Lm3/P;->d(Lt7/a;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public static final synthetic D(LY0/f;Le4/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LY0/f;->N6(Le4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final N6(Le4/b;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Le4/b;->a()Le4/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lz1/p;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lz1/p;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 14
    .line 15
    sget-object v0, LY0/f;->h:LC3/n;

    .line 16
    .line 17
    invoke-virtual {p1}, Le4/b;->a()Le4/c;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v2, "Unknown storage key: "

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-interface {v0, p1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_1
    sget-object p1, LY0/f$d;->a:[I

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    aget p1, p1, v0

    .line 49
    .line 50
    const/4 v0, 0x1

    .line 51
    if-eq p1, v0, :cond_2

    .line 52
    .line 53
    const/4 v0, 0x2

    .line 54
    if-eq p1, v0, :cond_2

    .line 55
    .line 56
    const/4 v0, 0x3

    .line 57
    if-eq p1, v0, :cond_2

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    invoke-virtual {p0}, LY0/f;->zb()V

    .line 61
    .line 62
    .line 63
    :goto_1
    return-void
.end method

.method public static final synthetic R0(LY0/f;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LY0/f;->zb()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final o7(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Long;",
            "Le7/E;",
            ">;)Z"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v0, v0, v2

    .line 10
    .line 11
    if-gtz v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    return p1
.end method

.method public static final synthetic z()LC3/n;
    .locals 1

    .line 1
    sget-object v0, LY0/f;->h:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final A5(LY0/f$c;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LY0/f$d;->c:[I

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
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    const-string p1, "/preset/routes_equipment/ipv4_routes_exclusions.txt"

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Le7/l;

    .line 22
    .line 23
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    const-string p1, "/preset/routes_equipment/ipv4_routes_exclusions_fujitsu.txt"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    const-string p1, "/preset/routes_equipment/ipv4_routes_exclusions_fujitsu_only_reserved.txt"

    .line 31
    .line 32
    :goto_0
    return-object p1
.end method

.method public Ab(Ljava/lang/Long;)V
    .locals 3

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LY0/f;->e:LY0/d;

    .line 6
    .line 7
    invoke-interface {p1}, LY0/d;->j()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    invoke-interface {v0, p1}, LE1/P;->B3(Ljava/lang/Long;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public Ba()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->K3(Ljava/lang/Integer;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Bb(Ljava/lang/Long;)V
    .locals 3

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LY0/f;->e:LY0/d;

    .line 6
    .line 7
    invoke-interface {p1}, LY0/d;->a()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    invoke-interface {v0, p1}, LE1/P;->C3(Ljava/lang/Long;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final C7(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;)Z"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-static {p1, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v1}, LN8/o;->c1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-static {v0}, Lx3/w;->b(Ljava/util/List;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    new-instance v1, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    :cond_1
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    const/4 v9, 0x1

    .line 58
    if-eqz v2, :cond_2

    .line 59
    .line 60
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    move-object v3, v2

    .line 65
    check-cast v3, Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {v3}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    xor-int/2addr v3, v9

    .line 72
    if-eqz v3, :cond_1

    .line 73
    .line 74
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_4

    .line 87
    .line 88
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    check-cast v1, Ljava/lang/String;

    .line 93
    .line 94
    invoke-interface {p2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    check-cast v1, Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-nez v1, :cond_3

    .line 105
    .line 106
    const/4 p1, 0x0

    .line 107
    return p1

    .line 108
    :cond_4
    const/16 v7, 0x3e

    .line 109
    .line 110
    const/4 v8, 0x0

    .line 111
    const-string v1, "\n"

    .line 112
    .line 113
    const/4 v2, 0x0

    .line 114
    const/4 v3, 0x0

    .line 115
    const/4 v4, 0x0

    .line 116
    const/4 v5, 0x0

    .line 117
    const/4 v6, 0x0

    .line 118
    invoke-static/range {v0 .. v8}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    return v9
.end method

.method public final Cb(Lcom/adguard/android/storage/RoutingMode;)Lcom/adguard/android/storage/RoutingMode;
    .locals 4

    .line 1
    sget-object v0, LI5/c;->a:LI5/c;

    .line 2
    .line 3
    invoke-virtual {v0}, LI5/c;->f()LI5/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, LI5/b$a;->a:LI5/b$a;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    xor-int/2addr v0, v1

    .line 15
    sget-object v2, Lk3/a;->a:Lk3/a;

    .line 16
    .line 17
    invoke-virtual {v2}, Lk3/a;->e()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    sget-object v0, LY0/f$d;->b:[I

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    aget v0, v0, v3

    .line 31
    .line 32
    if-eq v0, v1, :cond_2

    .line 33
    .line 34
    const/4 v1, 0x2

    .line 35
    if-eq v0, v1, :cond_3

    .line 36
    .line 37
    const/4 v1, 0x3

    .line 38
    if-ne v0, v1, :cond_1

    .line 39
    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    sget-object p1, Lcom/adguard/android/storage/RoutingMode;->LocalVpn:Lcom/adguard/android/storage/RoutingMode;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    new-instance p1, Le7/l;

    .line 46
    .line 47
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 48
    .line 49
    .line 50
    throw p1

    .line 51
    :cond_2
    sget-object p1, Lcom/adguard/android/storage/RoutingMode;->LocalVpn:Lcom/adguard/android/storage/RoutingMode;

    .line 52
    .line 53
    :cond_3
    :goto_0
    return-object p1
.end method

.method public F1()Z
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->F1()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LY0/f;->e:LY0/d;

    .line 15
    .line 16
    invoke-interface {v0}, LY0/d;->l()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public F7()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->y3(Ljava/lang/Integer;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public G9(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/P;->z3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public I6(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/P;->H3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public K0()I
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->K0()Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LY0/f;->e:LY0/d;

    .line 15
    .line 16
    invoke-interface {v0}, LY0/d;->b()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public K1()Le0/a;
    .locals 18

    .line 1
    new-instance v17, Le0/a;

    .line 2
    .line 3
    move-object/from16 v0, v17

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p0}, LY0/f;->x()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual/range {p0 .. p0}, LY0/f;->Q1()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual/range {p0 .. p0}, LY0/f;->T1()Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual/range {p0 .. p0}, LY0/f;->L1()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual/range {p0 .. p0}, LY0/f;->s1()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual/range {p0 .. p0}, LY0/f;->v0()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    invoke-virtual/range {p0 .. p0}, LY0/f;->F1()Z

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    invoke-virtual/range {p0 .. p0}, LY0/f;->u0()Z

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    invoke-virtual/range {p0 .. p0}, LY0/f;->y0()I

    .line 54
    .line 55
    .line 56
    move-result v9

    .line 57
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    invoke-virtual/range {p0 .. p0}, LY0/f;->w3()Lcom/adguard/android/storage/RoutingMode;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    invoke-virtual/range {p0 .. p0}, LY0/f;->h3()J

    .line 66
    .line 67
    .line 68
    move-result-wide v11

    .line 69
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 70
    .line 71
    .line 72
    move-result-object v11

    .line 73
    invoke-virtual/range {p0 .. p0}, LY0/f;->h1()J

    .line 74
    .line 75
    .line 76
    move-result-wide v12

    .line 77
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 78
    .line 79
    .line 80
    move-result-object v12

    .line 81
    invoke-virtual/range {p0 .. p0}, LY0/f;->X()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v13

    .line 85
    invoke-virtual/range {p0 .. p0}, LY0/f;->O()Z

    .line 86
    .line 87
    .line 88
    move-result v14

    .line 89
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 90
    .line 91
    .line 92
    move-result-object v14

    .line 93
    invoke-virtual/range {p0 .. p0}, LY0/f;->K0()I

    .line 94
    .line 95
    .line 96
    move-result v15

    .line 97
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v15

    .line 101
    invoke-virtual/range {p0 .. p0}, LY0/f;->V()I

    .line 102
    .line 103
    .line 104
    move-result v16

    .line 105
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    .line 108
    move-result-object v16

    .line 109
    invoke-direct/range {v0 .. v16}, Le0/a;-><init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/storage/RoutingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 110
    .line 111
    .line 112
    return-object v17
.end method

.method public L1()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->L1()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LY0/f;->O2()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    return-object v0
.end method

.method public La()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->w0(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public N9(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/P;->A3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public O()Z
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->O()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LY0/f;->e:LY0/d;

    .line 15
    .line 16
    invoke-interface {v0}, LY0/d;->f()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public final O2()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lx5/b;->a:Lx5/b;

    .line 2
    .line 3
    const-string v1, "/preset/pkg_exclusions.txt"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lx5/b;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const-string v0, ""

    .line 12
    .line 13
    :cond_0
    return-object v0
.end method

.method public O4()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->z3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public O7()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->I3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Q1()Z
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->Q1()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LY0/f;->e:LY0/d;

    .line 15
    .line 16
    invoke-interface {v0}, LY0/d;->i()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public Q9()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->B3(Ljava/lang/Long;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public R2()LY0/c$b;
    .locals 10

    .line 1
    new-instance v9, LY0/c$b;

    .line 2
    .line 3
    invoke-virtual {p0}, LY0/f;->y0()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, LY0/f;->w3()Lcom/adguard/android/storage/RoutingMode;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p0}, LY0/f;->F1()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-virtual {p0}, LY0/f;->s1()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lx3/e;->c(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-virtual {p0}, LY0/f;->v0()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lx3/e;->c(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-virtual {p0}, LY0/f;->O()Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    invoke-virtual {p0}, LY0/f;->K0()I

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    invoke-virtual {p0}, LY0/f;->V()I

    .line 40
    .line 41
    .line 42
    move-result v8

    .line 43
    move-object v0, v9

    .line 44
    invoke-direct/range {v0 .. v8}, LY0/c$b;-><init>(ILcom/adguard/android/storage/RoutingMode;ZLjava/util/List;Ljava/util/List;ZII)V

    .line 45
    .line 46
    .line 47
    return-object v9
.end method

.method public Ra()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->F3(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final S2()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lx5/b;->a:Lx5/b;

    .line 2
    .line 3
    const-string v1, "/preset/quic_pkg_exclusions.txt"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lx5/b;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const-string v0, ""

    .line 12
    .line 13
    :cond_0
    return-object v0
.end method

.method public S9()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->C3(Ljava/lang/Long;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public T1()Z
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->T1()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LY0/f;->e:LY0/d;

    .line 15
    .line 16
    invoke-interface {v0}, LY0/d;->h()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public T3(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/P;->I3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public T9(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/P;->G3(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public U0(Le0/a;)V
    .locals 4

    .line 1
    const-string v0, "params"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Le0/a;->g()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LY0/f;->x()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, v0}, LY0/f;->wb(Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p1}, Le0/a;->k()Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p0}, LY0/f;->Q1()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eq v1, v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0, v0}, LY0/f;->m8(Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {p1}, Le0/a;->m()Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-virtual {p0}, LY0/f;->T1()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eq v1, v0, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0, v0}, LY0/f;->N9(Z)V

    .line 61
    .line 62
    .line 63
    :cond_2
    invoke-virtual {p1}, Le0/a;->e()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    invoke-virtual {p0}, LY0/f;->L1()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-nez v1, :cond_3

    .line 78
    .line 79
    invoke-virtual {p0, v0}, LY0/f;->b2(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_3
    invoke-virtual {p1}, Le0/a;->h()Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    if-eqz v0, :cond_4

    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    invoke-virtual {p0}, LY0/f;->y0()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eq v1, v0, :cond_4

    .line 97
    .line 98
    invoke-virtual {p0, v0}, LY0/f;->v4(I)V

    .line 99
    .line 100
    .line 101
    :cond_4
    invoke-virtual {p1}, Le0/a;->l()Lcom/adguard/android/storage/RoutingMode;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    if-eqz v0, :cond_5

    .line 106
    .line 107
    invoke-virtual {p0, v0}, LY0/f;->Cb(Lcom/adguard/android/storage/RoutingMode;)Lcom/adguard/android/storage/RoutingMode;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {p0}, LY0/f;->w3()Lcom/adguard/android/storage/RoutingMode;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    if-eq v1, v0, :cond_5

    .line 116
    .line 117
    invoke-virtual {p0, v0}, LY0/f;->b3(Lcom/adguard/android/storage/RoutingMode;)V

    .line 118
    .line 119
    .line 120
    :cond_5
    invoke-virtual {p1}, Le0/a;->q()Ljava/lang/Long;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    if-eqz v0, :cond_6

    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 127
    .line 128
    .line 129
    move-result-wide v0

    .line 130
    invoke-virtual {p0}, LY0/f;->h3()J

    .line 131
    .line 132
    .line 133
    move-result-wide v2

    .line 134
    cmp-long v2, v2, v0

    .line 135
    .line 136
    if-eqz v2, :cond_6

    .line 137
    .line 138
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {p0, v0}, LY0/f;->Ab(Ljava/lang/Long;)V

    .line 143
    .line 144
    .line 145
    :cond_6
    invoke-virtual {p1}, Le0/a;->r()Ljava/lang/Long;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    if-eqz v0, :cond_7

    .line 150
    .line 151
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 152
    .line 153
    .line 154
    move-result-wide v0

    .line 155
    invoke-virtual {p0}, LY0/f;->h1()J

    .line 156
    .line 157
    .line 158
    move-result-wide v2

    .line 159
    cmp-long v2, v2, v0

    .line 160
    .line 161
    if-eqz v2, :cond_7

    .line 162
    .line 163
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {p0, v0}, LY0/f;->Bb(Ljava/lang/Long;)V

    .line 168
    .line 169
    .line 170
    :cond_7
    invoke-virtual {p1}, Le0/a;->i()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    if-eqz v0, :cond_8

    .line 175
    .line 176
    invoke-virtual {p0}, LY0/f;->X()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    if-nez v1, :cond_8

    .line 185
    .line 186
    invoke-virtual {p0, v0}, LY0/f;->w0(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    :cond_8
    invoke-virtual {p1}, Le0/a;->c()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    if-eqz v0, :cond_9

    .line 194
    .line 195
    invoke-virtual {p0}, LY0/f;->s1()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    if-nez v1, :cond_9

    .line 204
    .line 205
    invoke-virtual {p0, v0}, LY0/f;->T9(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    :cond_9
    invoke-virtual {p1}, Le0/a;->d()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    if-eqz v0, :cond_a

    .line 213
    .line 214
    invoke-virtual {p0}, LY0/f;->v0()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    if-nez v1, :cond_a

    .line 223
    .line 224
    invoke-virtual {p0, v0}, LY0/f;->fa(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    :cond_a
    invoke-virtual {p1}, Le0/a;->f()Ljava/lang/Boolean;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    if-eqz v0, :cond_b

    .line 232
    .line 233
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    invoke-virtual {p0}, LY0/f;->F1()Z

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    if-eq v1, v0, :cond_b

    .line 242
    .line 243
    invoke-virtual {p0, v0}, LY0/f;->G9(Z)V

    .line 244
    .line 245
    .line 246
    :cond_b
    invoke-virtual {p1}, Le0/a;->j()Ljava/lang/Boolean;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    if-eqz v0, :cond_c

    .line 251
    .line 252
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    invoke-virtual {p0}, LY0/f;->u0()Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-eq v1, v0, :cond_c

    .line 261
    .line 262
    invoke-virtual {p0, v0}, LY0/f;->ra(Z)V

    .line 263
    .line 264
    .line 265
    :cond_c
    invoke-virtual {p1}, Le0/a;->o()Ljava/lang/Boolean;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    if-eqz v0, :cond_d

    .line 270
    .line 271
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    invoke-virtual {p0}, LY0/f;->O()Z

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    if-eq v1, v0, :cond_d

    .line 280
    .line 281
    invoke-virtual {p0, v0}, LY0/f;->T3(Z)V

    .line 282
    .line 283
    .line 284
    :cond_d
    invoke-virtual {p1}, Le0/a;->n()Ljava/lang/Integer;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    if-eqz v0, :cond_e

    .line 289
    .line 290
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 291
    .line 292
    .line 293
    move-result v0

    .line 294
    invoke-virtual {p0}, LY0/f;->K0()I

    .line 295
    .line 296
    .line 297
    move-result v1

    .line 298
    if-eq v1, v0, :cond_e

    .line 299
    .line 300
    invoke-virtual {p0, v0}, LY0/f;->xb(I)V

    .line 301
    .line 302
    .line 303
    :cond_e
    invoke-virtual {p1}, Le0/a;->p()Ljava/lang/Integer;

    .line 304
    .line 305
    .line 306
    move-result-object p1

    .line 307
    if-eqz p1, :cond_f

    .line 308
    .line 309
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 310
    .line 311
    .line 312
    move-result p1

    .line 313
    invoke-virtual {p0}, LY0/f;->V()I

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    if-eq v0, p1, :cond_f

    .line 318
    .line 319
    invoke-virtual {p0, p1}, LY0/f;->yb(I)V

    .line 320
    .line 321
    .line 322
    :cond_f
    return-void
.end method

.method public U9()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->D3(Ljava/lang/Integer;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public V()I
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->V()Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LY0/f;->e:LY0/d;

    .line 15
    .line 16
    invoke-interface {v0}, LY0/d;->m()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public X()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->X()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LY0/f;->S2()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    return-object v0
.end method

.method public X8()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->x3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Y8(Ljava/util/List;)LY0/a;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "LY0/a;"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v1}, Lx3/v;->e(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Ljava/lang/String;

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    new-instance p1, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_a

    .line 58
    .line 59
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    move-object v2, v1

    .line 64
    check-cast v2, Ljava/lang/String;

    .line 65
    .line 66
    const-string v1, ".."

    .line 67
    .line 68
    filled-new-array {v1}, [Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    const/4 v6, 0x6

    .line 73
    const/4 v7, 0x0

    .line 74
    const/4 v4, 0x0

    .line 75
    const/4 v5, 0x0

    .line 76
    invoke-static/range {v2 .. v7}, LN8/o;->D0(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    new-instance v2, Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    :cond_2
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-eqz v3, :cond_3

    .line 94
    .line 95
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    check-cast v3, Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {v3}, LN8/o;->m(Ljava/lang/String;)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    if-eqz v3, :cond_2

    .line 106
    .line 107
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_3
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    const/4 v3, 0x2

    .line 116
    if-eq v1, v3, :cond_4

    .line 117
    .line 118
    sget-object p1, LY0/a;->IncorrectSyntax:LY0/a;

    .line 119
    .line 120
    return-object p1

    .line 121
    :cond_4
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-eqz v1, :cond_5

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_5
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    :cond_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    if-eqz v3, :cond_8

    .line 137
    .line 138
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    check-cast v3, Ljava/lang/Number;

    .line 143
    .line 144
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    if-ltz v3, :cond_7

    .line 149
    .line 150
    const v4, 0xffff

    .line 151
    .line 152
    .line 153
    if-le v3, v4, :cond_6

    .line 154
    .line 155
    :cond_7
    sget-object p1, LY0/a;->ValueOutOfRange:LY0/a;

    .line 156
    .line 157
    return-object p1

    .line 158
    :cond_8
    :goto_3
    const/4 v1, 0x0

    .line 159
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    check-cast v3, Ljava/lang/Number;

    .line 164
    .line 165
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    const/4 v4, 0x1

    .line 170
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    check-cast v5, Ljava/lang/Number;

    .line 175
    .line 176
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    if-lt v3, v5, :cond_9

    .line 181
    .line 182
    sget-object p1, LY0/a;->FirstPortGreater:LY0/a;

    .line 183
    .line 184
    return-object p1

    .line 185
    :cond_9
    new-instance v3, Lz1/o;

    .line 186
    .line 187
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    check-cast v1, Ljava/lang/Number;

    .line 192
    .line 193
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    check-cast v2, Ljava/lang/Number;

    .line 202
    .line 203
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 204
    .line 205
    .line 206
    move-result v2

    .line 207
    invoke-direct {v3, v1, v2}, Lz1/o;-><init>(II)V

    .line 208
    .line 209
    .line 210
    invoke-interface {p1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    goto/16 :goto_1

    .line 214
    .line 215
    :cond_a
    invoke-virtual {p0, p1}, LY0/f;->wb(Ljava/util/List;)V

    .line 216
    .line 217
    .line 218
    sget-object p1, LY0/a;->Written:LY0/a;

    .line 219
    .line 220
    return-object p1
.end method

.method public Ya()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->b3(Lcom/adguard/android/storage/RoutingMode;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public b2(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/P;->b2(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public b3(Lcom/adguard/android/storage/RoutingMode;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/P;->b3(Lcom/adguard/android/storage/RoutingMode;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public b8(Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, LY0/f$e;->e:LY0/f$e;

    .line 8
    .line 9
    new-instance v1, LY0/f$f;

    .line 10
    .line 11
    invoke-direct {v1, p0}, LY0/f$f;-><init>(LY0/f;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1, v0, v1}, LY0/f;->C7(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public final c2()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lx5/b;->a:Lx5/b;

    .line 2
    .line 3
    iget-object v1, p0, LY0/f;->e:LY0/d;

    .line 4
    .line 5
    invoke-interface {v1}, LY0/d;->k()LY0/f$c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0, v1}, LY0/f;->A5(LY0/f$c;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lx5/b;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    const-string v0, ""

    .line 20
    .line 21
    :cond_0
    return-object v0
.end method

.method public c7(I)Z
    .locals 1

    .line 1
    new-instance v0, LY0/f$j;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LY0/f$j;-><init>(LY0/f;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, LY0/f;->s6(ILkotlin/jvm/functions/Function1;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public d0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->d0()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LY0/f;->e:LY0/d;

    .line 15
    .line 16
    invoke-interface {v0}, LY0/d;->n()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public d4()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->G3(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final e2()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lx5/b;->a:Lx5/b;

    .line 2
    .line 3
    const-string v1, "/preset/routes_equipment/ipv6_routes_exclusions.txt"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lx5/b;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const-string v0, ""

    .line 12
    .line 13
    :cond_0
    return-object v0
.end method

.method public f2()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->f2()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public fa(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/P;->F3(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public fb(Ljava/lang/Long;)Z
    .locals 1

    .line 1
    new-instance v0, LY0/f$n;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LY0/f$n;-><init>(LY0/f;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, LY0/f;->o7(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public h1()J
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->h1()Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LY0/f;->e:LY0/d;

    .line 15
    .line 16
    invoke-interface {v0}, LY0/d;->a()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    :goto_0
    return-wide v0
.end method

.method public h3()J
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->h3()Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LY0/f;->e:LY0/d;

    .line 15
    .line 16
    invoke-interface {v0}, LY0/d;->j()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    :goto_0
    return-wide v0
.end method

.method public i9()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->A3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public m8(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/P;->E3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public ma(LY0/b;)V
    .locals 2

    .line 1
    const-string v0, "protectionSettingsFromLink"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LY0/b;->a()Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p0}, LY0/f;->y0()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eq v1, v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, v0}, LY0/f;->v4(I)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p1}, LY0/b;->b()Lcom/adguard/android/storage/RoutingMode;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0, p1}, LY0/f;->Cb(Lcom/adguard/android/storage/RoutingMode;)Lcom/adguard/android/storage/RoutingMode;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0}, LY0/f;->w3()Lcom/adguard/android/storage/RoutingMode;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eq v0, p1, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0, p1}, LY0/f;->b3(Lcom/adguard/android/storage/RoutingMode;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method

.method public na(Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, LY0/f$g;->e:LY0/f$g;

    .line 8
    .line 9
    new-instance v1, LY0/f$h;

    .line 10
    .line 11
    invoke-direct {v1, p0}, LY0/f$h;-><init>(LY0/f;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1, v0, v1}, LY0/f;->C7(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public bridge synthetic nb(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Le0/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY0/f;->U0(Le0/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public q7(I)Z
    .locals 1

    .line 1
    new-instance v0, LY0/f$i;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LY0/f$i;-><init>(LY0/f;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, LY0/f;->s6(ILkotlin/jvm/functions/Function1;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public q8(Ljava/lang/Long;)Z
    .locals 1

    .line 1
    new-instance v0, LY0/f$m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LY0/f$m;-><init>(LY0/f;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, LY0/f;->o7(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public ra(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/P;->x3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public s0()Z
    .locals 1

    .line 1
    invoke-static {p0}, LY0/c$a;->a(LY0/c;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public s1()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->s1()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LY0/f;->c2()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    return-object v0
.end method

.method public final s6(ILkotlin/jvm/functions/Function1;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Le7/E;",
            ">;)Z"
        }
    .end annotation

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1
.end method

.method public bridge synthetic sb()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LY0/f;->K1()Le0/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public u0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->u0()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LY0/f;->e:LY0/d;

    .line 15
    .line 16
    invoke-interface {v0}, LY0/d;->e()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public v0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->v0()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LY0/f;->e2()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    return-object v0
.end method

.method public v4(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/P;->K3(Ljava/lang/Integer;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public w0(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/P;->w0(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public w3()Lcom/adguard/android/storage/RoutingMode;
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->w3()Lcom/adguard/android/storage/RoutingMode;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LY0/f;->e:LY0/d;

    .line 10
    .line 11
    invoke-interface {v0}, LY0/d;->d()Lcom/adguard/android/storage/RoutingMode;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public w6()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->b2(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public wb(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz1/o;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, LY0/f;->e:LY0/d;

    .line 16
    .line 17
    invoke-interface {p1}, LY0/d;->c()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    :cond_0
    invoke-interface {v0, p1}, LE1/P;->J3(Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public x()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lz1/o;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->x()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LY0/f;->e:LY0/d;

    .line 10
    .line 11
    invoke-interface {v0}, LY0/d;->c()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public x8()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->J3(Ljava/util/List;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public xb(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/P;->D3(Ljava/lang/Integer;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public y0()I
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/P;->y0()Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LY0/f;->e:LY0/d;

    .line 15
    .line 16
    invoke-interface {v0}, LY0/d;->g()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public y5()V
    .locals 2

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/P;->E3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public yb(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LY0/f;->c:LE1/P;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/P;->y3(Ljava/lang/Integer;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final zb()V
    .locals 7

    .line 1
    sget-object v0, Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;->HTML_ELEMENT_IN_REMOVED_EVENT:Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;

    .line 2
    .line 3
    invoke-virtual {p0}, LY0/f;->Q1()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, v2

    .line 12
    :goto_0
    sget-object v1, Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;->SCRIPTLETS_DEBUG:Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;

    .line 13
    .line 14
    invoke-virtual {p0}, LY0/f;->T1()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object v1, v2

    .line 22
    :goto_1
    sget-object v3, Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;->CONTENTSCRIPT_DEBUG:Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;

    .line 23
    .line 24
    invoke-virtual {p0}, LY0/f;->T1()Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_2

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_2
    move-object v3, v2

    .line 32
    :goto_2
    sget-object v4, Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;->PAGE_DEBUG_COMMENTS:Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;

    .line 33
    .line 34
    iget-object v5, p0, LY0/f;->d:La1/a;

    .line 35
    .line 36
    invoke-interface {v5}, La1/a;->l1()Lcom/adguard/android/storage/LogLevel;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    sget-object v6, Lcom/adguard/android/storage/LogLevel;->Debug:Lcom/adguard/android/storage/LogLevel;

    .line 41
    .line 42
    if-ne v5, v6, :cond_3

    .line 43
    .line 44
    move-object v2, v4

    .line 45
    :cond_3
    filled-new-array {v0, v1, v3, v2}, [Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {v0}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v1, "Flag name"

    .line 54
    .line 55
    const-string v2, "Flag value"

    .line 56
    .line 57
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    new-instance v2, LY0/f$k;

    .line 66
    .line 67
    sget-object v3, LY0/f;->h:LC3/n;

    .line 68
    .line 69
    invoke-direct {v2, v3}, LY0/f$k;-><init>(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    new-instance v3, LY0/f$l;

    .line 73
    .line 74
    invoke-direct {v3, v0}, LY0/f$l;-><init>(Ljava/util/List;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v1, v2, v3}, LU3/f;->a(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 78
    .line 79
    .line 80
    const-class v1, Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;

    .line 81
    .line 82
    invoke-static {v1}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v1, v0}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 87
    .line 88
    .line 89
    invoke-static {v1}, Lcom/adguard/corelibs/CoreLibs;->setDeveloperModeFlags(Ljava/util/EnumSet;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method
