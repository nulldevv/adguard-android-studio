.class public final Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d;
.super Lkotlin/jvm/internal/r;
.source "TvAppsManagementFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ly4/b<",
        "Lb2/e$d;",
        ">;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Ly4/b;",
        "Lb2/e$d;",
        "it",
        "Lm6/E;",
        "a",
        "(Ly4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d;->e:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d;->i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d;->j:Landroidx/recyclerview/widget/RecyclerView;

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
.method public final a(Ly4/b;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/b<",
            "Lb2/e$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d;->e:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->o(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)LL3/o;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, LL3/o;->a()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    sget-object v0, Ld4/a;->a:Ld4/a;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d;->i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 21
    .line 22
    const-string v2, "$progress"

    .line 23
    .line 24
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 28
    .line 29
    const-string v3, "$recyclerView"

    .line 30
    .line 31
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance v4, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d$a;

    .line 35
    .line 36
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d;->i:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 37
    .line 38
    invoke-direct {v4, v5}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1, v2, v4}, Ld4/a;->m(Landroid/view/View;Landroid/view/View;LB6/a;)Landroid/animation/Animator;

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d;->e:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 47
    .line 48
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->s(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->r(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;LL3/o;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ly4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d;->a(Ly4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
