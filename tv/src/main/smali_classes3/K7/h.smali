.class public final LK7/h;
.super LI7/O;
.source "ErrorType.kt"


# instance fields
.field public final i:LI7/h0;

.field public final j:LB7/h;

.field public final k:LK7/j;

.field public final l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LI7/l0;",
            ">;"
        }
    .end annotation
.end field

.field public final m:Z

.field public final n:[Ljava/lang/String;

.field public final o:Ljava/lang/String;


# direct methods
.method public varargs constructor <init>(LI7/h0;LB7/h;LK7/j;Ljava/util/List;Z[Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI7/h0;",
            "LB7/h;",
            "LK7/j;",
            "Ljava/util/List<",
            "+",
            "LI7/l0;",
            ">;Z[",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "constructor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "memberScope"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kind"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "arguments"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "formatParams"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, LI7/O;-><init>()V

    .line 4
    iput-object p1, p0, LK7/h;->i:LI7/h0;

    .line 5
    iput-object p2, p0, LK7/h;->j:LB7/h;

    .line 6
    iput-object p3, p0, LK7/h;->k:LK7/j;

    .line 7
    iput-object p4, p0, LK7/h;->l:Ljava/util/List;

    .line 8
    iput-boolean p5, p0, LK7/h;->m:Z

    .line 9
    iput-object p6, p0, LK7/h;->n:[Ljava/lang/String;

    .line 10
    sget-object p1, Lkotlin/jvm/internal/K;->a:Lkotlin/jvm/internal/K;

    invoke-virtual {p3}, LK7/j;->getDebugMessage()Ljava/lang/String;

    move-result-object p1

    array-length p2, p6

    invoke-static {p6, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    array-length p3, p2

    invoke-static {p2, p3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "format(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LK7/h;->o:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(LI7/h0;LB7/h;LK7/j;Ljava/util/List;Z[Ljava/lang/String;ILkotlin/jvm/internal/h;)V
    .locals 7

    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_0

    .line 1
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    move-result-object p4

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p7, 0x10

    if-eqz p4, :cond_1

    const/4 p5, 0x0

    :cond_1
    move v5, p5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v6, p6

    .line 2
    invoke-direct/range {v0 .. v6}, LK7/h;-><init>(LI7/h0;LB7/h;LK7/j;Ljava/util/List;Z[Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public H0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LI7/l0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK7/h;->l:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public I0()LI7/d0;
    .locals 1

    .line 1
    sget-object v0, LI7/d0;->i:LI7/d0$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LI7/d0$a;->i()LI7/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public J0()LI7/h0;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/h;->i:LI7/h0;

    .line 2
    .line 3
    return-object v0
.end method

.method public K0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LK7/h;->m:Z

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic L0(LJ7/g;)LI7/G;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LK7/h;->U0(LJ7/g;)LK7/h;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic N0(Z)LI7/w0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LK7/h;->Q0(Z)LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic O0(LJ7/g;)LI7/w0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LK7/h;->U0(LJ7/g;)LK7/h;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic P0(LI7/d0;)LI7/w0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LK7/h;->R0(LI7/d0;)LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public Q0(Z)LI7/O;
    .locals 8

    .line 1
    new-instance v7, LK7/h;

    .line 2
    .line 3
    invoke-virtual {p0}, LK7/h;->J0()LI7/h0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, LK7/h;->o()LB7/h;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, LK7/h;->k:LK7/j;

    .line 12
    .line 13
    invoke-virtual {p0}, LK7/h;->H0()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    iget-object v0, p0, LK7/h;->n:[Ljava/lang/String;

    .line 18
    .line 19
    array-length v5, v0

    .line 20
    invoke-static {v0, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    move-object v6, v0

    .line 25
    check-cast v6, [Ljava/lang/String;

    .line 26
    .line 27
    move-object v0, v7

    .line 28
    move v5, p1

    .line 29
    invoke-direct/range {v0 .. v6}, LK7/h;-><init>(LI7/h0;LB7/h;LK7/j;Ljava/util/List;Z[Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object v7
.end method

.method public R0(LI7/d0;)LI7/O;
    .locals 1

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final S0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/h;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final T0()LK7/j;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/h;->k:LK7/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public U0(LJ7/g;)LK7/h;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final V0(Ljava/util/List;)LK7/h;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LI7/l0;",
            ">;)",
            "LK7/h;"
        }
    .end annotation

    .line 1
    const-string v0, "newArguments"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LK7/h;

    .line 7
    .line 8
    invoke-virtual {p0}, LK7/h;->J0()LI7/h0;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p0}, LK7/h;->o()LB7/h;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    iget-object v4, p0, LK7/h;->k:LK7/j;

    .line 17
    .line 18
    invoke-virtual {p0}, LK7/h;->K0()Z

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    iget-object v1, p0, LK7/h;->n:[Ljava/lang/String;

    .line 23
    .line 24
    array-length v5, v1

    .line 25
    invoke-static {v1, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    move-object v7, v1

    .line 30
    check-cast v7, [Ljava/lang/String;

    .line 31
    .line 32
    move-object v1, v0

    .line 33
    move-object v5, p1

    .line 34
    invoke-direct/range {v1 .. v7}, LK7/h;-><init>(LI7/h0;LB7/h;LK7/j;Ljava/util/List;Z[Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method public o()LB7/h;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/h;->j:LB7/h;

    .line 2
    .line 3
    return-object v0
.end method
