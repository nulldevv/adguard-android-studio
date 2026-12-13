.class public final LL2/f$r;
.super Lkotlin/jvm/internal/r;
.source "DnsServersViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL2/f;->F(LI3/a;)V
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
.field public final synthetic e:LI3/a;

.field public final synthetic i:LL2/f;


# direct methods
.method public constructor <init>(LI3/a;LL2/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL2/f$r;->e:LI3/a;

    .line 2
    .line 3
    iput-object p2, p0, LL2/f$r;->i:LL2/f;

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
    invoke-virtual {p0}, LL2/f$r;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LL2/f$r;->e:LI3/a;

    invoke-virtual {v0}, LI3/a;->d()I

    move-result v0

    const/16 v1, 0x2710

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    .line 3
    iget-object v0, p0, LL2/f$r;->i:LL2/f;

    invoke-static {v0}, LL2/f;->g(LL2/f;)Ly/c;

    move-result-object v0

    invoke-interface {v0, v2}, Ly/c;->Z9(LI3/b;)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LL2/f$r;->i:LL2/f;

    invoke-static {v0}, LL2/f;->h(LL2/f;)LH3/d;

    move-result-object v0

    iget-object v1, p0, LL2/f$r;->e:LI3/a;

    iget-object v3, p0, LL2/f$r;->i:LL2/f;

    invoke-static {v3}, LL2/f;->h(LL2/f;)LH3/d;

    move-result-object v3

    invoke-virtual {v3}, LH3/d;->k()LH3/d$c;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, LH3/d;->l(LI3/a;LH3/d$c;)LI3/e;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 5
    iget-object v1, p0, LL2/f$r;->i:LL2/f;

    invoke-static {v1}, LL2/f;->g(LL2/f;)Ly/c;

    move-result-object v1

    invoke-interface {v1, v0}, Ly/c;->Z9(LI3/b;)V

    .line 6
    :cond_1
    :goto_0
    iget-object v0, p0, LL2/f$r;->i:LL2/f;

    const/4 v1, 0x1

    invoke-static {v0, v2, v1, v2}, LL2/f;->B(LL2/f;Lw3/c;ILjava/lang/Object;)V

    return-void
.end method
