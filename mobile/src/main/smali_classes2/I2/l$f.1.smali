.class public final LI2/l$f;
.super Lkotlin/jvm/internal/r;
.source "AppsOperatingThroughOutboundProxyViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/l;->g(IZ)V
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
.field public final synthetic e:LI2/l;

.field public final synthetic i:I

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LI2/l;IZ)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/l$f;->e:LI2/l;

    .line 2
    .line 3
    iput p2, p0, LI2/l$f;->i:I

    .line 4
    .line 5
    iput-boolean p3, p0, LI2/l$f;->j:Z

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/l$f;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, LI2/l$f;->e:LI2/l;

    invoke-static {v0}, LI2/l;->b(LI2/l;)LI0/d;

    move-result-object v0

    iget v1, p0, LI2/l$f;->i:I

    iget-boolean v2, p0, LI2/l$f;->j:Z

    invoke-interface {v0, v1, v2}, LI0/d;->j9(IZ)Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 3
    iget-object v0, p0, LI2/l$f;->e:LI2/l;

    invoke-static {v0}, LI2/l;->a(LI2/l;)LC5/b;

    move-result-object v0

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/l$e;

    if-eqz v0, :cond_3

    iget-boolean v1, p0, LI2/l$f;->j:Z

    iget v2, p0, LI2/l$f;->i:I

    .line 4
    invoke-virtual {v0}, LI2/l$e;->b()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LI2/l$d;

    invoke-virtual {v4}, LI2/l$d;->a()Lh/d$d;

    move-result-object v4

    invoke-virtual {v4}, Lh/d$d;->c()I

    move-result v4

    if-ne v4, v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_0
    check-cast v3, LI2/l$d;

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v3, v1}, LI2/l$d;->d(Z)V

    :cond_3
    :goto_1
    return-void
.end method
