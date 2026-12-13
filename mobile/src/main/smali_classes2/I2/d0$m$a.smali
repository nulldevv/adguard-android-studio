.class public final LI2/d0$m$a;
.super Lkotlin/jvm/internal/r;
.source "UpdatesViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/d0$m;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LM3/d;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LM3/d;",
        "updateState",
        "Le7/E;",
        "a",
        "(LM3/d;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LI2/d0;

.field public final synthetic i:J


# direct methods
.method public constructor <init>(LI2/d0;J)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/d0$m$a;->e:LI2/d0;

    .line 2
    .line 3
    iput-wide p2, p0, LI2/d0$m$a;->i:J

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LM3/d;)V
    .locals 6

    .line 1
    const-string v0, "updateState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LC/f;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    instance-of v0, p1, LC/e;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    new-instance p1, LI2/d0$e$a;

    .line 16
    .line 17
    invoke-static {}, Lf7/L;->h()Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-direct {p1, v0}, LI2/d0$e$a;-><init>(Ljava/util/Map;)V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    check-cast p1, LC/e;

    .line 26
    .line 27
    invoke-virtual {p1}, LC/e;->a()Ljava/util/Map;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-interface {v0, v1}, Ljava/util/Map;->containsValue(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p1}, LC/e;->a()Ljava/util/Map;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    xor-int/lit8 v0, v0, 0x1

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    new-instance v0, LI2/d0$e$a;

    .line 52
    .line 53
    invoke-virtual {p1}, LC/e;->a()Ljava/util/Map;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {v0, p1}, LI2/d0$e$a;-><init>(Ljava/util/Map;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    move-object p1, v0

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    new-instance v0, LI2/d0$e$d;

    .line 63
    .line 64
    invoke-virtual {p1}, LC/e;->a()Ljava/util/Map;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-direct {v0, p1}, LI2/d0$e$d;-><init>(Ljava/util/Map;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :goto_1
    iget-object v0, p0, LI2/d0$m$a;->e:LI2/d0;

    .line 73
    .line 74
    iget-wide v1, p0, LI2/d0$m$a;->i:J

    .line 75
    .line 76
    invoke-static {v0}, LI2/d0;->e(LI2/d0;)Ljava/util/concurrent/atomic/AtomicReference;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    new-instance v4, LI2/d0$m$a$a;

    .line 81
    .line 82
    iget-object v5, p0, LI2/d0$m$a;->e:LI2/d0;

    .line 83
    .line 84
    invoke-direct {v4, v5, p1}, LI2/d0$m$a$a;-><init>(LI2/d0;LI2/d0$e;)V

    .line 85
    .line 86
    .line 87
    invoke-static {v0, v1, v2, v3, v4}, LI2/d0;->l(LI2/d0;JLjava/util/concurrent/atomic/AtomicReference;Lt7/a;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM3/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI2/d0$m$a;->a(LM3/d;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
