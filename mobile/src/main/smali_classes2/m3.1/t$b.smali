.class public final Lm3/t$b;
.super Ljava/lang/Object;
.source "JavaExecutorServiceView.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm3/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\t\u0010\u000b\"\u0004\u0008\u000c\u0010\rR\"\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u000f\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Lm3/t$b;",
        "",
        "Ljava/lang/Runnable;",
        "command",
        "<init>",
        "(Lm3/t;Ljava/lang/Runnable;)V",
        "Le7/E;",
        "c",
        "()V",
        "a",
        "Ljava/lang/Runnable;",
        "()Ljava/lang/Runnable;",
        "d",
        "(Ljava/lang/Runnable;)V",
        "",
        "b",
        "Z",
        "()Z",
        "e",
        "(Z)V",
        "started",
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
.field public a:Ljava/lang/Runnable;

.field public b:Z

.field public final synthetic c:Lm3/t;


# direct methods
.method public constructor <init>(Lm3/t;Ljava/lang/Runnable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Runnable;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "command"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lm3/t$b;->c:Lm3/t;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lm3/t$b;->a:Ljava/lang/Runnable;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Runnable;
    .locals 1

    .line 1
    iget-object v0, p0, Lm3/t$b;->a:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lm3/t$b;->b:Z

    .line 2
    .line 3
    return v0
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-object v0, p0, Lm3/t$b;->c:Lm3/t;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lm3/t;->i(Lm3/t;Lm3/t$b;)Ljava/lang/Runnable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_0
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lm3/t$b;->c:Lm3/t;

    .line 14
    .line 15
    invoke-static {v1}, Lm3/t;->f(Lm3/t;)V

    .line 16
    .line 17
    .line 18
    instance-of v1, v0, Lm3/t$a;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    check-cast v0, Lm3/t$a;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    :goto_0
    if-eqz v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {v0}, Lm3/t$a;->a()Ljava/lang/Throwable;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    throw v0

    .line 36
    :cond_3
    :goto_1
    return-void

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    iget-object v1, p0, Lm3/t$b;->c:Lm3/t;

    .line 39
    .line 40
    invoke-static {v1}, Lm3/t;->f(Lm3/t;)V

    .line 41
    .line 42
    .line 43
    throw v0
.end method

.method public final d(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm3/t$b;->a:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-void
.end method

.method public final e(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lm3/t$b;->b:Z

    .line 2
    .line 3
    return-void
.end method
