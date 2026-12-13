.class public final Ln/a;
.super Ljava/lang/Object;
.source "BatteryManager.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ln/a$c;,
        Ln/a$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u0000 \"2\u00020\u0001:\u00014B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008$\u0010\u0017J\u0019\u0010(\u001a\u0004\u0018\u00010\'2\u0006\u0010&\u001a\u00020%H\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u0013\u0010*\u001a\u00020%*\u00020\'H\u0002\u00a2\u0006\u0004\u0008*\u0010+J\u0017\u0010,\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u0017\u0010/\u001a\u00020\u00132\u0006\u0010.\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008/\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010:R\u0016\u0010=\u001a\u00020;8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010<R\u0014\u0010?\u001a\u00020 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010>R\u0016\u0010B\u001a\u0004\u0018\u00010@8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010AR\u0016\u0010C\u001a\u00020 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010>R\u0016\u0010D\u001a\u00020 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010>R\u0016\u0010G\u001a\u00020E8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u0010FR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010FR\u0016\u0010K\u001a\u00020I8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010JR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010M\u00a8\u0006O"
    }
    d2 = {
        "Ln/a;",
        "",
        "Landroid/content/Context;",
        "context",
        "Lp1/a;",
        "storage",
        "Lcom/adguard/android/management/ApplicationLifecycleManager;",
        "applicationLifecycleManager",
        "LI2/e;",
        "connectivityManager",
        "Lp2/e;",
        "bus",
        "LT2/d;",
        "httpDataUsageMonitor",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Landroid/content/Context;Lp1/a;Lcom/adguard/android/management/ApplicationLifecycleManager;LI2/e;Lp2/e;LT2/d;Lp2/M;)V",
        "Lp2/r;",
        "Lm6/E;",
        "m",
        "()Lp2/r;",
        "n",
        "()V",
        "h",
        "Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;",
        "event",
        "k",
        "(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V",
        "Lcom/adguard/android/management/ApplicationLifecycleManager$b;",
        "j",
        "(Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V",
        "",
        "delay",
        "p",
        "(J)V",
        "i",
        "",
        "foreground",
        "Ln/b;",
        "g",
        "(Z)Ln/b;",
        "f",
        "(Ln/b;)Z",
        "o",
        "(Z)V",
        "bytesTransmitted",
        "l",
        "a",
        "Lp1/a;",
        "b",
        "Lcom/adguard/android/management/ApplicationLifecycleManager;",
        "c",
        "LI2/e;",
        "d",
        "Lp2/e;",
        "e",
        "LT2/d;",
        "Lp2/M;",
        "Lo/a;",
        "Lo/a;",
        "powerProfilePropertiesCollector",
        "J",
        "userHz",
        "Landroid/os/health/SystemHealthManager;",
        "Landroid/os/health/SystemHealthManager;",
        "systemHealthManager",
        "lastCpuTime",
        "lastChildCpuTime",
        "",
        "I",
        "mobileBytesTransmitted",
        "wifiBytesTransmitted",
        "",
        "D",
        "jiffyMillis",
        "Lp2/K;",
        "Lp2/K;",
        "singleThread",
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
.field public static final p:Ln/a$c;

.field public static final q:LF2/n;


# instance fields
.field public final a:Lp1/a;

.field public final b:Lcom/adguard/android/management/ApplicationLifecycleManager;

.field public final c:LI2/e;

.field public final d:Lp2/e;

.field public final e:LT2/d;

.field public final f:Lp2/M;

.field public g:Lo/a;

.field public final h:J

.field public final i:Landroid/os/health/SystemHealthManager;

.field public j:J

.field public k:J

.field public l:I

.field public m:I

.field public n:D

.field public final o:Lp2/K;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ln/a$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ln/a$c;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ln/a;->p:Ln/a$c;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Ln/a;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Ln/a;->q:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lp1/a;Lcom/adguard/android/management/ApplicationLifecycleManager;LI2/e;Lp2/e;LT2/d;Lp2/M;)V
    .locals 6

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "storage"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "applicationLifecycleManager"

    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "connectivityManager"

    .line 18
    .line 19
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "bus"

    .line 23
    .line 24
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "httpDataUsageMonitor"

    .line 28
    .line 29
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string/jumbo v0, "threading"

    .line 33
    .line 34
    .line 35
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object p2, p0, Ln/a;->a:Lp1/a;

    .line 42
    .line 43
    iput-object p3, p0, Ln/a;->b:Lcom/adguard/android/management/ApplicationLifecycleManager;

    .line 44
    .line 45
    iput-object p4, p0, Ln/a;->c:LI2/e;

    .line 46
    .line 47
    iput-object p5, p0, Ln/a;->d:Lp2/e;

    .line 48
    .line 49
    iput-object p6, p0, Ln/a;->e:LT2/d;

    .line 50
    .line 51
    iput-object p7, p0, Ln/a;->f:Lp2/M;

    .line 52
    .line 53
    sget p2, Landroid/system/OsConstants;->_SC_CLK_TCK:I

    .line 54
    .line 55
    invoke-static {p2}, Landroid/system/Os;->sysconf(I)J

    .line 56
    .line 57
    .line 58
    move-result-wide p2

    .line 59
    iput-wide p2, p0, Ln/a;->h:J

    .line 60
    .line 61
    const-string/jumbo p4, "systemhealth"

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, p4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p4

    .line 68
    instance-of p6, p4, Landroid/os/health/SystemHealthManager;

    .line 69
    .line 70
    if-eqz p6, :cond_0

    .line 71
    .line 72
    check-cast p4, Landroid/os/health/SystemHealthManager;

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    const/4 p4, 0x0

    .line 76
    :goto_0
    iput-object p4, p0, Ln/a;->i:Landroid/os/health/SystemHealthManager;

    .line 77
    .line 78
    long-to-double p2, p2

    .line 79
    const-wide v0, 0x408f400000000000L    # 1000.0

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    div-double/2addr p2, v0

    .line 85
    iput-wide p2, p0, Ln/a;->n:D

    .line 86
    .line 87
    const-string p2, "battery-manager"

    .line 88
    .line 89
    invoke-interface {p7, p2}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    iput-object p2, p0, Ln/a;->o:Lp2/K;

    .line 94
    .line 95
    new-instance v5, Ln/a$a;

    .line 96
    .line 97
    invoke-direct {v5, p0}, Ln/a$a;-><init>(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    const-class p2, Lcom/adguard/android/management/ApplicationLifecycleManager$b;

    .line 101
    .line 102
    invoke-static {p2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    const/4 v2, 0x0

    .line 107
    const/4 v3, 0x1

    .line 108
    const/4 v4, 0x1

    .line 109
    move-object v0, p5

    .line 110
    invoke-interface/range {v0 .. v5}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 111
    .line 112
    .line 113
    :try_start_0
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    const-string p3, "power_profile"

    .line 118
    .line 119
    const-string/jumbo p4, "xml"

    .line 120
    .line 121
    .line 122
    const-string p5, "android"

    .line 123
    .line 124
    invoke-virtual {p2, p3, p4, p5}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    new-instance p3, Lo/c;

    .line 129
    .line 130
    invoke-direct {p3, p1, p2}, Lo/c;-><init>(Landroid/content/Context;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :catchall_0
    sget-object p1, Ln/a;->q:LF2/n;

    .line 135
    .line 136
    const-string p2, "Failed to create PowerProfileProxy, using fallback instead"

    .line 137
    .line 138
    invoke-interface {p1, p2}, LF2/n;->warn(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    new-instance p3, Lo/b;

    .line 142
    .line 143
    invoke-direct {p3}, Lo/b;-><init>()V

    .line 144
    .line 145
    .line 146
    :goto_1
    iput-object p3, p0, Ln/a;->g:Lo/a;

    .line 147
    .line 148
    invoke-virtual {p0}, Ln/a;->i()V

    .line 149
    .line 150
    .line 151
    iget-object p1, p0, Ln/a;->f:Lp2/M;

    .line 152
    .line 153
    invoke-interface {p1}, Lp2/M;->getBackground()Lp2/O;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    new-instance p2, Ln/a$b;

    .line 158
    .line 159
    invoke-direct {p2, p0}, Ln/a$b;-><init>(Ln/a;)V

    .line 160
    .line 161
    .line 162
    const-wide/32 p3, 0x927c0

    .line 163
    .line 164
    .line 165
    invoke-interface {p1, p3, p4, p2}, Lp2/O;->d(JLB6/a;)Lp2/G;

    .line 166
    .line 167
    .line 168
    return-void
.end method

.method public static final synthetic a(Ln/a;)Lcom/adguard/android/management/ApplicationLifecycleManager;
    .locals 0

    .line 1
    iget-object p0, p0, Ln/a;->b:Lcom/adguard/android/management/ApplicationLifecycleManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(Ln/a;Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ln/a;->j(Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic c(Ln/a;J)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ln/a;->l(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic d(Ln/a;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ln/a;->o(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic e(Ln/a;J)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ln/a;->p(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final f(Ln/b;)Z
    .locals 5

    .line 1
    sget-object v0, Ln/a;->q:LF2/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    iget-object v2, p0, Ln/a;->i:Landroid/os/health/SystemHealthManager;

    .line 5
    .line 6
    if-eqz v2, :cond_0

    .line 7
    .line 8
    invoke-virtual {v2}, Landroid/os/health/SystemHealthManager;->takeMyUidSnapshot()Landroid/os/health/HealthStats;

    .line 9
    .line 10
    .line 11
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v2

    .line 14
    const-string v3, "Failed to get health stats for current snapshot"

    .line 15
    .line 16
    invoke-interface {v0, v3, v2}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    :goto_0
    if-nez v1, :cond_1

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    return p1

    .line 23
    :cond_1
    const/16 v0, 0x274f

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Landroid/os/health/HealthStats;->hasMeasurement(I)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Landroid/os/health/HealthStats;->getMeasurement(I)J

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    const-wide/16 v2, 0x0

    .line 37
    .line 38
    :goto_1
    const/16 v0, 0x274e

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Landroid/os/health/HealthStats;->hasMeasurement(I)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_3

    .line 45
    .line 46
    invoke-virtual {v1, v0}, Landroid/os/health/HealthStats;->getMeasurement(I)J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    add-long/2addr v2, v0

    .line 51
    :cond_3
    long-to-double v0, v2

    .line 52
    iget-wide v2, p0, Ln/a;->n:D

    .line 53
    .line 54
    mul-double/2addr v0, v2

    .line 55
    double-to-long v0, v0

    .line 56
    invoke-virtual {p1, v0, v1}, Ln/b;->f(J)V

    .line 57
    .line 58
    .line 59
    const/4 p1, 0x1

    .line 60
    return p1
.end method

.method public final g(Z)Ln/b;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v15, Ln/b;

    .line 4
    .line 5
    const/16 v14, 0x7f

    .line 6
    .line 7
    const/16 v16, 0x0

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const-wide/16 v4, 0x0

    .line 12
    .line 13
    const-wide/16 v6, 0x0

    .line 14
    .line 15
    const-wide/16 v8, 0x0

    .line 16
    .line 17
    const-wide/16 v10, 0x0

    .line 18
    .line 19
    const-wide/16 v12, 0x0

    .line 20
    .line 21
    move-object v1, v15

    .line 22
    move-object v0, v15

    .line 23
    move-object/from16 v15, v16

    .line 24
    .line 25
    invoke-direct/range {v1 .. v15}, Ln/b;-><init>(ZIJJJJJILkotlin/jvm/internal/h;)V

    .line 26
    .line 27
    .line 28
    move/from16 v1, p1

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ln/b;->g(Z)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-virtual {v0, v1}, Ln/b;->i(I)V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 41
    .line 42
    .line 43
    move-result-wide v1

    .line 44
    invoke-virtual {v0, v1, v2}, Ln/b;->j(J)V

    .line 45
    .line 46
    .line 47
    move-object v1, v0

    .line 48
    move-object/from16 v0, p0

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ln/a;->f(Ln/b;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-nez v2, :cond_0

    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    return-object v1

    .line 58
    :cond_0
    invoke-virtual {v1}, Ln/b;->c()J

    .line 59
    .line 60
    .line 61
    move-result-wide v2

    .line 62
    iget-wide v4, v0, Ln/a;->j:J

    .line 63
    .line 64
    cmp-long v2, v2, v4

    .line 65
    .line 66
    if-gez v2, :cond_1

    .line 67
    .line 68
    invoke-virtual {v1}, Ln/b;->c()J

    .line 69
    .line 70
    .line 71
    move-result-wide v2

    .line 72
    iput-wide v2, v0, Ln/a;->j:J

    .line 73
    .line 74
    invoke-virtual {v1}, Ln/b;->b()J

    .line 75
    .line 76
    .line 77
    move-result-wide v2

    .line 78
    iput-wide v2, v0, Ln/a;->k:J

    .line 79
    .line 80
    :cond_1
    iget-wide v2, v0, Ln/a;->j:J

    .line 81
    .line 82
    const-wide/16 v4, 0x0

    .line 83
    .line 84
    cmp-long v2, v2, v4

    .line 85
    .line 86
    if-nez v2, :cond_2

    .line 87
    .line 88
    invoke-virtual {v1}, Ln/b;->c()J

    .line 89
    .line 90
    .line 91
    move-result-wide v2

    .line 92
    iput-wide v2, v0, Ln/a;->j:J

    .line 93
    .line 94
    :cond_2
    iget-wide v2, v0, Ln/a;->k:J

    .line 95
    .line 96
    cmp-long v2, v2, v4

    .line 97
    .line 98
    if-nez v2, :cond_3

    .line 99
    .line 100
    invoke-virtual {v1}, Ln/b;->b()J

    .line 101
    .line 102
    .line 103
    move-result-wide v2

    .line 104
    iput-wide v2, v0, Ln/a;->k:J

    .line 105
    .line 106
    :cond_3
    invoke-virtual {v1}, Ln/b;->c()J

    .line 107
    .line 108
    .line 109
    move-result-wide v2

    .line 110
    iget-wide v4, v0, Ln/a;->j:J

    .line 111
    .line 112
    sub-long/2addr v2, v4

    .line 113
    invoke-virtual {v1, v2, v3}, Ln/b;->f(J)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1}, Ln/b;->b()J

    .line 117
    .line 118
    .line 119
    move-result-wide v2

    .line 120
    iget-wide v4, v0, Ln/a;->k:J

    .line 121
    .line 122
    sub-long/2addr v2, v4

    .line 123
    invoke-virtual {v1, v2, v3}, Ln/b;->e(J)V

    .line 124
    .line 125
    .line 126
    iget v2, v0, Ln/a;->m:I

    .line 127
    .line 128
    int-to-long v2, v2

    .line 129
    invoke-virtual {v1, v2, v3}, Ln/b;->k(J)V

    .line 130
    .line 131
    .line 132
    iget v2, v0, Ln/a;->l:I

    .line 133
    .line 134
    int-to-long v2, v2

    .line 135
    invoke-virtual {v1, v2, v3}, Ln/b;->h(J)V

    .line 136
    .line 137
    .line 138
    const/4 v2, 0x0

    .line 139
    iput v2, v0, Ln/a;->m:I

    .line 140
    .line 141
    iput v2, v0, Ln/a;->l:I

    .line 142
    .line 143
    iget-wide v2, v0, Ln/a;->j:J

    .line 144
    .line 145
    invoke-virtual {v1}, Ln/b;->c()J

    .line 146
    .line 147
    .line 148
    move-result-wide v4

    .line 149
    add-long/2addr v2, v4

    .line 150
    iput-wide v2, v0, Ln/a;->j:J

    .line 151
    .line 152
    iget-wide v2, v0, Ln/a;->k:J

    .line 153
    .line 154
    invoke-virtual {v1}, Ln/b;->b()J

    .line 155
    .line 156
    .line 157
    move-result-wide v4

    .line 158
    add-long/2addr v2, v4

    .line 159
    iput-wide v2, v0, Ln/a;->k:J

    .line 160
    .line 161
    return-object v1
.end method

.method public final h()V
    .locals 3

    .line 1
    iget-object v0, p0, Ln/a;->a:Lp1/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lp1/a;->b()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ln/a;->d:Lp2/e;

    .line 7
    .line 8
    new-instance v1, Lh3/b;

    .line 9
    .line 10
    sget-object v2, Lo1/p;->BatteryStatistics:Lo1/p;

    .line 11
    .line 12
    invoke-direct {v1, v2}, Lh3/b;-><init>(Lh3/c;)V

    .line 13
    .line 14
    .line 15
    const-class v2, Lh3/b;

    .line 16
    .line 17
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v0, v2, v1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final i()V
    .locals 2

    .line 1
    iget-object v0, p0, Ln/a;->e:LT2/d;

    .line 2
    .line 3
    new-instance v1, Ln/a$e;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Ln/a$e;-><init>(Ln/a;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, LT2/d;->a(LT2/c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final j(Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ln/a;->o:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Ln/a$f;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Ln/a$f;-><init>(Ln/a;Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final k(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V
    .locals 4

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->getRemoteBytesSent()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    int-to-long v0, v0

    .line 11
    invoke-virtual {p1}, Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;->getRemoteBytesReceived()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    int-to-long v2, v2

    .line 16
    add-long/2addr v0, v2

    .line 17
    const-wide/16 v2, 0x0

    .line 18
    .line 19
    cmp-long v2, v0, v2

    .line 20
    .line 21
    if-lez v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, v0, v1}, Ln/a;->l(J)V

    .line 24
    .line 25
    .line 26
    :cond_0
    const-wide/32 v2, 0x7d000

    .line 27
    .line 28
    .line 29
    cmp-long v0, v0, v2

    .line 30
    .line 31
    if-lez v0, :cond_1

    .line 32
    .line 33
    sget-object v0, Ln/a;->q:LF2/n;

    .line 34
    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v2, "Bytes count is too huge, most likely this is a bug: "

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-interface {v0, p1}, LF2/n;->error(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void
.end method

.method public final declared-synchronized l(J)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Ln/a;->c:LI2/e;

    .line 3
    .line 4
    invoke-virtual {v0}, LI2/e;->a()LI2/f;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LI2/f;->b()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Ln/a$d;->a:[I

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    aget v0, v1, v0

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne v0, v1, :cond_0

    .line 22
    .line 23
    iget v0, p0, Ln/a;->m:I

    .line 24
    .line 25
    long-to-int p1, p1

    .line 26
    add-int/2addr v0, p1

    .line 27
    iput v0, p0, Ln/a;->m:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    iget v0, p0, Ln/a;->l:I

    .line 33
    .line 34
    long-to-int p1, p1

    .line 35
    add-int/2addr v0, p1

    .line 36
    iput v0, p0, Ln/a;->l:I

    .line 37
    .line 38
    :goto_0
    iget p1, p0, Ln/a;->m:I

    .line 39
    .line 40
    const p2, 0x7d000

    .line 41
    .line 42
    .line 43
    if-gt p1, p2, :cond_1

    .line 44
    .line 45
    iget p1, p0, Ln/a;->l:I

    .line 46
    .line 47
    if-le p1, p2, :cond_2

    .line 48
    .line 49
    :cond_1
    invoke-virtual {p0}, Ln/a;->n()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    :cond_2
    monitor-exit p0

    .line 53
    return-void

    .line 54
    :goto_1
    monitor-exit p0

    .line 55
    throw p1
.end method

.method public final m()Lp2/r;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lp2/r<",
            "Lm6/E;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ln/a;->q:LF2/n;

    .line 2
    .line 3
    const-string v1, "Request \'save statistics\' received"

    .line 4
    .line 5
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Ln/a;->o:Lp2/K;

    .line 9
    .line 10
    new-instance v1, Ln/a$g;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Ln/a$g;-><init>(Ln/a;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, Lp2/P;->a(Lp2/O;LB6/a;)Lp2/r;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public final n()V
    .locals 2

    .line 1
    sget-object v0, Ln/a;->q:LF2/n;

    .line 2
    .line 3
    const-string v1, "Request \'save statistics\' received"

    .line 4
    .line 5
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Ln/a;->o:Lp2/K;

    .line 9
    .line 10
    new-instance v1, Ln/a$h;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Ln/a$h;-><init>(Ln/a;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final o(Z)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Ln/a;->g(Z)Ln/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    sget-object p1, Ln/a;->q:LF2/n;

    .line 8
    .line 9
    const-string v0, "Cannot calculate battery usage"

    .line 10
    .line 11
    invoke-interface {p1, v0}, LF2/n;->warn(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    sget-object v0, Ln/a;->q:LF2/n;

    .line 16
    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v2, "Calculated battery usage: "

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Ln/a;->a:Lp1/a;

    .line 38
    .line 39
    const/16 v1, 0x30

    .line 40
    .line 41
    invoke-interface {v0, v1, p1}, Lp1/a;->a(ILn/b;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Ln/a;->d:Lp2/e;

    .line 45
    .line 46
    new-instance v0, Lh3/b;

    .line 47
    .line 48
    sget-object v1, Lo1/p;->BatteryStatistics:Lo1/p;

    .line 49
    .line 50
    invoke-direct {v0, v1}, Lh3/b;-><init>(Lh3/c;)V

    .line 51
    .line 52
    .line 53
    const-class v1, Lh3/b;

    .line 54
    .line 55
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-interface {p1, v1, v0}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final p(J)V
    .locals 2

    .line 1
    iget-object v0, p0, Ln/a;->f:Lp2/M;

    .line 2
    .line 3
    invoke-interface {v0}, Lp2/M;->getBackground()Lp2/O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ln/a$i;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Ln/a$i;-><init>(Ln/a;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, p1, p2, v1}, Lp2/O;->d(JLB6/a;)Lp2/G;

    .line 13
    .line 14
    .line 15
    return-void
.end method
