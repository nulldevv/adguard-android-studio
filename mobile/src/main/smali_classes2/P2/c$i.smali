.class public final LP2/c$i;
.super Lkotlin/jvm/internal/r;
.source "LowLevelPreferencesFallbackUpstreamsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP2/c;->q(Ljava/lang/String;)V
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
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:LP2/c;


# direct methods
.method public constructor <init>(Ljava/lang/String;LP2/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP2/c$i;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LP2/c$i;->i:LP2/c;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP2/c$i;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, LP2/c$i;->e:Ljava/lang/String;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, LP2/c$i;->i:LP2/c;

    invoke-static {v1, v0}, LP2/c;->e(LP2/c;Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, LP2/c$i;->i:LP2/c;

    invoke-static {v2}, LP2/c;->b(LP2/c;)LH3/g;

    move-result-object v2

    .line 4
    instance-of v3, v1, Ljava/util/Collection;

    const/4 v4, 0x1

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 6
    invoke-interface {v2, v3}, LH3/g;->a(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_2

    const/4 v4, 0x0

    .line 7
    :cond_3
    :goto_0
    new-instance v1, LP2/c$c;

    invoke-direct {v1, v0, v4}, LP2/c$c;-><init>(Ljava/lang/String;Z)V

    .line 8
    iget-object v0, p0, LP2/c$i;->i:LP2/c;

    invoke-static {v0}, LP2/c;->c(LP2/c;)LC5/b;

    move-result-object v0

    invoke-virtual {v0, v1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 9
    iget-object v0, p0, LP2/c$i;->i:LP2/c;

    invoke-virtual {v0}, LP2/c;->i()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LP2/c$i;->i:LP2/c;

    invoke-static {v1}, LP2/c;->c(LP2/c;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
