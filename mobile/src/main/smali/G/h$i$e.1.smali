.class public final LG/h$i$e;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogEvents.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/h$i;->u(Lc4/a;)LG/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lc4/a;",
        "LG/h$r;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lc4/a;",
        "view",
        "LG/h$r;",
        "a",
        "(Lc4/a;)LG/h$r;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LG/h$i$e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LG/h$i$e;

    .line 2
    .line 3
    invoke-direct {v0}, LG/h$i$e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG/h$i$e;->e:LG/h$i$e;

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
.method public final a(Lc4/a;)LG/h$r;
    .locals 14

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "packageName"

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, ""

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    move-object v3, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v3, v0

    .line 20
    :goto_0
    const-string v0, "htmlElementName"

    .line 21
    .line 22
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    move-object v4, v1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v4, v0

    .line 31
    :goto_1
    const-string v0, "htmlElement"

    .line 32
    .line 33
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    move-object v5, v1

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    move-object v5, v0

    .line 42
    :goto_2
    sget-object v0, LG/h;->e:LG/h$i;

    .line 43
    .line 44
    const-string v1, "appliedRule"

    .line 45
    .line 46
    invoke-static {v0, p1, v1}, LG/h$i;->d(LG/h$i;Lc4/a;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    const-string v0, "blockedUrl"

    .line 51
    .line 52
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    const-string v0, "requestUrl"

    .line 57
    .line 58
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v8

    .line 62
    const-string v0, "referrerUrl"

    .line 63
    .line 64
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    const-string v0, "domain"

    .line 69
    .line 70
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v10

    .line 74
    const-string v0, "creationTime"

    .line 75
    .line 76
    invoke-interface {p1, v0}, Lc4/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 83
    .line 84
    .line 85
    move-result-wide v0

    .line 86
    :goto_3
    move-wide v11, v0

    .line 87
    goto :goto_4

    .line 88
    :cond_3
    const-wide/16 v0, 0x0

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :goto_4
    const-string v0, "resourceTypes"

    .line 92
    .line 93
    sget-object v1, LG/i;->e:LG/i;

    .line 94
    .line 95
    invoke-interface {p1, v0, v1}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const/4 v0, 0x0

    .line 100
    if-eqz p1, :cond_5

    .line 101
    .line 102
    invoke-static {p1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    if-nez p1, :cond_4

    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_4
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-eqz v1, :cond_6

    .line 114
    .line 115
    :cond_5
    :goto_5
    move-object v13, v0

    .line 116
    goto :goto_7

    .line 117
    :cond_6
    const-class v1, Ld3/a;

    .line 118
    .line 119
    invoke-static {v1}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    const-string v13, "noneOf(...)"

    .line 124
    .line 125
    invoke-static {v2, v13}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    :goto_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 133
    .line 134
    .line 135
    move-result v13

    .line 136
    if-eqz v13, :cond_7

    .line 137
    .line 138
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v13

    .line 142
    check-cast v13, Ljava/lang/String;

    .line 143
    .line 144
    invoke-static {v1, v13}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 145
    .line 146
    .line 147
    move-result-object v13

    .line 148
    invoke-virtual {v2, v13}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    goto :goto_6

    .line 152
    :cond_7
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 153
    .line 154
    .line 155
    move-result p1

    .line 156
    if-eqz p1, :cond_8

    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_8
    move-object v13, v2

    .line 160
    :goto_7
    new-instance p1, LG/h$r;

    .line 161
    .line 162
    move-object v2, p1

    .line 163
    invoke-direct/range {v2 .. v13}, LG/h$r;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/EnumSet;)V

    .line 164
    .line 165
    .line 166
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lc4/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG/h$i$e;->a(Lc4/a;)LG/h$r;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
