.class public final LI2/v$n$a;
.super Lkotlin/jvm/internal/r;
.source "ExtensionEditorViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/v$n;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/v$b;",
        "LI2/v$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LI2/v$b;",
        "configuration",
        "a",
        "(LI2/v$b;)LI2/v$b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:LI2/v;


# direct methods
.method public constructor <init>(Ljava/lang/String;LI2/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/v$n$a;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LI2/v$n$a;->i:LI2/v;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LI2/v$b;)LI2/v$b;
    .locals 6

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI2/v$n$a;->e:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LI2/v$b;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p1, v0}, LI2/v$b;->g(LI2/v$f;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, LI2/v$b;->a()LI2/v$d;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, LI2/v$d$a;->a:LI2/v$d$a;

    .line 20
    .line 21
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    move-object v3, v0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    instance-of v2, v1, LI2/v$d$b;

    .line 30
    .line 31
    if-eqz v2, :cond_a

    .line 32
    .line 33
    iget-object v2, p0, LI2/v$n$a;->i:LI2/v;

    .line 34
    .line 35
    invoke-static {v2}, LI2/v;->o(LI2/v;)LC/d;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v2}, LC/d;->U8()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_2

    .line 52
    .line 53
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    move-object v4, v3

    .line 58
    check-cast v4, LC/a;

    .line 59
    .line 60
    invoke-virtual {v4}, LC/a;->d()LC/c;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v4}, LC/c;->j()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    move-object v5, v1

    .line 69
    check-cast v5, LI2/v$d$b;

    .line 70
    .line 71
    invoke-virtual {v5}, LI2/v$d$b;->a()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    if-eqz v4, :cond_1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    move-object v3, v0

    .line 83
    :goto_0
    check-cast v3, LC/a;

    .line 84
    .line 85
    :goto_1
    if-eqz v3, :cond_3

    .line 86
    .line 87
    invoke-virtual {v3}, LC/a;->d()LC/c;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-eqz v1, :cond_3

    .line 92
    .line 93
    invoke-virtual {v1}, LC/c;->c()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    if-eqz v1, :cond_3

    .line 98
    .line 99
    invoke-static {v1}, Lx3/v;->e(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    check-cast v1, Ljava/lang/String;

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_3
    move-object v1, v0

    .line 107
    :goto_2
    iget-object v2, p0, LI2/v$n$a;->i:LI2/v;

    .line 108
    .line 109
    invoke-static {v2}, LI2/v;->o(LI2/v;)LC/d;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    iget-object v4, p0, LI2/v$n$a;->e:Ljava/lang/String;

    .line 114
    .line 115
    if-eqz v3, :cond_4

    .line 116
    .line 117
    invoke-virtual {v3}, LC/a;->e()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    :cond_4
    invoke-interface {v2, v4, v1, v0}, LC/d;->E4(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LC/d$c;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-static {}, LI2/v;->r()LC3/n;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    new-instance v2, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 132
    .line 133
    .line 134
    const-string v3, "Extension parse result: "

    .line 135
    .line 136
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-interface {v1, v2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    sget-object v1, LC/d$c$b;->a:LC/d$c$b;

    .line 150
    .line 151
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    if-eqz v1, :cond_5

    .line 156
    .line 157
    new-instance v0, LI2/v$g$b;

    .line 158
    .line 159
    sget-object v1, LI2/v$c;->ParseError:LI2/v$c;

    .line 160
    .line 161
    invoke-direct {v0, v1}, LI2/v$g$b;-><init>(LI2/v$c;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p1, v0}, LI2/v$b;->i(LI2/v$g;)V

    .line 165
    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_5
    sget-object v1, LC/d$c$d;->a:LC/d$c$d;

    .line 169
    .line 170
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-eqz v1, :cond_6

    .line 175
    .line 176
    new-instance v0, LI2/v$g$b;

    .line 177
    .line 178
    sget-object v1, LI2/v$c;->UnsupportedUserStyle:LI2/v$c;

    .line 179
    .line 180
    invoke-direct {v0, v1}, LI2/v$g$b;-><init>(LI2/v$c;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p1, v0}, LI2/v$b;->i(LI2/v$g;)V

    .line 184
    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_6
    sget-object v1, LC/d$c$a;->a:LC/d$c$a;

    .line 188
    .line 189
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-eqz v1, :cond_7

    .line 194
    .line 195
    new-instance v0, LI2/v$g$b;

    .line 196
    .line 197
    sget-object v1, LI2/v$c;->NameTooLong:LI2/v$c;

    .line 198
    .line 199
    invoke-direct {v0, v1}, LI2/v$g$b;-><init>(LI2/v$c;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {p1, v0}, LI2/v$b;->i(LI2/v$g;)V

    .line 203
    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_7
    instance-of v1, v0, LC/d$c$c;

    .line 207
    .line 208
    if-eqz v1, :cond_9

    .line 209
    .line 210
    iget-object v1, p0, LI2/v$n$a;->i:LI2/v;

    .line 211
    .line 212
    check-cast v0, LC/d$c$c;

    .line 213
    .line 214
    invoke-virtual {v0}, LC/d$c$c;->a()LC/a;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    invoke-virtual {p1}, LI2/v$b;->a()LI2/v$d;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    invoke-static {v1, v2, v3}, LI2/v;->t(LI2/v;LC/a;LI2/v$d;)Z

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    if-nez v1, :cond_8

    .line 227
    .line 228
    iget-object v1, p0, LI2/v$n$a;->i:LI2/v;

    .line 229
    .line 230
    invoke-virtual {v0}, LC/d$c$c;->a()LC/a;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-static {v1, v0, p1}, LI2/v;->u(LI2/v;LC/a;LI2/v$b;)LI2/v$b;

    .line 235
    .line 236
    .line 237
    goto :goto_3

    .line 238
    :cond_8
    sget-object v1, LI2/v$g$a;->a:LI2/v$g$a;

    .line 239
    .line 240
    invoke-virtual {p1, v1}, LI2/v$b;->i(LI2/v$g;)V

    .line 241
    .line 242
    .line 243
    new-instance v1, LI2/v$f$a;

    .line 244
    .line 245
    invoke-virtual {v0}, LC/d$c$c;->a()LC/a;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    invoke-direct {v1, v0}, LI2/v$f$a;-><init>(LC/a;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p1, v1}, LI2/v$b;->g(LI2/v$f;)V

    .line 253
    .line 254
    .line 255
    :cond_9
    :goto_3
    iget-object v0, p0, LI2/v$n$a;->i:LI2/v;

    .line 256
    .line 257
    invoke-static {v0, p1}, LI2/v;->m(LI2/v;LI2/v$b;)LI2/v$b;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    return-object p1

    .line 262
    :cond_a
    new-instance p1, Le7/l;

    .line 263
    .line 264
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 265
    .line 266
    .line 267
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/v$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI2/v$n$a;->a(LI2/v$b;)LI2/v$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
