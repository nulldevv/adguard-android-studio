.class public abstract Lcom/adguard/corelibs/proxy/ProxyServer;
.super Ljava/lang/Object;
.source "ProxyServer.java"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;,
        Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;
    }
.end annotation


# static fields
.field private static final LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

.field private static final NESTED_CONNECTION_FD:I = -0x80000000

.field private static final isActive:Ljava/util/concurrent/atomic/AtomicBoolean;


# instance fields
.field private final androidContext:Landroid/content/Context;

.field private final callbacks:Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

.field private listenAddress:Ljava/net/InetSocketAddress;

.field private nativePtr:J

.field private final nativePtrLock:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/adguard/corelibs/proxy/ProxyServer;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/corelibs/logger/NativeLogger;->getFacade(Ljava/lang/Class;)Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/adguard/corelibs/proxy/ProxyServer;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 8
    .line 9
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lcom/adguard/corelibs/proxy/ProxyServer;->isActive:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ILcom/adguard/corelibs/proxy/ProxyServerConfig;Lcom/adguard/corelibs/proxy/ProxyServerListener;Ljava/util/concurrent/ExecutorService;)V
    .locals 4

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
    iput-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtrLock:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-static {}, Lcom/adguard/corelibs/proxy/ProxyUtils;->getCertificates()[[B

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    sget-object v1, Lcom/adguard/corelibs/proxy/ProxyServer;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    new-array v2, v2, [Ljava/lang/Object;

    .line 21
    .line 22
    const-string v3, "Failed to read CA store"

    .line 23
    .line 24
    invoke-interface {v1, v3, v2}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->error(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->androidContext:Landroid/content/Context;

    .line 28
    .line 29
    new-instance p1, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

    .line 30
    .line 31
    invoke-direct {p1, p5, p4}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;-><init>(Ljava/util/concurrent/ExecutorService;Lcom/adguard/corelibs/proxy/ProxyServerListener;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->callbacks:Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

    .line 35
    .line 36
    invoke-direct {p0, p2, p3, v0}, Lcom/adguard/corelibs/proxy/ProxyServer;->init(ILcom/adguard/corelibs/proxy/ProxyServerConfig;[[B)J

    .line 37
    .line 38
    .line 39
    move-result-wide p1

    .line 40
    iput-wide p1, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtr:J

    .line 41
    .line 42
    const-wide/16 p3, 0x0

    .line 43
    .line 44
    cmp-long p1, p1, p3

    .line 45
    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    new-instance p1, Ljava/io/IOException;

    .line 50
    .line 51
    const-string p2, "Failed to create server instance"

    .line 52
    .line 53
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public static synthetic access$200()Lcom/adguard/corelibs/logger/NativeLogger$Facade;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/ProxyServer;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 2
    .line 3
    return-object v0
.end method

.method private native close(J)V
.end method

.method private static native completeOnNewConnectionWithInfo(JZI[BI[BIILjava/lang/String;IZ)V
.end method

.method public static synthetic f(Lcom/adguard/corelibs/proxy/ProxyServer;JI[BII)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/adguard/corelibs/proxy/ProxyServer;->lambda$onNewConnection0$0(JI[BII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private native getRuntimeProperties(J)[I
.end method

.method private native handleDnsMessage(JJS[B)V
.end method

.method private init(ILcom/adguard/corelibs/proxy/ProxyServerConfig;[[B)J
    .locals 1

    .line 1
    invoke-virtual {p2}, Lcom/adguard/corelibs/proxy/ProxyServerConfig;->getFilteringConfig()Lcom/adguard/corelibs/proxy/FilteringConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/FilteringConfig;->getFiltersJNI()[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, p1, p2, v0, p3}, Lcom/adguard/corelibs/proxy/ProxyServer;->init0(ILcom/adguard/corelibs/proxy/ProxyServerConfig;[Ljava/lang/Object;[[B)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    return-wide p1
.end method

.method private native init0(ILcom/adguard/corelibs/proxy/ProxyServerConfig;[Ljava/lang/Object;[[B)J
.end method

.method private synthetic lambda$onNewConnection0$0(JI[BII)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/adguard/corelibs/proxy/ProxyServer;->onNewConnection(JI[BII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private onNewConnection(JI[BII)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    :try_start_0
    invoke-static/range {p6 .. p6}, Lcom/adguard/corelibs/network/Protocol;->getByCode(I)Lcom/adguard/corelibs/network/Protocol;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v10, Ljava/net/InetSocketAddress;

    .line 10
    .line 11
    invoke-static/range {p4 .. p4}, Ljava/net/InetAddress;->getByAddress([B)Ljava/net/InetAddress;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    move/from16 v5, p5

    .line 16
    .line 17
    invoke-direct {v10, v4, v5}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 18
    .line 19
    .line 20
    const/4 v11, 0x0

    .line 21
    if-gez p3, :cond_0

    .line 22
    .line 23
    new-instance v4, Ljava/net/InetSocketAddress;

    .line 24
    .line 25
    invoke-direct {v4, v11}, Ljava/net/InetSocketAddress;-><init>(I)V

    .line 26
    .line 27
    .line 28
    :goto_0
    move-object v7, v4

    .line 29
    goto :goto_1

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    goto/16 :goto_6

    .line 32
    .line 33
    :cond_0
    invoke-static/range {p3 .. p3}, Lcom/adguard/corelibs/proxy/ProxyUtils;->getSocketLocalAddress(I)Ljava/net/InetSocketAddress;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    goto :goto_0

    .line 38
    :goto_1
    iget-object v4, v1, Lcom/adguard/corelibs/proxy/ProxyServer;->callbacks:Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

    .line 39
    .line 40
    invoke-static {v4}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->access$100(Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;)Lcom/adguard/corelibs/proxy/ProxyServerListener;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    move-object v5, v0

    .line 45
    move-object v6, v10

    .line 46
    move-wide/from16 v8, p1

    .line 47
    .line 48
    invoke-interface/range {v4 .. v9}, Lcom/adguard/corelibs/proxy/ProxyServerListener;->onNewConnection(Lcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;J)Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v4}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getDstAddress()Ljava/net/InetSocketAddress;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    if-eqz v5, :cond_1

    .line 57
    .line 58
    invoke-virtual {v4}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getDstAddress()Ljava/net/InetSocketAddress;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-virtual {v5}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-virtual {v5}, Ljava/net/InetAddress;->getAddress()[B

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-virtual {v4}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getDstAddress()Ljava/net/InetSocketAddress;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    invoke-virtual {v6}, Ljava/net/InetSocketAddress;->getPort()I

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    new-instance v6, Ljava/net/InetSocketAddress;

    .line 79
    .line 80
    invoke-static {v5}, Ljava/net/InetAddress;->getByAddress([B)Ljava/net/InetAddress;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    invoke-direct {v6, v7, v11}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 85
    .line 86
    .line 87
    sget-object v7, Lcom/adguard/corelibs/proxy/ProxyServer;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 88
    .line 89
    const-string v8, "New {} proxy connection {}<->{}"

    .line 90
    .line 91
    filled-new-array {v0, v10, v6}, [Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-interface {v7, v8, v0}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->debug(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    move-object/from16 v18, v5

    .line 99
    .line 100
    :goto_2
    move/from16 v19, v11

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_1
    sget-object v5, Lcom/adguard/corelibs/network/Protocol;->TCP:Lcom/adguard/corelibs/network/Protocol;

    .line 104
    .line 105
    if-ne v0, v5, :cond_3

    .line 106
    .line 107
    sget-object v0, Lcom/adguard/corelibs/proxy/ProxyServer;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 108
    .line 109
    const-string v5, "New proxy connection from {} (HTTP proxy mode)"

    .line 110
    .line 111
    filled-new-array {v10}, [Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    invoke-interface {v0, v5, v6}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->debug(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    const/4 v0, 0x0

    .line 119
    move-object/from16 v18, v0

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :goto_3
    iget-object v5, v1, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtrLock:Ljava/lang/Object;

    .line 123
    .line 124
    monitor-enter v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 125
    :try_start_1
    iget-wide v12, v1, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtr:J

    .line 126
    .line 127
    cmp-long v0, v12, v2

    .line 128
    .line 129
    if-eqz v0, :cond_2

    .line 130
    .line 131
    invoke-virtual {v4}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getSrcAddress()Ljava/net/InetSocketAddress;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v0}, Ljava/net/InetAddress;->getAddress()[B

    .line 140
    .line 141
    .line 142
    move-result-object v16

    .line 143
    invoke-virtual {v4}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getSrcAddress()Ljava/net/InetSocketAddress;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getPort()I

    .line 148
    .line 149
    .line 150
    move-result v17

    .line 151
    invoke-virtual {v4}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 152
    .line 153
    .line 154
    move-result v20

    .line 155
    invoke-virtual {v4}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getAppName()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v21

    .line 159
    invoke-virtual {v4}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getFilterAction()Lcom/adguard/corelibs/proxy/FilterAction;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/FilterAction;->getCode()I

    .line 164
    .line 165
    .line 166
    move-result v22

    .line 167
    invoke-virtual {v4}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->isForceDirectConnection()Z

    .line 168
    .line 169
    .line 170
    move-result v23

    .line 171
    const/4 v14, 0x1

    .line 172
    move/from16 v15, p3

    .line 173
    .line 174
    invoke-static/range {v12 .. v23}, Lcom/adguard/corelibs/proxy/ProxyServer;->completeOnNewConnectionWithInfo(JZI[BI[BIILjava/lang/String;IZ)V

    .line 175
    .line 176
    .line 177
    goto :goto_4

    .line 178
    :catchall_1
    move-exception v0

    .line 179
    goto :goto_5

    .line 180
    :cond_2
    :goto_4
    monitor-exit v5

    .line 181
    goto :goto_8

    .line 182
    :goto_5
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 183
    :try_start_2
    throw v0

    .line 184
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 185
    .line 186
    const-string v4, "Original destination is unknown"

    .line 187
    .line 188
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 192
    :goto_6
    sget-object v4, Lcom/adguard/corelibs/proxy/ProxyServer;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 193
    .line 194
    const-string v5, "Failed to get remote host: "

    .line 195
    .line 196
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-interface {v4, v5, v0}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->error(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    iget-object v4, v1, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtrLock:Ljava/lang/Object;

    .line 204
    .line 205
    monitor-enter v4

    .line 206
    :try_start_3
    iget-wide v12, v1, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtr:J

    .line 207
    .line 208
    cmp-long v0, v12, v2

    .line 209
    .line 210
    if-eqz v0, :cond_4

    .line 211
    .line 212
    const/16 v22, 0x0

    .line 213
    .line 214
    const/16 v23, 0x0

    .line 215
    .line 216
    const/4 v14, 0x0

    .line 217
    const/16 v16, 0x0

    .line 218
    .line 219
    const/16 v17, 0x0

    .line 220
    .line 221
    const/16 v18, 0x0

    .line 222
    .line 223
    const/16 v19, 0x0

    .line 224
    .line 225
    const/16 v20, 0x0

    .line 226
    .line 227
    const/16 v21, 0x0

    .line 228
    .line 229
    move/from16 v15, p3

    .line 230
    .line 231
    invoke-static/range {v12 .. v23}, Lcom/adguard/corelibs/proxy/ProxyServer;->completeOnNewConnectionWithInfo(JZI[BI[BIILjava/lang/String;IZ)V

    .line 232
    .line 233
    .line 234
    goto :goto_7

    .line 235
    :catchall_2
    move-exception v0

    .line 236
    goto :goto_9

    .line 237
    :cond_4
    :goto_7
    monitor-exit v4

    .line 238
    :goto_8
    return-void

    .line 239
    :goto_9
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 240
    throw v0
.end method

.method private onNewConnection0(JI[BII)V
    .locals 11

    .line 1
    move-object v8, p0

    .line 2
    iget-object v9, v8, Lcom/adguard/corelibs/proxy/ProxyServer;->callbacks:Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;

    .line 3
    .line 4
    new-instance v10, Lcom/adguard/corelibs/proxy/a;

    .line 5
    .line 6
    move-object v0, v10

    .line 7
    move-object v1, p0

    .line 8
    move-wide v2, p1

    .line 9
    move v4, p3

    .line 10
    move-object v5, p4

    .line 11
    move/from16 v6, p5

    .line 12
    .line 13
    move/from16 v7, p6

    .line 14
    .line 15
    invoke-direct/range {v0 .. v7}, Lcom/adguard/corelibs/proxy/a;-><init>(Lcom/adguard/corelibs/proxy/ProxyServer;JI[BII)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v9, v10}, Lcom/adguard/corelibs/proxy/ProxyServer$Callbacks;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private static native openProxyFilter0(J)J
.end method

.method private native prepareForReconfig(J)V
.end method

.method private native reconfigFiltering(JLcom/adguard/corelibs/proxy/FilteringConfig;[Ljava/lang/Object;[[B)V
.end method

.method private native start(J)I
.end method


# virtual methods
.method public close()V
    .locals 5

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/ProxyServer;->isActive:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 2
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtrLock:Ljava/lang/Object;

    monitor-enter v0

    .line 3
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtr:J

    const-wide/16 v3, 0x0

    .line 4
    iput-wide v3, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtr:J

    .line 5
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    cmp-long v0, v1, v3

    if-eqz v0, :cond_0

    .line 6
    invoke-direct {p0, v1, v2}, Lcom/adguard/corelibs/proxy/ProxyServer;->close(J)V

    :cond_0
    return-void

    :catchall_0
    move-exception v1

    .line 7
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public getAndroidContext()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->androidContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRuntimeProperties()Lcom/adguard/corelibs/proxy/ProxyServerProperties;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtrLock:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtr:J

    const-wide/16 v3, 0x0

    cmp-long v3, v1, v3

    if-eqz v3, :cond_0

    .line 3
    invoke-direct {p0, v1, v2}, Lcom/adguard/corelibs/proxy/ProxyServer;->getRuntimeProperties(J)[I

    move-result-object v1

    .line 4
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    new-instance v0, Lcom/adguard/corelibs/proxy/ProxyServerProperties;

    const/4 v2, 0x0

    aget v2, v1, v2

    const/4 v3, 0x1

    aget v1, v1, v3

    invoke-direct {v0, v2, v1}, Lcom/adguard/corelibs/proxy/ProxyServerProperties;-><init>(II)V

    return-object v0

    :catchall_0
    move-exception v1

    goto :goto_0

    .line 6
    :cond_0
    :try_start_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Failed to get runtime properties: proxy server is not running"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 7
    :goto_0
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public handleDnsMessage(JS[B)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtrLock:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-wide v2, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtr:J

    const-wide/16 v4, 0x0

    cmp-long v1, v2, v4

    if-eqz v1, :cond_0

    move-object v1, p0

    move-wide v4, p1

    move v6, p3

    move-object v7, p4

    .line 3
    invoke-direct/range {v1 .. v7}, Lcom/adguard/corelibs/proxy/ProxyServer;->handleDnsMessage(JJS[B)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 4
    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public initServerFd(II)Z
    .locals 2

    .line 1
    :try_start_0
    invoke-static {p1}, Landroid/os/ParcelFileDescriptor;->fromFd(I)Landroid/os/ParcelFileDescriptor;

    .line 2
    .line 3
    .line 4
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/system/ErrnoException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    :try_start_1
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0}, Lcom/adguard/corelibs/proxy/ProxyServer;->prepareServerFd(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    if-gez p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->listenAddress:Ljava/net/InetSocketAddress;

    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getPort()I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p2

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->listenAddress:Ljava/net/InetSocketAddress;

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-static {v0, v1, p2}, Landroid/system/Os;->bind(Ljava/io/FileDescriptor;Ljava/net/InetAddress;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    .line 39
    :try_start_2
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Landroid/system/ErrnoException; {:try_start_2 .. :try_end_2} :catch_0

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    return p1

    .line 44
    :catch_0
    move-exception p1

    .line 45
    goto :goto_3

    .line 46
    :catch_1
    move-exception p1

    .line 47
    goto :goto_3

    .line 48
    :cond_1
    :try_start_3
    new-instance p2, Ljava/io/IOException;

    .line 49
    .line 50
    const-string v0, "Error preparing server fd"

    .line 51
    .line 52
    invoke-direct {p2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 56
    :goto_1
    if-eqz p1, :cond_2

    .line 57
    .line 58
    :try_start_4
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :catchall_1
    move-exception p1

    .line 63
    :try_start_5
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    :goto_2
    throw p2
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Landroid/system/ErrnoException; {:try_start_5 .. :try_end_5} :catch_0

    .line 67
    :goto_3
    sget-object p2, Lcom/adguard/corelibs/proxy/ProxyServer;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    .line 68
    .line 69
    const-string v0, "Error configuring server fd"

    .line 70
    .line 71
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-interface {p2, v0, p1}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->error(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    const/4 p1, 0x0

    .line 79
    return p1
.end method

.method public openProxyFilter()Lcom/adguard/corelibs/proxy/ProxyFilter;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtrLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 5
    .line 6
    iget-wide v2, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtr:J

    .line 7
    .line 8
    invoke-static {v2, v3}, Lcom/adguard/corelibs/proxy/ProxyServer;->openProxyFilter0(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    invoke-direct {v1, v2, v3}, Lcom/adguard/corelibs/proxy/ProxyFilter;-><init>(J)V

    .line 13
    .line 14
    .line 15
    monitor-exit v0

    .line 16
    return-object v1

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v1
.end method

.method public prepareForReconfig()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtrLock:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtr:J

    const-wide/16 v3, 0x0

    cmp-long v3, v1, v3

    if-eqz v3, :cond_0

    .line 3
    invoke-direct {p0, v1, v2}, Lcom/adguard/corelibs/proxy/ProxyServer;->prepareForReconfig(J)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    .line 4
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

.method public abstract prepareServerFd(I)Z
.end method

.method public abstract protectSocket(I)Z
.end method

.method public reconfigFiltering(Lcom/adguard/corelibs/proxy/FilteringConfig;)V
    .locals 9

    .line 1
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/FilteringConfig;->getFiltersJNI()[Ljava/lang/Object;

    move-result-object v4

    .line 2
    invoke-static {}, Lcom/adguard/corelibs/proxy/ProxyUtils;->getCertificates()[[B

    move-result-object v5

    if-nez v5, :cond_0

    .line 3
    sget-object v0, Lcom/adguard/corelibs/proxy/ProxyServer;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    const-string v1, "Failed to read CA store"

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {v0, v1, v2}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->error(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 4
    :cond_0
    iget-object v6, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtrLock:Ljava/lang/Object;

    monitor-enter v6

    .line 5
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtr:J

    const-wide/16 v7, 0x0

    cmp-long v0, v1, v7

    if-eqz v0, :cond_1

    move-object v0, p0

    move-object v3, p1

    .line 6
    invoke-direct/range {v0 .. v5}, Lcom/adguard/corelibs/proxy/ProxyServer;->reconfigFiltering(JLcom/adguard/corelibs/proxy/FilteringConfig;[Ljava/lang/Object;[[B)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 7
    :cond_1
    :goto_0
    monitor-exit v6

    return-void

    :goto_1
    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public start([BI)Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;
    .locals 4

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/ProxyServer;->isActive:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 2
    sget-object p1, Lcom/adguard/corelibs/proxy/ProxyServer;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    const-string p2, "Already started"

    new-array v0, v1, [Ljava/lang/Object;

    invoke-interface {p1, p2, v0}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->error(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 3
    sget-object p1, Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;->ERROR:Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;

    return-object p1

    .line 4
    :cond_0
    :try_start_0
    new-instance v0, Ljava/net/InetSocketAddress;

    invoke-static {p1}, Ljava/net/InetAddress;->getByAddress([B)Ljava/net/InetAddress;

    move-result-object p1

    invoke-direct {v0, p1, p2}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    iput-object v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->listenAddress:Ljava/net/InetSocketAddress;
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    sget-object p1, Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;->ERROR:Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;

    invoke-static {p1}, Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;->access$000(Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;)I

    move-result p1

    .line 6
    iget-object p2, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtrLock:Ljava/lang/Object;

    monitor-enter p2

    .line 7
    :try_start_1
    iget-wide v0, p0, Lcom/adguard/corelibs/proxy/ProxyServer;->nativePtr:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    if-eqz v2, :cond_1

    .line 8
    invoke-direct {p0, v0, v1}, Lcom/adguard/corelibs/proxy/ProxyServer;->start(J)I

    move-result p1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 9
    :cond_1
    :goto_0
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    invoke-static {p1}, Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;->getByCode(I)Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;

    move-result-object p1

    return-object p1

    .line 11
    :goto_1
    :try_start_2
    monitor-exit p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    :catch_0
    move-exception p1

    .line 12
    sget-object p2, Lcom/adguard/corelibs/proxy/ProxyServer;->LOG:Lcom/adguard/corelibs/logger/NativeLogger$Facade;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Invalid listen address: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-array v0, v1, [Ljava/lang/Object;

    invoke-interface {p2, p1, v0}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->error(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 13
    sget-object p1, Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;->ERROR:Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;

    return-object p1
.end method
