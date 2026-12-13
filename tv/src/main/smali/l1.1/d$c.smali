.class public final Ll1/d$c;
.super Lkotlin/jvm/internal/r;
.source "PackageReceiver.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll1/d;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V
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

.field public final synthetic i:Ll1/d;


# direct methods
.method public constructor <init>(Landroid/content/Intent;Ll1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll1/d$c;->e:Landroid/content/Intent;

    .line 2
    .line 3
    iput-object p2, p0, Ll1/d$c;->i:Ll1/d;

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
    invoke-virtual {p0}, Ll1/d$c;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    invoke-static {}, Ll1/d;->a()LF2/n;

    move-result-object v0

    iget-object v1, p0, Ll1/d$c;->e:Landroid/content/Intent;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Intent received, phase \'beginning\' , intent: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Ll1/d$c;->i:Ll1/d;

    iget-object v1, p0, Ll1/d$c;->e:Landroid/content/Intent;

    invoke-static {v0, v1}, Ll1/d;->b(Ll1/d;Landroid/content/Intent;)V

    .line 4
    invoke-static {}, Ll1/d;->a()LF2/n;

    move-result-object v0

    const-string v1, "Intent received, phase \'intent has been handled\'"

    invoke-interface {v0, v1}, LF2/n;->debug(Ljava/lang/String;)V

    return-void
.end method
