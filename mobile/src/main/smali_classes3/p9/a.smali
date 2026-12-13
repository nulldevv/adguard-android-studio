.class public Lp9/a;
.super Ljava/lang/Object;
.source "EventRecodingLogger.java"

# interfaces
.implements Lo9/c;


# instance fields
.field public e:Ljava/lang/String;

.field public i:Lq9/j;

.field public j:Ljava/util/Queue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue<",
            "Lp9/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lq9/j;Ljava/util/Queue;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq9/j;",
            "Ljava/util/Queue<",
            "Lp9/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp9/a;->i:Lq9/j;

    .line 5
    .line 6
    invoke-virtual {p1}, Lq9/j;->getName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lp9/a;->e:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p2, p0, Lp9/a;->j:Ljava/util/Queue;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Lp9/b;Lo9/f;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    new-instance v0, Lp9/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lp9/d;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    invoke-virtual {v0, v1, v2}, Lp9/d;->j(J)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lp9/d;->c(Lp9/b;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lp9/a;->i:Lq9/j;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lp9/d;->d(Lq9/j;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lp9/a;->e:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lp9/d;->e(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p2}, Lp9/d;->f(Lo9/f;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p3}, Lp9/d;->g(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {v0, p1}, Lp9/d;->h(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p4}, Lp9/d;->b([Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p5}, Lp9/d;->i(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lp9/a;->j:Ljava/util/Queue;

    .line 50
    .line 51
    invoke-interface {p1, v0}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final b(Lp9/b;Lo9/f;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 6

    .line 1
    const/4 v4, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v5, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Lp9/a;->a(Lp9/b;Lo9/f;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final c(Lp9/b;Lo9/f;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 6

    .line 1
    filled-new-array {p4}, [Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move-object v3, p3

    .line 10
    invoke-virtual/range {v0 .. v5}, Lp9/a;->a(Lp9/b;Lo9/f;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public debug(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lp9/b;->DEBUG:Lp9/b;

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1, p1, v1}, Lp9/a;->b(Lp9/b;Lo9/f;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public debug(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 2

    .line 2
    sget-object v0, Lp9/b;->DEBUG:Lp9/b;

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1, p1, p2}, Lp9/a;->c(Lp9/b;Lo9/f;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public error(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lp9/b;->ERROR:Lp9/b;

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1, p1, v1}, Lp9/a;->b(Lp9/b;Lo9/f;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public error(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 2

    .line 2
    sget-object v0, Lp9/b;->ERROR:Lp9/b;

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1, p1, p2}, Lp9/a;->b(Lp9/b;Lo9/f;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lp9/a;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public info(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lp9/b;->INFO:Lp9/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1, p1, v1}, Lp9/a;->b(Lp9/b;Lo9/f;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public trace(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lp9/b;->TRACE:Lp9/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1, p1, v1}, Lp9/a;->b(Lp9/b;Lo9/f;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public warn(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lp9/b;->WARN:Lp9/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1, p1, v1}, Lp9/a;->b(Lp9/b;Lo9/f;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
