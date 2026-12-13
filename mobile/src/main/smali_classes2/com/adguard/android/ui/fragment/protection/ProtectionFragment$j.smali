.class public final Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;
.super Lkotlin/jvm/internal/r;
.source "ProtectionFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->W(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/U$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LI2/U$b;",
        "configuration",
        "Le7/E;",
        "c",
        "(LI2/U$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

.field public final synthetic i:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->i:Landroid/view/View;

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

.method public static synthetic a(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->d(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final d(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "$integrationViewConfiguration"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->d()Lt7/a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static final e(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p1, Le/f;->s0:I

    .line 7
    .line 8
    new-instance v0, Landroid/os/Bundle;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->R()Lz/e;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, v1}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {p0, p1, v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->I(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;ILandroid/os/Bundle;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final c(LI2/U$b;)V
    .locals 14

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LI2/U$b;->f()Le3/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    instance-of v1, v0, Le3/d$f;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    instance-of v1, v0, Le3/d$g;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    instance-of v1, v0, Le3/d$b;

    .line 21
    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    :goto_0
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$d;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->R()Lz/e;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$e;

    .line 33
    .line 34
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 35
    .line 36
    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$e;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 37
    .line 38
    .line 39
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$d;-><init>(Lz/e;Lkotlin/jvm/functions/Function2;)V

    .line 40
    .line 41
    .line 42
    goto/16 :goto_2

    .line 43
    .line 44
    :cond_2
    instance-of v1, v0, Le3/d$e;

    .line 45
    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    instance-of v1, v0, Le3/d$h;

    .line 50
    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    :goto_1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$e;

    .line 54
    .line 55
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 56
    .line 57
    invoke-virtual {v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->R()Lz/e;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$f;

    .line 62
    .line 63
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 64
    .line 65
    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$f;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 66
    .line 67
    .line 68
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$e;-><init>(Lz/e;Lkotlin/jvm/functions/Function2;)V

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_4
    instance-of v1, v0, Le3/d$a;

    .line 73
    .line 74
    if-eqz v1, :cond_5

    .line 75
    .line 76
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$a;

    .line 77
    .line 78
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$g;

    .line 79
    .line 80
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 81
    .line 82
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->i:Landroid/view/View;

    .line 83
    .line 84
    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$g;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V

    .line 85
    .line 86
    .line 87
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$a;-><init>(Lt7/a;)V

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_5
    instance-of v1, v0, Le3/d$c;

    .line 92
    .line 93
    if-eqz v1, :cond_6

    .line 94
    .line 95
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$b;

    .line 96
    .line 97
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 98
    .line 99
    invoke-virtual {v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->R()Lz/e;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$h;

    .line 104
    .line 105
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 106
    .line 107
    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$h;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 108
    .line 109
    .line 110
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$b;-><init>(Lz/e;Lkotlin/jvm/functions/Function2;)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_6
    instance-of v1, v0, Le3/d$d;

    .line 115
    .line 116
    if-eqz v1, :cond_7

    .line 117
    .line 118
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$c;

    .line 119
    .line 120
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 121
    .line 122
    invoke-virtual {v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->R()Lz/e;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$i;

    .line 127
    .line 128
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 129
    .line 130
    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$i;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 131
    .line 132
    .line 133
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$c;-><init>(Lz/e;Lkotlin/jvm/functions/Function2;)V

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_7
    instance-of v0, v0, Le3/d$i;

    .line 138
    .line 139
    if-eqz v0, :cond_15

    .line 140
    .line 141
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$e;

    .line 142
    .line 143
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 144
    .line 145
    invoke-virtual {v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->R()Lz/e;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$j;

    .line 150
    .line 151
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 152
    .line 153
    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$j;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 154
    .line 155
    .line 156
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$e;-><init>(Lz/e;Lkotlin/jvm/functions/Function2;)V

    .line 157
    .line 158
    .line 159
    :goto_2
    invoke-virtual {p1}, LI2/U$b;->h()Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    const/4 v2, 0x0

    .line 164
    const/4 v3, 0x0

    .line 165
    if-eqz v1, :cond_9

    .line 166
    .line 167
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 168
    .line 169
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->A(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    if-eqz v1, :cond_8

    .line 174
    .line 175
    invoke-static {v1}, LW4/r;->c(Landroid/view/View;)V

    .line 176
    .line 177
    .line 178
    :cond_8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 179
    .line 180
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->B(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    if-eqz v1, :cond_b

    .line 185
    .line 186
    invoke-static {v1}, LW4/r;->c(Landroid/view/View;)V

    .line 187
    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_9
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 191
    .line 192
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->A(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    const/4 v4, 0x1

    .line 197
    if-eqz v1, :cond_a

    .line 198
    .line 199
    invoke-static {v1, v3, v4, v2}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    :cond_a
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 203
    .line 204
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->B(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Landroid/view/View;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    if-eqz v1, :cond_b

    .line 209
    .line 210
    invoke-static {v1, v3, v4, v2}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    :cond_b
    :goto_3
    invoke-virtual {p1}, LI2/U$b;->a()Z

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    const/16 v4, 0x8

    .line 218
    .line 219
    if-eqz v1, :cond_e

    .line 220
    .line 221
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 222
    .line 223
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->y(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    if-eqz v1, :cond_c

    .line 228
    .line 229
    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->e()I

    .line 230
    .line 231
    .line 232
    move-result v5

    .line 233
    const/4 v6, 0x2

    .line 234
    invoke-static {v1, v5, v3, v6, v2}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->a()I

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    invoke-static {v1, v5, v3, v6, v2}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->c()I

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    invoke-virtual {v1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleNote(I)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;->b()I

    .line 252
    .line 253
    .line 254
    move-result v2

    .line 255
    invoke-virtual {v1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleNoteColorByAttr(I)V

    .line 256
    .line 257
    .line 258
    new-instance v2, Ld2/b;

    .line 259
    .line 260
    invoke-direct {v2, v0}, Ld2/b;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 264
    .line 265
    .line 266
    :cond_c
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 267
    .line 268
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->z(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Landroid/view/View;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    if-nez v0, :cond_d

    .line 273
    .line 274
    goto :goto_5

    .line 275
    :cond_d
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 276
    .line 277
    .line 278
    goto :goto_5

    .line 279
    :cond_e
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 280
    .line 281
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->y(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    if-nez v0, :cond_f

    .line 286
    .line 287
    goto :goto_4

    .line 288
    :cond_f
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 289
    .line 290
    .line 291
    :goto_4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 292
    .line 293
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->z(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Landroid/view/View;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    if-nez v0, :cond_10

    .line 298
    .line 299
    goto :goto_5

    .line 300
    :cond_10
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 301
    .line 302
    .line 303
    :goto_5
    invoke-virtual {p1}, LI2/U$b;->e()Z

    .line 304
    .line 305
    .line 306
    move-result v0

    .line 307
    if-eqz v0, :cond_11

    .line 308
    .line 309
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;->FullFunctionalityAvailable:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;

    .line 310
    .line 311
    goto :goto_6

    .line 312
    :cond_11
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;->FullFunctionalityUnavailable:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;

    .line 313
    .line 314
    :goto_6
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 315
    .line 316
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->F(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)LJ5/a;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    if-eqz v1, :cond_12

    .line 321
    .line 322
    invoke-virtual {v1, v0}, LJ5/a;->a(Lu3/c;)V

    .line 323
    .line 324
    .line 325
    :cond_12
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 326
    .line 327
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->i:Landroid/view/View;

    .line 328
    .line 329
    invoke-virtual {p1}, LI2/U$b;->i()Z

    .line 330
    .line 331
    .line 332
    move-result v2

    .line 333
    invoke-static {v0, v1, v2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->N(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;Z)V

    .line 334
    .line 335
    .line 336
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 337
    .line 338
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->i:Landroid/view/View;

    .line 339
    .line 340
    sget v7, Le/f;->T0:I

    .line 341
    .line 342
    sget v8, Le/f;->o0:I

    .line 343
    .line 344
    new-instance v10, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$a;

    .line 345
    .line 346
    invoke-direct {v10, v5}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$a;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 347
    .line 348
    .line 349
    const/4 v11, 0x4

    .line 350
    const/4 v12, 0x0

    .line 351
    const/4 v9, 0x0

    .line 352
    invoke-static/range {v5 .. v12}, LZ4/k;->m(LZ4/k;Landroid/view/View;IILt7/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/view/View;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 357
    .line 358
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 359
    .line 360
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->H(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)LI2/U;

    .line 361
    .line 362
    .line 363
    move-result-object v2

    .line 364
    invoke-virtual {v2}, LI2/U;->n()Z

    .line 365
    .line 366
    .line 367
    move-result v2

    .line 368
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;

    .line 369
    .line 370
    invoke-direct {v5, p1, v1, v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$b;-><init>(LI2/U$b;Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v0, v2, v5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->u(ZLkotlin/jvm/functions/Function1;)V

    .line 374
    .line 375
    .line 376
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 377
    .line 378
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->i:Landroid/view/View;

    .line 379
    .line 380
    sget v8, Le/f;->a:I

    .line 381
    .line 382
    sget v9, Le/f;->l0:I

    .line 383
    .line 384
    new-instance v11, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$c;

    .line 385
    .line 386
    invoke-direct {v11, v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$c;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 387
    .line 388
    .line 389
    const/4 v12, 0x4

    .line 390
    const/4 v13, 0x0

    .line 391
    const/4 v10, 0x0

    .line 392
    move-object v6, v0

    .line 393
    invoke-static/range {v6 .. v13}, LZ4/k;->m(LZ4/k;Landroid/view/View;IILt7/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/view/View;

    .line 394
    .line 395
    .line 396
    move-result-object v1

    .line 397
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 398
    .line 399
    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->J(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V

    .line 400
    .line 401
    .line 402
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 403
    .line 404
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->x(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    if-nez v0, :cond_13

    .line 409
    .line 410
    goto :goto_7

    .line 411
    :cond_13
    invoke-virtual {p1}, LI2/U$b;->c()Z

    .line 412
    .line 413
    .line 414
    move-result v1

    .line 415
    if-eqz v1, :cond_14

    .line 416
    .line 417
    move v3, v4

    .line 418
    :cond_14
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 419
    .line 420
    .line 421
    :goto_7
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->i:Landroid/view/View;

    .line 422
    .line 423
    sget v1, Le/f;->w7:I

    .line 424
    .line 425
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;

    .line 430
    .line 431
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$d;

    .line 432
    .line 433
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 434
    .line 435
    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j$d;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 436
    .line 437
    .line 438
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;->setEndIconClickListener(Lt7/a;)V

    .line 439
    .line 440
    .line 441
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 442
    .line 443
    new-instance v2, Ld2/c;

    .line 444
    .line 445
    invoke-direct {v2, v1}, Ld2/c;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 446
    .line 447
    .line 448
    invoke-virtual {v0, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 449
    .line 450
    .line 451
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;

    .line 452
    .line 453
    invoke-virtual {p1}, LI2/U$b;->j()Z

    .line 454
    .line 455
    .line 456
    move-result v1

    .line 457
    invoke-virtual {p1}, LI2/U$b;->g()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object p1

    .line 461
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->K(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;ZLjava/lang/String;)V

    .line 462
    .line 463
    .line 464
    return-void

    .line 465
    :cond_15
    new-instance p1, Le7/l;

    .line 466
    .line 467
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 468
    .line 469
    .line 470
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/U$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;->c(LI2/U$b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
