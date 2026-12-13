.class public final LK2/c$b;
.super Lkotlin/jvm/internal/r;
.source "HomeTabAssistant.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/c;->v(I)V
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
.field public final synthetic e:LK2/c;

.field public final synthetic i:I


# direct methods
.method public constructor <init>(LK2/c;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/c$b;->e:LK2/c;

    .line 2
    .line 3
    iput p2, p0, LK2/c$b;->i:I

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
    invoke-virtual {p0}, LK2/c$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, LK2/c$b;->e:LK2/c;

    invoke-virtual {v0}, LK2/d;->k()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LK2/c$b;->e:LK2/c;

    iget v2, p0, LK2/c$b;->i:I

    monitor-enter v0

    .line 3
    :try_start_0
    invoke-virtual {v1}, LK2/d;->f()V

    .line 4
    sget-object v3, Lg5/k;->a:Lg5/k;

    invoke-static {v1}, LK2/c;->t(LK2/c;)Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v3, v4}, Lg5/k;->g(Landroid/content/Context;)Z

    move-result v3

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-nez v3, :cond_0

    invoke-static {v1}, LK2/c;->u(LK2/c;)LO0/a;

    move-result-object v3

    invoke-interface {v3}, LO0/a;->o0()Z

    move-result v3

    if-nez v3, :cond_0

    invoke-static {v1}, LK2/c;->u(LK2/c;)LO0/a;

    move-result-object v3

    invoke-interface {v3}, LO0/a;->v3()I

    move-result v3

    const/4 v6, 0x3

    if-ne v3, v6, :cond_0

    move v4, v5

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_2

    .line 5
    :cond_0
    :goto_0
    invoke-static {v1}, LK2/c;->u(LK2/c;)LO0/a;

    move-result-object v3

    invoke-interface {v3}, LO0/a;->S1()Z

    move-result v3

    xor-int/2addr v3, v5

    .line 6
    invoke-static {v1}, LK2/c;->u(LK2/c;)LO0/a;

    move-result-object v5

    invoke-interface {v5}, LO0/a;->A2()Z

    move-result v5

    if-nez v2, :cond_1

    .line 7
    invoke-static {v1}, LK2/c;->r(LK2/c;)LC5/b;

    move-result-object v2

    new-instance v6, LK2/a$a$b;

    invoke-direct {v6, v4, v3, v5}, LK2/a$a$b;-><init>(ZZZ)V

    invoke-virtual {v2, v6}, LC5/b;->e(Ljava/lang/Object;)V

    goto :goto_1

    .line 8
    :cond_1
    invoke-static {v1}, LK2/c;->r(LK2/c;)LC5/b;

    move-result-object v5

    new-instance v6, LK2/a$a$a;

    invoke-direct {v6, v4, v2, v3}, LK2/a$a$a;-><init>(ZIZ)V

    invoke-virtual {v5, v6}, LC5/b;->e(Ljava/lang/Object;)V

    .line 9
    :goto_1
    invoke-static {v1}, LK2/c;->s(LK2/c;)Lg5/l;

    move-result-object v2

    invoke-static {v1}, LK2/c;->r(LK2/c;)LC5/b;

    move-result-object v1

    invoke-virtual {v2, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 10
    sget-object v1, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    monitor-exit v0

    return-void

    :goto_2
    monitor-exit v0

    throw v1
.end method
