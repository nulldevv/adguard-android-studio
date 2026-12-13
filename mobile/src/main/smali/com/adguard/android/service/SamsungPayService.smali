.class public final Lcom/adguard/android/service/SamsungPayService;
.super Landroid/app/Service;
.source "SamsungPayService.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/service/SamsungPayService$a;,
        Lcom/adguard/android/service/SamsungPayService$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u00132\u00020\u0001:\u0002,-B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J)\u0010\u000c\u001a\u00020\t2\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008\u001a\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008#\u0010\u001f\u001a\u0004\u0008$\u0010%R\u001b\u0010)\u001a\u00020\'8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u001f\u001a\u0004\u0008\u001e\u0010(R\u0014\u0010+\u001a\u00020\u00198BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008#\u0010*\u00a8\u0006."
    }
    d2 = {
        "Lcom/adguard/android/service/SamsungPayService;",
        "Landroid/app/Service;",
        "<init>",
        "()V",
        "Landroid/content/Intent;",
        "intent",
        "Landroid/os/IBinder;",
        "onBind",
        "(Landroid/content/Intent;)Landroid/os/IBinder;",
        "",
        "flags",
        "startId",
        "onStartCommand",
        "(Landroid/content/Intent;II)I",
        "Landroid/content/Context;",
        "context",
        "Le7/E;",
        "l",
        "(Landroid/content/Context;)V",
        "m",
        "g",
        "",
        "e",
        "Ljava/lang/Object;",
        "sync",
        "",
        "i",
        "Z",
        "started",
        "LT0/g;",
        "j",
        "Le7/g;",
        "()LT0/g;",
        "protectionManager",
        "LQ0/a;",
        "k",
        "h",
        "()LQ0/a;",
        "processManager",
        "Lm3/N;",
        "()Lm3/N;",
        "threading",
        "()Z",
        "isSamsungPayForeground",
        "a",
        "b",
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
.field public static final m:Lcom/adguard/android/service/SamsungPayService$b;


# instance fields
.field public final e:Ljava/lang/Object;

.field public i:Z

.field public final j:Le7/g;

.field public final k:Le7/g;

.field public final l:Le7/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/service/SamsungPayService$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/service/SamsungPayService$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/service/SamsungPayService;->m:Lcom/adguard/android/service/SamsungPayService$b;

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
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/adguard/android/service/SamsungPayService;->e:Ljava/lang/Object;

    .line 10
    .line 11
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 12
    .line 13
    new-instance v0, Lcom/adguard/android/service/SamsungPayService$e;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, v1}, Lcom/adguard/android/service/SamsungPayService$e;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/adguard/android/service/SamsungPayService;->j:Le7/g;

    .line 24
    .line 25
    new-instance v0, Lcom/adguard/android/service/SamsungPayService$f;

    .line 26
    .line 27
    invoke-direct {v0, v1}, Lcom/adguard/android/service/SamsungPayService$f;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lcom/adguard/android/service/SamsungPayService;->k:Le7/g;

    .line 35
    .line 36
    new-instance v0, Lcom/adguard/android/service/SamsungPayService$g;

    .line 37
    .line 38
    invoke-direct {v0, v1}, Lcom/adguard/android/service/SamsungPayService$g;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lcom/adguard/android/service/SamsungPayService;->l:Le7/g;

    .line 46
    .line 47
    return-void
.end method

.method public static final synthetic a(Lcom/adguard/android/service/SamsungPayService;)LT0/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/SamsungPayService;->i()LT0/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Lcom/adguard/android/service/SamsungPayService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/adguard/android/service/SamsungPayService;->i:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic c(Lcom/adguard/android/service/SamsungPayService;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/service/SamsungPayService;->e:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lcom/adguard/android/service/SamsungPayService;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/SamsungPayService;->k()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic e(Lcom/adguard/android/service/SamsungPayService;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/SamsungPayService;->m(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic f(Lcom/adguard/android/service/SamsungPayService;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/android/service/SamsungPayService;->i:Z

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final g(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/SamsungPayService;->j()Lm3/N;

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
    new-instance v1, Lcom/adguard/android/service/SamsungPayService$c;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/service/SamsungPayService$c;-><init>(Lcom/adguard/android/service/SamsungPayService;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final h()LQ0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/SamsungPayService;->k:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LQ0/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final i()LT0/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/SamsungPayService;->j:Le7/g;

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

.method public final j()Lm3/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/SamsungPayService;->l:Le7/g;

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

.method public final k()Z
    .locals 4

    .line 1
    sget-object v0, LZ0/a;->a:LZ0/a$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LZ0/a$a;->a()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Ljava/util/Collection;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/adguard/android/service/SamsungPayService;->h()LQ0/a;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-interface {v3, v1}, LQ0/a;->a(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    :cond_2
    :goto_0
    return v2
.end method

.method public final l(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/SamsungPayService;->j()Lm3/N;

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
    new-instance v1, Lcom/adguard/android/service/SamsungPayService$d;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/service/SamsungPayService$d;-><init>(Lcom/adguard/android/service/SamsungPayService;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final m(Landroid/content/Context;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/SamsungPayService;->e:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/adguard/android/service/SamsungPayService;->m:Lcom/adguard/android/service/SamsungPayService$b;

    .line 5
    .line 6
    invoke-static {v1}, Lcom/adguard/android/service/SamsungPayService$b;->n(Lcom/adguard/android/service/SamsungPayService$b;)LC3/a;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const-string v3, "Stopping SamsungPayService"

    .line 11
    .line 12
    invoke-virtual {v2, v3}, LC3/a;->info(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v1, p1}, Lcom/adguard/android/service/SamsungPayService$b;->l(Lcom/adguard/android/service/SamsungPayService$b;Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    iput-boolean p1, p0, Lcom/adguard/android/service/SamsungPayService;->i:Z

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 22
    .line 23
    .line 24
    sget-object p1, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    monitor-exit v0

    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    monitor-exit v0

    .line 30
    throw p1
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
    sget-object p2, Lcom/adguard/android/service/SamsungPayService;->m:Lcom/adguard/android/service/SamsungPayService$b;

    .line 10
    .line 11
    invoke-static {p2}, Lcom/adguard/android/service/SamsungPayService$b;->m(Lcom/adguard/android/service/SamsungPayService$b;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    const-string v0, "getApplicationContext(...)"

    .line 20
    .line 21
    if-eqz p3, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/SamsungPayService;->l(Landroid/content/Context;)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const-string p3, "Check Samsung Pay foreground state"

    .line 35
    .line 36
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    if-eqz p3, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/SamsungPayService;->g(Landroid/content/Context;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    invoke-static {p2}, Lcom/adguard/android/service/SamsungPayService$b;->n(Lcom/adguard/android/service/SamsungPayService$b;)LC3/a;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    new-instance p3, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    const-string v0, "Invalid action received: "

    .line 63
    .line 64
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p2, p1}, LC3/a;->warn(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 78
    .line 79
    .line 80
    :goto_1
    const/4 p1, 0x2

    .line 81
    return p1
.end method
