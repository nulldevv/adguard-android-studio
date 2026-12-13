.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B;->a(LN4/J;)V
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
            "LX2/c$d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

.field public final synthetic k:LN4/J;


# direct methods
.method public constructor <init>(LC5/b;Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LN4/J;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LX2/c$d;",
            ">;",
            "Landroid/view/View;",
            "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;",
            "LN4/J;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->k:LN4/J;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->invoke(Ljava/util/List;)V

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->e:LC5/b;

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LX2/c$d;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->i:Landroid/view/View;

    sget v2, Le/f;->z9:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    if-eqz v1, :cond_1

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    invoke-static {v2, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->M(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 4
    :cond_1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->i:Landroid/view/View;

    sget v2, Le/f;->m9:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    if-eqz v1, :cond_2

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    invoke-static {v2, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->K(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 5
    :cond_2
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->i:Landroid/view/View;

    sget v2, Le/f;->i7:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    if-eqz v1, :cond_3

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    invoke-static {v2, v1, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->U(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/widget/ImageView;LX2/c$d;)V

    .line 6
    :cond_3
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->i:Landroid/view/View;

    sget v2, Le/f;->A6:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    if-eqz v1, :cond_4

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->e:LC5/b;

    .line 7
    invoke-static {v2, v1, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->X(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LX2/c$d;)V

    .line 8
    invoke-virtual {v0}, LX2/c$d;->b()LX4/a;

    move-result-object v4

    invoke-static {v1, v4}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 9
    invoke-virtual {v0}, LX2/c$d;->f()Z

    move-result v4

    new-instance v5, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$a;

    invoke-direct {v5, v0, v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$a;-><init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    invoke-virtual {v1, v4, v5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 10
    invoke-virtual {v3}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LX2/c$d;

    .line 11
    instance-of v3, v2, LX2/c$d$a;

    if-eqz v3, :cond_4

    check-cast v2, LX2/c$d$a;

    invoke-virtual {v2}, LX2/c$d;->b()LX4/a;

    move-result-object v2

    invoke-static {v1, v2}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 12
    :cond_4
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    invoke-direct {v1, v2, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    invoke-virtual {v0}, LX2/c$d;->a()Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 14
    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v1, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 15
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 16
    check-cast v4, Ljava/lang/String;

    .line 17
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;

    invoke-virtual {v0}, LX2/c$d;->c()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v6

    xor-int/lit8 v6, v6, 0x1

    invoke-direct {v5, v2, v0, v4, v6}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Ljava/lang/String;Z)V

    .line 18
    invoke-interface {v3, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 19
    :cond_5
    invoke-interface {p1, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 20
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->k:LN4/J;

    sget-object v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$b;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$b;

    invoke-virtual {p1, v1}, LN4/a;->q(Lkotlin/jvm/functions/Function1;)V

    .line 21
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->k:LN4/J;

    new-instance v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$c;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    invoke-direct {v1, v2, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$c;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)V

    invoke-virtual {p1, v1}, LN4/a;->v(Lkotlin/jvm/functions/Function1;)V

    .line 22
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->J(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    move-result-object p1

    if-eqz p1, :cond_6

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->k:LN4/J;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->j:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 23
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$d;

    invoke-direct {v2, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$d;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    invoke-virtual {v0, p1, v2}, LN4/a;->z(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;)V

    :cond_6
    return-void
.end method
