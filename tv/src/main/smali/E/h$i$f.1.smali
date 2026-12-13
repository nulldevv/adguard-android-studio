.class public final LE/h$i$f;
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
        "LE/h$n;",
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
        "LE/h$n;",
        "a",
        "(Lf3/a;)LE/h$n;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LE/h$i$f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE/h$i$f;

    .line 2
    .line 3
    invoke-direct {v0}, LE/h$i$f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/h$i$f;->e:LE/h$i$f;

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
.method public final a(Lf3/a;)LE/h$n;
    .locals 16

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
    const-string v1, "packageName"

    .line 10
    .line 11
    invoke-interface {v0, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, ""

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    move-object v4, v2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v4, v1

    .line 22
    :goto_0
    const-string/jumbo v1, "source"

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-static {v1}, Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;->valueOf(Ljava/lang/String;)Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    :goto_1
    move-object v5, v1

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    const/4 v1, 0x0

    .line 38
    goto :goto_1

    .line 39
    :goto_2
    const-string v1, "originalCookieValue"

    .line 40
    .line 41
    invoke-interface {v0, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-nez v1, :cond_2

    .line 46
    .line 47
    move-object v6, v2

    .line 48
    goto :goto_3

    .line 49
    :cond_2
    move-object v6, v1

    .line 50
    :goto_3
    const-string v1, "originalCookieName"

    .line 51
    .line 52
    invoke-interface {v0, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    if-nez v1, :cond_3

    .line 57
    .line 58
    move-object v7, v2

    .line 59
    goto :goto_4

    .line 60
    :cond_3
    move-object v7, v1

    .line 61
    :goto_4
    const-string v1, "modifiedCookieValue"

    .line 62
    .line 63
    invoke-interface {v0, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    if-nez v1, :cond_4

    .line 68
    .line 69
    move-object v8, v2

    .line 70
    goto :goto_5

    .line 71
    :cond_4
    move-object v8, v1

    .line 72
    :goto_5
    const-string v1, "modifiedCookieName"

    .line 73
    .line 74
    invoke-interface {v0, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    if-nez v1, :cond_5

    .line 79
    .line 80
    move-object v9, v2

    .line 81
    goto :goto_6

    .line 82
    :cond_5
    move-object v9, v1

    .line 83
    :goto_6
    sget-object v1, LE/h;->e:LE/h$i;

    .line 84
    .line 85
    const-string v2, "appliedRules"

    .line 86
    .line 87
    invoke-static {v1, v0, v2}, LE/h$i;->e(LE/h$i;Lf3/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 88
    .line 89
    .line 90
    move-result-object v10

    .line 91
    const-string v1, "requestUrl"

    .line 92
    .line 93
    invoke-interface {v0, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v11

    .line 97
    const-string v1, "referrerUrl"

    .line 98
    .line 99
    invoke-interface {v0, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v12

    .line 103
    const-string v1, "domain"

    .line 104
    .line 105
    invoke-interface {v0, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v13

    .line 109
    const-string v1, "creationTime"

    .line 110
    .line 111
    invoke-interface {v0, v1}, Lf3/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    if-eqz v0, :cond_6

    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 118
    .line 119
    .line 120
    move-result-wide v0

    .line 121
    :goto_7
    move-wide v14, v0

    .line 122
    goto :goto_8

    .line 123
    :cond_6
    const-wide/16 v0, 0x0

    .line 124
    .line 125
    goto :goto_7

    .line 126
    :goto_8
    new-instance v0, LE/h$n;

    .line 127
    .line 128
    move-object v3, v0

    .line 129
    invoke-direct/range {v3 .. v15}, LE/h$n;-><init>(Ljava/lang/String;Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 130
    .line 131
    .line 132
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lf3/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE/h$i$f;->a(Lf3/a;)LE/h$n;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
