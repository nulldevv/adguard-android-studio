.class public final Lcom/adguard/android/receiver/BootUpReceiver$b;
.super Lkotlin/jvm/internal/r;
.source "BootUpReceiver.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/receiver/BootUpReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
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
.field public final synthetic e:Landroid/content/Intent;

.field public final synthetic i:Landroid/content/Context;

.field public final synthetic j:Lcom/adguard/android/receiver/BootUpReceiver;


# direct methods
.method public constructor <init>(Landroid/content/Intent;Landroid/content/Context;Lcom/adguard/android/receiver/BootUpReceiver;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->e:Landroid/content/Intent;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->i:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->j:Lcom/adguard/android/receiver/BootUpReceiver;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/receiver/BootUpReceiver$b;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    invoke-static {}, Lcom/adguard/android/receiver/BootUpReceiver;->b()LF2/n;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->e:Landroid/content/Intent;

    invoke-virtual {v1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Receiver got an action "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->e:Landroid/content/Intent;

    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "android.intent.action.BOOT_COMPLETED"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->e:Landroid/content/Intent;

    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "android.intent.action.QUICKBOOT_POWERON"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->e:Landroid/content/Intent;

    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.htc.intent.action.QUICKBOOT_POWERON"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->e:Landroid/content/Intent;

    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "android.intent.action.MY_PACKAGE_REPLACED"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 4
    :cond_0
    sget-object v0, LZ2/f;->a:LZ2/f;

    iget-object v1, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->i:Landroid/content/Context;

    invoke-static {v1}, LV1/a;->a(Landroid/content/Context;)LZ2/e;

    move-result-object v1

    invoke-virtual {v0, v1}, LZ2/f;->g(LZ2/e;)Lp2/r;

    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->j:Lcom/adguard/android/receiver/BootUpReceiver;

    iget-object v2, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->i:Landroid/content/Context;

    invoke-static {v1}, Lcom/adguard/android/receiver/BootUpReceiver;->a(Lcom/adguard/android/receiver/BootUpReceiver;)Lp2/e;

    move-result-object v3

    invoke-static {v1, v2, v3}, Lcom/adguard/android/receiver/BootUpReceiver;->f(Lcom/adguard/android/receiver/BootUpReceiver;Landroid/content/Context;Lp2/e;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->j:Lcom/adguard/android/receiver/BootUpReceiver;

    iget-object v1, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->i:Landroid/content/Context;

    sget-object v2, Lcom/adguard/android/receiver/BootUpReceiver$b$a;->e:Lcom/adguard/android/receiver/BootUpReceiver$b$a;

    invoke-static {v0, v1, v2}, Lcom/adguard/android/receiver/BootUpReceiver;->g(Lcom/adguard/android/receiver/BootUpReceiver;Landroid/content/Context;LB6/a;)V

    return-void

    .line 6
    :cond_1
    iget-object v1, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->j:Lcom/adguard/android/receiver/BootUpReceiver;

    invoke-static {v1}, Lcom/adguard/android/receiver/BootUpReceiver;->d(Lcom/adguard/android/receiver/BootUpReceiver;)LS0/a;

    move-result-object v1

    invoke-interface {v1}, LS0/a;->r()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->j:Lcom/adguard/android/receiver/BootUpReceiver;

    iget-object v1, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->i:Landroid/content/Context;

    sget-object v2, Lcom/adguard/android/receiver/BootUpReceiver$b$b;->e:Lcom/adguard/android/receiver/BootUpReceiver$b$b;

    invoke-static {v0, v1, v2}, Lcom/adguard/android/receiver/BootUpReceiver;->g(Lcom/adguard/android/receiver/BootUpReceiver;Landroid/content/Context;LB6/a;)V

    return-void

    .line 7
    :cond_2
    iget-object v1, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->j:Lcom/adguard/android/receiver/BootUpReceiver;

    invoke-static {v1}, Lcom/adguard/android/receiver/BootUpReceiver;->e(Lcom/adguard/android/receiver/BootUpReceiver;)LU0/a;

    move-result-object v1

    invoke-interface {v1}, LU0/a;->i0()Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->j:Lcom/adguard/android/receiver/BootUpReceiver;

    iget-object v1, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->i:Landroid/content/Context;

    sget-object v2, Lcom/adguard/android/receiver/BootUpReceiver$b$c;->e:Lcom/adguard/android/receiver/BootUpReceiver$b$c;

    invoke-static {v0, v1, v2}, Lcom/adguard/android/receiver/BootUpReceiver;->g(Lcom/adguard/android/receiver/BootUpReceiver;Landroid/content/Context;LB6/a;)V

    return-void

    :cond_3
    if-eqz v0, :cond_4

    .line 8
    invoke-virtual {v0}, Lp2/r;->c()Ljava/lang/Object;

    .line 9
    :cond_4
    invoke-static {}, Lcom/adguard/android/receiver/BootUpReceiver;->b()LF2/n;

    move-result-object v0

    const-string v1, "Start Core manager on boot"

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 10
    iget-object v0, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->j:Lcom/adguard/android/receiver/BootUpReceiver;

    iget-object v1, p0, Lcom/adguard/android/receiver/BootUpReceiver$b;->i:Landroid/content/Context;

    new-instance v2, Lcom/adguard/android/receiver/BootUpReceiver$b$d;

    invoke-direct {v2, v0}, Lcom/adguard/android/receiver/BootUpReceiver$b$d;-><init>(Lcom/adguard/android/receiver/BootUpReceiver;)V

    invoke-static {v0, v1, v2}, Lcom/adguard/android/receiver/BootUpReceiver;->g(Lcom/adguard/android/receiver/BootUpReceiver;Landroid/content/Context;LB6/a;)V

    return-void
.end method
