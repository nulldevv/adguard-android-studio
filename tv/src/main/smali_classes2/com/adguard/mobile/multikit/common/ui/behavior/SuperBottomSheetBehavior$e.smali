.class public final Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;
.super Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$f;
.source "SuperBottomSheetBehavior.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior<",
        "TV;TP;TC;>.f;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0082\u0004\u0018\u00002\u00180\u0001R\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;",
        "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$f;",
        "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;",
        "<init>",
        "(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V",
        "Landroid/view/View;",
        "bottomSheet",
        "",
        "slideOffset",
        "Lm6/E;",
        "onSlide",
        "(Landroid/view/View;F)V",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior<",
            "TV;TP;TC;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$f;-><init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSlide(Landroid/view/View;F)V
    .locals 7

    .line 1
    const-string v0, "bottomSheet"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->l()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    cmpl-float p1, p2, p1

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    const/4 v1, 0x4

    .line 16
    const/4 v2, 0x0

    .line 17
    const-string v3, "content"

    .line 18
    .line 19
    const-string v4, "preview"

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    if-lez p1, :cond_8

    .line 23
    .line 24
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->b(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    invoke-static {v3}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    move-object p1, v5

    .line 36
    :cond_0
    iget-object v6, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 37
    .line 38
    invoke-static {v6}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->d(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    if-nez v6, :cond_1

    .line 43
    .line 44
    invoke-static {v4}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    move-object v6, v5

    .line 48
    :cond_1
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    int-to-float v6, v6

    .line 53
    neg-float v6, v6

    .line 54
    invoke-virtual {p1, v6}, Landroid/view/View;->setTranslationY(F)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 58
    .line 59
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->d(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-nez p1, :cond_2

    .line 64
    .line 65
    invoke-static {v4}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    move-object p1, v5

    .line 69
    :cond_2
    iget-object v6, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 70
    .line 71
    invoke-static {v6}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->d(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    if-nez v6, :cond_3

    .line 76
    .line 77
    invoke-static {v4}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    move-object v6, v5

    .line 81
    :cond_3
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    int-to-float v6, v6

    .line 86
    neg-float v6, v6

    .line 87
    invoke-virtual {p1, v6}, Landroid/view/View;->setTranslationY(F)V

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 91
    .line 92
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->d(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-nez p1, :cond_4

    .line 97
    .line 98
    invoke-static {v4}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    move-object p1, v5

    .line 102
    :cond_4
    invoke-virtual {p1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 103
    .line 104
    .line 105
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 106
    .line 107
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->b(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    if-nez p1, :cond_5

    .line 112
    .line 113
    invoke-static {v3}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    move-object p1, v5

    .line 117
    :cond_5
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 118
    .line 119
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->l()F

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    sub-float/2addr p2, v2

    .line 124
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 125
    .line 126
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->l()F

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    const/high16 v6, 0x3f800000    # 1.0f

    .line 131
    .line 132
    sub-float/2addr v6, v2

    .line 133
    div-float/2addr p2, v6

    .line 134
    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    .line 135
    .line 136
    .line 137
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 138
    .line 139
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->d(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    if-nez p1, :cond_6

    .line 144
    .line 145
    invoke-static {v4}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    move-object p1, v5

    .line 149
    :cond_6
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 150
    .line 151
    .line 152
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 153
    .line 154
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->b(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    if-nez p1, :cond_7

    .line 159
    .line 160
    invoke-static {v3}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    goto :goto_0

    .line 164
    :cond_7
    move-object v5, p1

    .line 165
    :goto_0
    invoke-virtual {v5, v0}, Landroid/view/View;->setVisibility(I)V

    .line 166
    .line 167
    .line 168
    goto/16 :goto_2

    .line 169
    .line 170
    :cond_8
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 171
    .line 172
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->b(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    if-nez p1, :cond_9

    .line 177
    .line 178
    invoke-static {v3}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    move-object p1, v5

    .line 182
    :cond_9
    invoke-virtual {p1, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 183
    .line 184
    .line 185
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 186
    .line 187
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->d(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    if-nez p1, :cond_a

    .line 192
    .line 193
    invoke-static {v4}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    move-object p1, v5

    .line 197
    :cond_a
    invoke-virtual {p1, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 198
    .line 199
    .line 200
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 201
    .line 202
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->b(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    if-nez p1, :cond_b

    .line 207
    .line 208
    invoke-static {v3}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    move-object p1, v5

    .line 212
    :cond_b
    invoke-virtual {p1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 213
    .line 214
    .line 215
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 216
    .line 217
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->d(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    if-nez p1, :cond_c

    .line 222
    .line 223
    invoke-static {v4}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    move-object p1, v5

    .line 227
    :cond_c
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 228
    .line 229
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->l()F

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    sub-float/2addr p2, v2

    .line 234
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 235
    .line 236
    .line 237
    move-result p2

    .line 238
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 239
    .line 240
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->l()F

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    div-float/2addr p2, v2

    .line 245
    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    .line 246
    .line 247
    .line 248
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 249
    .line 250
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->d(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    if-nez p1, :cond_d

    .line 255
    .line 256
    invoke-static {v4}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    move-object p1, v5

    .line 260
    :cond_d
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 261
    .line 262
    .line 263
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;->b:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 264
    .line 265
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->b(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    if-nez p1, :cond_e

    .line 270
    .line 271
    invoke-static {v3}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    goto :goto_1

    .line 275
    :cond_e
    move-object v5, p1

    .line 276
    :goto_1
    invoke-virtual {v5, v1}, Landroid/view/View;->setVisibility(I)V

    .line 277
    .line 278
    .line 279
    :goto_2
    return-void
.end method
