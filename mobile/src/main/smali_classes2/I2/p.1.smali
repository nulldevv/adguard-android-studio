.class public abstract LI2/p;
.super LM5/a;
.source "CatalogViewModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008&\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b0\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011B9\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0014\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0014\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\u001a\u0010\"\u001a\u00020\u001d8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!R#\u0010\'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b0$0#8F\u00a2\u0006\u0006\u001a\u0004\u0008%\u0010&\u00a8\u0006("
    }
    d2 = {
        "LI2/p;",
        "LM5/a;",
        "LJ3/t;",
        "eventsManager",
        "Lm3/e;",
        "bus",
        "Lo2/l;",
        "store",
        "",
        "threadName",
        "Lkotlin/Function0;",
        "",
        "Lo2/k;",
        "seed",
        "Lm3/N;",
        "threading",
        "<init>",
        "(LJ3/t;Lm3/e;Lo2/l;Ljava/lang/String;Lt7/a;Lm3/N;)V",
        "Lo2/G0;",
        "catalog",
        "(LJ3/t;Lm3/e;Lo2/l;Ljava/lang/String;Lo2/G0;Lm3/N;)V",
        "Le7/E;",
        "f",
        "()V",
        "onCleared",
        "Lo2/n;",
        "updated",
        "e",
        "(Lo2/n;)V",
        "Lo2/m;",
        "b",
        "Lo2/m;",
        "d",
        "()Lo2/m;",
        "supply",
        "Lg5/l;",
        "LC5/b;",
        "c",
        "()Lg5/l;",
        "rowsLiveData",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final b:Lo2/m;


# direct methods
.method public constructor <init>(LJ3/t;Lm3/e;Lo2/l;Ljava/lang/String;Lo2/G0;Lm3/N;)V
    .locals 8

    const-string v0, "eventsManager"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bus"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "store"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threadName"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "catalog"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threading"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v6, LI2/p$a;

    invoke-direct {v6, p5, p3}, LI2/p$a;-><init>(Lo2/G0;Lo2/l;)V

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v7, p6

    invoke-direct/range {v1 .. v7}, LI2/p;-><init>(LJ3/t;Lm3/e;Lo2/l;Ljava/lang/String;Lt7/a;Lm3/N;)V

    return-void
.end method

.method public constructor <init>(LJ3/t;Lm3/e;Lo2/l;Ljava/lang/String;Lt7/a;Lm3/N;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/t;",
            "Lm3/e;",
            "Lo2/l;",
            "Ljava/lang/String;",
            "Lt7/a<",
            "+",
            "Ljava/util/List<",
            "Lo2/k;",
            ">;>;",
            "Lm3/N;",
            ")V"
        }
    .end annotation

    const-string v0, "eventsManager"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bus"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "store"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threadName"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "seed"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threading"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, LM5/a;-><init>(LJ3/t;)V

    .line 2
    new-instance p1, Lo2/m;

    .line 3
    new-instance v6, LI2/p$b;

    invoke-direct {v6, p0}, LI2/p$b;-><init>(Ljava/lang/Object;)V

    move-object v1, p1

    move-object v2, p2

    move-object v3, p4

    move-object v4, p3

    move-object v5, p5

    move-object v7, p6

    .line 4
    invoke-direct/range {v1 .. v7}, Lo2/m;-><init>(Lm3/e;Ljava/lang/String;Lo2/l;Lt7/a;Lkotlin/jvm/functions/Function1;Lm3/N;)V

    iput-object p1, p0, LI2/p;->b:Lo2/m;

    return-void
.end method


# virtual methods
.method public final c()Lg5/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "LC5/b<",
            "Ljava/util/List<",
            "Lo2/k;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/p;->b:Lo2/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo2/m;->r()Lg5/l;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final d()Lo2/m;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/p;->b:Lo2/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public e(Lo2/n;)V
    .locals 1

    .line 1
    const-string v0, "updated"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final f()V
    .locals 1

    .line 1
    iget-object v0, p0, LI2/p;->b:Lo2/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo2/m;->w()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onCleared()V
    .locals 1

    .line 1
    iget-object v0, p0, LI2/p;->b:Lo2/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo2/m;->o()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, LM5/c;->onCleared()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
