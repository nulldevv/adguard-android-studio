.class public final Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;
.super Lkotlin/jvm/internal/r;
.source "TrackingProtectionFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LI2/b0$a;",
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
        "LI2/b0$a;",
        "configuration",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

.field public final synthetic k:Landroid/widget/ImageView;

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

.field public final synthetic n:Landroid/os/Parcelable;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/os/Parcelable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->e:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->k:Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->n:Landroid/os/Parcelable;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(LC5/b;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/b0$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "configuration"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->e:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->i:Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const-string v3, "getContext(...)"

    .line 16
    .line 17
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v1, v2, p1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->R(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/content/Context;LC5/b;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, LI2/b0$a;

    .line 28
    .line 29
    if-eqz v1, :cond_5

    .line 30
    .line 31
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->e:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

    .line 32
    .line 33
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 34
    .line 35
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->k:Landroid/widget/ImageView;

    .line 36
    .line 37
    invoke-virtual {v1}, LI2/b0$a;->l()Z

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    if-eqz v6, :cond_2

    .line 42
    .line 43
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->L(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)LA2/b;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    if-eqz v6, :cond_0

    .line 48
    .line 49
    invoke-virtual {v6}, LA2/b;->b()V

    .line 50
    .line 51
    .line 52
    :cond_0
    if-eqz v4, :cond_1

    .line 53
    .line 54
    invoke-virtual {v1}, LI2/b0$a;->z()Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$a;

    .line 59
    .line 60
    invoke-direct {v7, v2, v5}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$a;-><init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/widget/ImageView;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v4, v6, v7}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    if-eqz v5, :cond_5

    .line 67
    .line 68
    invoke-virtual {v1}, LI2/b0$a;->z()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    invoke-static {v2, v5, v1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->P(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/widget/ImageView;Z)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->L(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)LA2/b;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    if-eqz v1, :cond_3

    .line 81
    .line 82
    invoke-virtual {v1}, LA2/b;->c()Z

    .line 83
    .line 84
    .line 85
    :cond_3
    if-eqz v4, :cond_4

    .line 86
    .line 87
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$b;

    .line 88
    .line 89
    invoke-direct {v1, v4, v2}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$b;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4, v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 93
    .line 94
    .line 95
    :cond_4
    if-eqz v5, :cond_5

    .line 96
    .line 97
    invoke-static {v2, v5, v0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->P(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/widget/ImageView;Z)V

    .line 98
    .line 99
    .line 100
    :cond_5
    :goto_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->e:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

    .line 101
    .line 102
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->F(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)LN4/Q;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    if-eqz v1, :cond_6

    .line 107
    .line 108
    invoke-virtual {v1}, LN4/Q;->a()V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_6
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->e:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

    .line 113
    .line 114
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->K(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    if-eqz v1, :cond_7

    .line 119
    .line 120
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->e:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

    .line 121
    .line 122
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 123
    .line 124
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 125
    .line 126
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->i:Landroid/view/View;

    .line 127
    .line 128
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->n:Landroid/os/Parcelable;

    .line 129
    .line 130
    invoke-static {v2, v1, p1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->Q(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-static {v2, p1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->O(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;LN4/Q;)V

    .line 135
    .line 136
    .line 137
    sget-object p1, Lh5/a;->a:Lh5/a;

    .line 138
    .line 139
    invoke-static {v4}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    const/4 v8, 0x2

    .line 143
    new-array v8, v8, [Landroid/view/View;

    .line 144
    .line 145
    aput-object v1, v8, v0

    .line 146
    .line 147
    const/4 v0, 0x1

    .line 148
    aput-object v5, v8, v0

    .line 149
    .line 150
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$c;

    .line 151
    .line 152
    invoke-direct {v0, v4, v7, v2, v5}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$c;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/os/Parcelable;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1, v4, v8, v0}, Lh5/a;->n(Landroid/view/View;[Landroid/view/View;Lt7/a;)Landroid/animation/Animator;

    .line 156
    .line 157
    .line 158
    new-instance p1, LN4/N;

    .line 159
    .line 160
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-static {v0, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    sget v2, Le/b;->z:I

    .line 168
    .line 169
    invoke-static {v0, v2}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    sget v3, Le/b;->A:I

    .line 181
    .line 182
    invoke-static {v2, v3}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$d;

    .line 187
    .line 188
    invoke-direct {v3, v5}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$d;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 189
    .line 190
    .line 191
    invoke-direct {p1, v1, v0, v2, v3}, LN4/N;-><init>(Landroidx/recyclerview/widget/RecyclerView;IILt7/a;)V

    .line 192
    .line 193
    .line 194
    :cond_7
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
