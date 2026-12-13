.class public abstract LK1/a;
.super Ljava/lang/Object;
.source "FilteringLogEvent_N92_fabac9d7.kt"

# interfaces
.implements LX3/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK1/a$a;,
        LK1/a$b;,
        LK1/a$c;,
        LK1/a$d;,
        LK1/a$e;,
        LK1/a$f;,
        LK1/a$g;,
        LK1/a$h;,
        LK1/a$i;,
        LK1/a$j;,
        LK1/a$k;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u0000 \t2\u00020\u0001:\u000b\n\u000b\u000c\r\t\u000e\u000f\u0010\u0011\u0012\u0013B\t\u0008\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u0082\u0001\n\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u00a8\u0006\u001e"
    }
    d2 = {
        "LK1/a;",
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
        "LK1/a$a;",
        "LK1/a$b;",
        "LK1/a$c;",
        "LK1/a$d;",
        "LK1/a$e;",
        "LK1/a$g;",
        "LK1/a$h;",
        "LK1/a$i;",
        "LK1/a$j;",
        "LK1/a$k;",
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
.field public static final e:LK1/a$f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LK1/a$f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LK1/a$f;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LK1/a;->e:LK1/a$f;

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
    invoke-direct {p0}, LK1/a;-><init>()V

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
    instance-of v0, p0, LK1/a$a;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, LK1/a$m;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LK1/a$m;-><init>(LK1/a;)V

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
    instance-of v0, p0, LK1/a$b;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    new-instance v0, LK1/a$n;

    .line 28
    .line 29
    invoke-direct {v0, p0}, LK1/a$n;-><init>(LK1/a;)V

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
    instance-of v0, p0, LK1/a$c;

    .line 40
    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    new-instance v0, LK1/a$o;

    .line 44
    .line 45
    invoke-direct {v0, p0}, LK1/a$o;-><init>(LK1/a;)V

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
    goto :goto_0

    .line 54
    :cond_2
    instance-of v0, p0, LK1/a$d;

    .line 55
    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    new-instance v0, LK1/a$p;

    .line 59
    .line 60
    invoke-direct {v0, p0}, LK1/a$p;-><init>(LK1/a;)V

    .line 61
    .line 62
    .line 63
    const-string v1, "blockedStunRequest"

    .line 64
    .line 65
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    instance-of v0, p0, LK1/a$e;

    .line 70
    .line 71
    if-eqz v0, :cond_4

    .line 72
    .line 73
    new-instance v0, LK1/a$q;

    .line 74
    .line 75
    invoke-direct {v0, p0}, LK1/a$q;-><init>(LK1/a;)V

    .line 76
    .line 77
    .line 78
    const-string v1, "bypassedRequest"

    .line 79
    .line 80
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    instance-of v0, p0, LK1/a$k;

    .line 85
    .line 86
    if-eqz v0, :cond_5

    .line 87
    .line 88
    new-instance v0, LK1/a$r;

    .line 89
    .line 90
    invoke-direct {v0, p0}, LK1/a$r;-><init>(LK1/a;)V

    .line 91
    .line 92
    .line 93
    const-string/jumbo v1, "whitelistedByNetworkRuleRequest"

    .line 94
    .line 95
    .line 96
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_5
    instance-of v0, p0, LK1/a$i;

    .line 101
    .line 102
    if-eqz v0, :cond_6

    .line 103
    .line 104
    new-instance v0, LK1/a$s;

    .line 105
    .line 106
    invoke-direct {v0, p0}, LK1/a$s;-><init>(LK1/a;)V

    .line 107
    .line 108
    .line 109
    const-string v1, "processedProxyRequest"

    .line 110
    .line 111
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_6
    instance-of v0, p0, LK1/a$j;

    .line 116
    .line 117
    if-eqz v0, :cond_7

    .line 118
    .line 119
    new-instance v0, LK1/a$t;

    .line 120
    .line 121
    invoke-direct {v0, p0}, LK1/a$t;-><init>(LK1/a;)V

    .line 122
    .line 123
    .line 124
    const-string v1, "removedHtmlElement"

    .line 125
    .line 126
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_7
    instance-of v0, p0, LK1/a$h;

    .line 131
    .line 132
    if-eqz v0, :cond_8

    .line 133
    .line 134
    new-instance v0, LK1/a$u;

    .line 135
    .line 136
    invoke-direct {v0, p0}, LK1/a$u;-><init>(LK1/a;)V

    .line 137
    .line 138
    .line 139
    const-string v1, "modifiedCookie"

    .line 140
    .line 141
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 142
    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_8
    instance-of v0, p0, LK1/a$g;

    .line 146
    .line 147
    if-eqz v0, :cond_9

    .line 148
    .line 149
    new-instance v0, LK1/a$l;

    .line 150
    .line 151
    invoke-direct {v0, p0}, LK1/a$l;-><init>(LK1/a;)V

    .line 152
    .line 153
    .line 154
    const-string v1, "dnsRequest"

    .line 155
    .line 156
    invoke-interface {p1, v1, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 157
    .line 158
    .line 159
    :cond_9
    :goto_0
    return-void
.end method
