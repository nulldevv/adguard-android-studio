.class public final LE7/i;
.super Ljava/lang/Object;
.source "ClassDeserializer.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE7/i$a;,
        LE7/i$b;
    }
.end annotation


# static fields
.field public static final c:LE7/i$b;

.field public static final d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lq7/b;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:LE7/k;

.field public final b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "LE7/i$a;",
            "LR6/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LE7/i$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LE7/i$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LE7/i;->c:LE7/i$b;

    .line 8
    .line 9
    sget-object v0, LO6/k$a;->d:Lq7/d;

    .line 10
    .line 11
    invoke-virtual {v0}, Lq7/d;->l()Lq7/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lq7/b;->m(Lq7/c;)Lq7/b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Ln6/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, LE7/i;->d:Ljava/util/Set;

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>(LE7/k;)V
    .locals 1

    .line 1
    const-string v0, "components"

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
    iput-object p1, p0, LE7/i;->a:LE7/k;

    .line 10
    .line 11
    invoke-virtual {p1}, LE7/k;->u()LH7/n;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance v0, LE7/i$c;

    .line 16
    .line 17
    invoke-direct {v0, p0}, LE7/i$c;-><init>(LE7/i;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1, v0}, LH7/n;->i(Lkotlin/jvm/functions/Function1;)LH7/h;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, LE7/i;->b:Lkotlin/jvm/functions/Function1;

    .line 25
    .line 26
    return-void
.end method

.method public static final synthetic a(LE7/i;LE7/i$a;)LR6/e;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LE7/i;->c(LE7/i$a;)LR6/e;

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
    sget-object v0, LE7/i;->d:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic e(LE7/i;Lq7/b;LE7/g;ILjava/lang/Object;)LR6/e;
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
    invoke-virtual {p0, p1, p2}, LE7/i;->d(Lq7/b;LE7/g;)LR6/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final c(LE7/i$a;)LR6/e;
    .locals 12

    .line 1
    invoke-virtual {p1}, LE7/i$a;->b()Lq7/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LE7/i;->a:LE7/k;

    .line 6
    .line 7
    invoke-virtual {v1}, LE7/k;->l()Ljava/lang/Iterable;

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
    check-cast v2, LT6/b;

    .line 26
    .line 27
    invoke-interface {v2, v0}, LT6/b;->c(Lq7/b;)LR6/e;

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
    sget-object v1, LE7/i;->d:Ljava/util/Set;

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
    invoke-virtual {p1}, LE7/i$a;->a()LE7/g;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-nez p1, :cond_3

    .line 49
    .line 50
    iget-object p1, p0, LE7/i;->a:LE7/k;

    .line 51
    .line 52
    invoke-virtual {p1}, LE7/k;->e()LE7/h;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-interface {p1, v0}, LE7/h;->a(Lq7/b;)LE7/g;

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
    invoke-virtual {p1}, LE7/g;->a()Ln7/c;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {p1}, LE7/g;->b()Ll7/c;

    .line 68
    .line 69
    .line 70
    move-result-object v10

    .line 71
    invoke-virtual {p1}, LE7/g;->c()Ln7/a;

    .line 72
    .line 73
    .line 74
    move-result-object v11

    .line 75
    invoke-virtual {p1}, LE7/g;->d()LR6/b0;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {v0}, Lq7/b;->g()Lq7/b;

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
    invoke-static {p0, v3, v2, v5, v2}, LE7/i;->e(LE7/i;Lq7/b;LE7/g;ILjava/lang/Object;)LR6/e;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    instance-of v5, v3, LG7/d;

    .line 93
    .line 94
    if-eqz v5, :cond_4

    .line 95
    .line 96
    check-cast v3, LG7/d;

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
    invoke-virtual {v0}, Lq7/b;->j()Lq7/f;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v3, v0}, LG7/d;->d1(Lq7/f;)Z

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
    invoke-virtual {v3}, LG7/d;->W0()LE7/m;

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
    iget-object v3, p0, LE7/i;->a:LE7/k;

    .line 124
    .line 125
    invoke-virtual {v3}, LE7/k;->s()LR6/M;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-virtual {v0}, Lq7/b;->h()Lq7/c;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    const-string v6, "getPackageFqName(...)"

    .line 134
    .line 135
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-static {v3, v5}, LR6/O;->c(LR6/M;Lq7/c;)Ljava/util/List;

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
    check-cast v6, LR6/L;

    .line 158
    .line 159
    instance-of v7, v6, LE7/o;

    .line 160
    .line 161
    if-eqz v7, :cond_a

    .line 162
    .line 163
    check-cast v6, LE7/o;

    .line 164
    .line 165
    invoke-virtual {v0}, Lq7/b;->j()Lq7/f;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    invoke-static {v7, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v6, v7}, LE7/o;->H0(Lq7/f;)Z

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
    check-cast v4, LR6/L;

    .line 182
    .line 183
    if-nez v4, :cond_b

    .line 184
    .line 185
    return-object v2

    .line 186
    :cond_b
    iget-object v3, p0, LE7/i;->a:LE7/k;

    .line 187
    .line 188
    new-instance v6, Ln7/g;

    .line 189
    .line 190
    invoke-virtual {v10}, Ll7/c;->i1()Ll7/t;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    const-string v2, "getTypeTable(...)"

    .line 195
    .line 196
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-direct {v6, v0}, Ln7/g;-><init>(Ll7/t;)V

    .line 200
    .line 201
    .line 202
    sget-object v0, Ln7/h;->b:Ln7/h$a;

    .line 203
    .line 204
    invoke-virtual {v10}, Ll7/c;->k1()Ll7/w;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    const-string v5, "getVersionRequirementTable(...)"

    .line 209
    .line 210
    invoke-static {v2, v5}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v0, v2}, Ln7/h$a;->a(Ll7/w;)Ln7/h;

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
    invoke-virtual/range {v3 .. v9}, LE7/k;->a(LR6/L;Ln7/c;Ln7/g;Ln7/h;Ln7/a;LG7/f;)LE7/m;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    goto :goto_1

    .line 225
    :goto_3
    new-instance v0, LG7/d;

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
    invoke-direct/range {v3 .. v8}, LG7/d;-><init>(LE7/m;Ll7/c;Ln7/c;Ln7/a;LR6/b0;)V

    .line 233
    .line 234
    .line 235
    return-object v0
.end method

.method public final d(Lq7/b;LE7/g;)LR6/e;
    .locals 2

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE7/i;->b:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    new-instance v1, LE7/i$a;

    .line 9
    .line 10
    invoke-direct {v1, p1, p2}, LE7/i$a;-><init>(Lq7/b;LE7/g;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LR6/e;

    .line 18
    .line 19
    return-object p1
.end method
