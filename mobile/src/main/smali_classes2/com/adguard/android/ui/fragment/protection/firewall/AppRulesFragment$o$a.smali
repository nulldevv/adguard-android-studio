.class public final Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a;
.super Lkotlin/jvm/internal/r;
.source "AppRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o;->a(LN4/J;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

.field public final synthetic i:LC5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/a<",
            "LI2/B$f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LC5/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;",
            "LC5/a<",
            "LI2/B$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a;->i:LC5/a;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;)V"
        }
    .end annotation

    const-string v0, "$this$entities"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->H(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)LA2/b;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LA2/b;->c()Z

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a;->i:LC5/a;

    invoke-virtual {v0}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/B$f;

    .line 4
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$j;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    invoke-virtual {v0}, LI2/B$f;->f()Z

    move-result v3

    invoke-virtual {v0}, LI2/B$f;->e()LX4/a;

    move-result-object v4

    invoke-direct {v1, v2, v3, v4}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$j;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ZLX4/a;)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$i;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$i;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$c;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    invoke-virtual {v0}, LI2/B$f;->e()LX4/a;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$c;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    invoke-virtual {v0}, LI2/B$f;->c()Ljava/util/List;

    move-result-object v1

    .line 8
    iget-object v8, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 9
    new-instance v9, Ljava/util/ArrayList;

    const/16 v10, 0xa

    invoke-static {v1, v10}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v9, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 11
    move-object v3, v2

    check-cast v3, LI2/B$c;

    .line 12
    invoke-virtual {v0}, LI2/B$f;->e()LX4/a;

    move-result-object v2

    invoke-virtual {v3}, LI2/B$c;->b()LI2/B$g;

    move-result-object v4

    invoke-virtual {v4}, LI2/B$g;->f()Z

    move-result v4

    invoke-static {v8, v2, v4}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->G(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;Z)LX4/a;

    move-result-object v5

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/4 v4, 0x0

    move-object v2, v8

    invoke-static/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->n0(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LI2/B$c;Lkotlin/jvm/functions/Function1;LX4/a;ILjava/lang/Object;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;

    move-result-object v2

    .line 13
    invoke-interface {v9, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 14
    :cond_1
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a$a;

    invoke-direct {v1}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a$a;-><init>()V

    invoke-static {v9, v1}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v1

    .line 15
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;

    .line 16
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    invoke-virtual {v2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;->n()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {v2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;->l()Ljava/util/List;

    move-result-object v2

    invoke-interface {p1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    .line 18
    :cond_3
    invoke-virtual {v0}, LI2/B$f;->d()Ljava/util/List;

    move-result-object v1

    .line 19
    iget-object v9, p0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a;->e:Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;

    .line 20
    new-instance v11, Ljava/util/ArrayList;

    invoke-static {v1, v10}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v11, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 22
    check-cast v2, LI2/B$d;

    .line 23
    new-instance v10, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$a;

    invoke-virtual {v2}, LI2/B$d;->a()Lh/d$d;

    move-result-object v3

    invoke-virtual {v3}, Lh/d$d;->c()I

    move-result v4

    invoke-virtual {v2}, LI2/B$d;->a()Lh/d$d;

    move-result-object v3

    invoke-virtual {v3}, Lh/d$d;->a()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2}, LI2/B$d;->a()Lh/d$d;

    move-result-object v3

    invoke-virtual {v3}, Lh/d$d;->b()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2}, LI2/B$d;->b()LI2/B$g;

    move-result-object v7

    invoke-virtual {v0}, LI2/B$f;->e()LX4/a;

    move-result-object v3

    invoke-virtual {v2}, LI2/B$d;->b()LI2/B$g;

    move-result-object v2

    invoke-virtual {v2}, LI2/B$g;->f()Z

    move-result v2

    invoke-static {v9, v3, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;->G(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;Z)LX4/a;

    move-result-object v8

    move-object v2, v10

    move-object v3, v9

    invoke-direct/range {v2 .. v8}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$a;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILjava/lang/String;Ljava/lang/String;LI2/B$g;LX4/a;)V

    .line 24
    invoke-interface {v11, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 25
    :cond_4
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a$b;

    invoke-direct {v0}, Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$o$a$b;-><init>()V

    invoke-static {v11, v0}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    .line 26
    invoke-interface {p1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-void
.end method
