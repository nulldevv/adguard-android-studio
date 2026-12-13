.class public final LK7/a;
.super LU6/h;
.source "ErrorClassDescriptor.kt"


# direct methods
.method public constructor <init>(Lq7/f;)V
    .locals 12

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LK7/k;->a:LK7/k;

    .line 7
    .line 8
    invoke-virtual {v0}, LK7/k;->i()LR6/H;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    sget-object v4, LR6/E;->OPEN:LR6/E;

    .line 13
    .line 14
    sget-object v5, LR6/f;->CLASS:LR6/f;

    .line 15
    .line 16
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    sget-object v10, LR6/b0;->a:LR6/b0;

    .line 21
    .line 22
    const/4 v8, 0x0

    .line 23
    sget-object v9, LH7/f;->e:LH7/n;

    .line 24
    .line 25
    move-object v1, p0

    .line 26
    move-object v3, p1

    .line 27
    move-object v7, v10

    .line 28
    invoke-direct/range {v1 .. v9}, LU6/h;-><init>(LR6/m;Lq7/f;LR6/E;LR6/f;Ljava/util/Collection;LR6/b0;ZLH7/n;)V

    .line 29
    .line 30
    .line 31
    sget-object p1, LS6/g;->b:LS6/g$a;

    .line 32
    .line 33
    invoke-virtual {p1}, LS6/g$a;->b()LS6/g;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-static {p0, p1, v1, v10}, LU6/f;->k1(LR6/e;LS6/g;ZLR6/b0;)LU6/f;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    sget-object v2, LR6/t;->d:LR6/u;

    .line 47
    .line 48
    invoke-virtual {p1, v1, v2}, LU6/f;->n1(Ljava/util/List;LR6/u;)LU6/f;

    .line 49
    .line 50
    .line 51
    const-string v1, "apply(...)"

    .line 52
    .line 53
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sget-object v1, LK7/g;->SCOPE_FOR_ERROR_CLASS:LK7/g;

    .line 57
    .line 58
    invoke-virtual {p1}, LU6/j;->getName()Lq7/f;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2}, Lq7/f;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    const-string v3, "toString(...)"

    .line 67
    .line 68
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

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
    invoke-static {v1, v2}, LK7/k;->b(LK7/g;[Ljava/lang/String;)LK7/f;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    new-instance v2, LK7/h;

    .line 82
    .line 83
    sget-object v6, LK7/j;->ERROR_CLASS:LK7/j;

    .line 84
    .line 85
    const/4 v3, 0x0

    .line 86
    new-array v4, v3, [Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v0, v6, v4}, LK7/k;->e(LK7/j;[Ljava/lang/String;)LK7/i;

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
    invoke-direct/range {v3 .. v11}, LK7/h;-><init>(LI7/h0;LB7/h;LK7/j;Ljava/util/List;Z[Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v2}, LU6/p;->d1(LI7/G;)V

    .line 104
    .line 105
    .line 106
    invoke-static {p1}, Ln6/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {p0, v1, v0, p1}, LU6/h;->H0(LB7/h;Ljava/util/Set;LR6/d;)V

    .line 111
    .line 112
    .line 113
    return-void
.end method


# virtual methods
.method public E(LI7/o0;LJ7/g;)LB7/h;
    .locals 2

    .line 1
    const-string v0, "typeSubstitution"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "kotlinTypeRefiner"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p2, LK7/g;->SCOPE_FOR_ERROR_CLASS:LK7/g;

    .line 12
    .line 13
    invoke-virtual {p0}, LU6/a;->getName()Lq7/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lq7/f;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "toString(...)"

    .line 22
    .line 23
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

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
    invoke-static {p2, p1}, LK7/k;->b(LK7/g;[Ljava/lang/String;)LK7/f;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public G0(LI7/q0;)LR6/e;
    .locals 1

    .line 1
    const-string v0, "substitutor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public bridge synthetic c(LI7/q0;)LR6/n;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LK7/a;->G0(LI7/q0;)LR6/e;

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
    invoke-virtual {p0}, LU6/a;->getName()Lq7/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lq7/f;->e()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "asString(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
