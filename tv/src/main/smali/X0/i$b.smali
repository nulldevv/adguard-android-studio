.class public final enum LX0/i$b;
.super Ljava/lang/Enum;
.source "SimplifiedConnectionsStatisticsAssistant.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX0/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LX0/i$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000f\u0008\u0082\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "LX0/i$b;",
        "",
        "",
        "",
        "key",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Ljava/lang/String;",
        "getKey",
        "()Ljava/lang/String;",
        "ColumnTimeGroup",
        "ColumnTotalBytesSent",
        "ColumnTotalBytesReceived",
        "ColumnTotalBytesSaved",
        "ColumnTotalBlockedAds",
        "ColumnTotalBlockedThreats",
        "ColumnTotalBlockedTrackers",
        "ColumnTotalRequests",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lu6/a;

.field private static final synthetic $VALUES:[LX0/i$b;

.field public static final enum ColumnTimeGroup:LX0/i$b;

.field public static final enum ColumnTotalBlockedAds:LX0/i$b;

.field public static final enum ColumnTotalBlockedThreats:LX0/i$b;

.field public static final enum ColumnTotalBlockedTrackers:LX0/i$b;

.field public static final enum ColumnTotalBytesReceived:LX0/i$b;

.field public static final enum ColumnTotalBytesSaved:LX0/i$b;

.field public static final enum ColumnTotalBytesSent:LX0/i$b;

.field public static final enum ColumnTotalRequests:LX0/i$b;


# instance fields
.field private final key:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[LX0/i$b;
    .locals 8

    .line 1
    sget-object v0, LX0/i$b;->ColumnTimeGroup:LX0/i$b;

    .line 2
    .line 3
    sget-object v1, LX0/i$b;->ColumnTotalBytesSent:LX0/i$b;

    .line 4
    .line 5
    sget-object v2, LX0/i$b;->ColumnTotalBytesReceived:LX0/i$b;

    .line 6
    .line 7
    sget-object v3, LX0/i$b;->ColumnTotalBytesSaved:LX0/i$b;

    .line 8
    .line 9
    sget-object v4, LX0/i$b;->ColumnTotalBlockedAds:LX0/i$b;

    .line 10
    .line 11
    sget-object v5, LX0/i$b;->ColumnTotalBlockedThreats:LX0/i$b;

    .line 12
    .line 13
    sget-object v6, LX0/i$b;->ColumnTotalBlockedTrackers:LX0/i$b;

    .line 14
    .line 15
    sget-object v7, LX0/i$b;->ColumnTotalRequests:LX0/i$b;

    .line 16
    .line 17
    filled-new-array/range {v0 .. v7}, [LX0/i$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LX0/i$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string/jumbo v2, "time_group"

    .line 5
    .line 6
    .line 7
    const-string v3, "ColumnTimeGroup"

    .line 8
    .line 9
    invoke-direct {v0, v3, v1, v2}, LX0/i$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, LX0/i$b;->ColumnTimeGroup:LX0/i$b;

    .line 13
    .line 14
    new-instance v0, LX0/i$b;

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    const-string/jumbo v2, "total_bytes_sent"

    .line 18
    .line 19
    .line 20
    const-string v3, "ColumnTotalBytesSent"

    .line 21
    .line 22
    invoke-direct {v0, v3, v1, v2}, LX0/i$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sput-object v0, LX0/i$b;->ColumnTotalBytesSent:LX0/i$b;

    .line 26
    .line 27
    new-instance v0, LX0/i$b;

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    const-string/jumbo v2, "total_bytes_received"

    .line 31
    .line 32
    .line 33
    const-string v3, "ColumnTotalBytesReceived"

    .line 34
    .line 35
    invoke-direct {v0, v3, v1, v2}, LX0/i$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 36
    .line 37
    .line 38
    sput-object v0, LX0/i$b;->ColumnTotalBytesReceived:LX0/i$b;

    .line 39
    .line 40
    new-instance v0, LX0/i$b;

    .line 41
    .line 42
    const/4 v1, 0x3

    .line 43
    const-string/jumbo v2, "total_bytes_saved"

    .line 44
    .line 45
    .line 46
    const-string v3, "ColumnTotalBytesSaved"

    .line 47
    .line 48
    invoke-direct {v0, v3, v1, v2}, LX0/i$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    sput-object v0, LX0/i$b;->ColumnTotalBytesSaved:LX0/i$b;

    .line 52
    .line 53
    new-instance v0, LX0/i$b;

    .line 54
    .line 55
    const/4 v1, 0x4

    .line 56
    const-string/jumbo v2, "total_blocked_ads"

    .line 57
    .line 58
    .line 59
    const-string v3, "ColumnTotalBlockedAds"

    .line 60
    .line 61
    invoke-direct {v0, v3, v1, v2}, LX0/i$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 62
    .line 63
    .line 64
    sput-object v0, LX0/i$b;->ColumnTotalBlockedAds:LX0/i$b;

    .line 65
    .line 66
    new-instance v0, LX0/i$b;

    .line 67
    .line 68
    const/4 v1, 0x5

    .line 69
    const-string/jumbo v2, "total_blocked_threats"

    .line 70
    .line 71
    .line 72
    const-string v3, "ColumnTotalBlockedThreats"

    .line 73
    .line 74
    invoke-direct {v0, v3, v1, v2}, LX0/i$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 75
    .line 76
    .line 77
    sput-object v0, LX0/i$b;->ColumnTotalBlockedThreats:LX0/i$b;

    .line 78
    .line 79
    new-instance v0, LX0/i$b;

    .line 80
    .line 81
    const/4 v1, 0x6

    .line 82
    const-string/jumbo v2, "total_blocked_trackers"

    .line 83
    .line 84
    .line 85
    const-string v3, "ColumnTotalBlockedTrackers"

    .line 86
    .line 87
    invoke-direct {v0, v3, v1, v2}, LX0/i$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 88
    .line 89
    .line 90
    sput-object v0, LX0/i$b;->ColumnTotalBlockedTrackers:LX0/i$b;

    .line 91
    .line 92
    new-instance v0, LX0/i$b;

    .line 93
    .line 94
    const/4 v1, 0x7

    .line 95
    const-string/jumbo v2, "total_requests"

    .line 96
    .line 97
    .line 98
    const-string v3, "ColumnTotalRequests"

    .line 99
    .line 100
    invoke-direct {v0, v3, v1, v2}, LX0/i$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 101
    .line 102
    .line 103
    sput-object v0, LX0/i$b;->ColumnTotalRequests:LX0/i$b;

    .line 104
    .line 105
    invoke-static {}, LX0/i$b;->$values()[LX0/i$b;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    sput-object v0, LX0/i$b;->$VALUES:[LX0/i$b;

    .line 110
    .line 111
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    sput-object v0, LX0/i$b;->$ENTRIES:Lu6/a;

    .line 116
    .line 117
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
    iput-object p3, p0, LX0/i$b;->key:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lu6/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lu6/a<",
            "LX0/i$b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LX0/i$b;->$ENTRIES:Lu6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LX0/i$b;
    .locals 1

    .line 1
    const-class v0, LX0/i$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LX0/i$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LX0/i$b;
    .locals 1

    .line 1
    sget-object v0, LX0/i$b;->$VALUES:[LX0/i$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LX0/i$b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LX0/i$b;->key:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
