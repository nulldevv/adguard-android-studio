.class public final LY6/d;
.super LP6/g;
.source "ExecutorScheduler.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY6/d$a;,
        LY6/d$b;,
        LY6/d$c;,
        LY6/d$d;
    }
.end annotation


# instance fields
.field public final c:Z

.field public final d:Z

.field public final e:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, LP6/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY6/d;->e:Ljava/util/concurrent/Executor;

    .line 5
    .line 6
    iput-boolean p2, p0, LY6/d;->c:Z

    .line 7
    .line 8
    iput-boolean p3, p0, LY6/d;->d:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public c()LP6/g$b;
    .locals 4

    .line 1
    new-instance v0, LY6/d$c;

    .line 2
    .line 3
    iget-object v1, p0, LY6/d;->e:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    iget-boolean v2, p0, LY6/d;->c:Z

    .line 6
    .line 7
    iget-boolean v3, p0, LY6/d;->d:Z

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, LY6/d$c;-><init>(Ljava/util/concurrent/Executor;ZZ)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LQ6/b;
    .locals 2

    .line 1
    invoke-static {p1}, Lb7/a;->l(Ljava/lang/Runnable;)Ljava/lang/Runnable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, LY6/d;->e:Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    instance-of v0, v0, Ljava/util/concurrent/ScheduledExecutorService;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    :try_start_0
    new-instance v0, LY6/i;

    .line 12
    .line 13
    iget-boolean v1, p0, LY6/d;->c:Z

    .line 14
    .line 15
    invoke-direct {v0, p1, v1}, LY6/i;-><init>(Ljava/lang/Runnable;Z)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LY6/d;->e:Ljava/util/concurrent/Executor;

    .line 19
    .line 20
    check-cast p1, Ljava/util/concurrent/ScheduledExecutorService;

    .line 21
    .line 22
    invoke-interface {p1, v0, p2, p3, p4}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0, p1}, LY6/a;->b(Ljava/util/concurrent/Future;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :catch_0
    move-exception p1

    .line 31
    invoke-static {p1}, Lb7/a;->k(Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    sget-object p1, LT6/b;->INSTANCE:LT6/b;

    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_0
    new-instance v0, LY6/d$b;

    .line 38
    .line 39
    invoke-direct {v0, p1}, LY6/d$b;-><init>(Ljava/lang/Runnable;)V

    .line 40
    .line 41
    .line 42
    sget-object p1, LY6/d$d;->a:LP6/g;

    .line 43
    .line 44
    new-instance v1, LY6/d$a;

    .line 45
    .line 46
    invoke-direct {v1, p0, v0}, LY6/d$a;-><init>(LY6/d;LY6/d$b;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v1, p2, p3, p4}, LP6/g;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LQ6/b;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iget-object p2, v0, LY6/d$b;->e:LT6/d;

    .line 54
    .line 55
    invoke-virtual {p2, p1}, LT6/d;->a(LQ6/b;)Z

    .line 56
    .line 57
    .line 58
    return-object v0
.end method

.method public e(Ljava/lang/Runnable;)LQ6/b;
    .locals 2

    .line 1
    invoke-static {p1}, Lb7/a;->l(Ljava/lang/Runnable;)Ljava/lang/Runnable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :try_start_0
    iget-object v0, p0, LY6/d;->e:Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    instance-of v0, v0, Ljava/util/concurrent/ExecutorService;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, LY6/i;

    .line 12
    .line 13
    iget-boolean v1, p0, LY6/d;->c:Z

    .line 14
    .line 15
    invoke-direct {v0, p1, v1}, LY6/i;-><init>(Ljava/lang/Runnable;Z)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LY6/d;->e:Ljava/util/concurrent/Executor;

    .line 19
    .line 20
    check-cast p1, Ljava/util/concurrent/ExecutorService;

    .line 21
    .line 22
    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0, p1}, LY6/a;->b(Ljava/util/concurrent/Future;)V

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :catch_0
    move-exception p1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-boolean v0, p0, LY6/d;->c:Z

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    new-instance v0, LY6/d$c$b;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-direct {v0, p1, v1}, LY6/d$c$b;-><init>(Ljava/lang/Runnable;LQ6/c;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, LY6/d;->e:Ljava/util/concurrent/Executor;

    .line 43
    .line 44
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 45
    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_1
    new-instance v0, LY6/d$c$a;

    .line 49
    .line 50
    invoke-direct {v0, p1}, LY6/d$c$a;-><init>(Ljava/lang/Runnable;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, LY6/d;->e:Ljava/util/concurrent/Executor;

    .line 54
    .line 55
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    .line 57
    .line 58
    return-object v0

    .line 59
    :goto_0
    invoke-static {p1}, Lb7/a;->k(Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    sget-object p1, LT6/b;->INSTANCE:LT6/b;

    .line 63
    .line 64
    return-object p1
.end method
