.class public final La7/l;
.super Ljava/lang/Object;
.source "ErasedOverridabilityCondition.kt"

# interfaces
.implements Lu7/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La7/l$a;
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


# virtual methods
.method public a(LR6/a;LR6/a;LR6/e;)Lu7/g$b;
    .locals 5

    .line 1
    const-string p3, "superDescriptor"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p3, "subDescriptor"

    .line 7
    .line 8
    invoke-static {p2, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of p3, p2, Lc7/e;

    .line 12
    .line 13
    if-eqz p3, :cond_9

    .line 14
    .line 15
    move-object p3, p2

    .line 16
    check-cast p3, Lc7/e;

    .line 17
    .line 18
    invoke-virtual {p3}, LU6/p;->getTypeParameters()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "getTypeParameters(...)"

    .line 23
    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/4 v2, 0x1

    .line 32
    xor-int/2addr v0, v2

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    goto/16 :goto_3

    .line 36
    .line 37
    :cond_0
    invoke-static {p1, p2}, Lu7/l;->w(LR6/a;LR6/a;)Lu7/l$i;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const/4 v3, 0x0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0}, Lu7/l$i;->c()Lu7/l$i$a;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    move-object v0, v3

    .line 50
    :goto_0
    if-eqz v0, :cond_2

    .line 51
    .line 52
    sget-object p1, Lu7/g$b;->UNKNOWN:Lu7/g$b;

    .line 53
    .line 54
    return-object p1

    .line 55
    :cond_2
    invoke-virtual {p3}, LU6/p;->i()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v4, "getValueParameters(...)"

    .line 60
    .line 61
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-static {v0}, Ln6/q;->Z(Ljava/lang/Iterable;)LU7/h;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    sget-object v4, La7/l$b;->e:La7/l$b;

    .line 69
    .line 70
    invoke-static {v0, v4}, LU7/k;->y(LU7/h;Lkotlin/jvm/functions/Function1;)LU7/h;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {p3}, LU6/p;->getReturnType()LI7/G;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-static {v4}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v0, v4}, LU7/k;->B(LU7/h;Ljava/lang/Object;)LU7/h;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {p3}, LU6/p;->h0()LR6/Y;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    if-eqz p3, :cond_3

    .line 90
    .line 91
    invoke-interface {p3}, LR6/j0;->getType()LI7/G;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    goto :goto_1

    .line 96
    :cond_3
    move-object p3, v3

    .line 97
    :goto_1
    invoke-static {p3}, Ln6/q;->q(Ljava/lang/Object;)Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object p3

    .line 101
    invoke-static {v0, p3}, LU7/k;->A(LU7/h;Ljava/lang/Iterable;)LU7/h;

    .line 102
    .line 103
    .line 104
    move-result-object p3

    .line 105
    invoke-interface {p3}, LU7/h;->iterator()Ljava/util/Iterator;

    .line 106
    .line 107
    .line 108
    move-result-object p3

    .line 109
    :cond_4
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_5

    .line 114
    .line 115
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, LI7/G;

    .line 120
    .line 121
    invoke-virtual {v0}, LI7/G;->H0()Ljava/util/List;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    xor-int/2addr v4, v2

    .line 130
    if-eqz v4, :cond_4

    .line 131
    .line 132
    invoke-virtual {v0}, LI7/G;->M0()LI7/w0;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    instance-of v0, v0, Lf7/h;

    .line 137
    .line 138
    if-nez v0, :cond_4

    .line 139
    .line 140
    sget-object p1, Lu7/g$b;->UNKNOWN:Lu7/g$b;

    .line 141
    .line 142
    return-object p1

    .line 143
    :cond_5
    new-instance p3, Lf7/g;

    .line 144
    .line 145
    invoke-direct {p3, v3, v2, v3}, Lf7/g;-><init>(LI7/k0;ILkotlin/jvm/internal/h;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p3}, LI7/o0;->c()LI7/q0;

    .line 149
    .line 150
    .line 151
    move-result-object p3

    .line 152
    invoke-interface {p1, p3}, LR6/d0;->c(LI7/q0;)LR6/n;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    check-cast p1, LR6/a;

    .line 157
    .line 158
    if-nez p1, :cond_6

    .line 159
    .line 160
    sget-object p1, Lu7/g$b;->UNKNOWN:Lu7/g$b;

    .line 161
    .line 162
    return-object p1

    .line 163
    :cond_6
    instance-of p3, p1, LR6/a0;

    .line 164
    .line 165
    if-eqz p3, :cond_7

    .line 166
    .line 167
    move-object p3, p1

    .line 168
    check-cast p3, LR6/a0;

    .line 169
    .line 170
    invoke-interface {p3}, LR6/a;->getTypeParameters()Ljava/util/List;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    xor-int/2addr v0, v2

    .line 182
    if-eqz v0, :cond_7

    .line 183
    .line 184
    invoke-interface {p3}, LR6/a0;->s()LR6/y$a;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 189
    .line 190
    .line 191
    move-result-object p3

    .line 192
    invoke-interface {p1, p3}, LR6/y$a;->o(Ljava/util/List;)LR6/y$a;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-interface {p1}, LR6/y$a;->build()LR6/y;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    :cond_7
    sget-object p3, Lu7/l;->f:Lu7/l;

    .line 204
    .line 205
    const/4 v0, 0x0

    .line 206
    invoke-virtual {p3, p1, p2, v0}, Lu7/l;->F(LR6/a;LR6/a;Z)Lu7/l$i;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    invoke-virtual {p1}, Lu7/l$i;->c()Lu7/l$i$a;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    const-string p2, "getResult(...)"

    .line 215
    .line 216
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    sget-object p2, La7/l$a;->a:[I

    .line 220
    .line 221
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 222
    .line 223
    .line 224
    move-result p1

    .line 225
    aget p1, p2, p1

    .line 226
    .line 227
    if-ne p1, v2, :cond_8

    .line 228
    .line 229
    sget-object p1, Lu7/g$b;->OVERRIDABLE:Lu7/g$b;

    .line 230
    .line 231
    goto :goto_2

    .line 232
    :cond_8
    sget-object p1, Lu7/g$b;->UNKNOWN:Lu7/g$b;

    .line 233
    .line 234
    :goto_2
    return-object p1

    .line 235
    :cond_9
    :goto_3
    sget-object p1, Lu7/g$b;->UNKNOWN:Lu7/g$b;

    .line 236
    .line 237
    return-object p1
.end method

.method public b()Lu7/g$a;
    .locals 1

    .line 1
    sget-object v0, Lu7/g$a;->SUCCESS_ONLY:Lu7/g$a;

    .line 2
    .line 3
    return-object v0
.end method
