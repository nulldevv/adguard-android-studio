.class public final LB1/f$a;
.super Lkotlin/jvm/internal/r;
.source "DatabaseAdapterInitDecorator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LB1/f;-><init>(Lh4/a;Ljava/util/Map;Ljava/util/Set;Lm3/N;)V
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
.field public final synthetic e:LB1/f;


# direct methods
.method public constructor <init>(LB1/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB1/f$a;->e:LB1/f;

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
    invoke-virtual {p0}, LB1/f$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    :try_start_0
    invoke-static {}, LB1/f;->R()LC3/n;

    move-result-object v0

    const-string v1, "Initializing database adapter..."

    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LB1/f$a;->e:LB1/f;

    invoke-static {v0}, LB1/f;->K(LB1/f;)V

    .line 4
    iget-object v0, p0, LB1/f$a;->e:LB1/f;

    invoke-static {v0}, LB1/f;->D(LB1/f;)V

    .line 5
    invoke-static {}, LB1/f;->R()LC3/n;

    move-result-object v0

    const-string v1, "Database adapter initialized"

    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    :goto_0
    iget-object v0, p0, LB1/f$a;->e:LB1/f;

    invoke-static {v0}, LB1/f;->X(LB1/f;)Lm3/k;

    move-result-object v0

    invoke-virtual {v0}, Lm3/k;->c()V

    goto :goto_1

    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    invoke-static {}, LB1/f;->R()LC3/n;

    move-result-object v1

    const-string v2, "Database adapter initialization failed"

    invoke-interface {v1, v2, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :goto_1
    return-void

    :catchall_1
    move-exception v0

    .line 8
    iget-object v1, p0, LB1/f$a;->e:LB1/f;

    invoke-static {v1}, LB1/f;->X(LB1/f;)Lm3/k;

    move-result-object v1

    invoke-virtual {v1}, Lm3/k;->c()V

    throw v0
.end method
