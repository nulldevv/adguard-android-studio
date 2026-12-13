.class public final Ld1/c;
.super Ljava/lang/Object;
.source "ApplicationStatisticsAssistant.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld1/c$a;,
        Ld1/c$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u0000 \u00122\u00020\u0001:\u0002\u0014\u0016B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012$\u0010\t\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006\u0012\u0004\u0012\u00020\u00080\u0004\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R2\u0010\t\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006\u0012\u0004\u0012\u00020\u00080\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Ld1/c;",
        "",
        "LW2/c;",
        "appsAndCompaniesStatisticsAssistant",
        "Lkotlin/Function2;",
        "",
        "Lkotlin/Function1;",
        "Lh4/e;",
        "Le7/E;",
        "databaseRowAccess",
        "<init>",
        "(LW2/c;Lkotlin/jvm/functions/Function2;)V",
        "LL5/l;",
        "timeRangeUnit",
        "packageName",
        "Lc1/d;",
        "d",
        "(LL5/l;Ljava/lang/String;)Lc1/d;",
        "c",
        "(LL5/l;Ljava/lang/String;)Ljava/lang/String;",
        "a",
        "LW2/c;",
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
.field public static final c:Ld1/c$a;

.field public static final d:LC3/n;


# instance fields
.field public final a:LW2/c;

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
    new-instance v0, Ld1/c$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ld1/c$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ld1/c;->c:Ld1/c$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Ld1/c;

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
    sput-object v0, Ld1/c;->d:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(LW2/c;Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LW2/c;",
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
    const-string v0, "appsAndCompaniesStatisticsAssistant"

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
    iput-object p1, p0, Ld1/c;->a:LW2/c;

    .line 15
    .line 16
    iput-object p2, p0, Ld1/c;->b:Lkotlin/jvm/functions/Function2;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic a(Ld1/c;)LW2/c;
    .locals 0

    .line 1
    iget-object p0, p0, Ld1/c;->a:LW2/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b()LC3/n;
    .locals 1

    .line 1
    sget-object v0, Ld1/c;->d:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final c(LL5/l;Ljava/lang/String;)Ljava/lang/String;
    .locals 21

    .line 1
    sget-object v0, Ld1/c$b;->ColumnCompanyId:Ld1/c$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld1/c$b;->getKey()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, LC1/b;->ColumnBytesSent:LC1/b;

    .line 8
    .line 9
    invoke-virtual {v1}, LC1/b;->getKey()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, LC1/b;->ColumnBytesReceived:LC1/b;

    .line 14
    .line 15
    invoke-virtual {v2}, LC1/b;->getKey()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget-object v3, LC1/b;->ColumnBytesSaved:LC1/b;

    .line 20
    .line 21
    invoke-virtual {v3}, LC1/b;->getKey()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    sget-object v4, LC1/b;->ColumnBlockedAds:LC1/b;

    .line 26
    .line 27
    invoke-virtual {v4}, LC1/b;->getKey()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    sget-object v5, LC1/b;->ColumnBlockedTrackers:LC1/b;

    .line 32
    .line 33
    invoke-virtual {v5}, LC1/b;->getKey()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    sget-object v6, LC1/b;->ColumnTotalRequests:LC1/b;

    .line 38
    .line 39
    invoke-virtual {v6}, LC1/b;->getKey()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    sget-object v7, LC1/b;->ColumnAverageTime:LC1/b;

    .line 44
    .line 45
    invoke-virtual {v7}, LC1/b;->getKey()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    sget-object v9, LC1/b;->ColumnNetworkType:LC1/b;

    .line 50
    .line 51
    invoke-virtual {v9}, LC1/b;->getKey()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v9

    .line 55
    sget-object v10, LC1/b;->ColumnPackageName:LC1/b;

    .line 56
    .line 57
    invoke-virtual {v10}, LC1/b;->getKey()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v11

    .line 61
    sget-object v12, LC1/b;->TableName:LC1/b;

    .line 62
    .line 63
    invoke-virtual {v12}, LC1/b;->getKey()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v12

    .line 67
    invoke-virtual {v10}, LC1/b;->getKey()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v10

    .line 71
    invoke-virtual {v7}, LC1/b;->getKey()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    invoke-virtual/range {p1 .. p1}, LL5/l;->c()J

    .line 76
    .line 77
    .line 78
    move-result-wide v13

    .line 79
    move-wide v15, v13

    .line 80
    invoke-virtual/range {p1 .. p1}, LL5/l;->e()J

    .line 81
    .line 82
    .line 83
    move-result-wide v13

    .line 84
    move-wide/from16 v17, v15

    .line 85
    .line 86
    new-instance v15, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    move-wide/from16 v19, v13

    .line 92
    .line 93
    const-string v13, "\n            SELECT\n                GET_COMPANY_ID(server_address) AS "

    .line 94
    .line 95
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v0, ",\n                "

    .line 102
    .line 103
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v15, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v15, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v15, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    const-string v0, "\n            FROM "

    .line 158
    .line 159
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v15, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    const-string v0, "\n            WHERE "

    .line 166
    .line 167
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v0, " = \'"

    .line 174
    .line 175
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    move-object/from16 v0, p2

    .line 179
    .line 180
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v0, "\'\n            AND "

    .line 184
    .line 185
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v15, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    const-string v0, " BETWEEN "

    .line 192
    .line 193
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    move-wide/from16 v0, v17

    .line 197
    .line 198
    invoke-virtual {v15, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    const-string v0, " AND "

    .line 202
    .line 203
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    move-wide/from16 v0, v19

    .line 207
    .line 208
    invoke-virtual {v15, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    const-string v0, "\n        "

    .line 212
    .line 213
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    return-object v0
.end method

.method public final d(LL5/l;Ljava/lang/String;)Lc1/d;
    .locals 31

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "timeRangeUnit"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "packageName"

    .line 11
    .line 12
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Ld1/c;->d:LC3/n;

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
    const-string v8, "Request \'get application statistics for app "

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
    const-string v3, " for range "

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
    new-instance v16, Ljava/util/ArrayList;

    .line 105
    .line 106
    invoke-direct/range {v16 .. v16}, Ljava/util/ArrayList;-><init>()V

    .line 107
    .line 108
    .line 109
    new-instance v17, Ljava/util/ArrayList;

    .line 110
    .line 111
    invoke-direct/range {v17 .. v17}, Ljava/util/ArrayList;-><init>()V

    .line 112
    .line 113
    .line 114
    new-instance v18, Ljava/util/HashMap;

    .line 115
    .line 116
    invoke-direct/range {v18 .. v18}, Ljava/util/HashMap;-><init>()V

    .line 117
    .line 118
    .line 119
    new-instance v11, Lkotlin/jvm/internal/F;

    .line 120
    .line 121
    invoke-direct {v11}, Lkotlin/jvm/internal/F;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 125
    .line 126
    .line 127
    move-result-wide v4

    .line 128
    iput-wide v4, v11, Lkotlin/jvm/internal/F;->e:J

    .line 129
    .line 130
    invoke-virtual/range {p0 .. p2}, Ld1/c;->c(LL5/l;Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    move-object/from16 v10, p0

    .line 135
    .line 136
    iget-object v9, v10, Ld1/c;->b:Lkotlin/jvm/functions/Function2;

    .line 137
    .line 138
    new-instance v8, Ld1/c$c;

    .line 139
    .line 140
    move-object v4, v8

    .line 141
    move-object v5, v2

    .line 142
    move-object v6, v3

    .line 143
    move-object v7, v15

    .line 144
    move-object v1, v8

    .line 145
    move-object v8, v14

    .line 146
    move-object/from16 v19, v3

    .line 147
    .line 148
    move-object v3, v9

    .line 149
    move-object v9, v13

    .line 150
    move-object v10, v12

    .line 151
    move-object/from16 p1, v11

    .line 152
    .line 153
    move-object/from16 v11, v16

    .line 154
    .line 155
    move-object/from16 v20, v2

    .line 156
    .line 157
    move-object v2, v12

    .line 158
    move-object/from16 v12, v17

    .line 159
    .line 160
    move-object/from16 v21, v2

    .line 161
    .line 162
    move-object v2, v13

    .line 163
    move-object/from16 v13, p1

    .line 164
    .line 165
    move-object/from16 v22, v2

    .line 166
    .line 167
    move-object v2, v14

    .line 168
    move-object/from16 v14, p0

    .line 169
    .line 170
    move-object/from16 v23, v15

    .line 171
    .line 172
    move-object/from16 v15, v18

    .line 173
    .line 174
    invoke-direct/range {v4 .. v15}, Ld1/c$c;-><init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/util/ArrayList;Ljava/util/ArrayList;Lkotlin/jvm/internal/F;Ld1/c;Ljava/util/HashMap;)V

    .line 175
    .line 176
    .line 177
    invoke-interface {v3, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    new-instance v9, Lc1/d;

    .line 181
    .line 182
    new-instance v3, Lc1/j;

    .line 183
    .line 184
    iget-wide v0, v2, Lkotlin/jvm/internal/F;->e:J

    .line 185
    .line 186
    move-object/from16 v2, v22

    .line 187
    .line 188
    iget-wide v4, v2, Lkotlin/jvm/internal/F;->e:J

    .line 189
    .line 190
    move-object/from16 v2, v21

    .line 191
    .line 192
    iget-wide v6, v2, Lkotlin/jvm/internal/F;->e:J

    .line 193
    .line 194
    move-object/from16 v24, v3

    .line 195
    .line 196
    move-wide/from16 v25, v0

    .line 197
    .line 198
    move-wide/from16 v27, v4

    .line 199
    .line 200
    move-wide/from16 v29, v6

    .line 201
    .line 202
    invoke-direct/range {v24 .. v30}, Lc1/j;-><init>(JJJ)V

    .line 203
    .line 204
    .line 205
    new-instance v4, Lc1/j;

    .line 206
    .line 207
    move-object/from16 v0, v23

    .line 208
    .line 209
    iget-wide v0, v0, Lkotlin/jvm/internal/F;->e:J

    .line 210
    .line 211
    move-object/from16 v2, v20

    .line 212
    .line 213
    iget-wide v5, v2, Lkotlin/jvm/internal/F;->e:J

    .line 214
    .line 215
    move-object/from16 v2, v19

    .line 216
    .line 217
    iget-wide v7, v2, Lkotlin/jvm/internal/F;->e:J

    .line 218
    .line 219
    move-object/from16 v24, v4

    .line 220
    .line 221
    move-wide/from16 v25, v0

    .line 222
    .line 223
    move-wide/from16 v27, v5

    .line 224
    .line 225
    move-wide/from16 v29, v7

    .line 226
    .line 227
    invoke-direct/range {v24 .. v30}, Lc1/j;-><init>(JJJ)V

    .line 228
    .line 229
    .line 230
    move-object/from16 v0, p1

    .line 231
    .line 232
    iget-wide v7, v0, Lkotlin/jvm/internal/F;->e:J

    .line 233
    .line 234
    move-object v0, v9

    .line 235
    move-object/from16 v1, p2

    .line 236
    .line 237
    move-object v2, v3

    .line 238
    move-object/from16 v3, v16

    .line 239
    .line 240
    move-object/from16 v5, v17

    .line 241
    .line 242
    move-object/from16 v6, v18

    .line 243
    .line 244
    invoke-direct/range {v0 .. v8}, Lc1/d;-><init>(Ljava/lang/String;Lc1/j;Ljava/util/List;Lc1/j;Ljava/util/List;Ljava/util/Map;J)V

    .line 245
    .line 246
    .line 247
    return-object v9
.end method
