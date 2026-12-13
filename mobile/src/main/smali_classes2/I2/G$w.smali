.class public final LI2/G$w;
.super Lkotlin/jvm/internal/r;
.source "HomeViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/G;->h0(LN0/l;)V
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

.field public final synthetic i:LN0/l;


# direct methods
.method public constructor <init>(LI2/G;LN0/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/G$w;->e:LI2/G;

    .line 2
    .line 3
    iput-object p2, p0, LI2/G$w;->i:LN0/l;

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
    invoke-virtual {p0}, LI2/G$w;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, LI2/G$w;->e:LI2/G;

    invoke-static {v0}, LI2/G;->s(LI2/G;)LC5/a;

    move-result-object v0

    invoke-virtual {v0}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/G$m;

    .line 3
    iget-object v1, p0, LI2/G$w;->e:LI2/G;

    invoke-static {v1}, LI2/G;->s(LI2/G;)LC5/a;

    move-result-object v1

    new-instance v2, LI2/G$m;

    .line 4
    invoke-virtual {v0}, LI2/G$m;->c()LT0/i;

    move-result-object v3

    .line 5
    invoke-virtual {v0}, LI2/G$m;->a()LI2/G$f;

    move-result-object v0

    .line 6
    iget-object v4, p0, LI2/G$w;->e:LI2/G;

    iget-object v5, p0, LI2/G$w;->i:LN0/l;

    invoke-virtual {v5}, LN0/l;->a()LN0/k;

    move-result-object v5

    invoke-static {v4, v5}, LI2/G;->v(LI2/G;LN0/k;)LI2/G$o;

    move-result-object v4

    .line 7
    iget-object v5, p0, LI2/G$w;->i:LN0/l;

    invoke-virtual {v5}, LN0/l;->a()LN0/k;

    move-result-object v5

    invoke-static {v5}, LM0/a;->a(LN0/k;)Z

    move-result v5

    if-nez v5, :cond_0

    iget-object v5, p0, LI2/G$w;->e:LI2/G;

    invoke-static {v5}, LI2/G;->F(LI2/G;)Z

    move-result v5

    if-eqz v5, :cond_0

    const/4 v5, 0x1

    goto :goto_0

    :cond_0
    const/4 v5, 0x0

    .line 8
    :goto_0
    invoke-direct {v2, v3, v0, v4, v5}, LI2/G$m;-><init>(LT0/i;LI2/G$f;LI2/G$o;Z)V

    invoke-virtual {v1, v2}, LC5/a;->b(Ljava/lang/Object;)V

    .line 9
    iget-object v0, p0, LI2/G$w;->e:LI2/G;

    invoke-virtual {v0}, LI2/G;->X()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LI2/G$w;->e:LI2/G;

    invoke-static {v1}, LI2/G;->s(LI2/G;)LC5/a;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
