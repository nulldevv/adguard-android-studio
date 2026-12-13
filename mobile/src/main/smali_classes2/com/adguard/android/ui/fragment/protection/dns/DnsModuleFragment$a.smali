.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;
.super Lkotlin/jvm/internal/r;
.source "DnsModuleFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;->M(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC5/b<",
        "LL2/d$b;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LC5/b;",
        "LL2/d$b;",
        "configurationHolder",
        "Le7/E;",
        "a",
        "(LC5/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;

.field public final synthetic i:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->i:Landroid/view/View;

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


# virtual methods
.method public final a(LC5/b;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LL2/d$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "configurationHolder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, LL2/d$b;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;->C(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;)Landroid/widget/ImageView;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, LL2/d$b;->a()LX4/a;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-static {v1, v2}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->i:Landroid/view/View;

    .line 33
    .line 34
    invoke-static {v1, v2, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;->H(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;Landroid/view/View;LC5/b;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;

    .line 38
    .line 39
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;->D(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;)LA2/b;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    invoke-virtual {p1}, LA2/b;->c()Z

    .line 46
    .line 47
    .line 48
    :cond_2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->i:Landroid/view/View;

    .line 49
    .line 50
    sget v1, Le/f;->A6:I

    .line 51
    .line 52
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;

    .line 57
    .line 58
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 59
    .line 60
    invoke-virtual {v0}, LL2/d$b;->c()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a$a;

    .line 65
    .line 66
    invoke-direct {v3, v1, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a$a;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;LL2/d$b;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v2, v3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 70
    .line 71
    .line 72
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0}, LL2/d$b;->a()LX4/a;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-static {p1, v1}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 80
    .line 81
    .line 82
    sget v1, Le/e;->a1:I

    .line 83
    .line 84
    const/4 v2, 0x2

    .line 85
    const/4 v3, 0x0

    .line 86
    const/4 v4, 0x0

    .line 87
    invoke-static {p1, v1, v4, v2, v3}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, LL2/d$b;->a()LX4/a;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {p1, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setStartIconTintByColorStrategy(LX4/a;)V

    .line 95
    .line 96
    .line 97
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;

    .line 98
    .line 99
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->i:Landroid/view/View;

    .line 100
    .line 101
    sget v4, Le/f;->d3:I

    .line 102
    .line 103
    sget v5, Le/f;->l:I

    .line 104
    .line 105
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a$b;

    .line 106
    .line 107
    invoke-direct {v7, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a$b;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;)V

    .line 108
    .line 109
    .line 110
    const/4 v8, 0x4

    .line 111
    const/4 v9, 0x0

    .line 112
    const/4 v6, 0x0

    .line 113
    invoke-static/range {v2 .. v9}, LZ4/k;->m(LZ4/k;Landroid/view/View;IILt7/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;

    .line 118
    .line 119
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 120
    .line 121
    invoke-virtual {v0}, LL2/d$b;->b()Z

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a$c;

    .line 126
    .line 127
    invoke-direct {v3, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a$c;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, v2, v3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->u(ZLkotlin/jvm/functions/Function1;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0}, LL2/d$b;->a()LX4/a;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-static {p1, v1}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 138
    .line 139
    .line 140
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;

    .line 141
    .line 142
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->i:Landroid/view/View;

    .line 143
    .line 144
    sget v4, Le/f;->E8:I

    .line 145
    .line 146
    sget v5, Le/f;->m:I

    .line 147
    .line 148
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a$d;

    .line 149
    .line 150
    invoke-direct {v7, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a$d;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;)V

    .line 151
    .line 152
    .line 153
    invoke-static/range {v2 .. v9}, LZ4/k;->m(LZ4/k;Landroid/view/View;IILt7/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/view/View;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;

    .line 158
    .line 159
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 160
    .line 161
    invoke-virtual {v0}, LL2/d$b;->h()LL2/d$c;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-static {v1, p1, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;->G(Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LL2/d$c;)V

    .line 166
    .line 167
    .line 168
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->i:Landroid/view/View;

    .line 169
    .line 170
    sget v0, Le/f;->x7:I

    .line 171
    .line 172
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 177
    .line 178
    sget-object v0, Lh5/a;->a:Lh5/a;

    .line 179
    .line 180
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->i:Landroid/view/View;

    .line 184
    .line 185
    sget v2, Le/f;->K8:I

    .line 186
    .line 187
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    filled-new-array {v1}, [Landroid/view/View;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a$e;

    .line 196
    .line 197
    invoke-direct {v2, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a$e;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0, p1, v1, v2}, Lh5/a;->n(Landroid/view/View;[Landroid/view/View;Lt7/a;)Landroid/animation/Animator;

    .line 201
    .line 202
    .line 203
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment$a;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
