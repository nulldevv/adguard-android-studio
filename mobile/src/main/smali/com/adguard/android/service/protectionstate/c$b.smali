.class public final Lcom/adguard/android/service/protectionstate/c$b;
.super Ljava/lang/Object;
.source "State.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/service/protectionstate/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static a(Lcom/adguard/android/service/protectionstate/c;Lc4/b;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    instance-of v0, p0, Lcom/adguard/android/service/protectionstate/c$h;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-string p0, "Starting"

    .line 12
    .line 13
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$b$a;->e:Lcom/adguard/android/service/protectionstate/c$b$a;

    .line 14
    .line 15
    invoke-interface {p1, p0, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    instance-of v0, p0, Lcom/adguard/android/service/protectionstate/c$g;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    const-string p0, "Started"

    .line 24
    .line 25
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$b$b;->e:Lcom/adguard/android/service/protectionstate/c$b$b;

    .line 26
    .line 27
    invoke-interface {p1, p0, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    instance-of v0, p0, Lcom/adguard/android/service/protectionstate/c$i;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    const-string p0, "Stopped"

    .line 36
    .line 37
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$b$c;->e:Lcom/adguard/android/service/protectionstate/c$b$c;

    .line 38
    .line 39
    invoke-interface {p1, p0, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    instance-of v0, p0, Lcom/adguard/android/service/protectionstate/c$c;

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    const-string p0, "Paused"

    .line 48
    .line 49
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$b$d;->e:Lcom/adguard/android/service/protectionstate/c$b$d;

    .line 50
    .line 51
    invoke-interface {p1, p0, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    instance-of v0, p0, Lcom/adguard/android/service/protectionstate/c$e;

    .line 56
    .line 57
    if-eqz v0, :cond_4

    .line 58
    .line 59
    new-instance v0, Lcom/adguard/android/service/protectionstate/c$b$e;

    .line 60
    .line 61
    invoke-direct {v0, p0}, Lcom/adguard/android/service/protectionstate/c$b$e;-><init>(Lcom/adguard/android/service/protectionstate/c;)V

    .line 62
    .line 63
    .line 64
    const-string p0, "PausedTimer"

    .line 65
    .line 66
    invoke-interface {p1, p0, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    instance-of v0, p0, Lcom/adguard/android/service/protectionstate/c$d;

    .line 71
    .line 72
    if-eqz v0, :cond_5

    .line 73
    .line 74
    const-string p0, "PausedByThirdPartyVpn"

    .line 75
    .line 76
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$b$f;->e:Lcom/adguard/android/service/protectionstate/c$b$f;

    .line 77
    .line 78
    invoke-interface {p1, p0, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_5
    instance-of p0, p0, Lcom/adguard/android/service/protectionstate/c$f;

    .line 83
    .line 84
    if-eqz p0, :cond_6

    .line 85
    .line 86
    const-string p0, "Restarting"

    .line 87
    .line 88
    sget-object v0, Lcom/adguard/android/service/protectionstate/c$b$g;->e:Lcom/adguard/android/service/protectionstate/c$b$g;

    .line 89
    .line 90
    invoke-interface {p1, p0, v0}, Lc4/b;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 91
    .line 92
    .line 93
    :goto_0
    return-void

    .line 94
    :cond_6
    new-instance p0, Le7/l;

    .line 95
    .line 96
    invoke-direct {p0}, Le7/l;-><init>()V

    .line 97
    .line 98
    .line 99
    throw p0
.end method
