.class public final Lcom/adguard/android/service/SamsungPayService$c;
.super Lkotlin/jvm/internal/r;
.source "SamsungPayService.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/service/SamsungPayService;->g(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field public final synthetic e:Lcom/adguard/android/service/SamsungPayService;

.field public final synthetic i:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/adguard/android/service/SamsungPayService;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/service/SamsungPayService$c;->e:Lcom/adguard/android/service/SamsungPayService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/service/SamsungPayService$c;->i:Landroid/content/Context;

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
    invoke-virtual {p0}, Lcom/adguard/android/service/SamsungPayService$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, Lcom/adguard/android/service/SamsungPayService$c;->e:Lcom/adguard/android/service/SamsungPayService;

    invoke-static {v0}, Lcom/adguard/android/service/SamsungPayService;->c(Lcom/adguard/android/service/SamsungPayService;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/service/SamsungPayService$c;->e:Lcom/adguard/android/service/SamsungPayService;

    iget-object v2, p0, Lcom/adguard/android/service/SamsungPayService$c;->i:Landroid/content/Context;

    monitor-enter v0

    :try_start_0
    sget-object v3, Lcom/adguard/android/service/SamsungPayService;->m:Lcom/adguard/android/service/SamsungPayService$b;

    invoke-static {v3}, Lcom/adguard/android/service/SamsungPayService$b;->n(Lcom/adguard/android/service/SamsungPayService$b;)LC3/a;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    :try_start_1
    invoke-static {v1}, Lcom/adguard/android/service/SamsungPayService;->b(Lcom/adguard/android/service/SamsungPayService;)Z

    move-result v5

    if-nez v5, :cond_0

    .line 4
    invoke-static {v3}, Lcom/adguard/android/service/SamsungPayService$b;->n(Lcom/adguard/android/service/SamsungPayService$b;)LC3/a;

    move-result-object v2

    const-string v3, "SamsungPayService is not started, do nothing"

    invoke-virtual {v2, v3}, LC3/a;->info(Ljava/lang/String;)V

    .line 5
    invoke-virtual {v1}, Landroid/app/Service;->stopSelf()V

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_0

    .line 6
    :cond_0
    invoke-static {v1}, Lcom/adguard/android/service/SamsungPayService;->d(Lcom/adguard/android/service/SamsungPayService;)Z

    move-result v5

    if-eqz v5, :cond_1

    .line 7
    const-string v1, "Check Samsung Pay foreground state"

    const-wide/16 v5, 0x2710

    invoke-static {v3, v2, v1, v5, v6}, Lcom/adguard/android/service/SamsungPayService$b;->o(Lcom/adguard/android/service/SamsungPayService$b;Landroid/content/Context;Ljava/lang/String;J)Z

    goto :goto_1

    .line 8
    :cond_1
    invoke-static {v1}, Lcom/adguard/android/service/SamsungPayService;->a(Lcom/adguard/android/service/SamsungPayService;)LT0/g;

    move-result-object v3

    const/4 v5, 0x1

    const/4 v6, 0x0

    invoke-static {v3, v6, v5, v6}, LT0/h$a;->a(LT0/h;LC5/c;ILjava/lang/Object;)V

    .line 9
    invoke-static {v1, v2}, Lcom/adguard/android/service/SamsungPayService;->e(Lcom/adguard/android/service/SamsungPayService;Landroid/content/Context;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    .line 10
    :goto_0
    :try_start_2
    const-string v2, "Error occurred while method running safe with sync"

    .line 11
    invoke-interface {v4, v2, v1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    :goto_1
    sget-object v1, Le7/E;->a:Le7/E;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 13
    monitor-exit v0

    return-void

    :catchall_1
    move-exception v1

    monitor-exit v0

    throw v1
.end method
