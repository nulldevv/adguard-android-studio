.class public final Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$g$a;
.super Lkotlin/jvm/internal/r;
.source "AnnoyancesBlockingFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$g;->a(LN4/J;)V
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
            "LI2/h$a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/h$a;",
            ">;",
            "Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$g$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$g$a;->i:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$g$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 6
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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$g$a;->e:LC5/b;

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/h$a;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-virtual {v0}, LI2/h$a;->f()Lp1/d;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$g$a;->i:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    .line 4
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;

    new-instance v4, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$f;

    invoke-direct {v4, v1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$f;-><init>(Lp1/d;)V

    new-instance v5, LC5/a;

    invoke-virtual {v1}, Lp1/d;->c()Lp1/b;

    move-result-object v1

    invoke-virtual {v1}, Lp1/b;->a()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-direct {v5, v1}, LC5/a;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0}, LI2/h$a;->h()LX4/a;

    move-result-object v1

    invoke-direct {v3, v2, v4, v5, v1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;LC5/a;LX4/a;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    :cond_1
    invoke-virtual {v0}, LI2/h$a;->b()Lp1/d;

    move-result-object v1

    if-eqz v1, :cond_2

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$g$a;->i:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    .line 6
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;

    new-instance v4, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$b;

    invoke-direct {v4, v1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$b;-><init>(Lp1/d;)V

    new-instance v5, LC5/a;

    invoke-virtual {v1}, Lp1/d;->c()Lp1/b;

    move-result-object v1

    invoke-virtual {v1}, Lp1/b;->a()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-direct {v5, v1}, LC5/a;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0}, LI2/h$a;->h()LX4/a;

    move-result-object v1

    invoke-direct {v3, v2, v4, v5, v1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;LC5/a;LX4/a;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    :cond_2
    invoke-virtual {v0}, LI2/h$a;->e()Lp1/d;

    move-result-object v1

    if-eqz v1, :cond_3

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$g$a;->i:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    .line 8
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;

    new-instance v4, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$e;

    invoke-direct {v4, v1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$e;-><init>(Lp1/d;)V

    new-instance v5, LC5/a;

    invoke-virtual {v1}, Lp1/d;->c()Lp1/b;

    move-result-object v1

    invoke-virtual {v1}, Lp1/b;->a()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-direct {v5, v1}, LC5/a;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0}, LI2/h$a;->h()LX4/a;

    move-result-object v1

    invoke-direct {v3, v2, v4, v5, v1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;LC5/a;LX4/a;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    :cond_3
    invoke-virtual {v0}, LI2/h$a;->c()Lp1/d;

    move-result-object v1

    if-eqz v1, :cond_4

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$g$a;->i:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    .line 10
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;

    new-instance v4, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$c;

    invoke-direct {v4, v1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$c;-><init>(Lp1/d;)V

    new-instance v5, LC5/a;

    invoke-virtual {v1}, Lp1/d;->c()Lp1/b;

    move-result-object v1

    invoke-virtual {v1}, Lp1/b;->a()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-direct {v5, v1}, LC5/a;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0}, LI2/h$a;->h()LX4/a;

    move-result-object v1

    invoke-direct {v3, v2, v4, v5, v1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;LC5/a;LX4/a;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    :cond_4
    invoke-virtual {v0}, LI2/h$a;->g()Lp1/d;

    move-result-object v1

    if-eqz v1, :cond_5

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$g$a;->i:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    .line 12
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;

    new-instance v4, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$a;

    invoke-direct {v4, v1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$a;-><init>(Lp1/d;)V

    new-instance v5, LC5/a;

    invoke-virtual {v1}, Lp1/d;->c()Lp1/b;

    move-result-object v1

    invoke-virtual {v1}, Lp1/b;->a()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-direct {v5, v1}, LC5/a;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0}, LI2/h$a;->h()LX4/a;

    move-result-object v1

    invoke-direct {v3, v2, v4, v5, v1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;LC5/a;LX4/a;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    :cond_5
    invoke-virtual {v0}, LI2/h$a;->d()Lp1/d;

    move-result-object v1

    if-eqz v1, :cond_6

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$g$a;->i:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    .line 14
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;

    new-instance v4, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$d;

    invoke-direct {v4, v1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a$d;-><init>(Lp1/d;)V

    new-instance v5, LC5/a;

    invoke-virtual {v1}, Lp1/d;->c()Lp1/b;

    move-result-object v1

    invoke-virtual {v1}, Lp1/b;->a()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-direct {v5, v1}, LC5/a;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0}, LI2/h$a;->h()LX4/a;

    move-result-object v1

    invoke-direct {v3, v2, v4, v5, v1}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$a;LC5/a;LX4/a;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    :cond_6
    invoke-virtual {v0}, LI2/h$a;->i()Ljava/util/List;

    move-result-object v1

    if-nez v1, :cond_7

    return-void

    .line 16
    :cond_7
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$c;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$g$a;->i:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    invoke-virtual {v0}, LI2/h$a;->i()Ljava/util/List;

    move-result-object v3

    invoke-virtual {v0}, LI2/h$a;->h()LX4/a;

    move-result-object v0

    invoke-direct {v1, v2, v3, v0}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$c;-><init>(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;Ljava/util/List;LX4/a;)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method
