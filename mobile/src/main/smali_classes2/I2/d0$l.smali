.class public final LI2/d0$l;
.super Lkotlin/jvm/internal/r;
.source "UpdatesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/d0;->L()V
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
.field public final synthetic e:LI2/d0;


# direct methods
.method public constructor <init>(LI2/d0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/d0$l;->e:LI2/d0;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/d0$l;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI2/d0$l;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->s()Ly/c;

    move-result-object v0

    invoke-interface {v0}, Ly/c;->d2()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, LI2/d0$l;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->s()Ly/c;

    move-result-object v0

    invoke-interface {v0}, Ly/c;->i3()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, LI2/d0$l;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->s()Ly/c;

    move-result-object v0

    invoke-interface {v0}, Ly/c;->V5()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lo1/b;

    invoke-virtual {v2}, Lo1/b;->c()Lo1/a;

    move-result-object v2

    invoke-virtual {v2}, Lo1/a;->a()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_2

    goto :goto_1

    .line 3
    :cond_2
    iget-object v0, p0, LI2/d0$l;->e:LI2/d0;

    sget-object v1, LI2/d0$i;->DnsFilters:LI2/d0$i;

    invoke-static {v0, v1}, LI2/d0;->k(LI2/d0;LI2/d0$i;)V

    .line 4
    iget-object v0, p0, LI2/d0$l;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->t()Lg5/l;

    move-result-object v0

    sget-object v1, LI2/d0$d$c;->a:LI2/d0$d$c;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 5
    iget-object v0, p0, LI2/d0$l;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->D()Lk1/d;

    move-result-object v0

    new-instance v1, LI2/d0$l$a;

    iget-object v2, p0, LI2/d0$l;->e:LI2/d0;

    invoke-direct {v1, v2}, LI2/d0$l$a;-><init>(LI2/d0;)V

    const-string v2, "dns-filters-forced-with-locales"

    invoke-virtual {v0, v2, v1}, LM3/c;->c(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    return-void

    .line 6
    :cond_3
    :goto_1
    iget-object v0, p0, LI2/d0$l;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->t()Lg5/l;

    move-result-object v0

    sget-object v1, LI2/d0$d$a;->a:LI2/d0$d$a;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
