.class public final LI2/j$i;
.super Lkotlin/jvm/internal/r;
.source "ApplySettingsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/j;->n(Ljava/lang/String;)V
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

.field public final synthetic i:LI2/j;


# direct methods
.method public constructor <init>(Ljava/lang/String;LI2/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/j$i;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LI2/j$i;->i:LI2/j;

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
    invoke-virtual {p0}, LI2/j$i;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LI2/j$i;->e:Ljava/lang/String;

    if-nez v0, :cond_0

    iget-object v0, p0, LI2/j$i;->i:LI2/j;

    invoke-virtual {v0}, LI2/j;->l()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LI2/j$i;->i:LI2/j;

    invoke-static {v1}, LI2/j;->d(LI2/j;)LC5/b;

    move-result-object v1

    invoke-virtual {v1}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, LI2/j$i;->i:LI2/j;

    invoke-static {v1}, LI2/j;->b(LI2/j;)Lj/a;

    move-result-object v1

    invoke-virtual {v1, v0}, Lj/a;->b(Ljava/lang/String;)Lj/b;

    move-result-object v0

    if-nez v0, :cond_1

    iget-object v0, p0, LI2/j$i;->i:LI2/j;

    invoke-virtual {v0}, LI2/j;->l()Lg5/l;

    move-result-object v0

    sget-object v1, LI2/j$b;->a:LI2/j$b;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void

    .line 4
    :cond_1
    new-instance v1, LI2/j$f;

    invoke-direct {v1, v0}, LI2/j$f;-><init>(Lj/b;)V

    .line 5
    iget-object v2, p0, LI2/j$i;->i:LI2/j;

    invoke-static {v2}, LI2/j;->e(LI2/j;)Ly/c;

    move-result-object v3

    invoke-static {v2, v1, v0, v3}, LI2/j;->f(LI2/j;LI2/j$f;Lj/b;Ly/c;)V

    .line 6
    iget-object v2, p0, LI2/j$i;->i:LI2/j;

    invoke-static {v2}, LI2/j;->c(LI2/j;)Ljava/util/HashMap;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/HashMap;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v1, p0, LI2/j$i;->i:LI2/j;

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, LI2/j;->a(LI2/j;Lj/b;LC5/b;)V

    return-void

    .line 7
    :cond_2
    iget-object v0, p0, LI2/j$i;->i:LI2/j;

    invoke-static {v0}, LI2/j;->d(LI2/j;)LC5/b;

    move-result-object v0

    invoke-virtual {v0, v1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 8
    iget-object v0, p0, LI2/j$i;->i:LI2/j;

    invoke-virtual {v0}, LI2/j;->l()Lg5/l;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
