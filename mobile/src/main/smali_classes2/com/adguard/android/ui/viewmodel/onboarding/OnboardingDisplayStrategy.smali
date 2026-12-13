.class public abstract enum Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;
.super Ljava/lang/Enum;
.source "OnboardingDisplayStrategy.kt"

# interfaces
.implements Lx5/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Additional;,
        Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Base;,
        Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Companion;,
        Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Full;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;",
        ">;",
        "Lx5/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0086\u0081\u0002\u0018\u0000 \u00052\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0005B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;",
        "",
        "Lx5/e;",
        "<init>",
        "(Ljava/lang/String;I)V",
        "Companion",
        "Base",
        "Additional",
        "Full",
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
.field private static final synthetic $ENTRIES:Lm7/a;

.field private static final synthetic $VALUES:[Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

.field public static final enum Additional:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

.field public static final enum Base:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

.field public static final Companion:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Companion;

.field public static final enum Full:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->Base:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->Additional:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->Full:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Base;

    .line 2
    .line 3
    const-string v1, "Base"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Base;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->Base:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Additional;

    .line 12
    .line 13
    const-string v1, "Additional"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Additional;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->Additional:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Full;

    .line 22
    .line 23
    const-string v1, "Full"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Full;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->Full:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 30
    .line 31
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->$values()[Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->$VALUES:[Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 36
    .line 37
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->$ENTRIES:Lm7/a;

    .line 42
    .line 43
    new-instance v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Companion;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->Companion:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy$Companion;

    .line 50
    .line 51
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ILkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->$VALUES:[Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public abstract synthetic getCode()I
.end method
