.class public final Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;
.super Lkotlin/jvm/internal/r;
.source "ConfigureUpdatesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LI2/q$b;",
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
        "LI2/q$b;",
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
.field public final synthetic e:Landroid/widget/ImageView;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;

.field public final synthetic j:Landroid/view/View;

.field public final synthetic k:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic l:Landroid/view/View;

.field public final synthetic m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->i:Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->j:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->l:Landroid/view/View;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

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
.method public final a(LC5/b;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/q$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const-string v1, "holder"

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
    check-cast v1, LI2/q$b;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->e:Landroid/widget/ImageView;

    .line 17
    .line 18
    const-string v3, "$icon"

    .line 19
    .line 20
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, LI2/q$b;->a()LX4/a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v2, v1}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->i:Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->j:Landroid/view/View;

    .line 33
    .line 34
    invoke-static {v1, v2, p1}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->I(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;Landroid/view/View;LC5/b;)V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->i:Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;

    .line 38
    .line 39
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->C(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;)LN4/Q;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {v1}, LN4/Q;->a()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->i:Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;

    .line 50
    .line 51
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 52
    .line 53
    const-string v3, "$recyclerView"

    .line 54
    .line 55
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b$a;

    .line 59
    .line 60
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->i:Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;

    .line 61
    .line 62
    invoke-direct {v3, p1, v4}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b$a;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;)V

    .line 63
    .line 64
    .line 65
    const/4 p1, 0x0

    .line 66
    invoke-static {v2, p1, v3, v0, p1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-static {v1, p1}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->H(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;LN4/Q;)V

    .line 71
    .line 72
    .line 73
    sget-object v2, Lh5/a;->a:Lh5/a;

    .line 74
    .line 75
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->l:Landroid/view/View;

    .line 76
    .line 77
    const-string p1, "$preloader"

    .line 78
    .line 79
    invoke-static {v3, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 83
    .line 84
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->k:Landroidx/recyclerview/widget/RecyclerView;

    .line 85
    .line 86
    new-array v4, v0, [Landroid/view/View;

    .line 87
    .line 88
    const/4 v0, 0x0

    .line 89
    aput-object p1, v4, v0

    .line 90
    .line 91
    const/4 p1, 0x1

    .line 92
    aput-object v1, v4, p1

    .line 93
    .line 94
    const/4 v6, 0x4

    .line 95
    const/4 v7, 0x0

    .line 96
    const/4 v5, 0x0

    .line 97
    invoke-static/range {v2 .. v7}, Lh5/a;->q(Lh5/a;Landroid/view/View;[Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
