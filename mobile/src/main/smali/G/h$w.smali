.class public final LG/h$w;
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
    iput-object p1, p0, LG/h$w;->e:LG/h;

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
    iget-object v0, p0, LG/h$w;->e:LG/h;

    .line 8
    .line 9
    check-cast v0, LG/h$n;

    .line 10
    .line 11
    invoke-virtual {v0}, LG/h$n;->j()Ljava/lang/String;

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
    iget-object v0, p0, LG/h$w;->e:LG/h;

    .line 21
    .line 22
    check-cast v0, LG/h$n;

    .line 23
    .line 24
    invoke-virtual {v0}, LG/h$n;->m()Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    const-string v1, "source"

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object v0, p0, LG/h$w;->e:LG/h;

    .line 40
    .line 41
    check-cast v0, LG/h$n;

    .line 42
    .line 43
    invoke-virtual {v0}, LG/h$n;->i()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v1, "originalCookieValue"

    .line 48
    .line 49
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, LG/h$w;->e:LG/h;

    .line 53
    .line 54
    check-cast v0, LG/h$n;

    .line 55
    .line 56
    invoke-virtual {v0}, LG/h$n;->h()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const-string v1, "originalCookieName"

    .line 61
    .line 62
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, LG/h$w;->e:LG/h;

    .line 66
    .line 67
    check-cast v0, LG/h$n;

    .line 68
    .line 69
    invoke-virtual {v0}, LG/h$n;->g()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const-string v1, "modifiedCookieValue"

    .line 74
    .line 75
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, LG/h$w;->e:LG/h;

    .line 79
    .line 80
    check-cast v0, LG/h$n;

    .line 81
    .line 82
    invoke-virtual {v0}, LG/h$n;->f()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const-string v1, "modifiedCookieName"

    .line 87
    .line 88
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    sget-object v0, LG/h;->e:LG/h$i;

    .line 92
    .line 93
    iget-object v1, p0, LG/h$w;->e:LG/h;

    .line 94
    .line 95
    check-cast v1, LG/h$n;

    .line 96
    .line 97
    invoke-virtual {v1}, LG/h$n;->c()[Lcom/adguard/filter/NativeFilterRule;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    const-string v2, "appliedRules"

    .line 102
    .line 103
    invoke-static {v0, p1, v2, v1}, LG/h$i;->j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, LG/h$w;->e:LG/h;

    .line 107
    .line 108
    check-cast v0, LG/h$n;

    .line 109
    .line 110
    invoke-virtual {v0}, LG/h$n;->l()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    if-eqz v0, :cond_1

    .line 115
    .line 116
    const-string v1, "requestUrl"

    .line 117
    .line 118
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    :cond_1
    iget-object v0, p0, LG/h$w;->e:LG/h;

    .line 122
    .line 123
    check-cast v0, LG/h$n;

    .line 124
    .line 125
    invoke-virtual {v0}, LG/h$n;->k()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    if-eqz v0, :cond_2

    .line 130
    .line 131
    const-string v1, "referrerUrl"

    .line 132
    .line 133
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    :cond_2
    iget-object v0, p0, LG/h$w;->e:LG/h;

    .line 137
    .line 138
    check-cast v0, LG/h$n;

    .line 139
    .line 140
    invoke-virtual {v0}, LG/h$n;->e()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    if-eqz v0, :cond_3

    .line 145
    .line 146
    const-string v1, "domain"

    .line 147
    .line 148
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    :cond_3
    iget-object v0, p0, LG/h$w;->e:LG/h;

    .line 152
    .line 153
    check-cast v0, LG/h$n;

    .line 154
    .line 155
    invoke-virtual {v0}, LG/h$n;->d()J

    .line 156
    .line 157
    .line 158
    move-result-wide v0

    .line 159
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    const-string v1, "creationTime"

    .line 164
    .line 165
    invoke-interface {p1, v1, v0}, Lc4/b;->f(Ljava/lang/String;Ljava/lang/Long;)V

    .line 166
    .line 167
    .line 168
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lc4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG/h$w;->a(Lc4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
