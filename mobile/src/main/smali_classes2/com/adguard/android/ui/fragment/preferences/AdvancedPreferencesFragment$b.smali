.class public final Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b;
.super Lkotlin/jvm/internal/r;
.source "AdvancedPreferencesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment;

.field public final synthetic i:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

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
    .locals 8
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
    const/4 v0, 0x2

    .line 2
    const-string v1, "rowsHolder"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment;->C(Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment;)LN4/Q;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, LN4/Q;->a()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    .line 23
    const-string v3, "$recyclerView"

    .line 24
    .line 25
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b$a;

    .line 29
    .line 30
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b;->e:Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment;

    .line 31
    .line 32
    invoke-direct {v3, p1, v4}, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b$a;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment;)V

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x0

    .line 36
    invoke-static {v2, p1, v3, v0, p1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {v1, p1}, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment;->E(Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment;LN4/Q;)V

    .line 41
    .line 42
    .line 43
    sget-object v2, Lh5/a;->a:Lh5/a;

    .line 44
    .line 45
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 46
    .line 47
    const-string p1, "$preloader"

    .line 48
    .line 49
    invoke-static {v3, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 53
    .line 54
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 55
    .line 56
    new-array v4, v0, [Landroid/view/View;

    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    aput-object p1, v4, v0

    .line 60
    .line 61
    const/4 p1, 0x1

    .line 62
    aput-object v1, v4, p1

    .line 63
    .line 64
    const/4 v6, 0x4

    .line 65
    const/4 v7, 0x0

    .line 66
    const/4 v5, 0x0

    .line 67
    invoke-static/range {v2 .. v7}, Lh5/a;->q(Lh5/a;Landroid/view/View;[Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AdvancedPreferencesFragment$b;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
