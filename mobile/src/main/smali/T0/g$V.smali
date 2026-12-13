.class public final LT0/g$V;
.super Lkotlin/jvm/internal/r;
.source "ProtectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT0/g;->F0(LF3/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lo3/i;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lo3/i;",
        "it",
        "Le7/E;",
        "a",
        "(Lo3/i;)V"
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

.field public final synthetic i:LF3/g;


# direct methods
.method public constructor <init>(LT0/g;LF3/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT0/g$V;->e:LT0/g;

    .line 2
    .line 3
    iput-object p2, p0, LT0/g$V;->i:LF3/g;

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
.method public final a(Lo3/i;)V
    .locals 7

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LT0/g$V;->e:LT0/g;

    .line 7
    .line 8
    invoke-static {p1}, LT0/g;->o(LT0/g;)LT0/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-static {}, LT0/g;->v()LC3/a;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, "Configuration is null during the settings check, do nothing"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, LC3/a;->warn(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    sget-object v0, LG5/e;->n:LG5/e;

    .line 25
    .line 26
    iget-object v1, p0, LT0/g$V;->e:LT0/g;

    .line 27
    .line 28
    invoke-static {v1}, LT0/g;->p(LT0/g;)Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, LG5/e;->C(Landroid/content/Context;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p1}, LT0/a;->q()LY0/c$b;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, LY0/c$b;->c()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    iget-object v2, p0, LT0/g$V;->e:LT0/g;

    .line 45
    .line 46
    invoke-static {v2}, LT0/g;->A(LT0/g;)Li1/h;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {p1}, LT0/a;->q()LY0/c$b;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v3}, LY0/c$b;->e()Lcom/adguard/android/storage/RoutingMode;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v2, v0, v1, v3}, Li1/h;->g(ZZLcom/adguard/android/storage/RoutingMode;)Li1/h$b;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    iget-object v3, p0, LT0/g$V;->e:LT0/g;

    .line 63
    .line 64
    invoke-static {v3}, LT0/g;->y(LT0/g;)LY0/c;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-interface {v3}, LY0/c;->u0()Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    const/4 v4, 0x0

    .line 73
    const/4 v5, 0x1

    .line 74
    if-eqz v3, :cond_1

    .line 75
    .line 76
    iget-object v3, p0, LT0/g$V;->i:LF3/g;

    .line 77
    .line 78
    invoke-virtual {v3}, LF3/g;->b()LF3/f;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-virtual {v3}, LF3/f;->b()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    iget-object v6, p0, LT0/g$V;->i:LF3/g;

    .line 87
    .line 88
    invoke-virtual {v6}, LF3/g;->a()LF3/f;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    invoke-virtual {v6}, LF3/f;->b()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    if-eq v3, v6, :cond_1

    .line 97
    .line 98
    invoke-virtual {p1}, LT0/a;->q()LY0/c$b;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-virtual {v3}, LY0/c$b;->e()Lcom/adguard/android/storage/RoutingMode;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    sget-object v6, Lcom/adguard/android/storage/RoutingMode;->AutoProxy:Lcom/adguard/android/storage/RoutingMode;

    .line 107
    .line 108
    if-ne v3, v6, :cond_1

    .line 109
    .line 110
    move v3, v5

    .line 111
    goto :goto_0

    .line 112
    :cond_1
    move v3, v4

    .line 113
    :goto_0
    invoke-virtual {p1}, LT0/a;->r()Li1/h$b;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    invoke-static {v6, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    xor-int/2addr v2, v5

    .line 122
    if-nez v2, :cond_a

    .line 123
    .line 124
    if-eqz v3, :cond_2

    .line 125
    .line 126
    goto/16 :goto_3

    .line 127
    .line 128
    :cond_2
    invoke-virtual {p1}, LT0/a;->o()LJ/i$e;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    if-eqz v2, :cond_3

    .line 133
    .line 134
    invoke-virtual {v2}, LJ/i$e;->h()LJ/l;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    if-eqz v2, :cond_3

    .line 139
    .line 140
    invoke-virtual {v2}, LJ/l;->f()Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    goto :goto_1

    .line 145
    :cond_3
    move v2, v4

    .line 146
    :goto_1
    invoke-virtual {p1}, LT0/a;->o()LJ/i$e;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    if-eqz v3, :cond_4

    .line 151
    .line 152
    invoke-virtual {v3}, LJ/i$e;->e()Z

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    goto :goto_2

    .line 157
    :cond_4
    move v3, v4

    .line 158
    :goto_2
    iget-object v6, p0, LT0/g$V;->e:LT0/g;

    .line 159
    .line 160
    invoke-static {v6}, LT0/g;->q(LT0/g;)Ly/c;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    invoke-interface {v6, v1, v2, v3}, Ly/c;->mb(ZZZ)Ly/c$e;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-virtual {p1}, LT0/a;->l()Ly/c$e;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    if-eqz v2, :cond_5

    .line 177
    .line 178
    invoke-virtual {p1}, LT0/a;->a()Z

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    if-eq v0, v2, :cond_9

    .line 183
    .line 184
    :cond_5
    if-eqz v1, :cond_9

    .line 185
    .line 186
    invoke-static {}, LT0/g;->v()LC3/a;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    const-string v3, "Parameters from DNS filtering are not the same, let\'s restart the DNS Proxy"

    .line 191
    .line 192
    invoke-virtual {v2, v3}, LC3/a;->info(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p1}, LT0/a;->p()LI0/d$b;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-virtual {v2}, LI0/d$b;->a()LI0/d$b$a;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    if-eqz v2, :cond_6

    .line 204
    .line 205
    invoke-virtual {v2}, LI0/d$b$a;->a()LI0/c;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    if-eqz v2, :cond_6

    .line 210
    .line 211
    invoke-virtual {v2}, LI0/c;->h()LI0/c$a;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    if-eqz v2, :cond_6

    .line 216
    .line 217
    invoke-virtual {v2}, LI0/c$a;->e()Z

    .line 218
    .line 219
    .line 220
    move-result v2

    .line 221
    if-ne v2, v5, :cond_6

    .line 222
    .line 223
    move v4, v5

    .line 224
    :cond_6
    iget-object v2, p0, LT0/g$V;->e:LT0/g;

    .line 225
    .line 226
    invoke-static {v2}, LT0/g;->r(LT0/g;)LV0/d;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    if-nez v2, :cond_7

    .line 231
    .line 232
    if-eqz v4, :cond_7

    .line 233
    .line 234
    invoke-static {}, LT0/g;->v()LC3/a;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    const-string v3, "DNS proxy is null (Fake DNS mode), updating parameters without restart"

    .line 239
    .line 240
    invoke-virtual {v2, v3}, LC3/a;->info(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p1, v1}, LT0/a;->z(Ly/c$e;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p1, v0}, LT0/a;->u(Z)V

    .line 247
    .line 248
    .line 249
    return-void

    .line 250
    :cond_7
    iget-object v2, p0, LT0/g$V;->e:LT0/g;

    .line 251
    .line 252
    invoke-static {v2}, LT0/g;->r(LT0/g;)LV0/d;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    if-eqz v2, :cond_8

    .line 257
    .line 258
    invoke-virtual {p1}, LT0/a;->k()LI0/c;

    .line 259
    .line 260
    .line 261
    move-result-object v3

    .line 262
    invoke-virtual {p1}, LT0/a;->q()LY0/c$b;

    .line 263
    .line 264
    .line 265
    move-result-object v4

    .line 266
    invoke-virtual {v4}, LY0/c$b;->e()Lcom/adguard/android/storage/RoutingMode;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    invoke-virtual {v2, v1, v3, v4, v0}, LV0/d;->K(Ly/c$e;LI0/c;Lcom/adguard/android/storage/RoutingMode;Z)Z

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    if-ne v2, v5, :cond_8

    .line 275
    .line 276
    invoke-virtual {p1, v1}, LT0/a;->z(Ly/c$e;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {p1, v0}, LT0/a;->u(Z)V

    .line 280
    .line 281
    .line 282
    return-void

    .line 283
    :cond_8
    invoke-static {}, LT0/g;->v()LC3/a;

    .line 284
    .line 285
    .line 286
    move-result-object p1

    .line 287
    const-string v0, "The DNS proxy restart is failed, let\'s restart the entire protection"

    .line 288
    .line 289
    invoke-virtual {p1, v0}, LC3/a;->info(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    iget-object p1, p0, LT0/g$V;->e:LT0/g;

    .line 293
    .line 294
    invoke-virtual {p1, v5}, LT0/g;->S0(Z)V

    .line 295
    .line 296
    .line 297
    :cond_9
    return-void

    .line 298
    :cond_a
    :goto_3
    invoke-static {}, LT0/g;->v()LC3/a;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    new-instance v0, Ljava/lang/StringBuilder;

    .line 303
    .line 304
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 305
    .line 306
    .line 307
    const-string v1, "Restart protection. Routing parameters is changed="

    .line 308
    .line 309
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    const-string v1, ", need to reconfigure automatic proxy="

    .line 316
    .line 317
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    invoke-virtual {p1, v0}, LC3/a;->info(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    iget-object p1, p0, LT0/g$V;->e:LT0/g;

    .line 331
    .line 332
    invoke-virtual {p1, v5}, LT0/g;->S0(Z)V

    .line 333
    .line 334
    .line 335
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo3/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LT0/g$V;->a(Lo3/i;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
