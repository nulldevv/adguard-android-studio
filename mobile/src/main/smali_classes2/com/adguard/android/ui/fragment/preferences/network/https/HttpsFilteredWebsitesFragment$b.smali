.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;
.super Lkotlin/jvm/internal/r;
.source "HttpsFilteredWebsitesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LS2/c$a;",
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
        "LS2/c$a;",
        "rowsHolder",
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

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->k:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->l:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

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
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LS2/c$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const-string v1, "rowsHolder"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, LS2/c$a;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->e:Landroid/widget/ImageView;

    .line 17
    .line 18
    const-string v3, "$icon"

    .line 19
    .line 20
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, LS2/c$a;->a()LX4/a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v2, v1}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;

    .line 31
    .line 32
    invoke-static {v1, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->G(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;LC5/b;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;

    .line 36
    .line 37
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->D(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;)LA2/b;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {v1}, LA2/b;->c()Z

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;

    .line 47
    .line 48
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->C(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;)LN4/Q;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    if-eqz v1, :cond_2

    .line 53
    .line 54
    invoke-virtual {v1}, LN4/Q;->a()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;

    .line 59
    .line 60
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 61
    .line 62
    const-string v3, "$recyclerView"

    .line 63
    .line 64
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b$a;

    .line 68
    .line 69
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;

    .line 70
    .line 71
    invoke-direct {v3, p1, v4}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b$a;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;)V

    .line 72
    .line 73
    .line 74
    const/4 p1, 0x0

    .line 75
    invoke-static {v2, p1, v3, v0, p1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-static {v1, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->F(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;LN4/Q;)V

    .line 80
    .line 81
    .line 82
    sget-object v2, Lh5/a;->a:Lh5/a;

    .line 83
    .line 84
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->k:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 85
    .line 86
    const-string p1, "$preloader"

    .line 87
    .line 88
    invoke-static {v3, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->l:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 92
    .line 93
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 94
    .line 95
    new-array v4, v0, [Landroid/view/View;

    .line 96
    .line 97
    const/4 v0, 0x0

    .line 98
    aput-object p1, v4, v0

    .line 99
    .line 100
    const/4 p1, 0x1

    .line 101
    aput-object v1, v4, p1

    .line 102
    .line 103
    const/4 v6, 0x4

    .line 104
    const/4 v7, 0x0

    .line 105
    const/4 v5, 0x0

    .line 106
    invoke-static/range {v2 .. v7}, Lh5/a;->q(Lh5/a;Landroid/view/View;[Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
