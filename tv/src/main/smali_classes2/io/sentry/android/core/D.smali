.class public final Lio/sentry/android/core/D;
.super Ljava/lang/Object;
.source "AndroidTransactionProfiler.java"

# interfaces
.implements Lio/sentry/c0;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/sentry/ILogger;

.field public final c:Ljava/lang/String;

.field public final d:Z

.field public final e:I

.field public final f:Lio/sentry/Y;

.field public final g:Lio/sentry/android/core/T;

.field public h:Z

.field public i:I

.field public final j:Lio/sentry/android/core/internal/util/u;

.field public k:Lio/sentry/W0;

.field public l:Lio/sentry/android/core/B;

.field public m:J

.field public n:J

.field public o:Ljava/util/Date;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/T;Lio/sentry/android/core/internal/util/u;)V
    .locals 9

    .line 1
    invoke-virtual {p2}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    .line 2
    invoke-virtual {p2}, Lio/sentry/q2;->getProfilingTracesDirPath()Ljava/lang/String;

    move-result-object v5

    .line 3
    invoke-virtual {p2}, Lio/sentry/q2;->isProfilingEnabled()Z

    move-result v6

    .line 4
    invoke-virtual {p2}, Lio/sentry/q2;->getProfilingTracesHz()I

    move-result v7

    .line 5
    invoke-virtual {p2}, Lio/sentry/q2;->getExecutorService()Lio/sentry/Y;

    move-result-object v8

    move-object v0, p0

    move-object v1, p1

    move-object v2, p3

    move-object v3, p4

    .line 6
    invoke-direct/range {v0 .. v8}, Lio/sentry/android/core/D;-><init>(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/android/core/internal/util/u;Lio/sentry/ILogger;Ljava/lang/String;ZILio/sentry/Y;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/android/core/internal/util/u;Lio/sentry/ILogger;Ljava/lang/String;ZILio/sentry/Y;)V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lio/sentry/android/core/D;->h:Z

    .line 9
    iput v0, p0, Lio/sentry/android/core/D;->i:I

    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lio/sentry/android/core/D;->l:Lio/sentry/android/core/B;

    .line 11
    invoke-static {p1}, Lio/sentry/android/core/W;->a(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p1

    const-string v0, "The application context is required"

    .line 12
    invoke-static {p1, v0}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    iput-object p1, p0, Lio/sentry/android/core/D;->a:Landroid/content/Context;

    .line 13
    const-string p1, "ILogger is required"

    invoke-static {p4, p1}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/ILogger;

    iput-object p1, p0, Lio/sentry/android/core/D;->b:Lio/sentry/ILogger;

    .line 14
    const-string p1, "SentryFrameMetricsCollector is required"

    .line 15
    invoke-static {p3, p1}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/android/core/internal/util/u;

    iput-object p1, p0, Lio/sentry/android/core/D;->j:Lio/sentry/android/core/internal/util/u;

    .line 16
    const-string p1, "The BuildInfoProvider is required."

    .line 17
    invoke-static {p2, p1}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/android/core/T;

    iput-object p1, p0, Lio/sentry/android/core/D;->g:Lio/sentry/android/core/T;

    .line 18
    iput-object p5, p0, Lio/sentry/android/core/D;->c:Ljava/lang/String;

    .line 19
    iput-boolean p6, p0, Lio/sentry/android/core/D;->d:Z

    .line 20
    iput p7, p0, Lio/sentry/android/core/D;->e:I

    .line 21
    const-string p1, "The ISentryExecutorService is required."

    .line 22
    invoke-static {p8, p1}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/Y;

    iput-object p1, p0, Lio/sentry/android/core/D;->f:Lio/sentry/Y;

    .line 23
    invoke-static {}, Lio/sentry/j;->c()Ljava/util/Date;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/android/core/D;->o:Ljava/util/Date;

    return-void
.end method

.method public static synthetic c()Ljava/util/List;
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/android/core/D;->f()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic f()Ljava/util/List;
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/android/core/internal/util/f;->a()Lio/sentry/android/core/internal/util/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lio/sentry/android/core/internal/util/f;->c()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method


# virtual methods
.method public declared-synchronized a(Lio/sentry/b0;Ljava/util/List;Lio/sentry/q2;)Lio/sentry/V0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/sentry/b0;",
            "Ljava/util/List<",
            "Lio/sentry/S0;",
            ">;",
            "Lio/sentry/q2;",
            ")",
            "Lio/sentry/V0;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-interface {p1}, Lio/sentry/b0;->getName()Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-interface {p1}, Lio/sentry/b0;->n()Lio/sentry/protocol/r;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lio/sentry/protocol/r;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-interface {p1}, Lio/sentry/a0;->q()Lio/sentry/L2;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lio/sentry/L2;->k()Lio/sentry/protocol/r;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lio/sentry/protocol/r;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const/4 v4, 0x0

    .line 27
    move-object v0, p0

    .line 28
    move-object v5, p2

    .line 29
    move-object v6, p3

    .line 30
    invoke-virtual/range {v0 .. v6}, Lio/sentry/android/core/D;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lio/sentry/q2;)Lio/sentry/V0;

    .line 31
    .line 32
    .line 33
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    monitor-exit p0

    .line 35
    return-object p1

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    monitor-exit p0

    .line 38
    throw p1
.end method

.method public declared-synchronized b(Lio/sentry/b0;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lio/sentry/android/core/D;->i:I

    .line 3
    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lio/sentry/android/core/D;->k:Lio/sentry/W0;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Lio/sentry/W0;

    .line 11
    .line 12
    iget-wide v1, p0, Lio/sentry/android/core/D;->m:J

    .line 13
    .line 14
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-wide v2, p0, Lio/sentry/android/core/D;->n:J

    .line 19
    .line 20
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-direct {v0, p1, v1, v2}, Lio/sentry/W0;-><init>(Lio/sentry/b0;Ljava/lang/Long;Ljava/lang/Long;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lio/sentry/android/core/D;->k:Lio/sentry/W0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    :goto_0
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :goto_1
    monitor-exit p0

    .line 35
    throw p1
.end method

.method public close()V
    .locals 8

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/D;->k:Lio/sentry/W0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lio/sentry/W0;->i()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v0, p0, Lio/sentry/android/core/D;->k:Lio/sentry/W0;

    .line 10
    .line 11
    invoke-virtual {v0}, Lio/sentry/W0;->h()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    iget-object v0, p0, Lio/sentry/android/core/D;->k:Lio/sentry/W0;

    .line 16
    .line 17
    invoke-virtual {v0}, Lio/sentry/W0;->j()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-static {}, Lio/sentry/K;->a()Lio/sentry/K;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lio/sentry/K;->v()Lio/sentry/q2;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    const/4 v5, 0x1

    .line 30
    const/4 v6, 0x0

    .line 31
    move-object v1, p0

    .line 32
    invoke-virtual/range {v1 .. v7}, Lio/sentry/android/core/D;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lio/sentry/q2;)Lio/sentry/V0;

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget v0, p0, Lio/sentry/android/core/D;->i:I

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    add-int/lit8 v0, v0, -0x1

    .line 41
    .line 42
    iput v0, p0, Lio/sentry/android/core/D;->i:I

    .line 43
    .line 44
    :cond_1
    :goto_0
    iget-object v0, p0, Lio/sentry/android/core/D;->l:Lio/sentry/android/core/B;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {v0}, Lio/sentry/android/core/B;->f()V

    .line 49
    .line 50
    .line 51
    :cond_2
    return-void
.end method

.method public final d()Landroid/app/ActivityManager$MemoryInfo;
    .locals 5

    .line 1
    const-string v0, "Error getting MemoryInfo."

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    iget-object v2, p0, Lio/sentry/android/core/D;->a:Landroid/content/Context;

    .line 5
    .line 6
    const-string v3, "activity"

    .line 7
    .line 8
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    check-cast v2, Landroid/app/ActivityManager;

    .line 13
    .line 14
    new-instance v3, Landroid/app/ActivityManager$MemoryInfo;

    .line 15
    .line 16
    invoke-direct {v3}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    .line 17
    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    .line 22
    .line 23
    .line 24
    return-object v3

    .line 25
    :catchall_0
    move-exception v2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v2, p0, Lio/sentry/android/core/D;->b:Lio/sentry/ILogger;

    .line 28
    .line 29
    sget-object v3, Lio/sentry/h2;->INFO:Lio/sentry/h2;

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    new-array v4, v4, [Ljava/lang/Object;

    .line 33
    .line 34
    invoke-interface {v2, v3, v0, v4}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    return-object v1

    .line 38
    :goto_0
    iget-object v3, p0, Lio/sentry/android/core/D;->b:Lio/sentry/ILogger;

    .line 39
    .line 40
    sget-object v4, Lio/sentry/h2;->ERROR:Lio/sentry/h2;

    .line 41
    .line 42
    invoke-interface {v3, v4, v0, v2}, Lio/sentry/ILogger;->b(Lio/sentry/h2;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    return-object v1
.end method

.method public final e()V
    .locals 11

    .line 1
    iget-boolean v0, p0, Lio/sentry/android/core/D;->h:Z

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
    iput-boolean v0, p0, Lio/sentry/android/core/D;->h:Z

    .line 8
    .line 9
    iget-boolean v0, p0, Lio/sentry/android/core/D;->d:Z

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lio/sentry/android/core/D;->b:Lio/sentry/ILogger;

    .line 15
    .line 16
    sget-object v2, Lio/sentry/h2;->INFO:Lio/sentry/h2;

    .line 17
    .line 18
    const-string v3, "Profiling is disabled in options."

    .line 19
    .line 20
    new-array v1, v1, [Ljava/lang/Object;

    .line 21
    .line 22
    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    iget-object v5, p0, Lio/sentry/android/core/D;->c:Ljava/lang/String;

    .line 27
    .line 28
    if-nez v5, :cond_2

    .line 29
    .line 30
    iget-object v0, p0, Lio/sentry/android/core/D;->b:Lio/sentry/ILogger;

    .line 31
    .line 32
    sget-object v2, Lio/sentry/h2;->WARNING:Lio/sentry/h2;

    .line 33
    .line 34
    const-string v3, "Disabling profiling because no profiling traces dir path is defined in options."

    .line 35
    .line 36
    new-array v1, v1, [Ljava/lang/Object;

    .line 37
    .line 38
    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    iget v0, p0, Lio/sentry/android/core/D;->e:I

    .line 43
    .line 44
    if-gtz v0, :cond_3

    .line 45
    .line 46
    iget-object v1, p0, Lio/sentry/android/core/D;->b:Lio/sentry/ILogger;

    .line 47
    .line 48
    sget-object v2, Lio/sentry/h2;->WARNING:Lio/sentry/h2;

    .line 49
    .line 50
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v3, "Disabling profiling because trace rate is set to %d"

    .line 59
    .line 60
    invoke-interface {v1, v2, v3, v0}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_3
    new-instance v0, Lio/sentry/android/core/B;

    .line 65
    .line 66
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 67
    .line 68
    const-wide/16 v2, 0x1

    .line 69
    .line 70
    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/TimeUnit;->toMicros(J)J

    .line 71
    .line 72
    .line 73
    move-result-wide v1

    .line 74
    long-to-int v1, v1

    .line 75
    iget v2, p0, Lio/sentry/android/core/D;->e:I

    .line 76
    .line 77
    div-int v6, v1, v2

    .line 78
    .line 79
    iget-object v7, p0, Lio/sentry/android/core/D;->j:Lio/sentry/android/core/internal/util/u;

    .line 80
    .line 81
    iget-object v8, p0, Lio/sentry/android/core/D;->f:Lio/sentry/Y;

    .line 82
    .line 83
    iget-object v9, p0, Lio/sentry/android/core/D;->b:Lio/sentry/ILogger;

    .line 84
    .line 85
    iget-object v10, p0, Lio/sentry/android/core/D;->g:Lio/sentry/android/core/T;

    .line 86
    .line 87
    move-object v4, v0

    .line 88
    invoke-direct/range {v4 .. v10}, Lio/sentry/android/core/B;-><init>(Ljava/lang/String;ILio/sentry/android/core/internal/util/u;Lio/sentry/Y;Lio/sentry/ILogger;Lio/sentry/android/core/T;)V

    .line 89
    .line 90
    .line 91
    iput-object v0, p0, Lio/sentry/android/core/D;->l:Lio/sentry/android/core/B;

    .line 92
    .line 93
    return-void
.end method

.method public final g()Z
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/D;->l:Lio/sentry/android/core/B;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Lio/sentry/android/core/B;->j()Lio/sentry/android/core/B$c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    return v1

    .line 14
    :cond_1
    iget-wide v1, v0, Lio/sentry/android/core/B$c;->a:J

    .line 15
    .line 16
    iput-wide v1, p0, Lio/sentry/android/core/D;->m:J

    .line 17
    .line 18
    iget-wide v1, v0, Lio/sentry/android/core/B$c;->b:J

    .line 19
    .line 20
    iput-wide v1, p0, Lio/sentry/android/core/D;->n:J

    .line 21
    .line 22
    iget-object v0, v0, Lio/sentry/android/core/B$c;->c:Ljava/util/Date;

    .line 23
    .line 24
    iput-object v0, p0, Lio/sentry/android/core/D;->o:Ljava/util/Date;

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    return v0
.end method

.method public final declared-synchronized h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lio/sentry/q2;)Lio/sentry/V0;
    .locals 24
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/util/List<",
            "Lio/sentry/S0;",
            ">;",
            "Lio/sentry/q2;",
            ")",
            "Lio/sentry/V0;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v8, p3

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v2, v1, Lio/sentry/android/core/D;->l:Lio/sentry/android/core/B;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    monitor-exit p0

    .line 14
    return-object v3

    .line 15
    :cond_0
    :try_start_1
    iget-object v2, v1, Lio/sentry/android/core/D;->g:Lio/sentry/android/core/T;

    .line 16
    .line 17
    invoke-virtual {v2}, Lio/sentry/android/core/T;->d()I

    .line 18
    .line 19
    .line 20
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    const/16 v4, 0x16

    .line 22
    .line 23
    if-ge v2, v4, :cond_1

    .line 24
    .line 25
    monitor-exit p0

    .line 26
    return-object v3

    .line 27
    :cond_1
    :try_start_2
    iget-object v2, v1, Lio/sentry/android/core/D;->k:Lio/sentry/W0;

    .line 28
    .line 29
    if-eqz v2, :cond_d

    .line 30
    .line 31
    invoke-virtual {v2}, Lio/sentry/W0;->h()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    move-object/from16 v7, p2

    .line 36
    .line 37
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-nez v2, :cond_2

    .line 42
    .line 43
    goto/16 :goto_7

    .line 44
    .line 45
    :cond_2
    iget v2, v1, Lio/sentry/android/core/D;->i:I

    .line 46
    .line 47
    const/4 v4, 0x1

    .line 48
    if-lez v2, :cond_3

    .line 49
    .line 50
    sub-int/2addr v2, v4

    .line 51
    iput v2, v1, Lio/sentry/android/core/D;->i:I

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception v0

    .line 55
    goto/16 :goto_8

    .line 56
    .line 57
    :cond_3
    :goto_0
    iget-object v2, v1, Lio/sentry/android/core/D;->b:Lio/sentry/ILogger;

    .line 58
    .line 59
    sget-object v5, Lio/sentry/h2;->DEBUG:Lio/sentry/h2;

    .line 60
    .line 61
    const-string v6, "Transaction %s (%s) finished."

    .line 62
    .line 63
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    invoke-interface {v2, v5, v6, v9}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget v2, v1, Lio/sentry/android/core/D;->i:I

    .line 71
    .line 72
    if-eqz v2, :cond_5

    .line 73
    .line 74
    iget-object v0, v1, Lio/sentry/android/core/D;->k:Lio/sentry/W0;

    .line 75
    .line 76
    if-eqz v0, :cond_4

    .line 77
    .line 78
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 79
    .line 80
    .line 81
    move-result-wide v4

    .line 82
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    iget-wide v4, v1, Lio/sentry/android/core/D;->m:J

    .line 87
    .line 88
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-static {}, Landroid/os/Process;->getElapsedCpuTime()J

    .line 93
    .line 94
    .line 95
    move-result-wide v5

    .line 96
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    iget-wide v6, v1, Lio/sentry/android/core/D;->n:J

    .line 101
    .line 102
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    invoke-virtual {v0, v2, v4, v5, v6}, Lio/sentry/W0;->k(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 107
    .line 108
    .line 109
    :cond_4
    monitor-exit p0

    .line 110
    return-object v3

    .line 111
    :cond_5
    :try_start_3
    iget-object v2, v1, Lio/sentry/android/core/D;->l:Lio/sentry/android/core/B;

    .line 112
    .line 113
    const/4 v5, 0x0

    .line 114
    move-object/from16 v6, p5

    .line 115
    .line 116
    invoke-virtual {v2, v5, v6}, Lio/sentry/android/core/B;->g(ZLjava/util/List;)Lio/sentry/android/core/B$b;

    .line 117
    .line 118
    .line 119
    move-result-object v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 120
    if-nez v2, :cond_6

    .line 121
    .line 122
    monitor-exit p0

    .line 123
    return-object v3

    .line 124
    :cond_6
    :try_start_4
    iget-wide v9, v2, Lio/sentry/android/core/B$b;->a:J

    .line 125
    .line 126
    iget-wide v11, v1, Lio/sentry/android/core/D;->m:J

    .line 127
    .line 128
    sub-long/2addr v9, v11

    .line 129
    new-instance v6, Ljava/util/ArrayList;

    .line 130
    .line 131
    invoke-direct {v6, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 132
    .line 133
    .line 134
    iget-object v4, v1, Lio/sentry/android/core/D;->k:Lio/sentry/W0;

    .line 135
    .line 136
    if-eqz v4, :cond_7

    .line 137
    .line 138
    invoke-interface {v6, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    :cond_7
    iput-object v3, v1, Lio/sentry/android/core/D;->k:Lio/sentry/W0;

    .line 142
    .line 143
    iput v5, v1, Lio/sentry/android/core/D;->i:I

    .line 144
    .line 145
    const-string v3, "0"

    .line 146
    .line 147
    invoke-virtual/range {p0 .. p0}, Lio/sentry/android/core/D;->d()Landroid/app/ActivityManager$MemoryInfo;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    if-eqz v4, :cond_8

    .line 152
    .line 153
    iget-wide v3, v4, Landroid/app/ActivityManager$MemoryInfo;->totalMem:J

    .line 154
    .line 155
    invoke-static {v3, v4}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    :cond_8
    move-object/from16 v17, v3

    .line 160
    .line 161
    sget-object v3, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    .line 162
    .line 163
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 168
    .line 169
    .line 170
    move-result v11

    .line 171
    if-eqz v11, :cond_9

    .line 172
    .line 173
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v11

    .line 177
    check-cast v11, Lio/sentry/W0;

    .line 178
    .line 179
    iget-wide v12, v2, Lio/sentry/android/core/B$b;->a:J

    .line 180
    .line 181
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 182
    .line 183
    .line 184
    move-result-object v12

    .line 185
    iget-wide v13, v1, Lio/sentry/android/core/D;->m:J

    .line 186
    .line 187
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 188
    .line 189
    .line 190
    move-result-object v13

    .line 191
    iget-wide v14, v2, Lio/sentry/android/core/B$b;->b:J

    .line 192
    .line 193
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 194
    .line 195
    .line 196
    move-result-object v14

    .line 197
    move-object/from16 p5, v6

    .line 198
    .line 199
    iget-wide v5, v1, Lio/sentry/android/core/D;->n:J

    .line 200
    .line 201
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    invoke-virtual {v11, v12, v13, v14, v5}, Lio/sentry/W0;->k(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V

    .line 206
    .line 207
    .line 208
    move-object/from16 v6, p5

    .line 209
    .line 210
    const/4 v5, 0x0

    .line 211
    goto :goto_1

    .line 212
    :cond_9
    move-object/from16 p5, v6

    .line 213
    .line 214
    new-instance v23, Lio/sentry/V0;

    .line 215
    .line 216
    iget-object v4, v2, Lio/sentry/android/core/B$b;->c:Ljava/io/File;

    .line 217
    .line 218
    iget-object v5, v1, Lio/sentry/android/core/D;->o:Ljava/util/Date;

    .line 219
    .line 220
    invoke-static {v9, v10}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v9

    .line 224
    iget-object v6, v1, Lio/sentry/android/core/D;->g:Lio/sentry/android/core/T;

    .line 225
    .line 226
    invoke-virtual {v6}, Lio/sentry/android/core/T;->d()I

    .line 227
    .line 228
    .line 229
    move-result v10

    .line 230
    if-eqz v3, :cond_a

    .line 231
    .line 232
    array-length v6, v3

    .line 233
    if-lez v6, :cond_a

    .line 234
    .line 235
    const/4 v6, 0x0

    .line 236
    aget-object v3, v3, v6

    .line 237
    .line 238
    :goto_2
    move-object v11, v3

    .line 239
    goto :goto_3

    .line 240
    :cond_a
    const-string v3, ""

    .line 241
    .line 242
    goto :goto_2

    .line 243
    :goto_3
    new-instance v12, Lio/sentry/android/core/C;

    .line 244
    .line 245
    invoke-direct {v12}, Lio/sentry/android/core/C;-><init>()V

    .line 246
    .line 247
    .line 248
    iget-object v3, v1, Lio/sentry/android/core/D;->g:Lio/sentry/android/core/T;

    .line 249
    .line 250
    invoke-virtual {v3}, Lio/sentry/android/core/T;->b()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v13

    .line 254
    iget-object v3, v1, Lio/sentry/android/core/D;->g:Lio/sentry/android/core/T;

    .line 255
    .line 256
    invoke-virtual {v3}, Lio/sentry/android/core/T;->c()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v14

    .line 260
    iget-object v3, v1, Lio/sentry/android/core/D;->g:Lio/sentry/android/core/T;

    .line 261
    .line 262
    invoke-virtual {v3}, Lio/sentry/android/core/T;->e()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v15

    .line 266
    iget-object v3, v1, Lio/sentry/android/core/D;->g:Lio/sentry/android/core/T;

    .line 267
    .line 268
    invoke-virtual {v3}, Lio/sentry/android/core/T;->f()Ljava/lang/Boolean;

    .line 269
    .line 270
    .line 271
    move-result-object v16

    .line 272
    invoke-virtual/range {p6 .. p6}, Lio/sentry/q2;->getProguardUuid()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v18

    .line 276
    invoke-virtual/range {p6 .. p6}, Lio/sentry/q2;->getRelease()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v19

    .line 280
    invoke-virtual/range {p6 .. p6}, Lio/sentry/q2;->getEnvironment()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v20

    .line 284
    iget-boolean v3, v2, Lio/sentry/android/core/B$b;->e:Z

    .line 285
    .line 286
    if-nez v3, :cond_c

    .line 287
    .line 288
    if-eqz p4, :cond_b

    .line 289
    .line 290
    goto :goto_5

    .line 291
    :cond_b
    const-string v3, "normal"

    .line 292
    .line 293
    :goto_4
    move-object/from16 v21, v3

    .line 294
    .line 295
    goto :goto_6

    .line 296
    :cond_c
    :goto_5
    const-string v3, "timeout"

    .line 297
    .line 298
    goto :goto_4

    .line 299
    :goto_6
    iget-object v6, v2, Lio/sentry/android/core/B$b;->d:Ljava/util/Map;

    .line 300
    .line 301
    move-object/from16 v2, v23

    .line 302
    .line 303
    move-object v3, v4

    .line 304
    move-object v4, v5

    .line 305
    move-object/from16 v5, p5

    .line 306
    .line 307
    move-object/from16 v22, v6

    .line 308
    .line 309
    move-object/from16 v6, p1

    .line 310
    .line 311
    move-object/from16 v7, p2

    .line 312
    .line 313
    move-object/from16 v8, p3

    .line 314
    .line 315
    invoke-direct/range {v2 .. v22}, Lio/sentry/V0;-><init>(Ljava/io/File;Ljava/util/Date;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 316
    .line 317
    .line 318
    monitor-exit p0

    .line 319
    return-object v23

    .line 320
    :cond_d
    :goto_7
    :try_start_5
    iget-object v2, v1, Lio/sentry/android/core/D;->b:Lio/sentry/ILogger;

    .line 321
    .line 322
    sget-object v4, Lio/sentry/h2;->INFO:Lio/sentry/h2;

    .line 323
    .line 324
    const-string v5, "Transaction %s (%s) finished, but was not currently being profiled. Skipping"

    .line 325
    .line 326
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    invoke-interface {v2, v4, v5, v0}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 331
    .line 332
    .line 333
    monitor-exit p0

    .line 334
    return-object v3

    .line 335
    :goto_8
    monitor-exit p0

    .line 336
    throw v0
.end method

.method public isRunning()Z
    .locals 1

    .line 1
    iget v0, p0, Lio/sentry/android/core/D;->i:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public declared-synchronized start()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lio/sentry/android/core/D;->g:Lio/sentry/android/core/T;

    .line 3
    .line 4
    invoke-virtual {v0}, Lio/sentry/android/core/T;->d()I

    .line 5
    .line 6
    .line 7
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    const/16 v1, 0x16

    .line 9
    .line 10
    if-ge v0, v1, :cond_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Lio/sentry/android/core/D;->e()V

    .line 15
    .line 16
    .line 17
    iget v0, p0, Lio/sentry/android/core/D;->i:I

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    add-int/2addr v0, v1

    .line 21
    iput v0, p0, Lio/sentry/android/core/D;->i:I

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Lio/sentry/android/core/D;->g()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lio/sentry/android/core/D;->b:Lio/sentry/ILogger;

    .line 33
    .line 34
    sget-object v1, Lio/sentry/h2;->DEBUG:Lio/sentry/h2;

    .line 35
    .line 36
    const-string v3, "Profiler started."

    .line 37
    .line 38
    new-array v2, v2, [Ljava/lang/Object;

    .line 39
    .line 40
    invoke-interface {v0, v1, v3, v2}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iget v0, p0, Lio/sentry/android/core/D;->i:I

    .line 47
    .line 48
    sub-int/2addr v0, v1

    .line 49
    iput v0, p0, Lio/sentry/android/core/D;->i:I

    .line 50
    .line 51
    iget-object v0, p0, Lio/sentry/android/core/D;->b:Lio/sentry/ILogger;

    .line 52
    .line 53
    sget-object v1, Lio/sentry/h2;->WARNING:Lio/sentry/h2;

    .line 54
    .line 55
    const-string v3, "A profile is already running. This profile will be ignored."

    .line 56
    .line 57
    new-array v2, v2, [Ljava/lang/Object;

    .line 58
    .line 59
    invoke-interface {v0, v1, v3, v2}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    .line 61
    .line 62
    :goto_0
    monitor-exit p0

    .line 63
    return-void

    .line 64
    :goto_1
    monitor-exit p0

    .line 65
    throw v0
.end method
