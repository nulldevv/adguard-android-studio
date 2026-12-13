.class public final LI2/e$d;
.super Lkotlin/jvm/internal/r;
.source "ConnectivityManager.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/e;->n()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/e$d$a;
    }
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
.field public final synthetic e:LI2/e;


# direct methods
.method public constructor <init>(LI2/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/e$d;->e:LI2/e;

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
    invoke-virtual {p0}, LI2/e$d;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 17

    move-object/from16 v1, p0

    .line 2
    iget-object v0, v1, LI2/e$d;->e:LI2/e;

    invoke-static {v0}, LI2/e;->d(LI2/e;)Ljava/util/ArrayList;

    move-result-object v2

    iget-object v0, v1, LI2/e$d;->e:LI2/e;

    .line 3
    monitor-enter v2

    .line 4
    :try_start_0
    invoke-static {}, LI2/e;->c()LF2/n;

    move-result-object v3

    invoke-static {v0}, LI2/e;->d(LI2/e;)Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Let\'s configure the new Connectivity state, the current networks size: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4}, LF2/n;->debug(Ljava/lang/String;)V

    .line 5
    invoke-static {v0}, LI2/e;->d(LI2/e;)Ljava/util/ArrayList;

    move-result-object v3

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, LI2/k;

    invoke-virtual {v6}, LI2/k;->j()LI2/j;

    move-result-object v6

    sget-object v7, LI2/j;->Available:LI2/j;

    if-ne v6, v7, :cond_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :cond_1
    move-object v4, v5

    :goto_0
    check-cast v4, LI2/k;

    if-eqz v4, :cond_2

    invoke-virtual {v4}, LI2/k;->j()LI2/j;

    move-result-object v3

    if-nez v3, :cond_6

    .line 6
    :cond_2
    invoke-static {v0}, LI2/e;->d(LI2/e;)Ljava/util/ArrayList;

    move-result-object v3

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, LI2/k;

    invoke-virtual {v6}, LI2/k;->j()LI2/j;

    move-result-object v6

    sget-object v7, LI2/j;->Connecting:LI2/j;

    if-ne v6, v7, :cond_3

    move-object v5, v4

    :cond_4
    check-cast v5, LI2/k;

    if-eqz v5, :cond_5

    invoke-virtual {v5}, LI2/k;->j()LI2/j;

    move-result-object v3

    goto :goto_1

    .line 7
    :cond_5
    sget-object v3, LI2/j;->Unavailable:LI2/j;

    .line 8
    :cond_6
    :goto_1
    new-instance v4, Lkotlin/jvm/internal/D;

    invoke-direct {v4}, Lkotlin/jvm/internal/D;-><init>()V

    .line 9
    invoke-static {v0}, LI2/e;->d(LI2/e;)Ljava/util/ArrayList;

    move-result-object v5

    .line 10
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 11
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_7
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_8

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, LI2/k;

    .line 12
    invoke-virtual {v8}, LI2/k;->j()LI2/j;

    move-result-object v9

    sget-object v10, LI2/j;->Available:LI2/j;

    sget-object v11, LI2/j;->Connecting:LI2/j;

    filled-new-array {v10, v11}, [LI2/j;

    move-result-object v10

    invoke-static {v9, v10}, LA2/k;->a(Ljava/lang/Enum;[Ljava/lang/Enum;)Z

    move-result v9

    if-eqz v9, :cond_7

    invoke-virtual {v8}, LI2/k;->j()LI2/j;

    move-result-object v8

    if-ne v8, v3, :cond_7

    .line 13
    invoke-interface {v6, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 14
    :cond_8
    invoke-static {}, LI2/e;->c()LF2/n;

    move-result-object v5

    .line 15
    new-instance v7, Ljava/util/ArrayList;

    const/16 v15, 0xa

    invoke-static {v6, v15}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 16
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_3
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_9

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .line 17
    check-cast v9, LI2/k;

    .line 18
    invoke-virtual {v9}, LI2/k;->l()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    move-result-object v10

    invoke-virtual {v9}, LI2/k;->j()LI2/j;

    move-result-object v9

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v10, ": "

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    .line 19
    invoke-interface {v7, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 20
    :cond_9
    const-string v8, ","

    const-string v9, "["

    const-string v10, "]"

    const/16 v14, 0x38

    const/16 v16, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    move v1, v15

    move-object/from16 v15, v16

    invoke-static/range {v7 .. v15}, Ln6/q;->v0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "Using the following checkers for state aggregation: "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v5, v7}, LF2/n;->debug(Ljava/lang/String;)V

    .line 21
    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v6, v1}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_a

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .line 23
    check-cast v8, LI2/k;

    .line 24
    invoke-virtual {v8}, LI2/k;->m()Z

    move-result v8

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    .line 25
    invoke-interface {v5, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 26
    :cond_a
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v5, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    iput-boolean v5, v4, Lkotlin/jvm/internal/D;->e:Z

    .line 27
    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v6, v1}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v5, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 28
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 29
    check-cast v6, LI2/k;

    .line 30
    invoke-virtual {v6}, LI2/k;->l()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    move-result-object v6

    .line 31
    invoke-interface {v5, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_5

    .line 32
    :cond_b
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v1

    const/4 v6, 0x1

    if-eqz v1, :cond_d

    .line 33
    invoke-static {v0}, LI2/e;->d(LI2/e;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_c

    sget-object v1, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->None:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    goto :goto_6

    .line 34
    :cond_c
    invoke-static {v0}, LI2/e;->d(LI2/e;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {v1}, Ln6/q;->x0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LI2/k;

    invoke-virtual {v1}, LI2/k;->l()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    move-result-object v1

    goto :goto_6

    .line 35
    :cond_d
    invoke-static {v5}, Ln6/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->size()I

    move-result v1

    if-ne v1, v6, :cond_e

    const/4 v1, 0x0

    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    goto :goto_6

    .line 36
    :cond_e
    invoke-virtual {v0}, LI2/e;->a()LI2/f;

    move-result-object v1

    invoke-virtual {v1}, LI2/f;->b()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    move-result-object v1

    invoke-static {v0, v5, v1}, LI2/e;->g(LI2/e;Ljava/util/List;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    move-result-object v1

    .line 37
    invoke-static {}, LI2/e;->c()LF2/n;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "Multiple network types detected: "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ", keeping current: "

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v7, v5}, LF2/n;->debug(Ljava/lang/String;)V

    .line 38
    :goto_6
    sget-object v5, LI2/e$d$a;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v5, v1

    if-eq v1, v6, :cond_12

    const/4 v5, 0x2

    if-eq v1, v5, :cond_11

    const/4 v5, 0x3

    if-eq v1, v5, :cond_10

    const/4 v4, 0x4

    if-ne v1, v4, :cond_f

    .line 39
    new-instance v1, LI2/m;

    invoke-virtual {v0}, LI2/e;->k()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v3, v4}, LI2/m;-><init>(LI2/j;Ljava/lang/String;)V

    goto :goto_7

    :cond_f
    new-instance v0, Lm6/l;

    invoke-direct {v0}, Lm6/l;-><init>()V

    throw v0

    .line 40
    :cond_10
    new-instance v1, LI2/c;

    invoke-virtual {v0}, LI2/e;->k()Ljava/lang/String;

    move-result-object v5

    iget-boolean v4, v4, Lkotlin/jvm/internal/D;->e:Z

    invoke-direct {v1, v3, v5, v4}, LI2/c;-><init>(LI2/j;Ljava/lang/String;Z)V

    goto :goto_7

    .line 41
    :cond_11
    new-instance v1, LI2/d;

    iget-boolean v4, v4, Lkotlin/jvm/internal/D;->e:Z

    invoke-direct {v1, v3, v4}, LI2/d;-><init>(LI2/j;Z)V

    goto :goto_7

    .line 42
    :cond_12
    new-instance v1, LI2/l;

    invoke-direct {v1}, LI2/l;-><init>()V

    .line 43
    :goto_7
    invoke-static {v0, v1}, LI2/e;->i(LI2/e;LI2/f;)V

    .line 44
    sget-object v0, Lm6/E;->a:Lm6/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    monitor-exit v2

    return-void

    :goto_8
    monitor-exit v2

    throw v0
.end method
