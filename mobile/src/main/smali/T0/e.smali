.class public final LT0/e;
.super Ljava/lang/Object;
.source "PauseAutoResumeWakeAlarm.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT0/e$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u001b\u00a8\u0006\u001e"
    }
    d2 = {
        "LT0/e;",
        "",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/content/Context;)V",
        "",
        "deadlineMillis",
        "Lkotlin/Function0;",
        "Le7/E;",
        "onAlarm",
        "d",
        "(JLt7/a;)V",
        "",
        "c",
        "()Z",
        "Landroid/app/AlarmManager;",
        "alarmManager",
        "b",
        "(Landroid/app/AlarmManager;)Z",
        "a",
        "Landroid/content/Context;",
        "Landroid/app/AlarmManager;",
        "Landroid/os/Handler;",
        "Landroid/os/Handler;",
        "handler",
        "Landroid/app/AlarmManager$OnAlarmListener;",
        "Landroid/app/AlarmManager$OnAlarmListener;",
        "listener",
        "e",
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
.field public static final e:LT0/e$a;

.field public static final f:LC3/a;


# instance fields
.field public final a:Landroid/content/Context;

.field public b:Landroid/app/AlarmManager;

.field public c:Landroid/os/Handler;

.field public d:Landroid/app/AlarmManager$OnAlarmListener;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LT0/e$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LT0/e$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LT0/e;->e:LT0/e$a;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, LT0/e;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LT0/e;->f:LC3/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LT0/e;->a:Landroid/content/Context;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lt7/a;)V
    .locals 0

    .line 1
    invoke-static {p0}, LT0/e;->e(Lt7/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final e(Lt7/a;)V
    .locals 1

    .line 1
    const-string v0, "$onAlarm"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final b(Landroid/app/AlarmManager;)Z
    .locals 3

    .line 1
    sget-object v0, Lk3/a;->a:Lk3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk3/a;->j()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v0}, Lk3/a;->h()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-static {p1}, Lo/b;->a(Landroid/app/AlarmManager;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    :cond_1
    :goto_0
    return v2
.end method

.method public final declared-synchronized c()Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LT0/e;->d:Landroid/app/AlarmManager$OnAlarmListener;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    const/4 v0, 0x0

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :try_start_1
    iput-object v1, p0, LT0/e;->d:Landroid/app/AlarmManager$OnAlarmListener;

    .line 11
    .line 12
    iget-object v1, p0, LT0/e;->b:Landroid/app/AlarmManager;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroid/app/AlarmManager;->cancel(Landroid/app/AlarmManager$OnAlarmListener;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    sget-object v0, LT0/e;->f:LC3/a;

    .line 23
    .line 24
    const-string v1, "Cancelled pause auto-resume alarm"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    .line 28
    .line 29
    monitor-exit p0

    .line 30
    const/4 v0, 0x1

    .line 31
    return v0

    .line 32
    :goto_1
    monitor-exit p0

    .line 33
    throw v0
.end method

.method public final declared-synchronized d(JLt7/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "onAlarm"

    .line 3
    .line 4
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LT0/e;->b:Landroid/app/AlarmManager;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LT0/e;->a:Landroid/content/Context;

    .line 12
    .line 13
    const-class v1, Landroid/app/AlarmManager;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    move-object v1, v0

    .line 20
    check-cast v1, Landroid/app/AlarmManager;

    .line 21
    .line 22
    iput-object v1, p0, LT0/e;->b:Landroid/app/AlarmManager;

    .line 23
    .line 24
    check-cast v0, Landroid/app/AlarmManager;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_3

    .line 29
    :cond_0
    :goto_0
    if-nez v0, :cond_1

    .line 30
    .line 31
    sget-object p1, LT0/e;->f:LC3/a;

    .line 32
    .line 33
    const-string p2, "Cannot get AlarmManager, the pause auto-resume alarm is not scheduled"

    .line 34
    .line 35
    invoke-virtual {p1, p2}, LC3/a;->warn(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    monitor-exit p0

    .line 39
    return-void

    .line 40
    :cond_1
    :try_start_1
    iget-object v1, p0, LT0/e;->c:Landroid/os/Handler;

    .line 41
    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    new-instance v1, Landroid/os/HandlerThread;

    .line 45
    .line 46
    const-string v2, "pause-auto-resume-alarm"

    .line 47
    .line 48
    invoke-direct {v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    new-instance v2, Landroid/os/Handler;

    .line 59
    .line 60
    invoke-direct {v2, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 61
    .line 62
    .line 63
    iput-object v2, p0, LT0/e;->c:Landroid/os/Handler;

    .line 64
    .line 65
    move-object v6, v2

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    move-object v6, v1

    .line 68
    :goto_1
    invoke-virtual {p0}, LT0/e;->c()Z

    .line 69
    .line 70
    .line 71
    new-instance v5, LT0/d;

    .line 72
    .line 73
    invoke-direct {v5, p3}, LT0/d;-><init>(Lt7/a;)V

    .line 74
    .line 75
    .line 76
    iput-object v5, p0, LT0/e;->d:Landroid/app/AlarmManager$OnAlarmListener;

    .line 77
    .line 78
    invoke-virtual {p0, v0}, LT0/e;->b(Landroid/app/AlarmManager;)Z

    .line 79
    .line 80
    .line 81
    move-result p3

    .line 82
    if-eqz p3, :cond_3

    .line 83
    .line 84
    const-string v4, "pause-auto-resume"

    .line 85
    .line 86
    const/4 v1, 0x2

    .line 87
    move-wide v2, p1

    .line 88
    invoke-virtual/range {v0 .. v6}, Landroid/app/AlarmManager;->setExact(IJLjava/lang/String;Landroid/app/AlarmManager$OnAlarmListener;Landroid/os/Handler;)V

    .line 89
    .line 90
    .line 91
    sget-object p1, LT0/e;->f:LC3/a;

    .line 92
    .line 93
    const-string p2, "Scheduled exact pause auto-resume alarm"

    .line 94
    .line 95
    invoke-virtual {p1, p2}, LC3/a;->debug(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_3
    const-string v4, "pause-auto-resume"

    .line 100
    .line 101
    const/4 v1, 0x2

    .line 102
    move-wide v2, p1

    .line 103
    invoke-virtual/range {v0 .. v6}, Landroid/app/AlarmManager;->set(IJLjava/lang/String;Landroid/app/AlarmManager$OnAlarmListener;Landroid/os/Handler;)V

    .line 104
    .line 105
    .line 106
    sget-object p1, LT0/e;->f:LC3/a;

    .line 107
    .line 108
    const-string p2, "Scheduled inexact pause auto-resume alarm"

    .line 109
    .line 110
    invoke-virtual {p1, p2}, LC3/a;->debug(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 111
    .line 112
    .line 113
    :goto_2
    monitor-exit p0

    .line 114
    return-void

    .line 115
    :goto_3
    monitor-exit p0

    .line 116
    throw p1
.end method
