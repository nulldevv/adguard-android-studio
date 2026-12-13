.class public final Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;
.super Lkotlin/jvm/internal/r;
.source "AnnoyancesBlockingFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LI2/h$a;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "LC5/b;",
        "LI2/h$a;",
        "kotlin.jvm.PlatformType",
        "it",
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

.field public final synthetic i:Landroid/widget/TextView;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

.field public final synthetic k:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic m:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic n:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Landroid/widget/TextView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->i:Landroid/widget/TextView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->k:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->m:Landroidx/recyclerview/widget/RecyclerView;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->n:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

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
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/h$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    check-cast v2, LI2/h$a;

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->e:Landroid/widget/ImageView;

    .line 13
    .line 14
    if-eqz v3, :cond_1

    .line 15
    .line 16
    sget v4, Le/e;->b0:I

    .line 17
    .line 18
    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2}, LI2/h$a;->h()LX4/a;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-static {v3, v4}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->i:Landroid/widget/TextView;

    .line 29
    .line 30
    if-eqz v3, :cond_4

    .line 31
    .line 32
    invoke-virtual {v2}, LI2/h$a;->a()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_3

    .line 37
    .line 38
    invoke-virtual {v2}, LI2/h$a;->j()Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-static {v3}, LW4/r;->c(Landroid/view/View;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    :goto_0
    const/4 v4, 0x0

    .line 50
    invoke-static {v3, v0, v1, v4}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_4
    :goto_1
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 54
    .line 55
    if-eqz v3, :cond_5

    .line 56
    .line 57
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->k:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    .line 58
    .line 59
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->i:Landroid/widget/TextView;

    .line 60
    .line 61
    invoke-virtual {v2}, LI2/h$a;->h()LX4/a;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    invoke-static {v3, v6}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2}, LI2/h$a;->a()Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d$a;

    .line 73
    .line 74
    invoke-direct {v7, v4, v5, v2}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d$a;-><init>(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;Landroid/widget/TextView;LI2/h$a;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, v6, v7}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 78
    .line 79
    .line 80
    :cond_5
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->k:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    .line 81
    .line 82
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;->D(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;)LN4/Q;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    if-eqz v2, :cond_6

    .line 87
    .line 88
    invoke-virtual {v2}, LN4/Q;->a()V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_6
    sget-object v3, Lh5/a;->a:Lh5/a;

    .line 93
    .line 94
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 95
    .line 96
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;->e()V

    .line 97
    .line 98
    .line 99
    sget-object v4, Le7/E;->a:Le7/E;

    .line 100
    .line 101
    new-array v4, v1, [Landroid/view/View;

    .line 102
    .line 103
    aput-object v2, v4, v0

    .line 104
    .line 105
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->m:Landroidx/recyclerview/widget/RecyclerView;

    .line 106
    .line 107
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->n:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 108
    .line 109
    const/4 v6, 0x2

    .line 110
    new-array v6, v6, [Landroid/view/View;

    .line 111
    .line 112
    aput-object v2, v6, v0

    .line 113
    .line 114
    aput-object v5, v6, v1

    .line 115
    .line 116
    const/16 v9, 0x1a

    .line 117
    .line 118
    const/4 v10, 0x0

    .line 119
    const/4 v5, 0x0

    .line 120
    const/4 v7, 0x0

    .line 121
    const/4 v8, 0x0

    .line 122
    invoke-static/range {v3 .. v10}, Lh5/a;->r(Lh5/a;[Landroid/view/View;Z[Landroid/view/View;ZLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->k:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    .line 126
    .line 127
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->m:Landroidx/recyclerview/widget/RecyclerView;

    .line 128
    .line 129
    const-string v2, "$recyclerView"

    .line 130
    .line 131
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;->H(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;->G(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;LN4/Q;)V

    .line 142
    .line 143
    .line 144
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$d;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
