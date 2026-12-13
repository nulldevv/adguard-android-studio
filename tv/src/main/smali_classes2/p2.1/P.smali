.class public final Lp2/P;
.super Ljava/lang/Object;
.source "WorkExecutor.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a/\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0005\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "",
        "T",
        "Lp2/O;",
        "Lkotlin/Function0;",
        "block",
        "Lp2/r;",
        "a",
        "(Lp2/O;LB6/a;)Lp2/r;",
        "concurrency_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(Lp2/O;LB6/a;)Lp2/r;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lp2/O;",
            "LB6/a<",
            "+TT;>;)",
            "Lp2/r<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lp2/r;

    .line 12
    .line 13
    invoke-direct {v0}, Lp2/r;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lp2/P$a;

    .line 17
    .line 18
    invoke-direct {v1, v0, p1}, Lp2/P$a;-><init>(Lp2/r;LB6/a;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p0, v1}, Lp2/O;->a(LB6/a;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method
