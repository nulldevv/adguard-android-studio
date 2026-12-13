.class public final Lq/c$h;
.super Lkotlin/jvm/internal/r;
.source "ConflictCaseManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq/c;->r2(LE/m;)V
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
.field public final synthetic e:Lq/c;

.field public final synthetic i:LE/m;


# direct methods
.method public constructor <init>(Lq/c;LE/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq/c$h;->e:Lq/c;

    .line 2
    .line 3
    iput-object p2, p0, Lq/c$h;->i:LE/m;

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
    invoke-virtual {p0}, Lq/c$h;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lq/c$h;->e:Lq/c;

    invoke-static {v0}, Lq/c;->W1(Lq/c;)Lq/e;

    move-result-object v0

    sget-object v1, Lq/e;->Standby:Lq/e;

    if-ne v0, v1, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lq/c$h;->e:Lq/c;

    iget-object v1, p0, Lq/c$h;->i:LE/m;

    invoke-virtual {v1}, LE/m;->a()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lq/c$h;->e:Lq/c;

    invoke-static {v2}, Lq/c;->T1(Lq/c;)LS0/a;

    move-result-object v2

    invoke-interface {v2}, LS0/a;->q0()Lcom/adguard/android/storage/RoutingMode;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lq/c;->a2(Lq/c;Ljava/lang/String;Lcom/adguard/android/storage/RoutingMode;)Lq/a;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 4
    iget-object v1, p0, Lq/c$h;->e:Lq/c;

    filled-new-array {v0}, [Lq/a;

    move-result-object v0

    invoke-static {v1, v0}, Lq/c;->c2(Lq/c;[Lq/a;)V

    :cond_1
    return-void
.end method
