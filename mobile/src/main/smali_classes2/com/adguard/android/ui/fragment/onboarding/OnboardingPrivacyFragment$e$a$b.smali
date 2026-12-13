.class public final Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment$e$a$b;
.super Lkotlin/jvm/internal/r;
.source "OnboardingPrivacyFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment$e$a;->a(LD4/q;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Lcom/adguard/android/ui/viewmodel/onboarding/a$c;",
        "Ly4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0006\u001a\u00020\u00052\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "Lcom/adguard/android/ui/viewmodel/onboarding/a$c;",
        "Lcom/adguard/android/ui/fragment/onboarding/Level;",
        "level",
        "Ly4/b;",
        "dialog",
        "Le7/E;",
        "a",
        "(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;Ly4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment$e$a$b;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "level"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dialog"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment$e$a$b;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;

    .line 12
    .line 13
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;->S(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment$e$a$b;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;->U(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p2}, Ly4/d;->dismiss()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/android/ui/viewmodel/onboarding/a$c;

    .line 2
    .line 3
    check-cast p2, Ly4/b;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment$e$a$b;->a(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;Ly4/b;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Le7/E;->a:Le7/E;

    .line 9
    .line 10
    return-object p1
.end method
