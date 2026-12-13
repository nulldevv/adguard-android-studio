.class public final Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;
.super Lkotlin/jvm/internal/r;
.source "ProxyFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LS2/g$a;",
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
        "LS2/g$a;",
        "holder",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;

.field public final synthetic i:Landroid/widget/ImageView;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;Landroid/widget/ImageView;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->i:Landroid/widget/ImageView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->k:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->l:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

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
            "LS2/g$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x2

    .line 4
    const-string v3, "holder"

    .line 5
    .line 6
    invoke-static {p1, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    check-cast v3, LS2/g$a;

    .line 14
    .line 15
    if-nez v3, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;

    .line 19
    .line 20
    invoke-static {v4, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->H(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;LC5/b;)V

    .line 21
    .line 22
    .line 23
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;

    .line 24
    .line 25
    invoke-static {v4}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->E(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;)LA2/b;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    if-eqz v4, :cond_1

    .line 30
    .line 31
    invoke-virtual {v4}, LA2/b;->c()Z

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->i:Landroid/widget/ImageView;

    .line 35
    .line 36
    invoke-virtual {v3}, LS2/g$a;->a()LX4/a;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-static {v4, v5}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 41
    .line 42
    .line 43
    sget-object v4, Lo2/f0;->a:Lo2/f0;

    .line 44
    .line 45
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;

    .line 46
    .line 47
    invoke-static {v5}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->C(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;)Lo2/u;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {v3}, LS2/g$a;->c()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    invoke-virtual {v4, v5, v3}, Lo2/f0;->o(Lo2/z0;Z)V

    .line 56
    .line 57
    .line 58
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;

    .line 59
    .line 60
    invoke-static {v3}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->D(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;)LN4/Q;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    if-eqz v3, :cond_2

    .line 65
    .line 66
    invoke-virtual {v3}, LN4/Q;->a()V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_2
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;

    .line 71
    .line 72
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 73
    .line 74
    const-string v5, "$recyclerView"

    .line 75
    .line 76
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b$a;

    .line 80
    .line 81
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;

    .line 82
    .line 83
    invoke-direct {v5, p1, v6}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b$a;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;)V

    .line 84
    .line 85
    .line 86
    const/4 p1, 0x0

    .line 87
    invoke-static {v4, p1, v5, v2, p1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-static {v3, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->G(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;LN4/Q;)V

    .line 92
    .line 93
    .line 94
    sget-object v4, Lh5/a;->a:Lh5/a;

    .line 95
    .line 96
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->k:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 97
    .line 98
    new-array v5, v1, [Landroid/view/View;

    .line 99
    .line 100
    aput-object p1, v5, v0

    .line 101
    .line 102
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->l:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 103
    .line 104
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 105
    .line 106
    new-array v7, v2, [Landroid/view/View;

    .line 107
    .line 108
    aput-object p1, v7, v0

    .line 109
    .line 110
    aput-object v3, v7, v1

    .line 111
    .line 112
    const/16 v10, 0x1a

    .line 113
    .line 114
    const/4 v11, 0x0

    .line 115
    const/4 v6, 0x0

    .line 116
    const/4 v8, 0x0

    .line 117
    const/4 v9, 0x0

    .line 118
    invoke-static/range {v4 .. v11}, Lh5/a;->r(Lh5/a;[Landroid/view/View;Z[Landroid/view/View;ZLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 119
    .line 120
    .line 121
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
