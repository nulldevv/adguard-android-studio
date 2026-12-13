.class public final LV2/j$h;
.super Lkotlin/jvm/internal/r;
.source "DomainStatisticsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/j;->h(Ljava/lang/String;Ljava/lang/String;)V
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
.field public final synthetic e:LV2/j;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(LV2/j;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/j$h;->e:LV2/j;

    .line 2
    .line 3
    iput-object p2, p0, LV2/j$h;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LV2/j$h;->j:Ljava/lang/String;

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
    invoke-virtual {p0}, LV2/j$h;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 19

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, LV2/j$h;->e:LV2/j;

    invoke-static {v1}, LV2/j;->e(LV2/j;)Lj1/c;

    move-result-object v1

    invoke-interface {v1}, Lj1/c;->F2()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v1

    .line 3
    iget-object v2, v0, LV2/j$h;->e:LV2/j;

    invoke-static {v2}, LV2/j;->a(LV2/j;)Lh/d;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Lh/d;->a(Z)Ljava/util/List;

    move-result-object v2

    const/16 v3, 0xa

    .line 4
    invoke-static {v2, v3}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-static {v3}, Lf7/L;->d(I)I

    move-result v3

    const/16 v4, 0x10

    invoke-static {v3, v4}, Lz7/l;->c(II)I

    move-result v3

    .line 5
    new-instance v4, Ljava/util/LinkedHashMap;

    invoke-direct {v4, v3}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 6
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 7
    move-object v5, v3

    check-cast v5, Lh/d$d;

    .line 8
    invoke-virtual {v5}, Lh/d$d;->b()Ljava/lang/String;

    move-result-object v5

    .line 9
    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 10
    :cond_0
    new-instance v2, LV2/j$a;

    invoke-direct {v2}, LV2/j$a;-><init>()V

    .line 11
    new-instance v3, LC5/a;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-direct {v3, v5}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 12
    iget-object v5, v0, LV2/j$h;->e:LV2/j;

    invoke-static {v5}, LV2/j;->c(LV2/j;)Lc1/n;

    move-result-object v5

    invoke-static {v1}, Lg/e;->b(Lcom/adguard/android/storage/DatePeriod;)LL5/l;

    move-result-object v6

    iget-object v7, v0, LV2/j$h;->i:Ljava/lang/String;

    invoke-virtual {v5, v6, v7}, Lc1/n;->V(LL5/l;Ljava/lang/String;)Lc1/h;

    move-result-object v5

    .line 13
    invoke-virtual {v5}, Lc1/h;->f()J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v3, v6}, LC5/a;->b(Ljava/lang/Object;)V

    .line 14
    invoke-virtual {v2}, LV2/j$a;->e()LV2/j$d;

    move-result-object v6

    .line 15
    invoke-virtual {v5}, Lc1/h;->a()Lc1/j;

    move-result-object v7

    invoke-virtual {v7}, Lc1/j;->a()J

    move-result-wide v7

    invoke-virtual {v6, v7, v8}, LV2/j$d;->d(J)V

    .line 16
    invoke-virtual {v5}, Lc1/h;->a()Lc1/j;

    move-result-object v7

    invoke-virtual {v7}, Lc1/j;->b()J

    move-result-wide v7

    invoke-virtual {v6, v7, v8}, LV2/j$d;->e(J)V

    .line 17
    invoke-virtual {v5}, Lc1/h;->a()Lc1/j;

    move-result-object v7

    invoke-virtual {v7}, Lc1/j;->c()J

    move-result-wide v7

    invoke-virtual {v6, v7, v8}, LV2/j$d;->f(J)V

    .line 18
    invoke-virtual {v2}, LV2/j$a;->d()LV2/j$b;

    move-result-object v6

    .line 19
    invoke-virtual {v5}, Lc1/h;->e()Lc1/j;

    move-result-object v7

    invoke-virtual {v7}, Lc1/j;->a()J

    move-result-wide v7

    invoke-virtual {v6, v7, v8}, LV2/j$b;->e(J)V

    .line 20
    invoke-virtual {v5}, Lc1/h;->e()Lc1/j;

    move-result-object v7

    invoke-virtual {v7}, Lc1/j;->b()J

    move-result-wide v7

    invoke-virtual {v6, v7, v8}, LV2/j$b;->f(J)V

    .line 21
    invoke-virtual {v5}, Lc1/h;->e()Lc1/j;

    move-result-object v7

    invoke-virtual {v7}, Lc1/j;->c()J

    move-result-wide v7

    invoke-virtual {v6, v7, v8}, LV2/j$b;->d(J)V

    .line 22
    invoke-virtual {v5}, Lc1/h;->c()Ljava/util/List;

    move-result-object v6

    .line 23
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc1/i;

    .line 24
    invoke-virtual {v2}, LV2/j$a;->i()Ljava/util/HashMap;

    move-result-object v8

    invoke-virtual {v7}, Lc1/i;->a()J

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    new-instance v10, Lm5/k;

    invoke-virtual {v7}, Lc1/i;->a()J

    move-result-wide v11

    invoke-virtual {v7}, Lc1/i;->b()J

    move-result-wide v13

    invoke-direct {v10, v11, v12, v13, v14}, Lm5/k;-><init>(JJ)V

    invoke-interface {v8, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    invoke-virtual {v2}, LV2/j$a;->j()Ljava/util/HashMap;

    move-result-object v8

    invoke-virtual {v7}, Lc1/i;->a()J

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    new-instance v10, Lm5/k;

    invoke-virtual {v7}, Lc1/i;->a()J

    move-result-wide v11

    invoke-virtual {v7}, Lc1/i;->c()J

    move-result-wide v13

    invoke-direct {v10, v11, v12, v13, v14}, Lm5/k;-><init>(JJ)V

    invoke-interface {v8, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    invoke-virtual {v2}, LV2/j$a;->k()Ljava/util/HashMap;

    move-result-object v8

    invoke-virtual {v7}, Lc1/i;->a()J

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    new-instance v10, Lm5/k;

    invoke-virtual {v7}, Lc1/i;->a()J

    move-result-wide v11

    invoke-virtual {v7}, Lc1/i;->d()J

    move-result-wide v13

    invoke-direct {v10, v11, v12, v13, v14}, Lm5/k;-><init>(JJ)V

    invoke-interface {v8, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    .line 27
    :cond_1
    invoke-virtual {v5}, Lc1/h;->d()Ljava/util/List;

    move-result-object v6

    .line 28
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc1/i;

    .line 29
    invoke-virtual {v2}, LV2/j$a;->g()Ljava/util/HashMap;

    move-result-object v8

    invoke-virtual {v7}, Lc1/i;->a()J

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    new-instance v10, Lm5/k;

    invoke-virtual {v7}, Lc1/i;->a()J

    move-result-wide v11

    invoke-virtual {v7}, Lc1/i;->b()J

    move-result-wide v13

    invoke-direct {v10, v11, v12, v13, v14}, Lm5/k;-><init>(JJ)V

    invoke-interface {v8, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    invoke-virtual {v2}, LV2/j$a;->h()Ljava/util/HashMap;

    move-result-object v8

    invoke-virtual {v7}, Lc1/i;->a()J

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    new-instance v10, Lm5/k;

    invoke-virtual {v7}, Lc1/i;->a()J

    move-result-wide v11

    invoke-virtual {v7}, Lc1/i;->c()J

    move-result-wide v13

    invoke-direct {v10, v11, v12, v13, v14}, Lm5/k;-><init>(JJ)V

    invoke-interface {v8, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    invoke-virtual {v2}, LV2/j$a;->f()Ljava/util/HashMap;

    move-result-object v8

    invoke-virtual {v7}, Lc1/i;->a()J

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    new-instance v10, Lm5/k;

    invoke-virtual {v7}, Lc1/i;->a()J

    move-result-wide v11

    invoke-virtual {v7}, Lc1/i;->d()J

    move-result-wide v13

    invoke-direct {v10, v11, v12, v13, v14}, Lm5/k;-><init>(JJ)V

    invoke-interface {v8, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    .line 32
    :cond_2
    invoke-virtual {v5}, Lc1/h;->b()Ljava/util/Map;

    move-result-object v6

    .line 33
    invoke-interface {v6}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_4

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Map$Entry;

    .line 34
    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc1/c;

    .line 35
    invoke-interface {v4, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    move-object v11, v9

    check-cast v11, Lh/d$d;

    if-nez v11, :cond_3

    goto :goto_3

    .line 36
    :cond_3
    invoke-virtual {v2}, LV2/j$a;->c()Ljava/util/HashMap;

    move-result-object v9

    new-instance v14, LW2/a;

    invoke-virtual {v7}, Lc1/c;->a()J

    move-result-wide v12

    invoke-virtual {v7}, Lc1/c;->c()J

    move-result-wide v15

    invoke-virtual {v7}, Lc1/c;->b()J

    move-result-wide v17

    move-object v10, v14

    move-object v7, v14

    move-wide v14, v15

    move-wide/from16 v16, v17

    invoke-direct/range {v10 .. v17}, LW2/a;-><init>(Lh/d$d;JJJ)V

    invoke-interface {v9, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    .line 37
    :cond_4
    invoke-virtual {v2}, LV2/j$a;->m()Ljava/util/HashMap;

    move-result-object v4

    invoke-virtual {v5}, Lc1/h;->g()Ljava/util/Map;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 38
    iget-object v4, v0, LV2/j$h;->e:LV2/j;

    invoke-virtual {v3}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v5

    invoke-static {v4, v1, v5, v6}, LV2/j;->d(LV2/j;Lcom/adguard/android/storage/DatePeriod;J)Lz7/k;

    move-result-object v3

    .line 39
    iget-object v4, v0, LV2/j$h;->e:LV2/j;

    invoke-static {v4}, LV2/j;->b(LV2/j;)LC5/b;

    move-result-object v4

    iget-object v5, v0, LV2/j$h;->j:Ljava/lang/String;

    iget-object v6, v0, LV2/j$h;->i:Ljava/lang/String;

    invoke-virtual {v2, v5, v6, v1, v3}, LV2/j$a;->a(Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/storage/DatePeriod;Lz7/k;)LV2/j$f;

    move-result-object v1

    invoke-virtual {v4, v1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 40
    iget-object v1, v0, LV2/j$h;->e:LV2/j;

    invoke-virtual {v1}, LV2/j;->f()Lg5/l;

    move-result-object v1

    iget-object v2, v0, LV2/j$h;->e:LV2/j;

    invoke-static {v2}, LV2/j;->b(LV2/j;)LC5/b;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
