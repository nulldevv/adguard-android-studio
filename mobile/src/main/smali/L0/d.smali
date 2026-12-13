.class public final enum LL0/d;
.super Ljava/lang/Enum;
.source "MobileLicenseType.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL0/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LL0/d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\u0008\u0010\u0008\u0086\u0081\u0002\u0018\u0000 \t2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "LL0/d;",
        "",
        "",
        "wire",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Ljava/lang/String;",
        "getWire",
        "()Ljava/lang/String;",
        "Companion",
        "a",
        "Standard",
        "Premium",
        "Mobile",
        "Beta",
        "Bonus",
        "Personal",
        "Family",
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

.field private static final synthetic $VALUES:[LL0/d;

.field public static final enum Beta:LL0/d;

.field public static final enum Bonus:LL0/d;

.field public static final Companion:LL0/d$a;

.field public static final enum Family:LL0/d;

.field public static final enum Mobile:LL0/d;

.field public static final enum Personal:LL0/d;

.field public static final enum Premium:LL0/d;

.field public static final enum Standard:LL0/d;


# instance fields
.field private final wire:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[LL0/d;
    .locals 7

    .line 1
    sget-object v0, LL0/d;->Standard:LL0/d;

    .line 2
    .line 3
    sget-object v1, LL0/d;->Premium:LL0/d;

    .line 4
    .line 5
    sget-object v2, LL0/d;->Mobile:LL0/d;

    .line 6
    .line 7
    sget-object v3, LL0/d;->Beta:LL0/d;

    .line 8
    .line 9
    sget-object v4, LL0/d;->Bonus:LL0/d;

    .line 10
    .line 11
    sget-object v5, LL0/d;->Personal:LL0/d;

    .line 12
    .line 13
    sget-object v6, LL0/d;->Family:LL0/d;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [LL0/d;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LL0/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "STANDARD"

    .line 5
    .line 6
    const-string v3, "Standard"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LL0/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LL0/d;->Standard:LL0/d;

    .line 12
    .line 13
    new-instance v0, LL0/d;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "PREMIUM"

    .line 17
    .line 18
    const-string v3, "Premium"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, LL0/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LL0/d;->Premium:LL0/d;

    .line 24
    .line 25
    new-instance v0, LL0/d;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "MOBILE"

    .line 29
    .line 30
    const-string v3, "Mobile"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, LL0/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, LL0/d;->Mobile:LL0/d;

    .line 36
    .line 37
    new-instance v0, LL0/d;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "BETA"

    .line 41
    .line 42
    const-string v3, "Beta"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, LL0/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, LL0/d;->Beta:LL0/d;

    .line 48
    .line 49
    new-instance v0, LL0/d;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "BONUS"

    .line 53
    .line 54
    const-string v3, "Bonus"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, LL0/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LL0/d;->Bonus:LL0/d;

    .line 60
    .line 61
    new-instance v0, LL0/d;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const-string v2, "PERSONAL"

    .line 65
    .line 66
    const-string v3, "Personal"

    .line 67
    .line 68
    invoke-direct {v0, v3, v1, v2}, LL0/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, LL0/d;->Personal:LL0/d;

    .line 72
    .line 73
    new-instance v0, LL0/d;

    .line 74
    .line 75
    const/4 v1, 0x6

    .line 76
    const-string v2, "FAMILY"

    .line 77
    .line 78
    const-string v3, "Family"

    .line 79
    .line 80
    invoke-direct {v0, v3, v1, v2}, LL0/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, LL0/d;->Family:LL0/d;

    .line 84
    .line 85
    invoke-static {}, LL0/d;->$values()[LL0/d;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sput-object v0, LL0/d;->$VALUES:[LL0/d;

    .line 90
    .line 91
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sput-object v0, LL0/d;->$ENTRIES:Lm7/a;

    .line 96
    .line 97
    new-instance v0, LL0/d$a;

    .line 98
    .line 99
    const/4 v1, 0x0

    .line 100
    invoke-direct {v0, v1}, LL0/d$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 101
    .line 102
    .line 103
    sput-object v0, LL0/d;->Companion:LL0/d$a;

    .line 104
    .line 105
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LL0/d;->wire:Ljava/lang/String;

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
            "LL0/d;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LL0/d;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LL0/d;
    .locals 1

    .line 1
    const-class v0, LL0/d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LL0/d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LL0/d;
    .locals 1

    .line 1
    sget-object v0, LL0/d;->$VALUES:[LL0/d;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LL0/d;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getWire()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LL0/d;->wire:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
