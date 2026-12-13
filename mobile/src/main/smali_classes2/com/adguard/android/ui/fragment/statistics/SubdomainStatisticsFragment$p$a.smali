.class public final Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$p$a;
.super Lkotlin/jvm/internal/r;
.source "SubdomainStatisticsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$p;->a(LN4/J;)V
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
            "LV2/n$f;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LV2/n$f;",
            ">;",
            "Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$p$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$p$a;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$p$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 24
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
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$p$a;->e:LC5/b;

    invoke-virtual {v2}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV2/n$f;

    if-nez v2, :cond_0

    return-void

    .line 3
    :cond_0
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$p$a;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    invoke-virtual {v2}, LV2/n$f;->j()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v4, v5}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l;-><init>(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Ljava/lang/String;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$h;

    iget-object v7, v0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$p$a;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    invoke-virtual {v2}, LV2/n$f;->g()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v8

    invoke-virtual {v2}, LV2/n$f;->f()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v2}, LV2/n$f;->h()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v2}, LV2/n$f;->j()Ljava/lang/String;

    move-result-object v11

    move-object v6, v3

    invoke-direct/range {v6 .. v11}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$h;-><init>(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$j;

    iget-object v13, v0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$p$a;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    invoke-virtual {v2}, LV2/n$f;->d()LV2/n$d;

    move-result-object v14

    invoke-virtual {v2}, LV2/n$f;->e()LV2/n$e;

    move-result-object v15

    invoke-virtual {v2}, LV2/n$f;->g()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v16

    new-instance v4, LC5/a;

    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v4, v5}, LC5/a;-><init>(Ljava/lang/Object;)V

    new-instance v6, LC5/b;

    const/4 v7, 0x0

    const/4 v8, 0x1

    invoke-direct {v6, v7, v8, v7}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    move-object v12, v3

    move-object/from16 v17, v4

    move-object/from16 v18, v6

    invoke-direct/range {v12 .. v18}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$j;-><init>(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;LV2/n$d;LV2/n$e;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$g;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$p$a;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    invoke-virtual {v2}, LV2/n$f;->b()LV2/n$b;

    move-result-object v19

    invoke-virtual {v2}, LV2/n$f;->c()LV2/n$c;

    move-result-object v20

    invoke-virtual {v2}, LV2/n$f;->g()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v21

    new-instance v6, LC5/a;

    invoke-direct {v6, v5}, LC5/a;-><init>(Ljava/lang/Object;)V

    new-instance v5, LC5/b;

    invoke-direct {v5, v7, v8, v7}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    move-object/from16 v17, v3

    move-object/from16 v18, v4

    move-object/from16 v22, v6

    move-object/from16 v23, v5

    invoke-direct/range {v17 .. v23}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;LV2/n$b;LV2/n$c;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$i;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$p$a;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    invoke-virtual {v2}, LV2/n$f;->h()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v4, v5}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$i;-><init>(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Ljava/lang/String;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$c;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$p$a;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    invoke-direct {v3, v4}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    invoke-virtual {v2}, LV2/n$f;->a()Ljava/util/List;

    move-result-object v3

    .line 10
    invoke-static {v3}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    if-eqz v3, :cond_2

    .line 11
    iget-object v14, v0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$p$a;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    .line 12
    new-instance v15, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v3, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v15, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 14
    check-cast v4, LW2/a;

    .line 15
    new-instance v12, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$a;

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

    move-object/from16 v18, v3

    move-object v3, v12

    move-wide/from16 v12, v16

    invoke-direct/range {v4 .. v13}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Ljava/lang/String;Ljava/lang/String;JJJ)V

    .line 16
    invoke-interface {v15, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object/from16 v3, v18

    goto :goto_0

    .line 17
    :cond_1
    invoke-interface {v1, v15}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 18
    invoke-virtual {v2}, LV2/n$f;->i()Z

    move-result v2

    if-eqz v2, :cond_3

    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$k;

    invoke-direct {v2, v14}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$k;-><init>(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 19
    :cond_2
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$b;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$p$a;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_3
    :goto_1
    return-void
.end method
