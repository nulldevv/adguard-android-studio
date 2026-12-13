.class public final Lcom/adguard/android/ui/viewmodel/onboarding/a$g;
.super Lkotlin/jvm/internal/r;
.source "OnboardingViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/viewmodel/onboarding/a;->D(Landroid/content/Context;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/viewmodel/onboarding/a;

.field public final synthetic i:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/viewmodel/onboarding/a;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/onboarding/a$g;->e:Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/viewmodel/onboarding/a$g;->i:Landroid/content/Context;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/onboarding/a$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/onboarding/a$g;->e:Lcom/adguard/android/ui/viewmodel/onboarding/a;

    invoke-virtual {v0}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->y()Lg5/l;

    move-result-object v0

    new-instance v1, Lcom/adguard/android/ui/viewmodel/onboarding/a$b;

    .line 3
    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/onboarding/a$g;->e:Lcom/adguard/android/ui/viewmodel/onboarding/a;

    invoke-static {v2}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->d(Lcom/adguard/android/ui/viewmodel/onboarding/a;)LJ/i;

    move-result-object v2

    invoke-interface {v2}, LJ/i;->B4()LJ/l;

    move-result-object v2

    invoke-virtual {v2}, LJ/l;->d()Z

    move-result v2

    .line 4
    sget-object v3, Lcom/adguard/android/service/vpn/LocalVpnService;->G:Lcom/adguard/android/service/vpn/LocalVpnService$a;

    iget-object v4, p0, Lcom/adguard/android/ui/viewmodel/onboarding/a$g;->i:Landroid/content/Context;

    invoke-virtual {v3, v4}, Lcom/adguard/android/service/vpn/LocalVpnService$a;->o(Landroid/content/Context;)Z

    move-result v3

    .line 5
    iget-object v4, p0, Lcom/adguard/android/ui/viewmodel/onboarding/a$g;->e:Lcom/adguard/android/ui/viewmodel/onboarding/a;

    invoke-static {v4}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->g(Lcom/adguard/android/ui/viewmodel/onboarding/a;)LY0/c;

    move-result-object v4

    invoke-interface {v4}, LY0/c;->w3()Lcom/adguard/android/storage/RoutingMode;

    move-result-object v4

    sget-object v5, Lcom/adguard/android/storage/RoutingMode;->LocalVpn:Lcom/adguard/android/storage/RoutingMode;

    if-ne v4, v5, :cond_0

    const/4 v4, 0x1

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    .line 6
    :goto_0
    invoke-direct {v1, v2, v3, v4}, Lcom/adguard/android/ui/viewmodel/onboarding/a$b;-><init>(ZZZ)V

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
