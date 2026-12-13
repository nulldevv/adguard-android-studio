.class public final Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;
.super Lkotlin/jvm/internal/r;
.source "ProtectionStateForegroundService.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l;->invoke()V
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

.field public final synthetic i:I

.field public final synthetic j:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;


# direct methods
.method public constructor <init>(Landroid/content/Intent;ILcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;->e:Landroid/content/Intent;

    .line 2
    .line 3
    iput p2, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;->i:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;->j:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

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
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;->e:Landroid/content/Intent;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;->e:Landroid/content/Intent;

    if-eqz v2, :cond_1

    const-string v3, "service state"

    invoke-virtual {v2, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    sget-object v3, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

    invoke-static {v3}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->o(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LX3/c;

    move-result-object v3

    sget-object v4, Lcom/adguard/android/service/protectionstate/c;->g:Lcom/adguard/android/service/protectionstate/c$a;

    invoke-interface {v3, v2, v4}, LX3/c;->b(Ljava/lang/String;LX3/a;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adguard/android/service/protectionstate/c;

    goto :goto_1

    :cond_1
    move-object v2, v1

    .line 4
    :goto_1
    iget-object v3, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;->e:Landroid/content/Intent;

    if-eqz v3, :cond_2

    const-string v4, "data changed event"

    invoke-virtual {v3, v4}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v3

    goto :goto_2

    :cond_2
    move-object v3, v1

    :goto_2
    instance-of v4, v3, Lg1/a$a;

    if-eqz v4, :cond_3

    check-cast v3, Lg1/a$a;

    goto :goto_3

    :cond_3
    move-object v3, v1

    .line 5
    :goto_3
    iget-object v4, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;->e:Landroid/content/Intent;

    const/4 v5, 0x0

    if-eqz v4, :cond_4

    const-string v6, "outbound proxy enabled"

    invoke-virtual {v4, v6, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v4

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    goto :goto_4

    :cond_4
    move-object v4, v1

    .line 6
    :goto_4
    iget-object v6, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;->e:Landroid/content/Intent;

    if-eqz v6, :cond_5

    const-string v7, "outbound proxy name"

    invoke-virtual {v6, v7}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v6

    goto :goto_5

    :cond_5
    move-object v6, v1

    :goto_5
    instance-of v7, v6, Ljava/lang/String;

    if-eqz v7, :cond_6

    check-cast v6, Ljava/lang/String;

    goto :goto_6

    :cond_6
    move-object v6, v1

    .line 7
    :goto_6
    iget-object v7, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;->e:Landroid/content/Intent;

    if-eqz v7, :cond_7

    const-string v1, "integration enabled"

    invoke-virtual {v7, v1, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 8
    :cond_7
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v5}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    sget-object v1, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$a;->a:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$a;

    goto :goto_8

    :cond_8
    if-eqz v6, :cond_b

    .line 9
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-nez v1, :cond_9

    goto :goto_7

    .line 10
    :cond_9
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    sget-object v1, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$c;->a:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$c;

    goto :goto_8

    .line 11
    :cond_a
    new-instance v1, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$d;

    invoke-direct {v1, v6}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$d;-><init>(Ljava/lang/String;)V

    goto :goto_8

    .line 12
    :cond_b
    :goto_7
    sget-object v1, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$b;->a:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$b;

    .line 13
    :goto_8
    sget-object v4, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

    invoke-static {v4}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->p(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LC3/a;

    move-result-object v4

    iget v5, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;->i:I

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Received command: action="

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " state="

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v7, " startId="

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, LC3/a;->info(Ljava/lang/String;)V

    .line 14
    iget-object v4, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;->j:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    invoke-static {v4, v0, v2, v3, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->h(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;Ljava/lang/String;Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V

    return-void
.end method
