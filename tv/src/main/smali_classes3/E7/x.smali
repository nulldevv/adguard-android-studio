.class public final LE7/x;
.super Ljava/lang/Object;
.source "MemberDeserializer.kt"


# instance fields
.field public final a:LE7/m;

.field public final b:LE7/e;


# direct methods
.method public constructor <init>(LE7/m;)V
    .locals 2

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LE7/x;->a:LE7/m;

    .line 10
    .line 11
    new-instance v0, LE7/e;

    .line 12
    .line 13
    invoke-virtual {p1}, LE7/m;->c()LE7/k;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, LE7/k;->q()LR6/H;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p1}, LE7/m;->c()LE7/k;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, LE7/k;->r()LR6/K;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-direct {v0, v1, p1}, LE7/e;-><init>(LR6/H;LR6/K;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, LE7/x;->b:LE7/e;

    .line 33
    .line 34
    return-void
.end method

.method public static final synthetic a(LE7/x;LR6/m;)LE7/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LE7/x;->c(LR6/m;)LE7/A;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(LE7/x;)LE7/m;
    .locals 0

    .line 1
    iget-object p0, p0, LE7/x;->a:LE7/m;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final c(LR6/m;)LE7/A;
    .locals 4

    .line 1
    instance-of v0, p1, LR6/L;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LE7/A$b;

    .line 6
    .line 7
    check-cast p1, LR6/L;

    .line 8
    .line 9
    invoke-interface {p1}, LR6/L;->d()Lq7/c;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v1, p0, LE7/x;->a:LE7/m;

    .line 14
    .line 15
    invoke-virtual {v1}, LE7/m;->g()Ln7/c;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p0, LE7/x;->a:LE7/m;

    .line 20
    .line 21
    invoke-virtual {v2}, LE7/m;->j()Ln7/g;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-object v3, p0, LE7/x;->a:LE7/m;

    .line 26
    .line 27
    invoke-virtual {v3}, LE7/m;->d()LG7/f;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-direct {v0, p1, v1, v2, v3}, LE7/A$b;-><init>(Lq7/c;Ln7/c;Ln7/g;LR6/b0;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    instance-of v0, p1, LG7/d;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    check-cast p1, LG7/d;

    .line 40
    .line 41
    invoke-virtual {p1}, LG7/d;->b1()LE7/A$a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 v0, 0x0

    .line 47
    :goto_0
    return-object v0
.end method

.method public final d(Ls7/q;ILE7/b;)LS6/g;
    .locals 2

    .line 1
    sget-object v0, Ln7/b;->c:Ln7/b$b;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    sget-object p1, LS6/g;->b:LS6/g$a;

    .line 14
    .line 15
    invoke-virtual {p1}, LS6/g$a;->b()LS6/g;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    new-instance p2, LG7/n;

    .line 21
    .line 22
    iget-object v0, p0, LE7/x;->a:LE7/m;

    .line 23
    .line 24
    invoke-virtual {v0}, LE7/m;->h()LH7/n;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, LE7/x$a;

    .line 29
    .line 30
    invoke-direct {v1, p0, p1, p3}, LE7/x$a;-><init>(LE7/x;Ls7/q;LE7/b;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {p2, v0, v1}, LG7/n;-><init>(LH7/n;LB6/a;)V

    .line 34
    .line 35
    .line 36
    return-object p2
.end method

.method public final e()LR6/Y;
    .locals 3

    .line 1
    iget-object v0, p0, LE7/x;->a:LE7/m;

    .line 2
    .line 3
    invoke-virtual {v0}, LE7/m;->e()LR6/m;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, LR6/e;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    check-cast v0, LR6/e;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v2

    .line 16
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, LR6/e;->F0()LR6/Y;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    :cond_1
    return-object v2
.end method

.method public final f(Ll7/n;Z)LS6/g;
    .locals 3

    .line 1
    sget-object v0, Ln7/b;->c:Ln7/b$b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ll7/n;->b0()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    sget-object p1, LS6/g;->b:LS6/g$a;

    .line 18
    .line 19
    invoke-virtual {p1}, LS6/g$a;->b()LS6/g;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    new-instance v0, LG7/n;

    .line 25
    .line 26
    iget-object v1, p0, LE7/x;->a:LE7/m;

    .line 27
    .line 28
    invoke-virtual {v1}, LE7/m;->h()LH7/n;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    new-instance v2, LE7/x$b;

    .line 33
    .line 34
    invoke-direct {v2, p0, p2, p1}, LE7/x$b;-><init>(LE7/x;ZLl7/n;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {v0, v1, v2}, LG7/n;-><init>(LH7/n;LB6/a;)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method

.method public final g(Ls7/q;LE7/b;)LS6/g;
    .locals 3

    .line 1
    new-instance v0, LG7/a;

    .line 2
    .line 3
    iget-object v1, p0, LE7/x;->a:LE7/m;

    .line 4
    .line 5
    invoke-virtual {v1}, LE7/m;->h()LH7/n;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, LE7/x$c;

    .line 10
    .line 11
    invoke-direct {v2, p0, p1, p2}, LE7/x$c;-><init>(LE7/x;Ls7/q;LE7/b;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, LG7/a;-><init>(LH7/n;LB6/a;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final h(LG7/k;LR6/Y;LR6/Y;Ljava/util/List;Ljava/util/List;Ljava/util/List;LI7/G;LR6/E;LR6/u;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG7/k;",
            "LR6/Y;",
            "LR6/Y;",
            "Ljava/util/List<",
            "+",
            "LR6/Y;",
            ">;",
            "Ljava/util/List<",
            "+",
            "LR6/g0;",
            ">;",
            "Ljava/util/List<",
            "+",
            "LR6/k0;",
            ">;",
            "LI7/G;",
            "LR6/E;",
            "LR6/u;",
            "Ljava/util/Map<",
            "+",
            "LR6/a$a<",
            "*>;*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual/range {p1 .. p10}, LU6/G;->l1(LR6/Y;LR6/Y;Ljava/util/List;Ljava/util/List;Ljava/util/List;LI7/G;LR6/E;LR6/u;Ljava/util/Map;)LU6/G;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final i(Ll7/d;Z)LR6/d;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    const-string v1, "proto"

    .line 6
    .line 7
    invoke-static {v15, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, LE7/x;->a:LE7/m;

    .line 11
    .line 12
    invoke-virtual {v1}, LE7/m;->e()LR6/m;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 17
    .line 18
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    move-object/from16 v16, v1

    .line 22
    .line 23
    check-cast v16, LR6/e;

    .line 24
    .line 25
    new-instance v14, LG7/c;

    .line 26
    .line 27
    invoke-virtual/range {p1 .. p1}, Ll7/d;->J()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    sget-object v13, LE7/b;->FUNCTION:LE7/b;

    .line 32
    .line 33
    invoke-virtual {v0, v15, v1, v13}, LE7/x;->d(Ls7/q;ILE7/b;)LS6/g;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    sget-object v6, LR6/b$a;->DECLARATION:LR6/b$a;

    .line 38
    .line 39
    iget-object v1, v0, LE7/x;->a:LE7/m;

    .line 40
    .line 41
    invoke-virtual {v1}, LE7/m;->g()Ln7/c;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    iget-object v1, v0, LE7/x;->a:LE7/m;

    .line 46
    .line 47
    invoke-virtual {v1}, LE7/m;->j()Ln7/g;

    .line 48
    .line 49
    .line 50
    move-result-object v9

    .line 51
    iget-object v1, v0, LE7/x;->a:LE7/m;

    .line 52
    .line 53
    invoke-virtual {v1}, LE7/m;->k()Ln7/h;

    .line 54
    .line 55
    .line 56
    move-result-object v10

    .line 57
    iget-object v1, v0, LE7/x;->a:LE7/m;

    .line 58
    .line 59
    invoke-virtual {v1}, LE7/m;->d()LG7/f;

    .line 60
    .line 61
    .line 62
    move-result-object v11

    .line 63
    const/16 v17, 0x400

    .line 64
    .line 65
    const/16 v18, 0x0

    .line 66
    .line 67
    const/4 v3, 0x0

    .line 68
    const/4 v12, 0x0

    .line 69
    move-object v1, v14

    .line 70
    move-object/from16 v2, v16

    .line 71
    .line 72
    move/from16 v5, p2

    .line 73
    .line 74
    move-object/from16 v7, p1

    .line 75
    .line 76
    move-object/from16 v19, v13

    .line 77
    .line 78
    move/from16 v13, v17

    .line 79
    .line 80
    move-object/from16 p2, v14

    .line 81
    .line 82
    move-object/from16 v14, v18

    .line 83
    .line 84
    invoke-direct/range {v1 .. v14}, LG7/c;-><init>(LR6/e;LR6/l;LS6/g;ZLR6/b$a;Ll7/d;Ln7/c;Ln7/g;Ln7/h;LG7/f;LR6/b0;ILkotlin/jvm/internal/h;)V

    .line 85
    .line 86
    .line 87
    iget-object v1, v0, LE7/x;->a:LE7/m;

    .line 88
    .line 89
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    const/16 v8, 0x3c

    .line 94
    .line 95
    const/4 v9, 0x0

    .line 96
    const/4 v4, 0x0

    .line 97
    const/4 v5, 0x0

    .line 98
    const/4 v6, 0x0

    .line 99
    const/4 v7, 0x0

    .line 100
    move-object/from16 v2, p2

    .line 101
    .line 102
    invoke-static/range {v1 .. v9}, LE7/m;->b(LE7/m;LR6/m;Ljava/util/List;Ln7/c;Ln7/g;Ln7/h;Ln7/a;ILjava/lang/Object;)LE7/m;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v1}, LE7/m;->f()LE7/x;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual/range {p1 .. p1}, Ll7/d;->M()Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    const-string v3, "getValueParameterList(...)"

    .line 115
    .line 116
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    move-object/from16 v3, v19

    .line 120
    .line 121
    invoke-virtual {v1, v2, v15, v3}, LE7/x;->o(Ljava/util/List;Ls7/q;LE7/b;)Ljava/util/List;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    sget-object v2, LE7/B;->a:LE7/B;

    .line 126
    .line 127
    sget-object v3, Ln7/b;->d:Ln7/b$d;

    .line 128
    .line 129
    invoke-virtual/range {p1 .. p1}, Ll7/d;->J()I

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    invoke-virtual {v3, v4}, Ln7/b$d;->d(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    check-cast v3, Ll7/x;

    .line 138
    .line 139
    invoke-static {v2, v3}, LE7/C;->a(LE7/B;Ll7/x;)LR6/u;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    move-object/from16 v3, p2

    .line 144
    .line 145
    invoke-virtual {v3, v1, v2}, LU6/f;->n1(Ljava/util/List;LR6/u;)LU6/f;

    .line 146
    .line 147
    .line 148
    invoke-interface/range {v16 .. v16}, LR6/e;->r()LI7/O;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-virtual {v3, v1}, LU6/p;->d1(LI7/G;)V

    .line 153
    .line 154
    .line 155
    invoke-interface/range {v16 .. v16}, LR6/D;->I()Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    invoke-virtual {v3, v1}, LU6/p;->T0(Z)V

    .line 160
    .line 161
    .line 162
    sget-object v1, Ln7/b;->o:Ln7/b$b;

    .line 163
    .line 164
    invoke-virtual/range {p1 .. p1}, Ll7/d;->J()I

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    invoke-virtual {v1, v2}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    xor-int/lit8 v1, v1, 0x1

    .line 177
    .line 178
    invoke-virtual {v3, v1}, LU6/p;->V0(Z)V

    .line 179
    .line 180
    .line 181
    return-object v3
.end method

.method public final j(Ll7/i;)LR6/a0;
    .locals 31

    move-object/from16 v11, p0

    move-object/from16 v10, p1

    const-string v0, "proto"

    invoke-static {v10, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual/range {p1 .. p1}, Ll7/i;->t0()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual/range {p1 .. p1}, Ll7/i;->d0()I

    move-result v0

    :goto_0
    move v9, v0

    goto :goto_1

    :cond_0
    invoke-virtual/range {p1 .. p1}, Ll7/i;->f0()I

    move-result v0

    invoke-virtual {v11, v0}, LE7/x;->k(I)I

    move-result v0

    goto :goto_0

    .line 2
    :goto_1
    sget-object v0, LE7/b;->FUNCTION:LE7/b;

    invoke-virtual {v11, v10, v9, v0}, LE7/x;->d(Ls7/q;ILE7/b;)LS6/g;

    move-result-object v15

    .line 3
    invoke-static/range {p1 .. p1}, Ln7/f;->g(Ll7/i;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 4
    invoke-virtual {v11, v10, v0}, LE7/x;->g(Ls7/q;LE7/b;)LS6/g;

    move-result-object v0

    goto :goto_2

    .line 5
    :cond_1
    sget-object v0, LS6/g;->b:LS6/g$a;

    invoke-virtual {v0}, LS6/g$a;->b()LS6/g;

    move-result-object v0

    .line 6
    :goto_2
    iget-object v1, v11, LE7/x;->a:LE7/m;

    invoke-virtual {v1}, LE7/m;->e()LR6/m;

    move-result-object v1

    invoke-static {v1}, Ly7/c;->l(LR6/m;)Lq7/c;

    move-result-object v1

    iget-object v2, v11, LE7/x;->a:LE7/m;

    invoke-virtual {v2}, LE7/m;->g()Ln7/c;

    move-result-object v2

    invoke-virtual/range {p1 .. p1}, Ll7/i;->e0()I

    move-result v3

    invoke-static {v2, v3}, LE7/y;->b(Ln7/c;I)Lq7/f;

    move-result-object v2

    invoke-virtual {v1, v2}, Lq7/c;->c(Lq7/f;)Lq7/c;

    move-result-object v1

    sget-object v2, LE7/D;->a:Lq7/c;

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 7
    sget-object v1, Ln7/h;->b:Ln7/h$a;

    invoke-virtual {v1}, Ln7/h$a;->b()Ln7/h;

    move-result-object v1

    :goto_3
    move-object/from16 v21, v1

    goto :goto_4

    .line 8
    :cond_2
    iget-object v1, v11, LE7/x;->a:LE7/m;

    invoke-virtual {v1}, LE7/m;->k()Ln7/h;

    move-result-object v1

    goto :goto_3

    .line 9
    :goto_4
    new-instance v8, LG7/k;

    .line 10
    iget-object v1, v11, LE7/x;->a:LE7/m;

    invoke-virtual {v1}, LE7/m;->e()LR6/m;

    move-result-object v13

    iget-object v1, v11, LE7/x;->a:LE7/m;

    invoke-virtual {v1}, LE7/m;->g()Ln7/c;

    move-result-object v1

    invoke-virtual/range {p1 .. p1}, Ll7/i;->e0()I

    move-result v2

    invoke-static {v1, v2}, LE7/y;->b(Ln7/c;I)Lq7/f;

    move-result-object v16

    .line 11
    sget-object v1, LE7/B;->a:LE7/B;

    sget-object v2, Ln7/b;->p:Ln7/b$d;

    invoke-virtual {v2, v9}, Ln7/b$d;->d(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ll7/j;

    invoke-static {v1, v2}, LE7/C;->b(LE7/B;Ll7/j;)LR6/b$a;

    move-result-object v17

    iget-object v1, v11, LE7/x;->a:LE7/m;

    invoke-virtual {v1}, LE7/m;->g()Ln7/c;

    move-result-object v19

    iget-object v1, v11, LE7/x;->a:LE7/m;

    invoke-virtual {v1}, LE7/m;->j()Ln7/g;

    move-result-object v20

    .line 12
    iget-object v1, v11, LE7/x;->a:LE7/m;

    invoke-virtual {v1}, LE7/m;->d()LG7/f;

    move-result-object v22

    const/16 v24, 0x400

    const/16 v25, 0x0

    const/4 v14, 0x0

    const/16 v23, 0x0

    move-object v12, v8

    move-object/from16 v18, p1

    .line 13
    invoke-direct/range {v12 .. v25}, LG7/k;-><init>(LR6/m;LR6/a0;LS6/g;Lq7/f;LR6/b$a;Ll7/i;Ln7/c;Ln7/g;Ln7/h;LG7/f;LR6/b0;ILkotlin/jvm/internal/h;)V

    .line 14
    iget-object v1, v11, LE7/x;->a:LE7/m;

    invoke-virtual/range {p1 .. p1}, Ll7/i;->m0()Ljava/util/List;

    move-result-object v2

    const-string v3, "getTypeParameterList(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v29, 0x3c

    const/16 v30, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    move-object/from16 v22, v1

    move-object/from16 v23, v8

    move-object/from16 v24, v2

    invoke-static/range {v22 .. v30}, LE7/m;->b(LE7/m;LR6/m;Ljava/util/List;Ln7/c;Ln7/g;Ln7/h;Ln7/a;ILjava/lang/Object;)LE7/m;

    move-result-object v12

    .line 15
    iget-object v1, v11, LE7/x;->a:LE7/m;

    invoke-virtual {v1}, LE7/m;->j()Ln7/g;

    move-result-object v1

    invoke-static {v10, v1}, Ln7/f;->k(Ll7/i;Ln7/g;)Ll7/q;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-virtual {v12}, LE7/m;->i()LE7/E;

    move-result-object v2

    invoke-virtual {v2, v1}, LE7/E;->q(Ll7/q;)LI7/G;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 16
    invoke-static {v8, v1, v0}, Lu7/e;->i(LR6/a;LI7/G;LS6/g;)LR6/Y;

    move-result-object v0

    :goto_5
    move-object v2, v0

    goto :goto_6

    :cond_3
    const/4 v0, 0x0

    goto :goto_5

    .line 17
    :goto_6
    invoke-virtual/range {p0 .. p0}, LE7/x;->e()LR6/Y;

    move-result-object v3

    .line 18
    iget-object v0, v11, LE7/x;->a:LE7/m;

    invoke-virtual {v0}, LE7/m;->j()Ln7/g;

    move-result-object v0

    invoke-static {v10, v0}, Ln7/f;->c(Ll7/i;Ln7/g;)Ljava/util/List;

    move-result-object v0

    .line 19
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 20
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    add-int/lit8 v6, v1, 0x1

    if-gez v1, :cond_4

    invoke-static {}, Ln6/q;->w()V

    .line 21
    :cond_4
    check-cast v5, Ll7/q;

    .line 22
    invoke-virtual {v11, v5, v12, v8, v1}, LE7/x;->n(Ll7/q;LE7/m;LR6/a;I)LR6/Y;

    move-result-object v1

    if-eqz v1, :cond_5

    .line 23
    invoke-interface {v4, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_5
    move v1, v6

    goto :goto_7

    .line 24
    :cond_6
    invoke-virtual {v12}, LE7/m;->i()LE7/E;

    move-result-object v0

    invoke-virtual {v0}, LE7/E;->j()Ljava/util/List;

    move-result-object v5

    .line 25
    invoke-virtual {v12}, LE7/m;->f()LE7/x;

    move-result-object v0

    invoke-virtual/range {p1 .. p1}, Ll7/i;->q0()Ljava/util/List;

    move-result-object v1

    const-string v6, "getValueParameterList(...)"

    invoke-static {v1, v6}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v6, LE7/b;->FUNCTION:LE7/b;

    invoke-virtual {v0, v1, v10, v6}, LE7/x;->o(Ljava/util/List;Ls7/q;LE7/b;)Ljava/util/List;

    move-result-object v6

    .line 26
    invoke-virtual {v12}, LE7/m;->i()LE7/E;

    move-result-object v0

    iget-object v1, v11, LE7/x;->a:LE7/m;

    invoke-virtual {v1}, LE7/m;->j()Ln7/g;

    move-result-object v1

    invoke-static {v10, v1}, Ln7/f;->m(Ll7/i;Ln7/g;)Ll7/q;

    move-result-object v1

    invoke-virtual {v0, v1}, LE7/E;->q(Ll7/q;)LI7/G;

    move-result-object v7

    .line 27
    sget-object v0, LE7/B;->a:LE7/B;

    sget-object v1, Ln7/b;->e:Ln7/b$d;

    invoke-virtual {v1, v9}, Ln7/b$d;->d(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll7/k;

    invoke-virtual {v0, v1}, LE7/B;->b(Ll7/k;)LR6/E;

    move-result-object v13

    .line 28
    sget-object v1, Ln7/b;->d:Ln7/b$d;

    invoke-virtual {v1, v9}, Ln7/b$d;->d(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll7/x;

    invoke-static {v0, v1}, LE7/C;->a(LE7/B;Ll7/x;)LR6/u;

    move-result-object v14

    .line 29
    invoke-static {}, Ln6/L;->h()Ljava/util/Map;

    move-result-object v15

    move-object/from16 v0, p0

    move-object v1, v8

    move-object/from16 v16, v12

    move-object v12, v8

    move-object v8, v13

    move v13, v9

    move-object v9, v14

    move-object v14, v10

    move-object v10, v15

    .line 30
    invoke-virtual/range {v0 .. v10}, LE7/x;->h(LG7/k;LR6/Y;LR6/Y;Ljava/util/List;Ljava/util/List;Ljava/util/List;LI7/G;LR6/E;LR6/u;Ljava/util/Map;)V

    .line 31
    sget-object v0, Ln7/b;->q:Ln7/b$b;

    invoke-virtual {v0, v13}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "get(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v12, v0}, LU6/p;->c1(Z)V

    .line 32
    sget-object v0, Ln7/b;->r:Ln7/b$b;

    invoke-virtual {v0, v13}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v12, v0}, LU6/p;->Z0(Z)V

    .line 33
    sget-object v0, Ln7/b;->u:Ln7/b$b;

    invoke-virtual {v0, v13}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v12, v0}, LU6/p;->U0(Z)V

    .line 34
    sget-object v0, Ln7/b;->s:Ln7/b$b;

    invoke-virtual {v0, v13}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v12, v0}, LU6/p;->b1(Z)V

    .line 35
    sget-object v0, Ln7/b;->t:Ln7/b$b;

    invoke-virtual {v0, v13}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v12, v0}, LU6/p;->f1(Z)V

    .line 36
    sget-object v0, Ln7/b;->v:Ln7/b$b;

    invoke-virtual {v0, v13}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v12, v0}, LU6/p;->e1(Z)V

    .line 37
    sget-object v0, Ln7/b;->w:Ln7/b$b;

    invoke-virtual {v0, v13}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v12, v0}, LU6/p;->T0(Z)V

    .line 38
    sget-object v0, Ln7/b;->x:Ln7/b$b;

    invoke-virtual {v0, v13}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {v12, v0}, LU6/p;->V0(Z)V

    .line 39
    iget-object v0, v11, LE7/x;->a:LE7/m;

    invoke-virtual {v0}, LE7/m;->c()LE7/k;

    move-result-object v0

    invoke-virtual {v0}, LE7/k;->h()LE7/j;

    move-result-object v0

    iget-object v1, v11, LE7/x;->a:LE7/m;

    invoke-virtual {v1}, LE7/m;->j()Ln7/g;

    move-result-object v1

    invoke-virtual/range {v16 .. v16}, LE7/m;->i()LE7/E;

    move-result-object v2

    invoke-interface {v0, v14, v12, v1, v2}, LE7/j;->a(Ll7/i;LR6/y;Ln7/g;LE7/E;)Lm6/n;

    move-result-object v0

    if-eqz v0, :cond_7

    .line 40
    invoke-virtual {v0}, Lm6/n;->c()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LR6/a$a;

    invoke-virtual {v0}, Lm6/n;->d()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v12, v1, v0}, LU6/p;->R0(LR6/a$a;Ljava/lang/Object;)V

    :cond_7
    return-object v12
.end method

.method public final k(I)I
    .locals 1

    .line 1
    and-int/lit8 v0, p1, 0x3f

    .line 2
    .line 3
    shr-int/lit8 p1, p1, 0x8

    .line 4
    .line 5
    shl-int/lit8 p1, p1, 0x6

    .line 6
    .line 7
    add-int/2addr v0, p1

    .line 8
    return v0
.end method

.method public final l(Ll7/n;)LR6/V;
    .locals 36

    move-object/from16 v0, p0

    move-object/from16 v15, p1

    const-string v1, "proto"

    invoke-static {v15, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual/range {p1 .. p1}, Ll7/n;->p0()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual/range {p1 .. p1}, Ll7/n;->b0()I

    move-result v1

    :goto_0
    move v3, v1

    goto :goto_1

    :cond_0
    invoke-virtual/range {p1 .. p1}, Ll7/n;->e0()I

    move-result v1

    invoke-virtual {v0, v1}, LE7/x;->k(I)I

    move-result v1

    goto :goto_0

    .line 2
    :goto_1
    new-instance v14, LG7/j;

    move-object v1, v14

    .line 3
    iget-object v2, v0, LE7/x;->a:LE7/m;

    invoke-virtual {v2}, LE7/m;->e()LR6/m;

    move-result-object v2

    .line 4
    sget-object v4, LE7/b;->PROPERTY:LE7/b;

    invoke-virtual {v0, v15, v3, v4}, LE7/x;->d(Ls7/q;ILE7/b;)LS6/g;

    move-result-object v4

    .line 5
    sget-object v9, LE7/B;->a:LE7/B;

    sget-object v5, Ln7/b;->e:Ln7/b$d;

    invoke-virtual {v5, v3}, Ln7/b$d;->d(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ll7/k;

    invoke-virtual {v9, v5}, LE7/B;->b(Ll7/k;)LR6/E;

    move-result-object v5

    .line 6
    sget-object v6, Ln7/b;->d:Ln7/b$d;

    invoke-virtual {v6, v3}, Ln7/b$d;->d(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ll7/x;

    invoke-static {v9, v6}, LE7/C;->a(LE7/B;Ll7/x;)LR6/u;

    move-result-object v6

    .line 7
    sget-object v7, Ln7/b;->y:Ln7/b$b;

    invoke-virtual {v7, v3}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v7

    const-string v13, "get(...)"

    invoke-static {v7, v13}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    .line 8
    iget-object v8, v0, LE7/x;->a:LE7/m;

    invoke-virtual {v8}, LE7/m;->g()Ln7/c;

    move-result-object v8

    invoke-virtual/range {p1 .. p1}, Ll7/n;->d0()I

    move-result v10

    invoke-static {v8, v10}, LE7/y;->b(Ln7/c;I)Lq7/f;

    move-result-object v8

    .line 9
    sget-object v10, Ln7/b;->p:Ln7/b$d;

    invoke-virtual {v10, v3}, Ln7/b$d;->d(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ll7/j;

    invoke-static {v9, v10}, LE7/C;->b(LE7/B;Ll7/j;)LR6/b$a;

    move-result-object v9

    .line 10
    sget-object v10, Ln7/b;->C:Ln7/b$b;

    invoke-virtual {v10, v3}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v10

    invoke-static {v10, v13}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    .line 11
    sget-object v11, Ln7/b;->B:Ln7/b$b;

    invoke-virtual {v11, v3}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v11

    invoke-static {v11, v13}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    .line 12
    sget-object v12, Ln7/b;->E:Ln7/b$b;

    invoke-virtual {v12, v3}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v12

    invoke-static {v12, v13}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v12

    move-object/from16 v16, v14

    .line 13
    sget-object v14, Ln7/b;->F:Ln7/b$b;

    invoke-virtual {v14, v3}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v14

    invoke-static {v14, v13}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    move-object/from16 v20, v1

    move-object v1, v13

    move v13, v14

    .line 14
    sget-object v14, Ln7/b;->G:Ln7/b$b;

    invoke-virtual {v14, v3}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v14

    invoke-static {v14, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    move-object/from16 v21, v16

    move-object/from16 v22, v1

    .line 15
    iget-object v1, v0, LE7/x;->a:LE7/m;

    invoke-virtual {v1}, LE7/m;->g()Ln7/c;

    move-result-object v16

    .line 16
    iget-object v1, v0, LE7/x;->a:LE7/m;

    invoke-virtual {v1}, LE7/m;->j()Ln7/g;

    move-result-object v17

    .line 17
    iget-object v1, v0, LE7/x;->a:LE7/m;

    invoke-virtual {v1}, LE7/m;->k()Ln7/h;

    move-result-object v18

    .line 18
    iget-object v1, v0, LE7/x;->a:LE7/m;

    invoke-virtual {v1}, LE7/m;->d()LG7/f;

    move-result-object v19

    const/4 v1, 0x0

    move/from16 v23, v3

    move-object v3, v1

    move-object v1, v15

    move-object/from16 v15, p1

    move-object/from16 v1, v20

    move-object/from16 v24, v22

    .line 19
    invoke-direct/range {v1 .. v19}, LG7/j;-><init>(LR6/m;LR6/V;LS6/g;LR6/E;LR6/u;ZLq7/f;LR6/b$a;ZZZZZLl7/n;Ln7/c;Ln7/g;Ln7/h;LG7/f;)V

    .line 20
    iget-object v4, v0, LE7/x;->a:LE7/m;

    invoke-virtual/range {p1 .. p1}, Ll7/n;->n0()Ljava/util/List;

    move-result-object v6

    const-string v1, "getTypeParameterList(...)"

    invoke-static {v6, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v11, 0x3c

    const/4 v12, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object/from16 v5, v21

    invoke-static/range {v4 .. v12}, LE7/m;->b(LE7/m;LR6/m;Ljava/util/List;Ln7/c;Ln7/g;Ln7/h;Ln7/a;ILjava/lang/Object;)LE7/m;

    move-result-object v1

    .line 21
    sget-object v2, Ln7/b;->z:Ln7/b$b;

    move/from16 v3, v23

    invoke-virtual {v2, v3}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v2

    move-object/from16 v15, v24

    invoke-static {v2, v15}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 22
    invoke-static/range {p1 .. p1}, Ln7/f;->h(Ll7/n;)Z

    move-result v4

    if-eqz v4, :cond_1

    .line 23
    sget-object v4, LE7/b;->PROPERTY_GETTER:LE7/b;

    move-object/from16 v14, p1

    invoke-virtual {v0, v14, v4}, LE7/x;->g(Ls7/q;LE7/b;)LS6/g;

    move-result-object v4

    goto :goto_2

    :cond_1
    move-object/from16 v14, p1

    .line 24
    sget-object v4, LS6/g;->b:LS6/g$a;

    invoke-virtual {v4}, LS6/g$a;->b()LS6/g;

    move-result-object v4

    .line 25
    :goto_2
    invoke-virtual {v1}, LE7/m;->i()LE7/E;

    move-result-object v5

    iget-object v6, v0, LE7/x;->a:LE7/m;

    invoke-virtual {v6}, LE7/m;->j()Ln7/g;

    move-result-object v6

    invoke-static {v14, v6}, Ln7/f;->n(Ll7/n;Ln7/g;)Ll7/q;

    move-result-object v6

    invoke-virtual {v5, v6}, LE7/E;->q(Ll7/q;)LI7/G;

    move-result-object v5

    .line 26
    invoke-virtual {v1}, LE7/m;->i()LE7/E;

    move-result-object v6

    invoke-virtual {v6}, LE7/E;->j()Ljava/util/List;

    move-result-object v6

    .line 27
    invoke-virtual/range {p0 .. p0}, LE7/x;->e()LR6/Y;

    move-result-object v7

    .line 28
    iget-object v8, v0, LE7/x;->a:LE7/m;

    invoke-virtual {v8}, LE7/m;->j()Ln7/g;

    move-result-object v8

    invoke-static {v14, v8}, Ln7/f;->l(Ll7/n;Ln7/g;)Ll7/q;

    move-result-object v8

    const/16 v16, 0x0

    if-eqz v8, :cond_2

    invoke-virtual {v1}, LE7/m;->i()LE7/E;

    move-result-object v9

    invoke-virtual {v9, v8}, LE7/E;->q(Ll7/q;)LI7/G;

    move-result-object v8

    if-eqz v8, :cond_2

    move-object/from16 v13, v21

    .line 29
    invoke-static {v13, v8, v4}, Lu7/e;->i(LR6/a;LI7/G;LS6/g;)LR6/Y;

    move-result-object v4

    move-object v8, v4

    goto :goto_3

    :cond_2
    move-object/from16 v13, v21

    move-object/from16 v8, v16

    .line 30
    :goto_3
    iget-object v4, v0, LE7/x;->a:LE7/m;

    invoke-virtual {v4}, LE7/m;->j()Ln7/g;

    move-result-object v4

    invoke-static {v14, v4}, Ln7/f;->d(Ll7/n;Ln7/g;)Ljava/util/List;

    move-result-object v4

    .line 31
    new-instance v9, Ljava/util/ArrayList;

    const/16 v10, 0xa

    invoke-static {v4, v10}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    move-result v10

    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 32
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const/4 v12, 0x0

    move v10, v12

    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    add-int/lit8 v17, v10, 0x1

    if-gez v10, :cond_3

    .line 33
    invoke-static {}, Ln6/q;->w()V

    :cond_3
    check-cast v11, Ll7/q;

    .line 34
    invoke-virtual {v0, v11, v1, v13, v10}, LE7/x;->n(Ll7/q;LE7/m;LR6/a;I)LR6/Y;

    move-result-object v10

    .line 35
    invoke-interface {v9, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move/from16 v10, v17

    goto :goto_4

    :cond_4
    move-object v4, v13

    .line 36
    invoke-virtual/range {v4 .. v9}, LU6/C;->Y0(LI7/G;Ljava/util/List;LR6/Y;LR6/Y;Ljava/util/List;)V

    .line 37
    sget-object v4, Ln7/b;->c:Ln7/b$b;

    invoke-virtual {v4, v3}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v4

    invoke-static {v4, v15}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    .line 38
    sget-object v11, Ln7/b;->d:Ln7/b$d;

    invoke-virtual {v11, v3}, Ln7/b$d;->d(I)Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Ll7/x;

    .line 39
    sget-object v4, Ln7/b;->e:Ln7/b$d;

    invoke-virtual {v4, v3}, Ln7/b$d;->d(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ll7/k;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v8, 0x0

    .line 40
    invoke-static/range {v5 .. v10}, Ln7/b;->b(ZLl7/x;Ll7/k;ZZZ)I

    move-result v17

    const/4 v10, 0x1

    if-eqz v2, :cond_7

    .line 41
    invoke-virtual/range {p1 .. p1}, Ll7/n;->q0()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-virtual/range {p1 .. p1}, Ll7/n;->c0()I

    move-result v2

    goto :goto_5

    :cond_5
    move/from16 v2, v17

    .line 42
    :goto_5
    sget-object v5, Ln7/b;->K:Ln7/b$b;

    invoke-virtual {v5, v2}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v5

    invoke-static {v5, v15}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    .line 43
    sget-object v6, Ln7/b;->L:Ln7/b$b;

    invoke-virtual {v6, v2}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v6

    invoke-static {v6, v15}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v18

    .line 44
    sget-object v6, Ln7/b;->M:Ln7/b$b;

    invoke-virtual {v6, v2}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v6

    invoke-static {v6, v15}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v19

    .line 45
    sget-object v6, LE7/b;->PROPERTY_GETTER:LE7/b;

    invoke-virtual {v0, v14, v2, v6}, LE7/x;->d(Ls7/q;ILE7/b;)LS6/g;

    move-result-object v6

    if-eqz v5, :cond_6

    .line 46
    new-instance v20, LU6/D;

    .line 47
    sget-object v7, LE7/B;->a:LE7/B;

    invoke-virtual {v4, v2}, Ln7/b$d;->d(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ll7/k;

    invoke-virtual {v7, v8}, LE7/B;->b(Ll7/k;)LR6/E;

    move-result-object v8

    .line 48
    invoke-virtual {v11, v2}, Ln7/b$d;->d(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ll7/x;

    invoke-static {v7, v2}, LE7/C;->a(LE7/B;Ll7/x;)LR6/u;

    move-result-object v2

    xor-int/lit8 v9, v5, 0x1

    .line 49
    invoke-virtual {v13}, LU6/C;->j()LR6/b$a;

    move-result-object v21

    const/16 v22, 0x0

    sget-object v23, LR6/b0;->a:LR6/b0;

    move-object v7, v4

    move-object/from16 v4, v20

    move-object v5, v13

    move-object/from16 v34, v7

    move-object v7, v8

    move-object v8, v2

    move v2, v10

    move/from16 v10, v18

    move-object v2, v11

    move/from16 v11, v19

    move-object/from16 v12, v21

    move-object/from16 v19, v1

    move-object v1, v13

    move-object/from16 v13, v22

    move-object/from16 v21, v2

    move-object v2, v14

    move-object/from16 v14, v23

    .line 50
    invoke-direct/range {v4 .. v14}, LU6/D;-><init>(LR6/V;LS6/g;LR6/E;LR6/u;ZZZLR6/b$a;LR6/W;LR6/b0;)V

    goto :goto_6

    :cond_6
    move-object/from16 v19, v1

    move-object/from16 v34, v4

    move-object/from16 v21, v11

    move-object v1, v13

    move-object v2, v14

    .line 51
    invoke-static {v1, v6}, Lu7/e;->d(LR6/V;LS6/g;)LU6/D;

    move-result-object v20

    .line 52
    invoke-static/range {v20 .. v20}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    move-object/from16 v4, v20

    .line 53
    :goto_6
    invoke-virtual {v1}, LU6/C;->getReturnType()LI7/G;

    move-result-object v5

    invoke-virtual {v4, v5}, LU6/D;->N0(LI7/G;)V

    move-object v14, v4

    goto :goto_7

    :cond_7
    move-object/from16 v19, v1

    move-object/from16 v34, v4

    move-object/from16 v21, v11

    move-object v1, v13

    move-object v2, v14

    move-object/from16 v14, v16

    .line 54
    :goto_7
    sget-object v4, Ln7/b;->A:Ln7/b$b;

    invoke-virtual {v4, v3}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v4

    invoke-static {v4, v15}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_a

    .line 55
    invoke-virtual/range {p1 .. p1}, Ll7/n;->x0()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-virtual/range {p1 .. p1}, Ll7/n;->j0()I

    move-result v17

    :cond_8
    move/from16 v4, v17

    .line 56
    sget-object v5, Ln7/b;->K:Ln7/b$b;

    invoke-virtual {v5, v4}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v5

    invoke-static {v5, v15}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    .line 57
    sget-object v6, Ln7/b;->L:Ln7/b$b;

    invoke-virtual {v6, v4}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v6

    invoke-static {v6, v15}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    .line 58
    sget-object v6, Ln7/b;->M:Ln7/b$b;

    invoke-virtual {v6, v4}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v6

    invoke-static {v6, v15}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    .line 59
    sget-object v13, LE7/b;->PROPERTY_SETTER:LE7/b;

    invoke-virtual {v0, v2, v4, v13}, LE7/x;->d(Ls7/q;ILE7/b;)LS6/g;

    move-result-object v6

    if-eqz v5, :cond_9

    .line 60
    new-instance v12, LU6/E;

    .line 61
    sget-object v7, LE7/B;->a:LE7/B;

    move-object/from16 v8, v34

    invoke-virtual {v8, v4}, Ln7/b$d;->d(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ll7/k;

    invoke-virtual {v7, v8}, LE7/B;->b(Ll7/k;)LR6/E;

    move-result-object v8

    move-object/from16 v9, v21

    .line 62
    invoke-virtual {v9, v4}, Ln7/b$d;->d(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ll7/x;

    invoke-static {v7, v4}, LE7/C;->a(LE7/B;Ll7/x;)LR6/u;

    move-result-object v9

    const/4 v4, 0x1

    xor-int/lit8 v17, v5, 0x1

    .line 63
    invoke-virtual {v1}, LU6/C;->j()LR6/b$a;

    move-result-object v20

    const/16 v21, 0x0

    sget-object v22, LR6/b0;->a:LR6/b0;

    move-object v4, v12

    move-object v5, v1

    move-object v7, v8

    move-object v8, v9

    move/from16 v9, v17

    move-object/from16 v17, v12

    move-object/from16 v12, v20

    move-object v0, v13

    move-object/from16 v13, v21

    move-object/from16 v35, v14

    move-object/from16 v14, v22

    .line 64
    invoke-direct/range {v4 .. v14}, LU6/E;-><init>(LR6/V;LS6/g;LR6/E;LR6/u;ZZZLR6/b$a;LR6/X;LR6/b0;)V

    .line 65
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    move-result-object v27

    const/16 v32, 0x3c

    const/16 v33, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    move-object/from16 v25, v19

    move-object/from16 v26, v17

    invoke-static/range {v25 .. v33}, LE7/m;->b(LE7/m;LR6/m;Ljava/util/List;Ln7/c;Ln7/g;Ln7/h;Ln7/a;ILjava/lang/Object;)LE7/m;

    move-result-object v4

    .line 66
    invoke-virtual {v4}, LE7/m;->f()LE7/x;

    move-result-object v4

    .line 67
    invoke-virtual/range {p1 .. p1}, Ll7/n;->k0()Ll7/u;

    move-result-object v5

    invoke-static {v5}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    .line 68
    invoke-virtual {v4, v5, v2, v0}, LE7/x;->o(Ljava/util/List;Ls7/q;LE7/b;)Ljava/util/List;

    move-result-object v0

    .line 69
    invoke-static {v0}, Ln6/q;->M0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LR6/k0;

    move-object/from16 v4, v17

    invoke-virtual {v4, v0}, LU6/E;->O0(LR6/k0;)V

    move-object v12, v4

    goto :goto_8

    :cond_9
    move-object/from16 v35, v14

    .line 70
    sget-object v0, LS6/g;->b:LS6/g$a;

    invoke-virtual {v0}, LS6/g$a;->b()LS6/g;

    move-result-object v0

    .line 71
    invoke-static {v1, v6, v0}, Lu7/e;->e(LR6/V;LS6/g;LS6/g;)LU6/E;

    move-result-object v12

    .line 72
    invoke-static {v12}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    goto :goto_8

    :cond_a
    move-object/from16 v35, v14

    move-object/from16 v12, v16

    .line 73
    :goto_8
    sget-object v0, Ln7/b;->D:Ln7/b$b;

    invoke-virtual {v0, v3}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v15}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 74
    new-instance v0, LE7/x$d;

    move-object/from16 v3, p0

    invoke-direct {v0, v3, v2, v1}, LE7/x$d;-><init>(LE7/x;Ll7/n;LG7/j;)V

    invoke-virtual {v1, v0}, LU6/N;->I0(LB6/a;)V

    goto :goto_9

    :cond_b
    move-object/from16 v3, p0

    .line 75
    :goto_9
    iget-object v0, v3, LE7/x;->a:LE7/m;

    invoke-virtual {v0}, LE7/m;->e()LR6/m;

    move-result-object v0

    instance-of v4, v0, LR6/e;

    if-eqz v4, :cond_c

    check-cast v0, LR6/e;

    goto :goto_a

    :cond_c
    move-object/from16 v0, v16

    :goto_a
    if-eqz v0, :cond_d

    invoke-interface {v0}, LR6/e;->j()LR6/f;

    move-result-object v16

    :cond_d
    move-object/from16 v0, v16

    sget-object v4, LR6/f;->ANNOTATION_CLASS:LR6/f;

    if-ne v0, v4, :cond_e

    .line 76
    new-instance v0, LE7/x$e;

    invoke-direct {v0, v3, v2, v1}, LE7/x$e;-><init>(LE7/x;Ll7/n;LG7/j;)V

    invoke-virtual {v1, v0}, LU6/N;->I0(LB6/a;)V

    .line 77
    :cond_e
    new-instance v0, LU6/o;

    const/4 v4, 0x0

    invoke-virtual {v3, v2, v4}, LE7/x;->f(Ll7/n;Z)LS6/g;

    move-result-object v4

    invoke-direct {v0, v4, v1}, LU6/o;-><init>(LS6/g;LR6/V;)V

    .line 78
    new-instance v4, LU6/o;

    const/4 v5, 0x1

    invoke-virtual {v3, v2, v5}, LE7/x;->f(Ll7/n;Z)LS6/g;

    move-result-object v2

    invoke-direct {v4, v2, v1}, LU6/o;-><init>(LS6/g;LR6/V;)V

    move-object/from16 v2, v35

    .line 79
    invoke-virtual {v1, v2, v12, v0, v4}, LU6/C;->S0(LU6/D;LR6/X;LR6/w;LR6/w;)V

    return-object v1
.end method

.method public final m(Ll7/r;)LR6/f0;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v12, p1

    .line 4
    .line 5
    const-string v1, "proto"

    .line 6
    .line 7
    invoke-static {v12, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v1, LS6/g;->b:LS6/g$a;

    .line 11
    .line 12
    invoke-virtual/range {p1 .. p1}, Ll7/r;->Q()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-string v3, "getAnnotationList(...)"

    .line 17
    .line 18
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v3, Ljava/util/ArrayList;

    .line 22
    .line 23
    const/16 v4, 0xa

    .line 24
    .line 25
    invoke-static {v2, v4}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_0

    .line 41
    .line 42
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    check-cast v4, Ll7/b;

    .line 47
    .line 48
    iget-object v5, v0, LE7/x;->b:LE7/e;

    .line 49
    .line 50
    invoke-static {v4}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object v6, v0, LE7/x;->a:LE7/m;

    .line 54
    .line 55
    invoke-virtual {v6}, LE7/m;->g()Ln7/c;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-virtual {v5, v4, v6}, LE7/e;->a(Ll7/b;Ln7/c;)LS6/c;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    invoke-virtual {v1, v3}, LS6/g$a;->a(Ljava/util/List;)LS6/g;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    sget-object v1, LE7/B;->a:LE7/B;

    .line 72
    .line 73
    sget-object v2, Ln7/b;->d:Ln7/b$d;

    .line 74
    .line 75
    invoke-virtual/range {p1 .. p1}, Ll7/r;->V()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    invoke-virtual {v2, v3}, Ln7/b$d;->d(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    check-cast v2, Ll7/x;

    .line 84
    .line 85
    invoke-static {v1, v2}, LE7/C;->a(LE7/B;Ll7/x;)LR6/u;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    new-instance v15, LG7/l;

    .line 90
    .line 91
    iget-object v1, v0, LE7/x;->a:LE7/m;

    .line 92
    .line 93
    invoke-virtual {v1}, LE7/m;->h()LH7/n;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    iget-object v1, v0, LE7/x;->a:LE7/m;

    .line 98
    .line 99
    invoke-virtual {v1}, LE7/m;->e()LR6/m;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    iget-object v1, v0, LE7/x;->a:LE7/m;

    .line 104
    .line 105
    invoke-virtual {v1}, LE7/m;->g()Ln7/c;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual/range {p1 .. p1}, Ll7/r;->X()I

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    invoke-static {v1, v5}, LE7/y;->b(Ln7/c;I)Lq7/f;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    iget-object v1, v0, LE7/x;->a:LE7/m;

    .line 118
    .line 119
    invoke-virtual {v1}, LE7/m;->g()Ln7/c;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    iget-object v1, v0, LE7/x;->a:LE7/m;

    .line 124
    .line 125
    invoke-virtual {v1}, LE7/m;->j()Ln7/g;

    .line 126
    .line 127
    .line 128
    move-result-object v9

    .line 129
    iget-object v1, v0, LE7/x;->a:LE7/m;

    .line 130
    .line 131
    invoke-virtual {v1}, LE7/m;->k()Ln7/h;

    .line 132
    .line 133
    .line 134
    move-result-object v10

    .line 135
    iget-object v1, v0, LE7/x;->a:LE7/m;

    .line 136
    .line 137
    invoke-virtual {v1}, LE7/m;->d()LG7/f;

    .line 138
    .line 139
    .line 140
    move-result-object v11

    .line 141
    move-object v1, v15

    .line 142
    move-object/from16 v7, p1

    .line 143
    .line 144
    invoke-direct/range {v1 .. v11}, LG7/l;-><init>(LH7/n;LR6/m;LS6/g;Lq7/f;LR6/u;Ll7/r;Ln7/c;Ln7/g;Ln7/h;LG7/f;)V

    .line 145
    .line 146
    .line 147
    iget-object v13, v0, LE7/x;->a:LE7/m;

    .line 148
    .line 149
    invoke-virtual/range {p1 .. p1}, Ll7/r;->a0()Ljava/util/List;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    const-string v2, "getTypeParameterList(...)"

    .line 154
    .line 155
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    const/16 v20, 0x3c

    .line 159
    .line 160
    const/16 v21, 0x0

    .line 161
    .line 162
    const/16 v16, 0x0

    .line 163
    .line 164
    const/16 v17, 0x0

    .line 165
    .line 166
    const/16 v18, 0x0

    .line 167
    .line 168
    const/16 v19, 0x0

    .line 169
    .line 170
    move-object v14, v15

    .line 171
    move-object v2, v15

    .line 172
    move-object v15, v1

    .line 173
    invoke-static/range {v13 .. v21}, LE7/m;->b(LE7/m;LR6/m;Ljava/util/List;Ln7/c;Ln7/g;Ln7/h;Ln7/a;ILjava/lang/Object;)LE7/m;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {v1}, LE7/m;->i()LE7/E;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    invoke-virtual {v3}, LE7/E;->j()Ljava/util/List;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-virtual {v1}, LE7/m;->i()LE7/E;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    iget-object v5, v0, LE7/x;->a:LE7/m;

    .line 190
    .line 191
    invoke-virtual {v5}, LE7/m;->j()Ln7/g;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    invoke-static {v12, v5}, Ln7/f;->r(Ll7/r;Ln7/g;)Ll7/q;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    const/4 v6, 0x0

    .line 200
    invoke-virtual {v4, v5, v6}, LE7/E;->l(Ll7/q;Z)LI7/O;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    invoke-virtual {v1}, LE7/m;->i()LE7/E;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    iget-object v5, v0, LE7/x;->a:LE7/m;

    .line 209
    .line 210
    invoke-virtual {v5}, LE7/m;->j()Ln7/g;

    .line 211
    .line 212
    .line 213
    move-result-object v5

    .line 214
    invoke-static {v12, v5}, Ln7/f;->e(Ll7/r;Ln7/g;)Ll7/q;

    .line 215
    .line 216
    .line 217
    move-result-object v5

    .line 218
    invoke-virtual {v1, v5, v6}, LE7/E;->l(Ll7/q;Z)LI7/O;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-virtual {v2, v3, v4, v1}, LG7/l;->N0(Ljava/util/List;LI7/O;LI7/O;)V

    .line 223
    .line 224
    .line 225
    return-object v2
.end method

.method public final n(Ll7/q;LE7/m;LR6/a;I)LR6/Y;
    .locals 1

    .line 1
    invoke-virtual {p2}, LE7/m;->i()LE7/E;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2, p1}, LE7/E;->q(Ll7/q;)LI7/G;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    sget-object p2, LS6/g;->b:LS6/g$a;

    .line 10
    .line 11
    invoke-virtual {p2}, LS6/g$a;->b()LS6/g;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {p3, p1, v0, p2, p4}, Lu7/e;->b(LR6/a;LI7/G;Lq7/f;LS6/g;I)LR6/Y;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final o(Ljava/util/List;Ls7/q;LE7/b;)Ljava/util/List;
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ll7/u;",
            ">;",
            "Ls7/q;",
            "LE7/b;",
            ")",
            "Ljava/util/List<",
            "LR6/k0;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    iget-object v0, v7, LE7/x;->a:LE7/m;

    .line 4
    .line 5
    invoke-virtual {v0}, LE7/m;->e()LR6/m;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    move-object/from16 v20, v0

    .line 15
    .line 16
    check-cast v20, LR6/a;

    .line 17
    .line 18
    invoke-interface/range {v20 .. v20}, LR6/n;->b()LR6/m;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "getContainingDeclaration(...)"

    .line 23
    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v7, v0}, LE7/x;->c(LR6/m;)LE7/A;

    .line 28
    .line 29
    .line 30
    move-result-object v21

    .line 31
    new-instance v15, Ljava/util/ArrayList;

    .line 32
    .line 33
    const/16 v0, 0xa

    .line 34
    .line 35
    move-object/from16 v1, p1

    .line 36
    .line 37
    invoke-static {v1, v0}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-direct {v15, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 42
    .line 43
    .line 44
    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object v22

    .line 48
    const/16 v23, 0x0

    .line 49
    .line 50
    move/from16 v11, v23

    .line 51
    .line 52
    :goto_0
    invoke-interface/range {v22 .. v22}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    invoke-interface/range {v22 .. v22}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    add-int/lit8 v24, v11, 0x1

    .line 63
    .line 64
    if-gez v11, :cond_0

    .line 65
    .line 66
    invoke-static {}, Ln6/q;->w()V

    .line 67
    .line 68
    .line 69
    :cond_0
    move-object v8, v0

    .line 70
    check-cast v8, Ll7/u;

    .line 71
    .line 72
    invoke-virtual {v8}, Ll7/u;->Q()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_1

    .line 77
    .line 78
    invoke-virtual {v8}, Ll7/u;->K()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    move v9, v0

    .line 83
    goto :goto_1

    .line 84
    :cond_1
    move/from16 v9, v23

    .line 85
    .line 86
    :goto_1
    const-string v10, "get(...)"

    .line 87
    .line 88
    if-eqz v21, :cond_2

    .line 89
    .line 90
    sget-object v0, Ln7/b;->c:Ln7/b$b;

    .line 91
    .line 92
    invoke-virtual {v0, v9}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-static {v0, v10}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_2

    .line 104
    .line 105
    new-instance v12, LG7/n;

    .line 106
    .line 107
    iget-object v0, v7, LE7/x;->a:LE7/m;

    .line 108
    .line 109
    invoke-virtual {v0}, LE7/m;->h()LH7/n;

    .line 110
    .line 111
    .line 112
    move-result-object v13

    .line 113
    new-instance v14, LE7/x$f;

    .line 114
    .line 115
    move-object v0, v14

    .line 116
    move-object/from16 v1, p0

    .line 117
    .line 118
    move-object/from16 v2, v21

    .line 119
    .line 120
    move-object/from16 v3, p2

    .line 121
    .line 122
    move-object/from16 v4, p3

    .line 123
    .line 124
    move v5, v11

    .line 125
    move-object v6, v8

    .line 126
    invoke-direct/range {v0 .. v6}, LE7/x$f;-><init>(LE7/x;LE7/A;Ls7/q;LE7/b;ILl7/u;)V

    .line 127
    .line 128
    .line 129
    invoke-direct {v12, v13, v14}, LG7/n;-><init>(LH7/n;LB6/a;)V

    .line 130
    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_2
    sget-object v0, LS6/g;->b:LS6/g$a;

    .line 134
    .line 135
    invoke-virtual {v0}, LS6/g$a;->b()LS6/g;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    move-object v12, v0

    .line 140
    :goto_2
    iget-object v0, v7, LE7/x;->a:LE7/m;

    .line 141
    .line 142
    invoke-virtual {v0}, LE7/m;->g()Ln7/c;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-virtual {v8}, Ll7/u;->L()I

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    invoke-static {v0, v1}, LE7/y;->b(Ln7/c;I)Lq7/f;

    .line 151
    .line 152
    .line 153
    move-result-object v13

    .line 154
    iget-object v0, v7, LE7/x;->a:LE7/m;

    .line 155
    .line 156
    invoke-virtual {v0}, LE7/m;->i()LE7/E;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    iget-object v1, v7, LE7/x;->a:LE7/m;

    .line 161
    .line 162
    invoke-virtual {v1}, LE7/m;->j()Ln7/g;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-static {v8, v1}, Ln7/f;->q(Ll7/u;Ln7/g;)Ll7/q;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-virtual {v0, v1}, LE7/E;->q(Ll7/q;)LI7/G;

    .line 171
    .line 172
    .line 173
    move-result-object v14

    .line 174
    sget-object v0, Ln7/b;->H:Ln7/b$b;

    .line 175
    .line 176
    invoke-virtual {v0, v9}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-static {v0, v10}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    sget-object v1, Ln7/b;->I:Ln7/b$b;

    .line 188
    .line 189
    invoke-virtual {v1, v9}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-static {v1, v10}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 197
    .line 198
    .line 199
    move-result v16

    .line 200
    sget-object v1, Ln7/b;->J:Ln7/b$b;

    .line 201
    .line 202
    invoke-virtual {v1, v9}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-static {v1, v10}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 210
    .line 211
    .line 212
    move-result v17

    .line 213
    iget-object v1, v7, LE7/x;->a:LE7/m;

    .line 214
    .line 215
    invoke-virtual {v1}, LE7/m;->j()Ln7/g;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    invoke-static {v8, v1}, Ln7/f;->t(Ll7/u;Ln7/g;)Ll7/q;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    if-eqz v1, :cond_3

    .line 224
    .line 225
    iget-object v2, v7, LE7/x;->a:LE7/m;

    .line 226
    .line 227
    invoke-virtual {v2}, LE7/m;->i()LE7/E;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    invoke-virtual {v2, v1}, LE7/E;->q(Ll7/q;)LI7/G;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    :goto_3
    move-object/from16 v18, v1

    .line 236
    .line 237
    goto :goto_4

    .line 238
    :cond_3
    const/4 v1, 0x0

    .line 239
    goto :goto_3

    .line 240
    :goto_4
    sget-object v1, LR6/b0;->a:LR6/b0;

    .line 241
    .line 242
    const-string v2, "NO_SOURCE"

    .line 243
    .line 244
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    new-instance v2, LU6/L;

    .line 248
    .line 249
    const/4 v10, 0x0

    .line 250
    move-object v8, v2

    .line 251
    move-object/from16 v9, v20

    .line 252
    .line 253
    move-object v3, v15

    .line 254
    move v15, v0

    .line 255
    move-object/from16 v19, v1

    .line 256
    .line 257
    invoke-direct/range {v8 .. v19}, LU6/L;-><init>(LR6/a;LR6/k0;ILS6/g;Lq7/f;LI7/G;ZZZLI7/G;LR6/b0;)V

    .line 258
    .line 259
    .line 260
    invoke-interface {v3, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-object v15, v3

    .line 264
    move/from16 v11, v24

    .line 265
    .line 266
    goto/16 :goto_0

    .line 267
    .line 268
    :cond_4
    move-object v3, v15

    .line 269
    invoke-static {v3}, Ln6/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    return-object v0
.end method
