.class public final LH/y$y;
.super Lkotlin/jvm/internal/r;
.source "FirewallManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/y;->Xb(LT0/i;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH/y$y$a;
    }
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
.field public final synthetic e:LH/y;

.field public final synthetic i:LT0/i;


# direct methods
.method public constructor <init>(LH/y;LT0/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/y$y;->e:LH/y;

    .line 2
    .line 3
    iput-object p2, p0, LH/y$y;->i:LT0/i;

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
    invoke-virtual {p0}, LH/y$y;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, LH/y$y;->e:LH/y;

    invoke-static {v0}, LH/y;->fa(LH/y;)Ljava/util/HashMap;

    move-result-object v0

    iget-object v1, p0, LH/y$y;->i:LT0/i;

    iget-object v2, p0, LH/y$y;->e:LH/y;

    monitor-enter v0

    .line 3
    :try_start_0
    invoke-virtual {v1}, LT0/i;->f()LT0/i$d;

    move-result-object v1

    sget-object v3, LH/y$y$a;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v3, v1

    const/4 v3, 0x1

    if-eq v1, v3, :cond_0

    const/4 v3, 0x2

    if-eq v1, v3, :cond_0

    goto :goto_1

    .line 4
    :cond_0
    invoke-static {v2}, LH/y;->fa(LH/y;)Ljava/util/HashMap;

    move-result-object v1

    .line 5
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    .line 6
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LS4/e;

    invoke-static {v2}, LH/y;->T9(LH/y;)LG0/c;

    move-result-object v4

    invoke-virtual {v4, v3}, LS4/b;->k(LS4/e;)V

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_2

    .line 7
    :cond_1
    invoke-static {v2}, LH/y;->fa(LH/y;)Ljava/util/HashMap;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    .line 8
    :goto_1
    sget-object v1, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    monitor-exit v0

    return-void

    :goto_2
    monitor-exit v0

    throw v1
.end method
