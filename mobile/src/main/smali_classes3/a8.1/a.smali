.class public abstract La8/a;
.super Ljava/lang/Object;
.source "AbstractSignatureParts.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La8/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TAnnotation:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic a(La8/a;LE8/i;LS7/y;)LS7/y;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, La8/a;->c(LE8/i;LS7/y;)LS7/y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public A(LE8/i;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return p1
.end method

.method public final B(La8/i;La8/i;)La8/i;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-object p2

    .line 4
    :cond_0
    if-nez p2, :cond_1

    .line 5
    .line 6
    return-object p1

    .line 7
    :cond_1
    invoke-virtual {p1}, La8/i;->d()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    invoke-virtual {p2}, La8/i;->d()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    return-object p2

    .line 20
    :cond_2
    invoke-virtual {p1}, La8/i;->d()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_3

    .line 25
    .line 26
    invoke-virtual {p2}, La8/i;->d()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    return-object p1

    .line 33
    :cond_3
    invoke-virtual {p1}, La8/i;->c()La8/h;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p2}, La8/i;->c()La8/h;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-gez v0, :cond_4

    .line 46
    .line 47
    return-object p2

    .line 48
    :cond_4
    invoke-virtual {p1}, La8/i;->c()La8/h;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p2}, La8/i;->c()La8/h;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-lez v0, :cond_5

    .line 61
    .line 62
    return-object p1

    .line 63
    :cond_5
    return-object p2
.end method

.method public final C(LE8/i;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE8/i;",
            ")",
            "Ljava/util/List<",
            "La8/a$a;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, La8/a;->v()LE8/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, La8/a$a;

    .line 6
    .line 7
    invoke-virtual {p0}, La8/a;->n()LS7/y;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p0, p1, v2}, La8/a;->c(LE8/i;LS7/y;)LS7/y;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v1, p1, v2, v3}, La8/a$a;-><init>(LE8/i;LS7/y;LE8/n;)V

    .line 17
    .line 18
    .line 19
    new-instance p1, La8/a$d;

    .line 20
    .line 21
    invoke-direct {p1, p0, v0}, La8/a$d;-><init>(La8/a;LE8/o;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v1, p1}, La8/a;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public final b(LE8/i;Ljava/lang/Iterable;La8/q;Z)Lkotlin/jvm/functions/Function1;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE8/i;",
            "Ljava/lang/Iterable<",
            "+",
            "LE8/i;",
            ">;",
            "La8/q;",
            "Z)",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "La8/e;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "overrides"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, La8/a;->C(LE8/i;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    .line 17
    const/16 v2, 0xa

    .line 18
    .line 19
    invoke-static {p2, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, LE8/i;

    .line 41
    .line 42
    invoke-virtual {p0, v3}, La8/a;->C(LE8/i;)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-virtual {p0}, La8/a;->r()Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    const/4 v3, 0x1

    .line 55
    if-nez v2, :cond_4

    .line 56
    .line 57
    invoke-virtual {p0}, La8/a;->x()Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_3

    .line 62
    .line 63
    instance-of v2, p2, Ljava/util/Collection;

    .line 64
    .line 65
    if-eqz v2, :cond_1

    .line 66
    .line 67
    move-object v2, p2

    .line 68
    check-cast v2, Ljava/util/Collection;

    .line 69
    .line 70
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_1
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    :cond_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-eqz v2, :cond_3

    .line 86
    .line 87
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    check-cast v2, LE8/i;

    .line 92
    .line 93
    invoke-virtual {p0, p1, v2}, La8/a;->y(LE8/i;LE8/i;)Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    xor-int/2addr v2, v3

    .line 98
    if-eqz v2, :cond_2

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    goto :goto_3

    .line 106
    :cond_4
    :goto_2
    move p1, v3

    .line 107
    :goto_3
    new-array p2, p1, [La8/e;

    .line 108
    .line 109
    const/4 v2, 0x0

    .line 110
    move v4, v2

    .line 111
    :goto_4
    if-ge v4, p1, :cond_a

    .line 112
    .line 113
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    check-cast v5, La8/a$a;

    .line 118
    .line 119
    invoke-virtual {p0, v5}, La8/a;->e(La8/a$a;)La8/e;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    new-instance v6, Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    :cond_5
    :goto_5
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 133
    .line 134
    .line 135
    move-result v8

    .line 136
    if-eqz v8, :cond_7

    .line 137
    .line 138
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    check-cast v8, Ljava/util/List;

    .line 143
    .line 144
    invoke-static {v8, v4}, Lf7/q;->o0(Ljava/util/List;I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    check-cast v8, La8/a$a;

    .line 149
    .line 150
    if-eqz v8, :cond_6

    .line 151
    .line 152
    invoke-virtual {v8}, La8/a$a;->b()LE8/i;

    .line 153
    .line 154
    .line 155
    move-result-object v8

    .line 156
    if-eqz v8, :cond_6

    .line 157
    .line 158
    invoke-virtual {p0, v8}, La8/a;->d(LE8/i;)La8/e;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    goto :goto_6

    .line 163
    :cond_6
    const/4 v8, 0x0

    .line 164
    :goto_6
    if-eqz v8, :cond_5

    .line 165
    .line 166
    invoke-interface {v6, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    goto :goto_5

    .line 170
    :cond_7
    if-nez v4, :cond_8

    .line 171
    .line 172
    invoke-virtual {p0}, La8/a;->x()Z

    .line 173
    .line 174
    .line 175
    move-result v7

    .line 176
    if-eqz v7, :cond_8

    .line 177
    .line 178
    move v7, v3

    .line 179
    goto :goto_7

    .line 180
    :cond_8
    move v7, v2

    .line 181
    :goto_7
    if-nez v4, :cond_9

    .line 182
    .line 183
    invoke-virtual {p0}, La8/a;->o()Z

    .line 184
    .line 185
    .line 186
    move-result v8

    .line 187
    if-eqz v8, :cond_9

    .line 188
    .line 189
    move v8, v3

    .line 190
    goto :goto_8

    .line 191
    :cond_9
    move v8, v2

    .line 192
    :goto_8
    invoke-static {v5, v6, v7, v8, p4}, La8/s;->a(La8/e;Ljava/util/Collection;ZZZ)La8/e;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    aput-object v5, p2, v4

    .line 197
    .line 198
    add-int/lit8 v4, v4, 0x1

    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_a
    new-instance p1, La8/a$b;

    .line 202
    .line 203
    invoke-direct {p1, p3, p2}, La8/a$b;-><init>(La8/q;[La8/e;)V

    .line 204
    .line 205
    .line 206
    return-object p1
.end method

.method public final c(LE8/i;LS7/y;)LS7/y;
    .locals 1

    .line 1
    invoke-virtual {p0}, La8/a;->i()LS7/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, La8/a;->j(LE8/i;)Ljava/lang/Iterable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p2, p1}, LS7/a;->c(LS7/y;Ljava/lang/Iterable;)LS7/y;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final d(LE8/i;)La8/e;
    .locals 6

    .line 1
    invoke-virtual {p0, p1}, La8/a;->t(LE8/i;)La8/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0, p1}, La8/a;->q(LE8/i;)LE8/i;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, v2}, La8/a;->t(LE8/i;)La8/h;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v2, v1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    move-object v2, v0

    .line 22
    :goto_0
    invoke-virtual {p0}, La8/a;->v()LE8/o;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    sget-object v4, LI7/c;->a:LI7/c;

    .line 27
    .line 28
    invoke-interface {v3, p1}, LE8/o;->I(LE8/i;)LE8/j;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-virtual {p0, v5}, La8/a;->s(LE8/i;)Li8/d;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {v4, v5}, LI7/c;->l(Li8/d;)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    sget-object v1, La8/f;->READ_ONLY:La8/f;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-interface {v3, p1}, LE8/o;->h(LE8/i;)LE8/j;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {p0, v3}, La8/a;->s(LE8/i;)Li8/d;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v4, v3}, LI7/c;->k(Li8/d;)Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_3

    .line 58
    .line 59
    sget-object v1, La8/f;->MUTABLE:La8/f;

    .line 60
    .line 61
    :cond_3
    :goto_1
    invoke-virtual {p0}, La8/a;->v()LE8/o;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-interface {v3, p1}, LE8/o;->e0(LE8/i;)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    const/4 v4, 0x1

    .line 70
    const/4 v5, 0x0

    .line 71
    if-nez v3, :cond_5

    .line 72
    .line 73
    invoke-virtual {p0, p1}, La8/a;->A(LE8/i;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_4

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_4
    move p1, v5

    .line 81
    goto :goto_3

    .line 82
    :cond_5
    :goto_2
    move p1, v4

    .line 83
    :goto_3
    new-instance v3, La8/e;

    .line 84
    .line 85
    if-eq v2, v0, :cond_6

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_6
    move v4, v5

    .line 89
    :goto_4
    invoke-direct {v3, v2, v1, p1, v4}, La8/e;-><init>(La8/h;La8/f;ZZ)V

    .line 90
    .line 91
    .line 92
    return-object v3
.end method

.method public final e(La8/a$a;)La8/e;
    .locals 11

    .line 1
    invoke-virtual {p1}, La8/a$a;->b()LE8/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, La8/a;->v()LE8/o;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1}, La8/a$a;->c()LE8/n;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-interface {v0, v2}, LE8/o;->w0(LE8/n;)LE8/t;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v0, v1

    .line 24
    :goto_0
    sget-object v2, LE8/t;->IN:LE8/t;

    .line 25
    .line 26
    if-ne v0, v2, :cond_1

    .line 27
    .line 28
    sget-object p1, La8/e;->e:La8/e$a;

    .line 29
    .line 30
    invoke-virtual {p1}, La8/e$a;->a()La8/e;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_1
    invoke-virtual {p1}, La8/a$a;->c()LE8/n;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/4 v2, 0x0

    .line 40
    const/4 v3, 0x1

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    move v0, v3

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    move v0, v2

    .line 46
    :goto_1
    invoke-virtual {p1}, La8/a$a;->b()LE8/i;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    if-eqz v4, :cond_3

    .line 51
    .line 52
    invoke-virtual {p0, v4}, La8/a;->j(LE8/i;)Ljava/lang/Iterable;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    if-nez v4, :cond_4

    .line 57
    .line 58
    :cond_3
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    :cond_4
    invoke-virtual {p0}, La8/a;->v()LE8/o;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-virtual {p1}, La8/a$a;->b()LE8/i;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    if-eqz v6, :cond_5

    .line 71
    .line 72
    invoke-interface {v5, v6}, LE8/o;->p0(LE8/i;)LE8/m;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    if-eqz v6, :cond_5

    .line 77
    .line 78
    invoke-interface {v5, v6}, LE8/o;->y0(LE8/m;)LE8/n;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    goto :goto_2

    .line 83
    :cond_5
    move-object v5, v1

    .line 84
    :goto_2
    invoke-virtual {p0}, La8/a;->m()LS7/b;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    sget-object v7, LS7/b;->TYPE_PARAMETER_BOUNDS:LS7/b;

    .line 89
    .line 90
    if-ne v6, v7, :cond_6

    .line 91
    .line 92
    move v6, v3

    .line 93
    goto :goto_3

    .line 94
    :cond_6
    move v6, v2

    .line 95
    :goto_3
    if-nez v0, :cond_7

    .line 96
    .line 97
    goto :goto_5

    .line 98
    :cond_7
    if-nez v6, :cond_a

    .line 99
    .line 100
    invoke-virtual {p0}, La8/a;->p()Z

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    if-eqz v7, :cond_a

    .line 105
    .line 106
    invoke-virtual {p1}, La8/a$a;->b()LE8/i;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    if-eqz v7, :cond_a

    .line 111
    .line 112
    invoke-virtual {p0, v7}, La8/a;->w(LE8/i;)Z

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    if-ne v7, v3, :cond_a

    .line 117
    .line 118
    invoke-virtual {p0}, La8/a;->l()Ljava/lang/Iterable;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    new-instance v8, Ljava/util/ArrayList;

    .line 123
    .line 124
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 125
    .line 126
    .line 127
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    :cond_8
    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 132
    .line 133
    .line 134
    move-result v9

    .line 135
    if-eqz v9, :cond_9

    .line 136
    .line 137
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v9

    .line 141
    invoke-virtual {p0}, La8/a;->i()LS7/a;

    .line 142
    .line 143
    .line 144
    move-result-object v10

    .line 145
    invoke-virtual {v10, v9}, LS7/a;->m(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v10

    .line 149
    xor-int/2addr v10, v3

    .line 150
    if-eqz v10, :cond_8

    .line 151
    .line 152
    invoke-interface {v8, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_9
    invoke-static {v8, v4}, Lf7/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    goto :goto_5

    .line 161
    :cond_a
    invoke-virtual {p0}, La8/a;->l()Ljava/lang/Iterable;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    invoke-static {v7, v4}, Lf7/q;->F0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    :goto_5
    invoke-virtual {p0}, La8/a;->i()LS7/a;

    .line 170
    .line 171
    .line 172
    move-result-object v7

    .line 173
    invoke-virtual {v7, v4}, LS7/a;->e(Ljava/lang/Iterable;)La8/f;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    invoke-virtual {p0}, La8/a;->i()LS7/a;

    .line 178
    .line 179
    .line 180
    move-result-object v8

    .line 181
    new-instance v9, La8/a$c;

    .line 182
    .line 183
    invoke-direct {v9, p0, p1}, La8/a$c;-><init>(La8/a;La8/a$a;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v8, v4, v9}, LS7/a;->f(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)La8/i;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    if-eqz v4, :cond_c

    .line 191
    .line 192
    new-instance p1, La8/e;

    .line 193
    .line 194
    invoke-virtual {v4}, La8/i;->c()La8/h;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-virtual {v4}, La8/i;->c()La8/h;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    sget-object v6, La8/h;->NOT_NULL:La8/h;

    .line 203
    .line 204
    if-ne v1, v6, :cond_b

    .line 205
    .line 206
    if-eqz v5, :cond_b

    .line 207
    .line 208
    move v2, v3

    .line 209
    :cond_b
    invoke-virtual {v4}, La8/i;->d()Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    invoke-direct {p1, v0, v7, v2, v1}, La8/e;-><init>(La8/h;La8/f;ZZ)V

    .line 214
    .line 215
    .line 216
    return-object p1

    .line 217
    :cond_c
    if-nez v0, :cond_e

    .line 218
    .line 219
    if-eqz v6, :cond_d

    .line 220
    .line 221
    goto :goto_6

    .line 222
    :cond_d
    sget-object v0, LS7/b;->TYPE_USE:LS7/b;

    .line 223
    .line 224
    goto :goto_7

    .line 225
    :cond_e
    :goto_6
    invoke-virtual {p0}, La8/a;->m()LS7/b;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    :goto_7
    invoke-virtual {p1}, La8/a$a;->a()LS7/y;

    .line 230
    .line 231
    .line 232
    move-result-object v4

    .line 233
    if-eqz v4, :cond_f

    .line 234
    .line 235
    invoke-virtual {v4, v0}, LS7/y;->a(LS7/b;)LS7/r;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    goto :goto_8

    .line 240
    :cond_f
    move-object v0, v1

    .line 241
    :goto_8
    if-eqz v5, :cond_10

    .line 242
    .line 243
    invoke-virtual {p0, v5}, La8/a;->k(LE8/n;)La8/i;

    .line 244
    .line 245
    .line 246
    move-result-object v4

    .line 247
    goto :goto_9

    .line 248
    :cond_10
    move-object v4, v1

    .line 249
    :goto_9
    const/4 v6, 0x2

    .line 250
    if-eqz v4, :cond_11

    .line 251
    .line 252
    sget-object v8, La8/h;->NOT_NULL:La8/h;

    .line 253
    .line 254
    invoke-static {v4, v8, v2, v6, v1}, La8/i;->b(La8/i;La8/h;ZILjava/lang/Object;)La8/i;

    .line 255
    .line 256
    .line 257
    move-result-object v8

    .line 258
    if-nez v8, :cond_13

    .line 259
    .line 260
    :cond_11
    if-eqz v0, :cond_12

    .line 261
    .line 262
    invoke-virtual {v0}, LS7/r;->d()La8/i;

    .line 263
    .line 264
    .line 265
    move-result-object v8

    .line 266
    goto :goto_a

    .line 267
    :cond_12
    move-object v8, v1

    .line 268
    :cond_13
    :goto_a
    if-eqz v4, :cond_14

    .line 269
    .line 270
    invoke-virtual {v4}, La8/i;->c()La8/h;

    .line 271
    .line 272
    .line 273
    move-result-object v4

    .line 274
    goto :goto_b

    .line 275
    :cond_14
    move-object v4, v1

    .line 276
    :goto_b
    sget-object v9, La8/h;->NOT_NULL:La8/h;

    .line 277
    .line 278
    if-eq v4, v9, :cond_16

    .line 279
    .line 280
    if-eqz v5, :cond_15

    .line 281
    .line 282
    if-eqz v0, :cond_15

    .line 283
    .line 284
    invoke-virtual {v0}, LS7/r;->c()Z

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    if-ne v0, v3, :cond_15

    .line 289
    .line 290
    goto :goto_c

    .line 291
    :cond_15
    move v0, v2

    .line 292
    goto :goto_d

    .line 293
    :cond_16
    :goto_c
    move v0, v3

    .line 294
    :goto_d
    invoke-virtual {p1}, La8/a$a;->c()LE8/n;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    if-eqz p1, :cond_17

    .line 299
    .line 300
    invoke-virtual {p0, p1}, La8/a;->k(LE8/n;)La8/i;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    if-eqz p1, :cond_17

    .line 305
    .line 306
    invoke-virtual {p1}, La8/i;->c()La8/h;

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    sget-object v5, La8/h;->NULLABLE:La8/h;

    .line 311
    .line 312
    if-ne v4, v5, :cond_18

    .line 313
    .line 314
    sget-object v4, La8/h;->FORCE_FLEXIBILITY:La8/h;

    .line 315
    .line 316
    invoke-static {p1, v4, v2, v6, v1}, La8/i;->b(La8/i;La8/h;ZILjava/lang/Object;)La8/i;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    goto :goto_e

    .line 321
    :cond_17
    move-object p1, v1

    .line 322
    :cond_18
    :goto_e
    invoke-virtual {p0, p1, v8}, La8/a;->B(La8/i;La8/i;)La8/i;

    .line 323
    .line 324
    .line 325
    move-result-object p1

    .line 326
    new-instance v4, La8/e;

    .line 327
    .line 328
    if-eqz p1, :cond_19

    .line 329
    .line 330
    invoke-virtual {p1}, La8/i;->c()La8/h;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    :cond_19
    if-eqz p1, :cond_1a

    .line 335
    .line 336
    invoke-virtual {p1}, La8/i;->d()Z

    .line 337
    .line 338
    .line 339
    move-result p1

    .line 340
    if-ne p1, v3, :cond_1a

    .line 341
    .line 342
    move v2, v3

    .line 343
    :cond_1a
    invoke-direct {v4, v1, v7, v0, v2}, La8/e;-><init>(La8/h;La8/f;ZZ)V

    .line 344
    .line 345
    .line 346
    return-object v4
.end method

.method public final f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TT;>;>;)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1, v0, p2}, La8/a;->g(Ljava/lang/Object;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final g(Ljava/lang/Object;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Ljava/util/List<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TT;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Ljava/lang/Iterable;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, v0, p2, p3}, La8/a;->g(Ljava/lang/Object;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method

.method public abstract h(Ljava/lang/Object;LE8/i;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTAnnotation;",
            "LE8/i;",
            ")Z"
        }
    .end annotation
.end method

.method public abstract i()LS7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LS7/a<",
            "TTAnnotation;>;"
        }
    .end annotation
.end method

.method public abstract j(LE8/i;)Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE8/i;",
            ")",
            "Ljava/lang/Iterable<",
            "TTAnnotation;>;"
        }
    .end annotation
.end method

.method public final k(LE8/n;)La8/i;
    .locals 5

    .line 1
    invoke-virtual {p0}, La8/a;->v()LE8/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, La8/a;->z(LE8/n;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    return-object v2

    .line 13
    :cond_0
    invoke-interface {v0, p1}, LE8/o;->x(LE8/n;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    instance-of v1, p1, Ljava/util/Collection;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    goto/16 :goto_6

    .line 28
    .line 29
    :cond_1
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    :cond_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_e

    .line 38
    .line 39
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, LE8/i;

    .line 44
    .line 45
    invoke-interface {v0, v4}, LE8/o;->A0(LE8/i;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_2

    .line 50
    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_3

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    :cond_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-eqz v4, :cond_5

    .line 69
    .line 70
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    check-cast v4, LE8/i;

    .line 75
    .line 76
    invoke-virtual {p0, v4}, La8/a;->t(LE8/i;)La8/h;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    if-eqz v4, :cond_4

    .line 81
    .line 82
    move-object v1, p1

    .line 83
    goto :goto_2

    .line 84
    :cond_5
    :goto_0
    if-eqz v1, :cond_6

    .line 85
    .line 86
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_6

    .line 91
    .line 92
    goto :goto_6

    .line 93
    :cond_6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    :cond_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-eqz v3, :cond_e

    .line 102
    .line 103
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    check-cast v3, LE8/i;

    .line 108
    .line 109
    invoke-virtual {p0, v3}, La8/a;->q(LE8/i;)LE8/i;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    if-eqz v3, :cond_7

    .line 114
    .line 115
    new-instance v1, Ljava/util/ArrayList;

    .line 116
    .line 117
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    :cond_8
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    if-eqz v3, :cond_9

    .line 129
    .line 130
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    check-cast v3, LE8/i;

    .line 135
    .line 136
    invoke-virtual {p0, v3}, La8/a;->q(LE8/i;)LE8/i;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    if-eqz v3, :cond_8

    .line 141
    .line 142
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_9
    :goto_2
    instance-of v2, v1, Ljava/util/Collection;

    .line 147
    .line 148
    if-eqz v2, :cond_a

    .line 149
    .line 150
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    if-eqz v2, :cond_a

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_a
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    :cond_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    if-eqz v3, :cond_c

    .line 166
    .line 167
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    check-cast v3, LE8/i;

    .line 172
    .line 173
    invoke-interface {v0, v3}, LE8/o;->E0(LE8/i;)Z

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    if-nez v3, :cond_b

    .line 178
    .line 179
    sget-object v0, La8/h;->NOT_NULL:La8/h;

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_c
    :goto_3
    sget-object v0, La8/h;->NULLABLE:La8/h;

    .line 183
    .line 184
    :goto_4
    new-instance v2, La8/i;

    .line 185
    .line 186
    if-eq v1, p1, :cond_d

    .line 187
    .line 188
    const/4 p1, 0x1

    .line 189
    goto :goto_5

    .line 190
    :cond_d
    const/4 p1, 0x0

    .line 191
    :goto_5
    invoke-direct {v2, v0, p1}, La8/i;-><init>(La8/h;Z)V

    .line 192
    .line 193
    .line 194
    :cond_e
    :goto_6
    return-object v2
.end method

.method public abstract l()Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "TTAnnotation;>;"
        }
    .end annotation
.end method

.method public abstract m()LS7/b;
.end method

.method public abstract n()LS7/y;
.end method

.method public abstract o()Z
.end method

.method public abstract p()Z
.end method

.method public abstract q(LE8/i;)LE8/i;
.end method

.method public r()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public abstract s(LE8/i;)Li8/d;
.end method

.method public final t(LE8/i;)La8/h;
    .locals 2

    .line 1
    invoke-virtual {p0}, La8/a;->v()LE8/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, LE8/o;->I(LE8/i;)LE8/j;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, LE8/o;->n(LE8/j;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    sget-object p1, La8/h;->NULLABLE:La8/h;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-interface {v0, p1}, LE8/o;->h(LE8/i;)LE8/j;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {v0, p1}, LE8/o;->n(LE8/j;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    sget-object p1, La8/h;->NOT_NULL:La8/h;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    :goto_0
    return-object p1
.end method

.method public abstract u()Z
.end method

.method public abstract v()LE8/o;
.end method

.method public abstract w(LE8/i;)Z
.end method

.method public abstract x()Z
.end method

.method public abstract y(LE8/i;LE8/i;)Z
.end method

.method public abstract z(LE8/n;)Z
.end method
