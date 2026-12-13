.class public final LL2/e$c;
.super Lkotlin/jvm/internal/r;
.source "DnsProviderDetailsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL2/e;->g()V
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
.field public final synthetic e:LL2/e;


# direct methods
.method public constructor <init>(LL2/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL2/e$c;->e:LL2/e;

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
    invoke-virtual {p0}, LL2/e$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LL2/e$c;->e:LL2/e;

    invoke-static {v0}, LL2/e;->b(LL2/e;)LI0/d;

    move-result-object v0

    invoke-interface {v0}, LI0/d;->f0()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, LL2/e$c;->e:LL2/e;

    invoke-static {v0}, LL2/e;->c(LL2/e;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 4
    iget-object v1, p0, LL2/e$c;->e:LL2/e;

    invoke-static {v1}, LL2/e;->b(LL2/e;)LI0/d;

    move-result-object v1

    invoke-interface {v1}, LI0/d;->h5()LI0/c;

    move-result-object v1

    if-nez v1, :cond_1

    return-void

    .line 5
    :cond_1
    invoke-virtual {v1}, LI0/c;->h()LI0/c$a;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, LI0/c$a;->n(Z)V

    .line 6
    iget-object v2, p0, LL2/e$c;->e:LL2/e;

    invoke-static {v2}, LL2/e;->b(LL2/e;)LI0/d;

    move-result-object v2

    const/4 v3, 0x1

    invoke-interface {v2, v1, v3}, LI0/d;->E7(LI0/c;Z)V

    .line 7
    iget-object v1, p0, LL2/e$c;->e:LL2/e;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {v1, v0, v3, v2, v3}, LL2/e;->m(LL2/e;ILw3/c;ILjava/lang/Object;)V

    :cond_2
    return-void
.end method
