.class public final enum LL0/c;
.super Ljava/lang/Enum;
.source "LicenseKeyStatus.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL0/c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LL0/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\u0008\u000e\u0008\u0086\u0081\u0002\u0018\u0000 \t2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "LL0/c;",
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
        "NotExists",
        "Expired",
        "MaxComputersExceed",
        "Blocked",
        "Valid",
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

.field private static final synthetic $VALUES:[LL0/c;

.field public static final enum Blocked:LL0/c;

.field public static final Companion:LL0/c$a;

.field public static final enum Expired:LL0/c;

.field public static final enum MaxComputersExceed:LL0/c;

.field public static final enum NotExists:LL0/c;

.field public static final enum Valid:LL0/c;


# instance fields
.field private final wire:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[LL0/c;
    .locals 5

    .line 1
    sget-object v0, LL0/c;->NotExists:LL0/c;

    .line 2
    .line 3
    sget-object v1, LL0/c;->Expired:LL0/c;

    .line 4
    .line 5
    sget-object v2, LL0/c;->MaxComputersExceed:LL0/c;

    .line 6
    .line 7
    sget-object v3, LL0/c;->Blocked:LL0/c;

    .line 8
    .line 9
    sget-object v4, LL0/c;->Valid:LL0/c;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [LL0/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LL0/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "NOT_EXISTS"

    .line 5
    .line 6
    const-string v3, "NotExists"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LL0/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LL0/c;->NotExists:LL0/c;

    .line 12
    .line 13
    new-instance v0, LL0/c;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "EXPIRED"

    .line 17
    .line 18
    const-string v3, "Expired"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, LL0/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LL0/c;->Expired:LL0/c;

    .line 24
    .line 25
    new-instance v0, LL0/c;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "MAX_COMPUTERS_EXCEED"

    .line 29
    .line 30
    const-string v3, "MaxComputersExceed"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, LL0/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, LL0/c;->MaxComputersExceed:LL0/c;

    .line 36
    .line 37
    new-instance v0, LL0/c;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "BLOCKED"

    .line 41
    .line 42
    const-string v3, "Blocked"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, LL0/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, LL0/c;->Blocked:LL0/c;

    .line 48
    .line 49
    new-instance v0, LL0/c;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "VALID"

    .line 53
    .line 54
    const-string v3, "Valid"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, LL0/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LL0/c;->Valid:LL0/c;

    .line 60
    .line 61
    invoke-static {}, LL0/c;->$values()[LL0/c;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, LL0/c;->$VALUES:[LL0/c;

    .line 66
    .line 67
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, LL0/c;->$ENTRIES:Lm7/a;

    .line 72
    .line 73
    new-instance v0, LL0/c$a;

    .line 74
    .line 75
    const/4 v1, 0x0

    .line 76
    invoke-direct {v0, v1}, LL0/c$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 77
    .line 78
    .line 79
    sput-object v0, LL0/c;->Companion:LL0/c$a;

    .line 80
    .line 81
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
    iput-object p3, p0, LL0/c;->wire:Ljava/lang/String;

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
            "LL0/c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LL0/c;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LL0/c;
    .locals 1

    .line 1
    const-class v0, LL0/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LL0/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LL0/c;
    .locals 1

    .line 1
    sget-object v0, LL0/c;->$VALUES:[LL0/c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LL0/c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getWire()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LL0/c;->wire:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
