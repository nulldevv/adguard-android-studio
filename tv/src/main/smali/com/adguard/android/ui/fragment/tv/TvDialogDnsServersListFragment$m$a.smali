.class public final Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;
.super Lkotlin/jvm/internal/r;
.source "TvDialogDnsServersListFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m;->a(LL3/k;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/util/List<",
        "LL3/p<",
        "*>;>;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "LL3/p;",
        "Lm6/E;",
        "invoke",
        "(Ljava/util/List;)V",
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
.field public final synthetic e:Ly4/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly4/b<",
            "Lb2/o$c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;


# direct methods
.method public constructor <init>(Ly4/b;Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/b<",
            "Lb2/o$c;",
            ">;",
            "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->e:Ly4/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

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
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->invoke(Ljava/util/List;)V

    sget-object p1, Lm6/E;->a:Lm6/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;)V"
        }
    .end annotation

    const-string v0, "$this$entities"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->e:Ly4/b;

    invoke-virtual {v0}, Ly4/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb2/o$c;

    if-nez v0, :cond_0

    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    const/4 v0, 0x0

    const/4 v1, 0x3

    const/4 v2, 0x0

    invoke-static {p1, v0, v2, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/extension/f;->c(Landroidx/fragment/app/Fragment;ZLB6/a;ILjava/lang/Object;)V

    return-void

    .line 3
    :cond_0
    invoke-virtual {v0}, Lb2/o$c;->c()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    if-eqz v1, :cond_1

    new-instance v1, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$d;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$d;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    :cond_1
    new-instance v1, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$i;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    sget v3, Le/j;->m3:I

    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$i;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;I)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    new-instance v1, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$g;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    sget v3, Le/j;->g3:I

    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$g;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;I)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    invoke-virtual {v0}, Lb2/o$c;->c()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    invoke-static {v1, v0, v2}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->x(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Lb2/o$c;Z)Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h;

    move-result-object v1

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    new-instance v1, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$f;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    sget v3, Le/j;->h3:I

    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$f;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;I)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    invoke-static {v1, v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->r(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Lb2/o$c;)Ljava/util/List;

    move-result-object v1

    invoke-interface {p1, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    new-instance v1, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$f;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    sget v3, Le/j;->j3:I

    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$f;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;I)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    invoke-static {v1, v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->v(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Lb2/o$c;)Ljava/util/List;

    move-result-object v1

    invoke-interface {p1, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 11
    new-instance v1, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$f;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    sget v3, Le/j;->i3:I

    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$f;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;I)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    new-instance v1, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$a;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$a;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$m$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    invoke-static {v1, v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->t(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Lb2/o$c;)Ljava/util/List;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-void
.end method
