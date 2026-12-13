.class public final LE/h$i$n;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogEvents.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/h$i;->u(Lf3/a;)LE/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lf3/a;",
        "LE/h$h;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lf3/a;",
        "view",
        "LE/h$h;",
        "a",
        "(Lf3/a;)LE/h$h;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LE/h$i$n;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE/h$i$n;

    .line 2
    .line 3
    invoke-direct {v0}, LE/h$i$n;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/h$i$n;->e:LE/h$i$n;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(Lf3/a;)LE/h$h;
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string/jumbo v1, "view"

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    new-instance v1, LE/h$h;

    .line 10
    .line 11
    const-string v2, "packageName"

    .line 12
    .line 13
    invoke-interface {v0, v2}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    const-string v2, ""

    .line 20
    .line 21
    :cond_0
    move-object v3, v2

    .line 22
    const-string v2, "creationTime"

    .line 23
    .line 24
    invoke-interface {v0, v2}, Lf3/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const-wide/16 v4, 0x0

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 33
    .line 34
    .line 35
    move-result-wide v6

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move-wide v6, v4

    .line 38
    :goto_0
    const-string v2, "elapsedTime"

    .line 39
    .line 40
    invoke-interface {v0, v2}, Lf3/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 47
    .line 48
    .line 49
    move-result-wide v8

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    move-wide v8, v4

    .line 52
    :goto_1
    sget-object v2, LE/h;->e:LE/h$i;

    .line 53
    .line 54
    const-string v10, "destinationAddress"

    .line 55
    .line 56
    invoke-static {v2, v0, v10}, LE/h$i;->f(LE/h$i;Lf3/a;Ljava/lang/String;)Ljava/net/InetSocketAddress;

    .line 57
    .line 58
    .line 59
    move-result-object v10

    .line 60
    const-string v2, "domain"

    .line 61
    .line 62
    invoke-interface {v0, v2}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v11

    .line 66
    const-string v2, "requestUrl"

    .line 67
    .line 68
    invoke-interface {v0, v2}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v12

    .line 72
    const-string v2, "sent"

    .line 73
    .line 74
    invoke-interface {v0, v2}, Lf3/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    if-eqz v2, :cond_3

    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 81
    .line 82
    .line 83
    move-result-wide v13

    .line 84
    goto :goto_2

    .line 85
    :cond_3
    move-wide v13, v4

    .line 86
    :goto_2
    const-string v2, "received"

    .line 87
    .line 88
    invoke-interface {v0, v2}, Lf3/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    if-eqz v0, :cond_4

    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 95
    .line 96
    .line 97
    move-result-wide v4

    .line 98
    :cond_4
    move-wide v15, v4

    .line 99
    move-object v2, v1

    .line 100
    move-wide v4, v6

    .line 101
    move-wide v6, v8

    .line 102
    move-object v8, v10

    .line 103
    move-object v9, v11

    .line 104
    move-object v10, v12

    .line 105
    move-wide v11, v13

    .line 106
    move-wide v13, v15

    .line 107
    invoke-direct/range {v2 .. v14}, LE/h$h;-><init>(Ljava/lang/String;JJLjava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJ)V

    .line 108
    .line 109
    .line 110
    return-object v1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lf3/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE/h$i$n;->a(Lf3/a;)LE/h$h;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
