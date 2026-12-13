.class public final LV2/n$h;
.super Lkotlin/jvm/internal/r;
.source "SubdomainStatisticsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/n;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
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
.field public final synthetic e:LV2/n;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public constructor <init>(LV2/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/n$h;->e:LV2/n;

    .line 2
    .line 3
    iput-object p2, p0, LV2/n$h;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LV2/n$h;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LV2/n$h;->k:Ljava/lang/String;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LV2/n$h;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 18

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, LV2/n$h;->e:LV2/n;

    invoke-static {v1}, LV2/n;->e(LV2/n;)Lj1/c;

    move-result-object v1

    invoke-interface {v1}, Lj1/c;->F2()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v6

    .line 3
    iget-object v1, v0, LV2/n$h;->e:LV2/n;

    invoke-static {v1}, LV2/n;->a(LV2/n;)Lh/d;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lh/d;->a(Z)Ljava/util/List;

    move-result-object v1

    const/16 v2, 0xa

    .line 4
    invoke-static {v1, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-static {v2}, Lf7/L;->d(I)I

    move-result v2

    const/16 v3, 0x10

    invoke-static {v2, v3}, Lz7/l;->c(II)I

    move-result v2

    .line 5
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 6
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 7
    move-object v4, v2

    check-cast v4, Lh/d$d;

    .line 8
    invoke-virtual {v4}, Lh/d$d;->b()Ljava/lang/String;

    move-result-object v4

    .line 9
    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 10
    :cond_0
    new-instance v2, LV2/n$a;

    invoke-direct {v2}, LV2/n$a;-><init>()V

    .line 11
    new-instance v1, LC5/a;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-direct {v1, v4}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 12
    iget-object v4, v0, LV2/n$h;->e:LV2/n;

    invoke-static {v4}, LV2/n;->c(LV2/n;)Lc1/n;

    move-result-object v4

    invoke-static {v6}, Lg/e;->b(Lcom/adguard/android/storage/DatePeriod;)LL5/l;

    move-result-object v5

    iget-object v7, v0, LV2/n$h;->i:Ljava/lang/String;

    invoke-virtual {v4, v5, v7}, Lc1/n;->X(LL5/l;Ljava/lang/String;)Lc1/q;

    move-result-object v4

    .line 13
    invoke-virtual {v4}, Lc1/q;->f()J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v1, v5}, LC5/a;->b(Ljava/lang/Object;)V

    .line 14
    invoke-virtual {v2}, LV2/n$a;->e()LV2/n$d;

    move-result-object v5

    invoke-virtual {v4}, Lc1/q;->a()Lc1/j;

    move-result-object v7

    invoke-virtual {v7}, Lc1/j;->a()J

    move-result-wide v7

    invoke-virtual {v5, v7, v8}, LV2/n$d;->d(J)V

    .line 15
    invoke-virtual {v2}, LV2/n$a;->e()LV2/n$d;

    move-result-object v5

    invoke-virtual {v4}, Lc1/q;->a()Lc1/j;

    move-result-object v7

    invoke-virtual {v7}, Lc1/j;->b()J

    move-result-wide v7

    invoke-virtual {v5, v7, v8}, LV2/n$d;->e(J)V

    .line 16
    invoke-virtual {v2}, LV2/n$a;->e()LV2/n$d;

    move-result-object v5

    invoke-virtual {v4}, Lc1/q;->a()Lc1/j;

    move-result-object v7

    invoke-virtual {v7}, Lc1/j;->c()J

    move-result-wide v7

    invoke-virtual {v5, v7, v8}, LV2/n$d;->f(J)V

    .line 17
    invoke-virtual {v2}, LV2/n$a;->d()LV2/n$b;

    move-result-object v5

    invoke-virtual {v4}, Lc1/q;->e()Lc1/j;

    move-result-object v7

    invoke-virtual {v7}, Lc1/j;->a()J

    move-result-wide v7

    invoke-virtual {v5, v7, v8}, LV2/n$b;->e(J)V

    .line 18
    invoke-virtual {v2}, LV2/n$a;->d()LV2/n$b;

    move-result-object v5

    invoke-virtual {v4}, Lc1/q;->e()Lc1/j;

    move-result-object v7

    invoke-virtual {v7}, Lc1/j;->b()J

    move-result-wide v7

    invoke-virtual {v5, v7, v8}, LV2/n$b;->f(J)V

    .line 19
    invoke-virtual {v2}, LV2/n$a;->d()LV2/n$b;

    move-result-object v5

    invoke-virtual {v4}, Lc1/q;->e()Lc1/j;

    move-result-object v7

    invoke-virtual {v7}, Lc1/j;->c()J

    move-result-wide v7

    invoke-virtual {v5, v7, v8}, LV2/n$b;->d(J)V

    .line 20
    invoke-virtual {v4}, Lc1/q;->c()Ljava/util/List;

    move-result-object v5

    .line 21
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc1/i;

    .line 22
    invoke-virtual {v2}, LV2/n$a;->i()Ljava/util/HashMap;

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

    .line 23
    invoke-virtual {v2}, LV2/n$a;->j()Ljava/util/HashMap;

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

    .line 24
    invoke-virtual {v2}, LV2/n$a;->k()Ljava/util/HashMap;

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

    .line 25
    :cond_1
    invoke-virtual {v4}, Lc1/q;->d()Ljava/util/List;

    move-result-object v5

    .line 26
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lc1/i;

    .line 27
    invoke-virtual {v2}, LV2/n$a;->g()Ljava/util/HashMap;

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

    .line 28
    invoke-virtual {v2}, LV2/n$a;->h()Ljava/util/HashMap;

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

    .line 29
    invoke-virtual {v2}, LV2/n$a;->f()Ljava/util/HashMap;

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

    .line 30
    :cond_2
    invoke-virtual {v4}, Lc1/q;->b()Ljava/util/Map;

    move-result-object v4

    .line 31
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    .line 32
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lc1/c;

    .line 33
    invoke-interface {v3, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    move-object v10, v8

    check-cast v10, Lh/d$d;

    if-nez v10, :cond_3

    goto :goto_3

    .line 34
    :cond_3
    invoke-virtual {v2}, LV2/n$a;->c()Ljava/util/HashMap;

    move-result-object v8

    new-instance v15, LW2/a;

    invoke-virtual {v5}, Lc1/c;->a()J

    move-result-wide v11

    invoke-virtual {v5}, Lc1/c;->c()J

    move-result-wide v13

    invoke-virtual {v5}, Lc1/c;->b()J

    move-result-wide v16

    move-object v9, v15

    move-object v5, v15

    move-wide/from16 v15, v16

    invoke-direct/range {v9 .. v16}, LW2/a;-><init>(Lh/d$d;JJJ)V

    invoke-interface {v8, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    .line 35
    :cond_4
    iget-object v3, v0, LV2/n$h;->e:LV2/n;

    invoke-virtual {v1}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v4

    invoke-static {v3, v6, v4, v5}, LV2/n;->d(LV2/n;Lcom/adguard/android/storage/DatePeriod;J)Lz7/k;

    move-result-object v7

    .line 36
    iget-object v1, v0, LV2/n$h;->e:LV2/n;

    invoke-static {v1}, LV2/n;->b(LV2/n;)LC5/b;

    move-result-object v1

    iget-object v3, v0, LV2/n$h;->j:Ljava/lang/String;

    iget-object v4, v0, LV2/n$h;->k:Ljava/lang/String;

    iget-object v5, v0, LV2/n$h;->i:Ljava/lang/String;

    invoke-virtual/range {v2 .. v7}, LV2/n$a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/storage/DatePeriod;Lz7/k;)LV2/n$f;

    move-result-object v2

    invoke-virtual {v1, v2}, LC5/b;->e(Ljava/lang/Object;)V

    .line 37
    iget-object v1, v0, LV2/n$h;->e:LV2/n;

    invoke-virtual {v1}, LV2/n;->f()Lg5/l;

    move-result-object v1

    iget-object v2, v0, LV2/n$h;->e:LV2/n;

    invoke-static {v2}, LV2/n;->b(LV2/n;)LC5/b;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
