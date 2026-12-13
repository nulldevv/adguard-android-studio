.class public final LS4/a$b;
.super Lkotlin/jvm/internal/r;
.source "BaseNotificationCancelledReceiver.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS4/a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V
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

.field public final synthetic i:LS4/a;

.field public final synthetic j:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Intent;LS4/a;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS4/a$b;->e:Landroid/content/Intent;

    .line 2
    .line 3
    iput-object p2, p0, LS4/a$b;->i:LS4/a;

    .line 4
    .line 5
    iput-object p3, p0, LS4/a$b;->j:Landroid/content/Context;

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
    invoke-virtual {p0}, LS4/a$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LS4/a$b;->e:Landroid/content/Intent;

    .line 3
    iget-object v1, p0, LS4/a$b;->i:LS4/a;

    invoke-static {v1}, LS4/a;->c(LS4/a;)LS4/b;

    move-result-object v1

    invoke-virtual {v1}, LS4/b;->r()Ljava/lang/String;

    move-result-object v1

    const/4 v2, -0x1

    .line 4
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v0

    .line 5
    invoke-static {}, LS4/a;->b()LC3/n;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Notification cancelled broadcast received, notification ID: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 6
    iget-object v1, p0, LS4/a$b;->i:LS4/a;

    invoke-static {v1}, LS4/a;->c(LS4/a;)LS4/b;

    move-result-object v1

    invoke-virtual {v1, v0}, LS4/b;->v(I)V

    .line 7
    iget-object v1, p0, LS4/a$b;->i:LS4/a;

    iget-object v2, p0, LS4/a$b;->j:Landroid/content/Context;

    iget-object v3, p0, LS4/a$b;->e:Landroid/content/Intent;

    invoke-virtual {v1, v2, v3, v0}, LS4/a;->a(Landroid/content/Context;Landroid/content/Intent;I)V

    return-void
.end method
