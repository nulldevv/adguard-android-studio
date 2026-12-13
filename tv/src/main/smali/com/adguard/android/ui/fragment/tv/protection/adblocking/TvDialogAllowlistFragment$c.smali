.class public final Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment$c;
.super Lkotlin/jvm/internal/r;
.source "TvDialogAllowlistFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "Lb2/l$b;",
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
        "Lb2/l$b;",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Ly4/b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/b<",
            "Lb2/l$b;",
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
    check-cast v0, Lb2/l$b;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;

    .line 16
    .line 17
    invoke-static {v1, v0}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;->x(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;Lb2/l$b;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;->s(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;)LL3/o;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, LL3/o;->a()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;

    .line 33
    .line 34
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;->t(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;

    .line 41
    .line 42
    invoke-static {v1, v0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;->w(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {v1, p1}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;->v(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;LL3/o;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ly4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment$c;->a(Ly4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
