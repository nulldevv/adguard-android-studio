.class public final Lcom/adguard/android/service/StartOnBootService$d;
.super Lkotlin/jvm/internal/r;
.source "StartOnBootService.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/service/StartOnBootService;->l()V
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
.field public final synthetic e:Lcom/adguard/android/service/StartOnBootService;


# direct methods
.method public constructor <init>(Lcom/adguard/android/service/StartOnBootService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/service/StartOnBootService$d;->e:Lcom/adguard/android/service/StartOnBootService;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/StartOnBootService$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    iget-object v0, p0, Lcom/adguard/android/service/StartOnBootService$d;->e:Lcom/adguard/android/service/StartOnBootService;

    invoke-static {v0}, Lcom/adguard/android/service/StartOnBootService;->c(Lcom/adguard/android/service/StartOnBootService;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lcom/adguard/android/service/StartOnBootService;->m:Lcom/adguard/android/service/StartOnBootService$a;

    invoke-static {v0}, Lcom/adguard/android/service/StartOnBootService$a;->n(Lcom/adguard/android/service/StartOnBootService$a;)LC3/a;

    move-result-object v0

    const-string v1, "Service is already started, do nothing"

    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/service/StartOnBootService$d;->e:Lcom/adguard/android/service/StartOnBootService;

    invoke-static {v0}, Lcom/adguard/android/service/StartOnBootService;->b(Lcom/adguard/android/service/StartOnBootService;)LG0/c;

    move-result-object v1

    .line 4
    sget-object v2, LG0/a;->Protection:LG0/a;

    .line 5
    sget-object v0, LG0/c$d;->b:LG0/c$d;

    .line 6
    iget-object v3, p0, Lcom/adguard/android/service/StartOnBootService$d;->e:Lcom/adguard/android/service/StartOnBootService;

    invoke-static {v3}, Lcom/adguard/android/service/StartOnBootService;->e(Lcom/adguard/android/service/StartOnBootService;)Lkotlin/jvm/functions/Function2;

    move-result-object v4

    const/16 v6, 0x8

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v3, v0

    .line 7
    invoke-static/range {v1 .. v7}, LS4/f$a;->a(LS4/f;LS4/c;LS4/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Landroidx/core/app/NotificationCompat$Builder;

    move-result-object v1

    .line 8
    sget-object v2, Lk3/a;->a:Lk3/a;

    invoke-virtual {v2}, Lk3/a;->j()Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    const/high16 v2, 0x40000000    # 2.0f

    goto :goto_0

    :cond_1
    move v2, v3

    .line 9
    :goto_0
    iget-object v4, p0, Lcom/adguard/android/service/StartOnBootService$d;->e:Lcom/adguard/android/service/StartOnBootService;

    invoke-virtual {v0}, LS4/e;->a()I

    move-result v0

    invoke-virtual {v1}, Landroidx/core/app/NotificationCompat$Builder;->build()Landroid/app/Notification;

    move-result-object v1

    const-string v5, "build(...)"

    invoke-static {v1, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4, v0, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/extension/m;->a(Landroid/app/Service;ILandroid/app/Notification;I)V

    .line 10
    iget-object v0, p0, Lcom/adguard/android/service/StartOnBootService$d;->e:Lcom/adguard/android/service/StartOnBootService;

    invoke-static {v0}, Lcom/adguard/android/service/StartOnBootService;->a(Lcom/adguard/android/service/StartOnBootService;)Lm3/e;

    move-result-object v0

    sget-object v1, Lcom/adguard/android/service/StartOnBootService$b;->Started:Lcom/adguard/android/service/StartOnBootService$b;

    .line 11
    const-class v2, Lcom/adguard/android/service/StartOnBootService$b;

    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    iget-object v0, p0, Lcom/adguard/android/service/StartOnBootService$d;->e:Lcom/adguard/android/service/StartOnBootService;

    invoke-static {v0, v3}, Lcom/adguard/android/service/StartOnBootService;->f(Lcom/adguard/android/service/StartOnBootService;Z)V

    return-void
.end method
