.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$i;
.super Lkotlin/jvm/internal/r;
.source "DnsFilterDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC5/b<",
        "LI2/t$b;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LC5/b;",
        "LI2/t$b;",
        "configurationHolder",
        "Le7/E;",
        "a",
        "(LC5/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;

.field public final synthetic i:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$i;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$i;->i:Landroid/view/View;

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
.method public final a(LC5/b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/t$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "configurationHolder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$i;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    const/4 v1, 0x3

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {p1, v0, v2, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$i;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$i;->i:Landroid/view/View;

    .line 24
    .line 25
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;->F(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;Landroid/view/View;LC5/b;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$i;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;->z(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;)LA2/b;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, LA2/b;->c()Z

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$i;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;->y(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;)LN4/Q;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-virtual {v0}, LN4/Q;->a()V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$i;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;

    .line 52
    .line 53
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$i;->i:Landroid/view/View;

    .line 54
    .line 55
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;->E(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;Landroid/view/View;LC5/b;)LN4/Q;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;->D(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;LN4/Q;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$i;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
