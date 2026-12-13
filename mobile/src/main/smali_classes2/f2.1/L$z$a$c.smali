.class public final Lf2/L$z$a$c;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L$z$a;->a(LF4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LE4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LE4/e;",
        "Le7/E;",
        "d",
        "(LE4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Ls1/d;

.field public final synthetic j:Lf2/L;

.field public final synthetic k:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Ls1/d;Lf2/L;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "Landroid/view/View;",
            ">;",
            "Ls1/d;",
            "Lf2/L;",
            "I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf2/L$z$a$c;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$z$a$c;->i:Ls1/d;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$z$a$c;->j:Lf2/L;

    .line 6
    .line 7
    iput p4, p0, Lf2/L$z$a$c;->k:I

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(Ly4/p;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lf2/L$z$a$c;->f(Ly4/p;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lkotlin/jvm/internal/G;Ls1/d;Lf2/L;ILandroid/view/View;Ly4/p;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lf2/L$z$a$c;->e(Lkotlin/jvm/internal/G;Ls1/d;Lf2/L;ILandroid/view/View;Ly4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ly4/p;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lf2/L$z$a$c;->g(Ly4/p;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final e(Lkotlin/jvm/internal/G;Ls1/d;Lf2/L;ILandroid/view/View;Ly4/p;)V
    .locals 6

    .line 1
    const-string v0, "$connectionView"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$tab"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "this$0"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "view"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "dialog"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget v0, Le/f;->q2:I

    .line 27
    .line 28
    invoke-virtual {p4, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 33
    .line 34
    sget v1, Le/f;->U1:I

    .line 35
    .line 36
    invoke-virtual {p4, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    sget v2, Le/f;->T1:I

    .line 41
    .line 42
    invoke-virtual {p4, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p4

    .line 46
    check-cast p4, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 47
    .line 48
    iput-object v0, p0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 49
    .line 50
    const/4 p0, 0x1

    .line 51
    invoke-virtual {v0, p0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, p0}, Landroid/view/View;->setFocusable(Z)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, Ls1/d;->b()LH0/a;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    const/4 v3, 0x2

    .line 62
    const/4 v4, 0x0

    .line 63
    const/4 v5, 0x0

    .line 64
    if-eqz v2, :cond_1

    .line 65
    .line 66
    invoke-virtual {p1}, Ls1/d;->b()LH0/a;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    if-eqz v2, :cond_1

    .line 71
    .line 72
    invoke-virtual {v2}, LH0/a;->k()Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-ne v2, p0, :cond_1

    .line 77
    .line 78
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    sget p0, Le/e;->H1:I

    .line 82
    .line 83
    invoke-static {v0, p0, v4, v3, v5}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    sget p0, Le/l;->Ez:I

    .line 87
    .line 88
    invoke-virtual {v0, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(I)V

    .line 89
    .line 90
    .line 91
    sget p0, Le/l;->Dz:I

    .line 92
    .line 93
    invoke-virtual {v0, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(I)V

    .line 94
    .line 95
    .line 96
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-static {v1}, LW4/r;->c(Landroid/view/View;)V

    .line 100
    .line 101
    .line 102
    invoke-static {p4}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    invoke-static {p4}, LW4/r;->c(Landroid/view/View;)V

    .line 106
    .line 107
    .line 108
    sget p0, Le/e;->J0:I

    .line 109
    .line 110
    invoke-static {p4, p0, v4, v3, v5}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    sget p0, Le/l;->Fz:I

    .line 114
    .line 115
    invoke-virtual {p4, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(I)V

    .line 116
    .line 117
    .line 118
    invoke-static {p2}, Lf2/L;->n0(Lf2/L;)Lcom/adguard/android/ui/view/BrowserWebView;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    if-eqz p0, :cond_0

    .line 123
    .line 124
    invoke-virtual {p0}, Landroid/webkit/WebView;->getUrl()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    goto :goto_0

    .line 129
    :cond_0
    move-object p0, v5

    .line 130
    :goto_0
    invoke-virtual {p1}, Ls1/d;->i()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-static {p2, p0, p1}, Lf2/L;->q0(Lf2/L;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    invoke-virtual {p4, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    sget p0, Le/e;->j0:I

    .line 142
    .line 143
    invoke-static {p4, p0, v4, v3, v5}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    new-instance p0, Lf2/k0;

    .line 147
    .line 148
    invoke-direct {p0, p5, p3}, Lf2/k0;-><init>(Ly4/p;I)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p4, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 152
    .line 153
    .line 154
    goto/16 :goto_2

    .line 155
    .line 156
    :cond_1
    invoke-virtual {p1}, Ls1/d;->b()LH0/a;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    if-eqz v2, :cond_3

    .line 161
    .line 162
    invoke-virtual {p1}, Ls1/d;->b()LH0/a;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    if-eqz v2, :cond_3

    .line 167
    .line 168
    invoke-virtual {v2}, LH0/a;->k()Z

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    if-nez v2, :cond_3

    .line 173
    .line 174
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    sget p0, Le/e;->Z2:I

    .line 178
    .line 179
    invoke-static {v0, p0, v4, v3, v5}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    sget p0, Le/l;->zz:I

    .line 183
    .line 184
    invoke-virtual {v0, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(I)V

    .line 185
    .line 186
    .line 187
    sget p0, Le/l;->yz:I

    .line 188
    .line 189
    invoke-virtual {v0, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(I)V

    .line 190
    .line 191
    .line 192
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    invoke-static {v1}, LW4/r;->c(Landroid/view/View;)V

    .line 196
    .line 197
    .line 198
    invoke-static {p4}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    invoke-static {p4}, LW4/r;->c(Landroid/view/View;)V

    .line 202
    .line 203
    .line 204
    sget p0, Le/e;->I0:I

    .line 205
    .line 206
    invoke-static {p4, p0, v4, v3, v5}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    sget p0, Le/l;->Az:I

    .line 210
    .line 211
    invoke-virtual {p4, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(I)V

    .line 212
    .line 213
    .line 214
    invoke-static {p2}, Lf2/L;->n0(Lf2/L;)Lcom/adguard/android/ui/view/BrowserWebView;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    if-eqz p0, :cond_2

    .line 219
    .line 220
    invoke-virtual {p0}, Landroid/webkit/WebView;->getUrl()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    goto :goto_1

    .line 225
    :cond_2
    move-object p0, v5

    .line 226
    :goto_1
    invoke-virtual {p1}, Ls1/d;->i()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    invoke-static {p2, p0, p1}, Lf2/L;->q0(Lf2/L;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    invoke-virtual {p4, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    sget p0, Le/e;->j0:I

    .line 238
    .line 239
    invoke-static {p4, p0, v4, v3, v5}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    new-instance p0, Lf2/l0;

    .line 243
    .line 244
    invoke-direct {p0, p5, p3}, Lf2/l0;-><init>(Ly4/p;I)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {p4, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 248
    .line 249
    .line 250
    goto :goto_2

    .line 251
    :cond_3
    invoke-virtual {p1}, Ls1/d;->b()LH0/a;

    .line 252
    .line 253
    .line 254
    move-result-object p3

    .line 255
    if-nez p3, :cond_4

    .line 256
    .line 257
    invoke-static {p2, p1}, Lf2/L;->E0(Lf2/L;Ls1/d;)Z

    .line 258
    .line 259
    .line 260
    move-result p2

    .line 261
    if-eqz p2, :cond_4

    .line 262
    .line 263
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    sget p1, Le/e;->I1:I

    .line 267
    .line 268
    invoke-static {v0, p1, v4, v3, v5}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    sget p1, Le/l;->Cz:I

    .line 272
    .line 273
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(I)V

    .line 274
    .line 275
    .line 276
    sget p1, Le/l;->Bz:I

    .line 277
    .line 278
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(I)V

    .line 279
    .line 280
    .line 281
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    invoke-static {v1, v4, p0, v5}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    invoke-static {p4}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    invoke-static {p4, v4, p0, v5}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    goto :goto_2

    .line 294
    :cond_4
    invoke-virtual {p1}, Ls1/d;->b()LH0/a;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    if-nez p1, :cond_5

    .line 299
    .line 300
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 301
    .line 302
    .line 303
    sget p1, Le/e;->Z2:I

    .line 304
    .line 305
    invoke-static {v0, p1, v4, v3, v5}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    sget p1, Le/l;->zz:I

    .line 309
    .line 310
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(I)V

    .line 311
    .line 312
    .line 313
    sget p1, Le/l;->yz:I

    .line 314
    .line 315
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(I)V

    .line 316
    .line 317
    .line 318
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    invoke-static {v1, v4, p0, v5}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    invoke-static {p4}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    invoke-static {p4, v4, p0, v5}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    :cond_5
    :goto_2
    return-void
.end method

.method public static final f(Ly4/p;ILandroid/view/View;)V
    .locals 0

    .line 1
    const-string p2, "$dialog"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Ly4/p;->e(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final g(Ly4/p;ILandroid/view/View;)V
    .locals 0

    .line 1
    const-string p2, "$dialog"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Ly4/p;->e(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final d(LE4/e;)V
    .locals 5

    .line 1
    const-string v0, "$this$customView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lf2/L$z$a$c;->e:Lkotlin/jvm/internal/G;

    .line 7
    .line 8
    iget-object v1, p0, Lf2/L$z$a$c;->i:Ls1/d;

    .line 9
    .line 10
    iget-object v2, p0, Lf2/L$z$a$c;->j:Lf2/L;

    .line 11
    .line 12
    iget v3, p0, Lf2/L$z$a$c;->k:I

    .line 13
    .line 14
    new-instance v4, Lf2/j0;

    .line 15
    .line 16
    invoke-direct {v4, v0, v1, v2, v3}, Lf2/j0;-><init>(Lkotlin/jvm/internal/G;Ls1/d;Lf2/L;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v4}, LE4/e;->a(LE4/f;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$z$a$c;->d(LE4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
