.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$k$a;
.super Lkotlin/jvm/internal/r;
.source "DnsFilterDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$k;->a(LN4/J;)V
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
            "LI2/t$b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/t$b;",
            ">;",
            "Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$k$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$k$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$k$a;->invoke(Ljava/util/List;)V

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$k$a;->e:LC5/b;

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/t$b;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-virtual {v0}, LI2/t$b;->b()Lo1/b;

    move-result-object v1

    .line 4
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$k$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;

    invoke-direct {v2, v3, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;LI2/t$b;)V

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {v1}, Lo1/b;->a()Lp1/a;

    move-result-object v2

    invoke-virtual {v2}, Lp1/a;->g()Ljava/util/Date;

    move-result-object v4

    if-eqz v4, :cond_1

    sget-object v3, La3/c;->a:La3/c;

    invoke-static {}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;->w()LC3/a;

    move-result-object v5

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$k$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;

    invoke-static {v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;->x(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;)LF5/f;

    move-result-object v6

    const/4 v8, 0x4

    const/4 v9, 0x0

    const/4 v7, 0x0

    invoke-static/range {v3 .. v9}, La3/c;->c(La3/c;Ljava/util/Date;LC3/n;LF5/f;La3/b;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    new-instance v3, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$d;

    invoke-virtual {v0}, LI2/t$b;->a()LX4/a;

    move-result-object v4

    invoke-direct {v3, v2, v4}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$d;-><init>(Ljava/lang/String;LX4/a;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    :cond_1
    invoke-virtual {v0}, LI2/t$b;->h()Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    new-instance v3, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$e;

    invoke-virtual {v0}, LI2/t$b;->a()LX4/a;

    move-result-object v4

    invoke-direct {v3, v2, v4}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$e;-><init>(ILX4/a;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    :cond_2
    invoke-virtual {v1}, Lo1/b;->a()Lp1/a;

    move-result-object v2

    invoke-virtual {v2}, Lp1/a;->d()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lx3/v;->e(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_3

    new-instance v3, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$c;

    invoke-virtual {v0}, LI2/t$b;->a()LX4/a;

    move-result-object v4

    invoke-direct {v3, v2, v4}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$c;-><init>(Ljava/lang/String;LX4/a;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    :cond_3
    invoke-virtual {v1}, Lo1/b;->a()Lp1/a;

    move-result-object v1

    invoke-virtual {v1}, Lp1/a;->k()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-static {v1}, Lx3/v;->e(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_4

    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$f;

    invoke-virtual {v0}, LI2/t$b;->a()LX4/a;

    move-result-object v3

    invoke-direct {v2, v1, v3}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$f;-><init>(Ljava/lang/String;LX4/a;)V

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    :cond_4
    invoke-virtual {v0}, LI2/t$b;->j()Ljava/util/Map;

    move-result-object v1

    invoke-static {v1}, Lx3/o;->b(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v1

    if-nez v1, :cond_5

    return-void

    .line 10
    :cond_5
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$g;

    invoke-direct {v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$g;-><init>()V

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/Map;->size()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    .line 13
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$h;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp1/c;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lq1/a;

    invoke-virtual {v0}, LI2/t$b;->a()LX4/a;

    move-result-object v6

    invoke-direct {v4, v5, v3, v6}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$h;-><init>(Lp1/c;Lq1/a;LX4/a;)V

    .line 14
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 15
    :cond_6
    invoke-interface {p1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-void
.end method
