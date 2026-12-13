.class public final LV2/e$j;
.super Lkotlin/jvm/internal/r;
.source "ApplicationStatisticsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/e;->m(Ljava/lang/String;)V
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
.field public final synthetic e:LV2/e;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LV2/e;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/e$j;->e:LV2/e;

    .line 2
    .line 3
    iput-object p2, p0, LV2/e$j;->i:Ljava/lang/String;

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
    invoke-virtual {p0}, LV2/e$j;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 14

    .line 2
    iget-object v0, p0, LV2/e$j;->e:LV2/e;

    invoke-static {v0}, LV2/e;->h(LV2/e;)Lj1/c;

    move-result-object v0

    invoke-interface {v0}, Lj1/c;->F2()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v5

    .line 3
    iget-object v0, p0, LV2/e$j;->e:LV2/e;

    invoke-static {v0}, LV2/e;->b(LV2/e;)Lh/d;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-static {v0, v1, v2, v3}, Lh/l$a;->a(Lh/l;ZILjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, LV2/e$j;->i:Ljava/lang/String;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Lh/d$d;

    invoke-virtual {v4}, Lh/d$d;->b()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    move-object v3, v2

    :cond_1
    move-object v4, v3

    check-cast v4, Lh/d$d;

    if-nez v4, :cond_2

    .line 4
    iget-object v0, p0, LV2/e$j;->e:LV2/e;

    .line 5
    invoke-static {v0}, LV2/e;->c(LV2/e;)LC5/b;

    move-result-object v1

    invoke-virtual {v1}, LC5/b;->d()V

    .line 6
    invoke-virtual {v0}, LV2/e;->j()Lg5/l;

    move-result-object v1

    invoke-static {v0}, LV2/e;->c(LV2/e;)LC5/b;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void

    .line 7
    :cond_2
    new-instance v1, LV2/e$b;

    invoke-direct {v1}, LV2/e$b;-><init>()V

    .line 8
    new-instance v0, LC5/a;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-direct {v0, v2}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 9
    iget-object v2, p0, LV2/e$j;->e:LV2/e;

    invoke-static {v2}, LV2/e;->f(LV2/e;)Lc1/n;

    move-result-object v2

    invoke-static {v5}, Lg/e;->b(Lcom/adguard/android/storage/DatePeriod;)LL5/l;

    move-result-object v3

    iget-object v6, p0, LV2/e$j;->i:Ljava/lang/String;

    invoke-virtual {v2, v3, v6}, Lc1/n;->T(LL5/l;Ljava/lang/String;)Lc1/d;

    move-result-object v2

    .line 10
    invoke-virtual {v2}, Lc1/d;->f()J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v0, v3}, LC5/a;->b(Ljava/lang/Object;)V

    .line 11
    invoke-virtual {v1}, LV2/e$b;->d()LV2/e$e;

    move-result-object v3

    .line 12
    invoke-virtual {v2}, Lc1/d;->a()Lc1/j;

    move-result-object v6

    invoke-virtual {v6}, Lc1/j;->a()J

    move-result-wide v6

    invoke-virtual {v3, v6, v7}, LV2/e$e;->d(J)V

    .line 13
    invoke-virtual {v2}, Lc1/d;->a()Lc1/j;

    move-result-object v6

    invoke-virtual {v6}, Lc1/j;->b()J

    move-result-wide v6

    invoke-virtual {v3, v6, v7}, LV2/e$e;->e(J)V

    .line 14
    invoke-virtual {v2}, Lc1/d;->a()Lc1/j;

    move-result-object v6

    invoke-virtual {v6}, Lc1/j;->c()J

    move-result-wide v6

    invoke-virtual {v3, v6, v7}, LV2/e$e;->f(J)V

    .line 15
    invoke-virtual {v1}, LV2/e$b;->c()LV2/e$c;

    move-result-object v3

    .line 16
    invoke-virtual {v2}, Lc1/d;->e()Lc1/j;

    move-result-object v6

    invoke-virtual {v6}, Lc1/j;->a()J

    move-result-wide v6

    invoke-virtual {v3, v6, v7}, LV2/e$c;->e(J)V

    .line 17
    invoke-virtual {v2}, Lc1/d;->e()Lc1/j;

    move-result-object v6

    invoke-virtual {v6}, Lc1/j;->b()J

    move-result-wide v6

    invoke-virtual {v3, v6, v7}, LV2/e$c;->f(J)V

    .line 18
    invoke-virtual {v2}, Lc1/d;->e()Lc1/j;

    move-result-object v6

    invoke-virtual {v6}, Lc1/j;->c()J

    move-result-wide v6

    invoke-virtual {v3, v6, v7}, LV2/e$c;->d(J)V

    .line 19
    invoke-virtual {v2}, Lc1/d;->b()Ljava/util/List;

    move-result-object v3

    .line 20
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc1/i;

    .line 21
    invoke-virtual {v1}, LV2/e$b;->h()Ljava/util/HashMap;

    move-result-object v7

    invoke-virtual {v6}, Lc1/i;->a()J

    move-result-wide v8

    invoke-virtual {v6}, Lc1/i;->b()J

    move-result-wide v10

    invoke-static {v7, v8, v9, v10, v11}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    .line 22
    invoke-virtual {v1}, LV2/e$b;->i()Ljava/util/HashMap;

    move-result-object v7

    invoke-virtual {v6}, Lc1/i;->a()J

    move-result-wide v8

    invoke-virtual {v6}, Lc1/i;->c()J

    move-result-wide v10

    invoke-static {v7, v8, v9, v10, v11}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    .line 23
    invoke-virtual {v1}, LV2/e$b;->j()Ljava/util/HashMap;

    move-result-object v7

    invoke-virtual {v6}, Lc1/i;->a()J

    move-result-wide v8

    invoke-virtual {v6}, Lc1/i;->d()J

    move-result-wide v10

    invoke-static {v7, v8, v9, v10, v11}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    goto :goto_0

    .line 24
    :cond_3
    invoke-virtual {v2}, Lc1/d;->c()Ljava/util/List;

    move-result-object v3

    .line 25
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc1/i;

    .line 26
    invoke-virtual {v1}, LV2/e$b;->f()Ljava/util/HashMap;

    move-result-object v7

    invoke-virtual {v6}, Lc1/i;->a()J

    move-result-wide v8

    invoke-virtual {v6}, Lc1/i;->b()J

    move-result-wide v10

    invoke-static {v7, v8, v9, v10, v11}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    .line 27
    invoke-virtual {v1}, LV2/e$b;->e()Ljava/util/HashMap;

    move-result-object v7

    invoke-virtual {v6}, Lc1/i;->a()J

    move-result-wide v8

    invoke-virtual {v6}, Lc1/i;->c()J

    move-result-wide v10

    invoke-static {v7, v8, v9, v10, v11}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    .line 28
    invoke-virtual {v1}, LV2/e$b;->g()Ljava/util/HashMap;

    move-result-object v7

    invoke-virtual {v6}, Lc1/i;->a()J

    move-result-wide v8

    invoke-virtual {v6}, Lc1/i;->d()J

    move-result-wide v10

    invoke-static {v7, v8, v9, v10, v11}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    goto :goto_1

    .line 29
    :cond_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    .line 30
    invoke-virtual {v1}, LV2/e$b;->h()Ljava/util/HashMap;

    move-result-object v8

    invoke-virtual {v1}, LV2/e$b;->i()Ljava/util/HashMap;

    move-result-object v9

    .line 31
    invoke-virtual {v1}, LV2/e$b;->j()Ljava/util/HashMap;

    move-result-object v10

    invoke-virtual {v1}, LV2/e$b;->f()Ljava/util/HashMap;

    move-result-object v11

    .line 32
    invoke-virtual {v1}, LV2/e$b;->g()Ljava/util/HashMap;

    move-result-object v12

    invoke-virtual {v1}, LV2/e$b;->e()Ljava/util/HashMap;

    move-result-object v13

    filled-new-array/range {v8 .. v13}, [Ljava/util/HashMap;

    move-result-object v3

    .line 33
    invoke-static {v3}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    .line 34
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_5
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/HashMap;

    .line 35
    invoke-virtual {v8}, Ljava/util/HashMap;->size()I

    move-result v9

    const/4 v10, 0x2

    if-ge v9, v10, :cond_5

    const-wide/16 v9, 0x0

    invoke-static {v8, v6, v7, v9, v10}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    goto :goto_2

    .line 36
    :cond_6
    invoke-virtual {v2}, Lc1/d;->d()Ljava/util/Map;

    move-result-object v2

    .line 37
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    .line 38
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc1/e;

    .line 39
    invoke-virtual {v1}, LV2/e$b;->b()Ljava/util/HashMap;

    move-result-object v7

    invoke-interface {v7, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    .line 40
    :cond_7
    iget-object v2, p0, LV2/e$j;->e:LV2/e;

    invoke-virtual {v0}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v6

    invoke-static {v2, v5, v6, v7}, LV2/e;->g(LV2/e;Lcom/adguard/android/storage/DatePeriod;J)Lz7/k;

    move-result-object v6

    .line 41
    iget-object v0, p0, LV2/e$j;->e:LV2/e;

    invoke-virtual {v4}, Lh/d$d;->c()I

    move-result v2

    invoke-static {v0, v2}, LV2/e;->a(LV2/e;I)LV2/e$a;

    move-result-object v7

    .line 42
    iget-object v0, p0, LV2/e$j;->e:LV2/e;

    invoke-static {v0}, LV2/e;->c(LV2/e;)LC5/b;

    move-result-object v0

    iget-object v2, p0, LV2/e$j;->e:LV2/e;

    invoke-static {v2}, LV2/e;->d(LV2/e;)Landroid/content/Context;

    move-result-object v2

    iget-object v3, p0, LV2/e$j;->i:Ljava/lang/String;

    invoke-virtual/range {v1 .. v7}, LV2/e$b;->a(Landroid/content/Context;Ljava/lang/String;Lh/d$d;Lcom/adguard/android/storage/DatePeriod;Lz7/k;LV2/e$a;)LV2/e$h;

    move-result-object v1

    invoke-virtual {v0, v1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 43
    iget-object v0, p0, LV2/e$j;->e:LV2/e;

    invoke-virtual {v0}, LV2/e;->j()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LV2/e$j;->e:LV2/e;

    invoke-static {v1}, LV2/e;->c(LV2/e;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
