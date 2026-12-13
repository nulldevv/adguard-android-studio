.class public Lcom/adguard/filter/NativeNetworkFilterImpl;
.super Ljava/lang/Object;
.source "NativeNetworkFilterImpl.java"

# interfaces
.implements Lcom/adguard/filter/NativeNetworkFilter;


# instance fields
.field private nativePtr:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-direct {p0}, Lcom/adguard/filter/NativeNetworkFilterImpl;->createNativeNetworkFilter()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/adguard/filter/NativeNetworkFilterImpl;->nativePtr:J

    return-void
.end method

.method private constructor <init>(J)V
    .locals 2

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-eqz v0, :cond_0

    .line 4
    iput-wide p1, p0, Lcom/adguard/filter/NativeNetworkFilterImpl;->nativePtr:J

    return-void

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "nativePtr"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private native addRule(JLjava/lang/String;I)Z
.end method

.method private checkOpen()V
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/adguard/filter/NativeNetworkFilterImpl;->nativePtr:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string v1, "Network filter is already closed"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method private native clearRules(J)V
.end method

.method private native createNativeNetworkFilter()J
.end method

.method private static native free(J)V
.end method

.method private native match(JLjava/lang/String;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;
.end method

.method private native removeRule(JLjava/lang/String;)V
.end method


# virtual methods
.method public declared-synchronized addRule(Ljava/lang/String;)Z
    .locals 3

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/adguard/filter/NativeNetworkFilterImpl;->checkOpen()V

    if-eqz p1, :cond_0

    .line 2
    iget-wide v0, p0, Lcom/adguard/filter/NativeNetworkFilterImpl;->nativePtr:J

    const/4 v2, 0x0

    invoke-direct {p0, v0, v1, p1, v2}, Lcom/adguard/filter/NativeNetworkFilterImpl;->addRule(JLjava/lang/String;I)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 3
    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "ruleText"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 4
    :goto_0
    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized addRule(Ljava/lang/String;I)Z
    .locals 2

    monitor-enter p0

    .line 5
    :try_start_0
    invoke-direct {p0}, Lcom/adguard/filter/NativeNetworkFilterImpl;->checkOpen()V

    if-eqz p1, :cond_0

    .line 6
    iget-wide v0, p0, Lcom/adguard/filter/NativeNetworkFilterImpl;->nativePtr:J

    invoke-direct {p0, v0, v1, p1, p2}, Lcom/adguard/filter/NativeNetworkFilterImpl;->addRule(JLjava/lang/String;I)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 7
    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "ruleText"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    :goto_0
    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized clear()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lcom/adguard/filter/NativeNetworkFilterImpl;->checkOpen()V

    .line 3
    .line 4
    .line 5
    iget-wide v0, p0, Lcom/adguard/filter/NativeNetworkFilterImpl;->nativePtr:J

    .line 6
    .line 7
    invoke-direct {p0, v0, v1}, Lcom/adguard/filter/NativeNetworkFilterImpl;->clearRules(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    monitor-exit p0

    .line 14
    throw v0
.end method

.method public declared-synchronized close()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lcom/adguard/filter/NativeNetworkFilterImpl;->nativePtr:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lcom/adguard/filter/NativeNetworkFilterImpl;->nativePtr:J

    .line 7
    .line 8
    invoke-static {v0, v1}, Lcom/adguard/filter/NativeNetworkFilterImpl;->free(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    monitor-exit p0

    .line 15
    throw v0
.end method

.method public declared-synchronized match(Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;
    .locals 2

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/adguard/filter/NativeNetworkFilterImpl;->checkOpen()V

    if-eqz p1, :cond_0

    .line 2
    iget-wide v0, p0, Lcom/adguard/filter/NativeNetworkFilterImpl;->nativePtr:J

    invoke-direct {p0, v0, v1, p1, p2}, Lcom/adguard/filter/NativeNetworkFilterImpl;->match(JLjava/lang/String;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 3
    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "ipAddress"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 4
    :goto_0
    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized removeRule(Ljava/lang/String;)V
    .locals 2

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/adguard/filter/NativeNetworkFilterImpl;->checkOpen()V

    if-eqz p1, :cond_0

    .line 2
    iget-wide v0, p0, Lcom/adguard/filter/NativeNetworkFilterImpl;->nativePtr:J

    invoke-direct {p0, v0, v1, p1}, Lcom/adguard/filter/NativeNetworkFilterImpl;->removeRule(JLjava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 4
    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "ruleText"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 5
    :goto_0
    monitor-exit p0

    throw p1
.end method
