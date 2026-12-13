.class public final LI2/G$q;
.super Lkotlin/jvm/internal/r;
.source "HomeViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/G;->K()V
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
.field public final synthetic e:LI2/G;


# direct methods
.method public constructor <init>(LI2/G;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/G$q;->e:LI2/G;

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
    invoke-virtual {p0}, LI2/G$q;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, LI2/G$q;->e:LI2/G;

    const/4 v1, 0x0

    invoke-static {v0, v1}, LI2/G;->G(LI2/G;Lm3/H;)V

    .line 3
    iget-object v0, p0, LI2/G$q;->e:LI2/G;

    invoke-static {v0}, LI2/G;->s(LI2/G;)LC5/a;

    move-result-object v0

    invoke-virtual {v0}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/G$m;

    .line 4
    invoke-virtual {v0}, LI2/G$m;->d()LI2/G$o;

    move-result-object v1

    .line 5
    invoke-virtual {v0}, LI2/G$m;->a()LI2/G$f;

    move-result-object v2

    sget-object v3, LI2/G$f$a;->a:LI2/G$f$a;

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    return-void

    .line 6
    :cond_0
    iget-object v2, p0, LI2/G$q;->e:LI2/G;

    invoke-static {v2}, LI2/G;->s(LI2/G;)LC5/a;

    move-result-object v2

    new-instance v4, LI2/G$m;

    .line 7
    invoke-virtual {v0}, LI2/G$m;->c()LT0/i;

    move-result-object v5

    .line 8
    invoke-virtual {v0}, LI2/G$m;->b()Z

    move-result v0

    .line 9
    invoke-direct {v4, v5, v3, v1, v0}, LI2/G$m;-><init>(LT0/i;LI2/G$f;LI2/G$o;Z)V

    invoke-virtual {v2, v4}, LC5/a;->b(Ljava/lang/Object;)V

    .line 10
    iget-object v0, p0, LI2/G$q;->e:LI2/G;

    invoke-virtual {v0}, LI2/G;->X()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LI2/G$q;->e:LI2/G;

    invoke-static {v1}, LI2/G;->s(LI2/G;)LC5/a;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
