.class final Lio/sentry/android/core/LifecycleWatcher;
.super Ljava/lang/Object;
.source "LifecycleWatcher.java"

# interfaces
.implements Landroidx/lifecycle/DefaultLifecycleObserver;


# instance fields
.field public final e:Ljava/util/concurrent/atomic/AtomicLong;

.field public final i:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final j:J

.field public k:Ljava/util/TimerTask;

.field public final l:Ljava/util/Timer;

.field public final m:Ljava/lang/Object;

.field public final n:Lio/sentry/O;

.field public final o:Z

.field public final p:Z

.field public final q:Lio/sentry/transport/p;


# direct methods
.method public constructor <init>(Lio/sentry/O;JZZ)V
    .locals 7

    .line 1
    invoke-static {}, Lio/sentry/transport/n;->b()Lio/sentry/transport/p;

    move-result-object v6

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    move v4, p4

    move v5, p5

    .line 2
    invoke-direct/range {v0 .. v6}, Lio/sentry/android/core/LifecycleWatcher;-><init>(Lio/sentry/O;JZZLio/sentry/transport/p;)V

    return-void
.end method

.method public constructor <init>(Lio/sentry/O;JZZLio/sentry/transport/p;)V
    .locals 3

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object v0, p0, Lio/sentry/android/core/LifecycleWatcher;->e:Ljava/util/concurrent/atomic/AtomicLong;

    .line 5
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lio/sentry/android/core/LifecycleWatcher;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    new-instance v0, Ljava/util/Timer;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/Timer;-><init>(Z)V

    iput-object v0, p0, Lio/sentry/android/core/LifecycleWatcher;->l:Ljava/util/Timer;

    .line 7
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/LifecycleWatcher;->m:Ljava/lang/Object;

    .line 8
    iput-wide p2, p0, Lio/sentry/android/core/LifecycleWatcher;->j:J

    .line 9
    iput-boolean p4, p0, Lio/sentry/android/core/LifecycleWatcher;->o:Z

    .line 10
    iput-boolean p5, p0, Lio/sentry/android/core/LifecycleWatcher;->p:Z

    .line 11
    iput-object p1, p0, Lio/sentry/android/core/LifecycleWatcher;->n:Lio/sentry/O;

    .line 12
    iput-object p6, p0, Lio/sentry/android/core/LifecycleWatcher;->q:Lio/sentry/transport/p;

    return-void
.end method

.method public static synthetic a(Lio/sentry/android/core/LifecycleWatcher;Lio/sentry/V;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lio/sentry/android/core/LifecycleWatcher;->f(Lio/sentry/V;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lio/sentry/android/core/LifecycleWatcher;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lio/sentry/android/core/LifecycleWatcher;->o:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic c(Lio/sentry/android/core/LifecycleWatcher;)Lio/sentry/O;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/android/core/LifecycleWatcher;->n:Lio/sentry/O;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final d(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lio/sentry/android/core/LifecycleWatcher;->p:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lio/sentry/e;

    .line 6
    .line 7
    invoke-direct {v0}, Lio/sentry/e;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "navigation"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lio/sentry/e;->q(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "state"

    .line 16
    .line 17
    invoke-virtual {v0, v1, p1}, Lio/sentry/e;->n(Ljava/lang/String;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const-string p1, "app.lifecycle"

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lio/sentry/e;->m(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget-object p1, Lio/sentry/h2;->INFO:Lio/sentry/h2;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Lio/sentry/e;->o(Lio/sentry/h2;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lio/sentry/android/core/LifecycleWatcher;->n:Lio/sentry/O;

    .line 31
    .line 32
    invoke-interface {p1, v0}, Lio/sentry/O;->l(Lio/sentry/e;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public final e()V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/LifecycleWatcher;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lio/sentry/android/core/LifecycleWatcher;->k:Ljava/util/TimerTask;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/TimerTask;->cancel()Z

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-object v1, p0, Lio/sentry/android/core/LifecycleWatcher;->k:Ljava/util/TimerTask;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw v1
.end method

.method public final synthetic f(Lio/sentry/V;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/LifecycleWatcher;->e:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v0, v0, v2

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Lio/sentry/V;->f()Lio/sentry/F2;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Lio/sentry/F2;->k()Ljava/util/Date;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lio/sentry/android/core/LifecycleWatcher;->e:Ljava/util/concurrent/atomic/AtomicLong;

    .line 26
    .line 27
    invoke-virtual {p1}, Lio/sentry/F2;->k()Ljava/util/Date;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 32
    .line 33
    .line 34
    move-result-wide v1

    .line 35
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lio/sentry/android/core/LifecycleWatcher;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public final g()V
    .locals 5

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/LifecycleWatcher;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lio/sentry/android/core/LifecycleWatcher;->e()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lio/sentry/android/core/LifecycleWatcher;->l:Ljava/util/Timer;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    new-instance v1, Lio/sentry/android/core/LifecycleWatcher$a;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lio/sentry/android/core/LifecycleWatcher$a;-><init>(Lio/sentry/android/core/LifecycleWatcher;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lio/sentry/android/core/LifecycleWatcher;->k:Ljava/util/TimerTask;

    .line 17
    .line 18
    iget-object v2, p0, Lio/sentry/android/core/LifecycleWatcher;->l:Ljava/util/Timer;

    .line 19
    .line 20
    iget-wide v3, p0, Lio/sentry/android/core/LifecycleWatcher;->j:J

    .line 21
    .line 22
    invoke-virtual {v2, v1, v3, v4}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    monitor-exit v0

    .line 29
    return-void

    .line 30
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw v1
.end method

.method public final h()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lio/sentry/android/core/LifecycleWatcher;->e()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/sentry/android/core/LifecycleWatcher;->q:Lio/sentry/transport/p;

    .line 5
    .line 6
    invoke-interface {v0}, Lio/sentry/transport/p;->a()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iget-object v2, p0, Lio/sentry/android/core/LifecycleWatcher;->n:Lio/sentry/O;

    .line 11
    .line 12
    new-instance v3, Lio/sentry/android/core/g0;

    .line 13
    .line 14
    invoke-direct {v3, p0}, Lio/sentry/android/core/g0;-><init>(Lio/sentry/android/core/LifecycleWatcher;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v2, v3}, Lio/sentry/O;->s(Lio/sentry/f1;)V

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, Lio/sentry/android/core/LifecycleWatcher;->e:Ljava/util/concurrent/atomic/AtomicLong;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    const-wide/16 v4, 0x0

    .line 27
    .line 28
    cmp-long v4, v2, v4

    .line 29
    .line 30
    if-eqz v4, :cond_1

    .line 31
    .line 32
    iget-wide v4, p0, Lio/sentry/android/core/LifecycleWatcher;->j:J

    .line 33
    .line 34
    add-long/2addr v2, v4

    .line 35
    cmp-long v2, v2, v0

    .line 36
    .line 37
    if-gtz v2, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v2, p0, Lio/sentry/android/core/LifecycleWatcher;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_3

    .line 47
    .line 48
    iget-object v2, p0, Lio/sentry/android/core/LifecycleWatcher;->n:Lio/sentry/O;

    .line 49
    .line 50
    invoke-interface {v2}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v2}, Lio/sentry/q2;->getReplayController()Lio/sentry/Z0;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-interface {v2}, Lio/sentry/Z0;->c()V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    :goto_0
    iget-boolean v2, p0, Lio/sentry/android/core/LifecycleWatcher;->o:Z

    .line 63
    .line 64
    if-eqz v2, :cond_2

    .line 65
    .line 66
    iget-object v2, p0, Lio/sentry/android/core/LifecycleWatcher;->n:Lio/sentry/O;

    .line 67
    .line 68
    invoke-interface {v2}, Lio/sentry/O;->p()V

    .line 69
    .line 70
    .line 71
    :cond_2
    iget-object v2, p0, Lio/sentry/android/core/LifecycleWatcher;->n:Lio/sentry/O;

    .line 72
    .line 73
    invoke-interface {v2}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v2}, Lio/sentry/q2;->getReplayController()Lio/sentry/Z0;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-interface {v2}, Lio/sentry/Z0;->start()V

    .line 82
    .line 83
    .line 84
    :cond_3
    :goto_1
    iget-object v2, p0, Lio/sentry/android/core/LifecycleWatcher;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 85
    .line 86
    const/4 v3, 0x0

    .line 87
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 88
    .line 89
    .line 90
    iget-object v2, p0, Lio/sentry/android/core/LifecycleWatcher;->e:Ljava/util/concurrent/atomic/AtomicLong;

    .line 91
    .line 92
    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public onStart(Landroidx/lifecycle/LifecycleOwner;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/android/core/LifecycleWatcher;->h()V

    .line 2
    .line 3
    .line 4
    const-string p1, "foreground"

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lio/sentry/android/core/LifecycleWatcher;->d(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lio/sentry/android/core/S;->a()Lio/sentry/android/core/S;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, Lio/sentry/android/core/S;->c(Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onStop(Landroidx/lifecycle/LifecycleOwner;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lio/sentry/android/core/LifecycleWatcher;->q:Lio/sentry/transport/p;

    .line 2
    .line 3
    invoke-interface {p1}, Lio/sentry/transport/p;->a()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object p1, p0, Lio/sentry/android/core/LifecycleWatcher;->e:Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lio/sentry/android/core/LifecycleWatcher;->n:Lio/sentry/O;

    .line 13
    .line 14
    invoke-interface {p1}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lio/sentry/q2;->getReplayController()Lio/sentry/Z0;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p1}, Lio/sentry/Z0;->a()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lio/sentry/android/core/LifecycleWatcher;->g()V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lio/sentry/android/core/S;->a()Lio/sentry/android/core/S;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const/4 v0, 0x1

    .line 33
    invoke-virtual {p1, v0}, Lio/sentry/android/core/S;->c(Z)V

    .line 34
    .line 35
    .line 36
    const-string p1, "background"

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lio/sentry/android/core/LifecycleWatcher;->d(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
