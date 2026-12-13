.class public final Lw7/n$b;
.super Lkotlin/jvm/internal/r;
.source "IntegerLiteralTypeConstructor.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw7/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/util/List<",
        "LI7/O;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lw7/n;


# direct methods
.method public constructor <init>(Lw7/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw7/n$b;->e:Lw7/n;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw7/n$b;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LI7/O;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lw7/n$b;->e:Lw7/n;

    invoke-virtual {v0}, Lw7/n;->n()LO6/h;

    move-result-object v0

    invoke-virtual {v0}, LO6/h;->x()LR6/e;

    move-result-object v0

    invoke-interface {v0}, LR6/e;->r()LI7/O;

    move-result-object v0

    const-string v1, "getDefaultType(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LI7/n0;

    sget-object v2, LI7/x0;->IN_VARIANCE:LI7/x0;

    iget-object v3, p0, Lw7/n$b;->e:Lw7/n;

    invoke-static {v3}, Lw7/n;->d(Lw7/n;)LI7/O;

    move-result-object v3

    invoke-direct {v1, v2, v3}, LI7/n0;-><init>(LI7/x0;LI7/G;)V

    invoke-static {v1}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-static {v0, v1, v2, v3, v2}, LI7/p0;->f(LI7/O;Ljava/util/List;LI7/d0;ILjava/lang/Object;)LI7/O;

    move-result-object v0

    filled-new-array {v0}, [LI7/O;

    move-result-object v0

    invoke-static {v0}, Ln6/q;->s([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lw7/n$b;->e:Lw7/n;

    invoke-static {v1}, Lw7/n;->f(Lw7/n;)Z

    move-result v1

    if-nez v1, :cond_0

    .line 4
    iget-object v1, p0, Lw7/n$b;->e:Lw7/n;

    invoke-virtual {v1}, Lw7/n;->n()LO6/h;

    move-result-object v1

    invoke-virtual {v1}, LO6/h;->L()LI7/O;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_0
    return-object v0
.end method
