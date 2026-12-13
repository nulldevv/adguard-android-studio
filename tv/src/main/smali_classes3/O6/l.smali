.class public final LO6/l;
.super Ljava/lang/Object;
.source "suspendFunctionTypes.kt"


# static fields
.field public static final a:LU6/y;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v8, LU6/y;

    .line 2
    .line 3
    new-instance v1, LU6/m;

    .line 4
    .line 5
    sget-object v0, LK7/k;->a:LK7/k;

    .line 6
    .line 7
    invoke-virtual {v0}, LK7/k;->i()LR6/H;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v2, LO6/k;->q:Lq7/c;

    .line 12
    .line 13
    invoke-direct {v1, v0, v2}, LU6/m;-><init>(LR6/H;Lq7/c;)V

    .line 14
    .line 15
    .line 16
    sget-object v2, LR6/f;->INTERFACE:LR6/f;

    .line 17
    .line 18
    sget-object v0, LO6/k;->t:Lq7/c;

    .line 19
    .line 20
    invoke-virtual {v0}, Lq7/c;->g()Lq7/f;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    sget-object v6, LR6/b0;->a:LR6/b0;

    .line 25
    .line 26
    sget-object v9, LH7/f;->e:LH7/n;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    move-object v0, v8

    .line 31
    move-object v7, v9

    .line 32
    invoke-direct/range {v0 .. v7}, LU6/y;-><init>(LR6/m;LR6/f;ZZLq7/f;LR6/b0;LH7/n;)V

    .line 33
    .line 34
    .line 35
    sget-object v0, LR6/E;->ABSTRACT:LR6/E;

    .line 36
    .line 37
    invoke-virtual {v8, v0}, LU6/y;->J0(LR6/E;)V

    .line 38
    .line 39
    .line 40
    sget-object v0, LR6/t;->e:LR6/u;

    .line 41
    .line 42
    invoke-virtual {v8, v0}, LU6/y;->L0(LR6/u;)V

    .line 43
    .line 44
    .line 45
    sget-object v0, LS6/g;->b:LS6/g$a;

    .line 46
    .line 47
    invoke-virtual {v0}, LS6/g$a;->b()LS6/g;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    sget-object v3, LI7/x0;->IN_VARIANCE:LI7/x0;

    .line 52
    .line 53
    const-string v0, "T"

    .line 54
    .line 55
    invoke-static {v0}, Lq7/f;->j(Ljava/lang/String;)Lq7/f;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    const/4 v5, 0x0

    .line 60
    const/4 v2, 0x0

    .line 61
    move-object v0, v8

    .line 62
    move-object v6, v9

    .line 63
    invoke-static/range {v0 .. v6}, LU6/K;->O0(LR6/m;LS6/g;ZLI7/x0;Lq7/f;ILH7/n;)LR6/g0;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v8, v0}, LU6/y;->K0(Ljava/util/List;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v8}, LU6/y;->H0()V

    .line 75
    .line 76
    .line 77
    sput-object v8, LO6/l;->a:LU6/y;

    .line 78
    .line 79
    return-void
.end method

.method public static final a(LI7/G;)LI7/O;
    .locals 13

    .line 1
    const-string v0, "suspendFunType"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, LO6/g;->r(LI7/G;)Z

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, LN7/a;->i(LI7/G;)LO6/h;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, LI7/G;->getAnnotations()LS6/g;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {p0}, LO6/g;->k(LI7/G;)LI7/G;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-static {p0}, LO6/g;->e(LI7/G;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-static {p0}, LO6/g;->m(LI7/G;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v5, Ljava/util/ArrayList;

    .line 30
    .line 31
    const/16 v6, 0xa

    .line 32
    .line 33
    invoke-static {v0, v6}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-eqz v6, :cond_0

    .line 49
    .line 50
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    check-cast v6, LI7/l0;

    .line 55
    .line 56
    invoke-interface {v6}, LI7/l0;->getType()LI7/G;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    invoke-interface {v5, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    sget-object v0, LI7/d0;->i:LI7/d0$a;

    .line 65
    .line 66
    invoke-virtual {v0}, LI7/d0$a;->i()LI7/d0;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    sget-object v0, LO6/l;->a:LU6/y;

    .line 71
    .line 72
    invoke-virtual {v0}, LU6/y;->h()LI7/h0;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    const-string v0, "getTypeConstructor(...)"

    .line 77
    .line 78
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-static {p0}, LO6/g;->l(LI7/G;)LI7/G;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {v0}, LN7/a;->a(LI7/G;)LI7/l0;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {v0}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    const/16 v11, 0x10

    .line 94
    .line 95
    const/4 v12, 0x0

    .line 96
    const/4 v9, 0x0

    .line 97
    const/4 v10, 0x0

    .line 98
    invoke-static/range {v6 .. v12}, LI7/H;->j(LI7/d0;LI7/h0;Ljava/util/List;ZLJ7/g;ILjava/lang/Object;)LI7/O;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-static {v5, v0}, Ln6/q;->I0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-static {p0}, LN7/a;->i(LI7/G;)LO6/h;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, LO6/h;->I()LI7/O;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    const-string v0, "getNullableAnyType(...)"

    .line 115
    .line 116
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    const/16 v9, 0x80

    .line 120
    .line 121
    const/4 v6, 0x0

    .line 122
    const/4 v8, 0x0

    .line 123
    invoke-static/range {v1 .. v10}, LO6/g;->c(LO6/h;LS6/g;LI7/G;Ljava/util/List;Ljava/util/List;Ljava/util/List;LI7/G;ZILjava/lang/Object;)LI7/O;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {p0}, LI7/G;->K0()Z

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    invoke-virtual {v0, p0}, LI7/O;->Q0(Z)LI7/O;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    return-object p0
.end method
