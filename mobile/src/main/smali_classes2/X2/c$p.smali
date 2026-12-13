.class public final LX2/c$p;
.super Lkotlin/jvm/internal/r;
.source "UserRulesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX2/c;->z()V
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
.field public final synthetic e:LX2/c;


# direct methods
.method public constructor <init>(LX2/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX2/c$p;->e:LX2/c;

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
    invoke-virtual {p0}, LX2/c$p;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LX2/c$p;->e:LX2/c;

    invoke-static {v0}, LX2/c;->j(LX2/c;)LI0/d;

    move-result-object v0

    invoke-interface {v0}, LI0/d;->f0()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, LX2/c$p;->e:LX2/c;

    invoke-static {v0}, LX2/c;->l(LX2/c;)LX2/a;

    move-result-object v0

    if-nez v0, :cond_1

    return-void

    .line 4
    :cond_1
    iget-object v1, p0, LX2/c$p;->e:LX2/c;

    invoke-static {v1}, LX2/c;->j(LX2/c;)LI0/d;

    move-result-object v1

    invoke-interface {v1}, LI0/d;->h5()LI0/c;

    move-result-object v1

    if-nez v1, :cond_2

    return-void

    .line 5
    :cond_2
    invoke-virtual {v1}, LI0/c;->h()LI0/c$a;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, LI0/c$a;->n(Z)V

    .line 6
    iget-object v2, p0, LX2/c$p;->e:LX2/c;

    invoke-static {v2}, LX2/c;->j(LX2/c;)LI0/d;

    move-result-object v2

    const/4 v3, 0x1

    invoke-interface {v2, v1, v3}, LI0/d;->E7(LI0/c;Z)V

    .line 7
    iget-object v1, p0, LX2/c$p;->e:LX2/c;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {v1, v0, v3, v2, v3}, LX2/c;->Q(LX2/c;LX2/a;Lw3/c;ILjava/lang/Object;)V

    return-void
.end method
