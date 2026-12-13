.class public final LC0/b;
.super Landroid/content/BroadcastReceiver;
.source "OrbotSupporter.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC0/b$a;,
        LC0/b$b;,
        LC0/b$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \t2\u00020\u0001:\u0003\u0016\u0014\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ#\u0010\r\u001a\u00020\u00082\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJG\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u000f*\u00020\u000b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00102\u0014\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00120\u0010H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0018R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\u001b\u0010\u001d\u00a8\u0006\u001f"
    }
    d2 = {
        "LC0/b;",
        "Landroid/content/BroadcastReceiver;",
        "Landroid/content/Context;",
        "context",
        "Lp2/e;",
        "bus",
        "<init>",
        "(Landroid/content/Context;Lp2/e;)V",
        "Lm6/E;",
        "d",
        "()V",
        "Landroid/content/Intent;",
        "intent",
        "onReceive",
        "(Landroid/content/Context;Landroid/content/Intent;)V",
        "T",
        "Lkotlin/Function1;",
        "getExtra",
        "",
        "message",
        "b",
        "(Landroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "a",
        "Landroid/content/Context;",
        "Lp2/e;",
        "LC0/b$c;",
        "value",
        "c",
        "LC0/b$c;",
        "(LC0/b$c;)V",
        "orbotState",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final d:LC0/b$a;

.field public static final e:LF2/a;

.field public static f:Ljava/lang/String;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lp2/e;

.field public c:LC0/b$c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LC0/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LC0/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LC0/b;->d:LC0/b$a;

    .line 8
    .line 9
    new-instance v0, LF2/a;

    .line 10
    .line 11
    sget-object v1, LF2/q;->a:LF2/q;

    .line 12
    .line 13
    const-class v2, LC0/b;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LF2/a;-><init>(LF2/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LC0/b;->e:LF2/a;

    .line 27
    .line 28
    const-string v0, "STARTS_DISABLED"

    .line 29
    .line 30
    sput-object v0, LC0/b;->f:Ljava/lang/String;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lp2/e;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bus"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LC0/b;->a:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, LC0/b;->b:Lp2/e;

    .line 17
    .line 18
    sget-object p2, LC0/b$c;->Started:LC0/b$c;

    .line 19
    .line 20
    iput-object p2, p0, LC0/b;->c:LC0/b$c;

    .line 21
    .line 22
    new-instance p2, Landroid/content/IntentFilter;

    .line 23
    .line 24
    const-string v0, "org.torproject.android.intent.action.STATUS"

    .line 25
    .line 26
    invoke-direct {p2, v0}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    invoke-static {p1, p0, p2, v0}, LB2/i;->a(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Z)V

    .line 31
    .line 32
    .line 33
    sget-object p1, LC0/b;->e:LF2/a;

    .line 34
    .line 35
    const-string p2, "OrbotSupporter is initialized"

    .line 36
    .line 37
    invoke-virtual {p1, p2}, LF2/a;->info(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public static final synthetic a()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LC0/b;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final b(Landroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/content/Intent;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/content/Intent;",
            "+TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/String;",
            ">;)TT;"
        }
    .end annotation

    .line 1
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object p2, LC0/b;->e:LF2/a;

    .line 6
    .line 7
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    check-cast p3, Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p2, p3}, LF2/a;->debug(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object p1
.end method

.method public final c(LC0/b$c;)V
    .locals 2

    .line 1
    iput-object p1, p0, LC0/b;->c:LC0/b$c;

    .line 2
    .line 3
    iget-object v0, p0, LC0/b;->b:Lp2/e;

    .line 4
    .line 5
    const-class v1, LC0/b$c;

    .line 6
    .line 7
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v0, v1, p1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final d()V
    .locals 4

    .line 1
    iget-object v0, p0, LC0/b;->a:Landroid/content/Context;

    .line 2
    .line 3
    new-instance v1, Landroid/content/Intent;

    .line 4
    .line 5
    const-string v2, "org.torproject.android.intent.action.START"

    .line 6
    .line 7
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "org.torproject.android"

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-object v2, p0, LC0/b;->a:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const-string v3, "org.torproject.android.intent.extra.PACKAGE_NAME"

    .line 23
    .line 24
    invoke-virtual {v1, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 12

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto/16 :goto_1

    .line 6
    .line 7
    :cond_0
    sget-object p1, LC0/b;->e:LF2/a;

    .line 8
    .line 9
    const-string v0, "Start handling intent..."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, LF2/a;->info(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, LC0/b$h;->e:LC0/b$h;

    .line 15
    .line 16
    sget-object v1, LC0/b$i;->e:LC0/b$i;

    .line 17
    .line 18
    invoke-virtual {p0, p2, v0, v1}, LC0/b;->b(Landroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    move-object v3, v0

    .line 23
    check-cast v3, Ljava/lang/String;

    .line 24
    .line 25
    sget-object v0, LC0/b$j;->e:LC0/b$j;

    .line 26
    .line 27
    sget-object v1, LC0/b$k;->e:LC0/b$k;

    .line 28
    .line 29
    invoke-virtual {p0, p2, v0, v1}, LC0/b;->b(Landroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    move-object v4, v0

    .line 34
    check-cast v4, Ljava/lang/Integer;

    .line 35
    .line 36
    sget-object v0, LC0/b$d;->e:LC0/b$d;

    .line 37
    .line 38
    sget-object v1, LC0/b$e;->e:LC0/b$e;

    .line 39
    .line 40
    invoke-virtual {p0, p2, v0, v1}, LC0/b;->b(Landroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    move-object v7, v0

    .line 45
    check-cast v7, Ljava/lang/String;

    .line 46
    .line 47
    sget-object v0, LC0/b$f;->e:LC0/b$f;

    .line 48
    .line 49
    sget-object v1, LC0/b$g;->e:LC0/b$g;

    .line 50
    .line 51
    invoke-virtual {p0, p2, v0, v1}, LC0/b;->b(Landroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    move-object v8, v0

    .line 56
    check-cast v8, Ljava/lang/Integer;

    .line 57
    .line 58
    sget-object v0, LC0/b$l;->e:LC0/b$l;

    .line 59
    .line 60
    sget-object v1, LC0/b$m;->e:LC0/b$m;

    .line 61
    .line 62
    invoke-virtual {p0, p2, v0, v1}, LC0/b;->b(Landroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    check-cast p2, Ljava/lang/String;

    .line 67
    .line 68
    const-class v0, LC0/b$b;

    .line 69
    .line 70
    if-eqz v3, :cond_1

    .line 71
    .line 72
    if-eqz v4, :cond_1

    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-lez v1, :cond_1

    .line 79
    .line 80
    iget-object v8, p0, LC0/b;->b:Lp2/e;

    .line 81
    .line 82
    new-instance v9, LC0/b$b;

    .line 83
    .line 84
    sget-object v2, Lcom/adguard/corelibs/network/OutboundProxyMode;->SOCKS5:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 85
    .line 86
    const/16 v6, 0x8

    .line 87
    .line 88
    const/4 v7, 0x0

    .line 89
    const/4 v5, 0x0

    .line 90
    move-object v1, v9

    .line 91
    invoke-direct/range {v1 .. v7}, LC0/b$b;-><init>(Lcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/Integer;ZILkotlin/jvm/internal/h;)V

    .line 92
    .line 93
    .line 94
    invoke-static {v0}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-interface {v8, v0, v9}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_1
    if-eqz v7, :cond_2

    .line 103
    .line 104
    if-eqz v8, :cond_2

    .line 105
    .line 106
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-lez v1, :cond_2

    .line 111
    .line 112
    iget-object v1, p0, LC0/b;->b:Lp2/e;

    .line 113
    .line 114
    new-instance v2, LC0/b$b;

    .line 115
    .line 116
    sget-object v6, Lcom/adguard/corelibs/network/OutboundProxyMode;->HTTP_CONNECT:Lcom/adguard/corelibs/network/OutboundProxyMode;

    .line 117
    .line 118
    const/16 v10, 0x8

    .line 119
    .line 120
    const/4 v11, 0x0

    .line 121
    const/4 v9, 0x0

    .line 122
    move-object v5, v2

    .line 123
    invoke-direct/range {v5 .. v11}, LC0/b$b;-><init>(Lcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/Integer;ZILkotlin/jvm/internal/h;)V

    .line 124
    .line 125
    .line 126
    invoke-static {v0}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-interface {v1, v0, v2}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_2
    sget-object v1, LC0/b$c;->Unavailable:LC0/b$c;

    .line 135
    .line 136
    invoke-virtual {v1}, LC0/b$c;->getStatus()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-eqz v1, :cond_3

    .line 145
    .line 146
    iget-object v1, p0, LC0/b;->b:Lp2/e;

    .line 147
    .line 148
    new-instance v2, LC0/b$b;

    .line 149
    .line 150
    const/4 v3, 0x0

    .line 151
    const/4 v4, 0x0

    .line 152
    invoke-direct {v2, v4, v4, v4, v3}, LC0/b$b;-><init>(Lcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/Integer;Z)V

    .line 153
    .line 154
    .line 155
    invoke-static {v0}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-interface {v1, v0, v2}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    :cond_3
    :goto_0
    sget-object v0, LC0/b$c;->Companion:LC0/b$c$a;

    .line 163
    .line 164
    invoke-virtual {v0, p2}, LC0/b$c$a;->a(Ljava/lang/String;)LC0/b$c;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    if-eqz v0, :cond_4

    .line 169
    .line 170
    invoke-virtual {p0, v0}, LC0/b;->c(LC0/b$c;)V

    .line 171
    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    const-string v1, "Status is not valid: "

    .line 180
    .line 181
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p2

    .line 191
    invoke-virtual {p1, p2}, LF2/a;->debug(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    :cond_5
    :goto_1
    return-void
.end method
