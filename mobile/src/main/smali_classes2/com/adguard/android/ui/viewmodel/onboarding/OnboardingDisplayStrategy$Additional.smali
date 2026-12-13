.class final Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Additional;
.super Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;
.source "OnboardingDisplayStrategy.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Additional"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\u00c6\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096D\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Additional;",
        "Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;",
        "code",
        "",
        "getCode",
        "()I",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final code:I


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    .line 3
    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    iput p1, p0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Additional;->code:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Additional;->code:I

    .line 2
    .line 3
    return v0
.end method
