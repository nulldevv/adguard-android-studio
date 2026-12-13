.class Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;
.super Ljava/lang/Object;
.source "NativeTcpIpStackImpl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Callbacks"
.end annotation


# instance fields
.field private final listener:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;

.field private final listenerExecutor:Ljava/util/concurrent/ExecutorService;

.field final synthetic this$0:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

.field private final vpnService:Landroid/net/VpnService;


# direct methods
.method public constructor <init>(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;Ljava/util/concurrent/ExecutorService;Landroid/net/VpnService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->this$0:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->listener:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->listenerExecutor:Ljava/util/concurrent/ExecutorService;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->vpnService:Landroid/net/VpnService;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic access$400(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;)Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->listener:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public onTcpClosed(J)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->this$0:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->access$300(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->listenerExecutor:Ljava/util/concurrent/ExecutorService;

    .line 19
    .line 20
    new-instance v1, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$2;

    .line 21
    .line 22
    invoke-direct {v1, p0, p1, p2}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$2;-><init>(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;J)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onTcpConnectRequest(J[BI[BI)V
    .locals 6

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->this$0:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/corelibs/network/Protocol;->TCP:Lcom/adguard/corelibs/network/Protocol;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/adguard/corelibs/network/Protocol;->getCode()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    move-object v2, p3

    .line 10
    move v3, p4

    .line 11
    move-object v4, p5

    .line 12
    move v5, p6

    .line 13
    invoke-static/range {v0 .. v5}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->access$200(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;I[BI[BI)Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    iget-object p4, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->this$0:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

    .line 18
    .line 19
    invoke-static {p4}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->access$300(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 20
    .line 21
    .line 22
    move-result-object p4

    .line 23
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 24
    .line 25
    .line 26
    move-result-object p5

    .line 27
    const/4 p6, 0x0

    .line 28
    invoke-static {p6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p6

    .line 32
    invoke-virtual {p4, p5, p6}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    iget-object p4, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->listenerExecutor:Ljava/util/concurrent/ExecutorService;

    .line 36
    .line 37
    new-instance p5, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$1;

    .line 38
    .line 39
    invoke-direct {p5, p0, p1, p2, p3}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$1;-><init>(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;JLcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p4, p5}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catch_0
    iget-object p3, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->this$0:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

    .line 47
    .line 48
    sget-object p4, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->REJECT:Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 49
    .line 50
    invoke-static {p3, p1, p2, p4}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->access$500(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;JLcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V

    .line 51
    .line 52
    .line 53
    :goto_0
    return-void
.end method

.method public onTcpStatistics(JJJ)V
    .locals 11

    .line 1
    move-object v8, p0

    .line 2
    iget-object v0, v8, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->this$0:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

    .line 3
    .line 4
    invoke-static {v0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->access$300(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v9, v8, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->listenerExecutor:Ljava/util/concurrent/ExecutorService;

    .line 20
    .line 21
    new-instance v10, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$3;

    .line 22
    .line 23
    move-object v0, v10

    .line 24
    move-object v1, p0

    .line 25
    move-wide v2, p1

    .line 26
    move-wide v4, p3

    .line 27
    move-wide/from16 v6, p5

    .line 28
    .line 29
    invoke-direct/range {v0 .. v7}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$3;-><init>(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;JJJ)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v9, v10}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onUdpClosed(J)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->this$0:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->access$300(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->listenerExecutor:Ljava/util/concurrent/ExecutorService;

    .line 19
    .line 20
    new-instance v1, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$5;

    .line 21
    .line 22
    invoke-direct {v1, p0, p1, p2}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$5;-><init>(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;J)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onUdpConnectRequest(JI[BI[BI)V
    .locals 6

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->this$0:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

    .line 2
    .line 3
    move v1, p3

    .line 4
    move-object v2, p4

    .line 5
    move v3, p5

    .line 6
    move-object v4, p6

    .line 7
    move v5, p7

    .line 8
    invoke-static/range {v0 .. v5}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->access$200(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;I[BI[BI)Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    iget-object p4, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->this$0:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

    .line 13
    .line 14
    invoke-static {p4}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->access$300(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 15
    .line 16
    .line 17
    move-result-object p4

    .line 18
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object p5

    .line 22
    const/4 p6, 0x0

    .line 23
    invoke-static {p6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object p6

    .line 27
    invoke-virtual {p4, p5, p6}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    iget-object p4, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->listenerExecutor:Ljava/util/concurrent/ExecutorService;

    .line 31
    .line 32
    new-instance p5, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$4;

    .line 33
    .line 34
    invoke-direct {p5, p0, p1, p2, p3}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$4;-><init>(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;JLcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p4, p5}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catch_0
    iget-object p3, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->this$0:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

    .line 42
    .line 43
    sget-object p4, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->REJECT:Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 44
    .line 45
    invoke-static {p3, p1, p2, p4}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->access$600(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;JLcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    return-void
.end method

.method public onUdpStatistics(JJJ)V
    .locals 11

    .line 1
    move-object v8, p0

    .line 2
    iget-object v0, v8, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->this$0:Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;

    .line 3
    .line 4
    invoke-static {v0}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;->access$300(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl;)Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v9, v8, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->listenerExecutor:Ljava/util/concurrent/ExecutorService;

    .line 20
    .line 21
    new-instance v10, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$6;

    .line 22
    .line 23
    move-object v0, v10

    .line 24
    move-object v1, p0

    .line 25
    move-wide v2, p1

    .line 26
    move-wide v4, p3

    .line 27
    move-wide/from16 v6, p5

    .line 28
    .line 29
    invoke-direct/range {v0 .. v7}, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks$6;-><init>(Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;JJJ)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v9, v10}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public protect(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/tcpip/NativeTcpIpStackImpl$Callbacks;->vpnService:Landroid/net/VpnService;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/net/VpnService;->protect(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
