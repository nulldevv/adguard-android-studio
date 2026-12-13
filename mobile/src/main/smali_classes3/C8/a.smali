.class public final LC8/a;
.super LM7/h;
.source "ErrorClassDescriptor.kt"


# direct methods
.method public constructor <init>(Li8/f;)V
    .locals 12

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LC8/k;->a:LC8/k;

    .line 7
    .line 8
    invoke-virtual {v0}, LC8/k;->i()LJ7/H;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    sget-object v4, LJ7/E;->OPEN:LJ7/E;

    .line 13
    .line 14
    sget-object v5, LJ7/f;->CLASS:LJ7/f;

    .line 15
    .line 16
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    sget-object v10, LJ7/b0;->a:LJ7/b0;

    .line 21
    .line 22
    const/4 v8, 0x0

    .line 23
    sget-object v9, Lz8/f;->e:Lz8/n;

    .line 24
    .line 25
    move-object v1, p0

    .line 26
    move-object v3, p1

    .line 27
    move-object v7, v10

    .line 28
    invoke-direct/range {v1 .. v9}, LM7/h;-><init>(LJ7/m;Li8/f;LJ7/E;LJ7/f;Ljava/util/Collection;LJ7/b0;ZLz8/n;)V

    .line 29
    .line 30
    .line 31
    sget-object p1, LK7/g;->a:LK7/g$a;

    .line 32
    .line 33
    invoke-virtual {p1}, LK7/g$a;->b()LK7/g;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-static {p0, p1, v1, v10}, LM7/f;->k1(LJ7/e;LK7/g;ZLJ7/b0;)LM7/f;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    sget-object v2, LJ7/t;->d:LJ7/u;

    .line 47
    .line 48
    invoke-virtual {p1, v1, v2}, LM7/f;->n1(Ljava/util/List;LJ7/u;)LM7/f;

    .line 49
    .line 50
    .line 51
    const-string v1, "apply(...)"

    .line 52
    .line 53
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sget-object v1, LC8/g;->SCOPE_FOR_ERROR_CLASS:LC8/g;

    .line 57
    .line 58
    invoke-virtual {p1}, LM7/j;->getName()Li8/f;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2}, Li8/f;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    const-string v3, "toString(...)"

    .line 67
    .line 68
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string v3, ""

    .line 72
    .line 73
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-static {v1, v2}, LC8/k;->b(LC8/g;[Ljava/lang/String;)LC8/f;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    new-instance v2, LC8/h;

    .line 82
    .line 83
    sget-object v6, LC8/j;->ERROR_CLASS:LC8/j;

    .line 84
    .line 85
    const/4 v3, 0x0

    .line 86
    new-array v4, v3, [Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v0, v6, v4}, LC8/k;->e(LC8/j;[Ljava/lang/String;)LC8/i;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    new-array v9, v3, [Ljava/lang/String;

    .line 93
    .line 94
    const/16 v10, 0x18

    .line 95
    .line 96
    const/4 v11, 0x0

    .line 97
    const/4 v7, 0x0

    .line 98
    move-object v3, v2

    .line 99
    move-object v5, v1

    .line 100
    invoke-direct/range {v3 .. v11}, LC8/h;-><init>(LA8/h0;Lt8/h;LC8/j;Ljava/util/List;Z[Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v2}, LM7/p;->d1(LA8/G;)V

    .line 104
    .line 105
    .line 106
    invoke-static {p1}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {p0, v1, v0, p1}, LM7/h;->H0(Lt8/h;Ljava/util/Set;LJ7/d;)V

    .line 111
    .line 112
    .line 113
    return-void
.end method


# virtual methods
.method public G(LA8/o0;LB8/g;)Lt8/h;
    .locals 2

    .line 1
    const-string v0, "typeSubstitution"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "kotlinTypeRefiner"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p2, LC8/g;->SCOPE_FOR_ERROR_CLASS:LC8/g;

    .line 12
    .line 13
    invoke-virtual {p0}, LM7/a;->getName()Li8/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Li8/f;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "toString(...)"

    .line 22
    .line 23
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    filled-new-array {v0, p1}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {p2, p1}, LC8/k;->b(LC8/g;[Ljava/lang/String;)LC8/f;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public G0(LA8/q0;)LJ7/e;
    .locals 1

    .line 1
    const-string v0, "substitutor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public bridge synthetic c(LA8/q0;)LJ7/n;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LC8/a;->G0(LA8/q0;)LJ7/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, LM7/a;->getName()Li8/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Li8/f;->d()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "asString(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
