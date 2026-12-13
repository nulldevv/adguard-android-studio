.class public final Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$E;
.super Lkotlin/jvm/internal/r;
.source "FirewallRuleDetailsFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;->w0(LC5/b;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke",
        "()Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final synthetic e:LA7/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LA7/f<",
            "LI2/E$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LA7/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA7/f<",
            "+",
            "LI2/E$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$E;->e:LA7/f;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Boolean;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$E;->e:LA7/f;

    check-cast v0, Lt7/a;

    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/E$c;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LI2/E$c;->c()Z

    move-result v0

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$E;->e:LA7/f;

    check-cast v0, Lt7/a;

    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/E$c;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LI2/E$c;->o()Z

    move-result v0

    if-ne v0, v1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$E;->e:LA7/f;

    check-cast v0, Lt7/a;

    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/E$c;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LI2/E$c;->e()Z

    move-result v0

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$E;->e:LA7/f;

    check-cast v0, Lt7/a;

    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/E$c;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LI2/E$c;->m()Z

    move-result v0

    if-ne v0, v1, :cond_0

    const/4 v1, 0x0

    :cond_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$E;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
