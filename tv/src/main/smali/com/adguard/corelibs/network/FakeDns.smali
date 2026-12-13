.class public Lcom/adguard/corelibs/network/FakeDns;
.super Ljava/lang/Object;
.source "FakeDns.java"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field private nativePtr:J

.field private final nativePtrLock:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 3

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
    iput-object v0, p0, Lcom/adguard/corelibs/network/FakeDns;->nativePtrLock:Ljava/lang/Object;

    .line 10
    .line 11
    monitor-enter v0

    .line 12
    :try_start_0
    invoke-direct {p0, p1}, Lcom/adguard/corelibs/network/FakeDns;->init(I)J

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    iput-wide v1, p0, Lcom/adguard/corelibs/network/FakeDns;->nativePtr:J

    .line 17
    .line 18
    monitor-exit v0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw p1
.end method

.method private native deinit(J)V
.end method

.method private native getListenPort(J)I
.end method

.method private native init(I)J
.end method

.method private native resolveDomain(JLjava/lang/String;)J
.end method

.method private native reverseResolve(JJ)Ljava/lang/String;
.end method


# virtual methods
.method public close()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/network/FakeDns;->nativePtrLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/network/FakeDns;->nativePtr:J

    .line 5
    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long v5, v1, v3

    .line 9
    .line 10
    if-eqz v5, :cond_0

    .line 11
    .line 12
    invoke-direct {p0, v1, v2}, Lcom/adguard/corelibs/network/FakeDns;->deinit(J)V

    .line 13
    .line 14
    .line 15
    iput-wide v3, p0, Lcom/adguard/corelibs/network/FakeDns;->nativePtr:J

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw v1
.end method

.method public getListenPort()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/network/FakeDns;->nativePtrLock:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/network/FakeDns;->nativePtr:J

    invoke-direct {p0, v1, v2}, Lcom/adguard/corelibs/network/FakeDns;->getListenPort(J)I

    move-result v1

    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public getNativePtr()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/corelibs/network/FakeDns;->nativePtr:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public resolveDomain(Ljava/lang/String;)J
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/network/FakeDns;->nativePtrLock:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/network/FakeDns;->nativePtr:J

    invoke-direct {p0, v1, v2, p1}, Lcom/adguard/corelibs/network/FakeDns;->resolveDomain(JLjava/lang/String;)J

    move-result-wide v1

    monitor-exit v0

    return-wide v1

    :catchall_0
    move-exception p1

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public reverseResolve(J)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/corelibs/network/FakeDns;->nativePtrLock:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-wide v1, p0, Lcom/adguard/corelibs/network/FakeDns;->nativePtr:J

    invoke-direct {p0, v1, v2, p1, p2}, Lcom/adguard/corelibs/network/FakeDns;->reverseResolve(JJ)Ljava/lang/String;

    move-result-object p1

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
