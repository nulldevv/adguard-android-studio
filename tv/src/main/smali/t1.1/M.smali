.class public final Lt1/M;
.super Ljava/lang/Object;
.source "PlusSettingsStorageImpl.kt"

# interfaces
.implements Lt1/L;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\u0008*\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR.\u0010\u0014\u001a\u0004\u0018\u00010\u00082\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\r\u0010\u0012\"\u0004\u0008\u000b\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Lt1/M;",
        "Lt1/L;",
        "Lr3/b;",
        "prefsAdapter",
        "La3/c;",
        "jsonSerializer",
        "<init>",
        "(Lr3/b;La3/c;)V",
        "LH0/i;",
        "d",
        "(LH0/i;)LH0/i;",
        "a",
        "Lr3/b;",
        "b",
        "La3/c;",
        "value",
        "c",
        "LH0/i;",
        "()LH0/i;",
        "(LH0/i;)V",
        "cachedState",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lr3/b;

.field public final b:La3/c;

.field public c:LH0/i;


# direct methods
.method public constructor <init>(Lr3/b;La3/c;)V
    .locals 1

    .line 1
    const-string v0, "prefsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jsonSerializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lt1/M;->a:Lr3/b;

    .line 15
    .line 16
    iput-object p2, p0, Lt1/M;->b:La3/c;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic c(Lt1/M;)La3/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lt1/M;->b:La3/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(LH0/i;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lt1/M;->d(LH0/i;)LH0/i;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p1, v0

    .line 10
    :goto_0
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Lt1/M;->b:La3/c;

    .line 13
    .line 14
    invoke-interface {v1, p1}, La3/c;->c(La3/b;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object v1, v0

    .line 20
    :goto_1
    iget-object v2, p0, Lt1/M;->a:Lr3/b;

    .line 21
    .line 22
    sget-object v3, Lo1/p;->PlusCachedState:Lo1/p;

    .line 23
    .line 24
    invoke-interface {v2, v3, v0}, Lr3/b;->c(Lh3/c;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    iget-object v0, p0, Lt1/M;->a:Lr3/b;

    .line 36
    .line 37
    new-instance v1, Lt1/M$b;

    .line 38
    .line 39
    iget-object v2, p0, Lt1/M;->b:La3/c;

    .line 40
    .line 41
    invoke-direct {v1, v2}, Lt1/M$b;-><init>(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v0, v3, p1, v1}, Lr3/b;->s(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public b()LH0/i;
    .locals 4

    .line 1
    iget-object v0, p0, Lt1/M;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->PlusCachedState:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/M;->c:LH0/i;

    .line 6
    .line 7
    new-instance v3, Lt1/M$a;

    .line 8
    .line 9
    invoke-direct {v3, p0}, Lt1/M$a;-><init>(Lt1/M;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lr3/b;->o(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, LH0/i;

    .line 17
    .line 18
    return-object v0
.end method

.method public final d(LH0/i;)LH0/i;
    .locals 1

    .line 1
    instance-of v0, p1, LH0/i$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    instance-of v0, p1, LH0/i$k;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    instance-of v0, p1, LH0/i$j;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_2
    instance-of v0, p1, LH0/i$i;

    .line 17
    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    :goto_0
    sget-object p1, LH0/i$d;->e:LH0/i$d;

    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_3
    instance-of v0, p1, LH0/i$s;

    .line 24
    .line 25
    if-eqz v0, :cond_4

    .line 26
    .line 27
    new-instance v0, LH0/i$f;

    .line 28
    .line 29
    check-cast p1, LH0/i$s;

    .line 30
    .line 31
    invoke-virtual {p1}, LH0/i$s;->a()Ljava/util/Date;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-direct {v0, p1}, LH0/i$f;-><init>(Ljava/util/Date;)V

    .line 36
    .line 37
    .line 38
    :goto_1
    move-object p1, v0

    .line 39
    goto :goto_2

    .line 40
    :cond_4
    instance-of v0, p1, LH0/i$f;

    .line 41
    .line 42
    if-eqz v0, :cond_5

    .line 43
    .line 44
    new-instance v0, LH0/i$f;

    .line 45
    .line 46
    check-cast p1, LH0/i$f;

    .line 47
    .line 48
    invoke-virtual {p1}, LH0/i$f;->a()Ljava/util/Date;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-direct {v0, p1}, LH0/i$f;-><init>(Ljava/util/Date;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_5
    instance-of v0, p1, LH0/i$p;

    .line 57
    .line 58
    if-eqz v0, :cond_6

    .line 59
    .line 60
    new-instance v0, LH0/i$e;

    .line 61
    .line 62
    check-cast p1, LH0/i$p;

    .line 63
    .line 64
    invoke-virtual {p1}, LH0/i$p;->b()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-direct {v0, p1}, LH0/i$e;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_6
    instance-of v0, p1, LH0/i$o;

    .line 73
    .line 74
    if-eqz v0, :cond_7

    .line 75
    .line 76
    new-instance v0, LH0/i$e;

    .line 77
    .line 78
    check-cast p1, LH0/i$o;

    .line 79
    .line 80
    invoke-virtual {p1}, LH0/i$o;->c()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-direct {v0, p1}, LH0/i$e;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_7
    instance-of v0, p1, LH0/i$n;

    .line 89
    .line 90
    if-eqz v0, :cond_8

    .line 91
    .line 92
    new-instance v0, LH0/i$e;

    .line 93
    .line 94
    check-cast p1, LH0/i$n;

    .line 95
    .line 96
    invoke-virtual {p1}, LH0/i$n;->c()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-direct {v0, p1}, LH0/i$e;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_8
    instance-of v0, p1, LH0/i$e;

    .line 105
    .line 106
    if-eqz v0, :cond_9

    .line 107
    .line 108
    new-instance v0, LH0/i$e;

    .line 109
    .line 110
    check-cast p1, LH0/i$e;

    .line 111
    .line 112
    invoke-virtual {p1}, LH0/i$e;->a()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-direct {v0, p1}, LH0/i$e;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_9
    sget-object p1, LH0/i$t;->e:LH0/i$t;

    .line 121
    .line 122
    :goto_2
    return-object p1
.end method
