.class public final Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "AppRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a;->a(LN4/J;)V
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
.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lh/d$d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

.field public final synthetic j:Ly4/b;

.field public final synthetic k:LX4/a;

.field public final synthetic l:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ly4/b;LX4/a;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lh/d$d;",
            ">;",
            "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;",
            "Ly4/b;",
            "LX4/a;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->e:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->j:Ly4/b;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->k:LX4/a;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->l:Ljava/util/Map;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->invoke(Ljava/util/List;)V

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
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->e:Ljava/util/List;

    .line 3
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 5
    move-object v5, v4

    check-cast v5, Lh/d$d;

    .line 6
    invoke-virtual {v5}, Lh/d$d;->c()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 7
    invoke-interface {v3, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_0

    .line 8
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 9
    invoke-interface {v3, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    :cond_0
    check-cast v6, Ljava/util/List;

    .line 11
    invoke-interface {v6, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 12
    :cond_1
    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    .line 13
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 14
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_2
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v6, 0x1

    if-eqz v5, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, Ljava/util/List;

    .line 15
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    if-le v7, v6, :cond_2

    .line 16
    invoke-interface {v3, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 17
    :cond_3
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 18
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_4
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, Ljava/util/List;

    .line 19
    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    if-ne v7, v6, :cond_4

    .line 20
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 21
    :cond_5
    new-instance v2, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v4, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v2, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 23
    check-cast v7, Ljava/util/List;

    const/4 v8, 0x0

    .line 24
    invoke-interface {v7, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lh/d$d;

    .line 25
    invoke-interface {v2, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_3

    .line 26
    :cond_6
    new-instance v4, Le7/n;

    invoke-direct {v4, v3, v2}, Le7/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    invoke-virtual {v4}, Le7/n;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    invoke-virtual {v4}, Le7/n;->b()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    .line 28
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    iget-object v14, v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->j:Ly4/b;

    iget-object v15, v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->k:LX4/a;

    iget-object v13, v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->l:Ljava/util/Map;

    .line 29
    new-instance v12, Ljava/util/ArrayList;

    invoke-static {v2, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v12, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 30
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 31
    move-object v8, v7

    check-cast v8, Ljava/util/List;

    .line 32
    invoke-static {v8}, Lf7/q;->l0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lh/d$d;

    invoke-virtual {v7}, Lh/d$d;->c()I

    move-result v7

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-interface {v13, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Boolean;

    if-eqz v7, :cond_7

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    goto :goto_5

    :cond_7
    move v7, v6

    :goto_5
    invoke-static {v4, v15, v7}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->G(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;Z)LX4/a;

    move-result-object v11

    const/16 v16, 0x2

    const/16 v17, 0x0

    const/4 v10, 0x0

    move-object v7, v4

    move-object v9, v14

    move-object v6, v12

    move/from16 v12, v16

    move-object/from16 v16, v13

    move-object/from16 v13, v17

    invoke-static/range {v7 .. v13}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->p0(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ljava/util/List;Ly4/b;Lkotlin/jvm/functions/Function1;LX4/a;ILjava/lang/Object;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;

    move-result-object v7

    .line 33
    invoke-interface {v6, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object v12, v6

    move-object/from16 v13, v16

    const/4 v6, 0x1

    goto :goto_4

    :cond_8
    move-object v6, v12

    .line 34
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a$a;

    invoke-direct {v2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a$a;-><init>()V

    invoke-static {v6, v2}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v2

    .line 35
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 36
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->i:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->j:Ly4/b;

    iget-object v13, v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->k:LX4/a;

    iget-object v14, v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a;->l:Ljava/util/Map;

    .line 37
    new-instance v15, Ljava/util/ArrayList;

    invoke-static {v3, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v15, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 38
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    .line 39
    check-cast v5, Lh/d$d;

    .line 40
    new-instance v12, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$d;

    invoke-virtual {v5}, Lh/d$d;->c()I

    move-result v8

    invoke-virtual {v5}, Lh/d$d;->a()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5}, Lh/d$d;->b()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v5}, Lh/d$d;->c()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v14, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    if-eqz v5, :cond_9

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    goto :goto_7

    :cond_9
    const/4 v5, 0x1

    :goto_7
    invoke-static {v2, v13, v5}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->G(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;Z)LX4/a;

    move-result-object v5

    move-object v6, v12

    move-object v7, v2

    move-object v11, v4

    move-object v0, v12

    move-object v12, v5

    invoke-direct/range {v6 .. v12}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILjava/lang/String;Ljava/lang/String;Ly4/b;LX4/a;)V

    .line 41
    invoke-interface {v15, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object/from16 v0, p0

    goto :goto_6

    .line 42
    :cond_a
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a$b;

    invoke-direct {v0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$t$a$a$a$b;-><init>()V

    invoke-static {v15, v0}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    .line 43
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-void
.end method
