.class public final Lcom/adguard/android/service/WatchdogService$a;
.super Ljava/lang/Object;
.source "WatchdogService.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/service/WatchdogService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/service/WatchdogService$a$c;,
        Lcom/adguard/android/service/WatchdogService$a$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u00002\u00020\u0001:\u0001\u000fB\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u001d\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/adguard/android/service/WatchdogService$a;",
        "",
        "Landroid/content/Context;",
        "context",
        "LT0/g;",
        "protectionManager",
        "La1/a;",
        "settingsManager",
        "Lm3/e;",
        "bus",
        "<init>",
        "(Landroid/content/Context;LT0/g;La1/a;Lm3/e;)V",
        "LT0/i;",
        "state",
        "Le7/E;",
        "c",
        "(LT0/i;)V",
        "Le4/b;",
        "event",
        "d",
        "(Le4/b;)V",
        "Lcom/adguard/android/service/WatchdogService$a$c;",
        "action",
        "e",
        "(Lcom/adguard/android/service/WatchdogService$a$c;)V",
        "a",
        "Landroid/content/Context;",
        "b",
        "LT0/g;",
        "La1/a;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LT0/g;

.field public final c:La1/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;LT0/g;La1/a;Lm3/e;)V
    .locals 12

    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p1

    .line 3
    move-object v2, p2

    .line 4
    move-object v3, p3

    .line 5
    const-string v4, "context"

    .line 6
    .line 7
    invoke-static {p1, v4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v4, "protectionManager"

    .line 11
    .line 12
    invoke-static {p2, v4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v4, "settingsManager"

    .line 16
    .line 17
    invoke-static {p3, v4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v4, "bus"

    .line 21
    .line 22
    move-object/from16 v11, p4

    .line 23
    .line 24
    invoke-static {v11, v4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v1, v0, Lcom/adguard/android/service/WatchdogService$a;->a:Landroid/content/Context;

    .line 31
    .line 32
    iput-object v2, v0, Lcom/adguard/android/service/WatchdogService$a;->b:LT0/g;

    .line 33
    .line 34
    iput-object v3, v0, Lcom/adguard/android/service/WatchdogService$a;->c:La1/a;

    .line 35
    .line 36
    new-instance v10, Lcom/adguard/android/service/WatchdogService$a$a;

    .line 37
    .line 38
    invoke-direct {v10, p0}, Lcom/adguard/android/service/WatchdogService$a$a;-><init>(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    const-class v1, LT0/i;

    .line 42
    .line 43
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    const/4 v7, 0x0

    .line 48
    const/4 v8, 0x0

    .line 49
    const/4 v9, 0x1

    .line 50
    move-object/from16 v5, p4

    .line 51
    .line 52
    invoke-interface/range {v5 .. v10}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 53
    .line 54
    .line 55
    new-instance v10, Lcom/adguard/android/service/WatchdogService$a$b;

    .line 56
    .line 57
    invoke-direct {v10, p0}, Lcom/adguard/android/service/WatchdogService$a$b;-><init>(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const-class v1, Le4/b;

    .line 61
    .line 62
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    invoke-interface/range {v5 .. v10}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 67
    .line 68
    .line 69
    sget-object v1, Lcom/adguard/android/service/WatchdogService;->o:Lcom/adguard/android/service/WatchdogService$b;

    .line 70
    .line 71
    invoke-static {v1}, Lcom/adguard/android/service/WatchdogService$b;->n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const-string v2, "WatchdogService.BusListener has been initialized"

    .line 76
    .line 77
    invoke-virtual {v1, v2}, LC3/a;->info(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public static final synthetic a(Lcom/adguard/android/service/WatchdogService$a;LT0/i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/WatchdogService$a;->c(LT0/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b(Lcom/adguard/android/service/WatchdogService$a;Le4/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/WatchdogService$a;->d(Le4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final c(LT0/i;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/adguard/android/service/WatchdogService$a;->c:La1/a;

    .line 3
    .line 4
    invoke-interface {v0}, La1/a;->P2()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance p1, Lcom/adguard/android/service/WatchdogService$a$c$a;

    .line 11
    .line 12
    const-string v0, "Watchdog state is disabled"

    .line 13
    .line 14
    invoke-direct {p1, v0}, Lcom/adguard/android/service/WatchdogService$a$c$a;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    invoke-virtual {p1}, LT0/i;->f()LT0/i$d;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, LT0/i$d;->Paused:LT0/i$d;

    .line 25
    .line 26
    if-ne v0, v1, :cond_1

    .line 27
    .line 28
    new-instance p1, Lcom/adguard/android/service/WatchdogService$a$c$c;

    .line 29
    .line 30
    const-string v0, "Watchdog has been disabled because Protection paused"

    .line 31
    .line 32
    invoke-direct {p1, v0}, Lcom/adguard/android/service/WatchdogService$a$c$c;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {p1}, LT0/i;->f()LT0/i$d;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, LT0/i$d;->Stopped:LT0/i$d;

    .line 41
    .line 42
    if-ne v0, v1, :cond_2

    .line 43
    .line 44
    new-instance p1, Lcom/adguard/android/service/WatchdogService$a$c$c;

    .line 45
    .line 46
    const-string v0, "Watchdog has been disabled because Protection stopped"

    .line 47
    .line 48
    invoke-direct {p1, v0}, Lcom/adguard/android/service/WatchdogService$a$c$c;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-virtual {p1}, LT0/i;->f()LT0/i$d;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sget-object v1, LT0/i$d;->Started:LT0/i$d;

    .line 57
    .line 58
    if-ne v0, v1, :cond_3

    .line 59
    .line 60
    new-instance p1, Lcom/adguard/android/service/WatchdogService$a$c$b;

    .line 61
    .line 62
    const-string v0, "Watchdog has been started and Protection is running"

    .line 63
    .line 64
    invoke-direct {p1, v0}, Lcom/adguard/android/service/WatchdogService$a$c$b;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    new-instance v0, Lcom/adguard/android/service/WatchdogService$a$c$a;

    .line 69
    .line 70
    invoke-virtual {p1}, LT0/i;->f()LT0/i$d;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    new-instance v1, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v2, "Protection\'s state "

    .line 80
    .line 81
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string p1, " doesn\'t influence Watchdog"

    .line 88
    .line 89
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-direct {v0, p1}, Lcom/adguard/android/service/WatchdogService$a$c$a;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    move-object p1, v0

    .line 100
    :goto_0
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/WatchdogService$a;->e(Lcom/adguard/android/service/WatchdogService$a$c;)V

    .line 101
    .line 102
    .line 103
    sget-object p1, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    .line 105
    monitor-exit p0

    .line 106
    return-void

    .line 107
    :goto_1
    monitor-exit p0

    .line 108
    throw p1
.end method

.method public final d(Le4/b;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Le4/b;->a()Le4/c;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    instance-of v1, v0, Lz1/p;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v0, Lz1/p;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto/16 :goto_2

    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    if-nez v0, :cond_1

    .line 18
    .line 19
    sget-object v0, Lcom/adguard/android/service/WatchdogService;->o:Lcom/adguard/android/service/WatchdogService$b;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/adguard/android/service/WatchdogService$b;->n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1}, Le4/b;->a()Le4/c;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, "Unknown storage key: "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {v0, p1}, LC3/a;->debug(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    monitor-exit p0

    .line 50
    return-void

    .line 51
    :cond_1
    :try_start_1
    sget-object p1, Lcom/adguard/android/service/WatchdogService$a$d;->a:[I

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    aget p1, p1, v1

    .line 58
    .line 59
    const/4 v1, 0x1

    .line 60
    if-eq p1, v1, :cond_5

    .line 61
    .line 62
    const/4 v1, 0x2

    .line 63
    if-eq p1, v1, :cond_2

    .line 64
    .line 65
    new-instance p1, Lcom/adguard/android/service/WatchdogService$a$c$a;

    .line 66
    .line 67
    new-instance v1, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v2, "Setting "

    .line 73
    .line 74
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v0, " doesn\'t influence Watchdog"

    .line 81
    .line 82
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-direct {p1, v0}, Lcom/adguard/android/service/WatchdogService$a$c$a;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    iget-object p1, p0, Lcom/adguard/android/service/WatchdogService$a;->c:La1/a;

    .line 94
    .line 95
    invoke-interface {p1}, La1/a;->P2()Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-nez p1, :cond_3

    .line 100
    .line 101
    new-instance p1, Lcom/adguard/android/service/WatchdogService$a$c$a;

    .line 102
    .line 103
    const-string v0, "Watchdog is disabled"

    .line 104
    .line 105
    invoke-direct {p1, v0}, Lcom/adguard/android/service/WatchdogService$a$c$a;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_3
    iget-object p1, p0, Lcom/adguard/android/service/WatchdogService$a;->b:LT0/g;

    .line 110
    .line 111
    invoke-virtual {p1}, LT0/g;->z0()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-nez p1, :cond_4

    .line 116
    .line 117
    new-instance p1, Lcom/adguard/android/service/WatchdogService$a$c$b;

    .line 118
    .line 119
    const-string v0, "Watchdog has been started and Protection is running"

    .line 120
    .line 121
    invoke-direct {p1, v0}, Lcom/adguard/android/service/WatchdogService$a$c$b;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_4
    new-instance p1, Lcom/adguard/android/service/WatchdogService$a$c$a;

    .line 126
    .line 127
    const-string v0, ""

    .line 128
    .line 129
    invoke-direct {p1, v0}, Lcom/adguard/android/service/WatchdogService$a$c$a;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_5
    iget-object p1, p0, Lcom/adguard/android/service/WatchdogService$a;->c:La1/a;

    .line 134
    .line 135
    invoke-interface {p1}, La1/a;->P2()Z

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    if-nez p1, :cond_6

    .line 140
    .line 141
    new-instance p1, Lcom/adguard/android/service/WatchdogService$a$c$c;

    .line 142
    .line 143
    const-string v0, "Watchdog has been disabled"

    .line 144
    .line 145
    invoke-direct {p1, v0}, Lcom/adguard/android/service/WatchdogService$a$c$c;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_6
    iget-object p1, p0, Lcom/adguard/android/service/WatchdogService$a;->b:LT0/g;

    .line 150
    .line 151
    invoke-virtual {p1}, LT0/g;->z0()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-nez p1, :cond_7

    .line 156
    .line 157
    new-instance p1, Lcom/adguard/android/service/WatchdogService$a$c$b;

    .line 158
    .line 159
    const-string v0, "Watchdog has been enabled and Protection is running"

    .line 160
    .line 161
    invoke-direct {p1, v0}, Lcom/adguard/android/service/WatchdogService$a$c$b;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_7
    new-instance p1, Lcom/adguard/android/service/WatchdogService$a$c$a;

    .line 166
    .line 167
    const-string v0, ""

    .line 168
    .line 169
    invoke-direct {p1, v0}, Lcom/adguard/android/service/WatchdogService$a$c$a;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    :goto_1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/WatchdogService$a;->e(Lcom/adguard/android/service/WatchdogService$a$c;)V

    .line 173
    .line 174
    .line 175
    sget-object p1, Le7/E;->a:Le7/E;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 176
    .line 177
    monitor-exit p0

    .line 178
    return-void

    .line 179
    :goto_2
    monitor-exit p0

    .line 180
    throw p1
.end method

.method public final e(Lcom/adguard/android/service/WatchdogService$a$c;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/adguard/android/service/WatchdogService;->o:Lcom/adguard/android/service/WatchdogService$b;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/service/WatchdogService$b;->n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lcom/adguard/android/service/WatchdogService$a$c;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    new-instance v3, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v4, "Action on Bus event is \'"

    .line 17
    .line 18
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v2, "\'"

    .line 25
    .line 26
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, LC3/a;->debug(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    instance-of v1, p1, Lcom/adguard/android/service/WatchdogService$a$c$b;

    .line 37
    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    iget-object p1, p0, Lcom/adguard/android/service/WatchdogService$a;->a:Landroid/content/Context;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Ld4/a;->e(Landroid/content/Context;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    instance-of v1, p1, Lcom/adguard/android/service/WatchdogService$a$c$c;

    .line 47
    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    iget-object p1, p0, Lcom/adguard/android/service/WatchdogService$a;->a:Landroid/content/Context;

    .line 51
    .line 52
    invoke-virtual {v0, p1}, Lcom/adguard/android/service/WatchdogService$b;->k(Landroid/content/Context;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    instance-of p1, p1, Lcom/adguard/android/service/WatchdogService$a$c$a;

    .line 57
    .line 58
    :goto_0
    return-void
.end method
