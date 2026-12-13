.class public final LH0/i$h;
.super Ljava/lang/Object;
.source "PlusState.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH0/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "h"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static a(LH0/i;Lf3/b;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    instance-of v0, p0, LH0/i$f;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, LH0/i$h$a;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, LH0/i$h$a;-><init>(LH0/i;Lf3/b;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "cachedTrial"

    .line 17
    .line 18
    invoke-interface {p1, p0, v0}, Lf3/b;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    instance-of v0, p0, LH0/i$e;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    new-instance v0, LH0/i$h$b;

    .line 27
    .line 28
    invoke-direct {v0, p0}, LH0/i$h$b;-><init>(LH0/i;)V

    .line 29
    .line 30
    .line 31
    const-string p0, "cachedPaid"

    .line 32
    .line 33
    invoke-interface {p1, p0, v0}, Lf3/b;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    sget-object v0, LH0/i$d;->e:LH0/i$d;

    .line 38
    .line 39
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    const-string p0, "cachedFree"

    .line 46
    .line 47
    sget-object v0, LH0/i$h$c;->e:LH0/i$h$c;

    .line 48
    .line 49
    invoke-interface {p1, p0, v0}, Lf3/b;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    const-string/jumbo p0, "unknown"

    .line 54
    .line 55
    .line 56
    sget-object v0, LH0/i$h$d;->e:LH0/i$h$d;

    .line 57
    .line 58
    invoke-interface {p1, p0, v0}, Lf3/b;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 59
    .line 60
    .line 61
    :goto_0
    return-void
.end method
