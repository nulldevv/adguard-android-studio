.class public Lch/qos/logback/classic/net/server/ServerSocketReceiver;
.super Lch/qos/logback/classic/net/ReceiverBase;


# static fields
.field public static final DEFAULT_BACKLOG:I = 0x32


# instance fields
.field private address:Ljava/lang/String;

.field private backlog:I

.field private port:I

.field private runner:Lch/qos/logback/core/net/server/ServerRunner;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lch/qos/logback/classic/net/ReceiverBase;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x11d0

    .line 5
    .line 6
    iput v0, p0, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->port:I

    .line 7
    .line 8
    const/16 v0, 0x32

    .line 9
    .line 10
    iput v0, p0, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->backlog:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public createServerListener(Ljava/net/ServerSocket;)Lch/qos/logback/core/net/server/ServerListener;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/ServerSocket;",
            ")",
            "Lch/qos/logback/core/net/server/ServerListener<",
            "Lch/qos/logback/classic/net/server/RemoteAppenderClient;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lch/qos/logback/classic/net/server/RemoteAppenderServerListener;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lch/qos/logback/classic/net/server/RemoteAppenderServerListener;-><init>(Ljava/net/ServerSocket;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public createServerRunner(Lch/qos/logback/core/net/server/ServerListener;Ljava/util/concurrent/Executor;)Lch/qos/logback/core/net/server/ServerRunner;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lch/qos/logback/core/net/server/ServerListener<",
            "Lch/qos/logback/classic/net/server/RemoteAppenderClient;",
            ">;",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Lch/qos/logback/core/net/server/ServerRunner;"
        }
    .end annotation

    .line 1
    new-instance v0, Lch/qos/logback/classic/net/server/RemoteAppenderServerRunner;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lch/qos/logback/classic/net/server/RemoteAppenderServerRunner;-><init>(Lch/qos/logback/core/net/server/ServerListener;Ljava/util/concurrent/Executor;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public getAddress()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->address:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBacklog()I
    .locals 1

    .line 1
    iget v0, p0, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->backlog:I

    .line 2
    .line 3
    return v0
.end method

.method public getInetAddress()Ljava/net/InetAddress;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->getAddress()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->getAddress()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public getPort()I
    .locals 1

    .line 1
    iget v0, p0, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->port:I

    .line 2
    .line 3
    return v0
.end method

.method public getRunnableTask()Ljava/lang/Runnable;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->runner:Lch/qos/logback/core/net/server/ServerRunner;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServerSocketFactory()Ljavax/net/ServerSocketFactory;
    .locals 1

    .line 1
    invoke-static {}, Ljavax/net/ServerSocketFactory;->getDefault()Ljavax/net/ServerSocketFactory;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public onStop()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->runner:Lch/qos/logback/core/net/server/ServerRunner;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {v0}, Lch/qos/logback/core/net/server/ServerRunner;->stop()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catch_0
    move-exception v0

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "server shutdown error: "

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p0, v1, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method

.method public setAddress(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->address:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBacklog(I)V
    .locals 0

    .line 1
    iput p1, p0, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->backlog:I

    .line 2
    .line 3
    return-void
.end method

.method public setPort(I)V
    .locals 0

    .line 1
    iput p1, p0, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->port:I

    .line 2
    .line 3
    return-void
.end method

.method public shouldStart()Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->getServerSocketFactory()Ljavax/net/ServerSocketFactory;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {p0}, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->getPort()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    invoke-virtual {p0}, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->getBacklog()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    invoke-virtual {p0}, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->getInetAddress()Ljava/net/InetAddress;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {v1, v2, v3, v4}, Ljavax/net/ServerSocketFactory;->createServerSocket(IILjava/net/InetAddress;)Ljava/net/ServerSocket;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0, v0}, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->createServerListener(Ljava/net/ServerSocket;)Lch/qos/logback/core/net/server/ServerListener;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p0}, Lch/qos/logback/core/spi/ContextAwareBase;->getContext()Lch/qos/logback/core/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v2}, Lch/qos/logback/core/Context;->getScheduledExecutorService()Ljava/util/concurrent/ScheduledExecutorService;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {p0, v1, v2}, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->createServerRunner(Lch/qos/logback/core/net/server/ServerListener;Ljava/util/concurrent/Executor;)Lch/qos/logback/core/net/server/ServerRunner;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iput-object v1, p0, Lch/qos/logback/classic/net/server/ServerSocketReceiver;->runner:Lch/qos/logback/core/net/server/ServerRunner;

    .line 39
    .line 40
    invoke-virtual {p0}, Lch/qos/logback/core/spi/ContextAwareBase;->getContext()Lch/qos/logback/core/Context;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v1, v2}, Lch/qos/logback/core/spi/ContextAware;->setContext(Lch/qos/logback/core/Context;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    return v0

    .line 49
    :catch_0
    move-exception v1

    .line 50
    new-instance v2, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v3, "server startup error: "

    .line 56
    .line 57
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {p0, v2, v1}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    invoke-static {v0}, Lch/qos/logback/core/util/CloseUtil;->closeQuietly(Ljava/net/ServerSocket;)V

    .line 71
    .line 72
    .line 73
    const/4 v0, 0x0

    .line 74
    return v0
.end method
