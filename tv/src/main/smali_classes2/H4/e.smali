.class public final LH4/e;
.super LH4/l;
.source "TimeRangeUnit.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "LH4/e;",
        "LH4/l;",
        "<init>",
        "()V",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, LH4/g;->a:LH4/g;

    .line 3
    .line 4
    invoke-direct {p0, v0, v1}, LH4/l;-><init>(ZLH4/n;)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lt4/i;->a()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-virtual {p0}, LH4/l;->f()LH4/n;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/16 v3, -0x1e

    .line 16
    .line 17
    invoke-virtual {p0, v0, v1, v3}, LH4/l;->a(JI)J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    invoke-interface {v2, v3, v4}, LH4/n;->a(J)J

    .line 22
    .line 23
    .line 24
    move-result-wide v2

    .line 25
    invoke-virtual {p0, v2, v3}, LH4/l;->g(J)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0, v1}, LH4/l;->h(J)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
