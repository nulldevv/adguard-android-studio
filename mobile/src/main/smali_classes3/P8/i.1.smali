.class public final synthetic LP8/i;
.super Ljava/lang/Object;
.source "Builders.common.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001aL\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00080\u0005\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001aR\u0010\u000e\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\r2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\t\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00080\u0005H\u0086@\u00f8\u0001\u0000\u0082\u0002\n\n\u0008\u0008\u0001\u0012\u0002\u0010\u0002 \u0001\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u0010"
    }
    d2 = {
        "LP8/G;",
        "Lj7/g;",
        "context",
        "LP8/I;",
        "start",
        "Lkotlin/Function2;",
        "Lj7/d;",
        "Le7/E;",
        "",
        "block",
        "LP8/n0;",
        "a",
        "(LP8/G;Lj7/g;LP8/I;Lkotlin/jvm/functions/Function2;)LP8/n0;",
        "T",
        "c",
        "(Lj7/g;Lkotlin/jvm/functions/Function2;Lj7/d;)Ljava/lang/Object;",
        "kotlinx-coroutines-core"
    }
    k = 0x5
    mv = {
        0x1,
        0x8,
        0x0
    }
    xs = "kotlinx/coroutines/BuildersKt"
.end annotation


# direct methods
.method public static final a(LP8/G;Lj7/g;LP8/I;Lkotlin/jvm/functions/Function2;)LP8/n0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LP8/G;",
            "Lj7/g;",
            "LP8/I;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "LP8/G;",
            "-",
            "Lj7/d<",
            "-",
            "Le7/E;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "LP8/n0;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, LP8/C;->d(LP8/G;Lj7/g;)Lj7/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p2}, LP8/I;->isLazy()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance p1, LP8/w0;

    .line 12
    .line 13
    invoke-direct {p1, p0, p3}, LP8/w0;-><init>(Lj7/g;Lkotlin/jvm/functions/Function2;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance p1, LP8/D0;

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-direct {p1, p0, v0}, LP8/D0;-><init>(Lj7/g;Z)V

    .line 21
    .line 22
    .line 23
    :goto_0
    invoke-virtual {p1, p2, p1, p3}, LP8/a;->I0(LP8/I;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 24
    .line 25
    .line 26
    return-object p1
.end method

.method public static synthetic b(LP8/G;Lj7/g;LP8/I;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP8/n0;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    sget-object p1, Lj7/h;->e:Lj7/h;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    sget-object p2, LP8/I;->DEFAULT:LP8/I;

    .line 12
    .line 13
    :cond_1
    invoke-static {p0, p1, p2, p3}, LP8/g;->a(LP8/G;Lj7/g;LP8/I;Lkotlin/jvm/functions/Function2;)LP8/n0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final c(Lj7/g;Lkotlin/jvm/functions/Function2;Lj7/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lj7/g;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "LP8/G;",
            "-",
            "Lj7/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lj7/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Lj7/d;->getContext()Lj7/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p0}, LP8/C;->e(Lj7/g;Lj7/g;)Lj7/g;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, LP8/r0;->f(Lj7/g;)V

    .line 10
    .line 11
    .line 12
    if-ne p0, v0, :cond_0

    .line 13
    .line 14
    new-instance v0, LU8/B;

    .line 15
    .line 16
    invoke-direct {v0, p0, p2}, LU8/B;-><init>(Lj7/g;Lj7/d;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v0, p1}, LV8/b;->c(LU8/B;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sget-object v1, Lj7/e;->h:Lj7/e$b;

    .line 25
    .line 26
    invoke-interface {p0, v1}, Lj7/g;->get(Lj7/g$c;)Lj7/g$b;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v0, v1}, Lj7/g;->get(Lj7/g$c;)Lj7/g$b;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    new-instance v0, LP8/K0;

    .line 41
    .line 42
    invoke-direct {v0, p0, p2}, LP8/K0;-><init>(Lj7/g;Lj7/d;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, LP8/a;->getContext()Lj7/g;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-static {p0, v1}, LU8/J;->c(Lj7/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    :try_start_0
    invoke-static {v0, v0, p1}, LV8/b;->c(LU8/B;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    invoke-static {p0, v1}, LU8/J;->a(Lj7/g;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    move-object p0, p1

    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    invoke-static {p0, v1}, LU8/J;->a(Lj7/g;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    throw p1

    .line 68
    :cond_1
    new-instance v0, LP8/O;

    .line 69
    .line 70
    invoke-direct {v0, p0, p2}, LP8/O;-><init>(Lj7/g;Lj7/d;)V

    .line 71
    .line 72
    .line 73
    const/4 v6, 0x4

    .line 74
    const/4 v7, 0x0

    .line 75
    const/4 v5, 0x0

    .line 76
    move-object v2, p1

    .line 77
    move-object v3, v0

    .line 78
    move-object v4, v0

    .line 79
    invoke-static/range {v2 .. v7}, LV8/a;->e(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lj7/d;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, LP8/O;->J0()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    :goto_0
    invoke-static {}, Lk7/b;->d()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-ne p0, p1, :cond_2

    .line 91
    .line 92
    invoke-static {p2}, Ll7/h;->c(Lj7/d;)V

    .line 93
    .line 94
    .line 95
    :cond_2
    return-object p0
.end method
