.class public final Lh/d$k;
.super Lkotlin/jvm/internal/r;
.source "AppsProvider.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh/d;->r(Ll1/d$b;)V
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
.field public final synthetic e:Lh/d;

.field public final synthetic i:Ll1/d$b;


# direct methods
.method public constructor <init>(Lh/d;Ll1/d$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh/d$k;->e:Lh/d;

    .line 2
    .line 3
    iput-object p2, p0, Lh/d$k;->i:Ll1/d$b;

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
    invoke-virtual {p0}, Lh/d$k;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, Lh/d$k;->e:Lh/d;

    invoke-static {v0}, Lh/d;->c(Lh/d;)Lm2/a;

    move-result-object v0

    iget-object v1, p0, Lh/d$k;->e:Lh/d;

    iget-object v2, p0, Lh/d$k;->i:Ll1/d$b;

    monitor-enter v0

    :try_start_0
    invoke-static {}, Lh/d;->e()LF2/n;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    :try_start_1
    invoke-static {v1}, Lh/d;->c(Lh/d;)Lm2/a;

    move-result-object v4

    invoke-virtual {v4}, Lm2/a;->d()Z

    move-result v4

    if-eqz v4, :cond_0

    .line 4
    invoke-static {}, Lh/d;->e()LF2/n;

    move-result-object v1

    const-string v2, "No need to handle the package receiver event, the apps box is not yet requested"

    invoke-interface {v1, v2}, LF2/n;->debug(Ljava/lang/String;)V

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {v1}, Lh/d;->c(Lh/d;)Lm2/a;

    move-result-object v4

    new-instance v5, Lh/d$k$a;

    invoke-direct {v5, v2, v1}, Lh/d$k$a;-><init>(Ll1/d$b;Lh/d;)V

    invoke-virtual {v4, v5}, Lm2/a;->f(Lkotlin/jvm/functions/Function1;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    .line 6
    :goto_0
    :try_start_2
    const-string v2, "Error occurred while method running safe with sync"

    .line 7
    invoke-interface {v3, v2, v1}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 8
    :goto_1
    sget-object v1, Lm6/E;->a:Lm6/E;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 9
    monitor-exit v0

    return-void

    :catchall_1
    move-exception v1

    monitor-exit v0

    throw v1
.end method
