.class public final Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment$c;
.super Lkotlin/jvm/internal/r;
.source "TvOnboardingWelcomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;->x(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Boolean;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "Lm6/E;",
        "a",
        "(Z)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;->o(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;)LU0/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, LU0/a;->Q0(Z)V

    .line 8
    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment$c;->e:Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;->n(Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;)LM2/s;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p1}, LM2/s;->a()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment$c;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 11
    .line 12
    return-object p1
.end method
