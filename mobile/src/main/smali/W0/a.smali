.class public final LW0/a;
.super Ljava/lang/Object;
.source "ProxyServerEventsListener.kt"

# interfaces
.implements Lcom/adguard/corelibs/proxy/ProxyServerListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW0/a$a;,
        LW0/a$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u0081\u00012\u00020\u0001:\u0001QBi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ1\u0010$\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001c2\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010\'\u001a\u00020&H\u0016\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010,\u001a\u00020(2\u0006\u0010\'\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u0017\u0010/\u001a\u00020(2\u0006\u0010\'\u001a\u00020.H\u0016\u00a2\u0006\u0004\u0008/\u00100J\u0019\u00102\u001a\u00020(2\u0008\u0010\'\u001a\u0004\u0018\u000101H\u0016\u00a2\u0006\u0004\u00082\u00103J\u0017\u00106\u001a\u0002052\u0006\u0010\'\u001a\u000204H\u0016\u00a2\u0006\u0004\u00086\u00107J\u0019\u00109\u001a\u00020(2\u0008\u0010\'\u001a\u0004\u0018\u000108H\u0016\u00a2\u0006\u0004\u00089\u0010:J\u0017\u0010<\u001a\u00020(2\u0006\u0010\'\u001a\u00020;H\u0016\u00a2\u0006\u0004\u0008<\u0010=J\u0017\u0010?\u001a\u00020(2\u0006\u0010\'\u001a\u00020>H\u0016\u00a2\u0006\u0004\u0008?\u0010@J\u0019\u0010B\u001a\u00020(2\u0008\u0010\'\u001a\u0004\u0018\u00010AH\u0016\u00a2\u0006\u0004\u0008B\u0010CJ\'\u0010H\u001a\u00020(2\u0006\u0010\'\u001a\u00020;2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH\u0002\u00a2\u0006\u0004\u0008H\u0010IJ\u001f\u0010J\u001a\u00020(2\u0006\u0010\'\u001a\u00020.2\u0006\u0010E\u001a\u00020DH\u0002\u00a2\u0006\u0004\u0008J\u0010KJ!\u0010M\u001a\u00020F2\u0006\u0010\"\u001a\u00020!2\u0008\u0010L\u001a\u0004\u0018\u00010FH\u0002\u00a2\u0006\u0004\u0008M\u0010NJ\u0017\u0010Q\u001a\u00020!2\u0006\u0010P\u001a\u00020OH\u0002\u00a2\u0006\u0004\u0008Q\u0010RJ#\u0010T\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020!0S2\u0006\u0010\"\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008T\u0010UJ!\u0010V\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002\u00a2\u0006\u0004\u0008V\u0010WJ!\u0010X\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002\u00a2\u0006\u0004\u0008X\u0010WJ)\u0010Z\u001a\u00020#2\u0006\u0010Y\u001a\u00020!2\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008Z\u0010[J\u001f\u0010]\u001a\u0002052\u0006\u0010\'\u001a\u0002042\u0006\u0010\\\u001a\u000205H\u0002\u00a2\u0006\u0004\u0008]\u0010^J!\u0010b\u001a\u00020a2\u0006\u0010_\u001a\u00020#2\u0008\u0010`\u001a\u0004\u0018\u00010\u001eH\u0002\u00a2\u0006\u0004\u0008b\u0010cJ\u0017\u0010g\u001a\u00020f2\u0006\u0010e\u001a\u00020dH\u0002\u00a2\u0006\u0004\u0008g\u0010hR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Q\u0010iR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010jR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008M\u0010kR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008T\u0010lR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Z\u0010mR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008]\u0010nR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008V\u0010oR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008X\u0010pR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008g\u0010qR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010rR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010sR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008t\u0010uR \u0010y\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020D0v8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008w\u0010xR \u0010{\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020+0v8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008z\u0010xR1\u0010\u0080\u0001\u001a\u001e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020!0|j\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020!`}8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008~\u0010\u007f\u00a8\u0006\u0082\u0001"
    }
    d2 = {
        "LW0/a;",
        "Lcom/adguard/corelibs/proxy/ProxyServerListener;",
        "Lcom/adguard/android/storage/RoutingMode;",
        "routingMode",
        "Lt/c;",
        "connectionsManager",
        "Lo0/a;",
        "processInfoProvider",
        "Lr/a;",
        "browsersManager",
        "LJ/l;",
        "httpsFilteringState",
        "LT0/f;",
        "permissionsChecker",
        "LG/n;",
        "filteringLogManager",
        "Lc1/n;",
        "statisticsManager",
        "LH/x;",
        "firewallManager",
        "Lp/a;",
        "batteryManager",
        "LT0/g;",
        "protectionManager",
        "Ly1/c;",
        "connectionIdFinderHolder",
        "<init>",
        "(Lcom/adguard/android/storage/RoutingMode;Lt/c;Lo0/a;Lr/a;LJ/l;LT0/f;LG/n;Lc1/n;LH/x;Lp/a;LT0/g;Ly1/c;)V",
        "Lcom/adguard/corelibs/network/Protocol;",
        "protocol",
        "Ljava/net/InetSocketAddress;",
        "clientAddress",
        "serverLocalAddress",
        "",
        "sessionId",
        "Lcom/adguard/corelibs/proxy/ConnectionInfo;",
        "onNewConnection",
        "(Lcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;J)Lcom/adguard/corelibs/proxy/ConnectionInfo;",
        "Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;",
        "event",
        "Le7/E;",
        "onConnectionClosed",
        "(Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;)V",
        "Lcom/adguard/corelibs/proxy/BeforeRequestEvent;",
        "onBeforeRequest",
        "(Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V",
        "Lcom/adguard/corelibs/proxy/RequestProcessedEvent;",
        "onRequestProcessed",
        "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;)V",
        "Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;",
        "onBrowserApiRequest",
        "(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V",
        "Lcom/adguard/corelibs/proxy/CertificateEvent;",
        "Lcom/adguard/corelibs/proxy/CertificateEvent$Action;",
        "onCertificate",
        "(Lcom/adguard/corelibs/proxy/CertificateEvent;)Lcom/adguard/corelibs/proxy/CertificateEvent$Action;",
        "Lcom/adguard/corelibs/proxy/TlsInfoEvent;",
        "onTlsInfo",
        "(Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V",
        "Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;",
        "onHtmlElementRemoved",
        "(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;)V",
        "Lcom/adguard/corelibs/proxy/CookieModifiedEvent;",
        "onCookieModified",
        "(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;)V",
        "Lcom/adguard/corelibs/proxy/DnsMessageEvent;",
        "onDnsMessage",
        "(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V",
        "LW0/f;",
        "sessionInfo",
        "",
        "packageName",
        "j",
        "(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;LW0/f;Ljava/lang/String;)V",
        "k",
        "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;LW0/f;)V",
        "serverAddress",
        "c",
        "(JLjava/lang/String;)Ljava/lang/String;",
        "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;",
        "appliedRules",
        "a",
        "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;)J",
        "",
        "d",
        "(J)Ljava/util/Map;",
        "g",
        "(JLjava/net/InetSocketAddress;)J",
        "h",
        "id",
        "e",
        "(JLjava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)Lcom/adguard/corelibs/proxy/ConnectionInfo;",
        "defaultAction",
        "f",
        "(Lcom/adguard/corelibs/proxy/CertificateEvent;Lcom/adguard/corelibs/proxy/CertificateEvent$Action;)Lcom/adguard/corelibs/proxy/CertificateEvent$Action;",
        "connectionInfo",
        "destination",
        "LW0/g;",
        "b",
        "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Ljava/net/InetSocketAddress;)LW0/g;",
        "",
        "uid",
        "",
        "i",
        "(I)Z",
        "Lcom/adguard/android/storage/RoutingMode;",
        "Lt/c;",
        "Lo0/a;",
        "Lr/a;",
        "LJ/l;",
        "LT0/f;",
        "LG/n;",
        "Lc1/n;",
        "LH/x;",
        "Lp/a;",
        "LT0/g;",
        "l",
        "Ly1/c;",
        "Ljava/util/concurrent/ConcurrentHashMap;",
        "m",
        "Ljava/util/concurrent/ConcurrentHashMap;",
        "sessions",
        "n",
        "beforeRequestEvents",
        "Ljava/util/HashMap;",
        "Lkotlin/collections/HashMap;",
        "o",
        "Ljava/util/HashMap;",
        "syntheticIdsWithStatisticsIds",
        "p",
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
.field public static final p:LW0/a$a;

.field public static final q:LC3/n;


# instance fields
.field public final a:Lcom/adguard/android/storage/RoutingMode;

.field public final b:Lt/c;

.field public final c:Lo0/a;

.field public final d:Lr/a;

.field public final e:LJ/l;

.field public final f:LT0/f;

.field public final g:LG/n;

.field public final h:Lc1/n;

.field public final i:LH/x;

.field public final j:Lp/a;

.field public final k:LT0/g;

.field public final l:Ly1/c;

.field public final m:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/Long;",
            "LW0/f;",
            ">;"
        }
    .end annotation
.end field

.field public final n:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/Long;",
            "Lcom/adguard/corelibs/proxy/BeforeRequestEvent;",
            ">;"
        }
    .end annotation
.end field

.field public final o:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LW0/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LW0/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LW0/a;->p:LW0/a$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LW0/a;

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
    sput-object v0, LW0/a;->q:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lcom/adguard/android/storage/RoutingMode;Lt/c;Lo0/a;Lr/a;LJ/l;LT0/f;LG/n;Lc1/n;LH/x;Lp/a;LT0/g;Ly1/c;)V
    .locals 1

    .line 1
    const-string v0, "routingMode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "connectionsManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "processInfoProvider"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "browsersManager"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "permissionsChecker"

    .line 22
    .line 23
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "filteringLogManager"

    .line 27
    .line 28
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "statisticsManager"

    .line 32
    .line 33
    invoke-static {p8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "firewallManager"

    .line 37
    .line 38
    invoke-static {p9, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "batteryManager"

    .line 42
    .line 43
    invoke-static {p10, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v0, "protectionManager"

    .line 47
    .line 48
    invoke-static {p11, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string v0, "connectionIdFinderHolder"

    .line 52
    .line 53
    invoke-static {p12, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, LW0/a;->a:Lcom/adguard/android/storage/RoutingMode;

    .line 60
    .line 61
    iput-object p2, p0, LW0/a;->b:Lt/c;

    .line 62
    .line 63
    iput-object p3, p0, LW0/a;->c:Lo0/a;

    .line 64
    .line 65
    iput-object p4, p0, LW0/a;->d:Lr/a;

    .line 66
    .line 67
    iput-object p5, p0, LW0/a;->e:LJ/l;

    .line 68
    .line 69
    iput-object p6, p0, LW0/a;->f:LT0/f;

    .line 70
    .line 71
    iput-object p7, p0, LW0/a;->g:LG/n;

    .line 72
    .line 73
    iput-object p8, p0, LW0/a;->h:Lc1/n;

    .line 74
    .line 75
    iput-object p9, p0, LW0/a;->i:LH/x;

    .line 76
    .line 77
    iput-object p10, p0, LW0/a;->j:Lp/a;

    .line 78
    .line 79
    iput-object p11, p0, LW0/a;->k:LT0/g;

    .line 80
    .line 81
    iput-object p12, p0, LW0/a;->l:Ly1/c;

    .line 82
    .line 83
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 84
    .line 85
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 86
    .line 87
    .line 88
    iput-object p1, p0, LW0/a;->m:Ljava/util/concurrent/ConcurrentHashMap;

    .line 89
    .line 90
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 91
    .line 92
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 93
    .line 94
    .line 95
    iput-object p1, p0, LW0/a;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 96
    .line 97
    new-instance p1, Ljava/util/HashMap;

    .line 98
    .line 99
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 100
    .line 101
    .line 102
    iput-object p1, p0, LW0/a;->o:Ljava/util/HashMap;

    .line 103
    .line 104
    return-void
.end method


# virtual methods
.method public final a(Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;)J
    .locals 6

    .line 1
    iget-object v0, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->url:Lcom/adguard/filter/NativeFilterRule;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isWhitelist:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-wide/16 v0, 0x1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    :goto_0
    iget-object v2, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->csp:[Lcom/adguard/filter/NativeFilterRule;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    array-length v2, v2

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move v2, v3

    .line 22
    :goto_1
    int-to-long v4, v2

    .line 23
    add-long/2addr v0, v4

    .line 24
    iget-object p1, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->replace:[Lcom/adguard/filter/NativeFilterRule;

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    array-length v3, p1

    .line 29
    :cond_2
    int-to-long v2, v3

    .line 30
    add-long/2addr v0, v2

    .line 31
    return-wide v0
.end method

.method public final b(Lcom/adguard/corelibs/proxy/ConnectionInfo;Ljava/net/InetSocketAddress;)LW0/g;
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, LW0/a;->a:Lcom/adguard/android/storage/RoutingMode;

    .line 4
    .line 5
    sget-object v0, Lcom/adguard/android/storage/RoutingMode;->ManualProxy:Lcom/adguard/android/storage/RoutingMode;

    .line 6
    .line 7
    if-eq p2, v0, :cond_0

    .line 8
    .line 9
    sget-object p1, LW0/g$b;->d:LW0/g$b;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    iget-object p2, p0, LW0/a;->i:LH/x;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-interface {p2, v0}, LH/x;->Z6(I)LH/A;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    instance-of v0, p2, LH/w;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    new-instance v0, LW0/g$c;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    check-cast p2, LH/w;

    .line 33
    .line 34
    invoke-direct {v0, p1, p2}, LW0/g$c;-><init>(ILH/w;)V

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_1
    iget-object p2, p0, LW0/a;->f:LT0/f;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-virtual {p2, v0}, LT0/f;->d(I)Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    iget-object v0, p0, LW0/a;->f:LT0/f;

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    invoke-virtual {v0, v1}, LT0/f;->c(I)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    new-instance p1, LW0/g$g;

    .line 61
    .line 62
    invoke-direct {p1, p2}, LW0/g$g;-><init>(Z)V

    .line 63
    .line 64
    .line 65
    return-object p1

    .line 66
    :cond_2
    iget-object v0, p0, LW0/a;->f:LT0/f;

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    invoke-static {p1}, Lg/d;->a(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v0, v1, v2}, LT0/f;->a(ILjava/lang/String;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    new-instance p1, LW0/g$a;

    .line 83
    .line 84
    invoke-direct {p1, p2}, LW0/g$a;-><init>(Z)V

    .line 85
    .line 86
    .line 87
    return-object p1

    .line 88
    :cond_3
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    invoke-virtual {p0, p1}, LW0/a;->i(I)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-nez p1, :cond_4

    .line 97
    .line 98
    new-instance p1, LW0/g$d;

    .line 99
    .line 100
    invoke-direct {p1, p2}, LW0/g$d;-><init>(Z)V

    .line 101
    .line 102
    .line 103
    return-object p1

    .line 104
    :cond_4
    iget-object p1, p0, LW0/a;->b:Lt/c;

    .line 105
    .line 106
    const/4 v0, 0x2

    .line 107
    invoke-virtual {p1, v0}, Lt/c;->n(I)Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-nez p1, :cond_5

    .line 112
    .line 113
    sget-object p1, LW0/g$f;->d:LW0/g$f;

    .line 114
    .line 115
    return-object p1

    .line 116
    :cond_5
    new-instance p1, LW0/g$e;

    .line 117
    .line 118
    invoke-direct {p1, p2}, LW0/g$e;-><init>(Z)V

    .line 119
    .line 120
    .line 121
    return-object p1
.end method

.method public final c(JLjava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p1, "_"

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final d(J)Ljava/util/Map;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW0/a;->o:Ljava/util/HashMap;

    .line 2
    .line 3
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/util/Map$Entry;

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ljava/lang/String;

    .line 33
    .line 34
    new-instance v4, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v4, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v5, "_"

    .line 43
    .line 44
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    const/4 v5, 0x2

    .line 52
    const/4 v6, 0x0

    .line 53
    const/4 v7, 0x0

    .line 54
    invoke-static {v3, v4, v7, v5, v6}, LN8/o;->K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_0

    .line 59
    .line 60
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    return-object v1
.end method

.method public final e(JLjava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)Lcom/adguard/corelibs/proxy/ConnectionInfo;
    .locals 9

    .line 1
    iget-object v0, p0, LW0/a;->a:Lcom/adguard/android/storage/RoutingMode;

    .line 2
    .line 3
    sget-object v1, LW0/a$b;->a:[I

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    aget v0, v1, v0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eq v0, v2, :cond_2

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    if-eq v0, p1, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x3

    .line 19
    if-ne v0, p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, LW0/a;->b:Lt/c;

    .line 22
    .line 23
    invoke-virtual {p1, p3, v1, p4, v2}, Lt/c;->g(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;Z)Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Le7/l;

    .line 29
    .line 30
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    iget-object v2, p0, LW0/a;->b:Lt/c;

    .line 35
    .line 36
    const/16 v7, 0x8

    .line 37
    .line 38
    const/4 v8, 0x0

    .line 39
    const/4 v4, 0x0

    .line 40
    const/4 v6, 0x0

    .line 41
    move-object v3, p3

    .line 42
    move-object v5, p4

    .line 43
    invoke-static/range {v2 .. v8}, Lt/c;->h(Lt/c;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;ZILjava/lang/Object;)Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    iget-object p4, p0, LW0/a;->b:Lt/c;

    .line 49
    .line 50
    invoke-virtual {p4, p1, p2}, Lt/c;->l(J)Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    :goto_0
    if-nez p1, :cond_3

    .line 55
    .line 56
    iget-object p1, p0, LW0/a;->b:Lt/c;

    .line 57
    .line 58
    invoke-virtual {p1, p3, v1}, Lt/c;->b(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    :cond_3
    return-object p1
.end method

.method public final f(Lcom/adguard/corelibs/proxy/CertificateEvent;Lcom/adguard/corelibs/proxy/CertificateEvent$Action;)Lcom/adguard/corelibs/proxy/CertificateEvent$Action;
    .locals 4

    .line 1
    iget-object v0, p0, LW0/a;->m:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    iget-wide v1, p1, Lcom/adguard/corelibs/proxy/CertificateEvent;->sessionId:J

    .line 4
    .line 5
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LW0/f;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, LW0/f;->d()Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getAppName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    if-nez v0, :cond_1

    .line 30
    .line 31
    sget-object v0, LW0/a;->q:LC3/n;

    .line 32
    .line 33
    iget-wide v1, p1, Lcom/adguard/corelibs/proxy/CertificateEvent;->sessionId:J

    .line 34
    .line 35
    new-instance p1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v3, "Can\'t find a session with id "

    .line 41
    .line 42
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v1, ", returning the default action"

    .line 49
    .line 50
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-interface {v0, p1}, LC3/n;->n(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return-object p2

    .line 61
    :cond_1
    iget-object p1, p1, Lcom/adguard/corelibs/proxy/CertificateEvent;->type:Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 62
    .line 63
    sget-object v1, Lcom/adguard/corelibs/proxy/CertificateEvent$Type;->UNKNOWN_CA:Lcom/adguard/corelibs/proxy/CertificateEvent$Type;

    .line 64
    .line 65
    if-ne p1, v1, :cond_2

    .line 66
    .line 67
    iget-object p1, p0, LW0/a;->d:Lr/a;

    .line 68
    .line 69
    invoke-virtual {p1, v0}, Lr/a;->a(Ljava/lang/String;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    sget-object p1, Lcom/adguard/corelibs/proxy/CertificateEvent$Action;->IGNORE:Lcom/adguard/corelibs/proxy/CertificateEvent$Action;

    .line 76
    .line 77
    return-object p1

    .line 78
    :cond_2
    return-object p2
.end method

.method public final g(JLjava/net/InetSocketAddress;)J
    .locals 5

    .line 1
    iget-object v0, p0, LW0/a;->a:Lcom/adguard/android/storage/RoutingMode;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/storage/RoutingMode;->LocalVpn:Lcom/adguard/android/storage/RoutingMode;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    return-wide p1

    .line 8
    :cond_0
    iget-object v0, p0, LW0/a;->l:Ly1/c;

    .line 9
    .line 10
    invoke-virtual {v0}, Ly1/c;->a()Lkotlin/jvm/functions/Function1;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-wide/16 v1, 0x0

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface {v0, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    check-cast p3, Ljava/lang/Number;

    .line 23
    .line 24
    invoke-virtual {p3}, Ljava/lang/Number;->longValue()J

    .line 25
    .line 26
    .line 27
    move-result-wide v3

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-wide v3, v1

    .line 30
    :goto_0
    cmp-long p3, v3, v1

    .line 31
    .line 32
    if-eqz p3, :cond_2

    .line 33
    .line 34
    return-wide v3

    .line 35
    :cond_2
    sget-object p3, LW0/a;->q:LC3/n;

    .line 36
    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v1, "Cannot resolve TCP connection ID for session "

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v1, " in the VPN mode, using the session ID instead"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-interface {p3, v0}, LC3/n;->n(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    return-wide p1
.end method

.method public final h(JLjava/net/InetSocketAddress;)J
    .locals 5

    .line 1
    iget-object v0, p0, LW0/a;->a:Lcom/adguard/android/storage/RoutingMode;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/storage/RoutingMode;->LocalVpn:Lcom/adguard/android/storage/RoutingMode;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    return-wide p1

    .line 8
    :cond_0
    iget-object v0, p0, LW0/a;->l:Ly1/c;

    .line 9
    .line 10
    invoke-virtual {v0}, Ly1/c;->b()Lkotlin/jvm/functions/Function1;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-wide/16 v1, 0x0

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface {v0, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    check-cast p3, Ljava/lang/Number;

    .line 23
    .line 24
    invoke-virtual {p3}, Ljava/lang/Number;->longValue()J

    .line 25
    .line 26
    .line 27
    move-result-wide v3

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-wide v3, v1

    .line 30
    :goto_0
    cmp-long p3, v3, v1

    .line 31
    .line 32
    if-eqz p3, :cond_2

    .line 33
    .line 34
    return-wide v3

    .line 35
    :cond_2
    sget-object p3, LW0/a;->q:LC3/n;

    .line 36
    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v1, "Cannot resolve UDP connection ID for session "

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v1, " in the VPN mode, using the session ID instead"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-interface {p3, v0}, LC3/n;->n(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    return-wide p1
.end method

.method public final i(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, LW0/a;->e:LJ/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LJ/l;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LW0/a;->f:LT0/f;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LT0/f;->b(I)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public final j(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;LW0/f;Ljava/lang/String;)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v0, v0, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->filterRule:Lcom/adguard/filter/NativeFilterRule;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-boolean v0, v0, Lcom/adguard/filter/NativeFilterRule;->isWhitelist:Z

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-object v2, v1, LW0/a;->o:Ljava/util/HashMap;

    .line 14
    .line 15
    monitor-enter v2

    .line 16
    :try_start_0
    invoke-virtual/range {p2 .. p2}, LW0/f;->i()J

    .line 17
    .line 18
    .line 19
    move-result-wide v3

    .line 20
    const/4 v8, 0x0

    .line 21
    invoke-virtual {v1, v3, v4, v8}, LW0/a;->c(JLjava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v3, v1, LW0/a;->o:Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-virtual {v3, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Ljava/lang/Long;

    .line 32
    .line 33
    if-nez v3, :cond_0

    .line 34
    .line 35
    iget-object v3, v1, LW0/a;->o:Ljava/util/HashMap;

    .line 36
    .line 37
    iget-object v5, v1, LW0/a;->h:Lc1/n;

    .line 38
    .line 39
    const/16 v18, 0x78

    .line 40
    .line 41
    const/16 v19, 0x0

    .line 42
    .line 43
    const-wide/16 v9, 0x1

    .line 44
    .line 45
    const-wide/16 v11, 0x0

    .line 46
    .line 47
    const-wide/16 v13, 0x0

    .line 48
    .line 49
    const-wide/16 v15, 0x0

    .line 50
    .line 51
    const-wide/16 v20, 0x0

    .line 52
    .line 53
    move-object/from16 v6, p3

    .line 54
    .line 55
    move-object v7, v8

    .line 56
    move-wide v8, v9

    .line 57
    move-wide v10, v11

    .line 58
    move-wide v12, v13

    .line 59
    move-wide v14, v15

    .line 60
    move-wide/from16 v16, v20

    .line 61
    .line 62
    invoke-static/range {v5 .. v19}, Lc1/n;->b0(Lc1/n;Ljava/lang/String;Ljava/lang/String;JJJJJILjava/lang/Object;)J

    .line 63
    .line 64
    .line 65
    move-result-wide v4

    .line 66
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-interface {v3, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :catchall_0
    move-exception v0

    .line 75
    goto :goto_1

    .line 76
    :cond_0
    iget-object v5, v1, LW0/a;->h:Lc1/n;

    .line 77
    .line 78
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 79
    .line 80
    .line 81
    move-result-wide v6

    .line 82
    const/16 v19, 0x78

    .line 83
    .line 84
    const/16 v20, 0x0

    .line 85
    .line 86
    const-wide/16 v9, 0x1

    .line 87
    .line 88
    const-wide/16 v11, 0x0

    .line 89
    .line 90
    const-wide/16 v13, 0x0

    .line 91
    .line 92
    const-wide/16 v15, 0x0

    .line 93
    .line 94
    const-wide/16 v17, 0x0

    .line 95
    .line 96
    invoke-static/range {v5 .. v20}, Lc1/n;->g0(Lc1/n;JLjava/lang/String;JJJJJILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :goto_0
    sget-object v0, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    .line 101
    monitor-exit v2

    .line 102
    return-void

    .line 103
    :goto_1
    monitor-exit v2

    .line 104
    throw v0

    .line 105
    :cond_1
    return-void
.end method

.method public final k(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;LW0/f;)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->appliedRules:Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 6
    .line 7
    const-string v3, "appliedRules"

    .line 8
    .line 9
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v2}, LW0/a;->a(Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;)J

    .line 13
    .line 14
    .line 15
    move-result-wide v8

    .line 16
    iget-boolean v2, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->safebrowsingHit:Z

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    const-wide/16 v2, 0x1

    .line 21
    .line 22
    :goto_0
    move-wide v10, v2

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    const-wide/16 v2, 0x0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object v7, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->host:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual/range {p2 .. p2}, LW0/f;->i()J

    .line 30
    .line 31
    .line 32
    move-result-wide v2

    .line 33
    invoke-virtual {v1, v2, v3, v7}, LW0/a;->c(JLjava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iget-object v3, v1, LW0/a;->o:Ljava/util/HashMap;

    .line 38
    .line 39
    monitor-enter v3

    .line 40
    :try_start_0
    iget-object v4, v1, LW0/a;->o:Ljava/util/HashMap;

    .line 41
    .line 42
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    check-cast v4, Ljava/lang/Long;

    .line 47
    .line 48
    if-nez v4, :cond_1

    .line 49
    .line 50
    invoke-virtual/range {p2 .. p2}, LW0/f;->d()Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-static {v4}, Lg/d;->a(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    iget-object v15, v1, LW0/a;->o:Ljava/util/HashMap;

    .line 59
    .line 60
    iget-object v4, v1, LW0/a;->h:Lc1/n;

    .line 61
    .line 62
    iget-wide v13, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->bytesSent:J

    .line 63
    .line 64
    move-wide/from16 v16, v13

    .line 65
    .line 66
    iget-wide v12, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->bytesReceived:J

    .line 67
    .line 68
    const/16 v0, 0x10

    .line 69
    .line 70
    const/16 v18, 0x0

    .line 71
    .line 72
    const-wide/16 v19, 0x0

    .line 73
    .line 74
    move-object v6, v7

    .line 75
    move-wide v7, v8

    .line 76
    move-wide v9, v10

    .line 77
    move-wide/from16 v21, v12

    .line 78
    .line 79
    move-wide/from16 v11, v19

    .line 80
    .line 81
    move-wide/from16 v13, v16

    .line 82
    .line 83
    move-object/from16 v23, v15

    .line 84
    .line 85
    move-wide/from16 v15, v21

    .line 86
    .line 87
    move/from16 v17, v0

    .line 88
    .line 89
    invoke-static/range {v4 .. v18}, Lc1/n;->b0(Lc1/n;Ljava/lang/String;Ljava/lang/String;JJJJJILjava/lang/Object;)J

    .line 90
    .line 91
    .line 92
    move-result-wide v4

    .line 93
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    move-object/from16 v4, v23

    .line 98
    .line 99
    invoke-interface {v4, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :catchall_0
    move-exception v0

    .line 104
    goto :goto_3

    .line 105
    :cond_1
    iget-object v2, v1, LW0/a;->h:Lc1/n;

    .line 106
    .line 107
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 108
    .line 109
    .line 110
    move-result-wide v5

    .line 111
    iget-wide v14, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->bytesSent:J

    .line 112
    .line 113
    iget-wide v12, v0, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->bytesReceived:J

    .line 114
    .line 115
    const-wide/16 v16, 0x1

    .line 116
    .line 117
    move-object v4, v2

    .line 118
    move-wide/from16 v18, v12

    .line 119
    .line 120
    move-wide/from16 v12, v16

    .line 121
    .line 122
    move-wide/from16 v16, v18

    .line 123
    .line 124
    invoke-virtual/range {v4 .. v17}, Lc1/n;->f0(JLjava/lang/String;JJJJJ)V

    .line 125
    .line 126
    .line 127
    :goto_2
    sget-object v0, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 128
    .line 129
    monitor-exit v3

    .line 130
    return-void

    .line 131
    :goto_3
    monitor-exit v3

    .line 132
    throw v0
.end method

.method public onBeforeRequest(Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V
    .locals 8

    .line 1
    const-string v0, " sessionId="

    .line 2
    .line 3
    const-string v1, "\'Before request\': requestId="

    .line 4
    .line 5
    const-string v2, "event"

    .line 6
    .line 7
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v2, LW0/a;->q:LC3/n;

    .line 11
    .line 12
    :try_start_0
    iget-object v3, p0, LW0/a;->m:Ljava/util/concurrent/ConcurrentHashMap;

    .line 13
    .line 14
    iget-wide v4, p1, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->sessionId:J

    .line 15
    .line 16
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v3, v4}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, LW0/f;

    .line 25
    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    iget-wide v3, p1, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->requestId:J

    .line 29
    .line 30
    iget-wide v5, p1, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->sessionId:J

    .line 31
    .line 32
    new-instance v7, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v7, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v7, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v3, ", can\'t find a session, do nothing"

    .line 50
    .line 51
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-interface {v2, v3}, LC3/n;->n(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :catchall_0
    move-exception v3

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    invoke-static {v3}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object v4, p0, LW0/a;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 68
    .line 69
    iget-wide v5, p1, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->requestId:J

    .line 70
    .line 71
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    invoke-interface {v4, v5, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3}, LW0/f;->h()I

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    add-int/lit8 v4, v4, 0x1

    .line 83
    .line 84
    invoke-virtual {v3, v4}, LW0/f;->o(I)V

    .line 85
    .line 86
    .line 87
    new-instance v4, LW0/a$c;

    .line 88
    .line 89
    invoke-direct {v4, p1, v3}, LW0/a$c;-><init>(Lcom/adguard/corelibs/proxy/BeforeRequestEvent;LW0/f;)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v2, v4}, LC3/n;->d(Lt7/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :goto_0
    iget-wide v4, p1, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->requestId:J

    .line 97
    .line 98
    iget-wide v6, p1, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;->sessionId:J

    .line 99
    .line 100
    new-instance p1, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string v0, ", unexpected exception"

    .line 118
    .line 119
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-interface {v2, p1, v3}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 127
    .line 128
    .line 129
    :goto_1
    return-void
.end method

.method public onBrowserApiRequest(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LW0/a;->j:Lp/a;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lp/a;->s(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onCertificate(Lcom/adguard/corelibs/proxy/CertificateEvent;)Lcom/adguard/corelibs/proxy/CertificateEvent$Action;
    .locals 6

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/corelibs/proxy/CertificateEvent$Action;->ADD_EXCEPTION:Lcom/adguard/corelibs/proxy/CertificateEvent$Action;

    .line 7
    .line 8
    sget-object v1, LW0/a;->q:LC3/n;

    .line 9
    .line 10
    :try_start_0
    invoke-virtual {p0, p1, v0}, LW0/a;->f(Lcom/adguard/corelibs/proxy/CertificateEvent;Lcom/adguard/corelibs/proxy/CertificateEvent$Action;)Lcom/adguard/corelibs/proxy/CertificateEvent$Action;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    new-instance v3, LW0/a$d;

    .line 15
    .line 16
    invoke-direct {v3, p1, v2}, LW0/a$d;-><init>(Lcom/adguard/corelibs/proxy/CertificateEvent;Lcom/adguard/corelibs/proxy/CertificateEvent$Action;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {v1, v3}, LC3/n;->d(Lt7/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    return-object v2

    .line 23
    :catchall_0
    move-exception v2

    .line 24
    iget-wide v3, p1, Lcom/adguard/corelibs/proxy/CertificateEvent;->sessionId:J

    .line 25
    .line 26
    new-instance p1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v5, "\'On certificate\': sessionId="

    .line 32
    .line 33
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v3, ", unexpected exception"

    .line 40
    .line 41
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {v1, p1, v2}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    return-object v0
.end method

.method public onConnectionClosed(Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;)V
    .locals 6

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LW0/a;->q:LC3/n;

    .line 7
    .line 8
    :try_start_0
    iget-object v1, p0, LW0/a;->m:Ljava/util/concurrent/ConcurrentHashMap;

    .line 9
    .line 10
    iget-wide v2, p1, Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;->id:J

    .line 11
    .line 12
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LW0/f;

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    iget-wide v1, p1, Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;->id:J

    .line 25
    .line 26
    new-instance v3, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v4, "\'Connection closed\': sessionId="

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v1, ", can\'t find a session, do nothing"

    .line 40
    .line 41
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-interface {v0, v1}, LC3/n;->n(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :catchall_0
    move-exception v1

    .line 53
    goto :goto_2

    .line 54
    :cond_0
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object v2, p0, LW0/a;->b:Lt/c;

    .line 58
    .line 59
    const/4 v3, 0x2

    .line 60
    invoke-virtual {v2, v3}, Lt/c;->e(I)V

    .line 61
    .line 62
    .line 63
    iget-object v2, p0, LW0/a;->o:Ljava/util/HashMap;

    .line 64
    .line 65
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    :try_start_1
    iget-wide v3, p1, Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;->id:J

    .line 67
    .line 68
    invoke-virtual {p0, v3, v4}, LW0/a;->d(J)Ljava/util/Map;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    iget-object v4, p0, LW0/a;->h:Lc1/n;

    .line 73
    .line 74
    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    invoke-virtual {v4, v5}, Lc1/n;->M(Ljava/util/Collection;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_1

    .line 94
    .line 95
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    check-cast v4, Ljava/lang/String;

    .line 100
    .line 101
    iget-object v5, p0, LW0/a;->o:Ljava/util/HashMap;

    .line 102
    .line 103
    invoke-virtual {v5, v4}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :catchall_1
    move-exception v1

    .line 108
    goto :goto_1

    .line 109
    :cond_1
    sget-object v3, Le7/E;->a:Le7/E;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 110
    .line 111
    :try_start_2
    monitor-exit v2

    .line 112
    sget-object v2, LW0/a;->q:LC3/n;

    .line 113
    .line 114
    new-instance v3, LW0/a$e;

    .line 115
    .line 116
    invoke-direct {v3, v1, p1}, LW0/a$e;-><init>(LW0/f;Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v2, v3}, LC3/n;->d(Lt7/a;)V

    .line 120
    .line 121
    .line 122
    goto :goto_3

    .line 123
    :goto_1
    monitor-exit v2

    .line 124
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 125
    :goto_2
    iget-wide v2, p1, Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;->id:J

    .line 126
    .line 127
    new-instance p1, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    const-string v4, "\'Connection closed\': sessionId="

    .line 133
    .line 134
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string v2, ", unexpected exception"

    .line 141
    .line 142
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-interface {v0, p1, v1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 150
    .line 151
    .line 152
    :goto_3
    return-void
.end method

.method public onCookieModified(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;)V
    .locals 8

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LW0/a;->q:LC3/n;

    .line 7
    .line 8
    :try_start_0
    iget-wide v1, p1, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->requestId:J

    .line 9
    .line 10
    iget-wide v3, p1, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->sessionId:J

    .line 11
    .line 12
    iget-object v5, p0, LW0/a;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 13
    .line 14
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    invoke-virtual {v5, v6}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    check-cast v5, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;

    .line 23
    .line 24
    if-nez v5, :cond_0

    .line 25
    .line 26
    new-instance v5, LW0/a$g;

    .line 27
    .line 28
    invoke-direct {v5, v1, v2, v3, v4}, LW0/a$g;-><init>(JJ)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v0, v5}, LC3/n;->k(Lt7/a;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-static {v5}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object v6, p0, LW0/a;->m:Ljava/util/concurrent/ConcurrentHashMap;

    .line 41
    .line 42
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    invoke-virtual {v6, v7}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    check-cast v6, LW0/f;

    .line 51
    .line 52
    if-nez v6, :cond_1

    .line 53
    .line 54
    new-instance v5, LW0/a$h;

    .line 55
    .line 56
    invoke-direct {v5, v1, v2, v3, v4}, LW0/a$h;-><init>(JJ)V

    .line 57
    .line 58
    .line 59
    invoke-interface {v0, v5}, LC3/n;->k(Lt7/a;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    invoke-static {v6}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v7, p0, LW0/a;->g:LG/n;

    .line 67
    .line 68
    invoke-virtual {v6}, LW0/f;->d()Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    invoke-static {v6}, Lg/d;->a(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    invoke-virtual {v7, p1, v5, v6}, LG/n;->Wb(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    new-instance v5, LW0/a$f;

    .line 80
    .line 81
    invoke-direct {v5, v1, v2, v3, v4}, LW0/a$f;-><init>(JJ)V

    .line 82
    .line 83
    .line 84
    invoke-interface {v0, v5}, LC3/n;->d(Lt7/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :goto_0
    iget-wide v2, p1, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->requestId:J

    .line 89
    .line 90
    iget-wide v4, p1, Lcom/adguard/corelibs/proxy/CookieModifiedEvent;->sessionId:J

    .line 91
    .line 92
    new-instance p1, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 95
    .line 96
    .line 97
    const-string v6, "\'Cookie modified\': requestId="

    .line 98
    .line 99
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const-string v2, " sessionId="

    .line 106
    .line 107
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v2, ", unexpected exception"

    .line 114
    .line 115
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-interface {v0, p1, v1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 123
    .line 124
    .line 125
    :goto_1
    return-void
.end method

.method public onDnsMessage(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V
    .locals 6

    .line 1
    sget-object v0, LW0/a;->q:LC3/n;

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    :try_start_0
    iget-wide v1, p1, Lcom/adguard/corelibs/proxy/DnsMessageEvent;->sessionId:J

    .line 6
    .line 7
    iget-object v3, p1, Lcom/adguard/corelibs/proxy/DnsMessageEvent;->message:[B

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    new-instance v1, LW0/a$j;

    .line 12
    .line 13
    invoke-direct {v1, p1}, LW0/a$j;-><init>(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, LC3/n;->k(Lt7/a;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    invoke-static {v3}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object v4, p0, LW0/a;->k:LT0/g;

    .line 26
    .line 27
    iget-short v5, p1, Lcom/adguard/corelibs/proxy/DnsMessageEvent;->requestId:S

    .line 28
    .line 29
    invoke-virtual {v4, v1, v2, v5, v3}, LT0/g;->v0(JS[B)V

    .line 30
    .line 31
    .line 32
    iget-object v3, p0, LW0/a;->m:Ljava/util/concurrent/ConcurrentHashMap;

    .line 33
    .line 34
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v3, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, LW0/f;

    .line 43
    .line 44
    if-nez v1, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {v1, p1}, LW0/f;->m(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    new-instance v1, LW0/a$i;

    .line 51
    .line 52
    invoke-direct {v1, p1}, LW0/a$i;-><init>(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v0, v1}, LC3/n;->d(Lt7/a;)V

    .line 56
    .line 57
    .line 58
    goto :goto_4

    .line 59
    :cond_2
    new-instance v1, LW0/a$k;

    .line 60
    .line 61
    invoke-direct {v1, p1}, LW0/a$k;-><init>(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v0, v1}, LC3/n;->k(Lt7/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :goto_1
    const/4 v2, 0x0

    .line 69
    if-eqz p1, :cond_3

    .line 70
    .line 71
    iget-short v3, p1, Lcom/adguard/corelibs/proxy/DnsMessageEvent;->requestId:S

    .line 72
    .line 73
    invoke-static {v3}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    goto :goto_2

    .line 78
    :cond_3
    move-object v3, v2

    .line 79
    :goto_2
    if-eqz p1, :cond_4

    .line 80
    .line 81
    iget-wide v4, p1, Lcom/adguard/corelibs/proxy/DnsMessageEvent;->sessionId:J

    .line 82
    .line 83
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    goto :goto_3

    .line 88
    :cond_4
    move-object v4, v2

    .line 89
    :goto_3
    if-eqz p1, :cond_5

    .line 90
    .line 91
    iget-object v2, p1, Lcom/adguard/corelibs/proxy/DnsMessageEvent;->message:[B

    .line 92
    .line 93
    :cond_5
    invoke-static {v2}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    const-string/jumbo v2, "toString(...)"

    .line 98
    .line 99
    .line 100
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    new-instance v2, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 106
    .line 107
    .line 108
    const-string v5, "\'DnsMessage\': requestId="

    .line 109
    .line 110
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v3, " sessionId="

    .line 117
    .line 118
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string v3, " message="

    .line 125
    .line 126
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string p1, ", unexpected exception"

    .line 133
    .line 134
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-interface {v0, p1, v1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 142
    .line 143
    .line 144
    :goto_4
    return-void
.end method

.method public onHtmlElementRemoved(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;)V
    .locals 8

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LW0/a;->q:LC3/n;

    .line 7
    .line 8
    :try_start_0
    iget-wide v4, p1, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->requestId:J

    .line 9
    .line 10
    iget-wide v2, p1, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->sessionId:J

    .line 11
    .line 12
    iget-object v1, p0, LW0/a;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 13
    .line 14
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    invoke-virtual {v1, v6}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;

    .line 23
    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    new-instance v1, LW0/a$m;

    .line 27
    .line 28
    invoke-direct {v1, v4, v5, v2, v3}, LW0/a$m;-><init>(JJ)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v0, v1}, LC3/n;->k(Lt7/a;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object v6, p0, LW0/a;->m:Ljava/util/concurrent/ConcurrentHashMap;

    .line 41
    .line 42
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    invoke-virtual {v6, v7}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    check-cast v6, LW0/f;

    .line 51
    .line 52
    if-nez v6, :cond_1

    .line 53
    .line 54
    new-instance v1, LW0/a$n;

    .line 55
    .line 56
    invoke-direct {v1, v4, v5, v2, v3}, LW0/a$n;-><init>(JJ)V

    .line 57
    .line 58
    .line 59
    invoke-interface {v0, v1}, LC3/n;->k(Lt7/a;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    invoke-static {v6}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v6}, LW0/f;->d()Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    invoke-static {v7}, Lg/d;->a(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    invoke-virtual {p0, p1, v6, v7}, LW0/a;->j(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;LW0/f;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iget-object v6, p1, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->htmlElement:Ljava/lang/String;

    .line 78
    .line 79
    if-eqz v6, :cond_2

    .line 80
    .line 81
    iget-object v6, p0, LW0/a;->g:LG/n;

    .line 82
    .line 83
    invoke-virtual {v6, p1, v1, v7}, LG/n;->Zb(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    :cond_2
    new-instance v7, LW0/a$l;

    .line 87
    .line 88
    move-object v1, v7

    .line 89
    move-object v6, p1

    .line 90
    invoke-direct/range {v1 .. v6}, LW0/a$l;-><init>(JJLcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {v0, v7}, LC3/n;->d(Lt7/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :goto_0
    iget-wide v2, p1, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->requestId:J

    .line 98
    .line 99
    iget-wide v4, p1, Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;->sessionId:J

    .line 100
    .line 101
    new-instance p1, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string v6, "\'HTML element removed\': requestId="

    .line 107
    .line 108
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string v2, " sessionId="

    .line 115
    .line 116
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const-string v2, ", unexpected exception"

    .line 123
    .line 124
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-interface {v0, p1, v1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 132
    .line 133
    .line 134
    :goto_1
    return-void
.end method

.method public onNewConnection(Lcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;J)Lcom/adguard/corelibs/proxy/ConnectionInfo;
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v10, p2

    .line 6
    .line 7
    move-wide/from16 v11, p4

    .line 8
    .line 9
    const-string v2, "protocol"

    .line 10
    .line 11
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v2, "serverLocalAddress"

    .line 15
    .line 16
    move-object/from16 v3, p3

    .line 17
    .line 18
    invoke-static {v3, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v13, LW0/a;->q:LC3/n;

    .line 22
    .line 23
    :try_start_0
    sget-object v2, Lcom/adguard/corelibs/network/Protocol;->TCP:Lcom/adguard/corelibs/network/Protocol;

    .line 24
    .line 25
    if-ne v0, v2, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1, v11, v12, v10}, LW0/a;->g(JLjava/net/InetSocketAddress;)J

    .line 28
    .line 29
    .line 30
    move-result-wide v2

    .line 31
    :goto_0
    move-wide v14, v2

    .line 32
    goto :goto_1

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    goto :goto_2

    .line 35
    :cond_0
    invoke-virtual {v1, v11, v12, v10}, LW0/a;->h(JLjava/net/InetSocketAddress;)J

    .line 36
    .line 37
    .line 38
    move-result-wide v2

    .line 39
    goto :goto_0

    .line 40
    :goto_1
    invoke-virtual {v1, v14, v15, v10, v0}, LW0/a;->e(JLjava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 41
    .line 42
    .line 43
    move-result-object v9

    .line 44
    invoke-virtual {v9}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getDstAddress()Ljava/net/InetSocketAddress;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1, v9, v2}, LW0/a;->b(Lcom/adguard/corelibs/proxy/ConnectionInfo;Ljava/net/InetSocketAddress;)LW0/g;

    .line 49
    .line 50
    .line 51
    move-result-object v16

    .line 52
    invoke-virtual/range {v16 .. v16}, LW0/g;->a()Lcom/adguard/corelibs/proxy/FilterAction;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v9, v2}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->setFilterAction(Lcom/adguard/corelibs/proxy/FilterAction;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual/range {v16 .. v16}, LW0/g;->c()Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    xor-int/lit8 v2, v2, 0x1

    .line 64
    .line 65
    invoke-virtual {v9, v2}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->setForceDirectConnection(Z)V

    .line 66
    .line 67
    .line 68
    invoke-static/range {p4 .. p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    iget-object v6, v1, LW0/a;->m:Ljava/util/concurrent/ConcurrentHashMap;

    .line 73
    .line 74
    new-instance v7, LW0/f;

    .line 75
    .line 76
    invoke-virtual/range {v16 .. v16}, LW0/g;->a()Lcom/adguard/corelibs/proxy/FilterAction;

    .line 77
    .line 78
    .line 79
    move-result-object v17

    .line 80
    move-object v2, v7

    .line 81
    move-object/from16 v3, p1

    .line 82
    .line 83
    move-wide/from16 v4, p4

    .line 84
    .line 85
    move-object v0, v6

    .line 86
    move-object v10, v7

    .line 87
    move-wide v6, v14

    .line 88
    move-object v1, v8

    .line 89
    move-object v8, v9

    .line 90
    move-object/from16 v18, v9

    .line 91
    .line 92
    move-object/from16 v9, v17

    .line 93
    .line 94
    invoke-direct/range {v2 .. v9}, LW0/f;-><init>(Lcom/adguard/corelibs/network/Protocol;JJLcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/proxy/FilterAction;)V

    .line 95
    .line 96
    .line 97
    invoke-interface {v0, v1, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    new-instance v0, LW0/a$o;

    .line 101
    .line 102
    move-object v2, v0

    .line 103
    move-object/from16 v3, p1

    .line 104
    .line 105
    move-wide/from16 v4, p4

    .line 106
    .line 107
    move-wide v6, v14

    .line 108
    move-object/from16 v8, v16

    .line 109
    .line 110
    move-object/from16 v9, v18

    .line 111
    .line 112
    invoke-direct/range {v2 .. v9}, LW0/a$o;-><init>(Lcom/adguard/corelibs/network/Protocol;JJLW0/g;Lcom/adguard/corelibs/proxy/ConnectionInfo;)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v13, v0}, LC3/n;->d(Lt7/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 116
    .line 117
    .line 118
    return-object v18

    .line 119
    :goto_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    const-string v2, "\'New connection\': sessionId="

    .line 125
    .line 126
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v2, ", unexpected exception"

    .line 133
    .line 134
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-interface {v13, v1, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 142
    .line 143
    .line 144
    move-object/from16 v1, p0

    .line 145
    .line 146
    iget-object v0, v1, LW0/a;->b:Lt/c;

    .line 147
    .line 148
    const/4 v2, 0x0

    .line 149
    move-object/from16 v3, p2

    .line 150
    .line 151
    invoke-virtual {v0, v3, v2}, Lt/c;->b(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    return-object v0
.end method

.method public onRequestProcessed(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;)V
    .locals 10

    .line 1
    const-string v0, " isOutboundProxyUsed="

    .line 2
    .line 3
    const-string v1, " sessionId="

    .line 4
    .line 5
    const-string v2, "\'Request processed\': requestId="

    .line 6
    .line 7
    const-string v3, "event"

    .line 8
    .line 9
    invoke-static {p1, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object v3, LW0/a;->q:LC3/n;

    .line 13
    .line 14
    :try_start_0
    iget-object v4, p0, LW0/a;->m:Ljava/util/concurrent/ConcurrentHashMap;

    .line 15
    .line 16
    iget-wide v5, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->sessionId:J

    .line 17
    .line 18
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    invoke-virtual {v4, v5}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast v4, LW0/f;

    .line 27
    .line 28
    if-nez v4, :cond_0

    .line 29
    .line 30
    iget-wide v4, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->requestId:J

    .line 31
    .line 32
    iget-wide v6, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->sessionId:J

    .line 33
    .line 34
    iget-boolean v8, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->outboundProxyUsed:Z

    .line 35
    .line 36
    new-instance v9, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v9, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v9, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v4, ", can\'t find a session, do nothing"

    .line 60
    .line 61
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-interface {v3, v4}, LC3/n;->n(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :catchall_0
    move-exception v4

    .line 73
    goto/16 :goto_1

    .line 74
    .line 75
    :cond_0
    invoke-static {v4}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget-object v5, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->remoteAddress:Ljava/net/InetSocketAddress;

    .line 79
    .line 80
    if-nez v5, :cond_1

    .line 81
    .line 82
    iget-object v5, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->protocol:Lcom/adguard/corelibs/network/Protocol;

    .line 83
    .line 84
    sget-object v6, Lcom/adguard/corelibs/network/Protocol;->HTTP1:Lcom/adguard/corelibs/network/Protocol;

    .line 85
    .line 86
    if-eq v5, v6, :cond_1

    .line 87
    .line 88
    new-instance v4, LW0/a$p;

    .line 89
    .line 90
    invoke-direct {v4, p1}, LW0/a$p;-><init>(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {v3, v4}, LC3/n;->k(Lt7/a;)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_1
    iget-object v5, p0, LW0/a;->m:Ljava/util/concurrent/ConcurrentHashMap;

    .line 98
    .line 99
    iget-wide v6, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->sessionId:J

    .line 100
    .line 101
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    invoke-virtual {v5, v6}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    check-cast v5, LW0/f;

    .line 110
    .line 111
    if-eqz v5, :cond_2

    .line 112
    .line 113
    invoke-virtual {v5}, LW0/f;->j()Lcom/adguard/corelibs/proxy/TlsInfoEvent;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    goto :goto_0

    .line 118
    :cond_2
    const/4 v5, 0x0

    .line 119
    :goto_0
    invoke-virtual {v4}, LW0/f;->g()I

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    add-int/lit8 v6, v6, 0x1

    .line 124
    .line 125
    invoke-virtual {v4, v6}, LW0/f;->n(I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v4}, LW0/f;->b()J

    .line 129
    .line 130
    .line 131
    move-result-wide v6

    .line 132
    iget-wide v8, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->bytesSent:J

    .line 133
    .line 134
    add-long/2addr v6, v8

    .line 135
    invoke-virtual {v4, v6, v7}, LW0/f;->l(J)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v4}, LW0/f;->a()J

    .line 139
    .line 140
    .line 141
    move-result-wide v6

    .line 142
    iget-wide v8, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->bytesReceived:J

    .line 143
    .line 144
    add-long/2addr v6, v8

    .line 145
    invoke-virtual {v4, v6, v7}, LW0/f;->k(J)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, p1, v4}, LW0/a;->k(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;LW0/f;)V

    .line 149
    .line 150
    .line 151
    iget-object v6, p0, LW0/a;->g:LG/n;

    .line 152
    .line 153
    invoke-virtual {v6, p1, v5}, LG/n;->cc(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V

    .line 154
    .line 155
    .line 156
    iget-object v5, p0, LW0/a;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 157
    .line 158
    iget-wide v6, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->requestId:J

    .line 159
    .line 160
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    invoke-virtual {v5, v6}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    check-cast v5, Lcom/adguard/corelibs/proxy/BeforeRequestEvent;

    .line 169
    .line 170
    if-nez v5, :cond_3

    .line 171
    .line 172
    iget-wide v5, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->requestId:J

    .line 173
    .line 174
    new-instance v7, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v7, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    const-string v5, ", the \'before request\' event not found, nothing to remove"

    .line 186
    .line 187
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    invoke-interface {v3, v5}, LC3/n;->n(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    :cond_3
    new-instance v5, LW0/a$q;

    .line 198
    .line 199
    invoke-direct {v5, p1, v4}, LW0/a$q;-><init>(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;LW0/f;)V

    .line 200
    .line 201
    .line 202
    invoke-interface {v3, v5}, LC3/n;->d(Lt7/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 203
    .line 204
    .line 205
    goto :goto_2

    .line 206
    :goto_1
    iget-wide v5, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->requestId:J

    .line 207
    .line 208
    iget-wide v7, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->sessionId:J

    .line 209
    .line 210
    iget-boolean p1, p1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->outboundProxyUsed:Z

    .line 211
    .line 212
    new-instance v9, Ljava/lang/StringBuilder;

    .line 213
    .line 214
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    invoke-virtual {v9, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v9, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    const-string p1, ", unexpected exception"

    .line 236
    .line 237
    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    invoke-interface {v3, p1, v4}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 245
    .line 246
    .line 247
    :goto_2
    return-void
.end method

.method public onTlsInfo(Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V
    .locals 5

    .line 1
    sget-object v0, LW0/a;->q:LC3/n;

    .line 2
    .line 3
    const-string v1, "\'Tls Info\': sessionId="

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    :try_start_0
    iget-wide v2, p1, Lcom/adguard/corelibs/proxy/TlsInfoEvent;->sessionId:J

    .line 8
    .line 9
    iget-object v4, p0, LW0/a;->m:Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    .line 11
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v4, v2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, LW0/f;

    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v2, p1}, LW0/f;->p(Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-wide v2, p1, Lcom/adguard/corelibs/proxy/TlsInfoEvent;->sessionId:J

    .line 28
    .line 29
    new-instance v4, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v0, v2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    goto :goto_3

    .line 48
    :catchall_0
    move-exception v2

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    new-instance v2, LW0/a$r;

    .line 51
    .line 52
    invoke-direct {v2, p1}, LW0/a$r;-><init>(Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v0, v2}, LC3/n;->k(Lt7/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :goto_1
    if-eqz p1, :cond_2

    .line 60
    .line 61
    iget-wide v3, p1, Lcom/adguard/corelibs/proxy/TlsInfoEvent;->sessionId:J

    .line 62
    .line 63
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    const/4 p1, 0x0

    .line 69
    :goto_2
    new-instance v3, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string p1, ", unexpected exception"

    .line 81
    .line 82
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-interface {v0, p1, v2}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    :goto_3
    return-void
.end method
