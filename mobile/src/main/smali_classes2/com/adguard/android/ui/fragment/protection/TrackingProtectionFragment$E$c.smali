.class public final Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$c;
.super Lkotlin/jvm/internal/r;
.source "TrackingProtectionFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E;->a(LC5/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic i:Landroid/os/Parcelable;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/os/Parcelable;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$c;->e:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$c;->i:Landroid/os/Parcelable;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$c;->j:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$c;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$c;->e:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;->e()V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$c;->i:Landroid/os/Parcelable;

    if-eqz v0, :cond_1

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$c;->j:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;->K(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)Landroidx/recyclerview/widget/RecyclerView;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$c;->i:Landroid/os/Parcelable;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$c;->j:Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;

    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/navigation/NavController;->getCurrentBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    move-result-object v0

    if-eqz v0, :cond_1

    const-string v1, "is_collapsing_view_collapsed"

    invoke-virtual {v0, v1}, Landroidx/lifecycle/SavedStateHandle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$E$c;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->setExpanded(ZZ)V

    :cond_1
    return-void
.end method
