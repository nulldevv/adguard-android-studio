.class public final LJ3/u$f;
.super Lkotlin/jvm/internal/r;
.source "EventsManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ3/u;->b(LJ3/h;)V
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
.field public final synthetic e:LJ3/u;

.field public final synthetic i:LJ3/h;


# direct methods
.method public constructor <init>(LJ3/u;LJ3/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ3/u$f;->e:LJ3/u;

    .line 2
    .line 3
    iput-object p2, p0, LJ3/u$f;->i:LJ3/h;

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
    invoke-virtual {p0}, LJ3/u$f;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LJ3/u$f;->e:LJ3/u;

    invoke-static {v0}, LJ3/u;->f(LJ3/u;)LJ3/s;

    move-result-object v0

    invoke-interface {v0}, LJ3/s;->f()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    invoke-static {}, LJ3/u;->e()LJ3/u$b;

    move-result-object v0

    invoke-virtual {v0}, LJ3/u$b;->a()LC3/n;

    move-result-object v0

    iget-object v1, p0, LJ3/u$f;->i:LJ3/h;

    invoke-virtual {v1}, LJ3/h;->a()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Skip sending page view for page="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", permission restricted by user"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, LC3/n;->debug(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    iget-object v0, p0, LJ3/u$f;->e:LJ3/u;

    const/4 v1, 0x0

    iget-object v2, p0, LJ3/u$f;->i:LJ3/h;

    invoke-static {v0, v1, v2}, LJ3/u;->d(LJ3/u;LJ3/b;LJ3/h;)V

    return-void
.end method
