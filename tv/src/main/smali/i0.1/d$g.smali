.class public final Li0/d$g;
.super Lkotlin/jvm/internal/r;
.source "IntegrationManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li0/d;->v2(Lj2/f;)V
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
.field public final synthetic e:Li0/d;


# direct methods
.method public constructor <init>(Li0/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li0/d$g;->e:Li0/d;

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
    invoke-virtual {p0}, Li0/d$g;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    sget-object v0, Lj2/b;->l:Lj2/b$b;

    invoke-static {}, Li0/d;->j2()LF2/n;

    move-result-object v0

    const-string v1, "Request \'react to Megazord disconnected\' is starting to process..."

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Li0/d$g;->e:Li0/d;

    invoke-static {v0}, Li0/d;->p2(Li0/d;)Li0/e;

    move-result-object v0

    if-nez v0, :cond_1

    .line 4
    iget-object v0, p0, Li0/d$g;->e:Li0/d;

    invoke-static {v0}, Li0/d;->i2(Li0/d;)LB6/a;

    move-result-object v0

    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LN0/g;

    .line 5
    invoke-virtual {v0}, LN0/g;->r0()Li0/e;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 6
    invoke-virtual {v0}, Li0/e;->e()Lcom/adguard/kit/integration/WorkState;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 7
    sget-object v1, Lcom/adguard/kit/integration/WorkState;->CollectiveWork:Lcom/adguard/kit/integration/WorkState;

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    .line 8
    iget-object v0, p0, Li0/d$g;->e:Li0/d;

    .line 9
    invoke-static {}, Li0/d;->j2()LF2/n;

    move-result-object v1

    const-string v3, "Failed to synchronize functionality state, restarting the protection"

    invoke-interface {v1, v3}, LF2/n;->info(Ljava/lang/String;)V

    .line 10
    invoke-static {v0}, Li0/d;->i2(Li0/d;)LB6/a;

    move-result-object v0

    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LN0/g;

    const/4 v1, 0x0

    const/4 v3, 0x1

    invoke-static {v0, v1, v3, v2}, LN0/g;->T0(LN0/g;ZILjava/lang/Object;)V

    :cond_1
    return-void
.end method
