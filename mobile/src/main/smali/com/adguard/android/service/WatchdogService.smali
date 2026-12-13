.class public final Lcom/adguard/android/service/WatchdogService;
.super Landroid/app/Service;
.source "WatchdogService.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/service/WatchdogService$a;,
        Lcom/adguard/android/service/WatchdogService$b;,
        Lcom/adguard/android/service/WatchdogService$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0008\u0018\u0000 .2\u00020\u0001:\u0003>?@B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J)\u0010\t\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001b\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0012J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%R\u001b\u0010+\u001a\u00020\'8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008(\u0010#\u001a\u0004\u0008)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008-\u0010#\u001a\u0004\u0008.\u0010/R\u001b\u00104\u001a\u0002018BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010#\u001a\u0004\u00082\u00103R\u001b\u00108\u001a\u0002058BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00082\u0010#\u001a\u0004\u00086\u00107R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010:R\u0016\u0010=\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010<\u00a8\u0006A"
    }
    d2 = {
        "Lcom/adguard/android/service/WatchdogService;",
        "Landroid/app/Service;",
        "<init>",
        "()V",
        "Landroid/content/Intent;",
        "intent",
        "",
        "flags",
        "startId",
        "onStartCommand",
        "(Landroid/content/Intent;II)I",
        "Landroid/os/IBinder;",
        "onBind",
        "(Landroid/content/Intent;)Landroid/os/IBinder;",
        "Landroid/content/Context;",
        "context",
        "Le7/E;",
        "s",
        "(Landroid/content/Context;)V",
        "t",
        "v",
        "w",
        "k",
        "",
        "interval",
        "",
        "u",
        "(Landroid/content/Context;J)Z",
        "m",
        "()J",
        "Landroid/app/PendingIntent;",
        "p",
        "(Landroid/content/Context;)Landroid/app/PendingIntent;",
        "LT0/g;",
        "e",
        "Le7/g;",
        "n",
        "()LT0/g;",
        "protectionManager",
        "La1/a;",
        "i",
        "q",
        "()La1/a;",
        "settingsManager",
        "LY0/c;",
        "j",
        "o",
        "()LY0/c;",
        "protectionSettingsManager",
        "Lo/a;",
        "l",
        "()Lo/a;",
        "androidPermissionManager",
        "Lm3/N;",
        "r",
        "()Lm3/N;",
        "threading",
        "",
        "Ljava/lang/Object;",
        "sync",
        "Z",
        "started",
        "a",
        "b",
        "c",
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
.field public static final o:Lcom/adguard/android/service/WatchdogService$b;


# instance fields
.field public final e:Le7/g;

.field public final i:Le7/g;

.field public final j:Le7/g;

.field public final k:Le7/g;

.field public final l:Le7/g;

.field public final m:Ljava/lang/Object;

.field public n:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/service/WatchdogService$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/service/WatchdogService$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/service/WatchdogService;->o:Lcom/adguard/android/service/WatchdogService$b;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/service/WatchdogService$e;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/service/WatchdogService$e;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/service/WatchdogService;->e:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/service/WatchdogService$f;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/service/WatchdogService$f;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/service/WatchdogService;->i:Le7/g;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/android/service/WatchdogService$g;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lcom/adguard/android/service/WatchdogService$g;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/adguard/android/service/WatchdogService;->j:Le7/g;

    .line 39
    .line 40
    new-instance v0, Lcom/adguard/android/service/WatchdogService$h;

    .line 41
    .line 42
    invoke-direct {v0, v1}, Lcom/adguard/android/service/WatchdogService$h;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/adguard/android/service/WatchdogService;->k:Le7/g;

    .line 50
    .line 51
    new-instance v0, Lcom/adguard/android/service/WatchdogService$i;

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lcom/adguard/android/service/WatchdogService$i;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/adguard/android/service/WatchdogService;->l:Le7/g;

    .line 61
    .line 62
    new-instance v0, Ljava/lang/Object;

    .line 63
    .line 64
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object v0, p0, Lcom/adguard/android/service/WatchdogService;->m:Ljava/lang/Object;

    .line 68
    .line 69
    return-void
.end method

.method public static final synthetic a(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/WatchdogService;->k(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b(Lcom/adguard/android/service/WatchdogService;)J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/WatchdogService;->m()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static final synthetic c(Lcom/adguard/android/service/WatchdogService;)LT0/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/WatchdogService;->n()LT0/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Lcom/adguard/android/service/WatchdogService;)LY0/c;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/WatchdogService;->o()LY0/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Lcom/adguard/android/service/WatchdogService;)La1/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/WatchdogService;->q()La1/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Lcom/adguard/android/service/WatchdogService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/adguard/android/service/WatchdogService;->n:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic g(Lcom/adguard/android/service/WatchdogService;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/service/WatchdogService;->m:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(Lcom/adguard/android/service/WatchdogService;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/WatchdogService;->t()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;J)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/service/WatchdogService;->u(Landroid/content/Context;J)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic j(Lcom/adguard/android/service/WatchdogService;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/android/service/WatchdogService;->n:Z

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final k(Landroid/content/Context;)V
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
    iget-boolean v2, p0, Lcom/adguard/android/service/WatchdogService;->n:Z

    .line 8
    .line 9
    new-instance v3, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v4, "Stopping watchdog, started by this instance: "

    .line 15
    .line 16
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v1, v2}, LC3/a;->info(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-class v1, Landroid/app/AlarmManager;

    .line 30
    .line 31
    invoke-static {p1, v1}, Landroidx/core/content/ContextCompat;->getSystemService(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Landroid/app/AlarmManager;

    .line 36
    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/WatchdogService;->p(Landroid/content/Context;)Landroid/app/PendingIntent;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {v1, p1}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V

    .line 44
    .line 45
    .line 46
    sget-object p1, Le7/E;->a:Le7/E;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 p1, 0x0

    .line 50
    :goto_0
    if-nez p1, :cond_1

    .line 51
    .line 52
    invoke-static {v0}, Lcom/adguard/android/service/WatchdogService$b;->n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const-string v0, "Cannot get AlarmManager"

    .line 57
    .line 58
    invoke-virtual {p1, v0}, LC3/a;->warn(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    const/4 p1, 0x0

    .line 62
    iput-boolean p1, p0, Lcom/adguard/android/service/WatchdogService;->n:Z

    .line 63
    .line 64
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final l()Lo/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/WatchdogService;->k:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final m()J
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/WatchdogService;->q()La1/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, La1/a;->I1()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-long v0, v0

    .line 10
    const-wide/16 v2, 0x3e8

    .line 11
    .line 12
    mul-long/2addr v0, v2

    .line 13
    return-wide v0
.end method

.method public final n()LT0/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/WatchdogService;->e:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LT0/g;

    .line 8
    .line 9
    return-object v0
.end method

.method public final o()LY0/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/WatchdogService;->j:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LY0/c;

    .line 8
    .line 9
    return-object v0
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    if-nez p1, :cond_1

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_1
    const-string p2, "com.adguard.android.watchdog.CHECK_ALIVE"

    .line 13
    .line 14
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_2

    .line 19
    .line 20
    :goto_1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string p2, "getApplicationContext(...)"

    .line 25
    .line 26
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/WatchdogService;->s(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_2
    sget-object p2, Lcom/adguard/android/service/WatchdogService;->o:Lcom/adguard/android/service/WatchdogService$b;

    .line 34
    .line 35
    invoke-static {p2}, Lcom/adguard/android/service/WatchdogService$b;->l(Lcom/adguard/android/service/WatchdogService$b;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    if-eqz p3, :cond_3

    .line 44
    .line 45
    invoke-virtual {p0, p0}, Lcom/adguard/android/service/WatchdogService;->v(Landroid/content/Context;)V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    invoke-static {p2}, Lcom/adguard/android/service/WatchdogService$b;->m(Lcom/adguard/android/service/WatchdogService$b;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p3

    .line 57
    if-eqz p3, :cond_4

    .line 58
    .line 59
    invoke-virtual {p0, p0}, Lcom/adguard/android/service/WatchdogService;->w(Landroid/content/Context;)V

    .line 60
    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_4
    invoke-static {p2}, Lcom/adguard/android/service/WatchdogService$b;->n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    new-instance p3, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v0, "Invalid action received: "

    .line 73
    .line 74
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p2, p1}, LC3/a;->warn(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 88
    .line 89
    .line 90
    :goto_2
    const/4 p1, 0x1

    .line 91
    return p1
.end method

.method public final p(Landroid/content/Context;)Landroid/app/PendingIntent;
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-class v2, Lcom/adguard/android/service/WatchdogService;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "com.adguard.android.watchdog.CHECK_ALIVE"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {v1}, Lx3/t;->a(I)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-static {p1, v1, v0, v2}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v0, "getService(...)"

    .line 28
    .line 29
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object p1
.end method

.method public final q()La1/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/WatchdogService;->i:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, La1/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final r()Lm3/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/WatchdogService;->l:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/N;

    .line 8
    .line 9
    return-object v0
.end method

.method public final s(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/WatchdogService;->r()Lm3/N;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lm3/N;->getBackground()Lm3/P;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/adguard/android/service/WatchdogService$d;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/service/WatchdogService$d;-><init>(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final t()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/WatchdogService;->n()LT0/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-static {v0, v1, v2, v1}, LT0/h$a;->a(LT0/h;LC5/c;ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    sget-object v0, Lcom/adguard/android/service/WatchdogService;->o:Lcom/adguard/android/service/WatchdogService$b;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/adguard/android/service/WatchdogService$b;->n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "ProtectionManager has processed the restoration of protection, do nothing"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final u(Landroid/content/Context;J)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/WatchdogService;->l()Lo/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lo/a;->a()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    sget-object v0, Lcom/adguard/android/service/WatchdogService;->o:Lcom/adguard/android/service/WatchdogService$b;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/adguard/android/service/WatchdogService$b;->n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    new-instance v3, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v4, "Settings alarm with interval "

    .line 24
    .line 25
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v2, v3}, LC3/a;->debug(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-class v2, Landroid/app/AlarmManager;

    .line 39
    .line 40
    invoke-static {p1, v2}, Landroidx/core/content/ContextCompat;->getSystemService(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Landroid/app/AlarmManager;

    .line 45
    .line 46
    if-nez v2, :cond_0

    .line 47
    .line 48
    invoke-static {v0}, Lcom/adguard/android/service/WatchdogService$b;->n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const-string p2, "Cannot get AlarmManager"

    .line 53
    .line 54
    invoke-virtual {p1, p2}, LC3/a;->warn(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return v1

    .line 58
    :cond_0
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/WatchdogService;->p(Landroid/content/Context;)Landroid/app/PendingIntent;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 63
    .line 64
    .line 65
    move-result-wide v3

    .line 66
    add-long/2addr v3, p2

    .line 67
    invoke-virtual {v2, v1, v3, v4, p1}, Landroid/app/AlarmManager;->setExactAndAllowWhileIdle(IJLandroid/app/PendingIntent;)V

    .line 68
    .line 69
    .line 70
    const/4 p1, 0x1

    .line 71
    return p1

    .line 72
    :cond_1
    sget-object p1, Lcom/adguard/android/service/WatchdogService;->o:Lcom/adguard/android/service/WatchdogService$b;

    .line 73
    .line 74
    invoke-static {p1}, Lcom/adguard/android/service/WatchdogService$b;->n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const-string p2, "Cannot schedule exact alarm"

    .line 79
    .line 80
    invoke-virtual {p1, p2}, LC3/a;->debug(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    return v1
.end method

.method public final v(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/WatchdogService;->r()Lm3/N;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lm3/N;->getBackground()Lm3/P;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/adguard/android/service/WatchdogService$j;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/service/WatchdogService$j;-><init>(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final w(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/WatchdogService;->r()Lm3/N;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lm3/N;->getBackground()Lm3/P;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/adguard/android/service/WatchdogService$k;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/service/WatchdogService$k;-><init>(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
