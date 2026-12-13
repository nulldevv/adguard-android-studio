.class public final Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;
.super Lkotlin/jvm/internal/r;
.source "LicenseOrTrialSuccessActivationFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/N$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LI2/N$b;",
        "it",
        "Le7/E;",
        "a",
        "(LI2/N$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;

.field public final synthetic i:Landroid/widget/TextView;

.field public final synthetic j:Landroid/widget/TextView;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

.field public final synthetic l:Landroid/view/View;

.field public final synthetic m:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;Landroid/widget/TextView;Landroid/widget/TextView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Landroid/view/View;Landroid/view/ViewGroup;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->e:Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->i:Landroid/widget/TextView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->j:Landroid/widget/TextView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->l:Landroid/view/View;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->m:Landroid/view/ViewGroup;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(LI2/N$b;)V
    .locals 14

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LI2/N$b$a;

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v4, Lz/e;->FullVersionActivatedScreen:Lz/e;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    instance-of v4, p1, LI2/N$b$b;

    .line 17
    .line 18
    if-eqz v4, :cond_b

    .line 19
    .line 20
    sget-object v4, Lz/e;->TrialStartedScreen:Lz/e;

    .line 21
    .line 22
    :goto_0
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->i:Landroid/widget/TextView;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->e:Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;

    .line 27
    .line 28
    sget v7, Le/l;->d0:I

    .line 29
    .line 30
    new-array v8, v3, [Ljava/lang/Object;

    .line 31
    .line 32
    const/4 v10, 0x4

    .line 33
    const/4 v11, 0x0

    .line 34
    const/4 v9, 0x0

    .line 35
    invoke-static/range {v6 .. v11}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    instance-of v6, p1, LI2/N$b$b;

    .line 41
    .line 42
    if-eqz v6, :cond_9

    .line 43
    .line 44
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->e:Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;

    .line 45
    .line 46
    sget v8, Le/l;->e0:I

    .line 47
    .line 48
    new-array v9, v3, [Ljava/lang/Object;

    .line 49
    .line 50
    const/4 v11, 0x4

    .line 51
    const/4 v12, 0x0

    .line 52
    const/4 v10, 0x0

    .line 53
    invoke-static/range {v7 .. v12}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    :goto_1
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->j:Landroid/widget/TextView;

    .line 63
    .line 64
    const/16 v6, 0x8

    .line 65
    .line 66
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 67
    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_2
    instance-of v5, p1, LI2/N$b$b;

    .line 71
    .line 72
    if-eqz v5, :cond_4

    .line 73
    .line 74
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->j:Landroid/widget/TextView;

    .line 75
    .line 76
    invoke-virtual {v5, v3}, Landroid/view/View;->setVisibility(I)V

    .line 77
    .line 78
    .line 79
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->j:Landroid/widget/TextView;

    .line 80
    .line 81
    move-object v6, p1

    .line 82
    check-cast v6, LI2/N$b$b;

    .line 83
    .line 84
    invoke-virtual {v6}, LI2/N$b$b;->a()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    if-eqz v7, :cond_3

    .line 89
    .line 90
    iget-object v8, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->e:Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;

    .line 91
    .line 92
    sget v9, Le/l;->b0:I

    .line 93
    .line 94
    invoke-virtual {v6}, LI2/N$b$b;->a()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v10

    .line 102
    const/4 v12, 0x4

    .line 103
    const/4 v13, 0x0

    .line 104
    const/4 v11, 0x0

    .line 105
    invoke-static/range {v8 .. v13}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    goto :goto_2

    .line 110
    :cond_3
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->e:Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;

    .line 111
    .line 112
    sget v8, Le/l;->c0:I

    .line 113
    .line 114
    new-array v9, v3, [Ljava/lang/Object;

    .line 115
    .line 116
    const/4 v11, 0x4

    .line 117
    const/4 v12, 0x0

    .line 118
    const/4 v10, 0x0

    .line 119
    invoke-static/range {v7 .. v12}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    :goto_2
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 124
    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_4
    instance-of v5, p1, LI2/N$b$c;

    .line 128
    .line 129
    if-eqz v5, :cond_5

    .line 130
    .line 131
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->e:Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;

    .line 132
    .line 133
    invoke-static {p1, v3, v2, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_5
    :goto_3
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 138
    .line 139
    if-eqz v0, :cond_6

    .line 140
    .line 141
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->e:Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;

    .line 142
    .line 143
    sget v7, Le/l;->Y:I

    .line 144
    .line 145
    new-array v8, v3, [Ljava/lang/Object;

    .line 146
    .line 147
    const/4 v10, 0x4

    .line 148
    const/4 v11, 0x0

    .line 149
    const/4 v9, 0x0

    .line 150
    invoke-static/range {v6 .. v11}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    goto :goto_4

    .line 155
    :cond_6
    instance-of v0, p1, LI2/N$b$b;

    .line 156
    .line 157
    if-eqz v0, :cond_7

    .line 158
    .line 159
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->e:Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;

    .line 160
    .line 161
    sget v7, Le/l;->Z:I

    .line 162
    .line 163
    new-array v8, v3, [Ljava/lang/Object;

    .line 164
    .line 165
    const/4 v10, 0x4

    .line 166
    const/4 v11, 0x0

    .line 167
    const/4 v9, 0x0

    .line 168
    invoke-static/range {v6 .. v11}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    :goto_4
    invoke-virtual {v5, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    sget-object v6, Lh5/a;->a:Lh5/a;

    .line 176
    .line 177
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->l:Landroid/view/View;

    .line 178
    .line 179
    filled-new-array {p1}, [Landroid/view/View;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->m:Landroid/view/ViewGroup;

    .line 184
    .line 185
    const/4 v0, 0x1

    .line 186
    new-array v9, v0, [Landroid/view/View;

    .line 187
    .line 188
    aput-object p1, v9, v3

    .line 189
    .line 190
    const/16 v12, 0x1a

    .line 191
    .line 192
    const/4 v13, 0x0

    .line 193
    const/4 v8, 0x0

    .line 194
    const/4 v10, 0x0

    .line 195
    const/4 v11, 0x0

    .line 196
    invoke-static/range {v6 .. v13}, Lh5/a;->r(Lh5/a;[Landroid/view/View;Z[Landroid/view/View;ZLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 197
    .line 198
    .line 199
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->e:Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;

    .line 200
    .line 201
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;->A(Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;)LI2/N;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {p1, v0, v4}, LZ4/m;->i(LM5/a;LJ3/k;)V

    .line 206
    .line 207
    .line 208
    return-void

    .line 209
    :cond_7
    instance-of p1, p1, LI2/N$b$c;

    .line 210
    .line 211
    if-eqz p1, :cond_8

    .line 212
    .line 213
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->e:Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;

    .line 214
    .line 215
    invoke-static {p1, v3, v2, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    return-void

    .line 219
    :cond_8
    new-instance p1, Le7/l;

    .line 220
    .line 221
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 222
    .line 223
    .line 224
    throw p1

    .line 225
    :cond_9
    instance-of p1, p1, LI2/N$b$c;

    .line 226
    .line 227
    if-eqz p1, :cond_a

    .line 228
    .line 229
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->e:Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;

    .line 230
    .line 231
    invoke-static {p1, v3, v2, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    return-void

    .line 235
    :cond_a
    new-instance p1, Le7/l;

    .line 236
    .line 237
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 238
    .line 239
    .line 240
    throw p1

    .line 241
    :cond_b
    instance-of p1, p1, LI2/N$b$c;

    .line 242
    .line 243
    if-eqz p1, :cond_c

    .line 244
    .line 245
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->e:Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;

    .line 246
    .line 247
    invoke-static {p1, v3, v2, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    return-void

    .line 251
    :cond_c
    new-instance p1, Le7/l;

    .line 252
    .line 253
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 254
    .line 255
    .line 256
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/N$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment$b;->a(LI2/N$b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
