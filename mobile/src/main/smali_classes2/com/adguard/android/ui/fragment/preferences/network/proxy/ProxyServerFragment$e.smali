.class public final Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;
.super Lkotlin/jvm/internal/r;
.source "ProxyServerFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LI2/V$a;",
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
        "LI2/V$a;",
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

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->i:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->k:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->l:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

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
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/V$a;",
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
    check-cast v0, LI2/V$a;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->e:Landroid/widget/ImageView;

    .line 16
    .line 17
    const-string v2, "$icon"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, LI2/V$a;->a()LX4/a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v1, v0}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->i:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;

    .line 30
    .line 31
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->J(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LC5/b;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->i:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->C(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)LN4/Q;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-virtual {v0}, LN4/Q;->a()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->i:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;

    .line 47
    .line 48
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 49
    .line 50
    const-string v2, "$recyclerView"

    .line 51
    .line 52
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->I(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;->H(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LN4/Q;)V

    .line 60
    .line 61
    .line 62
    sget-object p1, Lh5/a;->a:Lh5/a;

    .line 63
    .line 64
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->k:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 65
    .line 66
    const-string v1, "$progress"

    .line 67
    .line 68
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 72
    .line 73
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->l:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 74
    .line 75
    const/4 v3, 0x2

    .line 76
    new-array v3, v3, [Landroid/view/View;

    .line 77
    .line 78
    const/4 v4, 0x0

    .line 79
    aput-object v1, v3, v4

    .line 80
    .line 81
    const/4 v1, 0x1

    .line 82
    aput-object v2, v3, v1

    .line 83
    .line 84
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e$a;

    .line 85
    .line 86
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->k:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 87
    .line 88
    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v0, v3, v1}, Lh5/a;->n(Landroid/view/View;[Landroid/view/View;Lt7/a;)Landroid/animation/Animator;

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$e;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
