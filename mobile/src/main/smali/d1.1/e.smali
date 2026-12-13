.class public final Ld1/e;
.super Ljava/lang/Object;
.source "CompanyStatisticsAssistant.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld1/e$a;,
        Ld1/e$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u0000 \u00142\u00020\u0001:\u0002\u0016\u0018B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012$\u0010\t\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006\u0012\u0004\u0012\u00020\u00080\u0004\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u00052\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R2\u0010\t\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006\u0012\u0004\u0012\u00020\u00080\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "Ld1/e;",
        "",
        "Lc1/l;",
        "statisticsDataResolver",
        "Lkotlin/Function2;",
        "",
        "Lkotlin/Function1;",
        "Lh4/e;",
        "Le7/E;",
        "databaseRowAccess",
        "<init>",
        "(Lc1/l;Lkotlin/jvm/functions/Function2;)V",
        "LL5/l;",
        "period",
        "company",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "networkTypeForDataUsage",
        "Lc1/f;",
        "d",
        "(LL5/l;Ljava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lc1/f;",
        "c",
        "(LL5/l;Ljava/lang/String;)Ljava/lang/String;",
        "a",
        "Lc1/l;",
        "b",
        "Lkotlin/jvm/functions/Function2;",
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
.field public static final c:Ld1/e$a;

.field public static final d:LC3/n;


# instance fields
.field public final a:Lc1/l;

.field public final b:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lh4/e;",
            "Le7/E;",
            ">;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ld1/e$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ld1/e$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ld1/e;->c:Ld1/e$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Ld1/e;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Ld1/e;->d:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lc1/l;Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc1/l;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lh4/e;",
            "Le7/E;",
            ">;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "statisticsDataResolver"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "databaseRowAccess"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Ld1/e;->a:Lc1/l;

    .line 15
    .line 16
    iput-object p2, p0, Ld1/e;->b:Lkotlin/jvm/functions/Function2;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic a()LC3/n;
    .locals 1

    .line 1
    sget-object v0, Ld1/e;->d:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic b(Ld1/e;)Lc1/l;
    .locals 0

    .line 1
    iget-object p0, p0, Ld1/e;->a:Lc1/l;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final c(LL5/l;Ljava/lang/String;)Ljava/lang/String;
    .locals 22

    .line 1
    sget-object v0, LC1/b;->ColumnServerAddress:LC1/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LC1/b;->getKey()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, Ld1/e$b;->ColumnCompany:Ld1/e$b;

    .line 8
    .line 9
    invoke-virtual {v2}, Ld1/e$b;->getKey()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v0}, LC1/b;->getKey()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v4, Ld1/e$b;->ColumnDomain:Ld1/e$b;

    .line 18
    .line 19
    invoke-virtual {v4}, Ld1/e$b;->getKey()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    sget-object v5, LC1/b;->ColumnPackageName:LC1/b;

    .line 24
    .line 25
    invoke-virtual {v5}, LC1/b;->getKey()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    sget-object v6, LC1/b;->ColumnAverageTime:LC1/b;

    .line 30
    .line 31
    invoke-virtual {v6}, LC1/b;->getKey()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    sget-object v8, LC1/b;->ColumnBlockedAds:LC1/b;

    .line 36
    .line 37
    invoke-virtual {v8}, LC1/b;->getKey()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    sget-object v9, LC1/b;->ColumnBlockedTrackers:LC1/b;

    .line 42
    .line 43
    invoke-virtual {v9}, LC1/b;->getKey()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v9

    .line 47
    sget-object v10, LC1/b;->ColumnTotalRequests:LC1/b;

    .line 48
    .line 49
    invoke-virtual {v10}, LC1/b;->getKey()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v10

    .line 53
    sget-object v11, LC1/b;->ColumnBytesSaved:LC1/b;

    .line 54
    .line 55
    invoke-virtual {v11}, LC1/b;->getKey()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v11

    .line 59
    sget-object v12, LC1/b;->ColumnBytesSent:LC1/b;

    .line 60
    .line 61
    invoke-virtual {v12}, LC1/b;->getKey()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v12

    .line 65
    sget-object v13, LC1/b;->ColumnBytesReceived:LC1/b;

    .line 66
    .line 67
    invoke-virtual {v13}, LC1/b;->getKey()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v13

    .line 71
    sget-object v14, LC1/b;->ColumnNetworkType:LC1/b;

    .line 72
    .line 73
    invoke-virtual {v14}, LC1/b;->getKey()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v14

    .line 77
    sget-object v15, LC1/b;->TableName:LC1/b;

    .line 78
    .line 79
    invoke-virtual {v15}, LC1/b;->getKey()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v15

    .line 83
    invoke-virtual {v2}, Ld1/e$b;->getKey()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v6}, LC1/b;->getKey()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    move-object/from16 v16, v14

    .line 92
    .line 93
    move-object/from16 v17, v15

    .line 94
    .line 95
    invoke-virtual/range {p1 .. p1}, LL5/l;->c()J

    .line 96
    .line 97
    .line 98
    move-result-wide v14

    .line 99
    move-wide/from16 v18, v14

    .line 100
    .line 101
    invoke-virtual/range {p1 .. p1}, LL5/l;->e()J

    .line 102
    .line 103
    .line 104
    move-result-wide v14

    .line 105
    move-wide/from16 v20, v14

    .line 106
    .line 107
    new-instance v14, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 110
    .line 111
    .line 112
    const-string v15, "\n          SELECT\n                GET_COMPANY_ID("

    .line 113
    .line 114
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v1, ") AS "

    .line 121
    .line 122
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v1, ",\n                GET_COMPANY_DOMAIN("

    .line 129
    .line 130
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v0, ") as "

    .line 137
    .line 138
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const-string v0, ",\n                "

    .line 145
    .line 146
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    move-object/from16 v0, v16

    .line 198
    .line 199
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    const-string v0, "\n          FROM "

    .line 203
    .line 204
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    move-object/from16 v0, v17

    .line 208
    .line 209
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    const-string v0, "\n          WHERE "

    .line 213
    .line 214
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    const-string v0, " = \'"

    .line 221
    .line 222
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    move-object/from16 v0, p2

    .line 226
    .line 227
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    const-string v0, "\' AND "

    .line 231
    .line 232
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v14, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    const-string v0, " BETWEEN "

    .line 239
    .line 240
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    move-wide/from16 v0, v18

    .line 244
    .line 245
    invoke-virtual {v14, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    const-string v0, " AND "

    .line 249
    .line 250
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    move-wide/from16 v0, v20

    .line 254
    .line 255
    invoke-virtual {v14, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    const-string v0, "\n        "

    .line 259
    .line 260
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    return-object v0
.end method

.method public final d(LL5/l;Ljava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lc1/f;
    .locals 34

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "period"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "company"

    .line 11
    .line 12
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Ld1/e;->d:LC3/n;

    .line 16
    .line 17
    invoke-virtual/range {p1 .. p1}, LL5/l;->c()J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    invoke-virtual/range {p1 .. p1}, LL5/l;->e()J

    .line 22
    .line 23
    .line 24
    move-result-wide v5

    .line 25
    new-instance v7, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v8, "Request \'get statistics for company "

    .line 31
    .line 32
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v8, " from "

    .line 39
    .line 40
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v7, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v3, " to "

    .line 47
    .line 48
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v7, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v3, " for period "

    .line 55
    .line 56
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v3, "\' received"

    .line 63
    .line 64
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-interface {v2, v3}, LC3/n;->debug(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance v2, Lkotlin/jvm/internal/F;

    .line 75
    .line 76
    invoke-direct {v2}, Lkotlin/jvm/internal/F;-><init>()V

    .line 77
    .line 78
    .line 79
    new-instance v3, Lkotlin/jvm/internal/F;

    .line 80
    .line 81
    invoke-direct {v3}, Lkotlin/jvm/internal/F;-><init>()V

    .line 82
    .line 83
    .line 84
    new-instance v15, Lkotlin/jvm/internal/F;

    .line 85
    .line 86
    invoke-direct {v15}, Lkotlin/jvm/internal/F;-><init>()V

    .line 87
    .line 88
    .line 89
    new-instance v14, Lkotlin/jvm/internal/F;

    .line 90
    .line 91
    invoke-direct {v14}, Lkotlin/jvm/internal/F;-><init>()V

    .line 92
    .line 93
    .line 94
    new-instance v13, Lkotlin/jvm/internal/F;

    .line 95
    .line 96
    invoke-direct {v13}, Lkotlin/jvm/internal/F;-><init>()V

    .line 97
    .line 98
    .line 99
    new-instance v12, Lkotlin/jvm/internal/F;

    .line 100
    .line 101
    invoke-direct {v12}, Lkotlin/jvm/internal/F;-><init>()V

    .line 102
    .line 103
    .line 104
    new-instance v18, Ljava/util/ArrayList;

    .line 105
    .line 106
    invoke-direct/range {v18 .. v18}, Ljava/util/ArrayList;-><init>()V

    .line 107
    .line 108
    .line 109
    new-instance v20, Ljava/util/ArrayList;

    .line 110
    .line 111
    invoke-direct/range {v20 .. v20}, Ljava/util/ArrayList;-><init>()V

    .line 112
    .line 113
    .line 114
    new-instance v21, Ljava/util/HashMap;

    .line 115
    .line 116
    invoke-direct/range {v21 .. v21}, Ljava/util/HashMap;-><init>()V

    .line 117
    .line 118
    .line 119
    new-instance v22, Ljava/util/HashMap;

    .line 120
    .line 121
    invoke-direct/range {v22 .. v22}, Ljava/util/HashMap;-><init>()V

    .line 122
    .line 123
    .line 124
    new-instance v11, Lkotlin/jvm/internal/F;

    .line 125
    .line 126
    invoke-direct {v11}, Lkotlin/jvm/internal/F;-><init>()V

    .line 127
    .line 128
    .line 129
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 130
    .line 131
    .line 132
    move-result-wide v4

    .line 133
    iput-wide v4, v11, Lkotlin/jvm/internal/F;->e:J

    .line 134
    .line 135
    invoke-virtual/range {p0 .. p2}, Ld1/e;->c(LL5/l;Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    move-object/from16 v1, p0

    .line 140
    .line 141
    iget-object v10, v1, Ld1/e;->b:Lkotlin/jvm/functions/Function2;

    .line 142
    .line 143
    new-instance v9, Ld1/e$c;

    .line 144
    .line 145
    move-object v4, v9

    .line 146
    move-object/from16 v5, p3

    .line 147
    .line 148
    move-object v6, v14

    .line 149
    move-object v7, v13

    .line 150
    move-object v8, v12

    .line 151
    move-object v1, v9

    .line 152
    move-object/from16 v9, v18

    .line 153
    .line 154
    move-object/from16 v25, v10

    .line 155
    .line 156
    move-object v10, v2

    .line 157
    move-object/from16 p1, v11

    .line 158
    .line 159
    move-object v11, v3

    .line 160
    move-object/from16 v19, v3

    .line 161
    .line 162
    move-object v3, v12

    .line 163
    move-object v12, v15

    .line 164
    move-object/from16 v23, v2

    .line 165
    .line 166
    move-object v2, v13

    .line 167
    move-object/from16 v13, v20

    .line 168
    .line 169
    move-object/from16 v24, v3

    .line 170
    .line 171
    move-object v3, v14

    .line 172
    move-object/from16 v14, v21

    .line 173
    .line 174
    move-object/from16 v26, v15

    .line 175
    .line 176
    move-object/from16 v15, v22

    .line 177
    .line 178
    move-object/from16 v16, p1

    .line 179
    .line 180
    move-object/from16 v17, p0

    .line 181
    .line 182
    invoke-direct/range {v4 .. v17}, Ld1/e$c;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/util/ArrayList;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/util/ArrayList;Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/jvm/internal/F;Ld1/e;)V

    .line 183
    .line 184
    .line 185
    move-object/from16 v4, v25

    .line 186
    .line 187
    invoke-interface {v4, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    new-instance v0, Lc1/f;

    .line 191
    .line 192
    new-instance v17, Lc1/j;

    .line 193
    .line 194
    iget-wide v5, v3, Lkotlin/jvm/internal/F;->e:J

    .line 195
    .line 196
    iget-wide v7, v2, Lkotlin/jvm/internal/F;->e:J

    .line 197
    .line 198
    move-object/from16 v1, v24

    .line 199
    .line 200
    iget-wide v9, v1, Lkotlin/jvm/internal/F;->e:J

    .line 201
    .line 202
    move-object/from16 v4, v17

    .line 203
    .line 204
    invoke-direct/range {v4 .. v10}, Lc1/j;-><init>(JJJ)V

    .line 205
    .line 206
    .line 207
    new-instance v1, Lc1/j;

    .line 208
    .line 209
    move-object/from16 v2, v26

    .line 210
    .line 211
    iget-wide v2, v2, Lkotlin/jvm/internal/F;->e:J

    .line 212
    .line 213
    move-object/from16 v4, v23

    .line 214
    .line 215
    iget-wide v4, v4, Lkotlin/jvm/internal/F;->e:J

    .line 216
    .line 217
    move-object/from16 v6, v19

    .line 218
    .line 219
    iget-wide v6, v6, Lkotlin/jvm/internal/F;->e:J

    .line 220
    .line 221
    move-object/from16 v27, v1

    .line 222
    .line 223
    move-wide/from16 v28, v2

    .line 224
    .line 225
    move-wide/from16 v30, v4

    .line 226
    .line 227
    move-wide/from16 v32, v6

    .line 228
    .line 229
    invoke-direct/range {v27 .. v33}, Lc1/j;-><init>(JJJ)V

    .line 230
    .line 231
    .line 232
    move-object/from16 v2, p1

    .line 233
    .line 234
    iget-wide v2, v2, Lkotlin/jvm/internal/F;->e:J

    .line 235
    .line 236
    move-object/from16 v16, v0

    .line 237
    .line 238
    move-object/from16 v19, v1

    .line 239
    .line 240
    move-wide/from16 v23, v2

    .line 241
    .line 242
    invoke-direct/range {v16 .. v24}, Lc1/f;-><init>(Lc1/j;Ljava/util/List;Lc1/j;Ljava/util/List;Ljava/util/Map;Ljava/util/HashMap;J)V

    .line 243
    .line 244
    .line 245
    return-object v0
.end method
