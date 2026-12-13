.class public final Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;
.super Lkotlin/jvm/internal/r;
.source "DomainStatisticsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t;->a(LN4/J;)V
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
            "LV2/j$f;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LV2/j$f;",
            ">;",
            "Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->i:Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->invoke(Ljava/util/List;)V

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
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->e:LC5/b;

    invoke-virtual {v2}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV2/j$f;

    if-nez v2, :cond_0

    return-void

    .line 3
    :cond_0
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$p;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->i:Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;

    invoke-virtual {v2}, LV2/j$f;->h()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v4, v5}, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$p;-><init>(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Ljava/lang/String;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$h;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->i:Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;

    invoke-virtual {v2}, LV2/j$f;->g()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v5

    invoke-virtual {v2}, LV2/j$f;->f()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2}, LV2/j$f;->h()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v3, v4, v5, v6, v7}, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$h;-><init>(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$j;

    iget-object v9, v0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->i:Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;

    invoke-virtual {v2}, LV2/j$f;->d()LV2/j$d;

    move-result-object v10

    invoke-virtual {v2}, LV2/j$f;->e()LV2/j$e;

    move-result-object v11

    invoke-virtual {v2}, LV2/j$f;->g()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v12

    new-instance v13, LC5/a;

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v13, v4}, LC5/a;-><init>(Ljava/lang/Object;)V

    new-instance v14, LC5/b;

    const/4 v5, 0x0

    const/4 v6, 0x1

    invoke-direct {v14, v5, v6, v5}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    move-object v8, v3

    invoke-direct/range {v8 .. v14}, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$j;-><init>(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;LV2/j$d;LV2/j$e;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$g;

    iget-object v7, v0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->i:Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;

    invoke-virtual {v2}, LV2/j$f;->b()LV2/j$b;

    move-result-object v17

    invoke-virtual {v2}, LV2/j$f;->c()LV2/j$c;

    move-result-object v18

    invoke-virtual {v2}, LV2/j$f;->g()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v19

    new-instance v8, LC5/a;

    invoke-direct {v8, v4}, LC5/a;-><init>(Ljava/lang/Object;)V

    new-instance v4, LC5/b;

    invoke-direct {v4, v5, v6, v5}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    move-object v15, v3

    move-object/from16 v16, v7

    move-object/from16 v20, v8

    move-object/from16 v21, v4

    invoke-direct/range {v15 .. v21}, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;LV2/j$b;LV2/j$c;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$i;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->i:Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;

    invoke-virtual {v2}, LV2/j$f;->h()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v4, v5}, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$i;-><init>(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Ljava/lang/String;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$o;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->i:Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;

    invoke-direct {v3, v4}, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$o;-><init>(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    invoke-virtual {v2}, LV2/j$f;->k()Ljava/util/List;

    move-result-object v3

    .line 10
    invoke-static {v3}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    const/16 v4, 0xa

    if-eqz v3, :cond_3

    .line 11
    iget-object v14, v0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->i:Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;

    .line 12
    new-instance v15, Ljava/util/ArrayList;

    invoke-static {v3, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v15, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    .line 14
    check-cast v5, Lc1/g;

    .line 15
    new-instance v12, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$m;

    invoke-virtual {v2}, LV2/j$f;->f()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2}, LV2/j$f;->h()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5}, Lc1/g;->c()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5}, Lc1/g;->a()J

    move-result-wide v10

    invoke-virtual {v5}, Lc1/g;->b()J

    move-result-wide v16

    invoke-virtual {v5}, Lc1/g;->d()J

    move-result-wide v18

    move-object v5, v12

    move-object v6, v14

    move-object v4, v12

    move-wide/from16 v12, v16

    move-object/from16 v16, v3

    move-object v3, v14

    move-object v0, v15

    move-wide/from16 v14, v18

    invoke-direct/range {v5 .. v15}, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$m;-><init>(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJ)V

    .line 16
    invoke-interface {v0, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    const/16 v4, 0xa

    move-object v15, v0

    move-object v14, v3

    move-object/from16 v3, v16

    move-object/from16 v0, p0

    goto :goto_0

    :cond_1
    move-object v3, v14

    move-object v0, v15

    .line 17
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 18
    invoke-virtual {v2}, LV2/j$f;->j()Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$l;

    invoke-virtual {v2}, LV2/j$f;->f()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, LV2/j$f;->h()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v0, v3, v4, v5}, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$l;-><init>(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2
    move-object/from16 v3, p0

    goto :goto_1

    .line 19
    :cond_3
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$n;

    move-object/from16 v3, p0

    iget-object v4, v3, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->i:Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;

    invoke-direct {v0, v4}, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$n;-><init>(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 20
    :goto_1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$c;

    iget-object v4, v3, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->i:Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;

    invoke-direct {v0, v4}, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    invoke-virtual {v2}, LV2/j$f;->a()Ljava/util/List;

    move-result-object v0

    .line 22
    invoke-static {v0}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_5

    .line 23
    iget-object v14, v3, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->i:Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;

    .line 24
    new-instance v15, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v0, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v15, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 26
    check-cast v4, LW2/a;

    .line 27
    new-instance v12, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$a;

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

    move-object v4, v12

    move-object v5, v14

    move-object/from16 v18, v0

    move-object v0, v12

    move-wide/from16 v12, v16

    invoke-direct/range {v4 .. v13}, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V

    .line 28
    invoke-interface {v15, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object/from16 v0, v18

    goto :goto_2

    .line 29
    :cond_4
    invoke-interface {v1, v15}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 30
    invoke-virtual {v2}, LV2/j$f;->i()Z

    move-result v0

    if-eqz v0, :cond_6

    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$k;

    invoke-direct {v0, v14}, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$k;-><init>(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 31
    :cond_5
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$b;

    iget-object v2, v3, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$t$a;->i:Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;

    invoke-direct {v0, v2}, Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_6
    :goto_3
    return-void
.end method
