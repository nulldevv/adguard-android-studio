.class public final Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;
.super Lkotlin/jvm/internal/r;
.source "AddFilterRuleFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/f$a;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LI2/f$a;",
        "configuration",
        "Le7/E;",
        "a",
        "(LI2/f$a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

.field public final synthetic i:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LI2/f$a;)V
    .locals 12

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    const-string v3, "configuration"

    .line 5
    .line 6
    invoke-static {p1, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, LI2/f$a;->g()LT2/k;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 17
    .line 18
    invoke-static {v4}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->A(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Landroid/widget/Button;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    if-nez v4, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    invoke-virtual {p1}, LI2/f$a;->d()LI2/f$b;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    if-nez v5, :cond_2

    .line 30
    .line 31
    move v5, v2

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    move v5, v1

    .line 34
    :goto_0
    invoke-virtual {v4, v5}, Landroid/view/View;->setEnabled(Z)V

    .line 35
    .line 36
    .line 37
    :goto_1
    invoke-virtual {p1}, LI2/f$a;->f()LC5/a;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v4}, LC5/a;->a()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    check-cast v4, Ljava/lang/String;

    .line 46
    .line 47
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 48
    .line 49
    invoke-static {v5}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->E(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    if-eqz v5, :cond_3

    .line 54
    .line 55
    invoke-virtual {v5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    if-eqz v5, :cond_3

    .line 60
    .line 61
    invoke-virtual {v5}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    if-eqz v5, :cond_3

    .line 66
    .line 67
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    const/4 v5, 0x0

    .line 73
    :goto_2
    invoke-static {v5, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-nez v5, :cond_7

    .line 78
    .line 79
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 80
    .line 81
    invoke-static {v5}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->E(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    if-eqz v5, :cond_4

    .line 86
    .line 87
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 88
    .line 89
    invoke-static {v6}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->D(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    invoke-virtual {v5, v6}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->w(Landroid/text/TextWatcher;)V

    .line 94
    .line 95
    .line 96
    :cond_4
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 97
    .line 98
    invoke-static {v5}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->E(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    if-eqz v5, :cond_5

    .line 103
    .line 104
    invoke-virtual {v5, v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 105
    .line 106
    .line 107
    :cond_5
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 108
    .line 109
    invoke-static {v5}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->E(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    if-eqz v5, :cond_6

    .line 114
    .line 115
    invoke-virtual {v5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    if-eqz v5, :cond_6

    .line 120
    .line 121
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    invoke-virtual {v5, v4}, Landroid/widget/EditText;->setSelection(I)V

    .line 126
    .line 127
    .line 128
    :cond_6
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 129
    .line 130
    invoke-static {v4}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->E(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    if-eqz v4, :cond_7

    .line 135
    .line 136
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 137
    .line 138
    invoke-static {v5}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->D(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    invoke-virtual {v4, v5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->k(Landroid/text/TextWatcher;)V

    .line 143
    .line 144
    .line 145
    :cond_7
    invoke-virtual {p1}, LI2/f$a;->d()LI2/f$b;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    const/4 v5, -0x1

    .line 150
    if-nez v4, :cond_8

    .line 151
    .line 152
    move v4, v5

    .line 153
    goto :goto_3

    .line 154
    :cond_8
    sget-object v6, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g$a;->a:[I

    .line 155
    .line 156
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    aget v4, v6, v4

    .line 161
    .line 162
    :goto_3
    if-eq v4, v5, :cond_c

    .line 163
    .line 164
    if-eq v4, v2, :cond_b

    .line 165
    .line 166
    if-eq v4, v0, :cond_a

    .line 167
    .line 168
    const/4 v5, 0x3

    .line 169
    if-eq v4, v5, :cond_9

    .line 170
    .line 171
    goto :goto_4

    .line 172
    :cond_9
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 173
    .line 174
    invoke-static {v4}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->E(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    if-eqz v4, :cond_d

    .line 179
    .line 180
    sget v5, Le/l;->E0:I

    .line 181
    .line 182
    invoke-virtual {v4, v5, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 183
    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_a
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 187
    .line 188
    invoke-static {v4}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->E(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    if-eqz v4, :cond_d

    .line 193
    .line 194
    sget v5, Le/l;->C0:I

    .line 195
    .line 196
    invoke-virtual {v4, v5, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 197
    .line 198
    .line 199
    goto :goto_4

    .line 200
    :cond_b
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 201
    .line 202
    invoke-static {v4}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->E(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    if-eqz v4, :cond_d

    .line 207
    .line 208
    sget v5, Le/l;->D0:I

    .line 209
    .line 210
    invoke-virtual {v4, v5, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 211
    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_c
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 215
    .line 216
    invoke-static {v4}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->E(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    if-eqz v4, :cond_d

    .line 221
    .line 222
    invoke-virtual {v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->v()V

    .line 223
    .line 224
    .line 225
    :cond_d
    :goto_4
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 226
    .line 227
    invoke-static {v4}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->B(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)LC5/c;

    .line 228
    .line 229
    .line 230
    move-result-object v4

    .line 231
    invoke-virtual {v4, p1}, LC5/c;->b(Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 235
    .line 236
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->G(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)LN4/Q;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    if-eqz p1, :cond_e

    .line 241
    .line 242
    invoke-virtual {p1}, LN4/Q;->a()V

    .line 243
    .line 244
    .line 245
    return-void

    .line 246
    :cond_e
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 247
    .line 248
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->F(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Landroid/widget/TextView;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    if-eqz p1, :cond_11

    .line 253
    .line 254
    sget-object v4, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g$a;->b:[I

    .line 255
    .line 256
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    aget v3, v4, v3

    .line 261
    .line 262
    if-eq v3, v2, :cond_10

    .line 263
    .line 264
    if-ne v3, v0, :cond_f

    .line 265
    .line 266
    sget v3, Le/l;->A0:I

    .line 267
    .line 268
    goto :goto_5

    .line 269
    :cond_f
    new-instance p1, Le7/l;

    .line 270
    .line 271
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 272
    .line 273
    .line 274
    throw p1

    .line 275
    :cond_10
    sget v3, Le/l;->B0:I

    .line 276
    .line 277
    :goto_5
    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setText(I)V

    .line 278
    .line 279
    .line 280
    :cond_11
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 281
    .line 282
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->B(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)LC5/c;

    .line 283
    .line 284
    .line 285
    move-result-object v3

    .line 286
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 287
    .line 288
    const-string v5, "$recycler"

    .line 289
    .line 290
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    invoke-static {p1, v3, v4}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->K(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    invoke-static {p1, v3}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->J(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LN4/Q;)V

    .line 298
    .line 299
    .line 300
    sget-object v4, Lh5/a;->a:Lh5/a;

    .line 301
    .line 302
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 303
    .line 304
    new-array v5, v2, [Landroid/view/View;

    .line 305
    .line 306
    aput-object p1, v5, v1

    .line 307
    .line 308
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 309
    .line 310
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->H(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Landroid/view/View;

    .line 311
    .line 312
    .line 313
    move-result-object p1

    .line 314
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 315
    .line 316
    invoke-static {v3}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->A(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Landroid/widget/Button;

    .line 317
    .line 318
    .line 319
    move-result-object v3

    .line 320
    new-array v7, v0, [Landroid/view/View;

    .line 321
    .line 322
    aput-object p1, v7, v1

    .line 323
    .line 324
    aput-object v3, v7, v2

    .line 325
    .line 326
    const/16 v10, 0x1a

    .line 327
    .line 328
    const/4 v11, 0x0

    .line 329
    const/4 v6, 0x0

    .line 330
    const/4 v8, 0x0

    .line 331
    const/4 v9, 0x0

    .line 332
    invoke-static/range {v4 .. v11}, Lh5/a;->r(Lh5/a;[Landroid/view/View;Z[Landroid/view/View;ZLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 333
    .line 334
    .line 335
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/f$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;->a(LI2/f$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
