.class public final LI2/b$i;
.super Lkotlin/jvm/internal/r;
.source "AboutLicenseViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/b;->s(Z)V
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

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(LI2/b;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/b$i;->e:LI2/b;

    .line 2
    .line 3
    iput-boolean p2, p0, LI2/b$i;->i:Z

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
    invoke-virtual {p0}, LI2/b$i;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, LI2/b$i;->e:LI2/b;

    invoke-static {v0}, LI2/b;->e(LI2/b;)LK0/a;

    move-result-object v0

    invoke-interface {v0}, LK0/a;->cb()LN0/k;

    move-result-object v0

    .line 3
    iget-object v1, p0, LI2/b$i;->e:LI2/b;

    invoke-virtual {v1}, LI2/b;->l()Landroidx/lifecycle/MutableLiveData;

    move-result-object v1

    iget-object v2, p0, LI2/b$i;->e:LI2/b;

    invoke-static {v2, v0}, LI2/b;->f(LI2/b;LN0/k;)LI2/b$d;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 4
    iget-object v0, p0, LI2/b$i;->e:LI2/b;

    invoke-static {v0}, LI2/b;->e(LI2/b;)LK0/a;

    move-result-object v0

    .line 5
    iget-boolean v1, p0, LI2/b$i;->i:Z

    if-eqz v1, :cond_0

    sget-object v2, LK0/a$a$b$b;->a:LK0/a$a$b$b;

    goto :goto_0

    :cond_0
    sget-object v2, LK0/a$a$a;->a:LK0/a$a$a;

    :goto_0
    if-eqz v1, :cond_1

    .line 6
    new-instance v1, LK0/a$e$c;

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct {v1, v5, v3, v4}, LK0/a$e$c;-><init>(IILkotlin/jvm/internal/h;)V

    goto :goto_1

    :cond_1
    sget-object v1, LK0/a$e$b;->b:LK0/a$e$b;

    .line 7
    :goto_1
    invoke-interface {v0, v2, v1}, LK0/a;->l7(LK0/a$a;LK0/a$e;)LN0/k;

    move-result-object v0

    .line 8
    iget-object v1, p0, LI2/b$i;->e:LI2/b;

    invoke-virtual {v1}, LI2/b;->l()Landroidx/lifecycle/MutableLiveData;

    move-result-object v1

    iget-object v2, p0, LI2/b$i;->e:LI2/b;

    invoke-static {v2, v0}, LI2/b;->f(LI2/b;LN0/k;)LI2/b$d;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
