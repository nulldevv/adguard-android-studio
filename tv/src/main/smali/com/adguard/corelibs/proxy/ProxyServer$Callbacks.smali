.class Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;
.super Ljava/lang/Object;
.source "ProxyServer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/corelibs/proxy/ProxyServer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Callbacks"
.end annotation


# instance fields
.field private final listener:Lcom/adguard/corelibs/proxy/ProxyServerListener;

.field private final listenerExecutor:Ljava/util/concurrent/ExecutorService;

.field private final threshold:J


# direct methods
.method public constructor <init>(Ljava/util/concurrent/ExecutorService;Lcom/adguard/corelibs/proxy/ProxyServerListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->listenerExecutor:Ljava/util/concurrent/ExecutorService;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->listener:Lcom/adguard/corelibs/proxy/ProxyServerListener;

    .line 7
    .line 8
    invoke-static {}, Lcom/adguard/corelibs/CoreLibs;->getDeveloperModeFlags()Ljava/util/EnumSet;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    sget-object p2, Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;->CALLBACKS_PROFILING:Lcom/adguard/corelibs/CoreLibs$DeveloperModeFlag;

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lcom/adguard/corelibs/CoreLibs;->getCallbacksProfilingThresholdNanos()J

    .line 21
    .line 22
    .line 23
    move-result-wide p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-wide/16 p1, -0x1

    .line 26
    .line 27
    :goto_0
    iput-wide p1, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->threshold:J

    .line 28
    .line 29
    return-void
.end method

.method public static synthetic a(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Ljava/lang/Runnable;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->lambda$execute$0(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;)Lcom/adguard/corelibs/proxy/ProxyServerListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->listener:Lcom/adguard/corelibs/proxy/ProxyServerListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Ljava/util/concurrent/Callable;Ljava/lang/String;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->lambda$submit$1(Ljava/util/concurrent/Callable;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->lambda$onDnsMessage$2(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$execute$0(Ljava/lang/Runnable;Ljava/lang/String;)V
    .locals 6

    .line 1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    sub-long/2addr v2, v0

    .line 13
    iget-wide v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->threshold:J

    .line 14
    .line 15
    cmp-long p1, v2, v0

    .line 16
    .line 17
    if-lez p1, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/adguard/corelibs/proxy/ProxyServer;->access$200()Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    long-to-double v0, v2

    .line 24
    const-wide v2, 0x412e848000000000L    # 1000000.0

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    div-double/2addr v0, v2

    .line 30
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-wide v4, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->threshold:J

    .line 35
    .line 36
    long-to-double v4, v4

    .line 37
    div-double/2addr v4, v2

    .line 38
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    filled-new-array {p2, v0, v1}, [Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    const-string v0, "Application-side handler for {} ran for {} ms, threshold {} ms"

    .line 47
    .line 48
    invoke-interface {p1, v0, p2}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->warn(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method

.method private synthetic lambda$onDnsMessage$2(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->listener:Lcom/adguard/corelibs/proxy/ProxyServerListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/adguard/corelibs/proxy/ProxyServerListener;->onDnsMessage(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    :goto_0
    return-void

    .line 12
    :goto_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 13
    .line 14
    const-string v1, "Uncaught exception in onDnsMessage handler"

    .line 15
    .line 16
    invoke-direct {v0, v1, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method private synthetic lambda$submit$1(Ljava/util/concurrent/Callable;Ljava/lang/String;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    sub-long/2addr v2, v0

    .line 14
    iget-wide v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->threshold:J

    .line 15
    .line 16
    cmp-long v0, v2, v0

    .line 17
    .line 18
    if-lez v0, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lcom/adguard/corelibs/proxy/ProxyServer;->access$200()Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    long-to-double v1, v2

    .line 25
    const-wide v3, 0x412e848000000000L    # 1000000.0

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    div-double/2addr v1, v3

    .line 31
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget-wide v5, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->threshold:J

    .line 36
    .line 37
    long-to-double v5, v5

    .line 38
    div-double/2addr v5, v3

    .line 39
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    filled-new-array {p2, v1, v2}, [Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    const-string v1, "Application-side handler for {} ran for {} ms, threshold {} ms"

    .line 48
    .line 49
    invoke-interface {v0, v1, p2}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->warn(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    return-object p1
.end method


# virtual methods
.method public execute(Ljava/lang/Runnable;)V
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->threshold:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-class v1, Lcom/adguard/corelibs/proxy/ProxyServer;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    new-instance v2, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$1;

    .line 24
    .line 25
    invoke-direct {v2, p0, v1, v0}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$1;-><init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$1;->call()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lcom/adguard/corelibs/proxy/d;

    .line 33
    .line 34
    invoke-direct {v1, p0, p1, v0}, Lcom/adguard/corelibs/proxy/d;-><init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    move-object p1, v1

    .line 38
    :cond_0
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->listenerExecutor:Ljava/util/concurrent/ExecutorService;

    .line 39
    .line 40
    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public onBeforeRequest(Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$3;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$3;-><init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->execute(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onBrowserApiRequest(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$6;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$6;-><init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->execute(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onCertificate(Lcom/adguard/corelibs/proxy/CertificateEvent;)I
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$7;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$7;-><init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Lcom/adguard/corelibs/proxy/CertificateEvent;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :try_start_0
    invoke-interface {p1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/adguard/corelibs/proxy/CertificateEvent$Action;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/CertificateEvent$Action;->getCode()I

    .line 17
    .line 18
    .line 19
    move-result p1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    return p1

    .line 21
    :catch_0
    sget-object p1, Lcom/adguard/corelibs/proxy/CertificateEvent$Action;->ADD_EXCEPTION:Lcom/adguard/corelibs/proxy/CertificateEvent$Action;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/CertificateEvent$Action;->getCode()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public onConnectionClosed(Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$5;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$5;-><init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->execute(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onCookieModified(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$10;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$10;-><init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Lcom/adguard/corelibs/proxy/CookieModifiedEvent;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->execute(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onDnsMessage(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/adguard/corelibs/proxy/c;-><init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->execute(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onHtmlElementRemoved(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$9;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$9;-><init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->execute(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onRequestProcessed(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$4;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$4;-><init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Lcom/adguard/corelibs/proxy/RequestProcessedEvent;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->execute(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onTlsInfo(Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$8;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$8;-><init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->execute(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->threshold:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$2;

    .line 18
    .line 19
    invoke-direct {v1, p0, v0}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$2;-><init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks$2;->call()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lcom/adguard/corelibs/proxy/b;

    .line 27
    .line 28
    invoke-direct {v1, p0, p1, v0}, Lcom/adguard/corelibs/proxy/b;-><init>(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;Ljava/util/concurrent/Callable;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    move-object p1, v1

    .line 32
    :cond_0
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->listenerExecutor:Ljava/util/concurrent/ExecutorService;

    .line 33
    .line 34
    invoke-interface {v0, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method
