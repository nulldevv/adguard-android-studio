.class public final LC1/c;
.super Lh4/d;
.source "StatisticsTableInfo.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "LC1/c;",
        "Lh4/d;",
        "<init>",
        "()V",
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
.field public static final c:LC1/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LC1/c;

    .line 2
    .line 3
    invoke-direct {v0}, LC1/c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LC1/c;->c:LC1/c;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 15

    .line 1
    sget-object v0, LC1/b;->TableName:LC1/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LC1/b;->getKey()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Li4/b;

    .line 8
    .line 9
    sget-object v2, LC1/b;->ColumnUid:LC1/b;

    .line 10
    .line 11
    invoke-virtual {v2}, LC1/b;->getKey()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    sget-object v3, Li4/c$b;->a:Li4/c$b;

    .line 16
    .line 17
    const/4 v4, 0x3

    .line 18
    new-array v4, v4, [Li4/a;

    .line 19
    .line 20
    sget-object v5, Li4/a$d;->a:Li4/a$d;

    .line 21
    .line 22
    const/4 v6, 0x0

    .line 23
    aput-object v5, v4, v6

    .line 24
    .line 25
    sget-object v5, Li4/a$a;->a:Li4/a$a;

    .line 26
    .line 27
    const/4 v6, 0x1

    .line 28
    aput-object v5, v4, v6

    .line 29
    .line 30
    sget-object v5, Li4/a$c;->a:Li4/a$c;

    .line 31
    .line 32
    const/4 v6, 0x2

    .line 33
    aput-object v5, v4, v6

    .line 34
    .line 35
    invoke-static {v4}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-direct {v1, v2, v3, v4}, Li4/b;-><init>(Ljava/lang/String;Li4/c;Ljava/util/List;)V

    .line 40
    .line 41
    .line 42
    new-instance v2, Li4/b;

    .line 43
    .line 44
    sget-object v4, LC1/b;->ColumnNetworkType:LC1/b;

    .line 45
    .line 46
    invoke-virtual {v4}, LC1/b;->getKey()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    sget-object v5, Li4/c$a;->a:Li4/c$a;

    .line 51
    .line 52
    invoke-direct {v2, v4, v5}, Li4/b;-><init>(Ljava/lang/String;Li4/c;)V

    .line 53
    .line 54
    .line 55
    new-instance v4, Li4/b;

    .line 56
    .line 57
    sget-object v5, LC1/b;->ColumnPackageName:LC1/b;

    .line 58
    .line 59
    invoke-virtual {v5}, LC1/b;->getKey()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    sget-object v6, Li4/c$c;->a:Li4/c$c;

    .line 64
    .line 65
    invoke-direct {v4, v5, v6}, Li4/b;-><init>(Ljava/lang/String;Li4/c;)V

    .line 66
    .line 67
    .line 68
    new-instance v5, Li4/b;

    .line 69
    .line 70
    sget-object v7, LC1/b;->ColumnServerAddress:LC1/b;

    .line 71
    .line 72
    invoke-virtual {v7}, LC1/b;->getKey()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    invoke-direct {v5, v7, v6}, Li4/b;-><init>(Ljava/lang/String;Li4/c;)V

    .line 77
    .line 78
    .line 79
    new-instance v6, Li4/b;

    .line 80
    .line 81
    sget-object v7, LC1/b;->ColumnAverageTime:LC1/b;

    .line 82
    .line 83
    invoke-virtual {v7}, LC1/b;->getKey()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    invoke-direct {v6, v7, v3}, Li4/b;-><init>(Ljava/lang/String;Li4/c;)V

    .line 88
    .line 89
    .line 90
    new-instance v7, Li4/b;

    .line 91
    .line 92
    sget-object v8, LC1/b;->ColumnBytesSent:LC1/b;

    .line 93
    .line 94
    invoke-virtual {v8}, LC1/b;->getKey()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    invoke-direct {v7, v8, v3}, Li4/b;-><init>(Ljava/lang/String;Li4/c;)V

    .line 99
    .line 100
    .line 101
    new-instance v8, Li4/b;

    .line 102
    .line 103
    sget-object v9, LC1/b;->ColumnBytesReceived:LC1/b;

    .line 104
    .line 105
    invoke-virtual {v9}, LC1/b;->getKey()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v9

    .line 109
    invoke-direct {v8, v9, v3}, Li4/b;-><init>(Ljava/lang/String;Li4/c;)V

    .line 110
    .line 111
    .line 112
    new-instance v9, Li4/b;

    .line 113
    .line 114
    sget-object v10, LC1/b;->ColumnBytesSaved:LC1/b;

    .line 115
    .line 116
    invoke-virtual {v10}, LC1/b;->getKey()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v10

    .line 120
    invoke-direct {v9, v10, v3}, Li4/b;-><init>(Ljava/lang/String;Li4/c;)V

    .line 121
    .line 122
    .line 123
    new-instance v10, Li4/b;

    .line 124
    .line 125
    sget-object v11, LC1/b;->ColumnBlockedAds:LC1/b;

    .line 126
    .line 127
    invoke-virtual {v11}, LC1/b;->getKey()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v11

    .line 131
    invoke-direct {v10, v11, v3}, Li4/b;-><init>(Ljava/lang/String;Li4/c;)V

    .line 132
    .line 133
    .line 134
    new-instance v11, Li4/b;

    .line 135
    .line 136
    sget-object v12, LC1/b;->ColumnBlockedThreats:LC1/b;

    .line 137
    .line 138
    invoke-virtual {v12}, LC1/b;->getKey()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v12

    .line 142
    invoke-direct {v11, v12, v3}, Li4/b;-><init>(Ljava/lang/String;Li4/c;)V

    .line 143
    .line 144
    .line 145
    new-instance v12, Li4/b;

    .line 146
    .line 147
    sget-object v13, LC1/b;->ColumnBlockedTrackers:LC1/b;

    .line 148
    .line 149
    invoke-virtual {v13}, LC1/b;->getKey()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v13

    .line 153
    invoke-direct {v12, v13, v3}, Li4/b;-><init>(Ljava/lang/String;Li4/c;)V

    .line 154
    .line 155
    .line 156
    new-instance v13, Li4/b;

    .line 157
    .line 158
    sget-object v14, LC1/b;->ColumnTotalRequests:LC1/b;

    .line 159
    .line 160
    invoke-virtual {v14}, LC1/b;->getKey()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v14

    .line 164
    invoke-direct {v13, v14, v3}, Li4/b;-><init>(Ljava/lang/String;Li4/c;)V

    .line 165
    .line 166
    .line 167
    move-object v3, v4

    .line 168
    move-object v4, v5

    .line 169
    move-object v5, v6

    .line 170
    move-object v6, v7

    .line 171
    move-object v7, v8

    .line 172
    move-object v8, v9

    .line 173
    move-object v9, v10

    .line 174
    move-object v10, v11

    .line 175
    move-object v11, v12

    .line 176
    move-object v12, v13

    .line 177
    filled-new-array/range {v1 .. v12}, [Li4/b;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-direct {p0, v0, v1}, Lh4/d;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 186
    .line 187
    .line 188
    return-void
.end method
