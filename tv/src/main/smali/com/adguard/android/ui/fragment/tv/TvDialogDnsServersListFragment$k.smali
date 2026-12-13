.class public final Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$k;
.super Lkotlin/jvm/internal/r;
.source "TvDialogDnsServersListFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "Lb2/o$c;",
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
        "Lb2/o$c;",
        "configurationHolder",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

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
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/b<",
            "Lb2/o$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "configurationHolder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->s(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)LL3/o;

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 28
    .line 29
    invoke-static {v3, v1, p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->B(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move-object v1, v2

    .line 35
    :goto_0
    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->A(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;LL3/o;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Ly4/b;->a()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lb2/o$c;

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-virtual {p1}, Lb2/o$c;->d()LL2/b;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    :cond_2
    if-eqz v2, :cond_3

    .line 51
    .line 52
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$k;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->z(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ly4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$k;->a(Ly4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
