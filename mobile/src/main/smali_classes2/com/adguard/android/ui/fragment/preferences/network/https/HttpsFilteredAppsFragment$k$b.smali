.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b;
.super Lkotlin/jvm/internal/r;
.source "HttpsFilteredAppsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k;->a(LN4/J;)V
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
            "LS2/b$g;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LS2/b$g;",
            ">;",
            "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 17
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
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b;->e:LC5/b;

    invoke-virtual {v2}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LS2/b$g;

    if-nez v2, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-virtual {v2}, LS2/b$g;->a()Ljava/util/List;

    move-result-object v3

    .line 4
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 5
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, LS2/b$d;

    .line 6
    invoke-virtual {v6}, LS2/b$d;->c()Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-virtual {v6}, LS2/b$d;->b()Z

    move-result v6

    if-eqz v6, :cond_1

    .line 7
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_2
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 9
    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v4, v6}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 11
    check-cast v7, LS2/b$d;

    .line 12
    invoke-virtual {v2}, LS2/b$g;->c()LX4/a;

    move-result-object v8

    invoke-static {v3, v7, v8}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;->D(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;LS2/b$d;LX4/a;)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b;

    move-result-object v7

    .line 13
    invoke-interface {v5, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 14
    :cond_3
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b$a;

    invoke-direct {v3}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b$a;-><init>()V

    invoke-static {v5, v3}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v3

    .line 15
    invoke-interface {v1, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 16
    invoke-virtual {v2}, LS2/b$g;->b()Ljava/util/List;

    move-result-object v3

    .line 17
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 18
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_4
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, LS2/b$e;

    .line 19
    invoke-virtual {v7}, LS2/b$e;->c()Z

    move-result v8

    if-eqz v8, :cond_4

    invoke-virtual {v7}, LS2/b$e;->b()Z

    move-result v7

    if-eqz v7, :cond_4

    .line 20
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 21
    :cond_5
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 22
    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v4, v6}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 24
    check-cast v7, LS2/b$e;

    .line 25
    new-instance v15, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$a;

    invoke-virtual {v7}, LS2/b$e;->a()Lh/d$d;

    move-result-object v8

    invoke-virtual {v8}, Lh/d$d;->a()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v7}, LS2/b$e;->a()Lh/d$d;

    move-result-object v8

    invoke-virtual {v8}, Lh/d$d;->b()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v7}, LS2/b$e;->a()Lh/d$d;

    move-result-object v8

    invoke-virtual {v8}, Lh/d$d;->c()I

    move-result v12

    invoke-virtual {v7}, LS2/b$e;->d()Z

    move-result v13

    new-instance v14, LC5/a;

    invoke-virtual {v7}, LS2/b$e;->c()Z

    move-result v8

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    invoke-direct {v14, v8}, LC5/a;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v7}, LS2/b$e;->b()Z

    move-result v7

    invoke-virtual {v2}, LS2/b$g;->c()LX4/a;

    move-result-object v16

    move-object v8, v15

    move-object v9, v3

    move-object v6, v15

    move v15, v7

    invoke-direct/range {v8 .. v16}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Ljava/lang/String;Ljava/lang/String;IZLC5/a;ZLX4/a;)V

    .line 26
    invoke-interface {v5, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    const/16 v6, 0xa

    goto :goto_3

    .line 27
    :cond_6
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b$b;

    invoke-direct {v3}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b$b;-><init>()V

    invoke-static {v5, v3}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v3

    .line 28
    invoke-interface {v1, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 29
    invoke-virtual {v2}, LS2/b$g;->a()Ljava/util/List;

    move-result-object v3

    .line 30
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 31
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_7
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, LS2/b$d;

    .line 32
    invoke-virtual {v6}, LS2/b$d;->c()Z

    move-result v7

    if-eqz v7, :cond_8

    invoke-virtual {v6}, LS2/b$d;->b()Z

    move-result v6

    if-nez v6, :cond_7

    .line 33
    :cond_8
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 34
    :cond_9
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 35
    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v4, v6}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 36
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_a

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 37
    check-cast v6, LS2/b$d;

    .line 38
    invoke-virtual {v2}, LS2/b$g;->c()LX4/a;

    move-result-object v7

    invoke-static {v3, v6, v7}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;->D(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;LS2/b$d;LX4/a;)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b;

    move-result-object v6

    .line 39
    invoke-interface {v5, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_5

    .line 40
    :cond_a
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b$c;

    invoke-direct {v3}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b$c;-><init>()V

    invoke-static {v5, v3}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v3

    .line 41
    invoke-interface {v1, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 42
    invoke-virtual {v2}, LS2/b$g;->b()Ljava/util/List;

    move-result-object v3

    .line 43
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 44
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_b
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, LS2/b$e;

    .line 45
    invoke-virtual {v6}, LS2/b$e;->c()Z

    move-result v7

    if-eqz v7, :cond_c

    invoke-virtual {v6}, LS2/b$e;->b()Z

    move-result v6

    if-nez v6, :cond_b

    .line 46
    :cond_c
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_6

    .line 47
    :cond_d
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 48
    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v4, v6}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 49
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_e

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 50
    check-cast v6, LS2/b$e;

    .line 51
    new-instance v15, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$a;

    invoke-virtual {v6}, LS2/b$e;->a()Lh/d$d;

    move-result-object v7

    invoke-virtual {v7}, Lh/d$d;->a()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6}, LS2/b$e;->a()Lh/d$d;

    move-result-object v7

    invoke-virtual {v7}, Lh/d$d;->b()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v6}, LS2/b$e;->a()Lh/d$d;

    move-result-object v7

    invoke-virtual {v7}, Lh/d$d;->c()I

    move-result v11

    invoke-virtual {v6}, LS2/b$e;->d()Z

    move-result v12

    new-instance v13, LC5/a;

    invoke-virtual {v6}, LS2/b$e;->c()Z

    move-result v7

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    invoke-direct {v13, v7}, LC5/a;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v6}, LS2/b$e;->b()Z

    move-result v14

    invoke-virtual {v2}, LS2/b$g;->c()LX4/a;

    move-result-object v6

    move-object v7, v15

    move-object v8, v3

    move-object v0, v15

    move-object v15, v6

    invoke-direct/range {v7 .. v15}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Ljava/lang/String;Ljava/lang/String;IZLC5/a;ZLX4/a;)V

    .line 52
    invoke-interface {v5, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object/from16 v0, p0

    goto :goto_7

    .line 53
    :cond_e
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b$d;

    invoke-direct {v0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$k$b$d;-><init>()V

    invoke-static {v5, v0}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    .line 54
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-void
.end method
