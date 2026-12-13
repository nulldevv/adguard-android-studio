.class public final LE/l$e;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogManager.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/l;->d2()V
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
.field public final synthetic e:LE/l;


# direct methods
.method public constructor <init>(LE/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/l$e;->e:LE/l;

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
    invoke-virtual {p0}, LE/l$e;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    invoke-static {}, LE/l;->U1()LF2/n;

    move-result-object v0

    const-string v1, "Request \'clear all filtering logs\' received"

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LE/l$e;->e:LE/l;

    invoke-static {v0}, LE/l;->R1(LE/l;)Ljava/util/ArrayDeque;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 4
    :try_start_0
    iget-object v0, p0, LE/l$e;->e:LE/l;

    invoke-static {v0}, LE/l;->W1(LE/l;)Lp1/c;

    move-result-object v0

    invoke-interface {v0}, Lp1/c;->a()V

    .line 5
    iget-object v0, p0, LE/l$e;->e:LE/l;

    const/4 v1, 0x0

    invoke-static {v0, v1}, LE/l;->a2(LE/l;Lp2/G;)V

    .line 6
    iget-object v0, p0, LE/l$e;->e:LE/l;

    invoke-static {v0}, LE/l;->O0(LE/l;)Lp2/e;

    move-result-object v0

    new-instance v1, LE/m;

    const-string v2, ""

    invoke-direct {v1, v2}, LE/m;-><init>(Ljava/lang/String;)V

    .line 7
    const-class v2, LE/m;

    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 8
    invoke-static {}, LE/l;->U1()LF2/n;

    move-result-object v1

    const-string v2, "Can\'t clear all filtering logs"

    invoke-interface {v1, v2, v0}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
