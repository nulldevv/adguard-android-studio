.class public final LG/n$i;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/n;->Nb()V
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
.field public final synthetic e:LG/n;


# direct methods
.method public constructor <init>(LG/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG/n$i;->e:LG/n;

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
    invoke-virtual {p0}, LG/n$i;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    invoke-static {}, LG/n;->Db()LC3/n;

    move-result-object v0

    const-string v1, "Request \'clear all filtering logs\' received"

    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LG/n$i;->e:LG/n;

    invoke-static {v0}, LG/n;->zb(LG/n;)Ljava/util/ArrayDeque;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 4
    :try_start_0
    iget-object v0, p0, LG/n$i;->e:LG/n;

    invoke-static {v0}, LG/n;->Fb(LG/n;)LA1/c;

    move-result-object v0

    invoke-interface {v0}, LA1/c;->L1()V

    .line 5
    iget-object v0, p0, LG/n$i;->e:LG/n;

    const/4 v1, 0x0

    invoke-static {v0, v1}, LG/n;->Jb(LG/n;Lm3/H;)V

    .line 6
    iget-object v0, p0, LG/n$i;->e:LG/n;

    invoke-static {v0}, LG/n;->yb(LG/n;)Lm3/e;

    move-result-object v0

    new-instance v1, LG/o;

    const-string v2, ""

    invoke-direct {v1, v2}, LG/o;-><init>(Ljava/lang/String;)V

    .line 7
    const-class v2, LG/o;

    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 8
    invoke-static {}, LG/n;->Db()LC3/n;

    move-result-object v1

    const-string v2, "Can\'t clear all filtering logs"

    invoke-interface {v1, v2, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
