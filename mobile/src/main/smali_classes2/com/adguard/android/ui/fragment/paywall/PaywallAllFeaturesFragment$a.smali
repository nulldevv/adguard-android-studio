.class public final Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$a;
.super Lkotlin/jvm/internal/r;
.source "PaywallAllFeaturesFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;->A(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;

.field public final synthetic i:Landroid/widget/Button;

.field public final synthetic j:Landroid/widget/Button;

.field public final synthetic k:Landroid/widget/Button;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$a;->e:Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$a;->i:Landroid/widget/Button;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$a;->j:Landroid/widget/Button;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$a;->k:Landroid/widget/Button;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$a;->e:Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$a;->i:Landroid/widget/Button;

    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;->w()I

    move-result v2

    invoke-virtual {v0, v1, v2}, LV1/e;->J(Landroid/widget/Button;I)V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$a;->j:Landroid/widget/Button;

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static {v0, v3, v1, v2}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$a;->e:Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$a;->k:Landroid/widget/Button;

    invoke-virtual {v0, v1}, LV1/e;->E(Landroid/widget/Button;)V

    return-void
.end method
