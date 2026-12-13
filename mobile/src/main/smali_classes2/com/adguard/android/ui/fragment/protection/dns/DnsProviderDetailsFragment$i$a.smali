.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;
.super Lkotlin/jvm/internal/r;
.source "DnsProviderDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i;->a(LN4/J;)V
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
            "LL2/e$b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;

.field public final synthetic j:Landroid/view/View;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LL2/e$b;",
            ">;",
            "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->j:Landroid/view/View;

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

.method public static synthetic a(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;LL2/e$b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->b(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;LL2/e$b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final b(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;LL2/e$b;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "$configuration"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;->z(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)LL2/e;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p1}, LL2/e$b;->e()LI3/b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p2, p1}, LL2/e;->n(LI3/b;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->h(Landroidx/fragment/app/Fragment;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 14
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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->e:LC5/b;

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LL2/e$b;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;

    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;->y(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)LA2/b;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, LA2/b;->c()Z

    .line 4
    :cond_1
    invoke-virtual {v0}, LL2/e$b;->h()LI3/a;

    move-result-object v1

    .line 5
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;

    invoke-static {v3}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;->w(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)LF5/f;

    move-result-object v2

    invoke-virtual {v1, v2}, LI3/a;->f(LF5/f;)Ljava/lang/String;

    move-result-object v4

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;

    invoke-static {v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;->w(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)LF5/f;

    move-result-object v2

    invoke-virtual {v1, v2}, LI3/a;->e(LF5/f;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0}, LL2/e$b;->a()LX4/a;

    move-result-object v6

    invoke-virtual {v1}, LI3/a;->d()I

    move-result v7

    move-object v2, v8

    invoke-direct/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;Ljava/lang/String;Ljava/lang/String;LX4/a;I)V

    invoke-interface {p1, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    invoke-virtual {v1}, LI3/a;->c()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2

    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$f;

    invoke-virtual {v0}, LL2/e$b;->a()LX4/a;

    move-result-object v3

    invoke-direct {v2, v1, v3}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$f;-><init>(Ljava/lang/String;LX4/a;)V

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    :cond_2
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$d;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;

    invoke-direct {v1, v2, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;LL2/e$b;)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$e;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;

    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    invoke-virtual {v0}, LL2/e$b;->f()Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->j:Landroid/view/View;

    .line 10
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 11
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    .line 12
    check-cast v5, LI3/d;

    .line 13
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;->w(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)LF5/f;

    move-result-object v6

    invoke-virtual {v5, v6}, LI3/d;->b(LF5/f;)Ljava/lang/String;

    move-result-object v6

    .line 14
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;->w(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;)LF5/f;

    move-result-object v7

    invoke-virtual {v5, v7}, LI3/d;->a(LF5/f;)Ljava/lang/String;

    move-result-object v7

    .line 15
    invoke-virtual {v5}, LI3/d;->c()Ljava/lang/String;

    move-result-object v10

    .line 16
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v8

    const-string v5, "getContext(...)"

    invoke-static {v8, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    sget v11, Le/e;->T:I

    const/4 v12, 0x1

    const/4 v13, 0x0

    const/4 v9, 0x0

    invoke-static/range {v8 .. v13}, Ly3/g;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)I

    move-result v5

    .line 17
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;

    invoke-virtual {v0}, LL2/e$b;->a()LX4/a;

    move-result-object v9

    invoke-direct {v8, v6, v7, v5, v9}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$b;-><init>(Ljava/lang/String;Ljava/lang/String;ILX4/a;)V

    .line 18
    invoke-interface {v4, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 19
    :cond_3
    invoke-interface {p1, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 20
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->j:Landroid/view/View;

    sget v1, Le/f;->F8:I

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$i$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;

    check-cast p1, Landroid/widget/Button;

    .line 21
    invoke-virtual {v0}, LL2/e$b;->i()Z

    move-result v2

    if-eqz v2, :cond_4

    sget v2, Le/l;->uu:I

    goto :goto_1

    :cond_4
    sget v2, Le/l;->vu:I

    :goto_1
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 22
    invoke-virtual {v0}, LL2/e$b;->i()Z

    move-result v2

    xor-int/lit8 v2, v2, 0x1

    invoke-virtual {p1, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 23
    new-instance v2, Lh2/I;

    invoke-direct {v2, v1, v0}, Lh2/I;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;LL2/e$b;)V

    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
