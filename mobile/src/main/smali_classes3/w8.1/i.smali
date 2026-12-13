.class public final Lw8/i;
.super Ljava/lang/Object;
.source "ClassDeserializer.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw8/i$a;,
        Lw8/i$b;
    }
.end annotation


# static fields
.field public static final c:Lw8/i$b;

.field public static final d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Li8/b;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lw8/k;

.field public final b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lw8/i$a;",
            "LJ7/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lw8/i$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lw8/i$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lw8/i;->c:Lw8/i$b;

    .line 8
    .line 9
    sget-object v0, LG7/k$a;->d:Li8/d;

    .line 10
    .line 11
    invoke-virtual {v0}, Li8/d;->l()Li8/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Li8/b;->m(Li8/c;)Li8/b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lw8/i;->d:Ljava/util/Set;

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>(Lw8/k;)V
    .locals 1

    .line 1
    const-string v0, "components"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lw8/i;->a:Lw8/k;

    .line 10
    .line 11
    invoke-virtual {p1}, Lw8/k;->u()Lz8/n;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance v0, Lw8/i$c;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lw8/i$c;-><init>(Lw8/i;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1, v0}, Lz8/n;->i(Lkotlin/jvm/functions/Function1;)Lz8/h;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lw8/i;->b:Lkotlin/jvm/functions/Function1;

    .line 25
    .line 26
    return-void
.end method

.method public static final synthetic a(Lw8/i;Lw8/i$a;)LJ7/e;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lw8/i;->c(Lw8/i$a;)LJ7/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b()Ljava/util/Set;
    .locals 1

    .line 1
    sget-object v0, Lw8/i;->d:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic e(Lw8/i;Li8/b;Lw8/g;ILjava/lang/Object;)LJ7/e;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lw8/i;->d(Li8/b;Lw8/g;)LJ7/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final c(Lw8/i$a;)LJ7/e;
    .locals 12

    .line 1
    invoke-virtual {p1}, Lw8/i$a;->b()Li8/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lw8/i;->a:Lw8/k;

    .line 6
    .line 7
    invoke-virtual {v1}, Lw8/k;->l()Ljava/lang/Iterable;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, LL7/b;

    .line 26
    .line 27
    invoke-interface {v2, v0}, LL7/b;->c(Li8/b;)LJ7/e;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    return-object v2

    .line 34
    :cond_1
    sget-object v1, Lw8/i;->d:Ljava/util/Set;

    .line 35
    .line 36
    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const/4 v2, 0x0

    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    return-object v2

    .line 44
    :cond_2
    invoke-virtual {p1}, Lw8/i$a;->a()Lw8/g;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-nez p1, :cond_3

    .line 49
    .line 50
    iget-object p1, p0, Lw8/i;->a:Lw8/k;

    .line 51
    .line 52
    invoke-virtual {p1}, Lw8/k;->e()Lw8/h;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-interface {p1, v0}, Lw8/h;->a(Li8/b;)Lw8/g;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-nez p1, :cond_3

    .line 61
    .line 62
    return-object v2

    .line 63
    :cond_3
    invoke-virtual {p1}, Lw8/g;->a()Lf8/c;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {p1}, Lw8/g;->b()Ld8/c;

    .line 68
    .line 69
    .line 70
    move-result-object v10

    .line 71
    invoke-virtual {p1}, Lw8/g;->c()Lf8/a;

    .line 72
    .line 73
    .line 74
    move-result-object v11

    .line 75
    invoke-virtual {p1}, Lw8/g;->d()LJ7/b0;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {v0}, Li8/b;->g()Li8/b;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    const-string v4, "getShortClassName(...)"

    .line 84
    .line 85
    if-eqz v3, :cond_7

    .line 86
    .line 87
    const/4 v5, 0x2

    .line 88
    invoke-static {p0, v3, v2, v5, v2}, Lw8/i;->e(Lw8/i;Li8/b;Lw8/g;ILjava/lang/Object;)LJ7/e;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    instance-of v5, v3, Ly8/d;

    .line 93
    .line 94
    if-eqz v5, :cond_4

    .line 95
    .line 96
    check-cast v3, Ly8/d;

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    move-object v3, v2

    .line 100
    :goto_0
    if-nez v3, :cond_5

    .line 101
    .line 102
    return-object v2

    .line 103
    :cond_5
    invoke-virtual {v0}, Li8/b;->j()Li8/f;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v3, v0}, Ly8/d;->d1(Li8/f;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-nez v0, :cond_6

    .line 115
    .line 116
    return-object v2

    .line 117
    :cond_6
    invoke-virtual {v3}, Ly8/d;->W0()Lw8/m;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    :goto_1
    move-object v4, v0

    .line 122
    goto :goto_3

    .line 123
    :cond_7
    iget-object v3, p0, Lw8/i;->a:Lw8/k;

    .line 124
    .line 125
    invoke-virtual {v3}, Lw8/k;->s()LJ7/M;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-virtual {v0}, Li8/b;->h()Li8/c;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    const-string v6, "getPackageFqName(...)"

    .line 134
    .line 135
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-static {v3, v5}, LJ7/O;->c(LJ7/M;Li8/c;)Ljava/util/List;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    :cond_8
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-eqz v5, :cond_9

    .line 151
    .line 152
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    move-object v6, v5

    .line 157
    check-cast v6, LJ7/L;

    .line 158
    .line 159
    instance-of v7, v6, Lw8/o;

    .line 160
    .line 161
    if-eqz v7, :cond_a

    .line 162
    .line 163
    check-cast v6, Lw8/o;

    .line 164
    .line 165
    invoke-virtual {v0}, Li8/b;->j()Li8/f;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    invoke-static {v7, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v6, v7}, Lw8/o;->H0(Li8/f;)Z

    .line 173
    .line 174
    .line 175
    move-result v6

    .line 176
    if-eqz v6, :cond_8

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_9
    move-object v5, v2

    .line 180
    :cond_a
    :goto_2
    move-object v4, v5

    .line 181
    check-cast v4, LJ7/L;

    .line 182
    .line 183
    if-nez v4, :cond_b

    .line 184
    .line 185
    return-object v2

    .line 186
    :cond_b
    iget-object v3, p0, Lw8/i;->a:Lw8/k;

    .line 187
    .line 188
    new-instance v6, Lf8/g;

    .line 189
    .line 190
    invoke-virtual {v10}, Ld8/c;->i1()Ld8/t;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    const-string v2, "getTypeTable(...)"

    .line 195
    .line 196
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-direct {v6, v0}, Lf8/g;-><init>(Ld8/t;)V

    .line 200
    .line 201
    .line 202
    sget-object v0, Lf8/h;->b:Lf8/h$a;

    .line 203
    .line 204
    invoke-virtual {v10}, Ld8/c;->k1()Ld8/w;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    const-string v5, "getVersionRequirementTable(...)"

    .line 209
    .line 210
    invoke-static {v2, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v0, v2}, Lf8/h$a;->a(Ld8/w;)Lf8/h;

    .line 214
    .line 215
    .line 216
    move-result-object v7

    .line 217
    const/4 v9, 0x0

    .line 218
    move-object v5, v1

    .line 219
    move-object v8, v11

    .line 220
    invoke-virtual/range {v3 .. v9}, Lw8/k;->a(LJ7/L;Lf8/c;Lf8/g;Lf8/h;Lf8/a;Ly8/f;)Lw8/m;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    goto :goto_1

    .line 225
    :goto_3
    new-instance v0, Ly8/d;

    .line 226
    .line 227
    move-object v3, v0

    .line 228
    move-object v5, v10

    .line 229
    move-object v6, v1

    .line 230
    move-object v7, v11

    .line 231
    move-object v8, p1

    .line 232
    invoke-direct/range {v3 .. v8}, Ly8/d;-><init>(Lw8/m;Ld8/c;Lf8/c;Lf8/a;LJ7/b0;)V

    .line 233
    .line 234
    .line 235
    return-object v0
.end method

.method public final d(Li8/b;Lw8/g;)LJ7/e;
    .locals 2

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lw8/i;->b:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    new-instance v1, Lw8/i$a;

    .line 9
    .line 10
    invoke-direct {v1, p1, p2}, Lw8/i$a;-><init>(Li8/b;Lw8/g;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LJ7/e;

    .line 18
    .line 19
    return-object p1
.end method
