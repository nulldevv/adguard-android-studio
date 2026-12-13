.class public final LW0/d$i;
.super Lkotlin/jvm/internal/r;
.source "StatisticsManager.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW0/d;->u()V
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
.field public final synthetic e:LW0/d;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LW0/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW0/d$i;->e:LW0/d;

    .line 2
    .line 3
    iput-object p2, p0, LW0/d$i;->i:Ljava/lang/Object;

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
    invoke-virtual {p0}, LW0/d$i;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    invoke-static {}, LW0/d;->c()LF2/n;

    move-result-object v0

    const-string v1, "Request \'debounce temporary statistics merge once\' start processing"

    invoke-interface {v0, v1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LW0/d$i;->e:LW0/d;

    invoke-static {v0}, LW0/d;->d(LW0/d;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LW0/d$i;->i:Ljava/lang/Object;

    if-eq v0, v1, :cond_0

    .line 4
    invoke-static {}, LW0/d;->c()LF2/n;

    move-result-object v0

    const-string v1, "The debounced task \'flush all finished temporary statistics\' is processed recently, do nothing"

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    return-void

    .line 5
    :cond_0
    iget-object v0, p0, LW0/d$i;->e:LW0/d;

    invoke-static {v0}, LW0/d;->l(LW0/d;)V

    .line 6
    iget-object v0, p0, LW0/d$i;->e:LW0/d;

    const/4 v1, 0x0

    invoke-static {v0, v1}, LW0/d;->o(LW0/d;Ljava/lang/Object;)V

    .line 7
    iget-object v0, p0, LW0/d$i;->e:LW0/d;

    invoke-static {v0, v1}, LW0/d;->n(LW0/d;Lp2/G;)V

    .line 8
    invoke-static {}, LW0/d;->c()LF2/n;

    move-result-object v0

    const-string v1, "Request \'debounce temporary statistics merge once\' processed"

    invoke-interface {v0, v1}, LF2/n;->debug(Ljava/lang/String;)V

    return-void
.end method
