.class public final Lm3/s;
.super Ljava/lang/Object;
.source "Future.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0003\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0008\u0007\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B!\u0008\u0002\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008B\u0017\u0008\u0016\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u00a2\u0006\u0004\u0008\u0007\u0010\tB\t\u0008\u0010\u00a2\u0006\u0004\u0008\u0007\u0010\nJ\r\u0010\u000b\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001d\u0010\u000e\u001a\u00020\u00052\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003H\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\tJ#\u0010\u0012\u001a\u00020\u00052\u0008\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u000cR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001f\u00a8\u0006!"
    }
    d2 = {
        "Lm3/s;",
        "",
        "T",
        "Lkotlin/Function0;",
        "task",
        "Le7/E;",
        "tag",
        "<init>",
        "(Lt7/a;Le7/E;)V",
        "(Lt7/a;)V",
        "()V",
        "c",
        "()Ljava/lang/Object;",
        "block",
        "a",
        "result",
        "",
        "throwable",
        "b",
        "(Ljava/lang/Object;Ljava/lang/Throwable;)V",
        "d",
        "Lt7/a;",
        "Lm3/w;",
        "Lm3/w;",
        "lock",
        "",
        "Z",
        "completed",
        "Ljava/lang/Object;",
        "value",
        "e",
        "Ljava/lang/Throwable;",
        "failure",
        "concurrency_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lm3/w;

.field public c:Z

.field public d:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public e:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    .line 5
    sget-object v1, Le7/E;->a:Le7/E;

    invoke-direct {p0, v0, v1}, Lm3/s;-><init>(Lt7/a;Le7/E;)V

    return-void
.end method

.method public constructor <init>(Lt7/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "+TT;>;)V"
        }
    .end annotation

    const-string v0, "task"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Le7/E;->a:Le7/E;

    invoke-direct {p0, p1, v0}, Lm3/s;-><init>(Lt7/a;Le7/E;)V

    return-void
.end method

.method public constructor <init>(Lt7/a;Le7/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "+TT;>;",
            "Le7/E;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lm3/s;->a:Lt7/a;

    .line 3
    new-instance p1, Lm3/w;

    invoke-direct {p1}, Lm3/w;-><init>()V

    iput-object p1, p0, Lm3/s;->b:Lm3/w;

    return-void
.end method


# virtual methods
.method public final a(Lt7/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :try_start_0
    invoke-interface {p1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1, v0}, Lm3/s;->b(Ljava/lang/Object;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    invoke-virtual {p0, v0, p1}, Lm3/s;->b(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method public final b(Ljava/lang/Object;Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lm3/s;->b:Lm3/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Lm3/w;->b()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-boolean v0, p0, Lm3/s;->c:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iput-object p1, p0, Lm3/s;->d:Ljava/lang/Object;

    .line 11
    .line 12
    iput-object p2, p0, Lm3/s;->e:Ljava/lang/Throwable;

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, Lm3/s;->c:Z

    .line 16
    .line 17
    iget-object p1, p0, Lm3/s;->b:Lm3/w;

    .line 18
    .line 19
    invoke-virtual {p1}, Lm3/w;->c()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    sget-object p1, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    iget-object p1, p0, Lm3/s;->b:Lm3/w;

    .line 28
    .line 29
    invoke-virtual {p1}, Lm3/w;->d()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :goto_1
    iget-object p2, p0, Lm3/s;->b:Lm3/w;

    .line 34
    .line 35
    invoke-virtual {p2}, Lm3/w;->d()V

    .line 36
    .line 37
    .line 38
    throw p1
.end method

.method public final c()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lm3/s;->a:Lt7/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, Lm3/s;->b:Lm3/w;

    .line 11
    .line 12
    invoke-virtual {v0}, Lm3/w;->b()V

    .line 13
    .line 14
    .line 15
    :goto_0
    :try_start_0
    iget-boolean v0, p0, Lm3/s;->c:Z

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lm3/s;->b:Lm3/w;

    .line 20
    .line 21
    invoke-virtual {v0}, Lm3/w;->a()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-virtual {p0}, Lm3/s;->d()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    iget-object v1, p0, Lm3/s;->b:Lm3/w;

    .line 32
    .line 33
    invoke-virtual {v1}, Lm3/w;->d()V

    .line 34
    .line 35
    .line 36
    return-object v0

    .line 37
    :goto_1
    iget-object v1, p0, Lm3/s;->b:Lm3/w;

    .line 38
    .line 39
    invoke-virtual {v1}, Lm3/w;->d()V

    .line 40
    .line 41
    .line 42
    throw v0
.end method

.method public final d()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lm3/s;->e:Ljava/lang/Throwable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lm3/s;->d:Ljava/lang/Object;

    .line 6
    .line 7
    const-string v1, "null cannot be cast to non-null type T of com.adguard.mobile.multikit.common.concurrent.Future"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    throw v0
.end method
