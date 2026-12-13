.class public final Lcom/adguard/android/receiver/AutomationReceiver$b;
.super Lkotlin/jvm/internal/r;
.source "AutomationReceiver.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/receiver/AutomationReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V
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
.field public final synthetic e:Landroid/content/Intent;

.field public final synthetic i:Landroid/content/Context;

.field public final synthetic j:Lcom/adguard/android/receiver/AutomationReceiver;


# direct methods
.method public constructor <init>(Landroid/content/Intent;Landroid/content/Context;Lcom/adguard/android/receiver/AutomationReceiver;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/receiver/AutomationReceiver$b;->e:Landroid/content/Intent;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/receiver/AutomationReceiver$b;->i:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/receiver/AutomationReceiver$b;->j:Lcom/adguard/android/receiver/AutomationReceiver;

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
    invoke-virtual {p0}, Lcom/adguard/android/receiver/AutomationReceiver$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    invoke-static {}, Lcom/adguard/android/receiver/AutomationReceiver;->b()LC3/n;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/receiver/AutomationReceiver$b;->e:Landroid/content/Intent;

    iget-object v2, p0, Lcom/adguard/android/receiver/AutomationReceiver$b;->i:Landroid/content/Context;

    iget-object v3, p0, Lcom/adguard/android/receiver/AutomationReceiver$b;->j:Lcom/adguard/android/receiver/AutomationReceiver;

    if-eqz v1, :cond_6

    if-nez v2, :cond_0

    goto/16 :goto_3

    .line 3
    :cond_0
    :try_start_0
    sget-object v4, LW3/f;->a:LW3/f;

    invoke-static {v2}, LG2/c;->a(Landroid/content/Context;)LW3/e;

    move-result-object v2

    invoke-virtual {v4, v2}, LW3/f;->g(LW3/e;)Lm3/s;

    .line 4
    invoke-static {}, Lcom/adguard/android/receiver/AutomationReceiver;->b()LC3/n;

    move-result-object v2

    invoke-virtual {v1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Receiver got an action "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v4}, LC3/n;->debug(Ljava/lang/String;)V

    .line 5
    invoke-virtual {v1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_1

    goto :goto_3

    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 6
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v4

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    const-string v6, "password"

    invoke-virtual {v4, v6}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_2

    :cond_2
    move-object v4, v5

    .line 7
    :goto_0
    instance-of v6, v4, Ljava/lang/String;

    if-eqz v6, :cond_3

    check-cast v4, Ljava/lang/String;

    goto :goto_1

    .line 8
    :cond_3
    instance-of v6, v4, Ljava/lang/Integer;

    if-eqz v6, :cond_5

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    .line 9
    :goto_1
    const-string v6, "quiet"

    const/4 v7, 0x0

    invoke-virtual {v1, v6, v7}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v6

    .line 10
    invoke-static {v3}, Lcom/adguard/android/receiver/AutomationReceiver;->a(Lcom/adguard/android/receiver/AutomationReceiver;)Lm/b;

    move-result-object v3

    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_4

    new-instance v5, Ln/a;

    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    invoke-direct {v5, v1}, Ln/a;-><init>(Landroid/os/Bundle;)V

    :cond_4
    invoke-interface {v3, v2, v4, v6, v5}, Lm/b;->Z3(Ljava/lang/String;Ljava/lang/String;ZLn/b;)V

    goto :goto_3

    .line 11
    :cond_5
    invoke-static {}, Lcom/adguard/android/receiver/AutomationReceiver;->b()LC3/n;

    move-result-object v1

    const-string v2, "No password extra specified in intent"

    invoke-interface {v1, v2}, LC3/n;->n(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    .line 12
    :goto_2
    const-string v2, "Error occurred while method running safe"

    .line 13
    invoke-interface {v0, v2, v1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_6
    :goto_3
    return-void
.end method
