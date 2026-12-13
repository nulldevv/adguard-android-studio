.class public final LI2/b$j;
.super Lkotlin/jvm/internal/r;
.source "AboutLicenseViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/b;->t()V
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
.field public final synthetic e:LI2/b;


# direct methods
.method public constructor <init>(LI2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/b$j;->e:LI2/b;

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
    invoke-virtual {p0}, LI2/b$j;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI2/b$j;->e:LI2/b;

    invoke-static {v0}, LI2/b;->e(LI2/b;)LK0/a;

    move-result-object v0

    invoke-interface {v0}, LK0/a;->cb()LN0/k;

    move-result-object v0

    .line 3
    iget-object v1, p0, LI2/b$j;->e:LI2/b;

    invoke-static {v1}, LI2/b;->e(LI2/b;)LK0/a;

    move-result-object v1

    invoke-interface {v1}, LK0/a;->V4()LN0/k;

    move-result-object v1

    .line 4
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LI2/b$j;->e:LI2/b;

    invoke-virtual {v0}, LI2/b;->l()Landroidx/lifecycle/MutableLiveData;

    move-result-object v0

    iget-object v2, p0, LI2/b$j;->e:LI2/b;

    invoke-static {v2, v1}, LI2/b;->f(LI2/b;LN0/k;)LI2/b$d;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
