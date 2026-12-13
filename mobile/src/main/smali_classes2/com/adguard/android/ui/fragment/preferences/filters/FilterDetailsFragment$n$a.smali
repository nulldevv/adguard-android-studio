.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$n$a;
.super Lkotlin/jvm/internal/r;
.source "FilterDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$n;->a(LN4/J;)V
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
            "LI2/x$a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/x$a;",
            ">;",
            "Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;",
            "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$n$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$n$a;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$n$a;->j:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$n$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 10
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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$n$a;->e:LC5/b;

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/x$a;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-virtual {v0}, LI2/x$a;->f()Lp1/d;

    move-result-object v1

    if-nez v1, :cond_1

    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$n$a;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->h(Landroidx/fragment/app/Fragment;)V

    return-void

    .line 4
    :cond_1
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$n$a;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    invoke-static {v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;->J(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)LA2/b;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {v2}, LA2/b;->c()Z

    .line 5
    :cond_2
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$n$a;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$n$a;->j:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$n$a;->e:LC5/b;

    invoke-static {v2, v3, v4}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;->N(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;LC5/b;)V

    .line 6
    invoke-virtual {v1}, Lp1/d;->a()Lp1/a;

    move-result-object v2

    invoke-virtual {v2}, Lp1/a;->g()Ljava/util/Date;

    move-result-object v4

    if-eqz v4, :cond_3

    sget-object v3, La3/c;->a:La3/c;

    invoke-static {}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;->D()LC3/a;

    move-result-object v5

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$n$a;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    invoke-static {v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;->F(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)LF5/f;

    move-result-object v6

    const/4 v8, 0x4

    const/4 v9, 0x0

    const/4 v7, 0x0

    invoke-static/range {v3 .. v9}, La3/c;->c(La3/c;Ljava/util/Date;LC3/n;LF5/f;La3/b;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_3

    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;

    invoke-virtual {v0}, LI2/x$a;->c()LX4/a;

    move-result-object v4

    invoke-direct {v3, v2, v4}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$c;-><init>(Ljava/lang/String;LX4/a;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    :cond_3
    invoke-virtual {v0}, LI2/x$a;->e()Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$d;

    invoke-virtual {v0}, LI2/x$a;->c()LX4/a;

    move-result-object v4

    invoke-direct {v3, v2, v4}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$d;-><init>(ILX4/a;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    :cond_4
    invoke-virtual {v1}, Lp1/d;->a()Lp1/a;

    move-result-object v2

    invoke-virtual {v2}, Lp1/a;->d()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lx3/v;->e(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_5

    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$b;

    invoke-virtual {v0}, LI2/x$a;->c()LX4/a;

    move-result-object v4

    invoke-direct {v3, v2, v4}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$b;-><init>(Ljava/lang/String;LX4/a;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    :cond_5
    invoke-virtual {v1}, Lp1/d;->a()Lp1/a;

    move-result-object v2

    invoke-virtual {v2}, Lp1/a;->k()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_6

    invoke-static {v2}, Lx3/v;->e(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_6

    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$e;

    invoke-virtual {v0}, LI2/x$a;->c()LX4/a;

    move-result-object v4

    invoke-direct {v3, v2, v4}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$e;-><init>(Ljava/lang/String;LX4/a;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    :cond_6
    invoke-virtual {v1}, Lp1/d;->a()Lp1/a;

    move-result-object v2

    invoke-virtual {v2}, Lp1/a;->c()Lcom/adguard/android/model/filter/FilterGroup;

    move-result-object v2

    sget-object v3, Lcom/adguard/android/model/filter/FilterGroup;->Custom:Lcom/adguard/android/model/filter/FilterGroup;

    if-ne v2, v3, :cond_7

    .line 11
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$n$a;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    invoke-virtual {v1}, Lp1/d;->b()I

    move-result v4

    invoke-virtual {v1}, Lp1/d;->c()Lp1/b;

    move-result-object v1

    invoke-virtual {v1}, Lp1/b;->c()Z

    move-result v1

    invoke-virtual {v0}, LI2/x$a;->c()LX4/a;

    move-result-object v5

    invoke-direct {v2, v3, v4, v1, v5}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$h;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;IZLX4/a;)V

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    :cond_7
    invoke-virtual {v0}, LI2/x$a;->i()Ljava/util/Map;

    move-result-object v1

    invoke-static {v1}, Lx3/o;->b(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v1

    if-nez v1, :cond_8

    return-void

    .line 13
    :cond_8
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$f;

    invoke-direct {v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$f;-><init>()V

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/Map;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 15
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    .line 16
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp1/c;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lq1/a;

    invoke-virtual {v0}, LI2/x$a;->c()LX4/a;

    move-result-object v6

    invoke-direct {v4, v5, v3, v6}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$g;-><init>(Lp1/c;Lq1/a;LX4/a;)V

    .line 17
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 18
    :cond_9
    invoke-interface {p1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-void
.end method
