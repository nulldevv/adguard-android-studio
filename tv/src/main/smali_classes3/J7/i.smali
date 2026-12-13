.class public final LJ7/i;
.super LI7/O;
.source "NewCapturedType.kt"

# interfaces
.implements LM7/d;


# instance fields
.field public final i:LM7/b;

.field public final j:LJ7/j;

.field public final k:LI7/w0;

.field public final l:LI7/d0;

.field public final m:Z

.field public final n:Z


# direct methods
.method public constructor <init>(LM7/b;LI7/w0;LI7/l0;LR6/g0;)V
    .locals 10

    const-string v0, "captureStatus"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "projection"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeParameter"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    new-instance v0, LJ7/j;

    const/4 v6, 0x6

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, v0

    move-object v2, p3

    move-object v5, p4

    invoke-direct/range {v1 .. v7}, LJ7/j;-><init>(LI7/l0;LB6/a;LJ7/j;LR6/g0;ILkotlin/jvm/internal/h;)V

    const/16 v8, 0x38

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, v0

    move-object v4, p2

    invoke-direct/range {v1 .. v9}, LJ7/i;-><init>(LM7/b;LJ7/j;LI7/w0;LI7/d0;ZZILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(LM7/b;LJ7/j;LI7/w0;LI7/d0;ZZ)V
    .locals 1

    const-string v0, "captureStatus"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "constructor"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "attributes"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, LI7/O;-><init>()V

    .line 4
    iput-object p1, p0, LJ7/i;->i:LM7/b;

    .line 5
    iput-object p2, p0, LJ7/i;->j:LJ7/j;

    .line 6
    iput-object p3, p0, LJ7/i;->k:LI7/w0;

    .line 7
    iput-object p4, p0, LJ7/i;->l:LI7/d0;

    .line 8
    iput-boolean p5, p0, LJ7/i;->m:Z

    .line 9
    iput-boolean p6, p0, LJ7/i;->n:Z

    return-void
.end method

.method public synthetic constructor <init>(LM7/b;LJ7/j;LI7/w0;LI7/d0;ZZILkotlin/jvm/internal/h;)V
    .locals 7

    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_0

    .line 1
    sget-object p4, LI7/d0;->i:LI7/d0$a;

    invoke-virtual {p4}, LI7/d0$a;->i()LI7/d0;

    move-result-object p4

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p7, 0x10

    const/4 p8, 0x0

    if-eqz p4, :cond_1

    move v5, p8

    goto :goto_0

    :cond_1
    move v5, p5

    :goto_0
    and-int/lit8 p4, p7, 0x20

    if-eqz p4, :cond_2

    move v6, p8

    goto :goto_1

    :cond_2
    move v6, p6

    :goto_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    .line 2
    invoke-direct/range {v0 .. v6}, LJ7/i;-><init>(LM7/b;LJ7/j;LI7/w0;LI7/d0;ZZ)V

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
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public I0()LI7/d0;
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/i;->l:LI7/d0;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic J0()LI7/h0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ7/i;->T0()LJ7/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public K0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LJ7/i;->m:Z

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic L0(LJ7/g;)LI7/G;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ7/i;->X0(LJ7/g;)LJ7/i;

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
    invoke-virtual {p0, p1}, LJ7/i;->W0(Z)LJ7/i;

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
    invoke-virtual {p0, p1}, LJ7/i;->X0(LJ7/g;)LJ7/i;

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
    invoke-virtual {p0, p1}, LJ7/i;->R0(LI7/d0;)LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Q0(Z)LI7/O;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ7/i;->W0(Z)LJ7/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public R0(LI7/d0;)LI7/O;
    .locals 8

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LJ7/i;

    .line 7
    .line 8
    iget-object v2, p0, LJ7/i;->i:LM7/b;

    .line 9
    .line 10
    invoke-virtual {p0}, LJ7/i;->T0()LJ7/j;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    iget-object v4, p0, LJ7/i;->k:LI7/w0;

    .line 15
    .line 16
    invoke-virtual {p0}, LJ7/i;->K0()Z

    .line 17
    .line 18
    .line 19
    move-result v6

    .line 20
    iget-boolean v7, p0, LJ7/i;->n:Z

    .line 21
    .line 22
    move-object v1, v0

    .line 23
    move-object v5, p1

    .line 24
    invoke-direct/range {v1 .. v7}, LJ7/i;-><init>(LM7/b;LJ7/j;LI7/w0;LI7/d0;ZZ)V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method

.method public final S0()LM7/b;
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/i;->i:LM7/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public T0()LJ7/j;
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/i;->j:LJ7/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public final U0()LI7/w0;
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/i;->k:LI7/w0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final V0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LJ7/i;->n:Z

    .line 2
    .line 3
    return v0
.end method

.method public W0(Z)LJ7/i;
    .locals 10

    .line 1
    new-instance v9, LJ7/i;

    .line 2
    .line 3
    iget-object v1, p0, LJ7/i;->i:LM7/b;

    .line 4
    .line 5
    invoke-virtual {p0}, LJ7/i;->T0()LJ7/j;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v3, p0, LJ7/i;->k:LI7/w0;

    .line 10
    .line 11
    invoke-virtual {p0}, LJ7/i;->I0()LI7/d0;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    const/16 v7, 0x20

    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    move-object v0, v9

    .line 20
    move v5, p1

    .line 21
    invoke-direct/range {v0 .. v8}, LJ7/i;-><init>(LM7/b;LJ7/j;LI7/w0;LI7/d0;ZZILkotlin/jvm/internal/h;)V

    .line 22
    .line 23
    .line 24
    return-object v9
.end method

.method public X0(LJ7/g;)LJ7/i;
    .locals 10

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v2, p0, LJ7/i;->i:LM7/b;

    .line 7
    .line 8
    invoke-virtual {p0}, LJ7/i;->T0()LJ7/j;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, LJ7/j;->g(LJ7/g;)LJ7/j;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    iget-object v0, p0, LJ7/i;->k:LI7/w0;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1, v0}, LJ7/g;->h(LM7/i;)LI7/G;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, LI7/G;->M0()LI7/w0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    :goto_0
    move-object v4, p1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    goto :goto_0

    .line 32
    :goto_1
    invoke-virtual {p0}, LJ7/i;->I0()LI7/d0;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {p0}, LJ7/i;->K0()Z

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    new-instance p1, LJ7/i;

    .line 41
    .line 42
    const/4 v7, 0x0

    .line 43
    const/16 v8, 0x20

    .line 44
    .line 45
    const/4 v9, 0x0

    .line 46
    move-object v1, p1

    .line 47
    invoke-direct/range {v1 .. v9}, LJ7/i;-><init>(LM7/b;LJ7/j;LI7/w0;LI7/d0;ZZILkotlin/jvm/internal/h;)V

    .line 48
    .line 49
    .line 50
    return-object p1
.end method

.method public o()LB7/h;
    .locals 3

    .line 1
    sget-object v0, LK7/g;->CAPTURED_TYPE_SCOPE:LK7/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/String;

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-static {v0, v2, v1}, LK7/k;->a(LK7/g;Z[Ljava/lang/String;)LK7/f;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
