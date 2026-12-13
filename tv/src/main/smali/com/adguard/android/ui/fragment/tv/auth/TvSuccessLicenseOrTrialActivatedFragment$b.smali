.class public final Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;
.super Lkotlin/jvm/internal/r;
.source "TvSuccessLicenseOrTrialActivatedFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lb2/E$b;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lb2/E$b;",
        "it",
        "Lm6/E;",
        "a",
        "(Lb2/E$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/widget/TextView;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;

.field public final synthetic j:Landroid/widget/TextView;

.field public final synthetic k:Landroid/widget/Button;

.field public final synthetic l:Landroid/view/View;

.field public final synthetic m:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>(Landroid/widget/TextView;Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;Landroid/widget/TextView;Landroid/widget/Button;Landroid/view/View;Landroid/view/ViewGroup;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->e:Landroid/widget/TextView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->i:Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->j:Landroid/widget/TextView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->k:Landroid/widget/Button;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->l:Landroid/view/View;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->m:Landroid/view/ViewGroup;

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
.method public final a(Lb2/E$b;)V
    .locals 13

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lb2/E$b$a;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    const-string v2, "$buyLicenseButton"

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->e:Landroid/widget/TextView;

    .line 16
    .line 17
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->i:Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;

    .line 18
    .line 19
    sget v6, Le/j;->n4:I

    .line 20
    .line 21
    new-array v7, v4, [Ljava/lang/Object;

    .line 22
    .line 23
    const/4 v9, 0x4

    .line 24
    const/4 v10, 0x0

    .line 25
    const/4 v8, 0x0

    .line 26
    invoke-static/range {v5 .. v10}, Lcom/adguard/mobile/multikit/common/ui/extension/f;->f(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->j:Landroid/widget/TextView;

    .line 34
    .line 35
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->i:Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;

    .line 36
    .line 37
    sget v6, Le/j;->j4:I

    .line 38
    .line 39
    new-array v7, v4, [Ljava/lang/Object;

    .line 40
    .line 41
    invoke-static/range {v5 .. v10}, Lcom/adguard/mobile/multikit/common/ui/extension/f;->f(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->k:Landroid/widget/Button;

    .line 49
    .line 50
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p1, v4, v1, v3}, LT3/p;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    instance-of v0, p1, Lb2/E$b$b;

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->e:Landroid/widget/TextView;

    .line 62
    .line 63
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->i:Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;

    .line 64
    .line 65
    sget v6, Le/j;->m4:I

    .line 66
    .line 67
    new-array v7, v4, [Ljava/lang/Object;

    .line 68
    .line 69
    const/4 v9, 0x4

    .line 70
    const/4 v10, 0x0

    .line 71
    const/4 v8, 0x0

    .line 72
    invoke-static/range {v5 .. v10}, Lcom/adguard/mobile/multikit/common/ui/extension/f;->f(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->j:Landroid/widget/TextView;

    .line 80
    .line 81
    check-cast p1, Lb2/E$b$b;

    .line 82
    .line 83
    invoke-virtual {p1}, Lb2/E$b$b;->a()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    if-eqz v5, :cond_2

    .line 88
    .line 89
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->j:Landroid/widget/TextView;

    .line 90
    .line 91
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    const-string v6, "getContext(...)"

    .line 96
    .line 97
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    sget v6, Le/j;->k4:I

    .line 101
    .line 102
    invoke-virtual {p1}, Lb2/E$b$b;->a()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    if-nez v6, :cond_1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_1
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {v5, v6, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    const/16 v3, 0x3f

    .line 122
    .line 123
    invoke-static {p1, v3}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    goto :goto_0

    .line 128
    :cond_2
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->i:Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;

    .line 129
    .line 130
    sget v6, Le/j;->l4:I

    .line 131
    .line 132
    new-array v7, v4, [Ljava/lang/Object;

    .line 133
    .line 134
    const/4 v9, 0x4

    .line 135
    const/4 v10, 0x0

    .line 136
    const/4 v8, 0x0

    .line 137
    invoke-static/range {v5 .. v10}, Lcom/adguard/mobile/multikit/common/ui/extension/f;->f(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    :goto_0
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 142
    .line 143
    .line 144
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->k:Landroid/widget/Button;

    .line 145
    .line 146
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-static {p1}, LT3/p;->c(Landroid/view/View;)V

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_3
    instance-of p1, p1, Lb2/E$b$c;

    .line 154
    .line 155
    if-eqz p1, :cond_4

    .line 156
    .line 157
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->i:Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;

    .line 158
    .line 159
    const/4 v0, 0x3

    .line 160
    invoke-static {p1, v4, v3, v0, v3}, Lcom/adguard/mobile/multikit/common/ui/extension/f;->c(Landroidx/fragment/app/Fragment;ZLB6/a;ILjava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :cond_4
    :goto_1
    sget-object v5, Ld4/a;->a:Ld4/a;

    .line 165
    .line 166
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->l:Landroid/view/View;

    .line 167
    .line 168
    filled-new-array {p1}, [Landroid/view/View;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->m:Landroid/view/ViewGroup;

    .line 173
    .line 174
    new-array v8, v1, [Landroid/view/View;

    .line 175
    .line 176
    aput-object p1, v8, v4

    .line 177
    .line 178
    new-instance v10, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b$a;

    .line 179
    .line 180
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->i:Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;

    .line 181
    .line 182
    invoke-direct {v10, p1}, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b$a;-><init>(Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment;)V

    .line 183
    .line 184
    .line 185
    const/16 v11, 0xa

    .line 186
    .line 187
    const/4 v12, 0x0

    .line 188
    const/4 v7, 0x0

    .line 189
    const/4 v9, 0x0

    .line 190
    invoke-static/range {v5 .. v12}, Ld4/a;->p(Ld4/a;[Landroid/view/View;Z[Landroid/view/View;ZLB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 191
    .line 192
    .line 193
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lb2/E$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/auth/TvSuccessLicenseOrTrialActivatedFragment$b;->a(Lb2/E$b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
