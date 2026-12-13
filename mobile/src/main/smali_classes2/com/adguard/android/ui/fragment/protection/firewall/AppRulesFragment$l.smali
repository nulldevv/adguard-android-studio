.class public final Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$l;
.super Lkotlin/jvm/internal/r;
.source "AppRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC5/a<",
        "LI2/B$f;",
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
        "LC5/a;",
        "LI2/B$f;",
        "configuration",
        "Le7/E;",
        "a",
        "(LC5/a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

.field public final synthetic i:Landroid/widget/ImageView;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$l;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$l;->i:Landroid/widget/ImageView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$l;->j:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LC5/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/a<",
            "LI2/B$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$l;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->O(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LC5/a;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$l;->i:Landroid/widget/ImageView;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget v1, Le/e;->d0:I

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, LC5/a;->a()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, LI2/B$f;

    .line 25
    .line 26
    invoke-virtual {v1}, LI2/B$f;->e()LX4/a;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v0, v1}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$l;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->C(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)LN4/Q;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, LN4/Q;->a()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$l;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 46
    .line 47
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->N(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LC5/a;)LN4/Q;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->L(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LN4/Q;)V

    .line 52
    .line 53
    .line 54
    sget-object v1, Lh5/a;->a:Lh5/a;

    .line 55
    .line 56
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$l;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->E(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const/4 v0, 0x0

    .line 63
    if-nez p1, :cond_2

    .line 64
    .line 65
    const-string p1, "preloader"

    .line 66
    .line 67
    invoke-static {p1}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    move-object v2, v0

    .line 71
    goto :goto_0

    .line 72
    :cond_2
    move-object v2, p1

    .line 73
    :goto_0
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$l;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 74
    .line 75
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->F(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-nez p1, :cond_3

    .line 80
    .line 81
    const-string p1, "recyclerView"

    .line 82
    .line 83
    invoke-static {p1}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    move-object v0, p1

    .line 88
    :goto_1
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$l;->j:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 89
    .line 90
    const/4 v3, 0x2

    .line 91
    new-array v3, v3, [Landroid/view/View;

    .line 92
    .line 93
    const/4 v4, 0x0

    .line 94
    aput-object v0, v3, v4

    .line 95
    .line 96
    const/4 v0, 0x1

    .line 97
    aput-object p1, v3, v0

    .line 98
    .line 99
    const/4 v5, 0x4

    .line 100
    const/4 v6, 0x0

    .line 101
    const/4 v4, 0x0

    .line 102
    invoke-static/range {v1 .. v6}, Lh5/a;->q(Lh5/a;Landroid/view/View;[Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$l;->a(LC5/a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
