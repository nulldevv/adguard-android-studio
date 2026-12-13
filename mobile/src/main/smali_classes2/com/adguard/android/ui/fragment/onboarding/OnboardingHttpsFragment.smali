.class public final Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;
.super LU1/a;
.source "OnboardingHttpsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0003\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;",
        "LU1/a;",
        "<init>",
        "()V",
        "Le7/E;",
        "N",
        "Landroid/view/View;",
        "view",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "",
        "requestCode",
        "resultCode",
        "Landroid/content/Intent;",
        "data",
        "onActivityResult",
        "(IILandroid/content/Intent;)V",
        "onResume",
        "s",
        "a",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final s:Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;->s:Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    sget v0, Le/g;->e1:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, LU1/a;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic L(Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;->O(Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M(Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;->P(Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final N()V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LU1/a;->I(Lt7/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final O(Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lg5/k;->a:Lg5/k;

    .line 7
    .line 8
    const-class v0, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;

    .line 9
    .line 10
    const/16 v1, 0x94

    .line 11
    .line 12
    invoke-virtual {p1, p0, v0, v1}, Lg5/k;->y(Landroidx/fragment/app/Fragment;Ljava/lang/Class;I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static final P(Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;->N()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/Fragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/16 p2, 0x94

    .line 5
    .line 6
    if-ne p1, p2, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;->N()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    sget v0, Le/k;->b:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LU1/a;->J(I)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, LU1/a;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, LU1/a;->F()Landroid/widget/Button;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    new-instance p2, LU1/d;

    .line 16
    .line 17
    invoke-direct {p2, p0}, LU1/d;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0}, LU1/a;->E()Landroid/widget/Button;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    new-instance p2, LU1/e;

    .line 30
    .line 31
    invoke-direct {p2, p0}, LU1/e;-><init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method
