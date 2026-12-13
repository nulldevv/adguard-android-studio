.class public final Lt3/b$c;
.super Lkotlin/jvm/internal/r;
.source "CrashReportingManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt3/b;->c()V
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
.field public final synthetic e:Lt3/b;


# direct methods
.method public constructor <init>(Lt3/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt3/b$c;->e:Lt3/b;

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
    invoke-virtual {p0}, Lt3/b$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lt3/b$c;->e:Lt3/b;

    invoke-static {v0}, Lt3/b;->g(Lt3/b;)Lt3/c;

    move-result-object v0

    invoke-interface {v0}, Lt3/c;->i()Z

    move-result v0

    .line 3
    iget-object v1, p0, Lt3/b$c;->e:Lt3/b;

    invoke-virtual {v1}, Lt3/b;->n()Lt3/e;

    move-result-object v1

    invoke-interface {v1}, Lt3/e;->isEnabled()Z

    move-result v1

    if-ne v0, v1, :cond_1

    invoke-static {}, Lt3/b;->f()LC3/n;

    move-result-object v1

    if-eqz v0, :cond_0

    const-string v0, "enabled"

    goto :goto_0

    :cond_0
    const-string v0, "disabled"

    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Sentry is already "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ". Do nothing"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    if-eqz v0, :cond_2

    .line 4
    invoke-static {}, Lt3/b;->f()LC3/n;

    move-result-object v0

    iget-object v1, p0, Lt3/b$c;->e:Lt3/b;

    :try_start_0
    invoke-static {v1}, Lt3/b;->h(Lt3/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v1

    const-string v2, "Sentry can\'t be initialized"

    .line 5
    invoke-interface {v0, v2, v1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_1

    .line 6
    :cond_2
    invoke-static {}, Lt3/b;->f()LC3/n;

    move-result-object v0

    iget-object v1, p0, Lt3/b$c;->e:Lt3/b;

    :try_start_1
    invoke-static {v1}, Lt3/b;->d(Lt3/b;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v1

    const-string v2, "Sentry can\'t be closed"

    .line 7
    invoke-interface {v0, v2, v1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    return-void
.end method
