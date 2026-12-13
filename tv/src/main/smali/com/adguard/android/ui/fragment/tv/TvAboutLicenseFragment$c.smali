.class public final Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;
.super Lkotlin/jvm/internal/r;
.source "TvAboutLicenseFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->e0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lb2/a$c;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lb2/a$c;",
        "configuration",
        "Lm6/E;",
        "a",
        "(Lb2/a$c;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lb2/a$c;)V
    .locals 6

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lb2/a$c$d;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->K(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V

    .line 13
    .line 14
    .line 15
    goto/16 :goto_2

    .line 16
    .line 17
    :cond_0
    instance-of v0, p1, Lb2/a$c$a;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->N(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V

    .line 24
    .line 25
    .line 26
    goto/16 :goto_2

    .line 27
    .line 28
    :cond_1
    instance-of v0, p1, Lb2/a$c$b;

    .line 29
    .line 30
    if-eqz v0, :cond_7

    .line 31
    .line 32
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 33
    .line 34
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->r(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const/4 v0, 0x0

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 45
    .line 46
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->p(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 56
    .line 57
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-eqz p1, :cond_4

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    :cond_4
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 67
    .line 68
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-eqz p1, :cond_5

    .line 73
    .line 74
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 75
    .line 76
    .line 77
    :cond_5
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 78
    .line 79
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->t(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    if-eqz p1, :cond_6

    .line 84
    .line 85
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 86
    .line 87
    .line 88
    :cond_6
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 89
    .line 90
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->q(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-eqz p1, :cond_12

    .line 95
    .line 96
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 97
    .line 98
    .line 99
    goto/16 :goto_2

    .line 100
    .line 101
    :cond_7
    instance-of v0, p1, Lb2/a$c$c;

    .line 102
    .line 103
    if-eqz v0, :cond_12

    .line 104
    .line 105
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 106
    .line 107
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->E(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V

    .line 108
    .line 109
    .line 110
    move-object v0, p1

    .line 111
    check-cast v0, Lb2/a$c$c;

    .line 112
    .line 113
    instance-of v1, v0, Lb2/a$c$c$d;

    .line 114
    .line 115
    if-eqz v1, :cond_8

    .line 116
    .line 117
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 118
    .line 119
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->A(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_8
    instance-of v1, v0, Lb2/a$c$c$c;

    .line 124
    .line 125
    if-eqz v1, :cond_9

    .line 126
    .line 127
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 128
    .line 129
    sget-object v0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;->Trial:Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;

    .line 130
    .line 131
    invoke-static {p1, v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->z(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;)V

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_9
    instance-of v1, v0, Lb2/a$c$c$b;

    .line 136
    .line 137
    if-eqz v1, :cond_a

    .line 138
    .line 139
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 140
    .line 141
    sget-object v0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;->License:Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;

    .line 142
    .line 143
    invoke-static {p1, v0}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->z(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;)V

    .line 144
    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_a
    instance-of v1, v0, Lb2/a$c$c$h;

    .line 148
    .line 149
    if-eqz v1, :cond_b

    .line 150
    .line 151
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 152
    .line 153
    check-cast p1, Lb2/a$c$c$h;

    .line 154
    .line 155
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->J(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c$h;)V

    .line 156
    .line 157
    .line 158
    goto :goto_0

    .line 159
    :cond_b
    instance-of v1, v0, Lb2/a$c$c$f;

    .line 160
    .line 161
    if-eqz v1, :cond_c

    .line 162
    .line 163
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 164
    .line 165
    check-cast p1, Lb2/a$c$c$f;

    .line 166
    .line 167
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->G(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c$f;)V

    .line 168
    .line 169
    .line 170
    goto :goto_0

    .line 171
    :cond_c
    instance-of v1, v0, Lb2/a$c$c$g;

    .line 172
    .line 173
    if-eqz v1, :cond_d

    .line 174
    .line 175
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 176
    .line 177
    check-cast p1, Lb2/a$c$c$g;

    .line 178
    .line 179
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->H(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c$g;)V

    .line 180
    .line 181
    .line 182
    goto :goto_0

    .line 183
    :cond_d
    instance-of v1, v0, Lb2/a$c$c$e;

    .line 184
    .line 185
    if-eqz v1, :cond_e

    .line 186
    .line 187
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 188
    .line 189
    check-cast p1, Lb2/a$c$c$e;

    .line 190
    .line 191
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->F(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c$e;)V

    .line 192
    .line 193
    .line 194
    goto :goto_0

    .line 195
    :cond_e
    instance-of v0, v0, Lb2/a$c$c$a;

    .line 196
    .line 197
    if-eqz v0, :cond_f

    .line 198
    .line 199
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 200
    .line 201
    check-cast p1, Lb2/a$c$c$a;

    .line 202
    .line 203
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->D(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lb2/a$c$c$a;)V

    .line 204
    .line 205
    .line 206
    :cond_f
    :goto_0
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 207
    .line 208
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->v(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)LY3/a;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    if-eqz p1, :cond_10

    .line 213
    .line 214
    invoke-virtual {p1}, LY3/b;->a()V

    .line 215
    .line 216
    .line 217
    :cond_10
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 218
    .line 219
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->r(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 224
    .line 225
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->p(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 230
    .line 231
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->q(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 236
    .line 237
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->t(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 238
    .line 239
    .line 240
    move-result-object v3

    .line 241
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 242
    .line 243
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 244
    .line 245
    .line 246
    move-result-object v4

    .line 247
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 248
    .line 249
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 250
    .line 251
    .line 252
    move-result-object v5

    .line 253
    filled-new-array/range {v0 .. v5}, [Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    invoke-static {p1}, Ln6/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;

    .line 262
    .line 263
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    :cond_11
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    if-eqz v1, :cond_12

    .line 272
    .line 273
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 278
    .line 279
    if-eqz v1, :cond_11

    .line 280
    .line 281
    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;->B(Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V

    .line 282
    .line 283
    .line 284
    goto :goto_1

    .line 285
    :cond_12
    :goto_2
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lb2/a$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment$c;->a(Lb2/a$c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
