.class public final LX7/H;
.super Ljava/lang/Object;
.source "CoroutineScope.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001aJ\u0010\u0006\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00002\"\u0010\u0005\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0086@\u00f8\u0001\u0000\u0082\u0002\n\n\u0008\u0008\u0001\u0012\u0002\u0010\u0001 \u0001\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000b\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u000c"
    }
    d2 = {
        "R",
        "Lkotlin/Function2;",
        "LX7/G;",
        "Lr6/d;",
        "",
        "block",
        "b",
        "(Lkotlin/jvm/functions/Function2;Lr6/d;)Ljava/lang/Object;",
        "Lr6/g;",
        "context",
        "a",
        "(Lr6/g;)LX7/G;",
        "kotlinx-coroutines-core"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# direct methods
.method public static final a(Lr6/g;)LX7/G;
    .locals 3

    .line 1
    new-instance v0, Lc8/f;

    .line 2
    .line 3
    sget-object v1, LX7/n0;->d:LX7/n0$b;

    .line 4
    .line 5
    invoke-interface {p0, v1}, Lr6/g;->get(Lr6/g$c;)Lr6/g$b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x1

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static {v2, v1, v2}, LX7/r0;->b(LX7/n0;ILjava/lang/Object;)LX7/u;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-interface {p0, v1}, Lr6/g;->plus(Lr6/g;)Lr6/g;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :goto_0
    invoke-direct {v0, p0}, Lc8/f;-><init>(Lr6/g;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public static final b(Lkotlin/jvm/functions/Function2;Lr6/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "LX7/G;",
            "-",
            "Lr6/d<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lr6/d<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lc8/B;

    .line 2
    .line 3
    invoke-interface {p1}, Lr6/d;->getContext()Lr6/g;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1}, Lc8/B;-><init>(Lr6/g;Lr6/d;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v0, p0}, Ld8/b;->c(Lc8/B;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {}, Ls6/b;->d()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-ne p0, v0, :cond_0

    .line 19
    .line 20
    invoke-static {p1}, Lt6/h;->c(Lr6/d;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-object p0
.end method
