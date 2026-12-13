.class public final LT0/g$j0;
.super Lkotlin/jvm/internal/r;
.source "ProtectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT0/g;->O0(LT0/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LU3/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LU3/e;",
        "Le7/E;",
        "a",
        "(LU3/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LT0/g;

.field public final synthetic i:LT0/a;


# direct methods
.method public constructor <init>(LT0/g;LT0/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT0/g$j0;->e:LT0/g;

    .line 2
    .line 3
    iput-object p2, p0, LT0/g$j0;->i:LT0/a;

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
.method public final a(LU3/e;)V
    .locals 2

    .line 1
    const-string v0, "$this$tablePrinter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "Protection Configurations"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LU3/d;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LU3/d;->e()V

    .line 12
    .line 13
    .line 14
    sget-object v0, LT0/g$j0$d;->e:LT0/g$j0$d;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LT0/g$j0;->e:LT0/g;

    .line 20
    .line 21
    invoke-static {v0}, LT0/g;->w(LT0/g;)LU0/b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 26
    .line 27
    invoke-virtual {v1}, LT0/a;->p()LI0/d$b;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, LI0/d$b;->a()LI0/d$b$a;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, p1, v1}, LU0/b;->b(LU3/e;LI0/d$b$a;)V

    .line 36
    .line 37
    .line 38
    new-instance v0, LT0/g$j0$e;

    .line 39
    .line 40
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 41
    .line 42
    invoke-direct {v0, v1}, LT0/g$j0$e;-><init>(LT0/a;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 46
    .line 47
    .line 48
    new-instance v0, LT0/g$j0$f;

    .line 49
    .line 50
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 51
    .line 52
    invoke-direct {v0, v1}, LT0/g$j0$f;-><init>(LT0/a;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, LU3/d;->e()V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, LT0/g$j0;->e:LT0/g;

    .line 62
    .line 63
    invoke-static {v0}, LT0/g;->t(LT0/g;)LU0/a;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 68
    .line 69
    invoke-virtual {v1}, LT0/a;->n()Lcom/adguard/android/management/filtering/a$c;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v0, p1, v1}, LU0/a;->g(LU3/e;Lcom/adguard/android/management/filtering/a$c;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, LU3/d;->e()V

    .line 77
    .line 78
    .line 79
    sget-object v0, LT0/g$j0$g;->e:LT0/g$j0$g;

    .line 80
    .line 81
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 82
    .line 83
    .line 84
    new-instance v0, LT0/g$j0$h;

    .line 85
    .line 86
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 87
    .line 88
    invoke-direct {v0, v1}, LT0/g$j0$h;-><init>(LT0/a;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 92
    .line 93
    .line 94
    new-instance v0, LT0/g$j0$i;

    .line 95
    .line 96
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 97
    .line 98
    invoke-direct {v0, v1}, LT0/g$j0$i;-><init>(LT0/a;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 102
    .line 103
    .line 104
    new-instance v0, LT0/g$j0$j;

    .line 105
    .line 106
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 107
    .line 108
    invoke-direct {v0, v1}, LT0/g$j0$j;-><init>(LT0/a;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 112
    .line 113
    .line 114
    new-instance v0, LT0/g$j0$k;

    .line 115
    .line 116
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 117
    .line 118
    invoke-direct {v0, v1}, LT0/g$j0$k;-><init>(LT0/a;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 122
    .line 123
    .line 124
    new-instance v0, LT0/g$j0$l;

    .line 125
    .line 126
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 127
    .line 128
    invoke-direct {v0, v1}, LT0/g$j0$l;-><init>(LT0/a;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 132
    .line 133
    .line 134
    iget-object v0, p0, LT0/g$j0;->e:LT0/g;

    .line 135
    .line 136
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 137
    .line 138
    invoke-virtual {v1}, LT0/a;->d()LT3/a;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-static {v0, v1}, LT0/g;->b0(LT0/g;LT3/a;)Ljava/util/List;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    const-string v1, "Excluded apps"

    .line 147
    .line 148
    invoke-static {p1, v1, v0}, Lg/p;->a(LU3/e;Ljava/lang/String;Ljava/util/List;)Le7/E;

    .line 149
    .line 150
    .line 151
    new-instance v0, LT0/g$j0$a;

    .line 152
    .line 153
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 154
    .line 155
    invoke-direct {v0, v1}, LT0/g$j0$a;-><init>(LT0/a;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 159
    .line 160
    .line 161
    iget-object v0, p0, LT0/g$j0;->i:LT0/a;

    .line 162
    .line 163
    invoke-virtual {v0}, LT0/a;->q()LY0/c$b;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {v0}, LY0/c$b;->a()Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    const-string v1, "Excluded IPv4 routes"

    .line 172
    .line 173
    invoke-static {p1, v1, v0}, Lg/p;->a(LU3/e;Ljava/lang/String;Ljava/util/List;)Le7/E;

    .line 174
    .line 175
    .line 176
    iget-object v0, p0, LT0/g$j0;->i:LT0/a;

    .line 177
    .line 178
    invoke-virtual {v0}, LT0/a;->q()LY0/c$b;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {v0}, LY0/c$b;->b()Ljava/util/List;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    const-string v1, "Excluded IPv6 routes"

    .line 187
    .line 188
    invoke-static {p1, v1, v0}, Lg/p;->a(LU3/e;Ljava/lang/String;Ljava/util/List;)Le7/E;

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1}, LU3/d;->e()V

    .line 192
    .line 193
    .line 194
    iget-object v0, p0, LT0/g$j0;->e:LT0/g;

    .line 195
    .line 196
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 197
    .line 198
    invoke-virtual {v1}, LT0/a;->s()Ll1/a$a;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    invoke-static {v0, p1, v1}, LT0/g;->G(LT0/g;LU3/e;Ll1/a$a;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1}, LU3/d;->e()V

    .line 206
    .line 207
    .line 208
    iget-object v0, p0, LT0/g$j0;->e:LT0/g;

    .line 209
    .line 210
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 211
    .line 212
    invoke-virtual {v1}, LT0/a;->o()LJ/i$e;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-static {v0, p1, v1}, LT0/g;->F(LT0/g;LU3/e;LJ/i$e;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p1}, LU3/d;->e()V

    .line 220
    .line 221
    .line 222
    iget-object v0, p0, LT0/g$j0;->e:LT0/g;

    .line 223
    .line 224
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 225
    .line 226
    invoke-virtual {v1}, LT0/a;->l()Ly/c$e;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    invoke-static {v0, p1, v1}, LT0/g;->H(LT0/g;LU3/e;Ly/c$e;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {p1}, LU3/d;->e()V

    .line 234
    .line 235
    .line 236
    iget-object v0, p0, LT0/g$j0;->e:LT0/g;

    .line 237
    .line 238
    invoke-static {v0}, LT0/g;->t(LT0/g;)LU0/a;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 243
    .line 244
    invoke-virtual {v1}, LT0/a;->m()LC/d$d;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    invoke-virtual {v0, p1, v1}, LU0/a;->e(LU3/e;LC/d$d;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {p1}, LU3/d;->e()V

    .line 252
    .line 253
    .line 254
    sget-object v0, LT0/g$j0$b;->e:LT0/g$j0$b;

    .line 255
    .line 256
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 257
    .line 258
    .line 259
    new-instance v0, LT0/g$j0$c;

    .line 260
    .line 261
    iget-object v1, p0, LT0/g$j0;->i:LT0/a;

    .line 262
    .line 263
    invoke-direct {v0, v1}, LT0/g$j0$c;-><init>(LT0/a;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 267
    .line 268
    .line 269
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LU3/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LT0/g$j0;->a(LU3/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
