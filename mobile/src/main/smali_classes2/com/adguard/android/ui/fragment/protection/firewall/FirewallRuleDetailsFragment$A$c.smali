.class public final Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;
.super Lkotlin/jvm/internal/r;
.source "FirewallRuleDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A;->a(LN4/J;)V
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
            "LI2/E$c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/E$c;",
            ">;",
            "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 21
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
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->e:LC5/b;

    invoke-virtual {v2}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LI2/E$c;

    if-nez v2, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    invoke-static {v3}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;->O(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;)LA2/b;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v3}, LA2/b;->c()Z

    .line 4
    :cond_1
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$a;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    invoke-direct {v3, v4, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;LI2/E$c;)V

    .line 5
    instance-of v4, v2, LI2/E$c$b;

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    iget-object v1, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    const/4 v2, 0x0

    const/4 v3, 0x3

    invoke-static {v1, v2, v5, v3, v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    goto/16 :goto_2

    .line 6
    :cond_2
    instance-of v4, v2, LI2/E$c$c;

    if-eqz v4, :cond_5

    .line 7
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    invoke-virtual {v2}, LI2/E$c;->b()LH/u;

    move-result-object v5

    invoke-static {v4, v5}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;->R(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;LH/u;)Z

    move-result v4

    .line 8
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    invoke-virtual {v2}, LI2/E$c;->b()LH/u;

    move-result-object v6

    invoke-static {v5, v6}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;->Q(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;LH/u;)Z

    move-result v5

    .line 9
    new-instance v13, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$k;

    iget-object v7, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    .line 10
    invoke-virtual {v2}, LI2/E$c;->n()I

    move-result v8

    .line 11
    move-object v6, v2

    check-cast v6, LI2/E$c$c;

    invoke-virtual {v6}, LI2/E$c$c;->p()LI2/E$a;

    move-result-object v9

    .line 12
    invoke-virtual {v6}, LI2/E$c$c;->r()Ljava/lang/String;

    move-result-object v10

    .line 13
    invoke-virtual {v6}, LI2/E$c$c;->q()Ljava/lang/String;

    move-result-object v11

    .line 14
    invoke-virtual {v2}, LI2/E$c;->a()LX4/a;

    move-result-object v12

    move-object v6, v13

    .line 15
    invoke-direct/range {v6 .. v12}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$k;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILI2/E$a;Ljava/lang/String;Ljava/lang/String;LX4/a;)V

    invoke-interface {v1, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$s;

    iget-object v6, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    sget v7, Le/l;->a9:I

    sget v8, Le/l;->Z8:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-direct {v3, v6, v7, v8, v4}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$s;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILjava/lang/Integer;Z)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    if-nez v4, :cond_3

    .line 18
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$n;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    invoke-direct {v3, v4}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$n;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    :cond_3
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    .line 20
    invoke-virtual {v2}, LI2/E$c;->n()I

    move-result v4

    .line 21
    invoke-virtual {v2}, LI2/E$c;->b()LH/u;

    move-result-object v6

    .line 22
    invoke-static {v3, v4, v6, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;->G(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILH/u;LI2/E$c;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v1, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    if-nez v5, :cond_4

    .line 23
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$s;

    iget-object v7, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    sget v8, Le/l;->e9:I

    const/4 v11, 0x6

    const/4 v12, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v6, v3

    invoke-direct/range {v6 .. v12}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$s;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILjava/lang/Integer;ZILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 24
    :cond_4
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    .line 25
    invoke-virtual {v2}, LI2/E$c;->n()I

    move-result v4

    .line 26
    invoke-virtual {v2}, LI2/E$c;->b()LH/u;

    move-result-object v2

    .line 27
    invoke-static {v3, v4, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;->H(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILH/u;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto/16 :goto_2

    .line 28
    :cond_5
    instance-of v4, v2, LI2/E$c$a;

    if-eqz v4, :cond_a

    .line 29
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    invoke-virtual {v2}, LI2/E$c;->b()LH/u;

    move-result-object v6

    invoke-static {v4, v6}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;->R(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;LH/u;)Z

    move-result v4

    .line 30
    iget-object v6, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    invoke-virtual {v2}, LI2/E$c;->b()LH/u;

    move-result-object v7

    invoke-static {v6, v7}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;->Q(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;LH/u;)Z

    move-result v6

    .line 31
    new-instance v13, LC5/b;

    const/4 v7, 0x1

    invoke-direct {v13, v5, v7, v5}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 32
    invoke-virtual {v2}, LI2/E$c;->n()I

    move-result v5

    iget-object v7, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    invoke-virtual {v7}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    move-result-object v7

    move-object v8, v2

    check-cast v8, LI2/E$c$a;

    invoke-virtual {v8}, LI2/E$c$a;->q()Ljava/util/List;

    move-result-object v9

    .line 33
    new-instance v10, Ljava/util/ArrayList;

    const/16 v11, 0xa

    invoke-static {v9, v11}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v12

    invoke-direct {v10, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 34
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_0
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_6

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    .line 35
    check-cast v12, Le7/n;

    .line 36
    invoke-virtual {v12}, Le7/n;->d()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    .line 37
    invoke-interface {v10, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 38
    :cond_6
    invoke-static {v5, v7, v10}, Lg/b;->b(ILandroid/content/Context;Ljava/util/List;)Ljava/lang/String;

    move-result-object v19

    .line 39
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$i;

    iget-object v15, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    .line 40
    invoke-virtual {v2}, LI2/E$c;->n()I

    move-result v16

    .line 41
    invoke-virtual {v8}, LI2/E$c$a;->p()Ljava/util/List;

    move-result-object v17

    .line 42
    invoke-virtual {v8}, LI2/E$c$a;->q()Ljava/util/List;

    move-result-object v7

    invoke-static {v7}, Lf7/q;->l0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Le7/n;

    invoke-virtual {v7}, Le7/n;->c()Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v18, v7

    check-cast v18, Ljava/lang/String;

    .line 43
    invoke-virtual {v2}, LI2/E$c;->a()LX4/a;

    move-result-object v20

    move-object v14, v5

    .line 44
    invoke-direct/range {v14 .. v20}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$i;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;LX4/a;)V

    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    .line 47
    invoke-virtual {v8}, LI2/E$c$a;->q()Ljava/util/List;

    move-result-object v5

    iget-object v14, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    .line 48
    new-instance v15, Ljava/util/ArrayList;

    invoke-static {v5, v11}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v15, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 49
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 50
    check-cast v7, Le7/n;

    .line 51
    new-instance v12, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$l;

    invoke-virtual {v7}, Le7/n;->c()Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, Ljava/lang/String;

    invoke-virtual {v7}, Le7/n;->d()Ljava/lang/Object;

    move-result-object v7

    move-object v10, v7

    check-cast v10, Ljava/lang/String;

    invoke-virtual {v2}, LI2/E$c;->a()LX4/a;

    move-result-object v16

    move-object v7, v12

    move-object v8, v14

    move-object v11, v13

    move-object/from16 v17, v5

    move-object v5, v12

    move-object/from16 v12, v16

    invoke-direct/range {v7 .. v12}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$l;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Ljava/lang/String;Ljava/lang/String;LC5/b;LX4/a;)V

    .line 52
    invoke-interface {v15, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object/from16 v5, v17

    goto :goto_1

    .line 53
    :cond_7
    new-instance v5, LC5/a;

    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v5, v7}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 54
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$b;

    invoke-direct {v7, v3, v15, v5}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Ljava/util/List;LC5/a;)V

    .line 55
    invoke-virtual {v13, v7}, LC5/b;->e(Ljava/lang/Object;)V

    .line 56
    invoke-interface {v1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$s;

    iget-object v5, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    sget v7, Le/l;->a9:I

    sget v8, Le/l;->Z8:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-direct {v3, v5, v7, v8, v4}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$s;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILjava/lang/Integer;Z)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    if-nez v4, :cond_8

    .line 58
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$n;

    iget-object v4, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    invoke-direct {v3, v4}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$n;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 59
    :cond_8
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    .line 60
    invoke-virtual {v2}, LI2/E$c;->n()I

    move-result v4

    .line 61
    invoke-virtual {v2}, LI2/E$c;->b()LH/u;

    move-result-object v5

    .line 62
    invoke-static {v3, v4, v5, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;->G(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILH/u;LI2/E$c;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v1, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    if-nez v6, :cond_9

    .line 63
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$s;

    iget-object v8, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    sget v9, Le/l;->e9:I

    const/4 v12, 0x6

    const/4 v13, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object v7, v3

    invoke-direct/range {v7 .. v13}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$s;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILjava/lang/Integer;ZILkotlin/jvm/internal/h;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 64
    :cond_9
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$A$c;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    .line 65
    invoke-virtual {v2}, LI2/E$c;->n()I

    move-result v4

    .line 66
    invoke-virtual {v2}, LI2/E$c;->b()LH/u;

    move-result-object v2

    .line 67
    invoke-static {v3, v4, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;->H(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILH/u;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_a
    :goto_2
    return-void
.end method
