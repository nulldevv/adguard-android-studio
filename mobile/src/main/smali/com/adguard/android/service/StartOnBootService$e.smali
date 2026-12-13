.class public final Lcom/adguard/android/service/StartOnBootService$e;
.super Lkotlin/jvm/internal/r;
.source "StartOnBootService.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/service/StartOnBootService;->m()V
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
    iput-object p1, p0, Lcom/adguard/android/service/StartOnBootService$e;->e:Lcom/adguard/android/service/StartOnBootService;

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
    invoke-virtual {p0}, Lcom/adguard/android/service/StartOnBootService$e;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/service/StartOnBootService$e;->e:Lcom/adguard/android/service/StartOnBootService;

    invoke-static {v0}, Lcom/adguard/android/service/StartOnBootService;->c(Lcom/adguard/android/service/StartOnBootService;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/adguard/android/service/StartOnBootService;->m:Lcom/adguard/android/service/StartOnBootService$a;

    invoke-static {v0}, Lcom/adguard/android/service/StartOnBootService$a;->n(Lcom/adguard/android/service/StartOnBootService$a;)LC3/a;

    move-result-object v0

    const-string v1, "Service has not been started, do nothing"

    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/service/StartOnBootService$e;->e:Lcom/adguard/android/service/StartOnBootService;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/app/Service;->stopForeground(Z)V

    .line 4
    iget-object v0, p0, Lcom/adguard/android/service/StartOnBootService$e;->e:Lcom/adguard/android/service/StartOnBootService;

    invoke-static {v0}, Lcom/adguard/android/service/StartOnBootService;->b(Lcom/adguard/android/service/StartOnBootService;)LG0/c;

    move-result-object v0

    sget-object v2, LG0/c$d;->b:LG0/c$d;

    invoke-virtual {v0, v2}, LS4/b;->k(LS4/e;)V

    .line 5
    iget-object v0, p0, Lcom/adguard/android/service/StartOnBootService$e;->e:Lcom/adguard/android/service/StartOnBootService;

    invoke-virtual {v0}, Landroid/app/Service;->stopSelf()V

    .line 6
    iget-object v0, p0, Lcom/adguard/android/service/StartOnBootService$e;->e:Lcom/adguard/android/service/StartOnBootService;

    invoke-static {v0}, Lcom/adguard/android/service/StartOnBootService;->a(Lcom/adguard/android/service/StartOnBootService;)Lm3/e;

    move-result-object v0

    sget-object v2, Lcom/adguard/android/service/StartOnBootService$b;->Stopped:Lcom/adguard/android/service/StartOnBootService$b;

    .line 7
    const-class v3, Lcom/adguard/android/service/StartOnBootService$b;

    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v3

    invoke-interface {v0, v3, v2}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    iget-object v0, p0, Lcom/adguard/android/service/StartOnBootService$e;->e:Lcom/adguard/android/service/StartOnBootService;

    invoke-static {v0, v1}, Lcom/adguard/android/service/StartOnBootService;->f(Lcom/adguard/android/service/StartOnBootService;Z)V

    return-void
.end method
