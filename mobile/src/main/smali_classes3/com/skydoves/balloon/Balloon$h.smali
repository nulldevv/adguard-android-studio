.class public final Lcom/skydoves/balloon/Balloon$h;
.super Ljava/lang/Object;
.source "Balloon.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/skydoves/balloon/Balloon;->U(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0010\u0004\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u00a8\u0006\u0003"
    }
    d2 = {
        "Le7/E;",
        "run",
        "()V",
        "com/skydoves/balloon/Balloon$initializeArrow$1$3",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x4,
        0x2
    }
.end annotation


# instance fields
.field public final synthetic e:Landroidx/appcompat/widget/AppCompatImageView;

.field public final synthetic i:Lcom/skydoves/balloon/Balloon;

.field public final synthetic j:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/AppCompatImageView;Lcom/skydoves/balloon/Balloon;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/skydoves/balloon/Balloon$h;->j:Landroid/view/View;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon$h;->j:Landroid/view/View;

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/skydoves/balloon/Balloon;->b(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v0, v0, Lcom/skydoves/balloon/Balloon$b;->x:Lz6/a;

    .line 20
    .line 21
    sget-object v1, Lz6/e;->a:[I

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    aget v0, v1, v0

    .line 28
    .line 29
    const-string v1, "this"

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    const-string v3, "binding.balloonCard"

    .line 33
    .line 34
    if-eq v0, v2, :cond_3

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    const/4 v5, 0x2

    .line 38
    if-eq v0, v5, :cond_2

    .line 39
    .line 40
    const/4 v6, 0x3

    .line 41
    if-eq v0, v6, :cond_1

    .line 42
    .line 43
    const/4 v4, 0x4

    .line 44
    if-ne v0, v4, :cond_0

    .line 45
    .line 46
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 47
    .line 48
    const/high16 v4, 0x42b40000    # 90.0f

    .line 49
    .line 50
    invoke-virtual {v0, v4}, Landroid/view/View;->setRotation(F)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 54
    .line 55
    iget-object v4, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 56
    .line 57
    invoke-static {v4}, Lcom/skydoves/balloon/Balloon;->j(Lcom/skydoves/balloon/Balloon;)LA6/a;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    iget-object v4, v4, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 62
    .line 63
    invoke-static {v4, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4}, Landroid/view/View;->getX()F

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    iget-object v6, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 71
    .line 72
    invoke-static {v6}, Lcom/skydoves/balloon/Balloon;->j(Lcom/skydoves/balloon/Balloon;)LA6/a;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    iget-object v6, v6, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 77
    .line 78
    invoke-static {v6, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    int-to-float v6, v6

    .line 86
    add-float/2addr v4, v6

    .line 87
    int-to-float v2, v2

    .line 88
    sub-float/2addr v4, v2

    .line 89
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 90
    .line 91
    invoke-static {v2}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    iget v2, v2, Lcom/skydoves/balloon/Balloon$b;->t:I

    .line 96
    .line 97
    iget-object v6, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 98
    .line 99
    invoke-static {v6}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    iget v6, v6, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 104
    .line 105
    sub-int/2addr v2, v6

    .line 106
    div-int/2addr v2, v5

    .line 107
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    int-to-float v2, v2

    .line 112
    sub-float/2addr v4, v2

    .line 113
    invoke-virtual {v0, v4}, Landroid/view/View;->setX(F)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 117
    .line 118
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 119
    .line 120
    iget-object v4, p0, Lcom/skydoves/balloon/Balloon$h;->j:Landroid/view/View;

    .line 121
    .line 122
    invoke-static {v2, v4}, Lcom/skydoves/balloon/Balloon;->f(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)F

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    invoke-virtual {v0, v2}, Landroid/view/View;->setY(F)V

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 130
    .line 131
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    iget-boolean v0, v0, Lcom/skydoves/balloon/Balloon$b;->r:Z

    .line 136
    .line 137
    if-eqz v0, :cond_4

    .line 138
    .line 139
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 140
    .line 141
    new-instance v2, Landroid/graphics/drawable/BitmapDrawable;

    .line 142
    .line 143
    iget-object v4, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 144
    .line 145
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    iget-object v5, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 150
    .line 151
    iget-object v6, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 152
    .line 153
    invoke-static {v6, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 157
    .line 158
    invoke-static {v1}, Lcom/skydoves/balloon/Balloon;->j(Lcom/skydoves/balloon/Balloon;)LA6/a;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    iget-object v1, v1, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 163
    .line 164
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    int-to-float v1, v1

    .line 172
    iget-object v3, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 173
    .line 174
    invoke-virtual {v3}, Landroid/view/View;->getY()F

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    invoke-static {v5, v6, v1, v3}, Lcom/skydoves/balloon/Balloon;->a(Lcom/skydoves/balloon/Balloon;Landroidx/appcompat/widget/AppCompatImageView;FF)Landroid/graphics/Bitmap;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-direct {v2, v4, v1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0, v2}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 186
    .line 187
    .line 188
    goto/16 :goto_0

    .line 189
    .line 190
    :cond_0
    new-instance v0, Le7/l;

    .line 191
    .line 192
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 193
    .line 194
    .line 195
    throw v0

    .line 196
    :cond_1
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 197
    .line 198
    const/high16 v6, -0x3d4c0000    # -90.0f

    .line 199
    .line 200
    invoke-virtual {v0, v6}, Landroid/view/View;->setRotation(F)V

    .line 201
    .line 202
    .line 203
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 204
    .line 205
    iget-object v6, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 206
    .line 207
    invoke-static {v6}, Lcom/skydoves/balloon/Balloon;->j(Lcom/skydoves/balloon/Balloon;)LA6/a;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    iget-object v6, v6, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 212
    .line 213
    invoke-static {v6, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v6}, Landroid/view/View;->getX()F

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    iget-object v6, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 221
    .line 222
    invoke-static {v6}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 223
    .line 224
    .line 225
    move-result-object v6

    .line 226
    iget v6, v6, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 227
    .line 228
    int-to-float v6, v6

    .line 229
    sub-float/2addr v3, v6

    .line 230
    int-to-float v2, v2

    .line 231
    add-float/2addr v3, v2

    .line 232
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 233
    .line 234
    invoke-static {v2}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    iget v2, v2, Lcom/skydoves/balloon/Balloon$b;->t:I

    .line 239
    .line 240
    iget-object v6, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 241
    .line 242
    invoke-static {v6}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 243
    .line 244
    .line 245
    move-result-object v6

    .line 246
    iget v6, v6, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 247
    .line 248
    sub-int/2addr v2, v6

    .line 249
    div-int/2addr v2, v5

    .line 250
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    int-to-float v2, v2

    .line 255
    add-float/2addr v3, v2

    .line 256
    invoke-virtual {v0, v3}, Landroid/view/View;->setX(F)V

    .line 257
    .line 258
    .line 259
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 260
    .line 261
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 262
    .line 263
    iget-object v3, p0, Lcom/skydoves/balloon/Balloon$h;->j:Landroid/view/View;

    .line 264
    .line 265
    invoke-static {v2, v3}, Lcom/skydoves/balloon/Balloon;->f(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)F

    .line 266
    .line 267
    .line 268
    move-result v2

    .line 269
    invoke-virtual {v0, v2}, Landroid/view/View;->setY(F)V

    .line 270
    .line 271
    .line 272
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 273
    .line 274
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    iget-boolean v0, v0, Lcom/skydoves/balloon/Balloon$b;->r:Z

    .line 279
    .line 280
    if-eqz v0, :cond_4

    .line 281
    .line 282
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 283
    .line 284
    new-instance v2, Landroid/graphics/drawable/BitmapDrawable;

    .line 285
    .line 286
    iget-object v3, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 287
    .line 288
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    iget-object v5, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 293
    .line 294
    iget-object v6, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 295
    .line 296
    invoke-static {v6, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 300
    .line 301
    invoke-virtual {v1}, Landroid/view/View;->getY()F

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    invoke-static {v5, v6, v4, v1}, Lcom/skydoves/balloon/Balloon;->a(Lcom/skydoves/balloon/Balloon;Landroidx/appcompat/widget/AppCompatImageView;FF)Landroid/graphics/Bitmap;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    invoke-direct {v2, v3, v1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v0, v2}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 313
    .line 314
    .line 315
    goto/16 :goto_0

    .line 316
    .line 317
    :cond_2
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 318
    .line 319
    invoke-virtual {v0, v4}, Landroid/view/View;->setRotation(F)V

    .line 320
    .line 321
    .line 322
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 323
    .line 324
    iget-object v5, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 325
    .line 326
    iget-object v6, p0, Lcom/skydoves/balloon/Balloon$h;->j:Landroid/view/View;

    .line 327
    .line 328
    invoke-static {v5, v6}, Lcom/skydoves/balloon/Balloon;->e(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)F

    .line 329
    .line 330
    .line 331
    move-result v5

    .line 332
    invoke-virtual {v0, v5}, Landroid/view/View;->setX(F)V

    .line 333
    .line 334
    .line 335
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 336
    .line 337
    iget-object v5, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 338
    .line 339
    invoke-static {v5}, Lcom/skydoves/balloon/Balloon;->j(Lcom/skydoves/balloon/Balloon;)LA6/a;

    .line 340
    .line 341
    .line 342
    move-result-object v5

    .line 343
    iget-object v5, v5, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 344
    .line 345
    invoke-static {v5, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v5}, Landroid/view/View;->getY()F

    .line 349
    .line 350
    .line 351
    move-result v3

    .line 352
    iget-object v5, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 353
    .line 354
    invoke-static {v5}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 355
    .line 356
    .line 357
    move-result-object v5

    .line 358
    iget v5, v5, Lcom/skydoves/balloon/Balloon$b;->s:I

    .line 359
    .line 360
    int-to-float v5, v5

    .line 361
    sub-float/2addr v3, v5

    .line 362
    int-to-float v2, v2

    .line 363
    add-float/2addr v3, v2

    .line 364
    invoke-virtual {v0, v3}, Landroid/view/View;->setY(F)V

    .line 365
    .line 366
    .line 367
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 368
    .line 369
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    iget-boolean v0, v0, Lcom/skydoves/balloon/Balloon$b;->r:Z

    .line 374
    .line 375
    if-eqz v0, :cond_4

    .line 376
    .line 377
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 378
    .line 379
    new-instance v2, Landroid/graphics/drawable/BitmapDrawable;

    .line 380
    .line 381
    iget-object v3, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 382
    .line 383
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 384
    .line 385
    .line 386
    move-result-object v3

    .line 387
    iget-object v5, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 388
    .line 389
    iget-object v6, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 390
    .line 391
    invoke-static {v6, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 395
    .line 396
    invoke-virtual {v1}, Landroid/view/View;->getX()F

    .line 397
    .line 398
    .line 399
    move-result v1

    .line 400
    invoke-static {v5, v6, v1, v4}, Lcom/skydoves/balloon/Balloon;->a(Lcom/skydoves/balloon/Balloon;Landroidx/appcompat/widget/AppCompatImageView;FF)Landroid/graphics/Bitmap;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    invoke-direct {v2, v3, v1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v0, v2}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 408
    .line 409
    .line 410
    goto/16 :goto_0

    .line 411
    .line 412
    :cond_3
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 413
    .line 414
    const/high16 v4, 0x43340000    # 180.0f

    .line 415
    .line 416
    invoke-virtual {v0, v4}, Landroid/view/View;->setRotation(F)V

    .line 417
    .line 418
    .line 419
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 420
    .line 421
    iget-object v4, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 422
    .line 423
    iget-object v5, p0, Lcom/skydoves/balloon/Balloon$h;->j:Landroid/view/View;

    .line 424
    .line 425
    invoke-static {v4, v5}, Lcom/skydoves/balloon/Balloon;->e(Lcom/skydoves/balloon/Balloon;Landroid/view/View;)F

    .line 426
    .line 427
    .line 428
    move-result v4

    .line 429
    invoke-virtual {v0, v4}, Landroid/view/View;->setX(F)V

    .line 430
    .line 431
    .line 432
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 433
    .line 434
    iget-object v4, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 435
    .line 436
    invoke-static {v4}, Lcom/skydoves/balloon/Balloon;->j(Lcom/skydoves/balloon/Balloon;)LA6/a;

    .line 437
    .line 438
    .line 439
    move-result-object v4

    .line 440
    iget-object v4, v4, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 441
    .line 442
    invoke-static {v4, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v4}, Landroid/view/View;->getY()F

    .line 446
    .line 447
    .line 448
    move-result v4

    .line 449
    iget-object v5, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 450
    .line 451
    invoke-static {v5}, Lcom/skydoves/balloon/Balloon;->j(Lcom/skydoves/balloon/Balloon;)LA6/a;

    .line 452
    .line 453
    .line 454
    move-result-object v5

    .line 455
    iget-object v5, v5, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 456
    .line 457
    invoke-static {v5, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 461
    .line 462
    .line 463
    move-result v5

    .line 464
    int-to-float v5, v5

    .line 465
    add-float/2addr v4, v5

    .line 466
    int-to-float v2, v2

    .line 467
    sub-float/2addr v4, v2

    .line 468
    invoke-virtual {v0, v4}, Landroid/view/View;->setY(F)V

    .line 469
    .line 470
    .line 471
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 472
    .line 473
    iget-object v2, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 474
    .line 475
    invoke-static {v2}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 476
    .line 477
    .line 478
    move-result-object v2

    .line 479
    iget v2, v2, Lcom/skydoves/balloon/Balloon$b;->F:F

    .line 480
    .line 481
    invoke-static {v0, v2}, Landroidx/core/view/ViewCompat;->setElevation(Landroid/view/View;F)V

    .line 482
    .line 483
    .line 484
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 485
    .line 486
    invoke-static {v0}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    iget-boolean v0, v0, Lcom/skydoves/balloon/Balloon$b;->r:Z

    .line 491
    .line 492
    if-eqz v0, :cond_4

    .line 493
    .line 494
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 495
    .line 496
    new-instance v2, Landroid/graphics/drawable/BitmapDrawable;

    .line 497
    .line 498
    iget-object v4, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 499
    .line 500
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 501
    .line 502
    .line 503
    move-result-object v4

    .line 504
    iget-object v5, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 505
    .line 506
    iget-object v6, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 507
    .line 508
    invoke-static {v6, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 509
    .line 510
    .line 511
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 512
    .line 513
    invoke-virtual {v1}, Landroid/view/View;->getX()F

    .line 514
    .line 515
    .line 516
    move-result v1

    .line 517
    iget-object v7, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 518
    .line 519
    invoke-static {v7}, Lcom/skydoves/balloon/Balloon;->j(Lcom/skydoves/balloon/Balloon;)LA6/a;

    .line 520
    .line 521
    .line 522
    move-result-object v7

    .line 523
    iget-object v7, v7, LA6/a;->d:Lcom/skydoves/balloon/radius/RadiusLayout;

    .line 524
    .line 525
    invoke-static {v7, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    .line 529
    .line 530
    .line 531
    move-result v3

    .line 532
    int-to-float v3, v3

    .line 533
    invoke-static {v5, v6, v1, v3}, Lcom/skydoves/balloon/Balloon;->a(Lcom/skydoves/balloon/Balloon;Landroidx/appcompat/widget/AppCompatImageView;FF)Landroid/graphics/Bitmap;

    .line 534
    .line 535
    .line 536
    move-result-object v1

    .line 537
    invoke-direct {v2, v4, v1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 538
    .line 539
    .line 540
    invoke-virtual {v0, v2}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 541
    .line 542
    .line 543
    :cond_4
    :goto_0
    iget-object v0, p0, Lcom/skydoves/balloon/Balloon$h;->e:Landroidx/appcompat/widget/AppCompatImageView;

    .line 544
    .line 545
    iget-object v1, p0, Lcom/skydoves/balloon/Balloon$h;->i:Lcom/skydoves/balloon/Balloon;

    .line 546
    .line 547
    invoke-static {v1}, Lcom/skydoves/balloon/Balloon;->l(Lcom/skydoves/balloon/Balloon;)Lcom/skydoves/balloon/Balloon$b;

    .line 548
    .line 549
    .line 550
    move-result-object v1

    .line 551
    iget-boolean v1, v1, Lcom/skydoves/balloon/Balloon$b;->p:Z

    .line 552
    .line 553
    invoke-static {v0, v1}, LB6/e;->d(Landroid/view/View;Z)V

    .line 554
    .line 555
    .line 556
    return-void
.end method
