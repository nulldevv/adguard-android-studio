.class public final Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;
.super Lcom/adguard/mobile/multikit/common/management/periodic_job/PeriodicJobWorker;
.source "PeriodicUpdateWorker.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/adguard/mobile/multikit/common/management/periodic_job/PeriodicJobWorker<",
        "LD0/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 22\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u00013B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00020\tH\u0014\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u00022\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000cH\u0014\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001c\u0010\u001eR\u001b\u0010#\u001a\u00020 8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u001d\u001a\u0004\u0008!\u0010\"R\u001b\u0010\'\u001a\u00020$8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u001d\u001a\u0004\u0008%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008)\u0010\u001d\u001a\u0004\u0008*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008.\u0010\u001d\u001a\u0004\u0008/\u00100\u00a8\u00064"
    }
    d2 = {
        "Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;",
        "Lcom/adguard/mobile/multikit/common/management/periodic_job/PeriodicJobWorker;",
        "LD0/b;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/work/WorkerParameters;",
        "workerParameters",
        "<init>",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V",
        "LO2/b;",
        "d",
        "()LO2/b;",
        "",
        "",
        "tags",
        "m",
        "(Ljava/util/Set;)LD0/b;",
        "Lm6/E;",
        "f",
        "()V",
        "",
        "b",
        "()Z",
        "id",
        "Landroidx/work/ListenableWorker$Result;",
        "l",
        "(LD0/b;)Landroidx/work/ListenableWorker$Result;",
        "LD0/c;",
        "k",
        "Lm6/g;",
        "()LD0/c;",
        "updatesManager",
        "LD0/a;",
        "i",
        "()LD0/a;",
        "jobFactory",
        "LI2/e;",
        "g",
        "()LI2/e;",
        "connectivityManager",
        "LU0/a;",
        "n",
        "j",
        "()LU0/a;",
        "settingsManager",
        "LJ2/a;",
        "o",
        "h",
        "()LJ2/a;",
        "deviceScreenManager",
        "p",
        "a",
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
.field public static final p:Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$a;

.field public static final q:LF2/n;


# instance fields
.field public final k:Lm6/g;

.field public final l:Lm6/g;

.field public final m:Lm6/g;

.field public final n:Lm6/g;

.field public final o:Lm6/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->p:Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;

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
    sput-object v0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->q:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "workerParameters"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0, p1, p2}, Lcom/adguard/mobile/multikit/common/management/periodic_job/PeriodicJobWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 13
    .line 14
    .line 15
    sget-object p1, Ly2/d;->a:Ly2/d;

    .line 16
    .line 17
    new-instance p1, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$b;

    .line 18
    .line 19
    const/4 p2, 0x0

    .line 20
    invoke-direct {p1, p2}, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$b;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->k:Lm6/g;

    .line 28
    .line 29
    new-instance p1, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$c;

    .line 30
    .line 31
    invoke-direct {p1, p2}, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$c;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p1}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->l:Lm6/g;

    .line 39
    .line 40
    new-instance p1, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$d;

    .line 41
    .line 42
    invoke-direct {p1, p2}, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$d;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p1}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->m:Lm6/g;

    .line 50
    .line 51
    new-instance p1, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$e;

    .line 52
    .line 53
    invoke-direct {p1, p2}, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$e;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {p1}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iput-object p1, p0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->n:Lm6/g;

    .line 61
    .line 62
    new-instance p1, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$f;

    .line 63
    .line 64
    invoke-direct {p1, p2}, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker$f;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p1}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object p1, p0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->o:Lm6/g;

    .line 72
    .line 73
    return-void
.end method


# virtual methods
.method public b()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->j()LU0/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LU0/a;->o0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->g()LI2/e;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, LI2/e;->a()LI2/f;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, LI2/f;->b()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v2, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->WiFi:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 25
    .line 26
    if-eq v0, v2, :cond_0

    .line 27
    .line 28
    sget-object v0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->q:LF2/n;

    .line 29
    .line 30
    const-string v2, "Periodic updates are allowed only via Wi-Fi"

    .line 31
    .line 32
    invoke-interface {v0, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->h()LJ2/a;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, LJ2/a;->c()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_1

    .line 45
    .line 46
    sget-object v0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->q:LF2/n;

    .line 47
    .line 48
    const-string v2, "Periodic updates are allowed only when the device is idle"

    .line 49
    .line 50
    invoke-interface {v0, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return v1

    .line 54
    :cond_1
    const/4 v0, 0x1

    .line 55
    return v0
.end method

.method public bridge synthetic c(LO2/a;)Landroidx/work/ListenableWorker$Result;
    .locals 0

    .line 1
    check-cast p1, LD0/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->l(LD0/b;)Landroidx/work/ListenableWorker$Result;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public d()LO2/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO2/b<",
            "LD0/b;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->i()LD0/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic e(Ljava/util/Set;)LO2/a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->m(Ljava/util/Set;)LD0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public f()V
    .locals 3

    .line 1
    sget-object v0, LZ2/f;->a:LZ2/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/work/ListenableWorker;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "getApplicationContext(...)"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v1}, LV1/a;->a(Landroid/content/Context;)LZ2/e;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, LZ2/f;->g(LZ2/e;)Lp2/r;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final g()LI2/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->m:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public final h()LJ2/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->o:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LJ2/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final i()LD0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->l:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LD0/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final j()LU0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->n:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LU0/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final k()LD0/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->k:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LD0/c;

    .line 8
    .line 9
    return-object v0
.end method

.method public l(LD0/b;)Landroidx/work/ListenableWorker$Result;
    .locals 4

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->q:LF2/n;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/work/ListenableWorker;->getTags()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v3, "Periodic job was not found and will be cancelled. Tags: "

    .line 18
    .line 19
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, ", resolved id: "

    .line 26
    .line 27
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-interface {v0, p1}, LF2/n;->warn(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/adguard/android/management/periodic_update/PeriodicUpdateWorker;->k()LD0/c;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0}, Landroidx/work/ListenableWorker;->getId()Ljava/util/UUID;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p1, v0}, LO2/c;->d(Ljava/util/UUID;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Landroidx/work/ListenableWorker$Result;->success()Landroidx/work/ListenableWorker$Result;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const-string/jumbo v0, "success(...)"

    .line 56
    .line 57
    .line 58
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-object p1
.end method

.method public m(Ljava/util/Set;)LD0/b;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "LD0/b;"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "tags"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, LD0/b;->getEntries()Lu6/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/16 v1, 0xa

    .line 12
    .line 13
    invoke-static {v0, v1}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-static {v1}, Ln6/L;->d(I)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/16 v2, 0x10

    .line 22
    .line 23
    invoke-static {v1, v2}, LH6/l;->c(II)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 28
    .line 29
    invoke-direct {v2, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 30
    .line 31
    .line 32
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    move-object v3, v1

    .line 47
    check-cast v3, LD0/b;

    .line 48
    .line 49
    invoke-virtual {v3}, LD0/b;->getTag()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-interface {v2, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    xor-int/lit8 v0, v0, 0x1

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    if-eqz v0, :cond_1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    move-object p1, v1

    .line 68
    :goto_1
    if-eqz p1, :cond_4

    .line 69
    .line 70
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_3

    .line 79
    .line 80
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Ljava/lang/String;

    .line 85
    .line 86
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, LD0/b;

    .line 91
    .line 92
    if-eqz v0, :cond_2

    .line 93
    .line 94
    move-object v1, v0

    .line 95
    :cond_3
    if-eqz v1, :cond_4

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_4
    sget-object v1, LD0/b;->Unknown:LD0/b;

    .line 99
    .line 100
    :goto_2
    return-object v1
.end method
