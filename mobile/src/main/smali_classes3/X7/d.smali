.class public final LX7/d;
.super Ljava/lang/Object;
.source "JavaTypeResolver.kt"


# instance fields
.field public final a:LV7/g;

.field public final b:LV7/k;

.field public final c:LX7/f;

.field public final d:LA8/k0;


# direct methods
.method public constructor <init>(LV7/g;LV7/k;)V
    .locals 2

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeParameterResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LX7/d;->a:LV7/g;

    .line 15
    .line 16
    iput-object p2, p0, LX7/d;->b:LV7/k;

    .line 17
    .line 18
    new-instance p1, LX7/f;

    .line 19
    .line 20
    invoke-direct {p1}, LX7/f;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LX7/d;->c:LX7/f;

    .line 24
    .line 25
    new-instance p2, LA8/k0;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    const/4 v1, 0x2

    .line 29
    invoke-direct {p2, p1, v0, v1, v0}, LA8/k0;-><init>(LA8/x;LA8/j0;ILkotlin/jvm/internal/h;)V

    .line 30
    .line 31
    .line 32
    iput-object p2, p0, LX7/d;->d:LA8/k0;

    .line 33
    .line 34
    return-void
.end method

.method public static final synthetic a(LX7/d;)LA8/k0;
    .locals 0

    .line 1
    iget-object p0, p0, LX7/d;->d:LA8/k0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic l(LX7/d;LZ7/f;LX7/a;ZILjava/lang/Object;)LA8/G;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LX7/d;->k(LZ7/f;LX7/a;Z)LA8/G;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final n(LZ7/j;)LC8/h;
    .locals 1

    .line 1
    sget-object v0, LC8/j;->UNRESOLVED_JAVA_CLASS:LC8/j;

    .line 2
    .line 3
    invoke-interface {p0}, LZ7/j;->r()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    filled-new-array {p0}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {v0, p0}, LC8/k;->d(LC8/j;[Ljava/lang/String;)LC8/h;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method


# virtual methods
.method public final b(LZ7/j;LJ7/e;)Z
    .locals 1

    .line 1
    invoke-interface {p1}, LZ7/j;->F()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lf7/q;->y0(Ljava/util/List;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LZ7/x;

    .line 10
    .line 11
    invoke-static {p1}, LZ7/A;->a(LZ7/x;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v0, 0x0

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    return v0

    .line 19
    :cond_0
    sget-object p1, LI7/d;->a:LI7/d;

    .line 20
    .line 21
    invoke-virtual {p1, p2}, LI7/d;->b(LJ7/e;)LJ7/e;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1}, LJ7/h;->h()LA8/h0;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-interface {p1}, LA8/h0;->getParameters()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string p2, "getParameters(...)"

    .line 34
    .line 35
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-static {p1}, Lf7/q;->y0(Ljava/util/List;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, LJ7/g0;

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-interface {p1}, LJ7/g0;->n()LA8/x0;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-nez p1, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    sget-object p2, LA8/x0;->OUT_VARIANCE:LA8/x0;

    .line 54
    .line 55
    if-eq p1, p2, :cond_2

    .line 56
    .line 57
    const/4 v0, 0x1

    .line 58
    :cond_2
    :goto_0
    return v0
.end method

.method public final c(LZ7/j;LX7/a;LA8/h0;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ7/j;",
            "LX7/a;",
            "LA8/h0;",
            ")",
            "Ljava/util/List<",
            "LA8/l0;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, LZ7/j;->z()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const-string v2, "getParameters(...)"

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    invoke-interface {p1}, LZ7/j;->F()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {p3}, LA8/h0;->getParameters()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    xor-int/2addr v0, v1

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v1, 0x0

    .line 36
    :cond_1
    :goto_0
    invoke-interface {p3}, LA8/h0;->getParameters()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0, p1, v0, p3, p2}, LX7/d;->d(LZ7/j;Ljava/util/List;LA8/h0;LX7/a;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1

    .line 50
    :cond_2
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    invoke-interface {p1}, LZ7/j;->F()Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 59
    .line 60
    .line 61
    move-result p3

    .line 62
    const/16 v1, 0xa

    .line 63
    .line 64
    if-eq p2, p3, :cond_4

    .line 65
    .line 66
    new-instance p1, Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-static {v0, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result p3

    .line 83
    if-eqz p3, :cond_3

    .line 84
    .line 85
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    check-cast p3, LJ7/g0;

    .line 90
    .line 91
    new-instance v0, LA8/n0;

    .line 92
    .line 93
    sget-object v1, LC8/j;->MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER:LC8/j;

    .line 94
    .line 95
    invoke-interface {p3}, LJ7/J;->getName()Li8/f;

    .line 96
    .line 97
    .line 98
    move-result-object p3

    .line 99
    invoke-virtual {p3}, Li8/f;->d()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p3

    .line 103
    const-string v2, "asString(...)"

    .line 104
    .line 105
    invoke-static {p3, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    filled-new-array {p3}, [Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p3

    .line 112
    invoke-static {v1, p3}, LC8/k;->d(LC8/j;[Ljava/lang/String;)LC8/h;

    .line 113
    .line 114
    .line 115
    move-result-object p3

    .line 116
    invoke-direct {v0, p3}, LA8/n0;-><init>(LA8/G;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {p1, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_3
    invoke-static {p1}, Lf7/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    return-object p1

    .line 128
    :cond_4
    invoke-interface {p1}, LZ7/j;->F()Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-static {p1}, Lf7/q;->g1(Ljava/lang/Iterable;)Ljava/lang/Iterable;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    new-instance p2, Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-static {p1, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 139
    .line 140
    .line 141
    move-result p3

    .line 142
    invoke-direct {p2, p3}, Ljava/util/ArrayList;-><init>(I)V

    .line 143
    .line 144
    .line 145
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 150
    .line 151
    .line 152
    move-result p3

    .line 153
    if-eqz p3, :cond_5

    .line 154
    .line 155
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p3

    .line 159
    check-cast p3, Lf7/F;

    .line 160
    .line 161
    invoke-virtual {p3}, Lf7/F;->a()I

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    invoke-virtual {p3}, Lf7/F;->b()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p3

    .line 169
    check-cast p3, LZ7/x;

    .line 170
    .line 171
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 172
    .line 173
    .line 174
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    check-cast v1, LJ7/g0;

    .line 179
    .line 180
    sget-object v2, LA8/s0;->COMMON:LA8/s0;

    .line 181
    .line 182
    const/4 v6, 0x7

    .line 183
    const/4 v7, 0x0

    .line 184
    const/4 v3, 0x0

    .line 185
    const/4 v4, 0x0

    .line 186
    const/4 v5, 0x0

    .line 187
    invoke-static/range {v2 .. v7}, LX7/b;->b(LA8/s0;ZZLJ7/g0;ILjava/lang/Object;)LX7/a;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0, p3, v2, v1}, LX7/d;->p(LZ7/x;LX7/a;LJ7/g0;)LA8/l0;

    .line 195
    .line 196
    .line 197
    move-result-object p3

    .line 198
    invoke-interface {p2, p3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    goto :goto_2

    .line 202
    :cond_5
    invoke-static {p2}, Lf7/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    return-object p1
.end method

.method public final d(LZ7/j;Ljava/util/List;LA8/h0;LX7/a;)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ7/j;",
            "Ljava/util/List<",
            "+",
            "LJ7/g0;",
            ">;",
            "LA8/h0;",
            "LX7/a;",
            ")",
            "Ljava/util/List<",
            "LA8/l0;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-static {p2, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, LJ7/g0;

    .line 27
    .line 28
    invoke-virtual {p4}, LX7/a;->c()Ljava/util/Set;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-static {v1, v3, v2}, LF8/a;->l(LJ7/g0;LA8/h0;Ljava/util/Set;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    invoke-static {v1, p4}, LA8/t0;->t(LJ7/g0;LA8/y;)LA8/l0;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    new-instance v8, LA8/J;

    .line 45
    .line 46
    iget-object v2, p0, LX7/d;->a:LV7/g;

    .line 47
    .line 48
    invoke-virtual {v2}, LV7/g;->e()Lz8/n;

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    new-instance v10, LX7/d$a;

    .line 53
    .line 54
    move-object v2, v10

    .line 55
    move-object v3, p0

    .line 56
    move-object v4, v1

    .line 57
    move-object v5, p4

    .line 58
    move-object v6, p3

    .line 59
    move-object v7, p1

    .line 60
    invoke-direct/range {v2 .. v7}, LX7/d$a;-><init>(LX7/d;LJ7/g0;LX7/a;LA8/h0;LZ7/j;)V

    .line 61
    .line 62
    .line 63
    invoke-direct {v8, v9, v10}, LA8/J;-><init>(Lz8/n;Lt7/a;)V

    .line 64
    .line 65
    .line 66
    iget-object v2, p0, LX7/d;->c:LX7/f;

    .line 67
    .line 68
    invoke-interface {p1}, LZ7/j;->z()Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    invoke-virtual {p4, v3}, LX7/a;->j(Z)LX7/a;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    iget-object v4, p0, LX7/d;->d:LA8/k0;

    .line 77
    .line 78
    invoke-virtual {v2, v1, v3, v4, v8}, LX7/f;->a(LJ7/g0;LA8/y;LA8/k0;LA8/G;)LA8/l0;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    :goto_1
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    return-object v0
.end method

.method public final e(LZ7/j;LX7/a;LA8/O;)LA8/O;
    .locals 8

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    invoke-virtual {p3}, LA8/G;->I0()LA8/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    :goto_0
    move-object v1, v0

    .line 11
    goto :goto_2

    .line 12
    :cond_1
    :goto_1
    new-instance v0, LV7/d;

    .line 13
    .line 14
    iget-object v2, p0, LX7/d;->a:LV7/g;

    .line 15
    .line 16
    const/4 v5, 0x4

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    move-object v1, v0

    .line 20
    move-object v3, p1

    .line 21
    invoke-direct/range {v1 .. v6}, LV7/d;-><init>(LV7/g;LZ7/d;ZILkotlin/jvm/internal/h;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0}, LA8/e0;->b(LK7/g;)LA8/d0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :goto_2
    invoke-virtual {p0, p1, p2}, LX7/d;->f(LZ7/j;LX7/a;)LA8/h0;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const/4 v0, 0x0

    .line 34
    if-nez v2, :cond_2

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_2
    invoke-virtual {p0, p2}, LX7/d;->i(LX7/a;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz p3, :cond_3

    .line 42
    .line 43
    invoke-virtual {p3}, LA8/G;->J0()LA8/h0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :cond_3
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    invoke-interface {p1}, LZ7/j;->z()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_4

    .line 58
    .line 59
    if-eqz v4, :cond_4

    .line 60
    .line 61
    const/4 p1, 0x1

    .line 62
    invoke-virtual {p3, p1}, LA8/O;->Q0(Z)LA8/O;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    return-object p1

    .line 67
    :cond_4
    invoke-virtual {p0, p1, p2, v2}, LX7/d;->c(LZ7/j;LX7/a;LA8/h0;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    const/16 v6, 0x10

    .line 72
    .line 73
    const/4 v7, 0x0

    .line 74
    const/4 v5, 0x0

    .line 75
    invoke-static/range {v1 .. v7}, LA8/H;->j(LA8/d0;LA8/h0;Ljava/util/List;ZLB8/g;ILjava/lang/Object;)LA8/O;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1
.end method

.method public final f(LZ7/j;LX7/a;)LA8/h0;
    .locals 3

    .line 1
    invoke-interface {p1}, LZ7/j;->e()LZ7/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LX7/d;->g(LZ7/j;)LA8/h0;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    instance-of v1, v0, LZ7/g;

    .line 13
    .line 14
    if-eqz v1, :cond_4

    .line 15
    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, LZ7/g;

    .line 18
    .line 19
    invoke-interface {v1}, LZ7/g;->d()Li8/c;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_3

    .line 24
    .line 25
    invoke-virtual {p0, p1, p2, v2}, LX7/d;->j(LZ7/j;LX7/a;Li8/c;)LJ7/e;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    if-nez p2, :cond_1

    .line 30
    .line 31
    iget-object p2, p0, LX7/d;->a:LV7/g;

    .line 32
    .line 33
    invoke-virtual {p2}, LV7/g;->a()LV7/b;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2}, LV7/b;->n()LV7/i;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-interface {p2, v1}, LV7/i;->a(LZ7/g;)LJ7/e;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    :cond_1
    if-eqz p2, :cond_2

    .line 46
    .line 47
    invoke-interface {p2}, LJ7/h;->h()LA8/h0;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    if-nez p2, :cond_6

    .line 52
    .line 53
    :cond_2
    invoke-virtual {p0, p1}, LX7/d;->g(LZ7/j;)LA8/h0;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    goto :goto_0

    .line 58
    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string p2, "Class type should have a FQ name: "

    .line 64
    .line 65
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    new-instance p2, Ljava/lang/AssertionError;

    .line 76
    .line 77
    invoke-direct {p2, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    throw p2

    .line 81
    :cond_4
    instance-of p1, v0, LZ7/y;

    .line 82
    .line 83
    if-eqz p1, :cond_7

    .line 84
    .line 85
    iget-object p1, p0, LX7/d;->b:LV7/k;

    .line 86
    .line 87
    check-cast v0, LZ7/y;

    .line 88
    .line 89
    invoke-interface {p1, v0}, LV7/k;->a(LZ7/y;)LJ7/g0;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-eqz p1, :cond_5

    .line 94
    .line 95
    invoke-interface {p1}, LJ7/g0;->h()LA8/h0;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    goto :goto_0

    .line 100
    :cond_5
    const/4 p2, 0x0

    .line 101
    :cond_6
    :goto_0
    return-object p2

    .line 102
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 103
    .line 104
    new-instance p2, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 107
    .line 108
    .line 109
    const-string v1, "Unknown classifier kind: "

    .line 110
    .line 111
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p1
.end method

.method public final g(LZ7/j;)LA8/h0;
    .locals 2

    .line 1
    new-instance v0, Li8/c;

    .line 2
    .line 3
    invoke-interface {p1}, LZ7/j;->A()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Li8/b;->m(Li8/c;)Li8/b;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v0, "topLevel(...)"

    .line 15
    .line 16
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LX7/d;->a:LV7/g;

    .line 20
    .line 21
    invoke-virtual {v0}, LV7/g;->a()LV7/b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, LV7/b;->b()Lb8/j;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lb8/j;->d()Lw8/k;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lw8/k;->r()LJ7/K;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, p1, v1}, LJ7/K;->d(Li8/b;Ljava/util/List;)LJ7/e;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {p1}, LJ7/h;->h()LA8/h0;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-string v0, "getTypeConstructor(...)"

    .line 55
    .line 56
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-object p1
.end method

.method public final h(LA8/x0;LJ7/g0;)Z
    .locals 3

    .line 1
    invoke-interface {p2}, LJ7/g0;->n()LA8/x0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LA8/x0;->INVARIANT:LA8/x0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    return v2

    .line 11
    :cond_0
    invoke-interface {p2}, LJ7/g0;->n()LA8/x0;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    if-eq p1, p2, :cond_1

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    :cond_1
    return v2
.end method

.method public final i(LX7/a;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, LX7/a;->g()LX7/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LX7/c;->FLEXIBLE_LOWER_BOUND:LX7/c;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    return v2

    .line 11
    :cond_0
    invoke-virtual {p1}, LX7/a;->h()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, LX7/a;->b()LA8/s0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    sget-object v0, LA8/s0;->SUPERTYPE:LA8/s0;

    .line 22
    .line 23
    if-eq p1, v0, :cond_1

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    :cond_1
    return v2
.end method

.method public final j(LZ7/j;LX7/a;Li8/c;)LJ7/e;
    .locals 7

    .line 1
    invoke-virtual {p2}, LX7/a;->h()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, LX7/e;->a()Li8/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, LX7/d;->a:LV7/g;

    .line 18
    .line 19
    invoke-virtual {p1}, LV7/g;->a()LV7/b;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, LV7/b;->p()LG7/j;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, LG7/j;->c()LJ7/e;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    :cond_0
    sget-object v6, LI7/d;->a:LI7/d;

    .line 33
    .line 34
    iget-object v0, p0, LX7/d;->a:LV7/g;

    .line 35
    .line 36
    invoke-virtual {v0}, LV7/g;->d()LJ7/H;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v0}, LJ7/H;->o()LG7/h;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const/4 v4, 0x4

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v3, 0x0

    .line 47
    move-object v0, v6

    .line 48
    move-object v1, p3

    .line 49
    invoke-static/range {v0 .. v5}, LI7/d;->f(LI7/d;Li8/c;LG7/h;Ljava/lang/Integer;ILjava/lang/Object;)LJ7/e;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    if-nez p3, :cond_1

    .line 54
    .line 55
    const/4 p1, 0x0

    .line 56
    return-object p1

    .line 57
    :cond_1
    invoke-virtual {v6, p3}, LI7/d;->d(LJ7/e;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    invoke-virtual {p2}, LX7/a;->g()LX7/c;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sget-object v1, LX7/c;->FLEXIBLE_LOWER_BOUND:LX7/c;

    .line 68
    .line 69
    if-eq v0, v1, :cond_2

    .line 70
    .line 71
    invoke-virtual {p2}, LX7/a;->b()LA8/s0;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    sget-object v0, LA8/s0;->SUPERTYPE:LA8/s0;

    .line 76
    .line 77
    if-eq p2, v0, :cond_2

    .line 78
    .line 79
    invoke-virtual {p0, p1, p3}, LX7/d;->b(LZ7/j;LJ7/e;)Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_3

    .line 84
    .line 85
    :cond_2
    invoke-virtual {v6, p3}, LI7/d;->b(LJ7/e;)LJ7/e;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    return-object p1

    .line 90
    :cond_3
    return-object p3
.end method

.method public final k(LZ7/f;LX7/a;Z)LA8/G;
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "arrayType"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v1, "attr"

    .line 8
    .line 9
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1}, LZ7/f;->q()LZ7/x;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    instance-of v2, v1, LZ7/v;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    move-object v2, v1

    .line 22
    check-cast v2, LZ7/v;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v2, v3

    .line 26
    :goto_0
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-interface {v2}, LZ7/v;->getType()LG7/i;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    :cond_1
    new-instance v2, LV7/d;

    .line 33
    .line 34
    iget-object v4, p0, LX7/d;->a:LV7/g;

    .line 35
    .line 36
    invoke-direct {v2, v4, p1, v0}, LV7/d;-><init>(LV7/g;LZ7/d;Z)V

    .line 37
    .line 38
    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    iget-object p1, p0, LX7/d;->a:LV7/g;

    .line 42
    .line 43
    invoke-virtual {p1}, LV7/g;->d()LJ7/H;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-interface {p1}, LJ7/H;->o()LG7/h;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1, v3}, LG7/h;->O(LG7/i;)LA8/O;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    new-instance p3, LK7/k;

    .line 59
    .line 60
    invoke-virtual {p1}, LA8/G;->getAnnotations()LK7/g;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const/4 v3, 0x2

    .line 65
    new-array v3, v3, [LK7/g;

    .line 66
    .line 67
    const/4 v4, 0x0

    .line 68
    aput-object v1, v3, v4

    .line 69
    .line 70
    aput-object v2, v3, v0

    .line 71
    .line 72
    invoke-direct {p3, v3}, LK7/k;-><init>([LK7/g;)V

    .line 73
    .line 74
    .line 75
    invoke-static {p1, p3}, LF8/a;->x(LA8/G;LK7/g;)LA8/G;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    const-string p3, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"

    .line 80
    .line 81
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    check-cast p1, LA8/O;

    .line 85
    .line 86
    invoke-virtual {p2}, LX7/a;->h()Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-eqz p2, :cond_2

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    invoke-virtual {p1, v0}, LA8/O;->Q0(Z)LA8/O;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-static {p1, p2}, LA8/H;->d(LA8/O;LA8/O;)LA8/w0;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    :goto_1
    return-object p1

    .line 102
    :cond_3
    sget-object v3, LA8/s0;->COMMON:LA8/s0;

    .line 103
    .line 104
    invoke-virtual {p2}, LX7/a;->h()Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    const/4 v7, 0x6

    .line 109
    const/4 v8, 0x0

    .line 110
    const/4 v5, 0x0

    .line 111
    const/4 v6, 0x0

    .line 112
    invoke-static/range {v3 .. v8}, LX7/b;->b(LA8/s0;ZZLJ7/g0;ILjava/lang/Object;)LX7/a;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p0, v1, p1}, LX7/d;->o(LZ7/x;LX7/a;)LA8/G;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p2}, LX7/a;->h()Z

    .line 121
    .line 122
    .line 123
    move-result p2

    .line 124
    const-string v1, "getArrayType(...)"

    .line 125
    .line 126
    if-eqz p2, :cond_5

    .line 127
    .line 128
    if-eqz p3, :cond_4

    .line 129
    .line 130
    sget-object p2, LA8/x0;->OUT_VARIANCE:LA8/x0;

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_4
    sget-object p2, LA8/x0;->INVARIANT:LA8/x0;

    .line 134
    .line 135
    :goto_2
    iget-object p3, p0, LX7/d;->a:LV7/g;

    .line 136
    .line 137
    invoke-virtual {p3}, LV7/g;->d()LJ7/H;

    .line 138
    .line 139
    .line 140
    move-result-object p3

    .line 141
    invoke-interface {p3}, LJ7/H;->o()LG7/h;

    .line 142
    .line 143
    .line 144
    move-result-object p3

    .line 145
    invoke-virtual {p3, p2, p1, v2}, LG7/h;->m(LA8/x0;LA8/G;LK7/g;)LA8/O;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    return-object p1

    .line 153
    :cond_5
    iget-object p2, p0, LX7/d;->a:LV7/g;

    .line 154
    .line 155
    invoke-virtual {p2}, LV7/g;->d()LJ7/H;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    invoke-interface {p2}, LJ7/H;->o()LG7/h;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    sget-object p3, LA8/x0;->INVARIANT:LA8/x0;

    .line 164
    .line 165
    invoke-virtual {p2, p3, p1, v2}, LG7/h;->m(LA8/x0;LA8/G;LK7/g;)LA8/O;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    iget-object p3, p0, LX7/d;->a:LV7/g;

    .line 173
    .line 174
    invoke-virtual {p3}, LV7/g;->d()LJ7/H;

    .line 175
    .line 176
    .line 177
    move-result-object p3

    .line 178
    invoke-interface {p3}, LJ7/H;->o()LG7/h;

    .line 179
    .line 180
    .line 181
    move-result-object p3

    .line 182
    sget-object v1, LA8/x0;->OUT_VARIANCE:LA8/x0;

    .line 183
    .line 184
    invoke-virtual {p3, v1, p1, v2}, LG7/h;->m(LA8/x0;LA8/G;LK7/g;)LA8/O;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-virtual {p1, v0}, LA8/O;->Q0(Z)LA8/O;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-static {p2, p1}, LA8/H;->d(LA8/O;LA8/O;)LA8/w0;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    return-object p1
.end method

.method public final m(LZ7/j;LX7/a;)LA8/G;
    .locals 3

    .line 1
    invoke-virtual {p2}, LX7/a;->h()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, LX7/a;->b()LA8/s0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, LA8/s0;->SUPERTYPE:LA8/s0;

    .line 12
    .line 13
    if-eq v0, v1, :cond_0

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
    invoke-interface {p1}, LZ7/j;->z()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x0

    .line 23
    if-nez v1, :cond_2

    .line 24
    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0, p1, p2, v2}, LX7/d;->e(LZ7/j;LX7/a;LA8/O;)LA8/O;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-static {p1}, LX7/d;->n(LZ7/j;)LC8/h;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    :goto_1
    return-object p2

    .line 39
    :cond_2
    sget-object v0, LX7/c;->FLEXIBLE_LOWER_BOUND:LX7/c;

    .line 40
    .line 41
    invoke-virtual {p2, v0}, LX7/a;->l(LX7/c;)LX7/a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0, p1, v0, v2}, LX7/d;->e(LZ7/j;LX7/a;LA8/O;)LA8/O;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-nez v0, :cond_3

    .line 50
    .line 51
    invoke-static {p1}, LX7/d;->n(LZ7/j;)LC8/h;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    return-object p1

    .line 56
    :cond_3
    sget-object v2, LX7/c;->FLEXIBLE_UPPER_BOUND:LX7/c;

    .line 57
    .line 58
    invoke-virtual {p2, v2}, LX7/a;->l(LX7/c;)LX7/a;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p0, p1, p2, v0}, LX7/d;->e(LZ7/j;LX7/a;LA8/O;)LA8/O;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    if-nez p2, :cond_4

    .line 67
    .line 68
    invoke-static {p1}, LX7/d;->n(LZ7/j;)LC8/h;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    return-object p1

    .line 73
    :cond_4
    if-eqz v1, :cond_5

    .line 74
    .line 75
    new-instance p1, LX7/h;

    .line 76
    .line 77
    invoke-direct {p1, v0, p2}, LX7/h;-><init>(LA8/O;LA8/O;)V

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_5
    invoke-static {v0, p2}, LA8/H;->d(LA8/O;LA8/O;)LA8/w0;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    :goto_2
    return-object p1
.end method

.method public final o(LZ7/x;LX7/a;)LA8/G;
    .locals 7

    .line 1
    const-string v0, "attr"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LZ7/v;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    check-cast p1, LZ7/v;

    .line 11
    .line 12
    invoke-interface {p1}, LZ7/v;->getType()LG7/i;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object p2, p0, LX7/d;->a:LV7/g;

    .line 19
    .line 20
    invoke-virtual {p2}, LV7/g;->d()LJ7/H;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-interface {p2}, LJ7/H;->o()LG7/h;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p2, p1}, LG7/h;->R(LG7/i;)LA8/O;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object p1, p0, LX7/d;->a:LV7/g;

    .line 34
    .line 35
    invoke-virtual {p1}, LV7/g;->d()LJ7/H;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-interface {p1}, LJ7/H;->o()LG7/h;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, LG7/h;->Z()LA8/O;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    :goto_0
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    instance-of v0, p1, LZ7/j;

    .line 52
    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    check-cast p1, LZ7/j;

    .line 56
    .line 57
    invoke-virtual {p0, p1, p2}, LX7/d;->m(LZ7/j;LX7/a;)LA8/G;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    instance-of v0, p1, LZ7/f;

    .line 63
    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    move-object v2, p1

    .line 67
    check-cast v2, LZ7/f;

    .line 68
    .line 69
    const/4 v5, 0x4

    .line 70
    const/4 v6, 0x0

    .line 71
    const/4 v4, 0x0

    .line 72
    move-object v1, p0

    .line 73
    move-object v3, p2

    .line 74
    invoke-static/range {v1 .. v6}, LX7/d;->l(LX7/d;LZ7/f;LX7/a;ZILjava/lang/Object;)LA8/G;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    instance-of v0, p1, LZ7/C;

    .line 80
    .line 81
    const-string v1, "getDefaultBound(...)"

    .line 82
    .line 83
    if-eqz v0, :cond_5

    .line 84
    .line 85
    check-cast p1, LZ7/C;

    .line 86
    .line 87
    invoke-interface {p1}, LZ7/C;->D()LZ7/x;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-eqz p1, :cond_4

    .line 92
    .line 93
    invoke-virtual {p0, p1, p2}, LX7/d;->o(LZ7/x;LX7/a;)LA8/G;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-nez p1, :cond_6

    .line 98
    .line 99
    :cond_4
    iget-object p1, p0, LX7/d;->a:LV7/g;

    .line 100
    .line 101
    invoke-virtual {p1}, LV7/g;->d()LJ7/H;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-interface {p1}, LJ7/H;->o()LG7/h;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p1}, LG7/h;->y()LA8/O;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_5
    if-nez p1, :cond_7

    .line 118
    .line 119
    iget-object p1, p0, LX7/d;->a:LV7/g;

    .line 120
    .line 121
    invoke-virtual {p1}, LV7/g;->d()LJ7/H;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-interface {p1}, LJ7/H;->o()LG7/h;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1}, LG7/h;->y()LA8/O;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    :cond_6
    :goto_1
    return-object p1

    .line 137
    :cond_7
    new-instance p2, Ljava/lang/UnsupportedOperationException;

    .line 138
    .line 139
    new-instance v0, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 142
    .line 143
    .line 144
    const-string v1, "Unsupported type: "

    .line 145
    .line 146
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-direct {p2, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p2
.end method

.method public final p(LZ7/x;LX7/a;LJ7/g0;)LA8/l0;
    .locals 8

    .line 1
    instance-of v0, p1, LZ7/C;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    check-cast p1, LZ7/C;

    .line 6
    .line 7
    invoke-interface {p1}, LZ7/C;->D()LZ7/x;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p1}, LZ7/C;->J()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    sget-object v1, LA8/x0;->OUT_VARIANCE:LA8/x0;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object v1, LA8/x0;->IN_VARIANCE:LA8/x0;

    .line 21
    .line 22
    :goto_0
    if-eqz v0, :cond_3

    .line 23
    .line 24
    invoke-virtual {p0, v1, p3}, LX7/d;->h(LA8/x0;LJ7/g0;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    iget-object p2, p0, LX7/d;->a:LV7/g;

    .line 32
    .line 33
    invoke-static {p2, p1}, LS7/J;->a(LV7/g;LZ7/C;)LK7/c;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    sget-object v2, LA8/s0;->COMMON:LA8/s0;

    .line 38
    .line 39
    const/4 v6, 0x7

    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v5, 0x0

    .line 44
    invoke-static/range {v2 .. v7}, LX7/b;->b(LA8/s0;ZZLJ7/g0;ILjava/lang/Object;)LX7/a;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p0, v0, p2}, LX7/d;->o(LZ7/x;LX7/a;)LA8/G;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    sget-object v0, LK7/g;->a:LK7/g$a;

    .line 55
    .line 56
    invoke-virtual {p2}, LA8/G;->getAnnotations()LK7/g;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {v2, p1}, Lf7/q;->G0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v0, p1}, LK7/g$a;->a(Ljava/util/List;)LK7/g;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-static {p2, p1}, LF8/a;->x(LA8/G;LK7/g;)LA8/G;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    :cond_2
    invoke-static {p2, v1, p3}, LF8/a;->f(LA8/G;LA8/x0;LJ7/g0;)LA8/l0;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    goto :goto_2

    .line 77
    :cond_3
    :goto_1
    invoke-static {p3, p2}, LA8/t0;->t(LJ7/g0;LA8/y;)LA8/l0;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    :goto_2
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_4
    new-instance p3, LA8/n0;

    .line 86
    .line 87
    sget-object v0, LA8/x0;->INVARIANT:LA8/x0;

    .line 88
    .line 89
    invoke-virtual {p0, p1, p2}, LX7/d;->o(LZ7/x;LX7/a;)LA8/G;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-direct {p3, v0, p1}, LA8/n0;-><init>(LA8/x0;LA8/G;)V

    .line 94
    .line 95
    .line 96
    move-object p1, p3

    .line 97
    :goto_3
    return-object p1
.end method
