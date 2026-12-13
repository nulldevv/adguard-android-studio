.class public final LG7/l;
.super Ljava/lang/Object;
.source "suspendFunctionTypes.kt"


# static fields
.field public static final a:LM7/y;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v8, LM7/y;

    .line 2
    .line 3
    new-instance v1, LM7/m;

    .line 4
    .line 5
    sget-object v0, LC8/k;->a:LC8/k;

    .line 6
    .line 7
    invoke-virtual {v0}, LC8/k;->i()LJ7/H;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v2, LG7/k;->q:Li8/c;

    .line 12
    .line 13
    invoke-direct {v1, v0, v2}, LM7/m;-><init>(LJ7/H;Li8/c;)V

    .line 14
    .line 15
    .line 16
    sget-object v2, LJ7/f;->INTERFACE:LJ7/f;

    .line 17
    .line 18
    sget-object v0, LG7/k;->t:Li8/c;

    .line 19
    .line 20
    invoke-virtual {v0}, Li8/c;->g()Li8/f;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    sget-object v6, LJ7/b0;->a:LJ7/b0;

    .line 25
    .line 26
    sget-object v9, Lz8/f;->e:Lz8/n;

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
    invoke-direct/range {v0 .. v7}, LM7/y;-><init>(LJ7/m;LJ7/f;ZZLi8/f;LJ7/b0;Lz8/n;)V

    .line 33
    .line 34
    .line 35
    sget-object v0, LJ7/E;->ABSTRACT:LJ7/E;

    .line 36
    .line 37
    invoke-virtual {v8, v0}, LM7/y;->J0(LJ7/E;)V

    .line 38
    .line 39
    .line 40
    sget-object v0, LJ7/t;->e:LJ7/u;

    .line 41
    .line 42
    invoke-virtual {v8, v0}, LM7/y;->L0(LJ7/u;)V

    .line 43
    .line 44
    .line 45
    sget-object v0, LK7/g;->a:LK7/g$a;

    .line 46
    .line 47
    invoke-virtual {v0}, LK7/g$a;->b()LK7/g;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    sget-object v3, LA8/x0;->IN_VARIANCE:LA8/x0;

    .line 52
    .line 53
    const-string v0, "T"

    .line 54
    .line 55
    invoke-static {v0}, Li8/f;->j(Ljava/lang/String;)Li8/f;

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
    invoke-static/range {v0 .. v6}, LM7/K;->O0(LJ7/m;LK7/g;ZLA8/x0;Li8/f;ILz8/n;)LJ7/g0;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v8, v0}, LM7/y;->K0(Ljava/util/List;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v8}, LM7/y;->H0()V

    .line 75
    .line 76
    .line 77
    sput-object v8, LG7/l;->a:LM7/y;

    .line 78
    .line 79
    return-void
.end method

.method public static final a(LA8/G;)LA8/O;
    .locals 13

    .line 1
    const-string v0, "suspendFunType"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, LG7/g;->r(LA8/G;)Z

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, LF8/a;->i(LA8/G;)LG7/h;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, LA8/G;->getAnnotations()LK7/g;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {p0}, LG7/g;->k(LA8/G;)LA8/G;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-static {p0}, LG7/g;->e(LA8/G;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-static {p0}, LG7/g;->m(LA8/G;)Ljava/util/List;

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
    invoke-static {v0, v6}, Lf7/q;->x(Ljava/lang/Iterable;I)I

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
    check-cast v6, LA8/l0;

    .line 55
    .line 56
    invoke-interface {v6}, LA8/l0;->getType()LA8/G;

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
    sget-object v0, LA8/d0;->i:LA8/d0$a;

    .line 65
    .line 66
    invoke-virtual {v0}, LA8/d0$a;->i()LA8/d0;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    sget-object v0, LG7/l;->a:LM7/y;

    .line 71
    .line 72
    invoke-virtual {v0}, LM7/y;->h()LA8/h0;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    const-string v0, "getTypeConstructor(...)"

    .line 77
    .line 78
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-static {p0}, LG7/g;->l(LA8/G;)LA8/G;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {v0}, LF8/a;->a(LA8/G;)LA8/l0;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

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
    invoke-static/range {v6 .. v12}, LA8/H;->j(LA8/d0;LA8/h0;Ljava/util/List;ZLB8/g;ILjava/lang/Object;)LA8/O;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-static {v5, v0}, Lf7/q;->I0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-static {p0}, LF8/a;->i(LA8/G;)LG7/h;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, LG7/h;->I()LA8/O;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    const-string v0, "getNullableAnyType(...)"

    .line 115
    .line 116
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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
    invoke-static/range {v1 .. v10}, LG7/g;->c(LG7/h;LK7/g;LA8/G;Ljava/util/List;Ljava/util/List;Ljava/util/List;LA8/G;ZILjava/lang/Object;)LA8/O;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {p0}, LA8/G;->K0()Z

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    invoke-virtual {v0, p0}, LA8/O;->Q0(Z)LA8/O;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    return-object p0
.end method
