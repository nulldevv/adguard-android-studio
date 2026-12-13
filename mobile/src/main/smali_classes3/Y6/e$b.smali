.class public final LY6/e$b;
.super LP6/g$b;
.source "IoScheduler.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY6/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final e:LQ6/a;

.field public final i:LY6/e$a;

.field public final j:LY6/e$c;

.field public final k:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(LY6/e$a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, LP6/g$b;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LY6/e$b;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 10
    .line 11
    iput-object p1, p0, LY6/e$b;->i:LY6/e$a;

    .line 12
    .line 13
    new-instance v0, LQ6/a;

    .line 14
    .line 15
    invoke-direct {v0}, LQ6/a;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LY6/e$b;->e:LQ6/a;

    .line 19
    .line 20
    invoke-virtual {p1}, LY6/e$a;->b()LY6/e$c;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, LY6/e$b;->j:LY6/e$c;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LQ6/b;
    .locals 6

    .line 1
    iget-object v0, p0, LY6/e$b;->e:LQ6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LQ6/a;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p1, LT6/b;->INSTANCE:LT6/b;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    iget-object v0, p0, LY6/e$b;->j:LY6/e$c;

    .line 13
    .line 14
    iget-object v5, p0, LY6/e$b;->e:LQ6/a;

    .line 15
    .line 16
    move-object v1, p1

    .line 17
    move-wide v2, p2

    .line 18
    move-object v4, p4

    .line 19
    invoke-virtual/range {v0 .. v5}, LY6/g;->f(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;LQ6/c;)LY6/j;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public dispose()V
    .locals 7

    .line 1
    iget-object v0, p0, LY6/e$b;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, LY6/e$b;->e:LQ6/a;

    .line 12
    .line 13
    invoke-virtual {v0}, LQ6/a;->dispose()V

    .line 14
    .line 15
    .line 16
    sget-boolean v0, LY6/e;->j:Z

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v1, p0, LY6/e$b;->j:LY6/e$c;

    .line 21
    .line 22
    sget-object v5, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    const-wide/16 v3, 0x0

    .line 26
    .line 27
    move-object v2, p0

    .line 28
    invoke-virtual/range {v1 .. v6}, LY6/g;->f(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;LQ6/c;)LY6/j;

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object v0, p0, LY6/e$b;->i:LY6/e$a;

    .line 33
    .line 34
    iget-object v1, p0, LY6/e$b;->j:LY6/e$c;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, LY6/e$a;->d(LY6/e$c;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    :goto_0
    return-void
.end method

.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, LY6/e$b;->i:LY6/e$a;

    .line 2
    .line 3
    iget-object v1, p0, LY6/e$b;->j:LY6/e$c;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LY6/e$a;->d(LY6/e$c;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
