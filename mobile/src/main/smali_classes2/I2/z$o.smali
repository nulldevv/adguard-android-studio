.class public final LI2/z$o;
.super Lkotlin/jvm/internal/r;
.source "FiltersGroupViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/z;->v(Lcom/adguard/android/model/filter/FilterGroup;Lp1/d;Z)V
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

.field public final synthetic i:Lp1/d;

.field public final synthetic j:Z

.field public final synthetic k:Lcom/adguard/android/model/filter/FilterGroup;


# direct methods
.method public constructor <init>(LI2/z;Lp1/d;ZLcom/adguard/android/model/filter/FilterGroup;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/z$o;->e:LI2/z;

    .line 2
    .line 3
    iput-object p2, p0, LI2/z$o;->i:Lp1/d;

    .line 4
    .line 5
    iput-boolean p3, p0, LI2/z$o;->j:Z

    .line 6
    .line 7
    iput-object p4, p0, LI2/z$o;->k:Lcom/adguard/android/model/filter/FilterGroup;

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
    invoke-virtual {p0}, LI2/z$o;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LI2/z$o;->e:LI2/z;

    invoke-static {v0}, LI2/z;->d(LI2/z;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v1, p0, LI2/z$o;->i:Lp1/d;

    iget-boolean v2, p0, LI2/z$o;->j:Z

    invoke-static {v0, v1, v2}, Lt2/a;->b(Lcom/adguard/android/management/filtering/a;Lp1/d;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, LI2/z$o;->e:LI2/z;

    invoke-virtual {v0}, LI2/z;->k()Landroidx/lifecycle/MutableLiveData;

    move-result-object v0

    new-instance v1, LI2/z$b$b;

    iget-object v2, p0, LI2/z$o;->i:Lp1/d;

    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    iget-object v3, p0, LI2/z$o;->i:Lp1/d;

    invoke-virtual {v3}, Lp1/d;->a()Lp1/a;

    move-result-object v3

    invoke-virtual {v3}, Lp1/a;->c()Lcom/adguard/android/model/filter/FilterGroup;

    move-result-object v3

    invoke-direct {v1, v2, v3}, LI2/z$b$b;-><init>(Ljava/util/List;Lcom/adguard/android/model/filter/FilterGroup;)V

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void

    .line 4
    :cond_0
    iget-object v0, p0, LI2/z$o;->e:LI2/z;

    invoke-static {v0}, LI2/z;->d(LI2/z;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v1, p0, LI2/z$o;->i:Lp1/d;

    iget-boolean v2, p0, LI2/z$o;->j:Z

    invoke-interface {v0, v1, v2}, Lcom/adguard/android/management/filtering/a;->Y9(Lp1/d;Z)V

    .line 5
    iget-object v0, p0, LI2/z$o;->e:LI2/z;

    iget-object v1, p0, LI2/z$o;->k:Lcom/adguard/android/model/filter/FilterGroup;

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, LI2/z;->e(LI2/z;Lcom/adguard/android/model/filter/FilterGroup;Z)V

    return-void
.end method
