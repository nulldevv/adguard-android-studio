.class public final enum Lr1/b;
.super Ljava/lang/Enum;
.source "StatisticsTable.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lr1/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0014\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012j\u0002\u0008\u0013j\u0002\u0008\u0014j\u0002\u0008\u0015j\u0002\u0008\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Lr1/b;",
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

.field private static final synthetic $VALUES:[Lr1/b;

.field public static final enum ColumnAverageTime:Lr1/b;

.field public static final enum ColumnBlockedAds:Lr1/b;

.field public static final enum ColumnBlockedThreats:Lr1/b;

.field public static final enum ColumnBlockedTrackers:Lr1/b;

.field public static final enum ColumnBytesReceived:Lr1/b;

.field public static final enum ColumnBytesSaved:Lr1/b;

.field public static final enum ColumnBytesSent:Lr1/b;

.field public static final enum ColumnNetworkType:Lr1/b;

.field public static final enum ColumnPackageName:Lr1/b;

.field public static final enum ColumnServerAddress:Lr1/b;

.field public static final enum ColumnTotalRequests:Lr1/b;

.field public static final enum ColumnUid:Lr1/b;

.field public static final enum TableName:Lr1/b;


# instance fields
.field private final key:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[Lr1/b;
    .locals 13

    .line 1
    sget-object v0, Lr1/b;->TableName:Lr1/b;

    .line 2
    .line 3
    sget-object v1, Lr1/b;->ColumnUid:Lr1/b;

    .line 4
    .line 5
    sget-object v2, Lr1/b;->ColumnPackageName:Lr1/b;

    .line 6
    .line 7
    sget-object v3, Lr1/b;->ColumnNetworkType:Lr1/b;

    .line 8
    .line 9
    sget-object v4, Lr1/b;->ColumnBytesSent:Lr1/b;

    .line 10
    .line 11
    sget-object v5, Lr1/b;->ColumnBytesReceived:Lr1/b;

    .line 12
    .line 13
    sget-object v6, Lr1/b;->ColumnBytesSaved:Lr1/b;

    .line 14
    .line 15
    sget-object v7, Lr1/b;->ColumnBlockedAds:Lr1/b;

    .line 16
    .line 17
    sget-object v8, Lr1/b;->ColumnBlockedThreats:Lr1/b;

    .line 18
    .line 19
    sget-object v9, Lr1/b;->ColumnBlockedTrackers:Lr1/b;

    .line 20
    .line 21
    sget-object v10, Lr1/b;->ColumnTotalRequests:Lr1/b;

    .line 22
    .line 23
    sget-object v11, Lr1/b;->ColumnAverageTime:Lr1/b;

    .line 24
    .line 25
    sget-object v12, Lr1/b;->ColumnServerAddress:Lr1/b;

    .line 26
    .line 27
    filled-new-array/range {v0 .. v12}, [Lr1/b;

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
    new-instance v0, Lr1/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string/jumbo v2, "statistics"

    .line 5
    .line 6
    .line 7
    const-string v3, "TableName"

    .line 8
    .line 9
    invoke-direct {v0, v3, v1, v2}, Lr1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lr1/b;->TableName:Lr1/b;

    .line 13
    .line 14
    new-instance v0, Lr1/b;

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    const-string/jumbo v2, "uid"

    .line 18
    .line 19
    .line 20
    const-string v3, "ColumnUid"

    .line 21
    .line 22
    invoke-direct {v0, v3, v1, v2}, Lr1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lr1/b;->ColumnUid:Lr1/b;

    .line 26
    .line 27
    new-instance v0, Lr1/b;

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    const-string v2, "package_name"

    .line 31
    .line 32
    const-string v3, "ColumnPackageName"

    .line 33
    .line 34
    invoke-direct {v0, v3, v1, v2}, Lr1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 35
    .line 36
    .line 37
    sput-object v0, Lr1/b;->ColumnPackageName:Lr1/b;

    .line 38
    .line 39
    new-instance v0, Lr1/b;

    .line 40
    .line 41
    const/4 v1, 0x3

    .line 42
    const-string v2, "network_type"

    .line 43
    .line 44
    const-string v3, "ColumnNetworkType"

    .line 45
    .line 46
    invoke-direct {v0, v3, v1, v2}, Lr1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lr1/b;->ColumnNetworkType:Lr1/b;

    .line 50
    .line 51
    new-instance v0, Lr1/b;

    .line 52
    .line 53
    const/4 v1, 0x4

    .line 54
    const-string v2, "bytes_sent"

    .line 55
    .line 56
    const-string v3, "ColumnBytesSent"

    .line 57
    .line 58
    invoke-direct {v0, v3, v1, v2}, Lr1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sput-object v0, Lr1/b;->ColumnBytesSent:Lr1/b;

    .line 62
    .line 63
    new-instance v0, Lr1/b;

    .line 64
    .line 65
    const/4 v1, 0x5

    .line 66
    const-string v2, "bytes_received"

    .line 67
    .line 68
    const-string v3, "ColumnBytesReceived"

    .line 69
    .line 70
    invoke-direct {v0, v3, v1, v2}, Lr1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 71
    .line 72
    .line 73
    sput-object v0, Lr1/b;->ColumnBytesReceived:Lr1/b;

    .line 74
    .line 75
    new-instance v0, Lr1/b;

    .line 76
    .line 77
    const/4 v1, 0x6

    .line 78
    const-string v2, "bytes_saved"

    .line 79
    .line 80
    const-string v3, "ColumnBytesSaved"

    .line 81
    .line 82
    invoke-direct {v0, v3, v1, v2}, Lr1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 83
    .line 84
    .line 85
    sput-object v0, Lr1/b;->ColumnBytesSaved:Lr1/b;

    .line 86
    .line 87
    new-instance v0, Lr1/b;

    .line 88
    .line 89
    const/4 v1, 0x7

    .line 90
    const-string v2, "blocked_ads"

    .line 91
    .line 92
    const-string v3, "ColumnBlockedAds"

    .line 93
    .line 94
    invoke-direct {v0, v3, v1, v2}, Lr1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 95
    .line 96
    .line 97
    sput-object v0, Lr1/b;->ColumnBlockedAds:Lr1/b;

    .line 98
    .line 99
    new-instance v0, Lr1/b;

    .line 100
    .line 101
    const/16 v1, 0x8

    .line 102
    .line 103
    const-string v2, "blocked_threats"

    .line 104
    .line 105
    const-string v3, "ColumnBlockedThreats"

    .line 106
    .line 107
    invoke-direct {v0, v3, v1, v2}, Lr1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 108
    .line 109
    .line 110
    sput-object v0, Lr1/b;->ColumnBlockedThreats:Lr1/b;

    .line 111
    .line 112
    new-instance v0, Lr1/b;

    .line 113
    .line 114
    const/16 v1, 0x9

    .line 115
    .line 116
    const-string v2, "blocked_trackers"

    .line 117
    .line 118
    const-string v3, "ColumnBlockedTrackers"

    .line 119
    .line 120
    invoke-direct {v0, v3, v1, v2}, Lr1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 121
    .line 122
    .line 123
    sput-object v0, Lr1/b;->ColumnBlockedTrackers:Lr1/b;

    .line 124
    .line 125
    new-instance v0, Lr1/b;

    .line 126
    .line 127
    const/16 v1, 0xa

    .line 128
    .line 129
    const-string/jumbo v2, "total_requests"

    .line 130
    .line 131
    .line 132
    const-string v3, "ColumnTotalRequests"

    .line 133
    .line 134
    invoke-direct {v0, v3, v1, v2}, Lr1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 135
    .line 136
    .line 137
    sput-object v0, Lr1/b;->ColumnTotalRequests:Lr1/b;

    .line 138
    .line 139
    new-instance v0, Lr1/b;

    .line 140
    .line 141
    const/16 v1, 0xb

    .line 142
    .line 143
    const-string v2, "average_time"

    .line 144
    .line 145
    const-string v3, "ColumnAverageTime"

    .line 146
    .line 147
    invoke-direct {v0, v3, v1, v2}, Lr1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 148
    .line 149
    .line 150
    sput-object v0, Lr1/b;->ColumnAverageTime:Lr1/b;

    .line 151
    .line 152
    new-instance v0, Lr1/b;

    .line 153
    .line 154
    const/16 v1, 0xc

    .line 155
    .line 156
    const-string v2, "server_address"

    .line 157
    .line 158
    const-string v3, "ColumnServerAddress"

    .line 159
    .line 160
    invoke-direct {v0, v3, v1, v2}, Lr1/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 161
    .line 162
    .line 163
    sput-object v0, Lr1/b;->ColumnServerAddress:Lr1/b;

    .line 164
    .line 165
    invoke-static {}, Lr1/b;->$values()[Lr1/b;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    sput-object v0, Lr1/b;->$VALUES:[Lr1/b;

    .line 170
    .line 171
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    sput-object v0, Lr1/b;->$ENTRIES:Lu6/a;

    .line 176
    .line 177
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
    iput-object p3, p0, Lr1/b;->key:Ljava/lang/String;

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
            "Lr1/b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lr1/b;->$ENTRIES:Lu6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lr1/b;
    .locals 1

    .line 1
    const-class v0, Lr1/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lr1/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lr1/b;
    .locals 1

    .line 1
    sget-object v0, Lr1/b;->$VALUES:[Lr1/b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lr1/b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lr1/b;->key:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
