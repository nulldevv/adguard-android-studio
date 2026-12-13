.class public final LG/h$i$f;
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
        "LG/h$n;",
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
        "LG/h$n;",
        "a",
        "(Lc4/a;)LG/h$n;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LG/h$i$f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LG/h$i$f;

    .line 2
    .line 3
    invoke-direct {v0}, LG/h$i$f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG/h$i$f;->e:LG/h$i$f;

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
.method public final a(Lc4/a;)LG/h$n;
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string/jumbo v1, "view"

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v1, "packageName"

    .line 10
    .line 11
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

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
    const-string v1, "source"

    .line 23
    .line 24
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-static {v1}, Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;->valueOf(Ljava/lang/String;)Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    :goto_1
    move-object v5, v1

    .line 35
    goto :goto_2

    .line 36
    :cond_1
    const/4 v1, 0x0

    .line 37
    goto :goto_1

    .line 38
    :goto_2
    const-string v1, "originalCookieValue"

    .line 39
    .line 40
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    if-nez v1, :cond_2

    .line 45
    .line 46
    move-object v6, v2

    .line 47
    goto :goto_3

    .line 48
    :cond_2
    move-object v6, v1

    .line 49
    :goto_3
    const-string v1, "originalCookieName"

    .line 50
    .line 51
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-nez v1, :cond_3

    .line 56
    .line 57
    move-object v7, v2

    .line 58
    goto :goto_4

    .line 59
    :cond_3
    move-object v7, v1

    .line 60
    :goto_4
    const-string v1, "modifiedCookieValue"

    .line 61
    .line 62
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    if-nez v1, :cond_4

    .line 67
    .line 68
    move-object v8, v2

    .line 69
    goto :goto_5

    .line 70
    :cond_4
    move-object v8, v1

    .line 71
    :goto_5
    const-string v1, "modifiedCookieName"

    .line 72
    .line 73
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    if-nez v1, :cond_5

    .line 78
    .line 79
    move-object v9, v2

    .line 80
    goto :goto_6

    .line 81
    :cond_5
    move-object v9, v1

    .line 82
    :goto_6
    sget-object v1, LG/h;->e:LG/h$i;

    .line 83
    .line 84
    const-string v2, "appliedRules"

    .line 85
    .line 86
    invoke-static {v1, v0, v2}, LG/h$i;->e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule;

    .line 87
    .line 88
    .line 89
    move-result-object v10

    .line 90
    const-string v1, "requestUrl"

    .line 91
    .line 92
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v11

    .line 96
    const-string v1, "referrerUrl"

    .line 97
    .line 98
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v12

    .line 102
    const-string v1, "domain"

    .line 103
    .line 104
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v13

    .line 108
    const-string v1, "creationTime"

    .line 109
    .line 110
    invoke-interface {v0, v1}, Lc4/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    if-eqz v0, :cond_6

    .line 115
    .line 116
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 117
    .line 118
    .line 119
    move-result-wide v0

    .line 120
    :goto_7
    move-wide v14, v0

    .line 121
    goto :goto_8

    .line 122
    :cond_6
    const-wide/16 v0, 0x0

    .line 123
    .line 124
    goto :goto_7

    .line 125
    :goto_8
    new-instance v0, LG/h$n;

    .line 126
    .line 127
    move-object v3, v0

    .line 128
    invoke-direct/range {v3 .. v15}, LG/h$n;-><init>(Ljava/lang/String;Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 129
    .line 130
    .line 131
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lc4/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG/h$i$f;->a(Lc4/a;)LG/h$n;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
