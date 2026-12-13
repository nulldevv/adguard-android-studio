.class public final Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s$a;
.super Lkotlin/jvm/internal/r;
.source "ApplicationStatisticsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s;->a(LN4/J;)V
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
            "LV2/e$h;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LV2/e$h;",
            ">;",
            "Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s$a;->i:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 23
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
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s$a;->e:LC5/b;

    invoke-virtual {v2}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV2/e$h;

    if-nez v2, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-virtual {v2}, LV2/e$h;->j()Ljava/lang/String;

    move-result-object v3

    .line 4
    invoke-virtual {v2}, LV2/e$h;->l()Ljava/lang/Integer;

    move-result-object v4

    if-eqz v4, :cond_5

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v9

    .line 5
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$o;

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s$a;->i:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    invoke-virtual {v2}, LV2/e$h;->c()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v4, v5, v3, v6, v9}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$o;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$k;

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s$a;->i:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    invoke-virtual {v2}, LV2/e$h;->i()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v6

    invoke-virtual {v2}, LV2/e$h;->j()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v4, v5, v6, v7}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$k;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    invoke-virtual {v2}, LV2/e$h;->b()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_1

    new-instance v5, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$c;

    invoke-direct {v5, v4}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$c;-><init>(Ljava/lang/String;)V

    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    :cond_1
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$m;

    iget-object v11, v0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s$a;->i:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    invoke-virtual {v2}, LV2/e$h;->f()LV2/e$e;

    move-result-object v12

    invoke-virtual {v2}, LV2/e$h;->g()LV2/e$f;

    move-result-object v13

    invoke-virtual {v2}, LV2/e$h;->i()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v14

    new-instance v15, LC5/a;

    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v15, v5}, LC5/a;-><init>(Ljava/lang/Object;)V

    new-instance v6, LC5/b;

    const/4 v7, 0x0

    const/4 v8, 0x1

    invoke-direct {v6, v7, v8, v7}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    move-object v10, v4

    move-object/from16 v16, v6

    invoke-direct/range {v10 .. v16}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$m;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;LV2/e$e;LV2/e$f;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$j;

    iget-object v6, v0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s$a;->i:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    invoke-virtual {v2}, LV2/e$h;->d()LV2/e$c;

    move-result-object v18

    invoke-virtual {v2}, LV2/e$h;->e()LV2/e$d;

    move-result-object v19

    invoke-virtual {v2}, LV2/e$h;->i()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v20

    new-instance v10, LC5/a;

    invoke-direct {v10, v5}, LC5/a;-><init>(Ljava/lang/Object;)V

    new-instance v5, LC5/b;

    invoke-direct {v5, v7, v8, v7}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    move-object/from16 v16, v4

    move-object/from16 v17, v6

    move-object/from16 v21, v10

    move-object/from16 v22, v5

    invoke-direct/range {v16 .. v22}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$j;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;LV2/e$c;LV2/e$d;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$l;

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s$a;->i:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    invoke-virtual {v2}, LV2/e$h;->j()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v4, v5, v6}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$l;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$f;

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s$a;->i:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    invoke-direct {v4, v5}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$f;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    invoke-virtual {v2}, LV2/e$h;->h()Ljava/util/List;

    move-result-object v4

    .line 13
    invoke-static {v4}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    if-eqz v4, :cond_3

    .line 14
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s$a;->i:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 15
    new-instance v6, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v4, v7}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 16
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 17
    check-cast v7, Lc1/e;

    .line 18
    new-instance v8, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h;

    invoke-direct {v8, v5, v7}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$h;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lc1/e;)V

    .line 19
    invoke-interface {v6, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 20
    :cond_2
    invoke-interface {v1, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 21
    invoke-virtual {v2}, LV2/e$h;->k()Z

    move-result v4

    if-eqz v4, :cond_4

    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$n;

    invoke-direct {v4, v5, v3}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$n;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 22
    :cond_3
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$i;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s$a;->i:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    invoke-direct {v3, v4}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$i;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    :cond_4
    :goto_1
    invoke-virtual {v2}, LV2/e$h;->a()LV2/e$a;

    move-result-object v10

    iget-object v6, v0, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$s$a;->i:Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;

    .line 24
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$b;

    invoke-direct {v3, v6}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;

    invoke-virtual {v2}, LV2/e$h;->j()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2}, LV2/e$h;->c()Ljava/lang/String;

    move-result-object v8

    move-object v5, v3

    invoke-direct/range {v5 .. v10}, Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Ljava/lang/String;Ljava/lang/String;ILV2/e$a;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_5
    return-void
.end method
