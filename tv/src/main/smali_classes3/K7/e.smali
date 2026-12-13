.class public final LK7/e;
.super Ljava/lang/Object;
.source "ErrorPropertyDescriptor.kt"

# interfaces
.implements LR6/V;


# instance fields
.field public final synthetic e:LU6/C;


# direct methods
.method public constructor <init>()V
    .locals 21

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LK7/k;->a:LK7/k;

    .line 5
    .line 6
    invoke-virtual {v0}, LK7/k;->h()LK7/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    sget-object v2, LS6/g;->b:LS6/g$a;

    .line 11
    .line 12
    invoke-virtual {v2}, LS6/g$a;->b()LS6/g;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    sget-object v3, LR6/E;->OPEN:LR6/E;

    .line 17
    .line 18
    sget-object v4, LR6/t;->e:LR6/u;

    .line 19
    .line 20
    sget-object v5, LK7/b;->ERROR_PROPERTY:LK7/b;

    .line 21
    .line 22
    invoke-virtual {v5}, LK7/b;->getDebugText()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-static {v5}, Lq7/f;->m(Ljava/lang/String;)Lq7/f;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    sget-object v7, LR6/b$a;->DECLARATION:LR6/b$a;

    .line 31
    .line 32
    sget-object v8, LR6/b0;->a:LR6/b0;

    .line 33
    .line 34
    const/4 v13, 0x0

    .line 35
    const/4 v14, 0x0

    .line 36
    const/4 v5, 0x1

    .line 37
    const/4 v9, 0x0

    .line 38
    const/4 v10, 0x0

    .line 39
    const/4 v11, 0x0

    .line 40
    const/4 v12, 0x0

    .line 41
    invoke-static/range {v1 .. v14}, LU6/C;->L0(LR6/m;LS6/g;LR6/E;LR6/u;ZLq7/f;LR6/b$a;LR6/b0;ZZZZZZ)LU6/C;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0}, LK7/k;->k()LI7/G;

    .line 46
    .line 47
    .line 48
    move-result-object v16

    .line 49
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v17

    .line 53
    const/16 v19, 0x0

    .line 54
    .line 55
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v20

    .line 59
    const/16 v18, 0x0

    .line 60
    .line 61
    move-object v15, v1

    .line 62
    invoke-virtual/range {v15 .. v20}, LU6/C;->Y0(LI7/G;Ljava/util/List;LR6/Y;LR6/Y;Ljava/util/List;)V

    .line 63
    .line 64
    .line 65
    move-object/from16 v0, p0

    .line 66
    .line 67
    iput-object v1, v0, LK7/e;->e:LU6/C;

    .line 68
    .line 69
    return-void
.end method


# virtual methods
.method public C()Z
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/M;->C()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public C0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->C0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public I()Z
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->I()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public L()Z
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->L()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "LR6/o<",
            "TR;TD;>;TD;)TR;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LU6/C;->N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public U()Lw7/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lw7/g<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/N;->U()Lw7/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public W(LR6/a$a;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "LR6/a$a<",
            "TV;>;)TV;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LU6/C;->W(LR6/a$a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public a()LR6/V;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    invoke-virtual {v0}, LU6/C;->a()LR6/V;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LR6/a;
    .locals 1

    .line 2
    invoke-virtual {p0}, LK7/e;->a()LR6/V;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LR6/b;
    .locals 1

    .line 3
    invoke-virtual {p0}, LK7/e;->a()LR6/V;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LR6/m;
    .locals 1

    .line 4
    invoke-virtual {p0}, LK7/e;->a()LR6/V;

    move-result-object v0

    return-object v0
.end method

.method public b()LR6/m;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/k;->b()LR6/m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b0()LR6/Y;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->b0()LR6/Y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c(LI7/q0;)LR6/V;
    .locals 1

    .line 1
    const-string v0, "substitutor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LK7/e;->e:LU6/C;

    invoke-virtual {v0, p1}, LU6/C;->c(LI7/q0;)LR6/V;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic c(LI7/q0;)LR6/n;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, LK7/e;->c(LI7/q0;)LR6/V;

    move-result-object p1

    return-object p1
.end method

.method public e()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "+",
            "LR6/V;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->e()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/N;->f0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getAnnotations()LS6/g;
    .locals 2

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LS6/b;->getAnnotations()LS6/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "<get-annotations>(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public getGetter()LR6/W;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->O0()LU6/D;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getName()Lq7/f;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/j;->getName()Lq7/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getReturnType()LI7/G;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->getReturnType()LI7/G;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSetter()LR6/X;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->getSetter()LR6/X;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSource()LR6/b0;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/k;->getSource()LR6/b0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getType()LI7/G;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/M;->getType()LI7/G;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getTypeParameters()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->getTypeParameters()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getVisibility()LR6/u;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->getVisibility()LR6/u;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public h0()LR6/Y;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->h0()LR6/Y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/k0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/M;->i()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i0()LR6/w;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->i0()LR6/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public isConst()Z
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->isConst()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isExternal()Z
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->isExternal()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j()LR6/b$a;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->j()LR6/b$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k()LR6/E;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->k()LR6/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public l0()LR6/w;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->l0()LR6/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public m0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/Y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->m0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->o0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public t0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/b;
    .locals 6

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move v5, p5

    .line 8
    invoke-virtual/range {v0 .. v5}, LU6/C;->K0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/V;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public u()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/U;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/C;->u()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public v0(Ljava/util/Collection;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "LR6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "overriddenDescriptors"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LK7/e;->e:LU6/C;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LU6/C;->v0(Ljava/util/Collection;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
