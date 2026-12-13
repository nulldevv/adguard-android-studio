.class public final LE/h$w;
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
    iput-object p1, p0, LE/h$w;->e:LE/h;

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
    iget-object v0, p0, LE/h$w;->e:LE/h;

    .line 8
    .line 9
    check-cast v0, LE/h$n;

    .line 10
    .line 11
    invoke-virtual {v0}, LE/h$n;->h()Ljava/lang/String;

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
    iget-object v0, p0, LE/h$w;->e:LE/h;

    .line 21
    .line 22
    check-cast v0, LE/h$n;

    .line 23
    .line 24
    invoke-virtual {v0}, LE/h$n;->k()Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    const-string/jumbo v1, "source"

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {p1, v1, v0}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object v0, p0, LE/h$w;->e:LE/h;

    .line 41
    .line 42
    check-cast v0, LE/h$n;

    .line 43
    .line 44
    invoke-virtual {v0}, LE/h$n;->g()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v1, "originalCookieValue"

    .line 49
    .line 50
    invoke-interface {p1, v1, v0}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, LE/h$w;->e:LE/h;

    .line 54
    .line 55
    check-cast v0, LE/h$n;

    .line 56
    .line 57
    invoke-virtual {v0}, LE/h$n;->f()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v1, "originalCookieName"

    .line 62
    .line 63
    invoke-interface {p1, v1, v0}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, LE/h$w;->e:LE/h;

    .line 67
    .line 68
    check-cast v0, LE/h$n;

    .line 69
    .line 70
    invoke-virtual {v0}, LE/h$n;->e()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v1, "modifiedCookieValue"

    .line 75
    .line 76
    invoke-interface {p1, v1, v0}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, LE/h$w;->e:LE/h;

    .line 80
    .line 81
    check-cast v0, LE/h$n;

    .line 82
    .line 83
    invoke-virtual {v0}, LE/h$n;->d()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const-string v1, "modifiedCookieName"

    .line 88
    .line 89
    invoke-interface {p1, v1, v0}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    sget-object v0, LE/h;->e:LE/h$i;

    .line 93
    .line 94
    iget-object v1, p0, LE/h$w;->e:LE/h;

    .line 95
    .line 96
    check-cast v1, LE/h$n;

    .line 97
    .line 98
    invoke-virtual {v1}, LE/h$n;->a()[Lcom/adguard/filter/NativeFilterRule;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    const-string v2, "appliedRules"

    .line 103
    .line 104
    invoke-static {v0, p1, v2, v1}, LE/h$i;->j(LE/h$i;Lf3/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, LE/h$w;->e:LE/h;

    .line 108
    .line 109
    check-cast v0, LE/h$n;

    .line 110
    .line 111
    invoke-virtual {v0}, LE/h$n;->j()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    if-eqz v0, :cond_1

    .line 116
    .line 117
    const-string v1, "requestUrl"

    .line 118
    .line 119
    invoke-interface {p1, v1, v0}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    :cond_1
    iget-object v0, p0, LE/h$w;->e:LE/h;

    .line 123
    .line 124
    check-cast v0, LE/h$n;

    .line 125
    .line 126
    invoke-virtual {v0}, LE/h$n;->i()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    if-eqz v0, :cond_2

    .line 131
    .line 132
    const-string v1, "referrerUrl"

    .line 133
    .line 134
    invoke-interface {p1, v1, v0}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    :cond_2
    iget-object v0, p0, LE/h$w;->e:LE/h;

    .line 138
    .line 139
    check-cast v0, LE/h$n;

    .line 140
    .line 141
    invoke-virtual {v0}, LE/h$n;->c()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    if-eqz v0, :cond_3

    .line 146
    .line 147
    const-string v1, "domain"

    .line 148
    .line 149
    invoke-interface {p1, v1, v0}, Lf3/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    :cond_3
    iget-object v0, p0, LE/h$w;->e:LE/h;

    .line 153
    .line 154
    check-cast v0, LE/h$n;

    .line 155
    .line 156
    invoke-virtual {v0}, LE/h$n;->b()J

    .line 157
    .line 158
    .line 159
    move-result-wide v0

    .line 160
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    const-string v1, "creationTime"

    .line 165
    .line 166
    invoke-interface {p1, v1, v0}, Lf3/b;->c(Ljava/lang/String;Ljava/lang/Long;)V

    .line 167
    .line 168
    .line 169
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lf3/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE/h$w;->a(Lf3/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
