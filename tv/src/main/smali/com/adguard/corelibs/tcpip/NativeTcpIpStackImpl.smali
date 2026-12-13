.class public Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;
.super Ljava/lang/Object;
.source "NativeTcpIpStackImpl.java"

# interfaces
.implements Lcom/adguard/corelibs/tcpip/NativeTcpIpStack;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;
    }
.end annotation


# static fields
.field private static final LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;


# instance fields
.field private callbacks:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;

.field private nativePtr:J

.field private final raisedConnections:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final syncRoot:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/corelibs/logger/NativeLogger;->getFacade(Ljava/lang/Class;)Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/os/ParcelFileDescriptor;ILjava/io/File;Lcom/adguard/corelibs/network/OutboundProxyConfig;Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;Ljava/util/concurrent/ExecutorService;Landroid/net/VpnService;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->syncRoot:Ljava/lang/Object;

    .line 10
    .line 11
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->raisedConnections:Ljava/util/concurrent/ConcurrentHashMap;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz p3, :cond_0

    .line 23
    .line 24
    invoke-virtual {p3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p3, 0x0

    .line 30
    :goto_0
    invoke-direct {p0, v0, p2, p3, p4}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->init(IILjava/lang/String;Lcom/adguard/corelibs/network/OutboundProxyConfig;)J

    .line 31
    .line 32
    .line 33
    move-result-wide p2

    .line 34
    iput-wide p2, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->nativePtr:J

    .line 35
    .line 36
    new-instance p2, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;

    .line 37
    .line 38
    invoke-direct {p2, p0, p5, p6, p7}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;-><init>(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;Ljava/util/concurrent/ExecutorService;Landroid/net/VpnService;)V

    .line 39
    .line 40
    .line 41
    iput-object p2, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->callbacks:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->detachFd()I

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public static synthetic access$000(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->runNative()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->handleInterruptedException()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;I[BI[BI)Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->constructConnectionInfo(I[BI[BI)Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$300(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;)Ljava/util/concurrent/ConcurrentHashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->raisedConnections:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;JLcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->completeTcpConnectRequest(JLcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;JLcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->completeUdpConnectRequest(JLcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkOpen()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->syncRoot:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->nativePtr:J

    .line 5
    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long v1, v1, v3

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v2, "This TCP/IP stack instance is closed"

    .line 19
    .line 20
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw v1

    .line 24
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1
.end method

.method private native close(J)V
.end method

.method private static native completeTcpConnectRequest(JJI[BIZ)V
.end method

.method private completeTcpConnectRequest(JLcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->syncRoot:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->nativePtr:J

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-eqz v1, :cond_2

    .line 3
    invoke-virtual {p3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->getRedirectAddress()Ljava/net/InetSocketAddress;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {p3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->getRedirectAddress()Ljava/net/InetSocketAddress;

    move-result-object v1

    invoke-virtual {v1}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    move-result-object v1

    invoke-virtual {v1}, Ljava/net/InetAddress;->getAddress()[B

    move-result-object v1

    :goto_0
    move-object v8, v1

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    new-array v1, v2, [B

    goto :goto_0

    .line 4
    :goto_1
    invoke-virtual {p3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->getRedirectAddress()Ljava/net/InetSocketAddress;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {p3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->getRedirectAddress()Ljava/net/InetSocketAddress;

    move-result-object v1

    invoke-virtual {v1}, Ljava/net/InetSocketAddress;->getPort()I

    move-result v2

    :cond_1
    move v9, v2

    .line 5
    iget-wide v3, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->nativePtr:J

    invoke-virtual {p3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->getResultType()Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->getCode()I

    move-result v7

    invoke-virtual {p3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->isForceDirectConnection()Z

    move-result v10

    move-wide v5, p1

    invoke-static/range {v3 .. v10}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->completeTcpConnectRequest(JJI[BIZ)V

    .line 6
    :cond_2
    monitor-exit v0

    return-void

    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method private static native completeUdpConnectRequest(JJI[BIZ)V
.end method

.method private completeUdpConnectRequest(JLcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->syncRoot:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->nativePtr:J

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-eqz v1, :cond_2

    .line 3
    invoke-virtual {p3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->getRedirectAddress()Ljava/net/InetSocketAddress;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {p3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->getRedirectAddress()Ljava/net/InetSocketAddress;

    move-result-object v1

    invoke-virtual {v1}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    move-result-object v1

    invoke-virtual {v1}, Ljava/net/InetAddress;->getAddress()[B

    move-result-object v1

    :goto_0
    move-object v8, v1

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    new-array v1, v2, [B

    goto :goto_0

    .line 4
    :goto_1
    invoke-virtual {p3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->getRedirectAddress()Ljava/net/InetSocketAddress;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {p3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->getRedirectAddress()Ljava/net/InetSocketAddress;

    move-result-object v1

    invoke-virtual {v1}, Ljava/net/InetSocketAddress;->getPort()I

    move-result v2

    :cond_1
    move v9, v2

    .line 5
    iget-wide v3, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->nativePtr:J

    invoke-virtual {p3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->getResultType()Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->getCode()I

    move-result v7

    invoke-virtual {p3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->isForceDirectConnection()Z

    move-result v10

    move-wide v5, p1

    invoke-static/range {v3 .. v10}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->completeUdpConnectRequest(JJI[BIZ)V

    .line 6
    :cond_2
    monitor-exit v0

    return-void

    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method private constructConnectionInfo(I[BI[BI)Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;
    .locals 1

    .line 1
    new-instance v0, Ljava/net/InetSocketAddress;

    .line 2
    .line 3
    invoke-static {p2}, Ljava/net/InetAddress;->getByAddress([B)Ljava/net/InetAddress;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-direct {v0, p2, p3}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 8
    .line 9
    .line 10
    new-instance p2, Ljava/net/InetSocketAddress;

    .line 11
    .line 12
    invoke-static {p4}, Ljava/net/InetAddress;->getByAddress([B)Ljava/net/InetAddress;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    invoke-direct {p2, p3, p5}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 17
    .line 18
    .line 19
    new-instance p3, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/adguard/corelibs/network/Protocol;->getByCode(I)Lcom/adguard/corelibs/network/Protocol;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p3, p1, v0, p2}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;-><init>(Lcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)V

    .line 26
    .line 27
    .line 28
    return-object p3
.end method

.method private native getTcpConnectionIdByAddrPort(J[BI)J
.end method

.method private native getUdpConnectionIdByPort(JI)J
.end method

.method private handleInterruptedException()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->stop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private native init(IILjava/lang/String;Lcom/adguard/corelibs/network/OutboundProxyConfig;)J
.end method

.method private native reset(J)V
.end method

.method private native run(J)V
.end method

.method private runNative()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->checkOpen()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->nativePtr:J

    .line 5
    .line 6
    invoke-direct {p0, v0, v1}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->run(J)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private native stop(J)V
.end method


# virtual methods
.method public close()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->syncRoot:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->nativePtr:J

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-eqz v5, :cond_0

    .line 3
    invoke-direct {p0, v1, v2}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->close(J)V

    .line 4
    iput-wide v3, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->nativePtr:J

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    .line 5
    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public getTcpConnectionIdBySocketAddress(Ljava/net/InetSocketAddress;)Ljava/lang/Long;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->syncRoot:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    invoke-direct {p0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->checkOpen()V

    .line 6
    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    sget-object p1, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 11
    .line 12
    const-string v2, "null address"

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    new-array v3, v3, [Ljava/lang/Object;

    .line 16
    .line 17
    invoke-interface {p1, v2, v3}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->error(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/NoSuchElementException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    return-object v1

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    :try_start_2
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Ljava/net/InetAddress;->getAddress()[B

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iget-wide v3, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->nativePtr:J

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getPort()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-direct {p0, v3, v4, v2, p1}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->getTcpConnectionIdByAddrPort(J[BI)J

    .line 39
    .line 40
    .line 41
    move-result-wide v2

    .line 42
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object p1
    :try_end_2
    .catch Ljava/util/NoSuchElementException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 46
    :try_start_3
    monitor-exit v0

    .line 47
    return-object p1

    .line 48
    :catch_0
    monitor-exit v0

    .line 49
    return-object v1

    .line 50
    :goto_0
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 51
    throw p1
.end method

.method public getUdpConnectionIdBySocketAddress(Ljava/net/InetSocketAddress;)Ljava/lang/Long;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->syncRoot:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    invoke-direct {p0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->checkOpen()V

    .line 6
    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    sget-object p1, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 11
    .line 12
    const-string v2, "null address"

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    new-array v3, v3, [Ljava/lang/Object;

    .line 16
    .line 17
    invoke-interface {p1, v2, v3}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->error(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/NoSuchElementException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    return-object v1

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    :try_start_2
    iget-wide v2, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->nativePtr:J

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getPort()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    invoke-direct {p0, v2, v3, p1}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->getUdpConnectionIdByPort(JI)J

    .line 31
    .line 32
    .line 33
    move-result-wide v2

    .line 34
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 35
    .line 36
    .line 37
    move-result-object p1
    :try_end_2
    .catch Ljava/util/NoSuchElementException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 38
    :try_start_3
    monitor-exit v0

    .line 39
    return-object p1

    .line 40
    :catch_0
    monitor-exit v0

    .line 41
    return-object v1

    .line 42
    :goto_0
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 43
    throw p1
.end method

.method public reset()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->syncRoot:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->checkOpen()V

    .line 3
    iget-wide v1, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->nativePtr:J

    invoke-direct {p0, v1, v2}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->reset(J)V

    .line 4
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public run()V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$1;

    invoke-direct {v0, p0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$1;-><init>(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;)V

    invoke-static {v0}, Lcom/adguard/corelibs/tcpip/NativeRunner;->run(Lcom/adguard/corelibs/tcpip/NativeRunner$NativeRunnable;)V

    return-void
.end method

.method public stop()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->syncRoot:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->checkOpen()V

    .line 3
    iget-wide v1, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->nativePtr:J

    invoke-direct {p0, v1, v2}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->stop(J)V

    .line 4
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
