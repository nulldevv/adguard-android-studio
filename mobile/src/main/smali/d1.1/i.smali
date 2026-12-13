.class public final Ld1/i;
.super Ljava/lang/Object;
.source "SimplifiedConnectionsStatisticsAssistant.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld1/i$a;,
        Ld1/i$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u0000 \u00182\u00020\u0001:\u0002\u001a\u001cB=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012$\u0010\u000b\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008\u0012\u0004\u0012\u00020\n0\u0006\u00a2\u0006\u0004\u0008\u000c\u0010\rJ=\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR2\u0010\u000b\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001f\u00a8\u0006 "
    }
    d2 = {
        "Ld1/i;",
        "",
        "LF5/f;",
        "localization",
        "Lc1/l;",
        "statisticsDataResolver",
        "Lkotlin/Function2;",
        "",
        "Lkotlin/Function1;",
        "Lh4/e;",
        "Le7/E;",
        "databaseRowAccess",
        "<init>",
        "(LF5/f;Lc1/l;Lkotlin/jvm/functions/Function2;)V",
        "",
        "dnsStatistics",
        "",
        "minAvgTime",
        "maxAvgTime",
        "now",
        "Lh1/c;",
        "simplifiedConnectionsStatisticsReducer",
        "LL5/l;",
        "timeRangeUnit",
        "d",
        "(ZJJJLh1/c;LL5/l;)V",
        "a",
        "LF5/f;",
        "b",
        "Lc1/l;",
        "c",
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
.field public static final d:Ld1/i$a;

.field public static final e:LC3/n;


# instance fields
.field public final a:LF5/f;

.field public final b:Lc1/l;

.field public final c:Lkotlin/jvm/functions/Function2;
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
    new-instance v0, Ld1/i$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ld1/i$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ld1/i;->d:Ld1/i$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Ld1/i;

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
    sput-object v0, Ld1/i;->e:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(LF5/f;Lc1/l;Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF5/f;",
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
    const-string v0, "localization"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "statisticsDataResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "databaseRowAccess"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Ld1/i;->a:LF5/f;

    .line 20
    .line 21
    iput-object p2, p0, Ld1/i;->b:Lc1/l;

    .line 22
    .line 23
    iput-object p3, p0, Ld1/i;->c:Lkotlin/jvm/functions/Function2;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic a()LC3/n;
    .locals 1

    .line 1
    sget-object v0, Ld1/i;->e:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic b(Ld1/i;)LF5/f;
    .locals 0

    .line 1
    iget-object p0, p0, Ld1/i;->a:LF5/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Ld1/i;)Lc1/l;
    .locals 0

    .line 1
    iget-object p0, p0, Ld1/i;->b:Lc1/l;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final d(ZJJJLh1/c;LL5/l;)V
    .locals 24

    .line 1
    move-wide/from16 v1, p2

    .line 2
    .line 3
    move-wide/from16 v3, p4

    .line 4
    .line 5
    move-object/from16 v5, p9

    .line 6
    .line 7
    const-string v0, "simplifiedConnectionsStatisticsReducer"

    .line 8
    .line 9
    move-object/from16 v6, p8

    .line 10
    .line 11
    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "timeRangeUnit"

    .line 15
    .line 16
    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sget-object v0, Ld1/i;->e:LC3/n;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const-string v7, "DNS package name"

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-string v7, "not DNS package name"

    .line 27
    .line 28
    :goto_0
    new-instance v8, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v9, "Request \'inflate reducers from "

    .line 34
    .line 35
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v8, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v9, " to "

    .line 42
    .line 43
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v8, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v9, ", for "

    .line 50
    .line 51
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v7, "\' received"

    .line 58
    .line 59
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    invoke-interface {v0, v7}, LC3/n;->debug(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :try_start_0
    invoke-static {}, Landroid/icu/util/TimeZone;->getDefault()Landroid/icu/util/TimeZone;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Landroid/icu/util/TimeZone;->getRawOffset()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    const v7, 0x36ee80

    .line 78
    .line 79
    .line 80
    div-int/2addr v0, v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    goto :goto_1

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    sget-object v7, Ld1/i;->e:LC3/n;

    .line 84
    .line 85
    const-string v8, "Failed to get UTC offset"

    .line 86
    .line 87
    invoke-interface {v7, v8, v0}, LC3/n;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    const/4 v0, 0x0

    .line 91
    :goto_1
    if-nez v0, :cond_1

    .line 92
    .line 93
    const-string v0, ""

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_1
    const-string v7, " hours\'"

    .line 97
    .line 98
    if-lez v0, :cond_2

    .line 99
    .line 100
    new-instance v8, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    const-string v9, ", \'+"

    .line 106
    .line 107
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    goto :goto_2

    .line 121
    :cond_2
    new-instance v8, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    const-string v9, ", \'"

    .line 127
    .line 128
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    :goto_2
    instance-of v7, v5, LL5/d;

    .line 142
    .line 143
    const-string/jumbo v8, "yyyy-MM-dd HH:mm:ss"

    .line 144
    .line 145
    .line 146
    const-string v9, "strftime(\'%Y-%m-%d %H:00:00\', "

    .line 147
    .line 148
    if-eqz v7, :cond_3

    .line 149
    .line 150
    sget-object v0, LC1/b;->ColumnAverageTime:LC1/b;

    .line 151
    .line 152
    invoke-virtual {v0}, LC1/b;->getKey()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    new-instance v5, Ljava/lang/StringBuilder;

    .line 157
    .line 158
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    const-string v0, " / 1000, \'unixepoch\')"

    .line 168
    .line 169
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-static {v0, v8}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    goto/16 :goto_3

    .line 181
    .line 182
    :cond_3
    instance-of v7, v5, LL5/f;

    .line 183
    .line 184
    const-string v10, ")"

    .line 185
    .line 186
    if-eqz v7, :cond_4

    .line 187
    .line 188
    sget-object v5, LC1/b;->ColumnAverageTime:LC1/b;

    .line 189
    .line 190
    invoke-virtual {v5}, LC1/b;->getKey()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    invoke-virtual {v5}, LC1/b;->getKey()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    new-instance v11, Ljava/lang/StringBuilder;

    .line 199
    .line 200
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    const-string v7, " / 1000 - ("

    .line 210
    .line 211
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    const-string v5, " / 1000 % 21600), \'unixepoch\'"

    .line 218
    .line 219
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-static {v0, v8}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    goto :goto_3

    .line 237
    :cond_4
    instance-of v5, v5, LL5/e;

    .line 238
    .line 239
    const-string v7, " / 1000, \'unixepoch\'"

    .line 240
    .line 241
    if-eqz v5, :cond_5

    .line 242
    .line 243
    sget-object v5, LC1/b;->ColumnAverageTime:LC1/b;

    .line 244
    .line 245
    invoke-virtual {v5}, LC1/b;->getKey()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    new-instance v8, Ljava/lang/StringBuilder;

    .line 250
    .line 251
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 252
    .line 253
    .line 254
    const-string v9, "strftime(\'%Y-%m-%d\', "

    .line 255
    .line 256
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    const-string/jumbo v5, "yyyy-MM-dd"

    .line 276
    .line 277
    .line 278
    invoke-static {v0, v5}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    goto :goto_3

    .line 283
    :cond_5
    sget-object v5, LC1/b;->ColumnAverageTime:LC1/b;

    .line 284
    .line 285
    invoke-virtual {v5}, LC1/b;->getKey()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v5

    .line 289
    new-instance v8, Ljava/lang/StringBuilder;

    .line 290
    .line 291
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 292
    .line 293
    .line 294
    const-string v9, "strftime(\'%Y-%m\', "

    .line 295
    .line 296
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    const-string/jumbo v5, "yyyy-MM"

    .line 316
    .line 317
    .line 318
    invoke-static {v0, v5}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    :goto_3
    invoke-virtual {v0}, Le7/n;->a()Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v5

    .line 326
    check-cast v5, Ljava/lang/String;

    .line 327
    .line 328
    invoke-virtual {v0}, Le7/n;->b()Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    check-cast v0, Ljava/lang/String;

    .line 333
    .line 334
    sget-object v7, LC1/b;->ColumnNetworkType:LC1/b;

    .line 335
    .line 336
    invoke-virtual {v7}, LC1/b;->getKey()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v8

    .line 340
    sget-object v9, Ld1/i$b;->ColumnTimeGroup:Ld1/i$b;

    .line 341
    .line 342
    invoke-virtual {v9}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v9

    .line 346
    sget-object v10, LC1/b;->ColumnBytesSent:LC1/b;

    .line 347
    .line 348
    invoke-virtual {v10}, LC1/b;->getKey()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v10

    .line 352
    sget-object v11, Ld1/i$b;->ColumnTotalBytesSent:Ld1/i$b;

    .line 353
    .line 354
    invoke-virtual {v11}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v11

    .line 358
    sget-object v12, LC1/b;->ColumnBytesReceived:LC1/b;

    .line 359
    .line 360
    invoke-virtual {v12}, LC1/b;->getKey()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v12

    .line 364
    sget-object v13, Ld1/i$b;->ColumnTotalBytesReceived:Ld1/i$b;

    .line 365
    .line 366
    invoke-virtual {v13}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v13

    .line 370
    sget-object v14, LC1/b;->ColumnBytesSaved:LC1/b;

    .line 371
    .line 372
    invoke-virtual {v14}, LC1/b;->getKey()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v14

    .line 376
    sget-object v15, Ld1/i$b;->ColumnTotalBytesSaved:Ld1/i$b;

    .line 377
    .line 378
    invoke-virtual {v15}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v15

    .line 382
    sget-object v16, LC1/b;->ColumnBlockedAds:LC1/b;

    .line 383
    .line 384
    invoke-virtual/range {v16 .. v16}, LC1/b;->getKey()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v6

    .line 388
    sget-object v16, Ld1/i$b;->ColumnTotalBlockedAds:Ld1/i$b;

    .line 389
    .line 390
    move-object/from16 p9, v0

    .line 391
    .line 392
    invoke-virtual/range {v16 .. v16}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    sget-object v16, LC1/b;->ColumnBlockedThreats:LC1/b;

    .line 397
    .line 398
    invoke-virtual/range {v16 .. v16}, LC1/b;->getKey()Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v3

    .line 402
    sget-object v4, Ld1/i$b;->ColumnTotalBlockedThreats:Ld1/i$b;

    .line 403
    .line 404
    invoke-virtual {v4}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v4

    .line 408
    sget-object v16, LC1/b;->ColumnBlockedTrackers:LC1/b;

    .line 409
    .line 410
    invoke-virtual/range {v16 .. v16}, LC1/b;->getKey()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    sget-object v2, Ld1/i$b;->ColumnTotalBlockedTrackers:Ld1/i$b;

    .line 415
    .line 416
    invoke-virtual {v2}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v2

    .line 420
    sget-object v16, LC1/b;->ColumnTotalRequests:LC1/b;

    .line 421
    .line 422
    move-object/from16 v17, v2

    .line 423
    .line 424
    invoke-virtual/range {v16 .. v16}, LC1/b;->getKey()Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v2

    .line 428
    sget-object v16, Ld1/i$b;->ColumnTotalRequests:Ld1/i$b;

    .line 429
    .line 430
    move-object/from16 v18, v2

    .line 431
    .line 432
    invoke-virtual/range {v16 .. v16}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v2

    .line 436
    sget-object v16, LC1/b;->TableName:LC1/b;

    .line 437
    .line 438
    move-object/from16 v19, v2

    .line 439
    .line 440
    invoke-virtual/range {v16 .. v16}, LC1/b;->getKey()Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v2

    .line 444
    sget-object v16, LC1/b;->ColumnAverageTime:LC1/b;

    .line 445
    .line 446
    move-object/from16 v20, v2

    .line 447
    .line 448
    invoke-virtual/range {v16 .. v16}, LC1/b;->getKey()Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object v2

    .line 452
    sget-object v16, LC1/b;->ColumnPackageName:LC1/b;

    .line 453
    .line 454
    move-object/from16 v21, v2

    .line 455
    .line 456
    invoke-virtual/range {v16 .. v16}, LC1/b;->getKey()Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v2

    .line 460
    if-eqz p1, :cond_6

    .line 461
    .line 462
    const-string v16, "="

    .line 463
    .line 464
    :goto_4
    move-object/from16 v22, v16

    .line 465
    .line 466
    goto :goto_5

    .line 467
    :cond_6
    const-string v16, "!="

    .line 468
    .line 469
    goto :goto_4

    .line 470
    :goto_5
    invoke-virtual {v7}, LC1/b;->getKey()Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v7

    .line 474
    move-object/from16 v16, v7

    .line 475
    .line 476
    new-instance v7, Ljava/lang/StringBuilder;

    .line 477
    .line 478
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 479
    .line 480
    .line 481
    move-object/from16 v23, v2

    .line 482
    .line 483
    const-string v2, "\n            SELECT\n                "

    .line 484
    .line 485
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 486
    .line 487
    .line 488
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 489
    .line 490
    .line 491
    const-string v2, ",\n                "

    .line 492
    .line 493
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 494
    .line 495
    .line 496
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 497
    .line 498
    .line 499
    const-string v2, "                                      AS "

    .line 500
    .line 501
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 502
    .line 503
    .line 504
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 505
    .line 506
    .line 507
    const-string v2, ",\n                SUM("

    .line 508
    .line 509
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 510
    .line 511
    .line 512
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 513
    .line 514
    .line 515
    const-string v5, ")         AS "

    .line 516
    .line 517
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 518
    .line 519
    .line 520
    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 521
    .line 522
    .line 523
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 524
    .line 525
    .line 526
    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 527
    .line 528
    .line 529
    const-string v5, ")     AS "

    .line 530
    .line 531
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 532
    .line 533
    .line 534
    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 535
    .line 536
    .line 537
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 538
    .line 539
    .line 540
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 541
    .line 542
    .line 543
    const-string v8, ")        AS "

    .line 544
    .line 545
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 546
    .line 547
    .line 548
    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 549
    .line 550
    .line 551
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 552
    .line 553
    .line 554
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 555
    .line 556
    .line 557
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 558
    .line 559
    .line 560
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 561
    .line 562
    .line 563
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 564
    .line 565
    .line 566
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 567
    .line 568
    .line 569
    const-string v0, ")    AS "

    .line 570
    .line 571
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 572
    .line 573
    .line 574
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 575
    .line 576
    .line 577
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 578
    .line 579
    .line 580
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 581
    .line 582
    .line 583
    const-string v0, ")   AS "

    .line 584
    .line 585
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 586
    .line 587
    .line 588
    move-object/from16 v0, v17

    .line 589
    .line 590
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 591
    .line 592
    .line 593
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 594
    .line 595
    .line 596
    move-object/from16 v0, v18

    .line 597
    .line 598
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 599
    .line 600
    .line 601
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 602
    .line 603
    .line 604
    move-object/from16 v0, v19

    .line 605
    .line 606
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 607
    .line 608
    .line 609
    const-string v0, "\n            FROM "

    .line 610
    .line 611
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 612
    .line 613
    .line 614
    move-object/from16 v0, v20

    .line 615
    .line 616
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 617
    .line 618
    .line 619
    const-string v0, "\n            WHERE "

    .line 620
    .line 621
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 622
    .line 623
    .line 624
    move-object/from16 v0, v21

    .line 625
    .line 626
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 627
    .line 628
    .line 629
    const-string v0, " BETWEEN "

    .line 630
    .line 631
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 632
    .line 633
    .line 634
    move-wide/from16 v1, p2

    .line 635
    .line 636
    invoke-virtual {v7, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 637
    .line 638
    .line 639
    const-string v0, " AND "

    .line 640
    .line 641
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 642
    .line 643
    .line 644
    move-wide/from16 v1, p4

    .line 645
    .line 646
    invoke-virtual {v7, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 647
    .line 648
    .line 649
    const-string v0, "\n            AND "

    .line 650
    .line 651
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 652
    .line 653
    .line 654
    move-object/from16 v0, v23

    .line 655
    .line 656
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 657
    .line 658
    .line 659
    const-string v0, " "

    .line 660
    .line 661
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 662
    .line 663
    .line 664
    move-object/from16 v0, v22

    .line 665
    .line 666
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 667
    .line 668
    .line 669
    const-string v0, " \'com.adguard.dns\'\n            GROUP BY "

    .line 670
    .line 671
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 672
    .line 673
    .line 674
    move-object/from16 v0, v16

    .line 675
    .line 676
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 677
    .line 678
    .line 679
    const-string v0, "\n        "

    .line 680
    .line 681
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 682
    .line 683
    .line 684
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 685
    .line 686
    .line 687
    move-result-object v0

    .line 688
    invoke-static {v0}, LN8/o;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 689
    .line 690
    .line 691
    move-result-object v0

    .line 692
    move-object/from16 v8, p0

    .line 693
    .line 694
    iget-object v9, v8, Ld1/i;->c:Lkotlin/jvm/functions/Function2;

    .line 695
    .line 696
    new-instance v10, Ld1/i$c;

    .line 697
    .line 698
    move-object v1, v10

    .line 699
    move-object/from16 v2, p9

    .line 700
    .line 701
    move-object/from16 v3, p0

    .line 702
    .line 703
    move-object/from16 v4, p8

    .line 704
    .line 705
    move/from16 v5, p1

    .line 706
    .line 707
    move-wide/from16 v6, p6

    .line 708
    .line 709
    invoke-direct/range {v1 .. v7}, Ld1/i$c;-><init>(Ljava/lang/String;Ld1/i;Lh1/c;ZJ)V

    .line 710
    .line 711
    .line 712
    invoke-interface {v9, v0, v10}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 713
    .line 714
    .line 715
    return-void
.end method
