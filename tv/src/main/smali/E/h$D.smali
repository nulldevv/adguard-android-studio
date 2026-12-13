.class public final LE/h$D;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogEvents.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/h;->serialize(Lf3/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lf3/b;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lf3/b;",
        "view",
        "Lm6/E;",
        "a",
        "(Lf3/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LE/h;


# direct methods
.method public constructor <init>(LE/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/h$D;->e:LE/h;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lf3/b;)V
    .locals 3

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LE/h$D;->e:LE/h;

    .line 8
    .line 9
    check-cast v0, LE/h$h;

    .line 10
    .line 11
    invoke-virtual {v0}, LE/h$h;->e()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "packageName"

    .line 16
    .line 17
    invoke-interface {p1, v1, v0}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, LE/h$D;->e:LE/h;

    .line 21
    .line 22
    check-cast v0, LE/h$h;

    .line 23
    .line 24
    invoke-virtual {v0}, LE/h$h;->a()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "creationTime"

    .line 33
    .line 34
    invoke-interface {p1, v1, v0}, Lf3/b;->c(Ljava/lang/String;Ljava/lang/Long;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, LE/h$D;->e:LE/h;

    .line 38
    .line 39
    check-cast v0, LE/h$h;

    .line 40
    .line 41
    invoke-virtual {v0}, LE/h$h;->d()J

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-string v1, "elapsedTime"

    .line 50
    .line 51
    invoke-interface {p1, v1, v0}, Lf3/b;->c(Ljava/lang/String;Ljava/lang/Long;)V

    .line 52
    .line 53
    .line 54
    sget-object v0, LE/h;->e:LE/h$i;

    .line 55
    .line 56
    iget-object v1, p0, LE/h$D;->e:LE/h;

    .line 57
    .line 58
    check-cast v1, LE/h$h;

    .line 59
    .line 60
    invoke-virtual {v1}, LE/h$h;->b()Ljava/net/InetSocketAddress;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const-string v2, "destinationAddress"

    .line 65
    .line 66
    invoke-static {v0, p1, v2, v1}, LE/h$i;->k(LE/h$i;Lf3/b;Ljava/lang/String;Ljava/net/InetSocketAddress;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, LE/h$D;->e:LE/h;

    .line 70
    .line 71
    check-cast v0, LE/h$h;

    .line 72
    .line 73
    invoke-virtual {v0}, LE/h$h;->c()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    if-eqz v0, :cond_0

    .line 78
    .line 79
    const-string v1, "domain"

    .line 80
    .line 81
    invoke-interface {p1, v1, v0}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :cond_0
    iget-object v0, p0, LE/h$D;->e:LE/h;

    .line 85
    .line 86
    check-cast v0, LE/h$h;

    .line 87
    .line 88
    invoke-virtual {v0}, LE/h$h;->g()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    if-eqz v0, :cond_1

    .line 93
    .line 94
    const-string v1, "requestUrl"

    .line 95
    .line 96
    invoke-interface {p1, v1, v0}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    :cond_1
    iget-object v0, p0, LE/h$D;->e:LE/h;

    .line 100
    .line 101
    check-cast v0, LE/h$h;

    .line 102
    .line 103
    invoke-virtual {v0}, LE/h$h;->h()J

    .line 104
    .line 105
    .line 106
    move-result-wide v0

    .line 107
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    const-string v1, "sent"

    .line 112
    .line 113
    invoke-interface {p1, v1, v0}, Lf3/b;->c(Ljava/lang/String;Ljava/lang/Long;)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, LE/h$D;->e:LE/h;

    .line 117
    .line 118
    check-cast v0, LE/h$h;

    .line 119
    .line 120
    invoke-virtual {v0}, LE/h$h;->f()J

    .line 121
    .line 122
    .line 123
    move-result-wide v0

    .line 124
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    const-string v1, "received"

    .line 129
    .line 130
    invoke-interface {p1, v1, v0}, Lf3/b;->c(Ljava/lang/String;Ljava/lang/Long;)V

    .line 131
    .line 132
    .line 133
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lf3/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE/h$D;->a(Lf3/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
