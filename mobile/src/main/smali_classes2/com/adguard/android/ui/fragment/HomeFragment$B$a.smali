.class public final Lcom/adguard/android/ui/fragment/HomeFragment$B$a;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$B;->a(LN4/J;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/HomeFragment;

.field public final synthetic i:LC5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/a<",
            "Ljava/util/List<",
            "LI2/G$g;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;LC5/a;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/HomeFragment;",
            "LC5/a<",
            "Ljava/util/List<",
            "LI2/G$g;",
            ">;>;",
            "Landroidx/recyclerview/widget/RecyclerView;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$B$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$B$a;->i:LC5/a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$B$a;->j:Landroidx/recyclerview/widget/RecyclerView;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$B$a;->invoke(Ljava/util/List;)V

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
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/HomeFragment$B$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v2

    if-nez v2, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/HomeFragment$B$a;->i:LC5/a;

    .line 4
    invoke-virtual {v3}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    .line 5
    new-instance v4, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v3, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 6
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 7
    check-cast v6, LI2/G$g;

    invoke-interface {v4, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_1
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 9
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_2
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, LI2/G$g;

    .line 10
    invoke-virtual {v7}, LI2/G$g;->b()Z

    move-result v7

    if-eqz v7, :cond_2

    .line 11
    invoke-interface {v3, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 12
    :cond_3
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_4

    return-void

    .line 13
    :cond_4
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/HomeFragment$B$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v6

    iget-object v7, v0, Lcom/adguard/android/ui/fragment/HomeFragment$B$a;->j:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    move-result v7

    invoke-static {v4, v2, v6, v7}, Lcom/adguard/android/ui/fragment/HomeFragment;->y(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/app/Activity;II)I

    move-result v4

    .line 14
    iget-object v6, v0, Lcom/adguard/android/ui/fragment/HomeFragment$B$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 15
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 16
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_5
    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_6

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    .line 17
    check-cast v9, LI2/G$g;

    .line 18
    invoke-static {v6, v9}, Lcom/adguard/android/ui/fragment/HomeFragment;->Z(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$g;)Ls2/n;

    move-result-object v9

    if-eqz v9, :cond_5

    .line 19
    invoke-interface {v7, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 20
    :cond_6
    iget-object v6, v0, Lcom/adguard/android/ui/fragment/HomeFragment$B$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 21
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 22
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_7
    :goto_3
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_8

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    .line 23
    check-cast v10, LI2/G$g;

    .line 24
    invoke-static {v6, v10}, Lcom/adguard/android/ui/fragment/HomeFragment;->Y(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$g;)Ls2/r;

    move-result-object v10

    if-eqz v10, :cond_7

    .line 25
    invoke-interface {v8, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 26
    :cond_8
    invoke-static {v8, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-static {v5}, Lf7/L;->d(I)I

    move-result v5

    const/16 v6, 0x10

    invoke-static {v5, v6}, Lz7/l;->c(II)I

    move-result v5

    .line 27
    new-instance v6, Ljava/util/LinkedHashMap;

    invoke-direct {v6, v5}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 28
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_9

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .line 29
    move-object v9, v8

    check-cast v9, Ls2/r;

    .line 30
    invoke-virtual {v9}, Ls2/r;->a()Ls2/r$b;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v9

    .line 31
    invoke-interface {v6, v9, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    .line 32
    :cond_9
    new-instance v5, Lcom/adguard/android/ui/fragment/HomeFragment$B$a$a;

    iget-object v8, v0, Lcom/adguard/android/ui/fragment/HomeFragment$B$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    invoke-direct {v5, v8, v7, v6}, Lcom/adguard/android/ui/fragment/HomeFragment$B$a$a;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;Ljava/util/List;Ljava/util/Map;)V

    .line 33
    iget-object v6, v0, Lcom/adguard/android/ui/fragment/HomeFragment$B$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 34
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_15

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LI2/G$g;

    .line 35
    instance-of v8, v7, LI2/G$g$d;

    if-eqz v8, :cond_a

    .line 36
    new-instance v8, Lcom/adguard/android/ui/fragment/HomeFragment$f;

    check-cast v7, LI2/G$g$d;

    invoke-virtual {v7}, LI2/G$g$d;->c()Z

    move-result v7

    invoke-direct {v8, v6, v4, v7}, Lcom/adguard/android/ui/fragment/HomeFragment$f;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;IZ)V

    invoke-interface {v1, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    .line 37
    :cond_a
    instance-of v8, v7, LI2/G$g$a;

    if-eqz v8, :cond_b

    .line 38
    new-instance v7, Lcom/adguard/android/ui/fragment/HomeFragment$b;

    invoke-direct {v7, v6, v4, v5}, Lcom/adguard/android/ui/fragment/HomeFragment$b;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;ILkotlin/jvm/functions/Function1;)V

    invoke-interface {v1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    .line 39
    :cond_b
    instance-of v8, v7, LI2/G$g$f$b;

    if-eqz v8, :cond_c

    .line 40
    new-instance v15, Lcom/adguard/android/ui/fragment/HomeFragment$m;

    .line 41
    sget v10, Le/l;->cc:I

    .line 42
    new-instance v16, Lz5/a;

    invoke-direct/range {v16 .. v16}, Lz5/a;-><init>()V

    check-cast v7, LI2/G$g$f$b;

    invoke-virtual {v7}, LI2/G$g$f;->c()J

    move-result-wide v17

    const/16 v20, 0x2

    const/16 v21, 0x0

    const/16 v19, 0x0

    invoke-static/range {v16 .. v21}, Ly5/b;->b(Ly5/b;JIILjava/lang/Object;)Lx5/w;

    move-result-object v7

    invoke-static {v7, v2}, Lg/q;->d(Lx5/w;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v11

    .line 43
    sget v12, Le/b;->I:I

    .line 44
    sget v13, Le/e;->B2:I

    .line 45
    sget-object v7, Lcom/adguard/android/model/Card;->StatisticSavedDataUsage:Lcom/adguard/android/model/Card;

    move-object v8, v15

    move-object v9, v6

    move v14, v4

    move-object v0, v15

    move-object v15, v7

    move-object/from16 v16, v5

    .line 46
    invoke-direct/range {v8 .. v16}, Lcom/adguard/android/ui/fragment/HomeFragment$m;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;ILjava/lang/String;IIILcom/adguard/android/model/Card;Lkotlin/jvm/functions/Function1;)V

    .line 47
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    .line 48
    :cond_c
    instance-of v0, v7, LI2/G$g$f$a;

    if-eqz v0, :cond_d

    .line 49
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$m;

    .line 50
    sget v10, Le/l;->bc:I

    .line 51
    sget-object v8, LZ2/a;->a:LZ2/a;

    invoke-static {v6}, Lcom/adguard/android/ui/fragment/HomeFragment;->E(Lcom/adguard/android/ui/fragment/HomeFragment;)LF5/f;

    move-result-object v9

    sget-object v11, LZ2/a$a;->SinceMillions:LZ2/a$a;

    invoke-virtual {v8, v9, v11}, LZ2/a;->a(LF5/f;LZ2/a$a;)Ly5/b;

    move-result-object v12

    check-cast v7, LI2/G$g$f$a;

    invoke-virtual {v7}, LI2/G$g$f;->c()J

    move-result-wide v13

    const/16 v16, 0x2

    const/16 v17, 0x0

    const/4 v15, 0x0

    invoke-static/range {v12 .. v17}, Ly5/b;->b(Ly5/b;JIILjava/lang/Object;)Lx5/w;

    move-result-object v7

    invoke-static {v7, v2}, Lg/q;->b(Lx5/w;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v11

    .line 52
    sget v12, Le/b;->G:I

    .line 53
    sget v13, Le/e;->S:I

    .line 54
    sget-object v15, Lcom/adguard/android/model/Card;->StatisticAdsBlocked:Lcom/adguard/android/model/Card;

    move-object v8, v0

    move-object v9, v6

    move v14, v4

    move-object/from16 v16, v5

    .line 55
    invoke-direct/range {v8 .. v16}, Lcom/adguard/android/ui/fragment/HomeFragment$m;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;ILjava/lang/String;IIILcom/adguard/android/model/Card;Lkotlin/jvm/functions/Function1;)V

    .line 56
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    .line 57
    :cond_d
    instance-of v0, v7, LI2/G$g$f$c;

    if-eqz v0, :cond_e

    .line 58
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$m;

    .line 59
    sget v10, Le/l;->ec:I

    .line 60
    sget-object v8, LZ2/a;->a:LZ2/a;

    invoke-static {v6}, Lcom/adguard/android/ui/fragment/HomeFragment;->E(Lcom/adguard/android/ui/fragment/HomeFragment;)LF5/f;

    move-result-object v9

    sget-object v11, LZ2/a$a;->SinceMillions:LZ2/a$a;

    invoke-virtual {v8, v9, v11}, LZ2/a;->a(LF5/f;LZ2/a$a;)Ly5/b;

    move-result-object v12

    check-cast v7, LI2/G$g$f$c;

    invoke-virtual {v7}, LI2/G$g$f;->c()J

    move-result-wide v13

    const/16 v16, 0x2

    const/16 v17, 0x0

    const/4 v15, 0x0

    invoke-static/range {v12 .. v17}, Ly5/b;->b(Ly5/b;JIILjava/lang/Object;)Lx5/w;

    move-result-object v7

    invoke-static {v7, v2}, Lg/q;->b(Lx5/w;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v11

    .line 61
    sget v12, Le/b;->E:I

    .line 62
    sget v13, Le/e;->Y2:I

    .line 63
    sget-object v15, Lcom/adguard/android/model/Card;->StatisticTrackersBlocked:Lcom/adguard/android/model/Card;

    move-object v8, v0

    move-object v9, v6

    move v14, v4

    move-object/from16 v16, v5

    .line 64
    invoke-direct/range {v8 .. v16}, Lcom/adguard/android/ui/fragment/HomeFragment$m;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;ILjava/lang/String;IIILcom/adguard/android/model/Card;Lkotlin/jvm/functions/Function1;)V

    .line 65
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    .line 66
    :cond_e
    instance-of v0, v7, LI2/G$g$g;

    if-eqz v0, :cond_f

    .line 67
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$g;

    sget v11, Le/l;->Cb:I

    sget v12, Le/e;->h2:I

    sget-object v13, Lcom/adguard/android/model/Card;->UnlockAdvancedFeatures:Lcom/adguard/android/model/Card;

    move-object v8, v0

    move-object v9, v6

    move v10, v4

    move-object v14, v5

    invoke-direct/range {v8 .. v14}, Lcom/adguard/android/ui/fragment/HomeFragment$g;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;IIILcom/adguard/android/model/Card;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    .line 68
    :cond_f
    instance-of v0, v7, LI2/G$g$c;

    if-eqz v0, :cond_10

    .line 69
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$g;

    sget v11, Le/l;->zb:I

    sget v12, Le/e;->i2:I

    sget-object v13, Lcom/adguard/android/model/Card;->MorePrivacyTools:Lcom/adguard/android/model/Card;

    move-object v8, v0

    move-object v9, v6

    move v10, v4

    move-object v14, v5

    invoke-direct/range {v8 .. v14}, Lcom/adguard/android/ui/fragment/HomeFragment$g;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;IIILcom/adguard/android/model/Card;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6

    .line 70
    :cond_10
    instance-of v0, v7, LI2/G$g$h;

    if-eqz v0, :cond_11

    .line 71
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$g;

    sget v11, Le/l;->Db:I

    sget v12, Le/e;->g3:I

    sget-object v13, Lcom/adguard/android/model/Card;->WatchVideosAdFree:Lcom/adguard/android/model/Card;

    move-object v8, v0

    move-object v9, v6

    move v10, v4

    move-object v14, v5

    invoke-direct/range {v8 .. v14}, Lcom/adguard/android/ui/fragment/HomeFragment$g;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;IIILcom/adguard/android/model/Card;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6

    .line 72
    :cond_11
    instance-of v0, v7, LI2/G$g$e;

    if-eqz v0, :cond_12

    .line 73
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$k;

    invoke-direct {v0, v6, v4}, Lcom/adguard/android/ui/fragment/HomeFragment$k;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;I)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6

    .line 74
    :cond_12
    instance-of v0, v7, LI2/G$g$b;

    if-eqz v0, :cond_14

    .line 75
    check-cast v7, LI2/G$g$b;

    invoke-virtual {v7}, LI2/G$g$b;->c()LJ/l;

    move-result-object v0

    invoke-virtual {v0}, LJ/l;->d()Z

    move-result v0

    if-eqz v0, :cond_13

    invoke-virtual {v7}, LI2/G$g$b;->c()LJ/l;

    move-result-object v0

    invoke-virtual {v0}, LJ/l;->f()Z

    move-result v0

    if-nez v0, :cond_13

    .line 76
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$d;

    invoke-virtual {v7}, LI2/G$g$b;->c()LJ/l;

    move-result-object v7

    invoke-direct {v0, v6, v7, v4}, Lcom/adguard/android/ui/fragment/HomeFragment$d;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;LJ/l;I)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6

    .line 77
    :cond_13
    invoke-virtual {v7}, LI2/G$g$b;->c()LJ/l;

    move-result-object v0

    invoke-virtual {v0}, LJ/l;->d()Z

    move-result v0

    if-nez v0, :cond_14

    .line 78
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$c;

    invoke-virtual {v7}, LI2/G$g$b;->c()LJ/l;

    move-result-object v7

    invoke-direct {v0, v6, v7, v4}, Lcom/adguard/android/ui/fragment/HomeFragment$c;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;LJ/l;I)V

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_14
    :goto_6
    move-object/from16 v0, p0

    goto/16 :goto_5

    :cond_15
    return-void
.end method
