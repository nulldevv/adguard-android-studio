.class public final Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;
.super Lkotlin/jvm/internal/r;
.source "AllowListFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LI2/g$b;",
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
        "LI2/g$b;",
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
.field public final synthetic e:Landroid/widget/ImageView;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

.field public final synthetic k:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->l:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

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
.method public final a(LC5/b;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/g$b;",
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
    check-cast v0, LI2/g$b;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->e:Landroid/widget/ImageView;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, LI2/g$b;->b()LX4/a;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {v1, v2}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 27
    .line 28
    invoke-virtual {v0}, LI2/g$b;->b()LX4/a;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    sget v3, Le/e;->h3:I

    .line 33
    .line 34
    sget v4, Le/e;->i3:I

    .line 35
    .line 36
    invoke-static {v1, v2, v3, v4}, LX4/b;->i(Lp5/a;LX4/a;II)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 40
    .line 41
    invoke-virtual {v0}, LI2/g$b;->a()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$b;

    .line 46
    .line 47
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 48
    .line 49
    invoke-direct {v3, v4}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$b;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v2, v3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 53
    .line 54
    .line 55
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 56
    .line 57
    const-string v2, "$switch"

    .line 58
    .line 59
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, LI2/g$b;->b()LX4/a;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {v1, v0}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 70
    .line 71
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->F(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)LN4/Q;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    invoke-virtual {v0}, LN4/Q;->a()V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 82
    .line 83
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 84
    .line 85
    invoke-static {v2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    const/4 v1, 0x0

    .line 89
    new-array v1, v1, [Landroid/view/View;

    .line 90
    .line 91
    const/4 v3, 0x2

    .line 92
    const/4 v4, 0x0

    .line 93
    invoke-static {v2, v1, v4, v3, v4}, LW4/o;->h(Landroid/view/View;[Landroid/view/View;Landroid/view/View;ILjava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    sget-object v1, Le7/E;->a:Le7/E;

    .line 97
    .line 98
    const-string v1, "also(...)"

    .line 99
    .line 100
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->l:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 104
    .line 105
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$c;

    .line 106
    .line 107
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 108
    .line 109
    invoke-direct {v4, v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$c;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)V

    .line 110
    .line 111
    .line 112
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$d;

    .line 113
    .line 114
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 115
    .line 116
    invoke-direct {v5, v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$d;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)V

    .line 117
    .line 118
    .line 119
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$e;

    .line 120
    .line 121
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 122
    .line 123
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->H(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)LI2/g;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-direct {v6, v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$e;-><init>(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$f;

    .line 131
    .line 132
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 133
    .line 134
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->H(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)LI2/g;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-direct {v7, v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$f;-><init>(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$g;

    .line 142
    .line 143
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 144
    .line 145
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->H(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)LI2/g;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-direct {v8, v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$g;-><init>(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$h;

    .line 153
    .line 154
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 155
    .line 156
    invoke-direct {v9, v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$h;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)V

    .line 157
    .line 158
    .line 159
    new-instance v10, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$a;

    .line 160
    .line 161
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 162
    .line 163
    invoke-direct {v10, v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f$a;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)V

    .line 164
    .line 165
    .line 166
    move-object v1, v0

    .line 167
    move-object v11, p1

    .line 168
    invoke-static/range {v1 .. v11}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->J(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function2;Lt7/o;Lkotlin/jvm/functions/Function2;Lt7/o;Lkotlin/jvm/functions/Function2;Lt7/a;Lt7/a;LC5/b;)LN4/Q;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->I(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;LN4/Q;)V

    .line 173
    .line 174
    .line 175
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$f;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
