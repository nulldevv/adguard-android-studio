.class public final LM7/J$a;
.super Ljava/lang/Object;
.source "TypeAliasConstructorDescriptor.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM7/J;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LM7/J$a;-><init>()V

    return-void
.end method

.method public static final synthetic a(LM7/J$a;LJ7/f0;)LA8/q0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM7/J$a;->c(LJ7/f0;)LA8/q0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final b(Lz8/n;LJ7/f0;LJ7/d;)LM7/I;
    .locals 16

    .line 1
    move-object/from16 v9, p2

    .line 2
    .line 3
    move-object/from16 v10, p3

    .line 4
    .line 5
    const-string v0, "storageManager"

    .line 6
    .line 7
    move-object/from16 v1, p1

    .line 8
    .line 9
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "typeAliasDescriptor"

    .line 13
    .line 14
    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "constructor"

    .line 18
    .line 19
    invoke-static {v10, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    move-object/from16 v11, p0

    .line 23
    .line 24
    invoke-virtual {v11, v9}, LM7/J$a;->c(LJ7/f0;)LA8/q0;

    .line 25
    .line 26
    .line 27
    move-result-object v12

    .line 28
    const/4 v13, 0x0

    .line 29
    if-nez v12, :cond_0

    .line 30
    .line 31
    return-object v13

    .line 32
    :cond_0
    invoke-interface {v10, v12}, LJ7/d;->c(LA8/q0;)LJ7/d;

    .line 33
    .line 34
    .line 35
    move-result-object v14

    .line 36
    if-nez v14, :cond_1

    .line 37
    .line 38
    return-object v13

    .line 39
    :cond_1
    new-instance v15, LM7/J;

    .line 40
    .line 41
    invoke-interface/range {p3 .. p3}, LK7/a;->getAnnotations()LK7/g;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-interface/range {p3 .. p3}, LJ7/b;->j()LJ7/b$a;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    const-string v0, "getKind(...)"

    .line 50
    .line 51
    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-interface/range {p2 .. p2}, LJ7/p;->getSource()LJ7/b0;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    const-string v0, "getSource(...)"

    .line 59
    .line 60
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const/4 v8, 0x0

    .line 64
    const/4 v4, 0x0

    .line 65
    move-object v0, v15

    .line 66
    move-object/from16 v1, p1

    .line 67
    .line 68
    move-object/from16 v2, p2

    .line 69
    .line 70
    move-object v3, v14

    .line 71
    invoke-direct/range {v0 .. v8}, LM7/J;-><init>(Lz8/n;LJ7/f0;LJ7/d;LM7/I;LK7/g;LJ7/b$a;LJ7/b0;Lkotlin/jvm/internal/h;)V

    .line 72
    .line 73
    .line 74
    invoke-interface/range {p3 .. p3}, LJ7/a;->i()Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-static {v15, v0, v12}, LM7/p;->L0(LJ7/y;Ljava/util/List;LA8/q0;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    if-nez v5, :cond_2

    .line 83
    .line 84
    return-object v13

    .line 85
    :cond_2
    invoke-interface {v14}, LJ7/l;->getReturnType()LA8/G;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, LA8/G;->M0()LA8/w0;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {v0}, LA8/D;->c(LA8/G;)LA8/O;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-interface/range {p2 .. p2}, LJ7/h;->r()LA8/O;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    const-string v2, "getDefaultType(...)"

    .line 102
    .line 103
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v0, v1}, LA8/T;->j(LA8/O;LA8/O;)LA8/O;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    invoke-interface/range {p3 .. p3}, LJ7/a;->Z()LJ7/Y;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    if-eqz v0, :cond_3

    .line 115
    .line 116
    invoke-interface {v0}, LJ7/j0;->getType()LA8/G;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    sget-object v1, LA8/x0;->INVARIANT:LA8/x0;

    .line 121
    .line 122
    invoke-virtual {v12, v0, v1}, LA8/q0;->n(LA8/G;LA8/x0;)LA8/G;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    sget-object v1, LK7/g;->a:LK7/g$a;

    .line 127
    .line 128
    invoke-virtual {v1}, LK7/g$a;->b()LK7/g;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-static {v15, v0, v1}, Lm8/e;->i(LJ7/a;LA8/G;LK7/g;)LJ7/Y;

    .line 133
    .line 134
    .line 135
    move-result-object v13

    .line 136
    :cond_3
    move-object v1, v13

    .line 137
    invoke-interface/range {p2 .. p2}, LJ7/f0;->q()LJ7/e;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    if-eqz v0, :cond_5

    .line 142
    .line 143
    invoke-interface/range {p3 .. p3}, LJ7/a;->j0()Ljava/util/List;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    const-string v3, "getContextReceiverParameters(...)"

    .line 148
    .line 149
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    new-instance v3, Ljava/util/ArrayList;

    .line 153
    .line 154
    const/16 v4, 0xa

    .line 155
    .line 156
    invoke-static {v2, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 161
    .line 162
    .line 163
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    const/4 v4, 0x0

    .line 168
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 169
    .line 170
    .line 171
    move-result v7

    .line 172
    if-eqz v7, :cond_6

    .line 173
    .line 174
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    add-int/lit8 v8, v4, 0x1

    .line 179
    .line 180
    if-gez v4, :cond_4

    .line 181
    .line 182
    invoke-static {}, Lf7/q;->w()V

    .line 183
    .line 184
    .line 185
    :cond_4
    check-cast v7, LJ7/Y;

    .line 186
    .line 187
    invoke-interface {v7}, LJ7/j0;->getType()LA8/G;

    .line 188
    .line 189
    .line 190
    move-result-object v10

    .line 191
    sget-object v13, LA8/x0;->INVARIANT:LA8/x0;

    .line 192
    .line 193
    invoke-virtual {v12, v10, v13}, LA8/q0;->n(LA8/G;LA8/x0;)LA8/G;

    .line 194
    .line 195
    .line 196
    move-result-object v10

    .line 197
    invoke-interface {v7}, LJ7/Y;->getValue()Lu8/g;

    .line 198
    .line 199
    .line 200
    move-result-object v7

    .line 201
    const-string v13, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver"

    .line 202
    .line 203
    invoke-static {v7, v13}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    check-cast v7, Lu8/f;

    .line 207
    .line 208
    invoke-interface {v7}, Lu8/f;->a()Li8/f;

    .line 209
    .line 210
    .line 211
    move-result-object v7

    .line 212
    sget-object v13, LK7/g;->a:LK7/g$a;

    .line 213
    .line 214
    invoke-virtual {v13}, LK7/g$a;->b()LK7/g;

    .line 215
    .line 216
    .line 217
    move-result-object v13

    .line 218
    invoke-static {v0, v10, v7, v13, v4}, Lm8/e;->c(LJ7/e;LA8/G;Li8/f;LK7/g;I)LJ7/Y;

    .line 219
    .line 220
    .line 221
    move-result-object v4

    .line 222
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move v4, v8

    .line 226
    goto :goto_0

    .line 227
    :cond_5
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    move-object v3, v0

    .line 232
    :cond_6
    invoke-interface/range {p2 .. p2}, LJ7/i;->t()Ljava/util/List;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    sget-object v7, LJ7/E;->FINAL:LJ7/E;

    .line 237
    .line 238
    invoke-interface/range {p2 .. p2}, LJ7/D;->getVisibility()LJ7/u;

    .line 239
    .line 240
    .line 241
    move-result-object v8

    .line 242
    const/4 v2, 0x0

    .line 243
    move-object v0, v15

    .line 244
    invoke-virtual/range {v0 .. v8}, LM7/p;->O0(LJ7/Y;LJ7/Y;Ljava/util/List;Ljava/util/List;Ljava/util/List;LA8/G;LJ7/E;LJ7/u;)LM7/p;

    .line 245
    .line 246
    .line 247
    return-object v15
.end method

.method public final c(LJ7/f0;)LA8/q0;
    .locals 1

    .line 1
    invoke-interface {p1}, LJ7/f0;->q()LJ7/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-interface {p1}, LJ7/f0;->S()LA8/O;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, LA8/q0;->f(LA8/G;)LA8/q0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
