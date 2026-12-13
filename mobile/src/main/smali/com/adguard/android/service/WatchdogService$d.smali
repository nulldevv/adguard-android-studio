.class public final Lcom/adguard/android/service/WatchdogService$d;
.super Lkotlin/jvm/internal/r;
.source "WatchdogService.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/service/WatchdogService;->s(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/service/WatchdogService$d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/service/WatchdogService;

.field public final synthetic i:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/service/WatchdogService$d;->e:Lcom/adguard/android/service/WatchdogService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/service/WatchdogService$d;->i:Landroid/content/Context;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/WatchdogService$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 13

    .line 2
    iget-object v0, p0, Lcom/adguard/android/service/WatchdogService$d;->e:Lcom/adguard/android/service/WatchdogService;

    invoke-static {v0}, Lcom/adguard/android/service/WatchdogService;->g(Lcom/adguard/android/service/WatchdogService;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/service/WatchdogService$d;->e:Lcom/adguard/android/service/WatchdogService;

    iget-object v2, p0, Lcom/adguard/android/service/WatchdogService$d;->i:Landroid/content/Context;

    monitor-enter v0

    :try_start_0
    sget-object v3, Lcom/adguard/android/service/WatchdogService;->o:Lcom/adguard/android/service/WatchdogService$b;

    invoke-static {v3}, Lcom/adguard/android/service/WatchdogService$b;->n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    :try_start_1
    invoke-static {v3}, Lcom/adguard/android/service/WatchdogService$b;->n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a;

    move-result-object v5

    const-string v6, "Checking if application is alive and working"

    invoke-virtual {v5, v6}, LC3/a;->debug(Ljava/lang/String;)V

    .line 4
    sget-object v5, LW3/f;->a:LW3/f;

    invoke-static {v1}, LG2/c;->a(Landroid/content/Context;)LW3/e;

    move-result-object v6

    invoke-virtual {v5, v6}, LW3/f;->g(LW3/e;)Lm3/s;

    move-result-object v5

    const/4 v6, 0x1

    if-eqz v5, :cond_0

    move v7, v6

    goto :goto_0

    :cond_0
    const/4 v7, 0x0

    :goto_0
    if-eqz v5, :cond_1

    .line 5
    invoke-virtual {v5}, Lm3/s;->c()Ljava/lang/Object;

    goto :goto_1

    :catchall_0
    move-exception v1

    goto/16 :goto_2

    .line 6
    :cond_1
    :goto_1
    invoke-static {v1}, Lcom/adguard/android/service/WatchdogService;->e(Lcom/adguard/android/service/WatchdogService;)La1/a;

    move-result-object v5

    invoke-interface {v5}, La1/a;->P2()Z

    move-result v5

    .line 7
    invoke-static {v1}, Lcom/adguard/android/service/WatchdogService;->c(Lcom/adguard/android/service/WatchdogService;)LT0/g;

    move-result-object v8

    invoke-virtual {v8}, LT0/g;->z0()Z

    move-result v8

    .line 8
    invoke-static {v1}, Lcom/adguard/android/service/WatchdogService;->d(Lcom/adguard/android/service/WatchdogService;)LY0/c;

    move-result-object v9

    invoke-interface {v9}, LY0/c;->d0()Z

    move-result v9

    .line 9
    invoke-static {v3}, Lcom/adguard/android/service/WatchdogService$b;->n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a;

    move-result-object v10

    .line 10
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "Process restarted: "

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v12, ", watchdog enabled: "

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v12, ", protection stopped or paused: "

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v12, ", last time protection enabled: "

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    .line 11
    invoke-virtual {v10, v11}, LC3/a;->debug(Ljava/lang/String;)V

    .line 12
    invoke-virtual {v3, v7, v5, v8, v9}, Lcom/adguard/android/service/WatchdogService$b;->o(ZZZZ)Lcom/adguard/android/service/WatchdogService$c;

    move-result-object v5

    .line 13
    invoke-static {v3}, Lcom/adguard/android/service/WatchdogService$b;->n(Lcom/adguard/android/service/WatchdogService$b;)LC3/a;

    move-result-object v3

    invoke-virtual {v5}, Lcom/adguard/android/service/WatchdogService$c;->getLoggerAction()Lkotlin/jvm/functions/Function1;

    move-result-object v7

    invoke-interface {v7, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v3, Lcom/adguard/android/service/WatchdogService$d$a;->a:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v3, v3, v5

    if-eq v3, v6, :cond_5

    const/4 v5, 0x2

    if-eq v3, v5, :cond_4

    const/4 v2, 0x3

    if-eq v3, v2, :cond_3

    const/4 v2, 0x4

    if-eq v3, v2, :cond_2

    goto :goto_3

    .line 14
    :cond_2
    invoke-virtual {v1}, Landroid/app/Service;->stopSelf()V

    goto :goto_3

    .line 15
    :cond_3
    invoke-static {v1}, Lcom/adguard/android/service/WatchdogService;->h(Lcom/adguard/android/service/WatchdogService;)V

    goto :goto_3

    .line 16
    :cond_4
    invoke-static {v1, v2}, Lcom/adguard/android/service/WatchdogService;->a(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;)V

    goto :goto_3

    .line 17
    :cond_5
    invoke-static {v1}, Lcom/adguard/android/service/WatchdogService;->b(Lcom/adguard/android/service/WatchdogService;)J

    move-result-wide v5

    invoke-static {v1, v2, v5, v6}, Lcom/adguard/android/service/WatchdogService;->i(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;J)Z

    move-result v3

    if-nez v3, :cond_6

    invoke-static {v1, v2}, Lcom/adguard/android/service/WatchdogService;->a(Lcom/adguard/android/service/WatchdogService;Landroid/content/Context;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_3

    .line 18
    :goto_2
    :try_start_2
    const-string v2, "Error occurred while method running safe with sync"

    .line 19
    invoke-interface {v4, v2, v1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    :cond_6
    :goto_3
    sget-object v1, Le7/E;->a:Le7/E;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 21
    monitor-exit v0

    return-void

    :catchall_1
    move-exception v1

    monitor-exit v0

    throw v1
.end method
