.class public Lch/qos/logback/core/net/SocketConnectorBase;
.super Ljava/lang/Object;

# interfaces
.implements Lch/qos/logback/core/net/SocketConnector;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lch/qos/logback/core/net/SocketConnectorBase$FixedDelay;,
        Lch/qos/logback/core/net/SocketConnectorBase$ConsoleExceptionHandler;,
        Lch/qos/logback/core/net/SocketConnectorBase$DelayStrategy;
    }
.end annotation


# instance fields
.field private final address:Ljava/net/InetAddress;

.field private final connectCondition:Ljava/util/concurrent/locks/Condition;

.field private delayStrategy:Lch/qos/logback/core/net/SocketConnectorBase$DelayStrategy;

.field private exceptionHandler:Lch/qos/logback/core/net/SocketConnector$ExceptionHandler;

.field private final lock:Ljava/util/concurrent/locks/Lock;

.field private final port:I

.field private socket:Ljava/net/Socket;

.field private socketFactory:Ljavax/net/SocketFactory;


# direct methods
.method public constructor <init>(Ljava/net/InetAddress;III)V
    .locals 1

    .line 1
    new-instance v0, Lch/qos/logback/core/net/SocketConnectorBase$FixedDelay;

    invoke-direct {v0, p3, p4}, Lch/qos/logback/core/net/SocketConnectorBase$FixedDelay;-><init>(II)V

    invoke-direct {p0, p1, p2, v0}, Lch/qos/logback/core/net/SocketConnectorBase;-><init>(Ljava/net/InetAddress;ILch/qos/logback/core/net/SocketConnectorBase$DelayStrategy;)V

    return-void
.end method

.method public constructor <init>(Ljava/net/InetAddress;ILch/qos/logback/core/net/SocketConnectorBase$DelayStrategy;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/locks/ReentrantLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    iput-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->lock:Ljava/util/concurrent/locks/Lock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->newCondition()Ljava/util/concurrent/locks/Condition;

    move-result-object v0

    iput-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->connectCondition:Ljava/util/concurrent/locks/Condition;

    iput-object p1, p0, Lch/qos/logback/core/net/SocketConnectorBase;->address:Ljava/net/InetAddress;

    iput p2, p0, Lch/qos/logback/core/net/SocketConnectorBase;->port:I

    iput-object p3, p0, Lch/qos/logback/core/net/SocketConnectorBase;->delayStrategy:Lch/qos/logback/core/net/SocketConnectorBase$DelayStrategy;

    return-void
.end method

.method private signalConnected()V
    .locals 2

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->lock:Ljava/util/concurrent/locks/Lock;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->connectCondition:Ljava/util/concurrent/locks/Condition;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/concurrent/locks/Condition;->signalAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->lock:Ljava/util/concurrent/locks/Lock;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    iget-object v1, p0, Lch/qos/logback/core/net/SocketConnectorBase;->lock:Ljava/util/concurrent/locks/Lock;

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 21
    .line 22
    .line 23
    throw v0
.end method


# virtual methods
.method public awaitConnection()Ljava/net/Socket;
    .locals 2

    .line 1
    const-wide v0, 0x7fffffffffffffffL

    invoke-virtual {p0, v0, v1}, Lch/qos/logback/core/net/SocketConnectorBase;->awaitConnection(J)Ljava/net/Socket;

    move-result-object v0

    return-object v0
.end method

.method public awaitConnection(J)Ljava/net/Socket;
    .locals 2

    .line 2
    iget-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->lock:Ljava/util/concurrent/locks/Lock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    const/4 v0, 0x0

    :goto_0
    :try_start_0
    iget-object v1, p0, Lch/qos/logback/core/net/SocketConnectorBase;->socket:Ljava/net/Socket;

    if-nez v1, :cond_0

    if-nez v0, :cond_0

    iget-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->connectCondition:Ljava/util/concurrent/locks/Condition;

    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-interface {v0, p1, p2, v1}, Ljava/util/concurrent/locks/Condition;->await(JLjava/util/concurrent/TimeUnit;)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    xor-int/lit8 v0, v0, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    iget-object p1, p0, Lch/qos/logback/core/net/SocketConnectorBase;->lock:Ljava/util/concurrent/locks/Lock;

    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    return-object v1

    :goto_1
    iget-object p2, p0, Lch/qos/logback/core/net/SocketConnectorBase;->lock:Ljava/util/concurrent/locks/Lock;

    invoke-interface {p2}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw p1
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lch/qos/logback/core/net/SocketConnectorBase;->call()Ljava/net/Socket;

    move-result-object v0

    return-object v0
.end method

.method public call()Ljava/net/Socket;
    .locals 1

    .line 2
    const/4 v0, 0x0

    return-object v0
.end method

.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->socket:Ljava/net/Socket;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->exceptionHandler:Lch/qos/logback/core/net/SocketConnector$ExceptionHandler;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lch/qos/logback/core/net/SocketConnectorBase$ConsoleExceptionHandler;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, Lch/qos/logback/core/net/SocketConnectorBase$ConsoleExceptionHandler;-><init>(Lch/qos/logback/core/net/SocketConnectorBase$1;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->exceptionHandler:Lch/qos/logback/core/net/SocketConnector$ExceptionHandler;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->socketFactory:Ljavax/net/SocketFactory;

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-static {}, Ljavax/net/SocketFactory;->getDefault()Ljavax/net/SocketFactory;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->socketFactory:Ljavax/net/SocketFactory;

    .line 26
    .line 27
    :cond_1
    :goto_0
    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Ljava/lang/Thread;->isInterrupted()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    iget-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->delayStrategy:Lch/qos/logback/core/net/SocketConnectorBase$DelayStrategy;

    .line 38
    .line 39
    invoke-interface {v0}, Lch/qos/logback/core/net/SocketConnectorBase$DelayStrategy;->nextDelay()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    int-to-long v0, v0

    .line 44
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1

    .line 45
    .line 46
    .line 47
    :try_start_1
    iget-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->socketFactory:Ljavax/net/SocketFactory;

    .line 48
    .line 49
    iget-object v1, p0, Lch/qos/logback/core/net/SocketConnectorBase;->address:Ljava/net/InetAddress;

    .line 50
    .line 51
    iget v2, p0, Lch/qos/logback/core/net/SocketConnectorBase;->port:I

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, Ljavax/net/SocketFactory;->createSocket(Ljava/net/InetAddress;I)Ljava/net/Socket;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, Lch/qos/logback/core/net/SocketConnectorBase;->socket:Ljava/net/Socket;

    .line 58
    .line 59
    invoke-direct {p0}, Lch/qos/logback/core/net/SocketConnectorBase;->signalConnected()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :catch_0
    move-exception v0

    .line 64
    :try_start_2
    iget-object v1, p0, Lch/qos/logback/core/net/SocketConnectorBase;->exceptionHandler:Lch/qos/logback/core/net/SocketConnector$ExceptionHandler;

    .line 65
    .line 66
    invoke-interface {v1, p0, v0}, Lch/qos/logback/core/net/SocketConnector$ExceptionHandler;->connectionFailed(Lch/qos/logback/core/net/SocketConnector;Ljava/lang/Exception;)V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_1

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catch_1
    move-exception v0

    .line 71
    iget-object v1, p0, Lch/qos/logback/core/net/SocketConnectorBase;->exceptionHandler:Lch/qos/logback/core/net/SocketConnector$ExceptionHandler;

    .line 72
    .line 73
    invoke-interface {v1, p0, v0}, Lch/qos/logback/core/net/SocketConnector$ExceptionHandler;->connectionFailed(Lch/qos/logback/core/net/SocketConnector;Ljava/lang/Exception;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    :goto_1
    return-void

    .line 77
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    const-string v1, "connector cannot be reused"

    .line 80
    .line 81
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw v0
.end method

.method public setExceptionHandler(Lch/qos/logback/core/net/SocketConnector$ExceptionHandler;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/net/SocketConnectorBase;->exceptionHandler:Lch/qos/logback/core/net/SocketConnector$ExceptionHandler;

    .line 2
    .line 3
    return-void
.end method

.method public setSocketFactory(Ljavax/net/SocketFactory;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/net/SocketConnectorBase;->socketFactory:Ljavax/net/SocketFactory;

    .line 2
    .line 3
    return-void
.end method
