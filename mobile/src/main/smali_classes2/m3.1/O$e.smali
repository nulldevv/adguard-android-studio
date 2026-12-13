.class public final Lm3/O$e;
.super Lkotlin/jvm/internal/r;
.source "ThrottleDebouncer.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm3/O;->s(Lm3/O$c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lm3/O;

.field public final synthetic i:Lm3/O$c;

.field public final synthetic j:Lkotlin/jvm/internal/D;


# direct methods
.method public constructor <init>(Lm3/O;Lm3/O$c;Lkotlin/jvm/internal/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm3/O$e;->e:Lm3/O;

    .line 2
    .line 3
    iput-object p2, p0, Lm3/O$e;->i:Lm3/O$c;

    .line 4
    .line 5
    iput-object p3, p0, Lm3/O$e;->j:Lkotlin/jvm/internal/D;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm3/O$e;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, Lm3/O$e;->e:Lm3/O;

    iget-object v1, p0, Lm3/O$e;->j:Lkotlin/jvm/internal/D;

    iget-object v2, p0, Lm3/O$e;->i:Lm3/O$c;

    .line 3
    invoke-static {v0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    move-result-object v3

    invoke-virtual {v3}, Lm3/w;->b()V

    const/4 v3, 0x1

    .line 4
    :try_start_0
    iput-boolean v3, v1, Lkotlin/jvm/internal/D;->e:Z

    .line 5
    invoke-static {v0}, Lm3/O;->b(Lm3/O;)Lm3/O$c;

    move-result-object v1

    const/4 v4, 0x0

    if-eq v1, v2, :cond_0

    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {v2}, Lm3/O$c;->b()Lm3/O$b;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 7
    invoke-static {v0}, Lm3/O;->d(Lm3/O;)Lm3/O$b;

    move-result-object v5

    if-ne v5, v1, :cond_3

    invoke-virtual {v1}, Lm3/O$b;->b()Z

    move-result v5

    if-nez v5, :cond_1

    goto :goto_1

    .line 8
    :cond_1
    invoke-static {v0, v4}, Lm3/O;->g(Lm3/O;Lm3/O$b;)V

    .line 9
    invoke-virtual {v1}, Lm3/O$b;->a()Lt7/a;

    move-result-object v5

    invoke-virtual {v2, v5}, Lm3/O$c;->e(Lt7/a;)V

    .line 10
    invoke-virtual {v1, v4}, Lm3/O$b;->d(Lt7/a;)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_2

    .line 11
    :cond_2
    :goto_0
    invoke-virtual {v2, v3}, Lm3/O$c;->f(Z)V

    .line 12
    invoke-virtual {v2}, Lm3/O$c;->a()Lt7/a;

    move-result-object v1

    invoke-virtual {v2, v4}, Lm3/O$c;->e(Lt7/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v4, v1

    .line 13
    :cond_3
    :goto_1
    invoke-static {v0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    move-result-object v0

    invoke-virtual {v0}, Lm3/w;->d()V

    if-nez v4, :cond_4

    return-void

    .line 14
    :cond_4
    iget-object v0, p0, Lm3/O$e;->e:Lm3/O;

    iget-object v1, p0, Lm3/O$e;->i:Lm3/O$c;

    invoke-static {v0, v1, v4}, Lm3/O;->f(Lm3/O;Lm3/O$c;Lt7/a;)V

    return-void

    .line 15
    :goto_2
    invoke-static {v0}, Lm3/O;->c(Lm3/O;)Lm3/w;

    move-result-object v0

    invoke-virtual {v0}, Lm3/w;->d()V

    throw v1
.end method
