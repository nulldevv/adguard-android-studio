.class public final LG/h$v;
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
    iput-object p1, p0, LG/h$v;->e:LG/h;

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
    iget-object v0, p0, LG/h$v;->e:LG/h;

    .line 8
    .line 9
    check-cast v0, LG/h$r;

    .line 10
    .line 11
    invoke-virtual {v0}, LG/h$r;->g()Ljava/lang/String;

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
    iget-object v0, p0, LG/h$v;->e:LG/h;

    .line 21
    .line 22
    check-cast v0, LG/h$r;

    .line 23
    .line 24
    invoke-virtual {v0}, LG/h$r;->f()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "htmlElementName"

    .line 29
    .line 30
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, LG/h$v;->e:LG/h;

    .line 34
    .line 35
    check-cast v0, LG/h$r;

    .line 36
    .line 37
    invoke-virtual {v0}, LG/h$r;->e()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v1, "htmlElement"

    .line 42
    .line 43
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sget-object v0, LG/h;->e:LG/h$i;

    .line 47
    .line 48
    iget-object v1, p0, LG/h$v;->e:LG/h;

    .line 49
    .line 50
    check-cast v1, LG/h$r;

    .line 51
    .line 52
    invoke-virtual {v1}, LG/h$r;->a()Lcom/adguard/filter/NativeFilterRule;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const-string v2, "appliedRule"

    .line 57
    .line 58
    invoke-static {v0, p1, v2, v1}, LG/h$i;->i(LG/h$i;Lc4/b;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, LG/h$v;->e:LG/h;

    .line 62
    .line 63
    check-cast v0, LG/h$r;

    .line 64
    .line 65
    invoke-virtual {v0}, LG/h$r;->b()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-eqz v0, :cond_0

    .line 70
    .line 71
    const-string v1, "blockedUrl"

    .line 72
    .line 73
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_0
    iget-object v0, p0, LG/h$v;->e:LG/h;

    .line 77
    .line 78
    check-cast v0, LG/h$r;

    .line 79
    .line 80
    invoke-virtual {v0}, LG/h$r;->i()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    if-eqz v0, :cond_1

    .line 85
    .line 86
    const-string v1, "requestUrl"

    .line 87
    .line 88
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    :cond_1
    iget-object v0, p0, LG/h$v;->e:LG/h;

    .line 92
    .line 93
    check-cast v0, LG/h$r;

    .line 94
    .line 95
    invoke-virtual {v0}, LG/h$r;->h()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    if-eqz v0, :cond_2

    .line 100
    .line 101
    const-string v1, "referrerUrl"

    .line 102
    .line 103
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :cond_2
    iget-object v0, p0, LG/h$v;->e:LG/h;

    .line 107
    .line 108
    check-cast v0, LG/h$r;

    .line 109
    .line 110
    invoke-virtual {v0}, LG/h$r;->d()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    if-eqz v0, :cond_3

    .line 115
    .line 116
    const-string v1, "domain"

    .line 117
    .line 118
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    :cond_3
    iget-object v0, p0, LG/h$v;->e:LG/h;

    .line 122
    .line 123
    check-cast v0, LG/h$r;

    .line 124
    .line 125
    invoke-virtual {v0}, LG/h$r;->c()J

    .line 126
    .line 127
    .line 128
    move-result-wide v0

    .line 129
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    const-string v1, "creationTime"

    .line 134
    .line 135
    invoke-interface {p1, v1, v0}, Lc4/b;->f(Ljava/lang/String;Ljava/lang/Long;)V

    .line 136
    .line 137
    .line 138
    iget-object v0, p0, LG/h$v;->e:LG/h;

    .line 139
    .line 140
    check-cast v0, LG/h$r;

    .line 141
    .line 142
    invoke-virtual {v0}, LG/h$r;->j()Ljava/util/EnumSet;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    if-nez v0, :cond_4

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_4
    invoke-static {v0}, Lf7/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    sget-object v1, LG/h$v$a;->e:LG/h$v$a;

    .line 154
    .line 155
    const-string v2, "resourceTypes"

    .line 156
    .line 157
    invoke-interface {p1, v2, v0, v1}, Lc4/b;->h(Ljava/lang/String;Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)V

    .line 158
    .line 159
    .line 160
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lc4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG/h$v;->a(Lc4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
