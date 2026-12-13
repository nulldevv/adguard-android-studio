.class public final LC8/e;
.super Ljava/lang/Object;
.source "ErrorPropertyDescriptor.kt"

# interfaces
.implements LJ7/V;


# instance fields
.field public final synthetic e:LM7/C;


# direct methods
.method public constructor <init>()V
    .locals 21

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LC8/k;->a:LC8/k;

    .line 5
    .line 6
    invoke-virtual {v0}, LC8/k;->h()LC8/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    sget-object v2, LK7/g;->a:LK7/g$a;

    .line 11
    .line 12
    invoke-virtual {v2}, LK7/g$a;->b()LK7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    sget-object v3, LJ7/E;->OPEN:LJ7/E;

    .line 17
    .line 18
    sget-object v4, LJ7/t;->e:LJ7/u;

    .line 19
    .line 20
    sget-object v5, LC8/b;->ERROR_PROPERTY:LC8/b;

    .line 21
    .line 22
    invoke-virtual {v5}, LC8/b;->getDebugText()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-static {v5}, Li8/f;->m(Ljava/lang/String;)Li8/f;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    sget-object v7, LJ7/b$a;->DECLARATION:LJ7/b$a;

    .line 31
    .line 32
    sget-object v8, LJ7/b0;->a:LJ7/b0;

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
    invoke-static/range {v1 .. v14}, LM7/C;->L0(LJ7/m;LK7/g;LJ7/E;LJ7/u;ZLi8/f;LJ7/b$a;LJ7/b0;ZZZZZZ)LM7/C;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0}, LC8/k;->k()LA8/G;

    .line 46
    .line 47
    .line 48
    move-result-object v16

    .line 49
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v17

    .line 53
    const/16 v19, 0x0

    .line 54
    .line 55
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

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
    invoke-virtual/range {v15 .. v20}, LM7/C;->Y0(LA8/G;Ljava/util/List;LJ7/Y;LJ7/Y;Ljava/util/List;)V

    .line 63
    .line 64
    .line 65
    move-object/from16 v0, p0

    .line 66
    .line 67
    iput-object v1, v0, LC8/e;->e:LM7/C;

    .line 68
    .line 69
    return-void
.end method


# virtual methods
.method public C0(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LJ7/b;
    .locals 6

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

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
    invoke-virtual/range {v0 .. v5}, LM7/C;->K0(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LJ7/V;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public E()Z
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/M;->E()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public J()Z
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->J()Z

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
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->L()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public T()Lo8/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lo8/g<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/N;->T()Lo8/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public Z()LJ7/Y;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->Z()LJ7/Y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public a()LJ7/V;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    invoke-virtual {v0}, LM7/C;->a()LJ7/V;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LJ7/a;
    .locals 1

    .line 2
    invoke-virtual {p0}, LC8/e;->a()LJ7/V;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LJ7/b;
    .locals 1

    .line 3
    invoke-virtual {p0}, LC8/e;->a()LJ7/V;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LJ7/m;
    .locals 1

    .line 4
    invoke-virtual {p0}, LC8/e;->a()LJ7/V;

    move-result-object v0

    return-object v0
.end method

.method public b()LJ7/m;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/k;->b()LJ7/m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c(LA8/q0;)LJ7/V;
    .locals 1

    .line 1
    const-string v0, "substitutor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LC8/e;->e:LM7/C;

    invoke-virtual {v0, p1}, LM7/C;->c(LA8/q0;)LJ7/V;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic c(LA8/q0;)LJ7/n;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, LC8/e;->c(LA8/q0;)LJ7/V;

    move-result-object p1

    return-object p1
.end method

.method public c0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/N;->c0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public e()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "+",
            "LJ7/V;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->e()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public e0()LJ7/Y;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->e0()LJ7/Y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f0()LJ7/w;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->f0()LJ7/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getAnnotations()LK7/g;
    .locals 2

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LK7/b;->getAnnotations()LK7/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "<get-annotations>(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public getGetter()LJ7/W;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->O0()LM7/D;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getName()Li8/f;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/j;->getName()Li8/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getReturnType()LA8/G;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->getReturnType()LA8/G;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSetter()LJ7/X;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->getSetter()LJ7/X;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSource()LJ7/b0;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/k;->getSource()LJ7/b0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getType()LA8/G;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/M;->getType()LA8/G;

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
            "LJ7/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->getTypeParameters()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getVisibility()LJ7/u;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->getVisibility()LJ7/u;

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
            "LJ7/k0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/M;->i()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i0()LJ7/w;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->i0()LJ7/w;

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
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->isConst()Z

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
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->isExternal()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j()LJ7/b$a;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->j()LJ7/b$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public j0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/Y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->j0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k()LJ7/E;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->k()LJ7/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->k0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public p0(LJ7/o;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "LJ7/o<",
            "TR;TD;>;TD;)TR;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LM7/C;->p0(LJ7/o;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public r0(Ljava/util/Collection;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "LJ7/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "overriddenDescriptors"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LM7/C;->r0(Ljava/util/Collection;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public u()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/U;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->u()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public v(LJ7/a$a;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "LJ7/a$a<",
            "TV;>;)TV;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LM7/C;->v(LJ7/a$a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public y0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LC8/e;->e:LM7/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LM7/C;->y0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
