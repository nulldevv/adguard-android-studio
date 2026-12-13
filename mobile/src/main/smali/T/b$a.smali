.class public final LT/b$a;
.super Ljava/lang/Object;
.source "DnsFilterMetaImpExEntry.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LT/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "LT/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LT/b$a;",
        "LX3/a;",
        "LT/b;",
        "<init>",
        "()V",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)LT/b;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LT/b$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LT/b$a;->b(Lc4/a;)LT/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)LT/b;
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
    const-string v0, "id"

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    move v3, v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move v3, v1

    .line 23
    :goto_0
    const-string v0, "displayOrder"

    .line 24
    .line 25
    invoke-interface {p1, v0}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    :cond_1
    move v4, v1

    .line 36
    const-string v0, "name"

    .line 37
    .line 38
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    const-string v0, "description"

    .line 43
    .line 44
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    const-string/jumbo v0, "version"

    .line 49
    .line 50
    .line 51
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const-string v1, ""

    .line 56
    .line 57
    if-nez v0, :cond_2

    .line 58
    .line 59
    move-object v7, v1

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    move-object v7, v0

    .line 62
    :goto_1
    const-string v0, "group"

    .line 63
    .line 64
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    const-string v0, "subscriptionUrl"

    .line 69
    .line 70
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v9

    .line 74
    const-string v0, "homepage"

    .line 75
    .line 76
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-nez v0, :cond_3

    .line 81
    .line 82
    move-object v10, v1

    .line 83
    goto :goto_2

    .line 84
    :cond_3
    move-object v10, v0

    .line 85
    :goto_2
    const-string v0, "lastTimeDownloaded"

    .line 86
    .line 87
    invoke-interface {p1, v0}, Lc4/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 94
    .line 95
    .line 96
    move-result-wide v0

    .line 97
    new-instance v2, Ljava/util/Date;

    .line 98
    .line 99
    invoke-direct {v2, v0, v1}, Ljava/util/Date;-><init>(J)V

    .line 100
    .line 101
    .line 102
    move-object v12, v2

    .line 103
    goto :goto_3

    .line 104
    :cond_4
    const/4 v0, 0x0

    .line 105
    move-object v12, v0

    .line 106
    :goto_3
    const-string v0, "enabled"

    .line 107
    .line 108
    invoke-interface {p1, v0}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 109
    .line 110
    .line 111
    move-result-object v13

    .line 112
    const-string v0, "tags"

    .line 113
    .line 114
    sget-object v1, LT/b$a$a;->e:LT/b$a$a;

    .line 115
    .line 116
    invoke-interface {p1, v0, v1}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    if-eqz p1, :cond_5

    .line 121
    .line 122
    invoke-static {p1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    if-eqz p1, :cond_5

    .line 127
    .line 128
    :goto_4
    move-object v11, p1

    .line 129
    goto :goto_5

    .line 130
    :cond_5
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    goto :goto_4

    .line 135
    :goto_5
    new-instance p1, LT/b;

    .line 136
    .line 137
    move-object v2, p1

    .line 138
    invoke-direct/range {v2 .. v13}, LT/b;-><init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/lang/Boolean;)V

    .line 139
    .line 140
    .line 141
    return-object p1
.end method
