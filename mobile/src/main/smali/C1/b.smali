.class public final enum LC1/b;
.super Ljava/lang/Enum;
.source "StatisticsTable.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LC1/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0014\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012j\u0002\u0008\u0013j\u0002\u0008\u0014j\u0002\u0008\u0015j\u0002\u0008\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "LC1/b;",
        "",
        "",
        "",
        "key",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Ljava/lang/String;",
        "getKey",
        "()Ljava/lang/String;",
        "TableName",
        "ColumnUid",
        "ColumnPackageName",
        "ColumnNetworkType",
        "ColumnBytesSent",
        "ColumnBytesReceived",
        "ColumnBytesSaved",
        "ColumnBlockedAds",
        "ColumnBlockedThreats",
        "ColumnBlockedTrackers",
        "ColumnTotalRequests",
        "ColumnAverageTime",
        "ColumnServerAddress",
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

.field private static final synthetic $VALUES:[LC1/b;

.field public static final enum ColumnAverageTime:LC1/b;

.field public static final enum ColumnBlockedAds:LC1/b;

.field public static final enum ColumnBlockedThreats:LC1/b;

.field public static final enum ColumnBlockedTrackers:LC1/b;

.field public static final enum ColumnBytesReceived:LC1/b;

.field public static final enum ColumnBytesSaved:LC1/b;

.field public static final enum ColumnBytesSent:LC1/b;

.field public static final enum ColumnNetworkType:LC1/b;

.field public static final enum ColumnPackageName:LC1/b;

.field public static final enum ColumnServerAddress:LC1/b;

.field public static final enum ColumnTotalRequests:LC1/b;

.field public static final enum ColumnUid:LC1/b;

.field public static final enum TableName:LC1/b;


# instance fields
.field private final key:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[LC1/b;
    .locals 13

    .line 1
    sget-object v0, LC1/b;->TableName:LC1/b;

    .line 2
    .line 3
    sget-object v1, LC1/b;->ColumnUid:LC1/b;

    .line 4
    .line 5
    sget-object v2, LC1/b;->ColumnPackageName:LC1/b;

    .line 6
    .line 7
    sget-object v3, LC1/b;->ColumnNetworkType:LC1/b;

    .line 8
    .line 9
    sget-object v4, LC1/b;->ColumnBytesSent:LC1/b;

    .line 10
    .line 11
    sget-object v5, LC1/b;->ColumnBytesReceived:LC1/b;

    .line 12
    .line 13
    sget-object v6, LC1/b;->ColumnBytesSaved:LC1/b;

    .line 14
    .line 15
    sget-object v7, LC1/b;->ColumnBlockedAds:LC1/b;

    .line 16
    .line 17
    sget-object v8, LC1/b;->ColumnBlockedThreats:LC1/b;

    .line 18
    .line 19
    sget-object v9, LC1/b;->ColumnBlockedTrackers:LC1/b;

    .line 20
    .line 21
    sget-object v10, LC1/b;->ColumnTotalRequests:LC1/b;

    .line 22
    .line 23
    sget-object v11, LC1/b;->ColumnAverageTime:LC1/b;

    .line 24
    .line 25
    sget-object v12, LC1/b;->ColumnServerAddress:LC1/b;

    .line 26
    .line 27
    filled-new-array/range {v0 .. v12}, [LC1/b;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LC1/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "statistics"

    .line 5
    .line 6
    const-string v3, "TableName"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LC1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LC1/b;->TableName:LC1/b;

    .line 12
    .line 13
    new-instance v0, LC1/b;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string/jumbo v2, "uid"

    .line 17
    .line 18
    .line 19
    const-string v3, "ColumnUid"

    .line 20
    .line 21
    invoke-direct {v0, v3, v1, v2}, LC1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sput-object v0, LC1/b;->ColumnUid:LC1/b;

    .line 25
    .line 26
    new-instance v0, LC1/b;

    .line 27
    .line 28
    const/4 v1, 0x2

    .line 29
    const-string v2, "package_name"

    .line 30
    .line 31
    const-string v3, "ColumnPackageName"

    .line 32
    .line 33
    invoke-direct {v0, v3, v1, v2}, LC1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sput-object v0, LC1/b;->ColumnPackageName:LC1/b;

    .line 37
    .line 38
    new-instance v0, LC1/b;

    .line 39
    .line 40
    const/4 v1, 0x3

    .line 41
    const-string v2, "network_type"

    .line 42
    .line 43
    const-string v3, "ColumnNetworkType"

    .line 44
    .line 45
    invoke-direct {v0, v3, v1, v2}, LC1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 46
    .line 47
    .line 48
    sput-object v0, LC1/b;->ColumnNetworkType:LC1/b;

    .line 49
    .line 50
    new-instance v0, LC1/b;

    .line 51
    .line 52
    const/4 v1, 0x4

    .line 53
    const-string v2, "bytes_sent"

    .line 54
    .line 55
    const-string v3, "ColumnBytesSent"

    .line 56
    .line 57
    invoke-direct {v0, v3, v1, v2}, LC1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 58
    .line 59
    .line 60
    sput-object v0, LC1/b;->ColumnBytesSent:LC1/b;

    .line 61
    .line 62
    new-instance v0, LC1/b;

    .line 63
    .line 64
    const/4 v1, 0x5

    .line 65
    const-string v2, "bytes_received"

    .line 66
    .line 67
    const-string v3, "ColumnBytesReceived"

    .line 68
    .line 69
    invoke-direct {v0, v3, v1, v2}, LC1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 70
    .line 71
    .line 72
    sput-object v0, LC1/b;->ColumnBytesReceived:LC1/b;

    .line 73
    .line 74
    new-instance v0, LC1/b;

    .line 75
    .line 76
    const/4 v1, 0x6

    .line 77
    const-string v2, "bytes_saved"

    .line 78
    .line 79
    const-string v3, "ColumnBytesSaved"

    .line 80
    .line 81
    invoke-direct {v0, v3, v1, v2}, LC1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 82
    .line 83
    .line 84
    sput-object v0, LC1/b;->ColumnBytesSaved:LC1/b;

    .line 85
    .line 86
    new-instance v0, LC1/b;

    .line 87
    .line 88
    const/4 v1, 0x7

    .line 89
    const-string v2, "blocked_ads"

    .line 90
    .line 91
    const-string v3, "ColumnBlockedAds"

    .line 92
    .line 93
    invoke-direct {v0, v3, v1, v2}, LC1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 94
    .line 95
    .line 96
    sput-object v0, LC1/b;->ColumnBlockedAds:LC1/b;

    .line 97
    .line 98
    new-instance v0, LC1/b;

    .line 99
    .line 100
    const/16 v1, 0x8

    .line 101
    .line 102
    const-string v2, "blocked_threats"

    .line 103
    .line 104
    const-string v3, "ColumnBlockedThreats"

    .line 105
    .line 106
    invoke-direct {v0, v3, v1, v2}, LC1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 107
    .line 108
    .line 109
    sput-object v0, LC1/b;->ColumnBlockedThreats:LC1/b;

    .line 110
    .line 111
    new-instance v0, LC1/b;

    .line 112
    .line 113
    const/16 v1, 0x9

    .line 114
    .line 115
    const-string v2, "blocked_trackers"

    .line 116
    .line 117
    const-string v3, "ColumnBlockedTrackers"

    .line 118
    .line 119
    invoke-direct {v0, v3, v1, v2}, LC1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 120
    .line 121
    .line 122
    sput-object v0, LC1/b;->ColumnBlockedTrackers:LC1/b;

    .line 123
    .line 124
    new-instance v0, LC1/b;

    .line 125
    .line 126
    const/16 v1, 0xa

    .line 127
    .line 128
    const-string/jumbo v2, "total_requests"

    .line 129
    .line 130
    .line 131
    const-string v3, "ColumnTotalRequests"

    .line 132
    .line 133
    invoke-direct {v0, v3, v1, v2}, LC1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 134
    .line 135
    .line 136
    sput-object v0, LC1/b;->ColumnTotalRequests:LC1/b;

    .line 137
    .line 138
    new-instance v0, LC1/b;

    .line 139
    .line 140
    const/16 v1, 0xb

    .line 141
    .line 142
    const-string v2, "average_time"

    .line 143
    .line 144
    const-string v3, "ColumnAverageTime"

    .line 145
    .line 146
    invoke-direct {v0, v3, v1, v2}, LC1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 147
    .line 148
    .line 149
    sput-object v0, LC1/b;->ColumnAverageTime:LC1/b;

    .line 150
    .line 151
    new-instance v0, LC1/b;

    .line 152
    .line 153
    const/16 v1, 0xc

    .line 154
    .line 155
    const-string v2, "server_address"

    .line 156
    .line 157
    const-string v3, "ColumnServerAddress"

    .line 158
    .line 159
    invoke-direct {v0, v3, v1, v2}, LC1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 160
    .line 161
    .line 162
    sput-object v0, LC1/b;->ColumnServerAddress:LC1/b;

    .line 163
    .line 164
    invoke-static {}, LC1/b;->$values()[LC1/b;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    sput-object v0, LC1/b;->$VALUES:[LC1/b;

    .line 169
    .line 170
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    sput-object v0, LC1/b;->$ENTRIES:Lm7/a;

    .line 175
    .line 176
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
    iput-object p3, p0, LC1/b;->key:Ljava/lang/String;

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
            "LC1/b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LC1/b;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LC1/b;
    .locals 1

    .line 1
    const-class v0, LC1/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LC1/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LC1/b;
    .locals 1

    .line 1
    sget-object v0, LC1/b;->$VALUES:[LC1/b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LC1/b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LC1/b;->key:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
