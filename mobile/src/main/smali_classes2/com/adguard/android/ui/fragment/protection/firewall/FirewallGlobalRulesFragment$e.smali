.class public final Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$e;
.super Lkotlin/jvm/internal/r;
.source "FirewallGlobalRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->Q(LC5/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/view/View;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroid/view/View;",
        "it",
        "Le7/E;",
        "a",
        "(Landroid/view/View;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LA7/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LA7/f<",
            "LI2/C$b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;


# direct methods
.method public constructor <init>(LA7/f;Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA7/f<",
            "LI2/C$b;",
            ">;",
            "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$e;->e:LA7/f;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$e;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;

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
.method public final a(Landroid/view/View;)V
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$e;->e:LA7/f;

    .line 7
    .line 8
    check-cast v0, Lt7/a;

    .line 9
    .line 10
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, LI2/C$b;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, LI2/C$b;->n()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$e;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;

    .line 25
    .line 26
    invoke-virtual {v0}, LI2/C$b;->l()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v1, v0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->G(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;Ljava/lang/String;Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, LI2/C$b;->e()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_1

    .line 41
    .line 42
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$e;->i:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->C(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)LI2/C;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, LI2/C;->k()V

    .line 49
    .line 50
    .line 51
    :cond_1
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$e;->a(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
