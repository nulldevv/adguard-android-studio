.class public Lch/qos/logback/classic/net/SocketNode;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field closed:Z

.field context:Lch/qos/logback/classic/LoggerContext;

.field hardenedLoggingEventInputStream:Lch/qos/logback/classic/net/server/HardenedLoggingEventInputStream;

.field logger:Lch/qos/logback/classic/Logger;

.field remoteSocketAddress:Ljava/net/SocketAddress;

.field socket:Ljava/net/Socket;

.field socketServer:Lch/qos/logback/classic/net/SimpleSocketServer;


# direct methods
.method public constructor <init>(Lch/qos/logback/classic/net/SimpleSocketServer;Ljava/net/Socket;Lch/qos/logback/classic/LoggerContext;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lch/qos/logback/classic/net/SocketNode;->closed:Z

    .line 6
    .line 7
    iput-object p1, p0, Lch/qos/logback/classic/net/SocketNode;->socketServer:Lch/qos/logback/classic/net/SimpleSocketServer;

    .line 8
    .line 9
    iput-object p2, p0, Lch/qos/logback/classic/net/SocketNode;->socket:Ljava/net/Socket;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/net/Socket;->getRemoteSocketAddress()Ljava/net/SocketAddress;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lch/qos/logback/classic/net/SocketNode;->remoteSocketAddress:Ljava/net/SocketAddress;

    .line 16
    .line 17
    iput-object p3, p0, Lch/qos/logback/classic/net/SocketNode;->context:Lch/qos/logback/classic/LoggerContext;

    .line 18
    .line 19
    const-class p1, Lch/qos/logback/classic/net/SocketNode;

    .line 20
    .line 21
    invoke-virtual {p3, p1}, Lch/qos/logback/classic/LoggerContext;->getLogger(Ljava/lang/Class;)Lch/qos/logback/classic/Logger;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lch/qos/logback/classic/net/SocketNode;->logger:Lch/qos/logback/classic/Logger;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public close()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lch/qos/logback/classic/net/SocketNode;->closed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lch/qos/logback/classic/net/SocketNode;->closed:Z

    .line 8
    .line 9
    iget-object v0, p0, Lch/qos/logback/classic/net/SocketNode;->hardenedLoggingEventInputStream:Lch/qos/logback/classic/net/server/HardenedLoggingEventInputStream;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    :try_start_0
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    :goto_0
    iput-object v1, p0, Lch/qos/logback/classic/net/SocketNode;->hardenedLoggingEventInputStream:Lch/qos/logback/classic/net/server/HardenedLoggingEventInputStream;

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :catch_0
    move-exception v0

    .line 23
    :try_start_1
    iget-object v2, p0, Lch/qos/logback/classic/net/SocketNode;->logger:Lch/qos/logback/classic/Logger;

    .line 24
    .line 25
    const-string v3, "Could not close connection."

    .line 26
    .line 27
    invoke-virtual {v2, v3, v0}, Lch/qos/logback/classic/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iput-object v1, p0, Lch/qos/logback/classic/net/SocketNode;->hardenedLoggingEventInputStream:Lch/qos/logback/classic/net/server/HardenedLoggingEventInputStream;

    .line 32
    .line 33
    throw v0

    .line 34
    :cond_1
    :goto_2
    return-void
.end method

.method public run()V
    .locals 4

    .line 1
    :try_start_0
    new-instance v0, Lch/qos/logback/classic/net/server/HardenedLoggingEventInputStream;

    .line 2
    .line 3
    new-instance v1, Ljava/io/BufferedInputStream;

    .line 4
    .line 5
    iget-object v2, p0, Lch/qos/logback/classic/net/SocketNode;->socket:Ljava/net/Socket;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v1, v2}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, v1}, Lch/qos/logback/classic/net/server/HardenedLoggingEventInputStream;-><init>(Ljava/io/InputStream;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lch/qos/logback/classic/net/SocketNode;->hardenedLoggingEventInputStream:Lch/qos/logback/classic/net/server/HardenedLoggingEventInputStream;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception v0

    .line 21
    iget-object v1, p0, Lch/qos/logback/classic/net/SocketNode;->logger:Lch/qos/logback/classic/Logger;

    .line 22
    .line 23
    new-instance v2, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v3, "Could not open ObjectInputStream to "

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget-object v3, p0, Lch/qos/logback/classic/net/SocketNode;->socket:Ljava/net/Socket;

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2, v0}, Lch/qos/logback/classic/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    const/4 v0, 0x1

    .line 46
    iput-boolean v0, p0, Lch/qos/logback/classic/net/SocketNode;->closed:Z

    .line 47
    .line 48
    :cond_0
    :goto_0
    :try_start_1
    iget-boolean v0, p0, Lch/qos/logback/classic/net/SocketNode;->closed:Z

    .line 49
    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    iget-object v0, p0, Lch/qos/logback/classic/net/SocketNode;->hardenedLoggingEventInputStream:Lch/qos/logback/classic/net/server/HardenedLoggingEventInputStream;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Lch/qos/logback/classic/spi/ILoggingEvent;

    .line 59
    .line 60
    iget-object v1, p0, Lch/qos/logback/classic/net/SocketNode;->context:Lch/qos/logback/classic/LoggerContext;

    .line 61
    .line 62
    invoke-interface {v0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getLoggerName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v1, v2}, Lch/qos/logback/classic/LoggerContext;->getLogger(Ljava/lang/String;)Lch/qos/logback/classic/Logger;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-interface {v0}, Lch/qos/logback/classic/spi/ILoggingEvent;->getLevel()Lch/qos/logback/classic/Level;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v1, v2}, Lch/qos/logback/classic/Logger;->isEnabledFor(Lch/qos/logback/classic/Level;)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_0

    .line 79
    .line 80
    invoke-virtual {v1, v0}, Lch/qos/logback/classic/Logger;->callAppenders(Lch/qos/logback/classic/spi/ILoggingEvent;)V
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Ljava/net/SocketException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :catch_1
    move-exception v0

    .line 85
    goto :goto_1

    .line 86
    :catch_2
    move-exception v0

    .line 87
    goto :goto_2

    .line 88
    :goto_1
    iget-object v1, p0, Lch/qos/logback/classic/net/SocketNode;->logger:Lch/qos/logback/classic/Logger;

    .line 89
    .line 90
    const-string v2, "Unexpected exception. Closing connection."

    .line 91
    .line 92
    invoke-virtual {v1, v2, v0}, Lch/qos/logback/classic/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    goto :goto_4

    .line 96
    :goto_2
    iget-object v1, p0, Lch/qos/logback/classic/net/SocketNode;->logger:Lch/qos/logback/classic/Logger;

    .line 97
    .line 98
    new-instance v2, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    const-string v3, "Caught java.io.IOException: "

    .line 104
    .line 105
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v1, v0}, Lch/qos/logback/classic/Logger;->info(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    iget-object v0, p0, Lch/qos/logback/classic/net/SocketNode;->logger:Lch/qos/logback/classic/Logger;

    .line 119
    .line 120
    const-string v1, "Closing connection."

    .line 121
    .line 122
    :goto_3
    invoke-virtual {v0, v1}, Lch/qos/logback/classic/Logger;->info(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    goto :goto_4

    .line 126
    :catch_3
    iget-object v0, p0, Lch/qos/logback/classic/net/SocketNode;->logger:Lch/qos/logback/classic/Logger;

    .line 127
    .line 128
    const-string v1, "Caught java.net.SocketException closing connection."

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :catch_4
    iget-object v0, p0, Lch/qos/logback/classic/net/SocketNode;->logger:Lch/qos/logback/classic/Logger;

    .line 132
    .line 133
    const-string v1, "Caught java.io.EOFException closing connection."

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_1
    :goto_4
    iget-object v0, p0, Lch/qos/logback/classic/net/SocketNode;->socketServer:Lch/qos/logback/classic/net/SimpleSocketServer;

    .line 137
    .line 138
    invoke-virtual {v0, p0}, Lch/qos/logback/classic/net/SimpleSocketServer;->socketNodeClosing(Lch/qos/logback/classic/net/SocketNode;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0}, Lch/qos/logback/classic/net/SocketNode;->close()V

    .line 142
    .line 143
    .line 144
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lch/qos/logback/classic/net/SocketNode;->remoteSocketAddress:Ljava/net/SocketAddress;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method
