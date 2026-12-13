.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;
.super Lkotlin/jvm/internal/r;
.source "DnsServersListFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j;->a(LN4/J;)V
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
            "LL2/f$e;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LL2/f$e;",
            ">;",
            "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 5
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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;->e:LC5/b;

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LL2/f$e;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    const/4 v0, 0x3

    const/4 v2, 0x0

    invoke-static {p1, v1, v2, v0, v2}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    return-void

    .line 3
    :cond_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    invoke-static {v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->F(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)LA2/b;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v2}, LA2/b;->c()Z

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_1

    move v1, v3

    .line 4
    :cond_1
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    invoke-static {v2, v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->A(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LL2/f$e;Z)Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;

    move-result-object v2

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    sget v4, Le/l;->Qu:I

    invoke-direct {v2, v3, v4}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;I)V

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    invoke-static {v2, v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->y(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LL2/f$e;Z)Ljava/util/List;

    move-result-object v2

    invoke-interface {p1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 7
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    sget v4, Le/l;->Su:I

    invoke-direct {v2, v3, v4}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;I)V

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    invoke-static {v2, v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->D(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LL2/f$e;Z)Ljava/util/List;

    move-result-object v2

    invoke-interface {p1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    sget v4, Le/l;->Ru:I

    invoke-direct {v2, v3, v4}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;I)V

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$a;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$a;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V

    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$j$a;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    invoke-static {v2, v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;->B(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LL2/f$e;Z)Ljava/util/List;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-void
.end method
