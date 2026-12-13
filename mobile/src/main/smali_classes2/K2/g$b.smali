.class public final LK2/g$b;
.super Lkotlin/jvm/internal/r;
.source "TabAssistant.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/g;->D()V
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
.field public final synthetic e:LK2/g;


# direct methods
.method public constructor <init>(LK2/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/g$b;->e:LK2/g;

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
    invoke-virtual {p0}, LK2/g$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LK2/g$b;->e:LK2/g;

    invoke-virtual {v0}, LK2/d;->k()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LK2/g$b;->e:LK2/g;

    monitor-enter v0

    .line 3
    :try_start_0
    invoke-virtual {v1}, LK2/d;->f()V

    .line 4
    invoke-static {v1}, LK2/g;->u(LK2/g;)LC5/b;

    move-result-object v2

    invoke-virtual {v2}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LK2/h$c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v2, :cond_0

    monitor-exit v0

    return-void

    .line 5
    :cond_0
    :try_start_1
    invoke-static {v1}, LK2/g;->s(LK2/g;)LC5/b;

    move-result-object v3

    invoke-virtual {v3, v2}, LC5/b;->e(Ljava/lang/Object;)V

    .line 6
    invoke-virtual {v1}, LK2/g;->F()Landroidx/lifecycle/MutableLiveData;

    move-result-object v2

    invoke-static {v1}, LK2/g;->s(LK2/g;)LC5/b;

    move-result-object v1

    invoke-virtual {v2, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 7
    sget-object v1, Le7/E;->a:Le7/E;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method
