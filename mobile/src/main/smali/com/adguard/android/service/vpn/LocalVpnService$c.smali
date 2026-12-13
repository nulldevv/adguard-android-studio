.class public final Lcom/adguard/android/service/vpn/LocalVpnService$c;
.super Lkotlin/jvm/internal/r;
.source "LocalVpnService.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/service/vpn/LocalVpnService;->onStartCommand(Landroid/content/Intent;II)I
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
.field public final synthetic e:Lcom/adguard/android/service/vpn/LocalVpnService;

.field public final synthetic i:Landroid/content/Intent;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public constructor <init>(Lcom/adguard/android/service/vpn/LocalVpnService;Landroid/content/Intent;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->e:Lcom/adguard/android/service/vpn/LocalVpnService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->i:Landroid/content/Intent;

    .line 4
    .line 5
    iput p3, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->j:I

    .line 6
    .line 7
    iput p4, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->k:I

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/vpn/LocalVpnService$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    sget-object v0, LW3/f;->a:LW3/f;

    iget-object v1, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->e:Lcom/adguard/android/service/vpn/LocalVpnService;

    invoke-static {v1}, LG2/c;->a(Landroid/content/Context;)LW3/e;

    move-result-object v1

    invoke-virtual {v0, v1}, LW3/f;->g(LW3/e;)Lm3/s;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->i:Landroid/content/Intent;

    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    .line 4
    sget-object v1, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LC3/a;

    move-result-object v2

    iget v3, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->j:I

    iget v4, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->k:I

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Start executing action="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " flags="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " startId="

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, LC3/a;->info(Ljava/lang/String;)V

    .line 5
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->l(Lcom/adguard/android/service/vpn/LocalVpnService$a;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->e:Lcom/adguard/android/service/vpn/LocalVpnService;

    invoke-static {v2}, Lcom/adguard/android/service/vpn/LocalVpnService;->l(Lcom/adguard/android/service/vpn/LocalVpnService;)V

    goto/16 :goto_2

    .line 6
    :cond_1
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->m(Lcom/adguard/android/service/vpn/LocalVpnService$a;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->e:Lcom/adguard/android/service/vpn/LocalVpnService;

    invoke-virtual {v2, v3}, Lcom/adguard/android/service/vpn/LocalVpnService;->c(Z)V

    goto/16 :goto_2

    .line 7
    :cond_2
    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->e:Lcom/adguard/android/service/vpn/LocalVpnService;

    invoke-static {v2}, Lcom/adguard/android/service/vpn/LocalVpnService;->j(Lcom/adguard/android/service/vpn/LocalVpnService;)Lcom/adguard/android/service/vpn/b;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adguard/android/service/vpn/b;->b()Lcom/adguard/android/service/vpn/b$b;

    move-result-object v2

    sget-object v4, Lcom/adguard/android/service/vpn/b$b;->Started:Lcom/adguard/android/service/vpn/b$b;

    if-ne v2, v4, :cond_3

    .line 8
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LC3/a;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "VPN already started, ignoring system intent (action="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, LC3/a;->info(Ljava/lang/String;)V

    return-void

    .line 9
    :cond_3
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LC3/a;

    move-result-object v2

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "VPN service started with unknown action="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ", checking restore conditions"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, LC3/a;->info(Ljava/lang/String;)V

    .line 10
    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->e:Lcom/adguard/android/service/vpn/LocalVpnService;

    invoke-static {v2}, Lcom/adguard/android/service/vpn/LocalVpnService;->h(Lcom/adguard/android/service/vpn/LocalVpnService;)LY0/c;

    move-result-object v2

    invoke-interface {v2}, LY0/c;->d0()Z

    move-result v2

    const/4 v4, 0x1

    if-eqz v2, :cond_4

    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->e:Lcom/adguard/android/service/vpn/LocalVpnService;

    invoke-static {v2}, Lcom/adguard/android/service/vpn/LocalVpnService;->i(Lcom/adguard/android/service/vpn/LocalVpnService;)La1/a;

    move-result-object v2

    invoke-interface {v2}, La1/a;->e3()Z

    move-result v2

    if-eqz v2, :cond_4

    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->e:Lcom/adguard/android/service/vpn/LocalVpnService;

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const-string v5, "getApplicationContext(...)"

    invoke-static {v2, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->o(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_4

    move v2, v4

    goto :goto_0

    :cond_4
    move v2, v3

    .line 11
    :goto_0
    sget-object v5, Lk3/a;->a:Lk3/a;

    invoke-virtual {v5}, Lk3/a;->e()Z

    move-result v5

    if-eqz v5, :cond_5

    iget-object v5, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->e:Lcom/adguard/android/service/vpn/LocalVpnService;

    invoke-static {v5}, Ly1/f;->a(Lcom/adguard/android/service/vpn/LocalVpnService;)Z

    move-result v5

    goto :goto_1

    :cond_5
    const-string v5, "android.net.VpnService"

    invoke-static {v0, v5}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    :goto_1
    if-eqz v2, :cond_6

    .line 12
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LC3/a;

    move-result-object v2

    const-string v3, "Restoring protection after system VPN start"

    invoke-virtual {v2, v3}, LC3/a;->info(Ljava/lang/String;)V

    .line 13
    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->e:Lcom/adguard/android/service/vpn/LocalVpnService;

    invoke-static {v2}, Lcom/adguard/android/service/vpn/LocalVpnService;->g(Lcom/adguard/android/service/vpn/LocalVpnService;)LT0/g;

    move-result-object v2

    const/4 v3, 0x0

    invoke-static {v2, v3, v4, v3}, LT0/h$a;->a(LT0/h;LC5/c;ILjava/lang/Object;)V

    goto :goto_2

    :cond_6
    if-eqz v5, :cond_7

    .line 14
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LC3/a;

    move-result-object v2

    const-string v3, "Always-on VPN is enabled but restore conditions not met, keeping service alive to avoid restart loop"

    invoke-virtual {v2, v3}, LC3/a;->info(Ljava/lang/String;)V

    goto :goto_2

    .line 15
    :cond_7
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LC3/a;

    move-result-object v2

    const-string v4, "Protection restore conditions not met, stopping service"

    invoke-virtual {v2, v4}, LC3/a;->info(Ljava/lang/String;)V

    .line 16
    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->e:Lcom/adguard/android/service/vpn/LocalVpnService;

    invoke-virtual {v2, v3}, Lcom/adguard/android/service/vpn/LocalVpnService;->c(Z)V

    .line 17
    iget-object v2, p0, Lcom/adguard/android/service/vpn/LocalVpnService$c;->e:Lcom/adguard/android/service/vpn/LocalVpnService;

    invoke-virtual {v2}, Landroid/app/Service;->stopSelf()V

    .line 18
    :goto_2
    invoke-static {v1}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->n(Lcom/adguard/android/service/vpn/LocalVpnService$a;)LC3/a;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Command "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " for the VPN has been executed"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, LC3/a;->info(Ljava/lang/String;)V

    return-void
.end method
