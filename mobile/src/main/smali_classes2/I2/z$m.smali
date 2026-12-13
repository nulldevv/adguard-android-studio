.class public final LI2/z$m;
.super Lkotlin/jvm/internal/r;
.source "FiltersGroupViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/z;->t(Lcom/adguard/android/model/filter/FilterGroup;)V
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
.field public final synthetic e:LI2/z;

.field public final synthetic i:Lcom/adguard/android/model/filter/FilterGroup;


# direct methods
.method public constructor <init>(LI2/z;Lcom/adguard/android/model/filter/FilterGroup;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/z$m;->e:LI2/z;

    .line 2
    .line 3
    iput-object p2, p0, LI2/z$m;->i:Lcom/adguard/android/model/filter/FilterGroup;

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
    invoke-virtual {p0}, LI2/z$m;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, LI2/z$m;->e:LI2/z;

    invoke-static {v0}, LI2/z;->d(LI2/z;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->p7()Ljava/util/Set;

    move-result-object v0

    .line 3
    iget-object v1, p0, LI2/z$m;->e:LI2/z;

    invoke-static {v1}, LI2/z;->d(LI2/z;)Lcom/adguard/android/management/filtering/a;

    move-result-object v1

    sget-object v2, Lcom/adguard/android/model/filter/FilterGroup;->Annoyances:Lcom/adguard/android/model/filter/FilterGroup;

    invoke-interface {v1, v2}, Lcom/adguard/android/management/filtering/a;->X5(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List;

    move-result-object v1

    .line 4
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 5
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lp1/d;

    .line 6
    invoke-virtual {v4}, Lp1/d;->c()Lp1/b;

    move-result-object v4

    invoke-virtual {v4}, Lp1/b;->a()Z

    move-result v4

    if-eqz v4, :cond_0

    .line 7
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v5, v3

    check-cast v5, Lp1/d;

    .line 10
    invoke-virtual {v5}, Lp1/d;->b()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v0, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    xor-int/2addr v4, v5

    if-eqz v4, :cond_2

    .line 11
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 12
    :cond_3
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    xor-int/2addr v0, v4

    if-eqz v0, :cond_4

    .line 13
    iget-object v0, p0, LI2/z$m;->e:LI2/z;

    invoke-virtual {v0}, LI2/z;->k()Landroidx/lifecycle/MutableLiveData;

    move-result-object v0

    new-instance v2, LI2/z$b$a;

    iget-object v3, p0, LI2/z$m;->i:Lcom/adguard/android/model/filter/FilterGroup;

    invoke-direct {v2, v1, v3}, LI2/z$b$a;-><init>(Ljava/util/List;Lcom/adguard/android/model/filter/FilterGroup;)V

    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void

    .line 14
    :cond_4
    iget-object v0, p0, LI2/z$m;->e:LI2/z;

    invoke-static {v0}, LI2/z;->d(LI2/z;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    invoke-interface {v0, v4}, Lcom/adguard/android/management/filtering/a;->H7(Z)V

    .line 15
    iget-object v0, p0, LI2/z$m;->e:LI2/z;

    iget-object v1, p0, LI2/z$m;->i:Lcom/adguard/android/model/filter/FilterGroup;

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, LI2/z;->e(LI2/z;Lcom/adguard/android/model/filter/FilterGroup;Z)V

    return-void
.end method
