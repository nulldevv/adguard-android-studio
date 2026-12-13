.class public final Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;
.super Lkotlin/jvm/internal/r;
.source "NetworkSettingsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "Ljava/util/List<",
        "+",
        "Lo2/k;",
        ">;>;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "LC5/b;",
        "",
        "Lo2/k;",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;

.field public final synthetic i:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LC5/b;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "Ljava/util/List<",
            "Lo2/k;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x2

    .line 4
    const-string v3, "rowsHolder"

    .line 5
    .line 6
    invoke-static {p1, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;

    .line 10
    .line 11
    invoke-static {v3}, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;->C(Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;)LN4/Q;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    invoke-virtual {v3}, LN4/Q;->a()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;

    .line 22
    .line 23
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 24
    .line 25
    const-string v5, "$recyclerView"

    .line 26
    .line 27
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b$a;

    .line 31
    .line 32
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;

    .line 33
    .line 34
    invoke-direct {v5, p1, v6}, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b$a;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;)V

    .line 35
    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    invoke-static {v4, p1, v5, v2, p1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {v3, p1}, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;->E(Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;LN4/Q;)V

    .line 43
    .line 44
    .line 45
    sget-object v4, Lh5/a;->a:Lh5/a;

    .line 46
    .line 47
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 48
    .line 49
    new-array v5, v1, [Landroid/view/View;

    .line 50
    .line 51
    aput-object p1, v5, v0

    .line 52
    .line 53
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 54
    .line 55
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 56
    .line 57
    new-array v7, v2, [Landroid/view/View;

    .line 58
    .line 59
    aput-object p1, v7, v0

    .line 60
    .line 61
    aput-object v3, v7, v1

    .line 62
    .line 63
    const/16 v10, 0x1a

    .line 64
    .line 65
    const/4 v11, 0x0

    .line 66
    const/4 v6, 0x0

    .line 67
    const/4 v8, 0x0

    .line 68
    const/4 v9, 0x0

    .line 69
    invoke-static/range {v4 .. v11}, Lh5/a;->r(Lh5/a;[Landroid/view/View;Z[Landroid/view/View;ZLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
