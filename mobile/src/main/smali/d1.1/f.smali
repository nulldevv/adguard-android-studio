.class public final Ld1/f;
.super Ljava/lang/Object;
.source "DomainStatisticsAssistant.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld1/f$a;,
        Ld1/f$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u00102\u00020\u0001:\u0002\u0012\u0010B-\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00060\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R2\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Ld1/f;",
        "",
        "Lkotlin/Function2;",
        "",
        "Lkotlin/Function1;",
        "Lh4/e;",
        "Le7/E;",
        "databaseRowAccess",
        "<init>",
        "(Lkotlin/jvm/functions/Function2;)V",
        "LL5/l;",
        "period",
        "domain",
        "Lc1/h;",
        "c",
        "(LL5/l;Ljava/lang/String;)Lc1/h;",
        "b",
        "(LL5/l;Ljava/lang/String;)Ljava/lang/String;",
        "a",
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
.field public static final b:Ld1/f$a;

.field public static final c:LC3/n;


# instance fields
.field public final a:Lkotlin/jvm/functions/Function2;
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
    new-instance v0, Ld1/f$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ld1/f$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ld1/f;->b:Ld1/f$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Ld1/f;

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
    sput-object v0, Ld1/f;->c:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    const-string v0, "databaseRowAccess"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Ld1/f;->a:Lkotlin/jvm/functions/Function2;

    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic a()LC3/n;
    .locals 1

    .line 1
    sget-object v0, Ld1/f;->c:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final b(LL5/l;Ljava/lang/String;)Ljava/lang/String;
    .locals 20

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
    sget-object v2, Ld1/f$b;->ColumnIsSubdomainOrDomain:Ld1/f$b;

    .line 8
    .line 9
    invoke-virtual {v2}, Ld1/f$b;->getKey()Ljava/lang/String;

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
    sget-object v4, LC1/b;->ColumnPackageName:LC1/b;

    .line 18
    .line 19
    invoke-virtual {v4}, LC1/b;->getKey()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    sget-object v5, LC1/b;->ColumnAverageTime:LC1/b;

    .line 24
    .line 25
    invoke-virtual {v5}, LC1/b;->getKey()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    sget-object v7, LC1/b;->ColumnBlockedAds:LC1/b;

    .line 30
    .line 31
    invoke-virtual {v7}, LC1/b;->getKey()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    sget-object v8, LC1/b;->ColumnBlockedTrackers:LC1/b;

    .line 36
    .line 37
    invoke-virtual {v8}, LC1/b;->getKey()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    sget-object v9, LC1/b;->ColumnTotalRequests:LC1/b;

    .line 42
    .line 43
    invoke-virtual {v9}, LC1/b;->getKey()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v9

    .line 47
    sget-object v10, LC1/b;->ColumnBytesSaved:LC1/b;

    .line 48
    .line 49
    invoke-virtual {v10}, LC1/b;->getKey()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v10

    .line 53
    sget-object v11, LC1/b;->ColumnBytesSent:LC1/b;

    .line 54
    .line 55
    invoke-virtual {v11}, LC1/b;->getKey()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v11

    .line 59
    sget-object v12, LC1/b;->ColumnBytesReceived:LC1/b;

    .line 60
    .line 61
    invoke-virtual {v12}, LC1/b;->getKey()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v12

    .line 65
    sget-object v13, LC1/b;->TableName:LC1/b;

    .line 66
    .line 67
    invoke-virtual {v13}, LC1/b;->getKey()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v13

    .line 71
    invoke-virtual {v2}, Ld1/f$b;->getKey()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v5}, LC1/b;->getKey()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-virtual/range {p1 .. p1}, LL5/l;->c()J

    .line 80
    .line 81
    .line 82
    move-result-wide v14

    .line 83
    move-wide/from16 v16, v14

    .line 84
    .line 85
    invoke-virtual/range {p1 .. p1}, LL5/l;->e()J

    .line 86
    .line 87
    .line 88
    move-result-wide v14

    .line 89
    move-wide/from16 v18, v14

    .line 90
    .line 91
    new-instance v14, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v15, "\n            SELECT\n                IS_SUBDOMAIN_OR_DOMAIN(\'"

    .line 97
    .line 98
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    move-object/from16 v15, p2

    .line 102
    .line 103
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v15, "\', "

    .line 107
    .line 108
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string v1, ") as "

    .line 115
    .line 116
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const-string v1, ",\n                "

    .line 123
    .line 124
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v14, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v14, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    const-string v0, "\n          FROM "

    .line 179
    .line 180
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    const-string v0, "\n          WHERE "

    .line 187
    .line 188
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    const-string v0, " = 1 AND "

    .line 195
    .line 196
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    const-string v0, " BETWEEN "

    .line 203
    .line 204
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    move-wide/from16 v0, v16

    .line 208
    .line 209
    invoke-virtual {v14, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    const-string v0, " AND "

    .line 213
    .line 214
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    move-wide/from16 v0, v18

    .line 218
    .line 219
    invoke-virtual {v14, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    const-string v0, "\n        "

    .line 223
    .line 224
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    return-object v0
.end method

.method public final c(LL5/l;Ljava/lang/String;)Lc1/h;
    .locals 27

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v8, p2

    .line 4
    .line 5
    const-string v1, "period"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "domain"

    .line 11
    .line 12
    invoke-static {v8, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v1, Ld1/f;->c:LC3/n;

    .line 16
    .line 17
    invoke-virtual/range {p1 .. p1}, LL5/l;->c()J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    invoke-virtual/range {p1 .. p1}, LL5/l;->e()J

    .line 22
    .line 23
    .line 24
    move-result-wide v4

    .line 25
    new-instance v6, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v7, "Request \'get domain\'s statistics for domain "

    .line 31
    .line 32
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v7, " from "

    .line 39
    .line 40
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v6, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v2, " to "

    .line 47
    .line 48
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v6, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v2, " for period "

    .line 55
    .line 56
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v2, "\' received"

    .line 63
    .line 64
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-interface {v1, v2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance v12, Lkotlin/jvm/internal/F;

    .line 75
    .line 76
    invoke-direct {v12}, Lkotlin/jvm/internal/F;-><init>()V

    .line 77
    .line 78
    .line 79
    new-instance v13, Lkotlin/jvm/internal/F;

    .line 80
    .line 81
    invoke-direct {v13}, Lkotlin/jvm/internal/F;-><init>()V

    .line 82
    .line 83
    .line 84
    new-instance v14, Lkotlin/jvm/internal/F;

    .line 85
    .line 86
    invoke-direct {v14}, Lkotlin/jvm/internal/F;-><init>()V

    .line 87
    .line 88
    .line 89
    new-instance v15, Lkotlin/jvm/internal/F;

    .line 90
    .line 91
    invoke-direct {v15}, Lkotlin/jvm/internal/F;-><init>()V

    .line 92
    .line 93
    .line 94
    new-instance v11, Lkotlin/jvm/internal/F;

    .line 95
    .line 96
    invoke-direct {v11}, Lkotlin/jvm/internal/F;-><init>()V

    .line 97
    .line 98
    .line 99
    new-instance v10, Lkotlin/jvm/internal/F;

    .line 100
    .line 101
    invoke-direct {v10}, Lkotlin/jvm/internal/F;-><init>()V

    .line 102
    .line 103
    .line 104
    new-instance v9, Lkotlin/jvm/internal/F;

    .line 105
    .line 106
    invoke-direct {v9}, Lkotlin/jvm/internal/F;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 110
    .line 111
    .line 112
    move-result-wide v1

    .line 113
    iput-wide v1, v9, Lkotlin/jvm/internal/F;->e:J

    .line 114
    .line 115
    new-instance v18, Ljava/util/ArrayList;

    .line 116
    .line 117
    invoke-direct/range {v18 .. v18}, Ljava/util/ArrayList;-><init>()V

    .line 118
    .line 119
    .line 120
    new-instance v20, Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-direct/range {v20 .. v20}, Ljava/util/ArrayList;-><init>()V

    .line 123
    .line 124
    .line 125
    new-instance v21, Ljava/util/HashMap;

    .line 126
    .line 127
    invoke-direct/range {v21 .. v21}, Ljava/util/HashMap;-><init>()V

    .line 128
    .line 129
    .line 130
    new-instance v22, Ljava/util/HashMap;

    .line 131
    .line 132
    invoke-direct/range {v22 .. v22}, Ljava/util/HashMap;-><init>()V

    .line 133
    .line 134
    .line 135
    invoke-virtual/range {p0 .. p2}, Ld1/f;->b(LL5/l;Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    move-object/from16 v6, p0

    .line 140
    .line 141
    iget-object v5, v6, Ld1/f;->a:Lkotlin/jvm/functions/Function2;

    .line 142
    .line 143
    new-instance v4, Ld1/f$c;

    .line 144
    .line 145
    move-object v0, v4

    .line 146
    move-object v1, v12

    .line 147
    move-object v2, v13

    .line 148
    move-object v3, v14

    .line 149
    move-object/from16 v16, v13

    .line 150
    .line 151
    move-object v13, v4

    .line 152
    move-object v4, v15

    .line 153
    move-object/from16 v17, v12

    .line 154
    .line 155
    move-object v12, v5

    .line 156
    move-object v5, v11

    .line 157
    move-object v6, v10

    .line 158
    move-object/from16 v19, v14

    .line 159
    .line 160
    move-object v14, v7

    .line 161
    move-object/from16 v7, v18

    .line 162
    .line 163
    move-object/from16 p1, v9

    .line 164
    .line 165
    move-object/from16 v9, v21

    .line 166
    .line 167
    move-object/from16 v25, v10

    .line 168
    .line 169
    move-object/from16 v10, v22

    .line 170
    .line 171
    move-object/from16 v26, v11

    .line 172
    .line 173
    move-object/from16 v11, p1

    .line 174
    .line 175
    invoke-direct/range {v0 .. v11}, Ld1/f$c;-><init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/jvm/internal/F;)V

    .line 176
    .line 177
    .line 178
    invoke-interface {v12, v14, v13}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    new-instance v0, Lc1/h;

    .line 182
    .line 183
    new-instance v8, Lc1/j;

    .line 184
    .line 185
    iget-wide v2, v15, Lkotlin/jvm/internal/F;->e:J

    .line 186
    .line 187
    move-object/from16 v1, v26

    .line 188
    .line 189
    iget-wide v4, v1, Lkotlin/jvm/internal/F;->e:J

    .line 190
    .line 191
    move-object/from16 v1, v25

    .line 192
    .line 193
    iget-wide v6, v1, Lkotlin/jvm/internal/F;->e:J

    .line 194
    .line 195
    move-object v1, v8

    .line 196
    invoke-direct/range {v1 .. v7}, Lc1/j;-><init>(JJJ)V

    .line 197
    .line 198
    .line 199
    new-instance v1, Lc1/j;

    .line 200
    .line 201
    move-object/from16 v2, v19

    .line 202
    .line 203
    iget-wide v10, v2, Lkotlin/jvm/internal/F;->e:J

    .line 204
    .line 205
    move-object/from16 v2, v17

    .line 206
    .line 207
    iget-wide v12, v2, Lkotlin/jvm/internal/F;->e:J

    .line 208
    .line 209
    move-object/from16 v2, v16

    .line 210
    .line 211
    iget-wide v14, v2, Lkotlin/jvm/internal/F;->e:J

    .line 212
    .line 213
    move-object v9, v1

    .line 214
    invoke-direct/range {v9 .. v15}, Lc1/j;-><init>(JJJ)V

    .line 215
    .line 216
    .line 217
    move-object/from16 v2, p1

    .line 218
    .line 219
    iget-wide v2, v2, Lkotlin/jvm/internal/F;->e:J

    .line 220
    .line 221
    move-object/from16 v16, v0

    .line 222
    .line 223
    move-object/from16 v17, v8

    .line 224
    .line 225
    move-object/from16 v19, v1

    .line 226
    .line 227
    move-wide/from16 v23, v2

    .line 228
    .line 229
    invoke-direct/range {v16 .. v24}, Lc1/h;-><init>(Lc1/j;Ljava/util/List;Lc1/j;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;J)V

    .line 230
    .line 231
    .line 232
    return-object v0
.end method
