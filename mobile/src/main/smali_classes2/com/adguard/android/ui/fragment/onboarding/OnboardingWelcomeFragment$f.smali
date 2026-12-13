.class public final Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$f;
.super Lkotlin/jvm/internal/r;
.source "OnboardingWelcomeFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;->M(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$f;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$f;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$f;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;

    const-string v2, "$this_apply"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;->E(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;Landroid/view/View;)V

    return-void
.end method
