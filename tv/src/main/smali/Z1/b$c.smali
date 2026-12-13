.class public final LZ1/b$c;
.super Lkotlin/jvm/internal/r;
.source "StartupViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ1/b;->v()V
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
.field public final synthetic e:LZ1/b;


# direct methods
.method public constructor <init>(LZ1/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ1/b$c;->e:LZ1/b;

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
    invoke-virtual {p0}, LZ1/b$c;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LZ1/b$c;->e:LZ1/b;

    invoke-static {v0}, LZ1/b;->f(LZ1/b;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-static {}, LZ1/b;->c()LF2/n;

    move-result-object v0

    iget-object v1, p0, LZ1/b$c;->e:LZ1/b;

    .line 4
    :try_start_0
    invoke-static {v1}, LZ1/b;->e(LZ1/b;)LB6/a;

    move-result-object v2

    invoke-interface {v2}, LB6/a;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lm0/i;

    invoke-interface {v2}, Lm0/i;->b()V

    const/4 v2, 0x0

    .line 5
    invoke-static {v1, v2}, LZ1/b;->k(LZ1/b;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    .line 6
    const-string v2, "Failed to retire the migration receipt"

    .line 7
    invoke-interface {v0, v2, v1}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 8
    :cond_0
    :goto_0
    iget-object v0, p0, LZ1/b$c;->e:LZ1/b;

    invoke-static {v0}, LZ1/b;->h(LZ1/b;)LZ1/a;

    move-result-object v1

    invoke-static {v0, v1}, LZ1/b;->g(LZ1/b;LZ1/a;)V

    return-void
.end method
