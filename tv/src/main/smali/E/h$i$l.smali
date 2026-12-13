.class public final LE/h$i$l;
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
        "LE/h$d;",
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
        "LE/h$d;",
        "a",
        "(Lf3/a;)LE/h$d;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LE/h$i$l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE/h$i$l;

    .line 2
    .line 3
    invoke-direct {v0}, LE/h$i$l;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/h$i$l;->e:LE/h$i$l;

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
.method public final a(Lf3/a;)LE/h$d;
    .locals 13

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "packageName"

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const-string v0, ""

    .line 16
    .line 17
    :cond_0
    move-object v2, v0

    .line 18
    sget-object v0, LE/h;->e:LE/h$i;

    .line 19
    .line 20
    const-string v1, "destinationAddress"

    .line 21
    .line 22
    invoke-static {v0, p1, v1}, LE/h$i;->f(LE/h$i;Lf3/a;Ljava/lang/String;)Ljava/net/InetSocketAddress;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const-string v1, "domain"

    .line 27
    .line 28
    invoke-interface {p1, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    const-string v1, "requestUrl"

    .line 33
    .line 34
    invoke-interface {p1, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    const-string v1, "creationTime"

    .line 39
    .line 40
    invoke-interface {p1, v1}, Lf3/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const-wide/16 v6, 0x0

    .line 45
    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 49
    .line 50
    .line 51
    move-result-wide v8

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    move-wide v8, v6

    .line 54
    :goto_0
    const-string v1, "elapsedTime"

    .line 55
    .line 56
    invoke-interface {p1, v1}, Lf3/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 63
    .line 64
    .line 65
    move-result-wide v6

    .line 66
    :cond_2
    move-wide v10, v6

    .line 67
    const-string v1, "appliedRule"

    .line 68
    .line 69
    invoke-static {v0, p1, v1}, LE/h$i;->d(LE/h$i;Lf3/a;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const-string v1, "requestBlockedReason"

    .line 74
    .line 75
    sget-object v6, LE/i;->e:LE/i;

    .line 76
    .line 77
    invoke-interface {p1, v1, v6}, Lf3/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    const/4 v1, 0x0

    .line 82
    if-eqz p1, :cond_4

    .line 83
    .line 84
    invoke-static {p1}, Ln6/q;->j0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-nez p1, :cond_3

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-eqz v6, :cond_5

    .line 96
    .line 97
    :cond_4
    :goto_1
    move-object p1, v1

    .line 98
    goto :goto_3

    .line 99
    :cond_5
    const-class v6, Lcom/adguard/corelibs/proxy/RequestBlockedReason;

    .line 100
    .line 101
    invoke-static {v6}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 102
    .line 103
    .line 104
    move-result-object v7

    .line 105
    const-string v12, "noneOf(...)"

    .line 106
    .line 107
    invoke-static {v7, v12}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v12

    .line 118
    if-eqz v12, :cond_6

    .line 119
    .line 120
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v12

    .line 124
    check-cast v12, Ljava/lang/String;

    .line 125
    .line 126
    invoke-static {v6, v12}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 127
    .line 128
    .line 129
    move-result-object v12

    .line 130
    invoke-virtual {v7, v12}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_6
    invoke-virtual {v7}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    if-eqz p1, :cond_7

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_7
    move-object p1, v7

    .line 142
    :goto_3
    new-instance v12, LE/h$d;

    .line 143
    .line 144
    move-object v1, v12

    .line 145
    move-wide v6, v8

    .line 146
    move-wide v8, v10

    .line 147
    move-object v10, v0

    .line 148
    move-object v11, p1

    .line 149
    invoke-direct/range {v1 .. v11}, LE/h$d;-><init>(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLcom/adguard/filter/NativeFilterRule;Ljava/util/EnumSet;)V

    .line 150
    .line 151
    .line 152
    return-object v12
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lf3/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE/h$i$l;->a(Lf3/a;)LE/h$d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
