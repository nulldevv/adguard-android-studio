.class public final LH/y$M;
.super Lkotlin/jvm/internal/r;
.source "FirewallManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/y;->ec(ILH/w;)V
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
.field public final synthetic e:LH/y;

.field public final synthetic i:I

.field public final synthetic j:LH/w;


# direct methods
.method public constructor <init>(LH/y;ILH/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/y$M;->e:LH/y;

    .line 2
    .line 3
    iput p2, p0, LH/y$M;->i:I

    .line 4
    .line 5
    iput-object p3, p0, LH/y$M;->j:LH/w;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH/y$M;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 15

    .line 2
    iget-object v0, p0, LH/y$M;->e:LH/y;

    invoke-static {v0}, LH/y;->fa(LH/y;)Ljava/util/HashMap;

    move-result-object v0

    iget-object v7, p0, LH/y$M;->e:LH/y;

    iget v6, p0, LH/y$M;->i:I

    iget-object v4, p0, LH/y$M;->j:LH/w;

    monitor-enter v0

    .line 3
    :try_start_0
    invoke-virtual {v7}, LH/y;->D2()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {}, LH/y;->O2()LH/y$d;

    move-result-object v1

    invoke-virtual {v1}, LH/y$d;->a()LC3/n;

    move-result-object v1

    const-string v2, "Don\'t show the notification since \'firewall\' notifications are disabled"

    invoke-interface {v1, v2}, LC3/n;->debug(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    goto/16 :goto_1

    .line 4
    :cond_0
    :try_start_1
    invoke-virtual {v7}, LH/y;->H6()Ljava/util/Map;

    move-result-object v1

    .line 5
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LH/z;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Lz1/k;->c()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-static {}, LH/y;->O2()LH/y$d;

    move-result-object v2

    invoke-virtual {v2}, LH/y$d;->a()LC3/n;

    move-result-object v2

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Don\'t show the notification since \'firewall\' notifications for "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " are disabled"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v1}, LC3/n;->debug(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    return-void

    .line 6
    :cond_1
    :try_start_2
    new-instance v8, LH/y$e;

    invoke-virtual {v4}, LH/w;->b()I

    move-result v1

    invoke-direct {v8, v6, v1}, LH/y$e;-><init>(II)V

    .line 7
    invoke-static {v7}, LH/y;->fa(LH/y;)Ljava/util/HashMap;

    move-result-object v1

    invoke-interface {v1, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v1, :cond_2

    monitor-exit v0

    return-void

    .line 8
    :cond_2
    :try_start_3
    invoke-static {v7}, LH/y;->c2(LH/y;)Lh/d;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lh/d;->a(Z)Ljava/util/List;

    move-result-object v1

    .line 9
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lh/d$d;

    invoke-virtual {v3}, Lh/d$d;->c()I

    move-result v3

    if-ne v3, v6, :cond_3

    goto :goto_0

    :cond_4
    const/4 v2, 0x0

    :goto_0
    check-cast v2, Lh/d$d;

    if-eqz v2, :cond_7

    .line 10
    invoke-virtual {v2}, Lh/d$d;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2}, Lh/d$d;->b()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v1

    if-eqz v1, :cond_7

    .line 11
    invoke-virtual {v1}, Le7/n;->a()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v1}, Le7/n;->b()Ljava/lang/Object;

    move-result-object v1

    move-object v5, v1

    check-cast v5, Ljava/lang/String;

    .line 12
    invoke-static {v7}, LH/y;->fa(LH/y;)Ljava/util/HashMap;

    move-result-object v1

    sget-object v2, LH/y$f;->b:LH/y$f;

    invoke-interface {v1, v8, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    new-instance v11, LH/y$M$a;

    move-object v1, v11

    move-object v2, v7

    invoke-direct/range {v1 .. v6}, LH/y$M$a;-><init>(LH/y;Ljava/lang/String;LH/w;Ljava/lang/String;I)V

    .line 14
    invoke-static {v7}, LH/y;->T9(LH/y;)LG0/c;

    move-result-object v9

    sget-object v10, LG0/a;->Firewall:LG0/a;

    const/4 v13, 0x4

    const/4 v14, 0x0

    const/4 v12, 0x0

    invoke-static/range {v9 .. v14}, LS4/f$a;->b(LS4/f;LS4/c;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LS4/e;

    move-result-object v1

    .line 15
    invoke-static {v7}, LH/y;->fa(LH/y;)Ljava/util/HashMap;

    move-result-object v2

    invoke-interface {v2, v8, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    invoke-static {v7}, LH/y;->fa(LH/y;)Ljava/util/HashMap;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/HashMap;->size()I

    move-result v2

    const/4 v3, 0x2

    if-ne v2, v3, :cond_6

    .line 17
    invoke-static {v7}, LH/y;->fa(LH/y;)Ljava/util/HashMap;

    move-result-object v2

    new-instance v3, LH/y$M$b;

    invoke-direct {v3, v1}, LH/y$M$b;-><init>(LS4/e;)V

    invoke-static {v2, v3}, Lx3/o;->a(Ljava/util/Map;Lkotlin/jvm/functions/Function2;)Ljava/util/Map$Entry;

    move-result-object v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-nez v1, :cond_5

    monitor-exit v0

    return-void

    .line 18
    :cond_5
    :try_start_4
    invoke-static {v7}, LH/y;->T9(LH/y;)LG0/c;

    move-result-object v2

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LS4/e;

    invoke-virtual {v2, v1}, LS4/b;->A(LS4/e;)Z

    .line 19
    :cond_6
    sget-object v1, Le7/E;->a:Le7/E;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 20
    monitor-exit v0

    return-void

    .line 21
    :cond_7
    monitor-exit v0

    return-void

    .line 22
    :goto_1
    monitor-exit v0

    throw v1
.end method
