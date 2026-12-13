.class public final LJ7/j$d;
.super Lkotlin/jvm/internal/r;
.source "NewCapturedType.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ7/j;->g(LJ7/g;)LJ7/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/util/List<",
        "+",
        "LI7/w0;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LJ7/j;

.field public final synthetic i:LJ7/g;


# direct methods
.method public constructor <init>(LJ7/j;LJ7/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ7/j$d;->e:LJ7/j;

    .line 2
    .line 3
    iput-object p2, p0, LJ7/j$d;->i:LJ7/g;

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
    invoke-virtual {p0}, LJ7/j$d;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LI7/w0;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LJ7/j$d;->e:LJ7/j;

    invoke-virtual {v0}, LJ7/j;->d()Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, LJ7/j$d;->i:LJ7/g;

    .line 3
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v0, v3}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 5
    check-cast v3, LI7/w0;

    .line 6
    invoke-virtual {v3, v1}, LI7/w0;->O0(LJ7/g;)LI7/w0;

    move-result-object v3

    .line 7
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v2
.end method
