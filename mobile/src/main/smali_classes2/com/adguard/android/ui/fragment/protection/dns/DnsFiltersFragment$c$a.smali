.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;
.super Lkotlin/jvm/internal/r;
.source "DnsFiltersFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lo1/b;LX4/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/o<",
        "LN4/e0$a;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;",
        "LN4/P$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "LN4/e0$a;",
        "LN4/e0;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "b",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;

.field public final synthetic i:Lo1/b;

.field public final synthetic j:LX4/a;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lo1/b;LX4/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->i:Lo1/b;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->j:LX4/a;

    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lo1/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->c(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lo1/b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lo1/b;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "$filterWithMeta"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget p2, Le/f;->j:I

    .line 12
    .line 13
    new-instance v0, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v1, "dns_filter_key"

    .line 19
    .line 20
    invoke-virtual {p1}, Lo1/b;->b()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Le7/E;->a:Le7/E;

    .line 28
    .line 29
    invoke-static {p0, p2, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->D(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;ILandroid/os/Bundle;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V
    .locals 12

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "view"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "<anonymous parameter 1>"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->C(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)LL2/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->i:Lo1/b;

    .line 23
    .line 24
    invoke-virtual {p3}, Lo1/b;->a()Lp1/a;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-virtual {p1, p3}, LL2/c;->m(Lp1/a;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->i:Lo1/b;

    .line 33
    .line 34
    invoke-virtual {p3}, Lo1/b;->a()Lp1/a;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-virtual {p3}, Lp1/a;->m()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    invoke-static {p3}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    const/4 v0, 0x1

    .line 47
    xor-int/2addr p3, v0

    .line 48
    const/4 v1, 0x0

    .line 49
    if-eqz p3, :cond_1

    .line 50
    .line 51
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;

    .line 52
    .line 53
    sget v3, Le/l;->su:I

    .line 54
    .line 55
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->i:Lo1/b;

    .line 56
    .line 57
    invoke-virtual {p3}, Lo1/b;->a()Lp1/a;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    invoke-virtual {p3}, Lp1/a;->m()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->i:Lo1/b;

    .line 66
    .line 67
    invoke-virtual {v4}, Lo1/b;->a()Lp1/a;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-virtual {v4}, Lp1/a;->g()Ljava/util/Date;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    if-eqz v6, :cond_0

    .line 76
    .line 77
    sget-object v5, La3/c;->a:La3/c;

    .line 78
    .line 79
    invoke-static {}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->x()LC3/a;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;

    .line 84
    .line 85
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->y(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)LF5/f;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    const/4 v10, 0x4

    .line 90
    const/4 v11, 0x0

    .line 91
    const/4 v9, 0x0

    .line 92
    invoke-static/range {v5 .. v11}, La3/c;->c(La3/c;Ljava/util/Date;LC3/n;LF5/f;La3/b;ILjava/lang/Object;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    :cond_0
    filled-new-array {p3, v1}, [Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    const/4 v6, 0x4

    .line 101
    const/4 v7, 0x0

    .line 102
    const/4 v5, 0x0

    .line 103
    invoke-static/range {v2 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p3

    .line 107
    goto :goto_0

    .line 108
    :cond_1
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;

    .line 109
    .line 110
    sget v2, Le/l;->qu:I

    .line 111
    .line 112
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->i:Lo1/b;

    .line 113
    .line 114
    invoke-virtual {v3}, Lo1/b;->a()Lp1/a;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    invoke-virtual {v3}, Lp1/a;->g()Ljava/util/Date;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    if-eqz v5, :cond_2

    .line 123
    .line 124
    sget-object v4, La3/c;->a:La3/c;

    .line 125
    .line 126
    invoke-static {}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->x()LC3/a;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;

    .line 131
    .line 132
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;->y(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)LF5/f;

    .line 133
    .line 134
    .line 135
    move-result-object v7

    .line 136
    const/4 v9, 0x4

    .line 137
    const/4 v10, 0x0

    .line 138
    const/4 v8, 0x0

    .line 139
    invoke-static/range {v4 .. v10}, La3/c;->c(La3/c;Ljava/util/Date;LC3/n;LF5/f;La3/b;ILjava/lang/Object;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    :cond_2
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    const/4 v5, 0x4

    .line 148
    const/4 v6, 0x0

    .line 149
    const/4 v4, 0x0

    .line 150
    move-object v1, p3

    .line 151
    invoke-static/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p3

    .line 155
    :goto_0
    invoke-virtual {p2, p1, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->t(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->setMiddleTitleSingleLine(Z)V

    .line 159
    .line 160
    .line 161
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->i:Lo1/b;

    .line 162
    .line 163
    invoke-virtual {p1}, Lo1/b;->a()Lp1/a;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-virtual {p1}, Lp1/a;->h()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->setSwitchTalkback(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->i:Lo1/b;

    .line 175
    .line 176
    invoke-virtual {p1}, Lo1/b;->c()Lo1/a;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    invoke-virtual {p1}, Lo1/a;->a()Z

    .line 181
    .line 182
    .line 183
    move-result p1

    .line 184
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->setCheckedQuietly(Z)V

    .line 185
    .line 186
    .line 187
    new-instance p1, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a$a;

    .line 188
    .line 189
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;

    .line 190
    .line 191
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->i:Lo1/b;

    .line 192
    .line 193
    invoke-direct {p1, p3, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a$a;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lo1/b;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V

    .line 197
    .line 198
    .line 199
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;

    .line 200
    .line 201
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->i:Lo1/b;

    .line 202
    .line 203
    new-instance v0, Lh2/r;

    .line 204
    .line 205
    invoke-direct {v0, p1, p3}, Lh2/r;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lo1/b;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 209
    .line 210
    .line 211
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->j:LX4/a;

    .line 212
    .line 213
    invoke-static {p2, p1}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 214
    .line 215
    .line 216
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;->b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
