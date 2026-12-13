.class public final LN0/g$G0;
.super Lkotlin/jvm/internal/r;
.source "ProtectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN0/g;->b(Ly4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN0/g$G0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lr2/i;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lr2/i;",
        "it",
        "",
        "a",
        "(Lr2/i;)Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LN0/g;


# direct methods
.method public constructor <init>(LN0/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN0/g$G0;->e:LN0/g;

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
.method public final a(Lr2/i;)Ljava/lang/Boolean;
    .locals 7

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LN0/g$G0;->e:LN0/g;

    .line 7
    .line 8
    invoke-static {p1}, LN0/g;->o(LN0/g;)LN0/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, LN0/g$G0;->e:LN0/g;

    .line 15
    .line 16
    sget-object v0, LN0/i$b;->ConfigurationIsNull:LN0/i$b;

    .line 17
    .line 18
    invoke-static {p1, v0}, LN0/g;->e(LN0/g;LN0/i$b;)V

    .line 19
    .line 20
    .line 21
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    invoke-virtual {p1}, LN0/a;->p()LC0/d$b;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, LC0/d$b;->a()LC0/d$b$a;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0}, LC0/d$b$a;->a()LC0/c;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-virtual {v0}, LC0/c;->h()LC0/c$a;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {v0}, LC0/c$a;->e()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 v0, 0x0

    .line 56
    :goto_0
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 57
    .line 58
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    const/4 v2, 0x0

    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    iget-object p1, p0, LN0/g$G0;->e:LN0/g;

    .line 66
    .line 67
    new-instance v0, Lcom/adguard/corelibs/network/FakeDns;

    .line 68
    .line 69
    invoke-direct {v0, v2}, Lcom/adguard/corelibs/network/FakeDns;-><init>(I)V

    .line 70
    .line 71
    .line 72
    invoke-static {p1, v0}, LN0/g;->W(LN0/g;Lcom/adguard/corelibs/network/FakeDns;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, LN0/g$G0;->e:LN0/g;

    .line 76
    .line 77
    invoke-static {p1}, LN0/g;->s(LN0/g;)Lcom/adguard/corelibs/network/FakeDns;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {p1}, Lcom/adguard/corelibs/proxy/ProxyUtils;->setFakeDnsForOutboundProxy(Lcom/adguard/corelibs/network/FakeDns;)V

    .line 82
    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_2
    invoke-virtual {p1}, LN0/a;->l()Lw/b$d;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    if-nez v0, :cond_3

    .line 90
    .line 91
    return-object v1

    .line 92
    :cond_3
    iget-object v3, p0, LN0/g$G0;->e:LN0/g;

    .line 93
    .line 94
    invoke-static {v3, p1, v0}, LN0/g;->Y(LN0/g;LN0/a;Lw/b$d;)Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-nez v3, :cond_4

    .line 99
    .line 100
    iget-object p1, p0, LN0/g$G0;->e:LN0/g;

    .line 101
    .line 102
    sget-object v0, LN0/i$b;->DnsProxyNotStarted:LN0/i$b;

    .line 103
    .line 104
    invoke-static {p1, v0}, LN0/g;->e(LN0/g;LN0/i$b;)V

    .line 105
    .line 106
    .line 107
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 108
    .line 109
    return-object p1

    .line 110
    :cond_4
    invoke-virtual {p1}, LN0/a;->o()LH/g$c;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    if-nez v3, :cond_5

    .line 115
    .line 116
    return-object v1

    .line 117
    :cond_5
    iget-object v4, p0, LN0/g$G0;->e:LN0/g;

    .line 118
    .line 119
    invoke-static {v4}, LN0/g;->r(LN0/g;)LP0/d;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    if-nez v4, :cond_6

    .line 124
    .line 125
    iget-object p1, p0, LN0/g$G0;->e:LN0/g;

    .line 126
    .line 127
    sget-object v0, LN0/i$b;->DnsProxyIsNull:LN0/i$b;

    .line 128
    .line 129
    invoke-static {p1, v0}, LN0/g;->e(LN0/g;LN0/i$b;)V

    .line 130
    .line 131
    .line 132
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 133
    .line 134
    return-object p1

    .line 135
    :cond_6
    invoke-virtual {v4}, LP0/d;->o()I

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 140
    .line 141
    .line 142
    move-result-object v5

    .line 143
    invoke-virtual {p1, v5}, LN0/a;->v(Ljava/lang/Integer;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0}, Lw/b$d;->u()Z

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-eqz v5, :cond_9

    .line 151
    .line 152
    invoke-virtual {v0}, Lw/b$d;->v()Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    sget-object v6, LN0/g$G0$a;->a:[I

    .line 157
    .line 158
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    aget v5, v6, v5

    .line 163
    .line 164
    const/4 v6, 0x1

    .line 165
    if-eq v5, v6, :cond_8

    .line 166
    .line 167
    const/4 v2, 0x2

    .line 168
    if-ne v5, v2, :cond_7

    .line 169
    .line 170
    invoke-virtual {v4}, LP0/d;->o()I

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    goto :goto_1

    .line 179
    :cond_7
    new-instance p1, Lm6/l;

    .line 180
    .line 181
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 182
    .line 183
    .line 184
    throw p1

    .line 185
    :cond_8
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    :goto_1
    invoke-virtual {p1, v2}, LN0/a;->x(Ljava/lang/Integer;)V

    .line 190
    .line 191
    .line 192
    :cond_9
    invoke-virtual {v3}, LH/g$c;->a()Z

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    if-eqz v2, :cond_b

    .line 197
    .line 198
    invoke-virtual {v0}, Lw/b$d;->c()Z

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    if-eqz v0, :cond_a

    .line 203
    .line 204
    invoke-virtual {v4}, LP0/d;->m()I

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    :goto_2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    goto :goto_3

    .line 213
    :cond_a
    invoke-virtual {v4}, LP0/d;->o()I

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    goto :goto_2

    .line 218
    :goto_3
    invoke-virtual {p1, v0}, LN0/a;->w(Ljava/lang/Integer;)V

    .line 219
    .line 220
    .line 221
    :cond_b
    return-object v1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lr2/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN0/g$G0;->a(Lr2/i;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
