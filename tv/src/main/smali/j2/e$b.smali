.class public final Lj2/e$b;
.super Lkotlin/jvm/internal/r;
.source "IntegrationReceiver.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj2/e;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V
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
.field public final synthetic e:Landroid/content/Context;

.field public final synthetic i:Landroid/content/Intent;

.field public final synthetic j:Lj2/e;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/content/Intent;Lj2/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lj2/e$b;->e:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lj2/e$b;->i:Landroid/content/Intent;

    .line 4
    .line 5
    iput-object p3, p0, Lj2/e$b;->j:Lj2/e;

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
    invoke-virtual {p0}, Lj2/e$b;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    invoke-static {}, Lj2/e;->b()LF2/a;

    move-result-object v0

    const-string v1, "Starting to process..."

    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lj2/e$b;->e:Landroid/content/Context;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lj2/e$b;->i:Landroid/content/Intent;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string/jumbo v1, "synchronize"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    .line 4
    :cond_1
    iget-object v0, p0, Lj2/e$b;->i:Landroid/content/Intent;

    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    .line 5
    invoke-static {}, Lj2/e;->b()LF2/a;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Action \'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\' received, let\'s notify about the synchronization is needed"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, LF2/a;->info(Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lj2/e$b;->j:Lj2/e;

    invoke-static {v0}, Lj2/e;->a(Lj2/e;)Lp2/e;

    move-result-object v0

    new-instance v1, Lj2/h;

    invoke-direct {v1}, Lj2/h;-><init>()V

    .line 7
    const-class v2, Lj2/h;

    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    invoke-static {}, Lj2/e;->b()LF2/a;

    move-result-object v0

    const-string v1, "Intent processing is finished"

    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V

    return-void

    .line 9
    :cond_2
    :goto_1
    invoke-static {}, Lj2/e;->b()LF2/a;

    move-result-object v0

    const-string v1, "Intent is not suitable"

    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V

    return-void
.end method
