.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b;
.super Lkotlin/jvm/internal/r;
.source "HttpsFilteringFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LS2/d$a;",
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
        "LS2/d$a;",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

.field public final synthetic l:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b;->l:Landroidx/recyclerview/widget/RecyclerView;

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
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LS2/d$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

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
    check-cast v0, LS2/d$a;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;->D(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;)Landroid/widget/ImageView;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, LS2/d$a;->a()LX4/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v1, v0}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;->C(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;)LN4/Q;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    invoke-virtual {v0}, LN4/Q;->a()V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b;->i:Landroid/view/View;

    .line 45
    .line 46
    sget v2, Le/f;->U7:I

    .line 47
    .line 48
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b$a;

    .line 49
    .line 50
    invoke-direct {v4, p1, v0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b$a;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;)V

    .line 51
    .line 52
    .line 53
    const/4 v5, 0x4

    .line 54
    const/4 v6, 0x0

    .line 55
    const/4 v3, 0x0

    .line 56
    invoke-static/range {v1 .. v6}, LN4/K;->c(Landroid/view/View;ILN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;->F(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment;LN4/Q;)V

    .line 61
    .line 62
    .line 63
    sget-object v1, Lh5/a;->a:Lh5/a;

    .line 64
    .line 65
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 66
    .line 67
    const-string p1, "$preloader"

    .line 68
    .line 69
    invoke-static {v2, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 73
    .line 74
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b;->l:Landroidx/recyclerview/widget/RecyclerView;

    .line 75
    .line 76
    const/4 v3, 0x2

    .line 77
    new-array v3, v3, [Landroid/view/View;

    .line 78
    .line 79
    const/4 v4, 0x0

    .line 80
    aput-object p1, v3, v4

    .line 81
    .line 82
    const/4 p1, 0x1

    .line 83
    aput-object v0, v3, p1

    .line 84
    .line 85
    const/4 v4, 0x0

    .line 86
    invoke-static/range {v1 .. v6}, Lh5/a;->q(Lh5/a;Landroid/view/View;[Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteringFragment$b;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
