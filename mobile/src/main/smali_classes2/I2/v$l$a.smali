.class public final LI2/v$l$a;
.super Lkotlin/jvm/internal/r;
.source "ExtensionEditorViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/v$l;->invoke()V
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
.field public final synthetic e:LC/a;

.field public final synthetic i:LI2/v;


# direct methods
.method public constructor <init>(LC/a;LI2/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/v$l$a;->e:LC/a;

    .line 2
    .line 3
    iput-object p2, p0, LI2/v$l$a;->i:LI2/v;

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
    .locals 7

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p1, v0}, LI2/v$b;->g(LI2/v$f;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, LI2/v$b;->a()LI2/v$d;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, LI2/v$d$a;->a:LI2/v$d$a;

    .line 15
    .line 16
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, LI2/v$l$a;->e:LC/a;

    .line 23
    .line 24
    invoke-virtual {v1}, LC/a;->d()LC/c;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, LC/c;->j()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    const-string v1, ""

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    instance-of v2, v1, LI2/v$d$b;

    .line 38
    .line 39
    if-eqz v2, :cond_8

    .line 40
    .line 41
    check-cast v1, LI2/v$d$b;

    .line 42
    .line 43
    invoke-virtual {v1}, LI2/v$d$b;->a()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    :cond_1
    :goto_0
    invoke-static {}, LI2/v;->r()LC3/n;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    iget-object v3, p0, LI2/v$l$a;->e:LC/a;

    .line 52
    .line 53
    invoke-virtual {v3}, LC/a;->d()LC/c;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v3}, LC/c;->j()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    new-instance v4, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v5, "Overwriting extension with name "

    .line 67
    .line 68
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v5, " to "

    .line 75
    .line 76
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-interface {v2, v3}, LC3/n;->info(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget-object v2, p0, LI2/v$l$a;->i:LI2/v;

    .line 90
    .line 91
    invoke-static {v2}, LI2/v;->o(LI2/v;)LC/d;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-interface {v2}, LC/d;->U8()Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    iget-object v3, p0, LI2/v$l$a;->e:LC/a;

    .line 100
    .line 101
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_3

    .line 110
    .line 111
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    move-object v5, v4

    .line 116
    check-cast v5, LC/a;

    .line 117
    .line 118
    invoke-virtual {v3}, LC/a;->d()LC/c;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    invoke-virtual {v6}, LC/c;->j()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    invoke-virtual {v5}, LC/a;->d()LC/c;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    invoke-virtual {v5}, LC/c;->j()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    invoke-static {v6, v5}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    if-eqz v5, :cond_2

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_3
    move-object v4, v0

    .line 142
    :goto_1
    check-cast v4, LC/a;

    .line 143
    .line 144
    if-eqz v4, :cond_4

    .line 145
    .line 146
    iget-object v2, p0, LI2/v$l$a;->i:LI2/v;

    .line 147
    .line 148
    invoke-static {v2}, LI2/v;->o(LI2/v;)LC/d;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-interface {v2, v4}, LC/d;->g0(LC/a;)I

    .line 153
    .line 154
    .line 155
    :cond_4
    iget-object v2, p0, LI2/v$l$a;->i:LI2/v;

    .line 156
    .line 157
    invoke-static {v2}, LI2/v;->o(LI2/v;)LC/d;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-interface {v2}, LC/d;->U8()Ljava/util/List;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    :cond_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    if-eqz v3, :cond_6

    .line 174
    .line 175
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    move-object v4, v3

    .line 180
    check-cast v4, LC/a;

    .line 181
    .line 182
    invoke-virtual {v4}, LC/a;->d()LC/c;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    invoke-virtual {v4}, LC/c;->j()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    invoke-static {v1, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v4

    .line 194
    if-eqz v4, :cond_5

    .line 195
    .line 196
    move-object v0, v3

    .line 197
    :cond_6
    check-cast v0, LC/a;

    .line 198
    .line 199
    if-eqz v0, :cond_7

    .line 200
    .line 201
    iget-object v1, p0, LI2/v$l$a;->i:LI2/v;

    .line 202
    .line 203
    invoke-static {v1}, LI2/v;->o(LI2/v;)LC/d;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-interface {v1, v0}, LC/d;->g0(LC/a;)I

    .line 208
    .line 209
    .line 210
    :cond_7
    iget-object v0, p0, LI2/v$l$a;->i:LI2/v;

    .line 211
    .line 212
    invoke-static {v0}, LI2/v;->o(LI2/v;)LC/d;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    iget-object v1, p0, LI2/v$l$a;->e:LC/a;

    .line 217
    .line 218
    invoke-interface {v0, v1}, LC/d;->X9(LC/a;)V

    .line 219
    .line 220
    .line 221
    new-instance v0, LI2/v$g$c;

    .line 222
    .line 223
    sget-object v1, LI2/v$h;->Replace:LI2/v$h;

    .line 224
    .line 225
    iget-object v2, p0, LI2/v$l$a;->e:LC/a;

    .line 226
    .line 227
    invoke-virtual {v2}, LC/a;->d()LC/c;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    invoke-virtual {v2}, LC/c;->j()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-direct {v0, v1, v2}, LI2/v$g$c;-><init>(LI2/v$h;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p1, v0}, LI2/v$b;->i(LI2/v$g;)V

    .line 239
    .line 240
    .line 241
    iget-object v0, p0, LI2/v$l$a;->i:LI2/v;

    .line 242
    .line 243
    invoke-static {v0, p1}, LI2/v;->m(LI2/v;LI2/v$b;)LI2/v$b;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    return-object p1

    .line 248
    :cond_8
    new-instance p1, Le7/l;

    .line 249
    .line 250
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 251
    .line 252
    .line 253
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/v$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI2/v$l$a;->a(LI2/v$b;)LI2/v$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
