.class public final Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;
.super Lkotlin/jvm/internal/r;
.source "CompanyStatisticsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u;->a(LN4/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/util/List<",
        "LN4/S<",
        "*>;>;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "LN4/S;",
        "Le7/E;",
        "invoke",
        "(Ljava/util/List;)V",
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
.field public final synthetic e:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LV2/f$f;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LV2/f$f;",
            ">;",
            "Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->i:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->j:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;)V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "$this$entities"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->e:LC5/b;

    invoke-virtual {v2}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV2/f$f;

    if-nez v2, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-virtual {v2}, LV2/f$f;->g()Lt1/c;

    move-result-object v3

    if-nez v3, :cond_1

    return-void

    .line 4
    :cond_1
    invoke-virtual {v2}, LV2/f$f;->h()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2

    new-instance v5, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$h;

    invoke-direct {v5, v4}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$h;-><init>(Ljava/lang/String;)V

    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    :cond_2
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$m;

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->i:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    invoke-direct {v4, v5}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$m;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$l;

    iget-object v7, v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->i:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    invoke-virtual {v2}, LV2/f$f;->e()LV2/f$d;

    move-result-object v8

    invoke-virtual {v2}, LV2/f$f;->f()LV2/f$e;

    move-result-object v9

    invoke-virtual {v2}, LV2/f$f;->i()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v10

    new-instance v11, LC5/a;

    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v11, v5}, LC5/a;-><init>(Ljava/lang/Object;)V

    new-instance v12, LC5/b;

    const/4 v13, 0x0

    const/4 v14, 0x1

    invoke-direct {v12, v13, v14, v13}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    move-object v6, v4

    invoke-direct/range {v6 .. v12}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$l;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;LV2/f$d;LV2/f$e;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$k;

    iget-object v6, v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->i:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    invoke-virtual {v3}, Lt1/c;->e()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v4, v6, v7}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$k;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$g;

    iget-object v6, v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->i:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    invoke-virtual {v2}, LV2/f$f;->l()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    move-result-object v7

    iget-object v8, v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->j:Ljava/lang/String;

    invoke-direct {v4, v6, v7, v8}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ljava/lang/String;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$f;

    iget-object v6, v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->i:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    invoke-virtual {v2}, LV2/f$f;->c()LV2/f$b;

    move-result-object v17

    invoke-virtual {v2}, LV2/f$f;->d()LV2/f$c;

    move-result-object v18

    invoke-virtual {v2}, LV2/f$f;->i()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v19

    new-instance v7, LC5/a;

    invoke-direct {v7, v5}, LC5/a;-><init>(Ljava/lang/Object;)V

    new-instance v5, LC5/b;

    invoke-direct {v5, v13, v14, v13}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    move-object v15, v4

    move-object/from16 v16, v6

    move-object/from16 v20, v7

    move-object/from16 v21, v5

    invoke-direct/range {v15 .. v21}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$f;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;LV2/f$b;LV2/f$c;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$q;

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->i:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    invoke-virtual {v2}, LV2/f$f;->j()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    move-result-object v6

    iget-object v7, v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->j:Ljava/lang/String;

    invoke-direct {v4, v5, v6, v7}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$q;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    invoke-virtual {v2}, LV2/f$f;->k()Ljava/util/List;

    move-result-object v4

    .line 12
    invoke-static {v4}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    const/16 v5, 0xa

    if-eqz v4, :cond_5

    .line 13
    iget-object v14, v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->i:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    iget-object v15, v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->j:Ljava/lang/String;

    .line 14
    new-instance v12, Ljava/util/ArrayList;

    invoke-static {v4, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v12, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 15
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 16
    check-cast v6, Lc1/g;

    .line 17
    new-instance v13, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;

    invoke-virtual {v3}, Lt1/c;->e()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6}, Lc1/g;->c()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6}, Lc1/g;->a()J

    move-result-wide v10

    invoke-virtual {v6}, Lc1/g;->b()J

    move-result-wide v16

    invoke-virtual {v6}, Lc1/g;->d()J

    move-result-wide v18

    move-object v6, v13

    move-object v7, v14

    move-object/from16 v21, v3

    move-object v5, v12

    move-object v3, v13

    move-wide/from16 v12, v16

    move-object/from16 v16, v4

    move-object v4, v14

    move-object v0, v15

    move-wide/from16 v14, v18

    invoke-direct/range {v6 .. v15}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$i;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V

    .line 18
    invoke-interface {v5, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object v15, v0

    move-object v14, v4

    move-object v12, v5

    move-object/from16 v4, v16

    move-object/from16 v3, v21

    const/16 v5, 0xa

    move-object/from16 v0, p0

    goto :goto_0

    :cond_3
    move-object v5, v12

    move-object v4, v14

    move-object v0, v15

    .line 19
    invoke-interface {v1, v5}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 20
    invoke-virtual {v2}, LV2/f$f;->n()Z

    move-result v3

    if-eqz v3, :cond_4

    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$o;

    invoke-direct {v3, v4, v0}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$o;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_4
    move-object/from16 v3, p0

    goto :goto_1

    .line 21
    :cond_5
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$j;

    move-object/from16 v3, p0

    iget-object v4, v3, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->i:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    invoke-direct {v0, v4}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$j;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    :goto_1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$p;

    iget-object v4, v3, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->i:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    invoke-virtual {v2}, LV2/f$f;->b()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    move-result-object v5

    iget-object v6, v3, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->j:Ljava/lang/String;

    invoke-direct {v0, v4, v5, v6}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$p;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    invoke-virtual {v2}, LV2/f$f;->a()Ljava/util/List;

    move-result-object v0

    .line 24
    invoke-static {v0}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_8

    .line 25
    iget-object v14, v3, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->i:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    iget-object v15, v3, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->j:Ljava/lang/String;

    .line 26
    new-instance v12, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v0, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v12, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 28
    check-cast v4, LW2/a;

    .line 29
    new-instance v13, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$a;

    invoke-virtual {v4}, LW2/a;->b()Lh/d$d;

    move-result-object v5

    invoke-virtual {v5}, Lh/d$d;->b()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4}, LW2/a;->b()Lh/d$d;

    move-result-object v5

    invoke-virtual {v5}, Lh/d$d;->a()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4}, LW2/a;->a()J

    move-result-wide v8

    invoke-virtual {v4}, LW2/a;->d()J

    move-result-wide v10

    invoke-virtual {v4}, LW2/a;->c()J

    move-result-wide v16

    move-object v4, v13

    move-object v5, v14

    move-object/from16 v18, v0

    move-object v0, v12

    move-object v3, v13

    move-wide/from16 v12, v16

    invoke-direct/range {v4 .. v13}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V

    .line 30
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object/from16 v3, p0

    move-object v12, v0

    move-object/from16 v0, v18

    goto :goto_2

    :cond_6
    move-object v0, v12

    .line 31
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 32
    invoke-virtual {v2}, LV2/f$f;->m()Z

    move-result v0

    if-eqz v0, :cond_7

    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$n;

    invoke-direct {v0, v14, v15}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$n;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_7
    move-object/from16 v2, p0

    goto :goto_3

    .line 33
    :cond_8
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$b;

    move-object/from16 v2, p0

    iget-object v3, v2, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$u$a;->i:Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;

    invoke-direct {v0, v3}, Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_3
    return-void
.end method
