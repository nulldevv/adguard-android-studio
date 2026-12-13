.class public final LE/h$i$o;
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
        "LE/h$s;",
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
        "LE/h$s;",
        "a",
        "(Lf3/a;)LE/h$s;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LE/h$i$o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE/h$i$o;

    .line 2
    .line 3
    invoke-direct {v0}, LE/h$i$o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/h$i$o;->e:LE/h$i$o;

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
.method public final a(Lf3/a;)LE/h$s;
    .locals 19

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
    new-instance v1, LE/h$s;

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
    sget-object v2, LE/h;->e:LE/h$i;

    .line 23
    .line 24
    const-string v4, "destinationAddress"

    .line 25
    .line 26
    invoke-static {v2, v0, v4}, LE/h$i;->f(LE/h$i;Lf3/a;Ljava/lang/String;)Ljava/net/InetSocketAddress;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    const-string v5, "domain"

    .line 31
    .line 32
    invoke-interface {v0, v5}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    const-string v6, "requestUrl"

    .line 37
    .line 38
    invoke-interface {v0, v6}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    const-string v7, "creationTime"

    .line 43
    .line 44
    invoke-interface {v0, v7}, Lf3/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    const-wide/16 v8, 0x0

    .line 49
    .line 50
    if-eqz v7, :cond_1

    .line 51
    .line 52
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 53
    .line 54
    .line 55
    move-result-wide v10

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    move-wide v10, v8

    .line 58
    :goto_0
    const-string v7, "elapsedTime"

    .line 59
    .line 60
    invoke-interface {v0, v7}, Lf3/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    if-eqz v7, :cond_2

    .line 65
    .line 66
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 67
    .line 68
    .line 69
    move-result-wide v12

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    move-wide v12, v8

    .line 72
    :goto_1
    const-string v7, "appliedRule"

    .line 73
    .line 74
    invoke-static {v2, v0, v7}, LE/h$i;->d(LE/h$i;Lf3/a;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;

    .line 75
    .line 76
    .line 77
    move-result-object v14

    .line 78
    const-string v2, "sent"

    .line 79
    .line 80
    invoke-interface {v0, v2}, Lf3/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    if-eqz v2, :cond_3

    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 87
    .line 88
    .line 89
    move-result-wide v15

    .line 90
    goto :goto_2

    .line 91
    :cond_3
    move-wide v15, v8

    .line 92
    :goto_2
    const-string v2, "received"

    .line 93
    .line 94
    invoke-interface {v0, v2}, Lf3/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    if-eqz v0, :cond_4

    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 101
    .line 102
    .line 103
    move-result-wide v7

    .line 104
    move-wide/from16 v17, v7

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_4
    move-wide/from16 v17, v8

    .line 108
    .line 109
    :goto_3
    move-object v2, v1

    .line 110
    move-wide v7, v10

    .line 111
    move-wide v9, v12

    .line 112
    move-object v11, v14

    .line 113
    move-wide v12, v15

    .line 114
    move-wide/from16 v14, v17

    .line 115
    .line 116
    invoke-direct/range {v2 .. v15}, LE/h$s;-><init>(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLcom/adguard/filter/NativeFilterRule;JJ)V

    .line 117
    .line 118
    .line 119
    return-object v1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lf3/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE/h$i$o;->a(Lf3/a;)LE/h$s;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
