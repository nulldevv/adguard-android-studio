.class public final enum LI2/W$c;
.super Ljava/lang/Enum;
.source "QuickActionsViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/W;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LI2/W$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\u0008\u0011\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "LI2/W$c;",
        "",
        "",
        "hasAccess",
        "<init>",
        "(Ljava/lang/String;IZ)V",
        "Z",
        "getHasAccess",
        "()Z",
        "HasNoAccessToWiFiDueToGlobalRule",
        "HasNoAccessToCellularDueToGlobalRule",
        "HasAccessToWiFiDueToGlobalRule",
        "HasAccessToCellularDueToGlobalRule",
        "HasNoAccessToWiFiDueToCustomRule",
        "HasNoAccessToCellularDueToCustomRule",
        "HasAccessToWiFiDueToCustomRule",
        "HasAccessToCellularDueToCustomRule",
        "HasAccessToCellularDueToTemporarilyUnblock",
        "HasAccessToWiFiDueToTemporarilyUnblock",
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

.field private static final synthetic $VALUES:[LI2/W$c;

.field public static final enum HasAccessToCellularDueToCustomRule:LI2/W$c;

.field public static final enum HasAccessToCellularDueToGlobalRule:LI2/W$c;

.field public static final enum HasAccessToCellularDueToTemporarilyUnblock:LI2/W$c;

.field public static final enum HasAccessToWiFiDueToCustomRule:LI2/W$c;

.field public static final enum HasAccessToWiFiDueToGlobalRule:LI2/W$c;

.field public static final enum HasAccessToWiFiDueToTemporarilyUnblock:LI2/W$c;

.field public static final enum HasNoAccessToCellularDueToCustomRule:LI2/W$c;

.field public static final enum HasNoAccessToCellularDueToGlobalRule:LI2/W$c;

.field public static final enum HasNoAccessToWiFiDueToCustomRule:LI2/W$c;

.field public static final enum HasNoAccessToWiFiDueToGlobalRule:LI2/W$c;


# instance fields
.field private final hasAccess:Z


# direct methods
.method private static final synthetic $values()[LI2/W$c;
    .locals 10

    .line 1
    sget-object v0, LI2/W$c;->HasNoAccessToWiFiDueToGlobalRule:LI2/W$c;

    .line 2
    .line 3
    sget-object v1, LI2/W$c;->HasNoAccessToCellularDueToGlobalRule:LI2/W$c;

    .line 4
    .line 5
    sget-object v2, LI2/W$c;->HasAccessToWiFiDueToGlobalRule:LI2/W$c;

    .line 6
    .line 7
    sget-object v3, LI2/W$c;->HasAccessToCellularDueToGlobalRule:LI2/W$c;

    .line 8
    .line 9
    sget-object v4, LI2/W$c;->HasNoAccessToWiFiDueToCustomRule:LI2/W$c;

    .line 10
    .line 11
    sget-object v5, LI2/W$c;->HasNoAccessToCellularDueToCustomRule:LI2/W$c;

    .line 12
    .line 13
    sget-object v6, LI2/W$c;->HasAccessToWiFiDueToCustomRule:LI2/W$c;

    .line 14
    .line 15
    sget-object v7, LI2/W$c;->HasAccessToCellularDueToCustomRule:LI2/W$c;

    .line 16
    .line 17
    sget-object v8, LI2/W$c;->HasAccessToCellularDueToTemporarilyUnblock:LI2/W$c;

    .line 18
    .line 19
    sget-object v9, LI2/W$c;->HasAccessToWiFiDueToTemporarilyUnblock:LI2/W$c;

    .line 20
    .line 21
    filled-new-array/range {v0 .. v9}, [LI2/W$c;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, LI2/W$c;

    .line 2
    .line 3
    const-string v1, "HasNoAccessToWiFiDueToGlobalRule"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, LI2/W$c;-><init>(Ljava/lang/String;IZ)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LI2/W$c;->HasNoAccessToWiFiDueToGlobalRule:LI2/W$c;

    .line 10
    .line 11
    new-instance v0, LI2/W$c;

    .line 12
    .line 13
    const-string v1, "HasNoAccessToCellularDueToGlobalRule"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v0, v1, v3, v2}, LI2/W$c;-><init>(Ljava/lang/String;IZ)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LI2/W$c;->HasNoAccessToCellularDueToGlobalRule:LI2/W$c;

    .line 20
    .line 21
    new-instance v0, LI2/W$c;

    .line 22
    .line 23
    const-string v1, "HasAccessToWiFiDueToGlobalRule"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v0, v1, v4, v3}, LI2/W$c;-><init>(Ljava/lang/String;IZ)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LI2/W$c;->HasAccessToWiFiDueToGlobalRule:LI2/W$c;

    .line 30
    .line 31
    new-instance v0, LI2/W$c;

    .line 32
    .line 33
    const-string v1, "HasAccessToCellularDueToGlobalRule"

    .line 34
    .line 35
    const/4 v4, 0x3

    .line 36
    invoke-direct {v0, v1, v4, v3}, LI2/W$c;-><init>(Ljava/lang/String;IZ)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LI2/W$c;->HasAccessToCellularDueToGlobalRule:LI2/W$c;

    .line 40
    .line 41
    new-instance v0, LI2/W$c;

    .line 42
    .line 43
    const-string v1, "HasNoAccessToWiFiDueToCustomRule"

    .line 44
    .line 45
    const/4 v4, 0x4

    .line 46
    invoke-direct {v0, v1, v4, v2}, LI2/W$c;-><init>(Ljava/lang/String;IZ)V

    .line 47
    .line 48
    .line 49
    sput-object v0, LI2/W$c;->HasNoAccessToWiFiDueToCustomRule:LI2/W$c;

    .line 50
    .line 51
    new-instance v0, LI2/W$c;

    .line 52
    .line 53
    const-string v1, "HasNoAccessToCellularDueToCustomRule"

    .line 54
    .line 55
    const/4 v4, 0x5

    .line 56
    invoke-direct {v0, v1, v4, v2}, LI2/W$c;-><init>(Ljava/lang/String;IZ)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LI2/W$c;->HasNoAccessToCellularDueToCustomRule:LI2/W$c;

    .line 60
    .line 61
    new-instance v0, LI2/W$c;

    .line 62
    .line 63
    const-string v1, "HasAccessToWiFiDueToCustomRule"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2, v3}, LI2/W$c;-><init>(Ljava/lang/String;IZ)V

    .line 67
    .line 68
    .line 69
    sput-object v0, LI2/W$c;->HasAccessToWiFiDueToCustomRule:LI2/W$c;

    .line 70
    .line 71
    new-instance v0, LI2/W$c;

    .line 72
    .line 73
    const-string v1, "HasAccessToCellularDueToCustomRule"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2, v3}, LI2/W$c;-><init>(Ljava/lang/String;IZ)V

    .line 77
    .line 78
    .line 79
    sput-object v0, LI2/W$c;->HasAccessToCellularDueToCustomRule:LI2/W$c;

    .line 80
    .line 81
    new-instance v0, LI2/W$c;

    .line 82
    .line 83
    const-string v1, "HasAccessToCellularDueToTemporarilyUnblock"

    .line 84
    .line 85
    const/16 v2, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v2, v3}, LI2/W$c;-><init>(Ljava/lang/String;IZ)V

    .line 88
    .line 89
    .line 90
    sput-object v0, LI2/W$c;->HasAccessToCellularDueToTemporarilyUnblock:LI2/W$c;

    .line 91
    .line 92
    new-instance v0, LI2/W$c;

    .line 93
    .line 94
    const-string v1, "HasAccessToWiFiDueToTemporarilyUnblock"

    .line 95
    .line 96
    const/16 v2, 0x9

    .line 97
    .line 98
    invoke-direct {v0, v1, v2, v3}, LI2/W$c;-><init>(Ljava/lang/String;IZ)V

    .line 99
    .line 100
    .line 101
    sput-object v0, LI2/W$c;->HasAccessToWiFiDueToTemporarilyUnblock:LI2/W$c;

    .line 102
    .line 103
    invoke-static {}, LI2/W$c;->$values()[LI2/W$c;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    sput-object v0, LI2/W$c;->$VALUES:[LI2/W$c;

    .line 108
    .line 109
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    sput-object v0, LI2/W$c;->$ENTRIES:Lm7/a;

    .line 114
    .line 115
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, LI2/W$c;->hasAccess:Z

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
            "LI2/W$c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LI2/W$c;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LI2/W$c;
    .locals 1

    .line 1
    const-class v0, LI2/W$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LI2/W$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LI2/W$c;
    .locals 1

    .line 1
    sget-object v0, LI2/W$c;->$VALUES:[LI2/W$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LI2/W$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getHasAccess()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LI2/W$c;->hasAccess:Z

    .line 2
    .line 3
    return v0
.end method
