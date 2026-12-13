.class public final LV2/f$h;
.super Lkotlin/jvm/internal/r;
.source "CompanyStatisticsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/f;->l(Ljava/lang/String;)V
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
.field public final synthetic e:LV2/f;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LV2/f;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/f$h;->e:LV2/f;

    .line 2
    .line 3
    iput-object p2, p0, LV2/f$h;->i:Ljava/lang/String;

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

.method public static synthetic a(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LV2/f$h;->c(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LV2/f$h;->d(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "$tmp0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final d(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "$tmp0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LV2/f$h;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 17

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, LV2/f$h;->e:LV2/f;

    invoke-static {v1}, LV2/f;->h(LV2/f;)Lj1/c;

    move-result-object v1

    invoke-interface {v1}, Lj1/c;->F2()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v3

    .line 3
    iget-object v1, v0, LV2/f$h;->e:LV2/f;

    invoke-static {v1}, LV2/f;->h(LV2/f;)Lj1/c;

    move-result-object v1

    invoke-interface {v1}, Lj1/c;->c0()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    move-result-object v7

    .line 4
    iget-object v1, v0, LV2/f$h;->e:LV2/f;

    invoke-static {v1}, LV2/f;->a(LV2/f;)Lh/d;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lh/d;->a(Z)Ljava/util/List;

    move-result-object v1

    const/16 v2, 0xa

    .line 5
    invoke-static {v1, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-static {v2}, Lf7/L;->d(I)I

    move-result v2

    const/16 v4, 0x10

    invoke-static {v2, v4}, Lz7/l;->c(II)I

    move-result v2

    .line 6
    new-instance v4, Ljava/util/LinkedHashMap;

    invoke-direct {v4, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 7
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 8
    move-object v5, v2

    check-cast v5, Lh/d$d;

    .line 9
    invoke-virtual {v5}, Lh/d$d;->b()Ljava/lang/String;

    move-result-object v5

    .line 10
    invoke-interface {v4, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 11
    :cond_0
    new-instance v1, LC5/a;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-direct {v1, v2}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 12
    new-instance v2, LV2/f$a;

    iget-object v5, v0, LV2/f$h;->e:LV2/f;

    invoke-direct {v2, v5}, LV2/f$a;-><init>(LV2/f;)V

    .line 13
    iget-object v5, v0, LV2/f$h;->e:LV2/f;

    invoke-static {v5}, LV2/f;->b(LV2/f;)LW2/c;

    move-result-object v5

    iget-object v6, v0, LV2/f$h;->i:Ljava/lang/String;

    invoke-virtual {v5, v6}, LW2/c;->e(Ljava/lang/String;)Lt1/c;

    move-result-object v5

    .line 14
    iget-object v6, v0, LV2/f$h;->e:LV2/f;

    invoke-static {v6}, LV2/f;->g(LV2/f;)Lc1/n;

    move-result-object v6

    .line 15
    invoke-static {v3}, Lg/e;->b(Lcom/adguard/android/storage/DatePeriod;)LL5/l;

    move-result-object v8

    .line 16
    iget-object v9, v0, LV2/f$h;->i:Ljava/lang/String;

    .line 17
    invoke-static {v7}, LW2/f;->a(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    move-result-object v10

    .line 18
    invoke-virtual {v6, v8, v9, v10}, Lc1/n;->U(LL5/l;Ljava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lc1/f;

    move-result-object v6

    .line 19
    invoke-virtual {v6}, Lc1/f;->g()J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v1, v8}, LC5/a;->b(Ljava/lang/Object;)V

    .line 20
    invoke-virtual {v2}, LV2/f$a;->e()LV2/f$d;

    move-result-object v8

    .line 21
    invoke-virtual {v6}, Lc1/f;->a()Lc1/j;

    move-result-object v9

    invoke-virtual {v9}, Lc1/j;->a()J

    move-result-wide v9

    invoke-virtual {v8, v9, v10}, LV2/f$d;->d(J)V

    .line 22
    invoke-virtual {v6}, Lc1/f;->a()Lc1/j;

    move-result-object v9

    invoke-virtual {v9}, Lc1/j;->b()J

    move-result-wide v9

    invoke-virtual {v8, v9, v10}, LV2/f$d;->e(J)V

    .line 23
    invoke-virtual {v6}, Lc1/f;->a()Lc1/j;

    move-result-object v9

    invoke-virtual {v9}, Lc1/j;->c()J

    move-result-wide v9

    invoke-virtual {v8, v9, v10}, LV2/f$d;->f(J)V

    .line 24
    invoke-virtual {v2}, LV2/f$a;->d()LV2/f$b;

    move-result-object v8

    .line 25
    invoke-virtual {v6}, Lc1/f;->e()Lc1/j;

    move-result-object v9

    invoke-virtual {v9}, Lc1/j;->a()J

    move-result-wide v9

    invoke-virtual {v8, v9, v10}, LV2/f$b;->e(J)V

    .line 26
    invoke-virtual {v6}, Lc1/f;->e()Lc1/j;

    move-result-object v9

    invoke-virtual {v9}, Lc1/j;->b()J

    move-result-wide v9

    invoke-virtual {v8, v9, v10}, LV2/f$b;->f(J)V

    .line 27
    invoke-virtual {v6}, Lc1/f;->e()Lc1/j;

    move-result-object v9

    invoke-virtual {v9}, Lc1/j;->c()J

    move-result-wide v9

    invoke-virtual {v8, v9, v10}, LV2/f$b;->d(J)V

    .line 28
    invoke-virtual {v6}, Lc1/f;->c()Ljava/util/List;

    move-result-object v8

    .line 29
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_1

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lc1/i;

    .line 30
    invoke-virtual {v2}, LV2/f$a;->i()Ljava/util/HashMap;

    move-result-object v10

    invoke-virtual {v9}, Lc1/i;->a()J

    move-result-wide v11

    invoke-virtual {v9}, Lc1/i;->b()J

    move-result-wide v13

    invoke-static {v10, v11, v12, v13, v14}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    .line 31
    invoke-virtual {v2}, LV2/f$a;->j()Ljava/util/HashMap;

    move-result-object v10

    invoke-virtual {v9}, Lc1/i;->a()J

    move-result-wide v11

    invoke-virtual {v9}, Lc1/i;->c()J

    move-result-wide v13

    invoke-static {v10, v11, v12, v13, v14}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    .line 32
    invoke-virtual {v2}, LV2/f$a;->k()Ljava/util/HashMap;

    move-result-object v10

    invoke-virtual {v9}, Lc1/i;->a()J

    move-result-wide v11

    invoke-virtual {v9}, Lc1/i;->d()J

    move-result-wide v13

    invoke-static {v10, v11, v12, v13, v14}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    goto :goto_1

    .line 33
    :cond_1
    invoke-virtual {v6}, Lc1/f;->d()Ljava/util/List;

    move-result-object v8

    .line 34
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_2

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lc1/i;

    .line 35
    invoke-virtual {v2}, LV2/f$a;->g()Ljava/util/HashMap;

    move-result-object v10

    invoke-virtual {v9}, Lc1/i;->a()J

    move-result-wide v11

    invoke-virtual {v9}, Lc1/i;->b()J

    move-result-wide v13

    invoke-static {v10, v11, v12, v13, v14}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    .line 36
    invoke-virtual {v2}, LV2/f$a;->h()Ljava/util/HashMap;

    move-result-object v10

    invoke-virtual {v9}, Lc1/i;->a()J

    move-result-wide v11

    invoke-virtual {v9}, Lc1/i;->c()J

    move-result-wide v13

    invoke-static {v10, v11, v12, v13, v14}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    .line 37
    invoke-virtual {v2}, LV2/f$a;->f()Ljava/util/HashMap;

    move-result-object v10

    invoke-virtual {v9}, Lc1/i;->a()J

    move-result-wide v11

    invoke-virtual {v9}, Lc1/i;->d()J

    move-result-wide v13

    invoke-static {v10, v11, v12, v13, v14}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    goto :goto_2

    .line 38
    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    .line 39
    invoke-virtual {v2}, LV2/f$a;->i()Ljava/util/HashMap;

    move-result-object v10

    invoke-virtual {v2}, LV2/f$a;->j()Ljava/util/HashMap;

    move-result-object v11

    .line 40
    invoke-virtual {v2}, LV2/f$a;->k()Ljava/util/HashMap;

    move-result-object v12

    invoke-virtual {v2}, LV2/f$a;->g()Ljava/util/HashMap;

    move-result-object v13

    .line 41
    invoke-virtual {v2}, LV2/f$a;->h()Ljava/util/HashMap;

    move-result-object v14

    invoke-virtual {v2}, LV2/f$a;->f()Ljava/util/HashMap;

    move-result-object v15

    filled-new-array/range {v10 .. v15}, [Ljava/util/HashMap;

    move-result-object v10

    .line 42
    invoke-static {v10}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    .line 43
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_3
    :goto_3
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_4

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/HashMap;

    .line 44
    invoke-virtual {v11}, Ljava/util/HashMap;->size()I

    move-result v12

    const/4 v13, 0x2

    if-ge v12, v13, :cond_3

    const-wide/16 v12, 0x0

    invoke-static {v11, v8, v9, v12, v13}, LW2/d;->a(Ljava/util/HashMap;JJ)Lm5/k;

    goto :goto_3

    .line 45
    :cond_4
    invoke-virtual {v6}, Lc1/f;->b()Ljava/util/HashMap;

    move-result-object v8

    new-instance v9, LV2/f$h$a;

    invoke-direct {v9, v4, v2}, LV2/f$h$a;-><init>(Ljava/util/Map;LV2/f$a;)V

    new-instance v4, LV2/g;

    invoke-direct {v4, v9}, LV2/g;-><init>(Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v8, v4}, Ljava/util/HashMap;->forEach(Ljava/util/function/BiConsumer;)V

    .line 46
    invoke-virtual {v6}, Lc1/f;->f()Ljava/util/Map;

    move-result-object v4

    new-instance v6, LV2/f$h$b;

    invoke-direct {v6, v2}, LV2/f$h$b;-><init>(LV2/f$a;)V

    new-instance v8, LV2/h;

    invoke-direct {v8, v6}, LV2/h;-><init>(Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v4, v8}, Ljava/util/Map;->forEach(Ljava/util/function/BiConsumer;)V

    .line 47
    iget-object v4, v0, LV2/f$h;->e:LV2/f;

    invoke-virtual {v1}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v8

    invoke-static {v4, v3, v8, v9}, LV2/f;->d(LV2/f;Lcom/adguard/android/storage/DatePeriod;J)Lz7/k;

    move-result-object v1

    .line 48
    iget-object v4, v0, LV2/f$h;->e:LV2/f;

    invoke-static {v4}, LV2/f;->f(LV2/f;)LF5/f;

    move-result-object v4

    invoke-virtual {v4}, LF5/f;->a()LF5/e;

    move-result-object v4

    .line 49
    iget-object v6, v0, LV2/f$h;->e:LV2/f;

    invoke-static {v6}, LV2/f;->c(LV2/f;)Lz1/d;

    move-result-object v6

    if-eqz v5, :cond_5

    .line 50
    invoke-virtual {v5}, Lt1/c;->b()Ljava/lang/String;

    move-result-object v8

    goto :goto_4

    :cond_5
    const/4 v8, 0x0

    .line 51
    :goto_4
    invoke-virtual {v4}, LF5/e;->c()Ljava/lang/String;

    move-result-object v9

    .line 52
    invoke-virtual {v4}, LF5/e;->a()Ljava/lang/String;

    move-result-object v4

    .line 53
    invoke-virtual {v6, v8, v9, v4}, Lz1/d;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 54
    iget-object v4, v0, LV2/f$h;->e:LV2/f;

    invoke-static {v4}, LV2/f;->h(LV2/f;)Lj1/c;

    move-result-object v4

    invoke-interface {v4}, Lj1/c;->n()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    move-result-object v8

    .line 55
    iget-object v4, v0, LV2/f$h;->e:LV2/f;

    invoke-static {v4}, LV2/f;->h(LV2/f;)Lj1/c;

    move-result-object v4

    invoke-interface {v4}, Lj1/c;->r()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    move-result-object v9

    .line 56
    iget-object v4, v0, LV2/f$h;->e:LV2/f;

    invoke-static {v4}, LV2/f;->e(LV2/f;)LC5/b;

    move-result-object v10

    if-nez v5, :cond_6

    .line 57
    sget-object v11, Lt1/c;->g:Lt1/c$a;

    iget-object v13, v0, LV2/f$h;->i:Ljava/lang/String;

    const/4 v15, 0x4

    const/16 v16, 0x0

    const/4 v14, 0x0

    move-object v12, v13

    invoke-static/range {v11 .. v16}, Lt1/c$a;->b(Lt1/c$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lt1/c;

    move-result-object v4

    goto :goto_5

    :cond_6
    move-object v4, v5

    :goto_5
    move-object v5, v1

    .line 58
    invoke-virtual/range {v2 .. v9}, LV2/f$a;->a(Lcom/adguard/android/storage/DatePeriod;Lt1/c;Lz7/k;Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)LV2/f$f;

    move-result-object v1

    .line 59
    invoke-virtual {v10, v1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 60
    iget-object v1, v0, LV2/f$h;->e:LV2/f;

    invoke-virtual {v1}, LV2/f;->j()Lg5/l;

    move-result-object v1

    iget-object v2, v0, LV2/f$h;->e:LV2/f;

    invoke-static {v2}, LV2/f;->e(LV2/f;)LC5/b;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
