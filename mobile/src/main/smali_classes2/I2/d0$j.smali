.class public final LI2/d0$j;
.super Lkotlin/jvm/internal/r;
.source "UpdatesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/d0;->H()V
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
    iput-object p1, p0, LI2/d0$j;->e:LI2/d0;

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
    invoke-virtual {p0}, LI2/d0$j;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, LI2/d0$j;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->m()Lo/a;

    move-result-object v0

    invoke-interface {v0}, Lo/a;->a()Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, LI2/d0$j;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->m()Lo/a;

    move-result-object v0

    invoke-interface {v0}, Lo/a;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    .line 3
    :goto_0
    iget-object v3, p0, LI2/d0$j;->e:LI2/d0;

    invoke-virtual {v3}, LI2/d0;->A()Ljava/util/Set;

    move-result-object v3

    const-string v4, "snack about updating filters"

    invoke-interface {v3, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    xor-int/2addr v3, v2

    .line 4
    new-instance v4, LI2/d0$h;

    .line 5
    iget-object v5, p0, LI2/d0$j;->e:LI2/d0;

    invoke-virtual {v5}, LI2/d0;->F()Z

    move-result v5

    if-nez v5, :cond_1

    if-nez v0, :cond_1

    if-eqz v3, :cond_1

    move v5, v2

    goto :goto_1

    :cond_1
    move v5, v1

    .line 6
    :goto_1
    iget-object v6, p0, LI2/d0$j;->e:LI2/d0;

    invoke-virtual {v6}, LI2/d0;->F()Z

    move-result v6

    if-eqz v6, :cond_2

    if-nez v0, :cond_2

    if-eqz v3, :cond_2

    move v1, v2

    .line 7
    :cond_2
    invoke-direct {v4, v5, v1}, LI2/d0$h;-><init>(ZZ)V

    .line 8
    iget-object v0, p0, LI2/d0$j;->e:LI2/d0;

    invoke-static {v0}, LI2/d0;->h(LI2/d0;)LC5/b;

    move-result-object v0

    invoke-virtual {v0, v4}, LC5/b;->e(Ljava/lang/Object;)V

    .line 9
    iget-object v0, p0, LI2/d0$j;->e:LI2/d0;

    invoke-virtual {v0}, LI2/d0;->C()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LI2/d0$j;->e:LI2/d0;

    invoke-static {v1}, LI2/d0;->h(LI2/d0;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
