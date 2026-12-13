.class public final LG/h$E;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogEvents.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/h;->serialize(Lc4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lc4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lc4/b;",
        "view",
        "Le7/E;",
        "a",
        "(Lc4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LG/h;


# direct methods
.method public constructor <init>(LG/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG/h$E;->e:LG/h;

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
.method public final a(Lc4/b;)V
    .locals 3

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LG/h$E;->e:LG/h;

    .line 8
    .line 9
    check-cast v0, LG/h$s;

    .line 10
    .line 11
    invoke-virtual {v0}, LG/h$s;->f()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "packageName"

    .line 16
    .line 17
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget-object v0, LG/h;->e:LG/h$i;

    .line 21
    .line 22
    iget-object v1, p0, LG/h$E;->e:LG/h;

    .line 23
    .line 24
    check-cast v1, LG/h$s;

    .line 25
    .line 26
    invoke-virtual {v1}, LG/h$s;->c()Ljava/net/InetSocketAddress;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-string v2, "destinationAddress"

    .line 31
    .line 32
    invoke-static {v0, p1, v2, v1}, LG/h$i;->k(LG/h$i;Lc4/b;Ljava/lang/String;Ljava/net/InetSocketAddress;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, LG/h$E;->e:LG/h;

    .line 36
    .line 37
    check-cast v1, LG/h$s;

    .line 38
    .line 39
    invoke-virtual {v1}, LG/h$s;->d()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    const-string v2, "domain"

    .line 46
    .line 47
    invoke-interface {p1, v2, v1}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    iget-object v1, p0, LG/h$E;->e:LG/h;

    .line 51
    .line 52
    check-cast v1, LG/h$s;

    .line 53
    .line 54
    invoke-virtual {v1}, LG/h$s;->h()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    if-eqz v1, :cond_1

    .line 59
    .line 60
    const-string v2, "requestUrl"

    .line 61
    .line 62
    invoke-interface {p1, v2, v1}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    iget-object v1, p0, LG/h$E;->e:LG/h;

    .line 66
    .line 67
    check-cast v1, LG/h$s;

    .line 68
    .line 69
    invoke-virtual {v1}, LG/h$s;->b()J

    .line 70
    .line 71
    .line 72
    move-result-wide v1

    .line 73
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    const-string v2, "creationTime"

    .line 78
    .line 79
    invoke-interface {p1, v2, v1}, Lc4/b;->f(Ljava/lang/String;Ljava/lang/Long;)V

    .line 80
    .line 81
    .line 82
    iget-object v1, p0, LG/h$E;->e:LG/h;

    .line 83
    .line 84
    check-cast v1, LG/h$s;

    .line 85
    .line 86
    invoke-virtual {v1}, LG/h$s;->e()J

    .line 87
    .line 88
    .line 89
    move-result-wide v1

    .line 90
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    const-string v2, "elapsedTime"

    .line 95
    .line 96
    invoke-interface {p1, v2, v1}, Lc4/b;->f(Ljava/lang/String;Ljava/lang/Long;)V

    .line 97
    .line 98
    .line 99
    iget-object v1, p0, LG/h$E;->e:LG/h;

    .line 100
    .line 101
    check-cast v1, LG/h$s;

    .line 102
    .line 103
    invoke-virtual {v1}, LG/h$s;->a()Lcom/adguard/filter/NativeFilterRule;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    const-string v2, "appliedRule"

    .line 108
    .line 109
    invoke-static {v0, p1, v2, v1}, LG/h$i;->i(LG/h$i;Lc4/b;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;)V

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, LG/h$E;->e:LG/h;

    .line 113
    .line 114
    check-cast v0, LG/h$s;

    .line 115
    .line 116
    invoke-virtual {v0}, LG/h$s;->i()J

    .line 117
    .line 118
    .line 119
    move-result-wide v0

    .line 120
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    const-string v1, "sent"

    .line 125
    .line 126
    invoke-interface {p1, v1, v0}, Lc4/b;->f(Ljava/lang/String;Ljava/lang/Long;)V

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, LG/h$E;->e:LG/h;

    .line 130
    .line 131
    check-cast v0, LG/h$s;

    .line 132
    .line 133
    invoke-virtual {v0}, LG/h$s;->g()J

    .line 134
    .line 135
    .line 136
    move-result-wide v0

    .line 137
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    const-string v1, "received"

    .line 142
    .line 143
    invoke-interface {p1, v1, v0}, Lc4/b;->f(Ljava/lang/String;Ljava/lang/Long;)V

    .line 144
    .line 145
    .line 146
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lc4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG/h$E;->a(Lc4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
