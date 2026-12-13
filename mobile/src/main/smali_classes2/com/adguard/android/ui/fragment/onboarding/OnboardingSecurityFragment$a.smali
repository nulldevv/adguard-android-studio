.class public final Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$a;
.super Lkotlin/jvm/internal/r;
.source "OnboardingSecurityFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "functionalityAvailable",
        "Le7/E;",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;

.field public final synthetic i:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$a;->i:Landroid/widget/TextView;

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
.method public final a(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;->O(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$a;->i:Landroid/widget/TextView;

    .line 9
    .line 10
    const-string v2, "$note"

    .line 11
    .line 12
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;->P(Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;Landroid/widget/TextView;Z)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$a;->i:Landroid/widget/TextView;

    .line 19
    .line 20
    new-instance v0, Lj5/b;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$a;->i:Landroid/widget/TextView;

    .line 23
    .line 24
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    new-instance v2, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$a$a;

    .line 28
    .line 29
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment;

    .line 30
    .line 31
    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$a$a;-><init>(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const-string v3, "showPromoActivity"

    .line 35
    .line 36
    invoke-static {v3, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    filled-new-array {v2}, [Le7/n;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-direct {v0, v1, v2}, Lj5/b;-><init>(Landroid/view/View;[Le7/n;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$a;->i:Landroid/widget/TextView;

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const-string v1, "getContext(...)"

    .line 57
    .line 58
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sget v1, Le/b;->E:I

    .line 62
    .line 63
    invoke-static {v0, v1}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setLinkTextColor(I)V

    .line 68
    .line 69
    .line 70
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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingSecurityFragment$a;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
