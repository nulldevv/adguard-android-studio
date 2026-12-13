.class public final Lo8/n$b;
.super Lkotlin/jvm/internal/r;
.source "IntegerLiteralTypeConstructor.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo8/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/util/List<",
        "LA8/O;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lo8/n;


# direct methods
.method public constructor <init>(Lo8/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo8/n$b;->e:Lo8/n;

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
    invoke-virtual {p0}, Lo8/n$b;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LA8/O;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lo8/n$b;->e:Lo8/n;

    invoke-virtual {v0}, Lo8/n;->o()LG7/h;

    move-result-object v0

    invoke-virtual {v0}, LG7/h;->x()LJ7/e;

    move-result-object v0

    invoke-interface {v0}, LJ7/e;->r()LA8/O;

    move-result-object v0

    const-string v1, "getDefaultType(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LA8/n0;

    sget-object v2, LA8/x0;->IN_VARIANCE:LA8/x0;

    iget-object v3, p0, Lo8/n$b;->e:Lo8/n;

    invoke-static {v3}, Lo8/n;->d(Lo8/n;)LA8/O;

    move-result-object v3

    invoke-direct {v1, v2, v3}, LA8/n0;-><init>(LA8/x0;LA8/G;)V

    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-static {v0, v1, v2, v3, v2}, LA8/p0;->f(LA8/O;Ljava/util/List;LA8/d0;ILjava/lang/Object;)LA8/O;

    move-result-object v0

    filled-new-array {v0}, [LA8/O;

    move-result-object v0

    invoke-static {v0}, Lf7/q;->s([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lo8/n$b;->e:Lo8/n;

    invoke-static {v1}, Lo8/n;->f(Lo8/n;)Z

    move-result v1

    if-nez v1, :cond_0

    .line 4
    iget-object v1, p0, Lo8/n$b;->e:Lo8/n;

    invoke-virtual {v1}, Lo8/n;->o()LG7/h;

    move-result-object v1

    invoke-virtual {v1}, LG7/h;->L()LA8/O;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_0
    return-object v0
.end method
