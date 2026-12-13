.class public final Lcom/adguard/kit/integration/a$b;
.super Lkotlin/jvm/internal/r;
.source "Listener.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/kit/integration/a;->v(BLandroid/os/Bundle;)V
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
.field public final synthetic e:Lcom/adguard/kit/integration/a;

.field public final synthetic i:B

.field public final synthetic j:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lcom/adguard/kit/integration/a;BLandroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/kit/integration/a$b;->e:Lcom/adguard/kit/integration/a;

    .line 2
    .line 3
    iput-byte p2, p0, Lcom/adguard/kit/integration/a$b;->i:B

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/kit/integration/a$b;->j:Landroid/os/Bundle;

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
    invoke-virtual {p0}, Lcom/adguard/kit/integration/a$b;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    invoke-static {}, Lcom/adguard/kit/integration/a;->o0()LF2/n;

    move-result-object v0

    const-string v1, "Request \'react to received bundle\' is starting to process..."

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/adguard/kit/integration/a$b;->e:Lcom/adguard/kit/integration/a;

    invoke-static {v0}, Lcom/adguard/kit/integration/a;->p0(Lcom/adguard/kit/integration/a;)Lkotlin/jvm/functions/Function2;

    move-result-object v0

    iget-byte v1, p0, Lcom/adguard/kit/integration/a$b;->i:B

    invoke-static {v1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v1

    iget-object v2, p0, Lcom/adguard/kit/integration/a$b;->j:Landroid/os/Bundle;

    invoke-interface {v0, v1, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    invoke-static {}, Lcom/adguard/kit/integration/a;->o0()LF2/n;

    move-result-object v0

    const-string v1, "Request processing is finished"

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    return-void
.end method
