.class public final Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;
.super Lkotlin/jvm/internal/r;
.source "ExtensionsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LI2/w$b;",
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
        "LI2/w$b;",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Landroid/widget/ImageView;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

.field public final synthetic l:Landroid/widget/ImageView;

.field public final synthetic m:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic n:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic o:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/view/View;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Landroid/widget/ImageView;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->j:Landroid/widget/ImageView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->l:Landroid/widget/ImageView;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->m:Landroidx/recyclerview/widget/RecyclerView;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->n:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 14
    .line 15
    iput-object p8, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->o:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a(LC5/b;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/w$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "configurationHolder"

    .line 4
    .line 5
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 9
    .line 10
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->i:Landroid/view/View;

    .line 11
    .line 12
    invoke-static {v2, v3, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->V(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/view/View;LC5/b;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, LI2/w$b;

    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->j:Landroid/widget/ImageView;

    .line 25
    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 29
    .line 30
    invoke-virtual {v2}, LI2/w$b;->a()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-static {v4, v3, v5}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->T(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/view/View;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    invoke-virtual {v2}, LI2/w$b;->e()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 44
    .line 45
    if-eqz v3, :cond_3

    .line 46
    .line 47
    invoke-virtual {v2}, LI2/w$b;->d()Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l$a;

    .line 52
    .line 53
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 54
    .line 55
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->l:Landroid/widget/ImageView;

    .line 56
    .line 57
    invoke-direct {v5, v6, v7}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/widget/ImageView;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v4, v5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l$d;

    .line 65
    .line 66
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 67
    .line 68
    invoke-direct {v3, v4}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V

    .line 69
    .line 70
    .line 71
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 72
    .line 73
    if-eqz v4, :cond_3

    .line 74
    .line 75
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l$b;

    .line 76
    .line 77
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->l:Landroid/widget/ImageView;

    .line 78
    .line 79
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 80
    .line 81
    invoke-direct {v5, v3, v6, v7}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l$b;-><init>(Lt7/a;Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v4, v1, v5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 85
    .line 86
    .line 87
    :cond_3
    :goto_0
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->l:Landroid/widget/ImageView;

    .line 88
    .line 89
    if-eqz v3, :cond_5

    .line 90
    .line 91
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 92
    .line 93
    invoke-virtual {v2}, LI2/w$b;->d()Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-eqz v5, :cond_4

    .line 98
    .line 99
    invoke-virtual {v2}, LI2/w$b;->e()Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_4

    .line 104
    .line 105
    move v2, v0

    .line 106
    goto :goto_1

    .line 107
    :cond_4
    move v2, v1

    .line 108
    :goto_1
    invoke-static {v4, v3, v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->S(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroid/widget/ImageView;Z)V

    .line 109
    .line 110
    .line 111
    :cond_5
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 112
    .line 113
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->E(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)LN4/Q;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    if-eqz v2, :cond_6

    .line 118
    .line 119
    invoke-virtual {v2}, LN4/Q;->a()V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_6
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 124
    .line 125
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->m:Landroidx/recyclerview/widget/RecyclerView;

    .line 126
    .line 127
    const-string v4, "$recyclerView"

    .line 128
    .line 129
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-static {v2, v3, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->U(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-static {v2, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->R(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;LN4/Q;)V

    .line 137
    .line 138
    .line 139
    sget-object p1, Lh5/a;->a:Lh5/a;

    .line 140
    .line 141
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->n:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 142
    .line 143
    const-string v3, "$progress"

    .line 144
    .line 145
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->m:Landroidx/recyclerview/widget/RecyclerView;

    .line 149
    .line 150
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->o:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 151
    .line 152
    const/4 v5, 0x2

    .line 153
    new-array v5, v5, [Landroid/view/View;

    .line 154
    .line 155
    aput-object v3, v5, v1

    .line 156
    .line 157
    aput-object v4, v5, v0

    .line 158
    .line 159
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l$c;

    .line 160
    .line 161
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->n:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 162
    .line 163
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l$c;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1, v2, v5, v0}, Lh5/a;->n(Landroid/view/View;[Landroid/view/View;Lt7/a;)Landroid/animation/Animator;

    .line 167
    .line 168
    .line 169
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$l;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
