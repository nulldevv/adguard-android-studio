.class public final LI2/i$i;
.super Lkotlin/jvm/internal/r;
.source "AppDetailsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/i;->m(Z)V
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
.field public final synthetic e:LI2/i;

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(LI2/i;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/i$i;->e:LI2/i;

    .line 2
    .line 3
    iput-boolean p2, p0, LI2/i$i;->i:Z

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
    invoke-virtual {p0}, LI2/i$i;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, LI2/i$i;->e:LI2/i;

    invoke-static {v0}, LI2/i;->h(LI2/i;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, LI2/i$i;->e:LI2/i;

    iget-boolean v2, p0, LI2/i$i;->i:Z

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    .line 3
    invoke-static {v1}, LI2/i;->f(LI2/i;)LJ/i;

    move-result-object v3

    new-instance v4, LI2/i$i$a;

    invoke-direct {v4, v2}, LI2/i$i$a;-><init>(Z)V

    invoke-interface {v3, v0, v4}, LJ/i;->T6(ILkotlin/jvm/functions/Function1;)Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 4
    invoke-static {v1}, LI2/i;->c(LI2/i;)LJ/h;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v1}, LI2/i;->f(LI2/i;)LJ/i;

    move-result-object v1

    invoke-interface {v1}, LJ/i;->C1()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v0, v1}, LJ/h;->e(Ljava/util/Map;)V

    :cond_0
    return-void
.end method
