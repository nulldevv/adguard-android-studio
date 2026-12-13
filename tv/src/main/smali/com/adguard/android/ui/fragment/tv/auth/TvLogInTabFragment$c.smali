.class public final Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;
.super Lkotlin/jvm/internal/r;
.source "TvLogInTabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lb2/y$c;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lb2/y$c;",
        "it",
        "Lm6/E;",
        "a",
        "(Lb2/y$c;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroidx/navigation/NavController;

.field public final synthetic i:Landroid/widget/ImageView;

.field public final synthetic j:Landroid/widget/TextView;

.field public final synthetic k:Landroid/view/View;

.field public final synthetic l:Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;


# direct methods
.method public constructor <init>(Landroidx/navigation/NavController;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->e:Landroidx/navigation/NavController;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->i:Landroid/widget/ImageView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->j:Landroid/widget/TextView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->k:Landroid/view/View;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->l:Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Lb2/y$c;)V
    .locals 14

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    const-string v3, "it"

    .line 5
    .line 6
    invoke-static {p1, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->e:Landroidx/navigation/NavController;

    .line 10
    .line 11
    invoke-virtual {v3}, Landroidx/navigation/NavController;->getCurrentBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    const/4 v4, 0x0

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    invoke-virtual {v3}, Landroidx/navigation/NavBackStackEntry;->getDestination()Landroidx/navigation/NavDestination;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    invoke-virtual {v3}, Landroidx/navigation/NavDestination;->getId()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move-object v3, v4

    .line 34
    :goto_0
    sget v5, Le/e;->Q1:I

    .line 35
    .line 36
    const-string v6, "$qrCode"

    .line 37
    .line 38
    if-nez v3, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    if-ne v7, v5, :cond_2

    .line 46
    .line 47
    sget-object v8, Lc4/g;->a:Lc4/g;

    .line 48
    .line 49
    iget-object v9, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->i:Landroid/widget/ImageView;

    .line 50
    .line 51
    invoke-static {v9, v6}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Lb2/y$c;->a()Lb2/y$d;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v3}, Lb2/y$d;->a()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v10

    .line 62
    const/4 v12, 0x4

    .line 63
    const/4 v13, 0x0

    .line 64
    const/4 v11, 0x0

    .line 65
    invoke-static/range {v8 .. v13}, Lc4/g;->d(Lc4/g;Landroid/widget/ImageView;Ljava/lang/String;IILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->j:Landroid/widget/TextView;

    .line 69
    .line 70
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    const-string v5, "getContext(...)"

    .line 75
    .line 76
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    sget v5, Le/h;->c:I

    .line 80
    .line 81
    invoke-virtual {p1}, Lb2/y$c;->b()I

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    sget v7, Le/j;->i4:I

    .line 86
    .line 87
    invoke-virtual {p1}, Lb2/y$c;->b()I

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 92
    .line 93
    .line 94
    move-result-object v8

    .line 95
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    invoke-static {v4, v5, v6, v7, v8}, LB2/k;->b(Landroid/content/Context;III[Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 104
    .line 105
    .line 106
    sget-object v5, Ld4/a;->a:Ld4/a;

    .line 107
    .line 108
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->k:Landroid/view/View;

    .line 109
    .line 110
    filled-new-array {v3}, [Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->i:Landroid/widget/ImageView;

    .line 115
    .line 116
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->j:Landroid/widget/TextView;

    .line 117
    .line 118
    new-array v8, v2, [Landroid/view/View;

    .line 119
    .line 120
    aput-object v3, v8, v1

    .line 121
    .line 122
    aput-object v4, v8, v0

    .line 123
    .line 124
    const/16 v11, 0x1a

    .line 125
    .line 126
    const/4 v12, 0x0

    .line 127
    const/4 v7, 0x0

    .line 128
    const/4 v9, 0x0

    .line 129
    const/4 v10, 0x0

    .line 130
    invoke-static/range {v5 .. v12}, Ld4/a;->p(Ld4/a;[Landroid/view/View;Z[Landroid/view/View;ZLB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 131
    .line 132
    .line 133
    goto/16 :goto_4

    .line 134
    .line 135
    :cond_2
    :goto_1
    sget v5, Le/e;->P1:I

    .line 136
    .line 137
    if-nez v3, :cond_3

    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_3
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    if-ne v7, v5, :cond_4

    .line 145
    .line 146
    sget-object v8, Lc4/g;->a:Lc4/g;

    .line 147
    .line 148
    iget-object v9, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->i:Landroid/widget/ImageView;

    .line 149
    .line 150
    invoke-static {v9, v6}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1}, Lb2/y$c;->a()Lb2/y$d;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    invoke-virtual {v3}, Lb2/y$d;->b()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v10

    .line 161
    const/4 v12, 0x4

    .line 162
    const/4 v13, 0x0

    .line 163
    const/4 v11, 0x0

    .line 164
    invoke-static/range {v8 .. v13}, Lc4/g;->d(Lc4/g;Landroid/widget/ImageView;Ljava/lang/String;IILjava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->j:Landroid/widget/TextView;

    .line 168
    .line 169
    sget v4, Le/j;->h4:I

    .line 170
    .line 171
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(I)V

    .line 172
    .line 173
    .line 174
    sget-object v5, Ld4/a;->a:Ld4/a;

    .line 175
    .line 176
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->k:Landroid/view/View;

    .line 177
    .line 178
    filled-new-array {v3}, [Landroid/view/View;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->i:Landroid/widget/ImageView;

    .line 183
    .line 184
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->j:Landroid/widget/TextView;

    .line 185
    .line 186
    new-array v8, v2, [Landroid/view/View;

    .line 187
    .line 188
    aput-object v3, v8, v1

    .line 189
    .line 190
    aput-object v4, v8, v0

    .line 191
    .line 192
    const/16 v11, 0x1a

    .line 193
    .line 194
    const/4 v12, 0x0

    .line 195
    const/4 v7, 0x0

    .line 196
    const/4 v9, 0x0

    .line 197
    const/4 v10, 0x0

    .line 198
    invoke-static/range {v5 .. v12}, Ld4/a;->p(Ld4/a;[Landroid/view/View;Z[Landroid/view/View;ZLB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 199
    .line 200
    .line 201
    goto :goto_4

    .line 202
    :cond_4
    :goto_2
    sget v5, Le/e;->R1:I

    .line 203
    .line 204
    if-nez v3, :cond_5

    .line 205
    .line 206
    goto :goto_4

    .line 207
    :cond_5
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 208
    .line 209
    .line 210
    move-result v3

    .line 211
    if-ne v3, v5, :cond_8

    .line 212
    .line 213
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->l:Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;

    .line 214
    .line 215
    invoke-static {v3}, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;->o(Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;)Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    if-eqz v3, :cond_6

    .line 220
    .line 221
    invoke-virtual {v3}, Landroid/view/View;->findFocus()Landroid/view/View;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    :cond_6
    if-nez v4, :cond_7

    .line 226
    .line 227
    goto :goto_3

    .line 228
    :cond_7
    sget v3, Le/e;->Q0:I

    .line 229
    .line 230
    invoke-virtual {v4, v3}, Landroid/view/View;->setNextFocusDownId(I)V

    .line 231
    .line 232
    .line 233
    :goto_3
    sget-object v5, Ld4/a;->a:Ld4/a;

    .line 234
    .line 235
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->k:Landroid/view/View;

    .line 236
    .line 237
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->i:Landroid/widget/ImageView;

    .line 238
    .line 239
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->j:Landroid/widget/TextView;

    .line 240
    .line 241
    const/4 v7, 0x3

    .line 242
    new-array v7, v7, [Landroid/view/View;

    .line 243
    .line 244
    aput-object v3, v7, v1

    .line 245
    .line 246
    aput-object v4, v7, v0

    .line 247
    .line 248
    aput-object v6, v7, v2

    .line 249
    .line 250
    const/16 v11, 0xe

    .line 251
    .line 252
    const/4 v12, 0x0

    .line 253
    const/4 v0, 0x0

    .line 254
    const-wide/16 v8, 0x0

    .line 255
    .line 256
    const/4 v10, 0x0

    .line 257
    move-object v6, v7

    .line 258
    move v7, v0

    .line 259
    invoke-static/range {v5 .. v12}, Ld4/a;->l(Ld4/a;[Landroid/view/View;ZJLB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 260
    .line 261
    .line 262
    :cond_8
    :goto_4
    instance-of v0, p1, Lb2/y$c$a;

    .line 263
    .line 264
    if-eqz v0, :cond_9

    .line 265
    .line 266
    sget-object v1, Lc4/f;->a:Lc4/f;

    .line 267
    .line 268
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->l:Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;

    .line 269
    .line 270
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    new-instance v4, Landroid/os/Bundle;

    .line 275
    .line 276
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 277
    .line 278
    .line 279
    check-cast p1, Lb2/y$c$a;

    .line 280
    .line 281
    invoke-virtual {p1}, Lb2/y$c$a;->c()LP1/a;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    const-string v0, "activation_type_key"

    .line 286
    .line 287
    invoke-virtual {v4, v0, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 288
    .line 289
    .line 290
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 291
    .line 292
    const/16 v8, 0x38

    .line 293
    .line 294
    const/4 v9, 0x0

    .line 295
    const-class v3, Lcom/adguard/android/ui/activity/tv/TvSuccessLicenseOrTrialActivationActivity;

    .line 296
    .line 297
    const/4 v5, 0x0

    .line 298
    const/4 v6, 0x0

    .line 299
    const/4 v7, 0x0

    .line 300
    invoke-static/range {v1 .. v9}, Lc4/f;->i(Lc4/f;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 301
    .line 302
    .line 303
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->l:Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment;

    .line 304
    .line 305
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 306
    .line 307
    .line 308
    move-result-object p1

    .line 309
    if-eqz p1, :cond_a

    .line 310
    .line 311
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 312
    .line 313
    .line 314
    goto :goto_5

    .line 315
    :cond_9
    instance-of p1, p1, Lb2/y$c$b;

    .line 316
    .line 317
    :cond_a
    :goto_5
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lb2/y$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/auth/TvLogInTabFragment$c;->a(Lb2/y$c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
