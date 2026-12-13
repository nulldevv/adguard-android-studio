.class public final Li0/d$j;
.super Lkotlin/jvm/internal/r;
.source "IntegrationManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li0/d;->y0(Z)V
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

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(Li0/d;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Li0/d$j;->e:Li0/d;

    .line 2
    .line 3
    iput-boolean p2, p0, Li0/d$j;->i:Z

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
    invoke-virtual {p0}, Li0/d$j;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    sget-object v0, Lj2/b;->l:Lj2/b$b;

    invoke-static {}, Li0/d;->j2()LF2/n;

    move-result-object v0

    const-string v1, "Request \'set integration state\' is starting to process..."

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Li0/d$j;->e:Li0/d;

    invoke-static {v0}, Li0/d;->k2(Li0/d;)Lt1/D;

    move-result-object v0

    iget-boolean v1, p0, Li0/d$j;->i:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v0, v1}, Lt1/D;->a(Ljava/lang/Boolean;)V

    .line 4
    iget-object v0, p0, Li0/d$j;->e:Li0/d;

    invoke-static {v0}, Li0/d;->k2(Li0/d;)Lt1/D;

    move-result-object v0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {v0, v1}, Lt1/D;->d(Ljava/lang/Long;)V

    .line 5
    iget-object v0, p0, Li0/d$j;->e:Li0/d;

    invoke-static {v0}, Li0/d;->h2(Li0/d;)Lp2/e;

    move-result-object v0

    new-instance v1, Li0/c$b;

    .line 6
    iget-object v2, p0, Li0/d$j;->e:Li0/d;

    invoke-static {v2}, Li0/d;->o2(Li0/d;)Lj2/d;

    move-result-object v2

    sget-object v3, Lj2/d$d;->b:Lj2/d$d;

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    .line 7
    iget-object v3, p0, Li0/d$j;->e:Li0/d;

    invoke-static {v3}, Li0/d;->p2(Li0/d;)Li0/e;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Li0/e;->e()Lcom/adguard/kit/integration/WorkState;

    move-result-object v3

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    sget-object v4, Lcom/adguard/kit/integration/WorkState;->CollectiveWork:Lcom/adguard/kit/integration/WorkState;

    if-ne v3, v4, :cond_1

    const/4 v3, 0x1

    goto :goto_1

    :cond_1
    const/4 v3, 0x0

    .line 8
    :goto_1
    invoke-direct {v1, v2, v3}, Li0/c$b;-><init>(ZZ)V

    .line 9
    const-class v2, Li0/c$b;

    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
