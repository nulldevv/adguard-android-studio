.class public final enum Lcom/adguard/android/storage/LicenseExpirationPeriod;
.super Ljava/lang/Enum;
.source "LicenseExpirationPeriod.kt"

# interfaces
.implements Lx5/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/storage/LicenseExpirationPeriod$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/storage/LicenseExpirationPeriod;",
        ">;",
        "Lx5/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000e\u0008\u0086\u0081\u0002\u0018\u0000 \u000c2\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000cB\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tR\u0011\u0010\u000b\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\tj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/adguard/android/storage/LicenseExpirationPeriod;",
        "",
        "Lx5/e;",
        "",
        "code",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "getCode",
        "()I",
        "getDaysBeforeExpiration",
        "daysBeforeExpiration",
        "Companion",
        "TwoWeeksBeforeLicenseExpiration",
        "OneDayBeforeLicenseExpiration",
        "LessThanADayBeforeLicenseExpiration",
        "AlreadyExpired",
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

.field private static final synthetic $VALUES:[Lcom/adguard/android/storage/LicenseExpirationPeriod;

.field public static final enum AlreadyExpired:Lcom/adguard/android/storage/LicenseExpirationPeriod;

.field public static final Companion:Lcom/adguard/android/storage/LicenseExpirationPeriod$Companion;

.field public static final enum LessThanADayBeforeLicenseExpiration:Lcom/adguard/android/storage/LicenseExpirationPeriod;

.field public static final enum OneDayBeforeLicenseExpiration:Lcom/adguard/android/storage/LicenseExpirationPeriod;

.field public static final enum TwoWeeksBeforeLicenseExpiration:Lcom/adguard/android/storage/LicenseExpirationPeriod;


# instance fields
.field private final code:I


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/storage/LicenseExpirationPeriod;
    .locals 4

    .line 1
    sget-object v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;->TwoWeeksBeforeLicenseExpiration:Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/storage/LicenseExpirationPeriod;->OneDayBeforeLicenseExpiration:Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/storage/LicenseExpirationPeriod;->LessThanADayBeforeLicenseExpiration:Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/android/storage/LicenseExpirationPeriod;->AlreadyExpired:Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 2
    .line 3
    const/16 v1, 0xe

    .line 4
    .line 5
    const-string v2, "TwoWeeksBeforeLicenseExpiration"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lcom/adguard/android/storage/LicenseExpirationPeriod;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;->TwoWeeksBeforeLicenseExpiration:Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 12
    .line 13
    new-instance v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 14
    .line 15
    const-string v1, "OneDayBeforeLicenseExpiration"

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/android/storage/LicenseExpirationPeriod;-><init>(Ljava/lang/String;II)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;->OneDayBeforeLicenseExpiration:Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 22
    .line 23
    new-instance v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 24
    .line 25
    const-string v1, "LessThanADayBeforeLicenseExpiration"

    .line 26
    .line 27
    const/4 v2, 0x2

    .line 28
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/storage/LicenseExpirationPeriod;-><init>(Ljava/lang/String;II)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;->LessThanADayBeforeLicenseExpiration:Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 32
    .line 33
    new-instance v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 34
    .line 35
    const/4 v1, 0x3

    .line 36
    const/4 v2, -0x1

    .line 37
    const-string v3, "AlreadyExpired"

    .line 38
    .line 39
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/android/storage/LicenseExpirationPeriod;-><init>(Ljava/lang/String;II)V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;->AlreadyExpired:Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 43
    .line 44
    invoke-static {}, Lcom/adguard/android/storage/LicenseExpirationPeriod;->$values()[Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sput-object v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;->$VALUES:[Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 49
    .line 50
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sput-object v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;->$ENTRIES:Lm7/a;

    .line 55
    .line 56
    new-instance v0, Lcom/adguard/android/storage/LicenseExpirationPeriod$Companion;

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-direct {v0, v1}, Lcom/adguard/android/storage/LicenseExpirationPeriod$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 60
    .line 61
    .line 62
    sput-object v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;->Companion:Lcom/adguard/android/storage/LicenseExpirationPeriod$Companion;

    .line 63
    .line 64
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/adguard/android/storage/LicenseExpirationPeriod;->code:I

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Lcom/adguard/android/storage/LicenseExpirationPeriod;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/storage/LicenseExpirationPeriod;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/storage/LicenseExpirationPeriod;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/storage/LicenseExpirationPeriod;->$VALUES:[Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/storage/LicenseExpirationPeriod;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/storage/LicenseExpirationPeriod;->code:I

    .line 2
    .line 3
    return v0
.end method

.method public final getDaysBeforeExpiration()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/storage/LicenseExpirationPeriod;->getCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method
