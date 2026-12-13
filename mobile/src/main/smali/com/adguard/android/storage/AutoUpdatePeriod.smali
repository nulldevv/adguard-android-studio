.class public final enum Lcom/adguard/android/storage/AutoUpdatePeriod;
.super Ljava/lang/Enum;
.source "AutoUpdatePeriod.kt"

# interfaces
.implements Lx5/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/storage/AutoUpdatePeriod$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/storage/AutoUpdatePeriod;",
        ">;",
        "Lx5/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0010\u0008\u0086\u0081\u0002\u0018\u0000 \u000c2\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000cB\u0019\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0008\u001a\u0004\u0008\u000b\u0010\nj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adguard/android/storage/AutoUpdatePeriod;",
        "",
        "Lx5/e;",
        "",
        "code",
        "hours",
        "<init>",
        "(Ljava/lang/String;III)V",
        "I",
        "getCode",
        "()I",
        "getHours",
        "Companion",
        "Hour",
        "ThreeHours",
        "SixHours",
        "TwelveHours",
        "Day",
        "TwoDays",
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

.field private static final synthetic $VALUES:[Lcom/adguard/android/storage/AutoUpdatePeriod;

.field public static final Companion:Lcom/adguard/android/storage/AutoUpdatePeriod$Companion;

.field public static final enum Day:Lcom/adguard/android/storage/AutoUpdatePeriod;

.field public static final enum Hour:Lcom/adguard/android/storage/AutoUpdatePeriod;

.field public static final enum SixHours:Lcom/adguard/android/storage/AutoUpdatePeriod;

.field public static final enum ThreeHours:Lcom/adguard/android/storage/AutoUpdatePeriod;

.field public static final enum TwelveHours:Lcom/adguard/android/storage/AutoUpdatePeriod;

.field public static final enum TwoDays:Lcom/adguard/android/storage/AutoUpdatePeriod;


# instance fields
.field private final code:I

.field private final hours:I


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/storage/AutoUpdatePeriod;
    .locals 6

    .line 1
    sget-object v0, Lcom/adguard/android/storage/AutoUpdatePeriod;->Hour:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/storage/AutoUpdatePeriod;->ThreeHours:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/storage/AutoUpdatePeriod;->SixHours:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/android/storage/AutoUpdatePeriod;->TwelveHours:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/android/storage/AutoUpdatePeriod;->Day:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 10
    .line 11
    sget-object v5, Lcom/adguard/android/storage/AutoUpdatePeriod;->TwoDays:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 2
    .line 3
    const-string v1, "Hour"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v2, v3}, Lcom/adguard/android/storage/AutoUpdatePeriod;-><init>(Ljava/lang/String;III)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/adguard/android/storage/AutoUpdatePeriod;->Hour:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 11
    .line 12
    new-instance v0, Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 13
    .line 14
    const-string v1, "ThreeHours"

    .line 15
    .line 16
    const/4 v2, 0x3

    .line 17
    invoke-direct {v0, v1, v3, v3, v2}, Lcom/adguard/android/storage/AutoUpdatePeriod;-><init>(Ljava/lang/String;III)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/adguard/android/storage/AutoUpdatePeriod;->ThreeHours:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 21
    .line 22
    new-instance v0, Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    const/4 v3, 0x6

    .line 26
    const-string v4, "SixHours"

    .line 27
    .line 28
    invoke-direct {v0, v4, v1, v1, v3}, Lcom/adguard/android/storage/AutoUpdatePeriod;-><init>(Ljava/lang/String;III)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lcom/adguard/android/storage/AutoUpdatePeriod;->SixHours:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 32
    .line 33
    new-instance v0, Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 34
    .line 35
    const-string v1, "TwelveHours"

    .line 36
    .line 37
    const/16 v3, 0xc

    .line 38
    .line 39
    invoke-direct {v0, v1, v2, v2, v3}, Lcom/adguard/android/storage/AutoUpdatePeriod;-><init>(Ljava/lang/String;III)V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lcom/adguard/android/storage/AutoUpdatePeriod;->TwelveHours:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 43
    .line 44
    new-instance v0, Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 45
    .line 46
    const/4 v1, 0x4

    .line 47
    const/16 v2, 0x18

    .line 48
    .line 49
    const-string v3, "Day"

    .line 50
    .line 51
    invoke-direct {v0, v3, v1, v1, v2}, Lcom/adguard/android/storage/AutoUpdatePeriod;-><init>(Ljava/lang/String;III)V

    .line 52
    .line 53
    .line 54
    sput-object v0, Lcom/adguard/android/storage/AutoUpdatePeriod;->Day:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 55
    .line 56
    new-instance v0, Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 57
    .line 58
    const/4 v1, 0x5

    .line 59
    const/16 v2, 0x30

    .line 60
    .line 61
    const-string v3, "TwoDays"

    .line 62
    .line 63
    invoke-direct {v0, v3, v1, v1, v2}, Lcom/adguard/android/storage/AutoUpdatePeriod;-><init>(Ljava/lang/String;III)V

    .line 64
    .line 65
    .line 66
    sput-object v0, Lcom/adguard/android/storage/AutoUpdatePeriod;->TwoDays:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 67
    .line 68
    invoke-static {}, Lcom/adguard/android/storage/AutoUpdatePeriod;->$values()[Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sput-object v0, Lcom/adguard/android/storage/AutoUpdatePeriod;->$VALUES:[Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 73
    .line 74
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    sput-object v0, Lcom/adguard/android/storage/AutoUpdatePeriod;->$ENTRIES:Lm7/a;

    .line 79
    .line 80
    new-instance v0, Lcom/adguard/android/storage/AutoUpdatePeriod$Companion;

    .line 81
    .line 82
    const/4 v1, 0x0

    .line 83
    invoke-direct {v0, v1}, Lcom/adguard/android/storage/AutoUpdatePeriod$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 84
    .line 85
    .line 86
    sput-object v0, Lcom/adguard/android/storage/AutoUpdatePeriod;->Companion:Lcom/adguard/android/storage/AutoUpdatePeriod$Companion;

    .line 87
    .line 88
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;III)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/adguard/android/storage/AutoUpdatePeriod;->code:I

    .line 5
    .line 6
    iput p4, p0, Lcom/adguard/android/storage/AutoUpdatePeriod;->hours:I

    .line 7
    .line 8
    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Lcom/adguard/android/storage/AutoUpdatePeriod;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/storage/AutoUpdatePeriod;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/storage/AutoUpdatePeriod;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/storage/AutoUpdatePeriod;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/storage/AutoUpdatePeriod;->$VALUES:[Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/storage/AutoUpdatePeriod;->code:I

    .line 2
    .line 3
    return v0
.end method

.method public final getHours()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/storage/AutoUpdatePeriod;->hours:I

    .line 2
    .line 3
    return v0
.end method
