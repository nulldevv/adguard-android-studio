.class public final Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$h$a;
.super Lkotlin/jvm/internal/r;
.source "AddFilterRuleFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$h;->a(LN4/J;)V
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
            "LI2/f$a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;


# direct methods
.method public constructor <init>(LC5/c;Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/c<",
            "LI2/f$a;",
            ">;",
            "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$h$a;->e:LC5/c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$h$a;->i:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$h$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 7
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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$h$a;->e:LC5/c;

    invoke-virtual {v0}, LC5/c;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/f$a;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-virtual {v0}, LI2/f$a;->g()LT2/k;

    move-result-object v1

    if-nez v1, :cond_1

    return-void

    .line 4
    :cond_1
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$h$a;->i:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    invoke-static {v3, v1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->z(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LT2/k;)I

    move-result v1

    invoke-direct {v2, v1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;-><init>(I)V

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {v0}, LI2/f$a;->i()Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$h$a;->i:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 6
    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v1, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    .line 8
    check-cast v5, LI2/f$d;

    .line 9
    new-instance v6, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;

    invoke-direct {v6, v2, v5}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LI2/f$d;)V

    .line 10
    invoke-interface {v3, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 11
    :cond_2
    invoke-interface {p1, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 12
    invoke-virtual {v0}, LI2/f$a;->e()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_3

    return-void

    .line 13
    :cond_3
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;

    sget v2, Le/l;->K0:I

    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;-><init>(I)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$h$a;->i:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 15
    new-instance v2, Ljava/util/ArrayList;

    invoke-static {v0, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 16
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 17
    check-cast v3, LI2/f$c;

    .line 18
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b;

    new-instance v5, LC5/a;

    invoke-virtual {v3}, LI2/f$c;->c()Z

    move-result v6

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-direct {v5, v6}, LC5/a;-><init>(Ljava/lang/Object;)V

    invoke-direct {v4, v1, v3, v5}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LI2/f$c;LC5/a;)V

    .line 19
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 20
    :cond_4
    invoke-interface {p1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-void
.end method
