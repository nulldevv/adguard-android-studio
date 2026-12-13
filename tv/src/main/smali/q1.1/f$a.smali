.class public final Lq1/f$a;
.super Lkotlin/jvm/internal/r;
.source "DatabaseAdapterInitDecorator.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq1/f;-><init>(Lk3/a;Ljava/util/Map;Ljava/util/Set;Lp2/M;)V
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
.field public final synthetic e:Lq1/f;


# direct methods
.method public constructor <init>(Lq1/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq1/f$a;->e:Lq1/f;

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
    invoke-virtual {p0}, Lq1/f$a;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    :try_start_0
    invoke-static {}, Lq1/f;->S()LF2/n;

    move-result-object v0

    const-string v1, "Initializing database adapter..."

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lq1/f$a;->e:Lq1/f;

    invoke-static {v0}, Lq1/f;->J(Lq1/f;)V

    .line 4
    iget-object v0, p0, Lq1/f$a;->e:Lq1/f;

    invoke-static {v0}, Lq1/f;->B(Lq1/f;)V

    .line 5
    invoke-static {}, Lq1/f;->S()LF2/n;

    move-result-object v0

    const-string v1, "Database adapter initialized"

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    :goto_0
    iget-object v0, p0, Lq1/f$a;->e:Lq1/f;

    invoke-static {v0}, Lq1/f;->T(Lq1/f;)Lp2/j;

    move-result-object v0

    invoke-virtual {v0}, Lp2/j;->c()V

    goto :goto_1

    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    invoke-static {}, Lq1/f;->S()LF2/n;

    move-result-object v1

    const-string v2, "Database adapter initialization failed"

    invoke-interface {v1, v2, v0}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :goto_1
    return-void

    :catchall_1
    move-exception v0

    .line 8
    iget-object v1, p0, Lq1/f$a;->e:Lq1/f;

    invoke-static {v1}, Lq1/f;->T(Lq1/f;)Lp2/j;

    move-result-object v1

    invoke-virtual {v1}, Lp2/j;->c()V

    throw v0
.end method
