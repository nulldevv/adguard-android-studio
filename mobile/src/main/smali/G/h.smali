.class public abstract LG/h;
.super Ljava/lang/Object;
.source "FilteringLogEvents.kt"

# interfaces
.implements LX3/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG/h$a;,
        LG/h$b;,
        LG/h$c;,
        LG/h$d;,
        LG/h$e;,
        LG/h$f;,
        LG/h$g;,
        LG/h$h;,
        LG/h$i;,
        LG/h$j;,
        LG/h$k;,
        LG/h$l;,
        LG/h$m;,
        LG/h$n;,
        LG/h$o;,
        LG/h$p;,
        LG/h$q;,
        LG/h$r;,
        LG/h$s;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u0000 \t2\u00020\u0001:\u0013\n\u000b\u000c\r\t\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\t\u0008\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u0082\u0001\t\u001c\u001d\u001e\u001f !\"#$\u00a8\u0006%"
    }
    d2 = {
        "LG/h;",
        "LX3/b;",
        "<init>",
        "()V",
        "Lc4/b;",
        "view",
        "Le7/E;",
        "serialize",
        "(Lc4/b;)V",
        "e",
        "a",
        "b",
        "c",
        "d",
        "f",
        "g",
        "h",
        "i",
        "j",
        "k",
        "l",
        "m",
        "n",
        "o",
        "p",
        "q",
        "r",
        "s",
        "LG/h$c;",
        "LG/h$d;",
        "LG/h$f;",
        "LG/h$h;",
        "LG/h$k;",
        "LG/h$n;",
        "LG/h$o;",
        "LG/h$r;",
        "LG/h$s;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LG/h$i;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LG/h$i;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LG/h$i;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LG/h;->e:LG/h$i;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LG/h;-><init>()V

    return-void
.end method


# virtual methods
.method public serialize(Lc4/b;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    instance-of v0, p0, LG/h$c;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, LG/h$A;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LG/h$A;-><init>(LG/h;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "blockedByFirewallRequest"

    .line 17
    .line 18
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 19
    .line 20
    .line 21
    goto/16 :goto_0

    .line 22
    .line 23
    :cond_0
    instance-of v0, p0, LG/h$d;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    new-instance v0, LG/h$B;

    .line 28
    .line 29
    invoke-direct {v0, p0}, LG/h$B;-><init>(LG/h;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "blockedByNetworkRuleRequest"

    .line 33
    .line 34
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 35
    .line 36
    .line 37
    goto/16 :goto_0

    .line 38
    .line 39
    :cond_1
    instance-of v0, p0, LG/h$f;

    .line 40
    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    new-instance v0, LG/h$C;

    .line 44
    .line 45
    invoke-direct {v0, p0}, LG/h$C;-><init>(LG/h;)V

    .line 46
    .line 47
    .line 48
    const-string v1, "blockedGQuicRequest"

    .line 49
    .line 50
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 51
    .line 52
    .line 53
    goto/16 :goto_0

    .line 54
    .line 55
    :cond_2
    instance-of v0, p0, LG/h$h;

    .line 56
    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    new-instance v0, LG/h$D;

    .line 60
    .line 61
    invoke-direct {v0, p0}, LG/h$D;-><init>(LG/h;)V

    .line 62
    .line 63
    .line 64
    const-string v1, "bypassedRequest"

    .line 65
    .line 66
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_0

    .line 70
    .line 71
    :cond_3
    instance-of v0, p0, LG/h$s;

    .line 72
    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    new-instance v0, LG/h$E;

    .line 76
    .line 77
    invoke-direct {v0, p0}, LG/h$E;-><init>(LG/h;)V

    .line 78
    .line 79
    .line 80
    const-string/jumbo v1, "whitelistedByNetworkRuleRequest"

    .line 81
    .line 82
    .line 83
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 84
    .line 85
    .line 86
    goto/16 :goto_0

    .line 87
    .line 88
    :cond_4
    instance-of v0, p0, LG/h$g;

    .line 89
    .line 90
    if-eqz v0, :cond_5

    .line 91
    .line 92
    new-instance v0, LG/h$F;

    .line 93
    .line 94
    invoke-direct {v0, p0}, LG/h$F;-><init>(LG/h;)V

    .line 95
    .line 96
    .line 97
    const-string v1, "blockedProxyRequest"

    .line 98
    .line 99
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 100
    .line 101
    .line 102
    goto/16 :goto_0

    .line 103
    .line 104
    :cond_5
    instance-of v0, p0, LG/h$b;

    .line 105
    .line 106
    if-eqz v0, :cond_6

    .line 107
    .line 108
    new-instance v0, LG/h$G;

    .line 109
    .line 110
    invoke-direct {v0, p0}, LG/h$G;-><init>(LG/h;)V

    .line 111
    .line 112
    .line 113
    const-string v1, "allowedProxyRequest"

    .line 114
    .line 115
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 116
    .line 117
    .line 118
    goto/16 :goto_0

    .line 119
    .line 120
    :cond_6
    instance-of v0, p0, LG/h$m;

    .line 121
    .line 122
    if-eqz v0, :cond_7

    .line 123
    .line 124
    new-instance v0, LG/h$H;

    .line 125
    .line 126
    invoke-direct {v0, p0}, LG/h$H;-><init>(LG/h;)V

    .line 127
    .line 128
    .line 129
    const-string v1, "metaModifiedProxyRequest"

    .line 130
    .line 131
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 132
    .line 133
    .line 134
    goto/16 :goto_0

    .line 135
    .line 136
    :cond_7
    instance-of v0, p0, LG/h$j;

    .line 137
    .line 138
    if-eqz v0, :cond_8

    .line 139
    .line 140
    new-instance v0, LG/h$I;

    .line 141
    .line 142
    invoke-direct {v0, p0}, LG/h$I;-><init>(LG/h;)V

    .line 143
    .line 144
    .line 145
    const-string v1, "contentModifiedProxyRequest"

    .line 146
    .line 147
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 148
    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_8
    instance-of v0, p0, LG/h$q;

    .line 152
    .line 153
    if-eqz v0, :cond_9

    .line 154
    .line 155
    new-instance v0, LG/h$t;

    .line 156
    .line 157
    invoke-direct {v0, p0}, LG/h$t;-><init>(LG/h;)V

    .line 158
    .line 159
    .line 160
    const-string v1, "regularProxyRequest"

    .line 161
    .line 162
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_9
    instance-of v0, p0, LG/h$l;

    .line 167
    .line 168
    if-eqz v0, :cond_a

    .line 169
    .line 170
    new-instance v0, LG/h$u;

    .line 171
    .line 172
    invoke-direct {v0, p0}, LG/h$u;-><init>(LG/h;)V

    .line 173
    .line 174
    .line 175
    const-string v1, "failedProxyRequest"

    .line 176
    .line 177
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 178
    .line 179
    .line 180
    goto :goto_0

    .line 181
    :cond_a
    instance-of v0, p0, LG/h$r;

    .line 182
    .line 183
    if-eqz v0, :cond_b

    .line 184
    .line 185
    new-instance v0, LG/h$v;

    .line 186
    .line 187
    invoke-direct {v0, p0}, LG/h$v;-><init>(LG/h;)V

    .line 188
    .line 189
    .line 190
    const-string v1, "removedHtmlElement"

    .line 191
    .line 192
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 193
    .line 194
    .line 195
    goto :goto_0

    .line 196
    :cond_b
    instance-of v0, p0, LG/h$n;

    .line 197
    .line 198
    if-eqz v0, :cond_c

    .line 199
    .line 200
    new-instance v0, LG/h$w;

    .line 201
    .line 202
    invoke-direct {v0, p0}, LG/h$w;-><init>(LG/h;)V

    .line 203
    .line 204
    .line 205
    const-string v1, "modifiedCookie"

    .line 206
    .line 207
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 208
    .line 209
    .line 210
    goto :goto_0

    .line 211
    :cond_c
    instance-of v0, p0, LG/h$e;

    .line 212
    .line 213
    if-eqz v0, :cond_d

    .line 214
    .line 215
    new-instance v0, LG/h$x;

    .line 216
    .line 217
    invoke-direct {v0, p0}, LG/h$x;-><init>(LG/h;)V

    .line 218
    .line 219
    .line 220
    const-string v1, "blockedDnsRequest"

    .line 221
    .line 222
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 223
    .line 224
    .line 225
    goto :goto_0

    .line 226
    :cond_d
    instance-of v0, p0, LG/h$a;

    .line 227
    .line 228
    if-eqz v0, :cond_e

    .line 229
    .line 230
    new-instance v0, LG/h$y;

    .line 231
    .line 232
    invoke-direct {v0, p0}, LG/h$y;-><init>(LG/h;)V

    .line 233
    .line 234
    .line 235
    const-string v1, "allowedDnsRequest"

    .line 236
    .line 237
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 238
    .line 239
    .line 240
    goto :goto_0

    .line 241
    :cond_e
    instance-of v0, p0, LG/h$p;

    .line 242
    .line 243
    if-eqz v0, :cond_f

    .line 244
    .line 245
    new-instance v0, LG/h$z;

    .line 246
    .line 247
    invoke-direct {v0, p0}, LG/h$z;-><init>(LG/h;)V

    .line 248
    .line 249
    .line 250
    const-string v1, "regularDnsRequest"

    .line 251
    .line 252
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 253
    .line 254
    .line 255
    :cond_f
    :goto_0
    return-void
.end method
