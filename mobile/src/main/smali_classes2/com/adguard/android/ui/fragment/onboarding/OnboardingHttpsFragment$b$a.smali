.class public final synthetic Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment$b$a;
.super Ljava/lang/Object;
.source "OnboardingHttpsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic a:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->values()[Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v0, v0

    .line 6
    new-array v0, v0, [I

    .line 7
    .line 8
    :try_start_0
    sget-object v1, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->Full:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x1

    .line 15
    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    :catch_0
    sput-object v0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment$b$a;->a:[I

    .line 18
    .line 19
    return-void
.end method
