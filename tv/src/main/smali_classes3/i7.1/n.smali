.class public final Li7/n;
.super Li7/a;
.source "signatureEnhancement.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Li7/a<",
        "LS6/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LS6/a;

.field public final b:Z

.field public final c:Ld7/g;

.field public final d:La7/b;

.field public final e:Z


# direct methods
.method public constructor <init>(LS6/a;ZLd7/g;La7/b;Z)V
    .locals 1

    const-string v0, "containerContext"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "containerApplicabilityType"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Li7/a;-><init>()V

    .line 3
    iput-object p1, p0, Li7/n;->a:LS6/a;

    .line 4
    iput-boolean p2, p0, Li7/n;->b:Z

    .line 5
    iput-object p3, p0, Li7/n;->c:Ld7/g;

    .line 6
    iput-object p4, p0, Li7/n;->d:La7/b;

    .line 7
    iput-boolean p5, p0, Li7/n;->e:Z

    return-void
.end method

.method public synthetic constructor <init>(LS6/a;ZLd7/g;La7/b;ZILkotlin/jvm/internal/h;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    const/4 p5, 0x0

    :cond_0
    move v5, p5

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 1
    invoke-direct/range {v0 .. v5}, Li7/n;-><init>(LS6/a;ZLd7/g;La7/b;Z)V

    return-void
.end method


# virtual methods
.method public A(LM7/i;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, LI7/G;

    .line 7
    .line 8
    invoke-virtual {p1}, LI7/G;->M0()LI7/w0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    instance-of p1, p1, Li7/g;

    .line 13
    .line 14
    return p1
.end method

.method public D(LS6/c;LM7/i;)Z
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lc7/g;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, Lc7/g;

    .line 12
    .line 13
    invoke-interface {v0}, Lc7/g;->k()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    :cond_0
    instance-of v0, p1, Le7/e;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Li7/n;->p()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    move-object v0, p1

    .line 30
    check-cast v0, Le7/e;

    .line 31
    .line 32
    invoke-virtual {v0}, Le7/e;->j()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Li7/n;->m()La7/b;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sget-object v1, La7/b;->TYPE_PARAMETER_BOUNDS:La7/b;

    .line 43
    .line 44
    if-eq v0, v1, :cond_2

    .line 45
    .line 46
    :cond_1
    if-eqz p2, :cond_3

    .line 47
    .line 48
    check-cast p2, LI7/G;

    .line 49
    .line 50
    invoke-static {p2}, LO6/h;->q0(LI7/G;)Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-eqz p2, :cond_3

    .line 55
    .line 56
    invoke-virtual {p0}, Li7/n;->E()La7/d;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p2, p1}, La7/a;->m(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    iget-object p1, p0, Li7/n;->c:Ld7/g;

    .line 67
    .line 68
    invoke-virtual {p1}, Ld7/g;->a()Ld7/b;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Ld7/b;->q()Ld7/c;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-interface {p1}, Ld7/c;->c()Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-nez p1, :cond_3

    .line 81
    .line 82
    :cond_2
    const/4 p1, 0x1

    .line 83
    goto :goto_0

    .line 84
    :cond_3
    const/4 p1, 0x0

    .line 85
    :goto_0
    return p1
.end method

.method public E()La7/d;
    .locals 1

    .line 1
    iget-object v0, p0, Li7/n;->c:Ld7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld7/g;->a()Ld7/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ld7/b;->a()La7/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public F(LM7/i;)LI7/G;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, LI7/G;

    .line 7
    .line 8
    invoke-static {p1}, LI7/v0;->a(LI7/G;)LI7/G;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public G()LM7/q;
    .locals 1

    .line 1
    sget-object v0, LJ7/q;->a:LJ7/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic h(Ljava/lang/Object;LM7/i;)Z
    .locals 0

    .line 1
    check-cast p1, LS6/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Li7/n;->D(LS6/c;LM7/i;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic i()La7/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Li7/n;->E()La7/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public j(LM7/i;)Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM7/i;",
            ")",
            "Ljava/lang/Iterable<",
            "LS6/c;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, LI7/G;

    .line 7
    .line 8
    invoke-virtual {p1}, LI7/G;->getAnnotations()LS6/g;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public l()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "LS6/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li7/n;->a:LS6/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LS6/a;->getAnnotations()LS6/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    return-object v0
.end method

.method public m()La7/b;
    .locals 1

    .line 1
    iget-object v0, p0, Li7/n;->d:La7/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()La7/y;
    .locals 1

    .line 1
    iget-object v0, p0, Li7/n;->c:Ld7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld7/g;->b()La7/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Li7/n;->a:LS6/a;

    .line 2
    .line 3
    instance-of v1, v0, LR6/k0;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LR6/k0;

    .line 8
    .line 9
    invoke-interface {v0}, LR6/k0;->g0()LI7/G;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    return v0
.end method

.method public p()Z
    .locals 1

    .line 1
    iget-object v0, p0, Li7/n;->c:Ld7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld7/g;->a()Ld7/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ld7/b;->q()Ld7/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ld7/c;->d()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public bridge synthetic q(LM7/i;)LM7/i;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Li7/n;->F(LM7/i;)LI7/G;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public s(LM7/i;)Lq7/d;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, LI7/G;

    .line 7
    .line 8
    invoke-static {p1}, LI7/t0;->f(LI7/G;)LR6/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lu7/f;->m(LR6/m;)Lq7/d;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    return-object p1
.end method

.method public u()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Li7/n;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic v()LM7/o;
    .locals 1

    .line 1
    invoke-virtual {p0}, Li7/n;->G()LM7/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public w(LM7/i;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, LI7/G;

    .line 7
    .line 8
    invoke-static {p1}, LO6/h;->d0(LI7/G;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public x()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Li7/n;->b:Z

    .line 2
    .line 3
    return v0
.end method

.method public y(LM7/i;LM7/i;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "other"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Li7/n;->c:Ld7/g;

    .line 12
    .line 13
    invoke-virtual {v0}, Ld7/g;->a()Ld7/b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ld7/b;->k()LJ7/l;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast p1, LI7/G;

    .line 22
    .line 23
    check-cast p2, LI7/G;

    .line 24
    .line 25
    invoke-interface {v0, p1, p2}, LJ7/e;->b(LI7/G;LI7/G;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public z(LM7/n;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of p1, p1, Le7/n;

    .line 7
    .line 8
    return p1
.end method
