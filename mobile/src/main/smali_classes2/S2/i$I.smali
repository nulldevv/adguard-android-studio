.class public final LS2/i$I;
.super Lkotlin/jvm/internal/r;
.source "SecurityCertificateViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/i;->s()V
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
.field public final synthetic e:LS2/i;


# direct methods
.method public constructor <init>(LS2/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/i$I;->e:LS2/i;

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
    invoke-virtual {p0}, LS2/i$I;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    sget-object v0, LI5/c;->a:LI5/c;

    invoke-virtual {v0}, LI5/c;->f()LI5/b;

    move-result-object v2

    .line 3
    iget-object v0, p0, LS2/i$I;->e:LS2/i;

    invoke-static {v0}, LS2/i;->d(LS2/i;)LJ/i;

    move-result-object v0

    invoke-interface {v0}, LJ/i;->B4()LJ/l;

    move-result-object v3

    .line 4
    iget-object v0, p0, LS2/i$I;->e:LS2/i;

    invoke-static {v0}, LS2/i;->e(LS2/i;)LJ/n;

    move-result-object v0

    invoke-interface {v0}, LJ/n;->b()I

    move-result v4

    .line 5
    invoke-virtual {v3}, LJ/l;->f()Z

    move-result v5

    .line 6
    iget-object v0, p0, LS2/i$I;->e:LS2/i;

    invoke-static {v0}, LS2/i;->c(LS2/i;)LC5/b;

    move-result-object v0

    iget-object v1, p0, LS2/i$I;->e:LS2/i;

    .line 7
    invoke-virtual {v3}, LJ/l;->d()Z

    move-result v6

    .line 8
    invoke-static/range {v1 .. v6}, LS2/i;->b(LS2/i;LI5/b;LJ/l;IZZ)LS2/i$d;

    move-result-object v1

    invoke-virtual {v0, v1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 9
    iget-object v0, p0, LS2/i$I;->e:LS2/i;

    invoke-virtual {v0}, LS2/i;->p()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LS2/i$I;->e:LS2/i;

    invoke-static {v1}, LS2/i;->c(LS2/i;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
