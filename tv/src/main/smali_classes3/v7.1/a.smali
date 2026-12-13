.class public final Lv7/a;
.super LI7/O;
.source "CapturedTypeConstructor.kt"

# interfaces
.implements LM7/d;


# instance fields
.field public final i:LI7/l0;

.field public final j:Lv7/b;

.field public final k:Z

.field public final l:LI7/d0;


# direct methods
.method public constructor <init>(LI7/l0;Lv7/b;ZLI7/d0;)V
    .locals 1

    const-string v0, "typeProjection"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "constructor"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "attributes"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, LI7/O;-><init>()V

    .line 5
    iput-object p1, p0, Lv7/a;->i:LI7/l0;

    .line 6
    iput-object p2, p0, Lv7/a;->j:Lv7/b;

    .line 7
    iput-boolean p3, p0, Lv7/a;->k:Z

    .line 8
    iput-object p4, p0, Lv7/a;->l:LI7/d0;

    return-void
.end method

.method public synthetic constructor <init>(LI7/l0;Lv7/b;ZLI7/d0;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    .line 1
    new-instance p2, Lv7/c;

    invoke-direct {p2, p1}, Lv7/c;-><init>(LI7/l0;)V

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    .line 2
    sget-object p4, LI7/d0;->i:LI7/d0$a;

    invoke-virtual {p4}, LI7/d0$a;->i()LI7/d0;

    move-result-object p4

    .line 3
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lv7/a;-><init>(LI7/l0;Lv7/b;ZLI7/d0;)V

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
    iget-object v0, p0, Lv7/a;->l:LI7/d0;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic J0()LI7/h0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv7/a;->S0()Lv7/b;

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
    iget-boolean v0, p0, Lv7/a;->k:Z

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic L0(LJ7/g;)LI7/G;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lv7/a;->U0(LJ7/g;)Lv7/a;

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
    invoke-virtual {p0, p1}, Lv7/a;->T0(Z)Lv7/a;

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
    invoke-virtual {p0, p1}, Lv7/a;->U0(LJ7/g;)Lv7/a;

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
    invoke-virtual {p0, p1}, Lv7/a;->R0(LI7/d0;)LI7/O;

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
    invoke-virtual {p0, p1}, Lv7/a;->T0(Z)Lv7/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public R0(LI7/d0;)LI7/O;
    .locals 4

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lv7/a;

    .line 7
    .line 8
    iget-object v1, p0, Lv7/a;->i:LI7/l0;

    .line 9
    .line 10
    invoke-virtual {p0}, Lv7/a;->S0()Lv7/b;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {p0}, Lv7/a;->K0()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    invoke-direct {v0, v1, v2, v3, p1}, Lv7/a;-><init>(LI7/l0;Lv7/b;ZLI7/d0;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public S0()Lv7/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/a;->j:Lv7/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public T0(Z)Lv7/a;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lv7/a;->K0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Lv7/a;

    .line 9
    .line 10
    iget-object v1, p0, Lv7/a;->i:LI7/l0;

    .line 11
    .line 12
    invoke-virtual {p0}, Lv7/a;->S0()Lv7/b;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {p0}, Lv7/a;->I0()LI7/d0;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-direct {v0, v1, v2, p1, v3}, Lv7/a;-><init>(LI7/l0;Lv7/b;ZLI7/d0;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public U0(LJ7/g;)Lv7/a;
    .locals 4

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lv7/a;

    .line 7
    .line 8
    iget-object v1, p0, Lv7/a;->i:LI7/l0;

    .line 9
    .line 10
    invoke-interface {v1, p1}, LI7/l0;->p(LJ7/g;)LI7/l0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v1, "refine(...)"

    .line 15
    .line 16
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lv7/a;->S0()Lv7/b;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p0}, Lv7/a;->K0()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-virtual {p0}, Lv7/a;->I0()LI7/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-direct {v0, p1, v1, v2, v3}, Lv7/a;-><init>(LI7/l0;Lv7/b;ZLI7/d0;)V

    .line 32
    .line 33
    .line 34
    return-object v0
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

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Captured("

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lv7/a;->i:LI7/l0;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x29

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lv7/a;->K0()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    const-string v1, "?"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const-string v1, ""

    .line 31
    .line 32
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0
.end method
