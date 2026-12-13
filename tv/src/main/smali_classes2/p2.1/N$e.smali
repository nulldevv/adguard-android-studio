.class public final Lp2/N$e;
.super Lkotlin/jvm/internal/r;
.source "ThrottleDebouncer.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp2/N;->r(Lp2/N$c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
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
.field public final synthetic e:Lp2/N;

.field public final synthetic i:Lp2/N$c;

.field public final synthetic j:Lkotlin/jvm/internal/D;


# direct methods
.method public constructor <init>(Lp2/N;Lp2/N$c;Lkotlin/jvm/internal/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp2/N$e;->e:Lp2/N;

    .line 2
    .line 3
    iput-object p2, p0, Lp2/N$e;->i:Lp2/N$c;

    .line 4
    .line 5
    iput-object p3, p0, Lp2/N$e;->j:Lkotlin/jvm/internal/D;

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
    invoke-virtual {p0}, Lp2/N$e;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, Lp2/N$e;->e:Lp2/N;

    iget-object v1, p0, Lp2/N$e;->j:Lkotlin/jvm/internal/D;

    iget-object v2, p0, Lp2/N$e;->i:Lp2/N$c;

    .line 3
    invoke-static {v0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    move-result-object v3

    invoke-virtual {v3}, Lp2/v;->b()V

    const/4 v3, 0x1

    .line 4
    :try_start_0
    iput-boolean v3, v1, Lkotlin/jvm/internal/D;->e:Z

    .line 5
    invoke-static {v0}, Lp2/N;->b(Lp2/N;)Lp2/N$c;

    move-result-object v1

    const/4 v4, 0x0

    if-eq v1, v2, :cond_0

    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {v2}, Lp2/N$c;->b()Lp2/N$b;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 7
    invoke-static {v0}, Lp2/N;->d(Lp2/N;)Lp2/N$b;

    move-result-object v5

    if-ne v5, v1, :cond_3

    invoke-virtual {v1}, Lp2/N$b;->b()Z

    move-result v5

    if-nez v5, :cond_1

    goto :goto_1

    .line 8
    :cond_1
    invoke-static {v0, v4}, Lp2/N;->g(Lp2/N;Lp2/N$b;)V

    .line 9
    invoke-virtual {v1}, Lp2/N$b;->a()LB6/a;

    move-result-object v5

    invoke-virtual {v2, v5}, Lp2/N$c;->e(LB6/a;)V

    .line 10
    invoke-virtual {v1, v4}, Lp2/N$b;->d(LB6/a;)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_2

    .line 11
    :cond_2
    :goto_0
    invoke-virtual {v2, v3}, Lp2/N$c;->f(Z)V

    .line 12
    invoke-virtual {v2}, Lp2/N$c;->a()LB6/a;

    move-result-object v1

    invoke-virtual {v2, v4}, Lp2/N$c;->e(LB6/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v4, v1

    .line 13
    :cond_3
    :goto_1
    invoke-static {v0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    move-result-object v0

    invoke-virtual {v0}, Lp2/v;->d()V

    if-nez v4, :cond_4

    return-void

    .line 14
    :cond_4
    iget-object v0, p0, Lp2/N$e;->e:Lp2/N;

    iget-object v1, p0, Lp2/N$e;->i:Lp2/N$c;

    invoke-static {v0, v1, v4}, Lp2/N;->f(Lp2/N;Lp2/N$c;LB6/a;)V

    return-void

    .line 15
    :goto_2
    invoke-static {v0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    move-result-object v0

    invoke-virtual {v0}, Lp2/v;->d()V

    throw v1
.end method
