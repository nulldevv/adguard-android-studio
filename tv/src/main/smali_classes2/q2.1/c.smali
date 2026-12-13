.class public final Lq2/c;
.super Lq2/d;
.source "Butler.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lq2/d<",
        "TT;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002B\'\u0008\u0016\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bB!\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000eJA\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0008\u0008\u0001\u0010\u000f*\u00020\u00032\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00110\u00102\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Lq2/c;",
        "T",
        "Lq2/d;",
        "",
        "Lm2/a;",
        "data",
        "Lp2/M;",
        "threading",
        "Lq2/a;",
        "busType",
        "<init>",
        "(Lm2/a;Lp2/M;Lq2/a;)V",
        "Lm2/b;",
        "cacheExpire",
        "(Lp2/M;Lm2/b;Lq2/a;)V",
        "R",
        "Lkotlin/Function1;",
        "Lm6/E;",
        "lambda",
        "",
        "onUiThread",
        "i",
        "(Lkotlin/jvm/functions/Function1;Z)Lq2/d;",
        "f",
        "Ljava/lang/Object;",
        "sync",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lm2/a;Lp2/M;Lq2/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm2/a<",
            "TT;>;",
            "Lp2/M;",
            "Lq2/a;",
            ")V"
        }
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threading"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "busType"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p3, p2}, Lq2/d;-><init>(Lm2/a;Lq2/a;Lp2/M;)V

    .line 2
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq2/c;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lp2/M;Lm2/b;Lq2/a;)V
    .locals 8

    const-string v0, "threading"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheExpire"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "busType"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lm2/a;

    sget-object v5, Lq2/c$a;->e:Lq2/c$a;

    const/4 v6, 0x4

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, v0

    move-object v2, p2

    invoke-direct/range {v1 .. v7}, Lm2/a;-><init>(Lm2/b;ZZLB6/a;ILkotlin/jvm/internal/h;)V

    .line 4
    invoke-direct {p0, v0, p1, p3}, Lq2/c;-><init>(Lm2/a;Lp2/M;Lq2/a;)V

    return-void
.end method

.method public static synthetic j(Lq2/c;Lkotlin/jvm/functions/Function1;ZILjava/lang/Object;)Lq2/d;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lq2/c;->i(Lkotlin/jvm/functions/Function1;Z)Lq2/d;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final i(Lkotlin/jvm/functions/Function1;Z)Lq2/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-TR;",
            "Lm6/E;",
            ">;Z)",
            "Lq2/d<",
            "TT;TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "lambda"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lq2/c;->f:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    invoke-virtual {p0}, Lq2/d;->e()Lm2/a;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lm2/a;->d()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lq2/d;->d()Lq2/b;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lq2/b;->d()Lq2/e;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget-object v2, Lq2/e;->Finished:Lq2/e;

    .line 28
    .line 29
    if-ne v1, v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lq2/d;->e()Lm2/a;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lm2/a;->g()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lq2/d;->d()Lq2/b;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Lq2/b;->e()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto :goto_4

    .line 48
    :cond_0
    :goto_0
    sget-object v1, Lm6/E;->a:Lm6/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    monitor-exit v0

    .line 51
    new-instance v0, Lv2/a;

    .line 52
    .line 53
    invoke-direct {v0, p1}, Lv2/a;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 54
    .line 55
    .line 56
    :try_start_1
    invoke-virtual {p0}, Lq2/d;->d()Lq2/b;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v1}, Lq2/b;->b()Ll6/c;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-eqz p2, :cond_1

    .line 65
    .line 66
    invoke-static {}, LW5/b;->e()LX5/g;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    goto :goto_1

    .line 71
    :catchall_1
    move-exception p1

    .line 72
    goto :goto_2

    .line 73
    :cond_1
    invoke-static {}, Lp2/i;->a()LX5/g;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    :goto_1
    invoke-virtual {v1, p2}, LX5/d;->f(LX5/g;)LX5/d;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    new-instance v1, Lq2/c$b;

    .line 82
    .line 83
    invoke-direct {v1, p1}, Lq2/c$b;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2, v0, v1}, LX5/d;->h(La6/c;La6/c;)LY5/b;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {v0, p1}, Lv2/b;->a(LY5/b;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 91
    .line 92
    .line 93
    goto :goto_3

    .line 94
    :goto_2
    invoke-static {}, Lq2/d;->f()LF2/n;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    const-string v0, "Error occurred while subscribing a new consumer inside butler. Perhaps, the subscriber has been disposed too quickly"

    .line 99
    .line 100
    invoke-interface {p2, v0, p1}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    :goto_3
    const-string p1, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.concurrent.butler.SimpleButler<T of com.adguard.mobile.multikit.common.concurrent.butler.Butler, R of com.adguard.mobile.multikit.common.concurrent.butler.Butler.subscribe>"

    .line 104
    .line 105
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    return-object p0

    .line 109
    :goto_4
    monitor-exit v0

    .line 110
    throw p1
.end method
