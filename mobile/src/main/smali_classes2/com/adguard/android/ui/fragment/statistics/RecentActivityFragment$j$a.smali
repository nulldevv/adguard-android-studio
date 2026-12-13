.class public final Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$j$a;
.super Lkotlin/jvm/internal/r;
.source "RecentActivityFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$j;->a(LN4/J;)V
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
.field public final synthetic e:LC5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/c<",
            "LV2/l$g;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;


# direct methods
.method public constructor <init>(LC5/c;Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/c<",
            "LV2/l$g;",
            ">;",
            "Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$j$a;->e:LC5/c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$j$a;->i:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$j$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 18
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
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$j$a;->e:LC5/c;

    invoke-virtual {v2}, LC5/c;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV2/l$g;

    if-nez v2, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-virtual {v2}, LV2/l$g;->c()Ljava/util/List;

    move-result-object v2

    invoke-static {v2}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-eqz v2, :cond_1

    iget-object v15, v0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$j$a;->i:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 4
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV2/l$i;

    .line 5
    new-instance v14, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b;

    .line 6
    invoke-virtual {v3}, LV2/l$i;->a()J

    move-result-wide v5

    .line 7
    invoke-virtual {v3}, LV2/l$i;->c()Ljava/lang/String;

    move-result-object v7

    .line 8
    invoke-virtual {v3}, LV2/l$i;->f()Ljava/lang/String;

    move-result-object v8

    .line 9
    invoke-virtual {v3}, LV2/l$i;->e()Ljava/lang/String;

    move-result-object v9

    .line 10
    invoke-virtual {v3}, LV2/l$i;->g()LV2/l$j;

    move-result-object v10

    .line 11
    invoke-virtual {v3}, LV2/l$i;->d()J

    move-result-wide v11

    .line 12
    invoke-virtual {v3}, LV2/l$i;->b()Z

    move-result v13

    .line 13
    invoke-virtual {v3}, LV2/l$i;->h()Z

    move-result v16

    move-object v3, v14

    move-object v4, v15

    move-object/from16 v17, v2

    move-object v2, v14

    move/from16 v14, v16

    .line 14
    invoke-direct/range {v3 .. v14}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LV2/l$j;JZZ)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object/from16 v2, v17

    goto :goto_0

    .line 15
    :cond_1
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$c;

    iget-object v3, v0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$j$a;->i:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$c;-><init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2
    return-void
.end method
