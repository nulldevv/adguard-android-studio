.class public final Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$b;
.super Lkotlin/jvm/internal/r;
.source "TvDialogAllowlistRemoveItemFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "Lb2/k$a;",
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
        "Lb2/k$a;",
        "holder",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;

.field public final synthetic i:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$b;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Ly4/b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/b<",
            "Lb2/k$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ly4/b;->a()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lb2/k$a;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {v0}, Lb2/k$a;->a()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;->s(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;->t(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;)LL3/o;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    invoke-virtual {v0}, LL3/o;->a()V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$b;->e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$b;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 45
    .line 46
    const-string v2, "$recyclerView"

    .line 47
    .line 48
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;->w(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;->v(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;LL3/o;)V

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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$b;->a(Ly4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
