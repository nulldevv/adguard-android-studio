.class public final Ld1/i$c;
.super Lkotlin/jvm/internal/r;
.source "SimplifiedConnectionsStatisticsAssistant.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld1/i;->d(ZJJJLh1/c;LL5/l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lh4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lh4/e;",
        "row",
        "Le7/E;",
        "a",
        "(Lh4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:Ld1/i;

.field public final synthetic j:Lh1/c;

.field public final synthetic k:Z

.field public final synthetic l:J


# direct methods
.method public constructor <init>(Ljava/lang/String;Ld1/i;Lh1/c;ZJ)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld1/i$c;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Ld1/i$c;->i:Ld1/i;

    .line 4
    .line 5
    iput-object p3, p0, Ld1/i$c;->j:Lh1/c;

    .line 6
    .line 7
    iput-boolean p4, p0, Ld1/i$c;->k:Z

    .line 8
    .line 9
    iput-wide p5, p0, Ld1/i$c;->l:J

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Lh4/e;)V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "row"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :try_start_0
    sget-object v2, LC1/b;->ColumnNetworkType:LC1/b;

    .line 11
    .line 12
    invoke-virtual {v2}, LC1/b;->getKey()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-interface {v0, v2}, Lh4/e;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    sget-object v3, Ld1/i$b;->ColumnTimeGroup:Ld1/i$b;

    .line 21
    .line 22
    invoke-virtual {v3}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-interface {v0, v3}, Lh4/e;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    if-eqz v2, :cond_8

    .line 31
    .line 32
    if-nez v3, :cond_0

    .line 33
    .line 34
    goto/16 :goto_6

    .line 35
    .line 36
    :cond_0
    sget-object v4, Ld1/i$b;->ColumnTotalBytesSent:Ld1/i$b;

    .line 37
    .line 38
    invoke-virtual {v4}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-interface {v0, v4}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    const-wide/16 v5, 0x0

    .line 47
    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 51
    .line 52
    .line 53
    move-result-wide v7

    .line 54
    move-wide v12, v7

    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    goto/16 :goto_7

    .line 58
    .line 59
    :cond_1
    move-wide v12, v5

    .line 60
    :goto_0
    sget-object v4, Ld1/i$b;->ColumnTotalBytesReceived:Ld1/i$b;

    .line 61
    .line 62
    invoke-virtual {v4}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-interface {v0, v4}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    if-eqz v4, :cond_2

    .line 71
    .line 72
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 73
    .line 74
    .line 75
    move-result-wide v7

    .line 76
    move-wide v14, v7

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    move-wide v14, v5

    .line 79
    :goto_1
    sget-object v4, Ld1/i$b;->ColumnTotalBytesSaved:Ld1/i$b;

    .line 80
    .line 81
    invoke-virtual {v4}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-interface {v0, v4}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    if-eqz v4, :cond_3

    .line 90
    .line 91
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 92
    .line 93
    .line 94
    move-result-wide v7

    .line 95
    move-wide/from16 v16, v7

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_3
    move-wide/from16 v16, v5

    .line 99
    .line 100
    :goto_2
    sget-object v4, Ld1/i$b;->ColumnTotalBlockedAds:Ld1/i$b;

    .line 101
    .line 102
    invoke-virtual {v4}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-interface {v0, v4}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    if-eqz v4, :cond_4

    .line 111
    .line 112
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 113
    .line 114
    .line 115
    move-result-wide v7

    .line 116
    move-wide/from16 v18, v7

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_4
    move-wide/from16 v18, v5

    .line 120
    .line 121
    :goto_3
    sget-object v4, Ld1/i$b;->ColumnTotalBlockedThreats:Ld1/i$b;

    .line 122
    .line 123
    invoke-virtual {v4}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    invoke-interface {v0, v4}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    if-eqz v4, :cond_5

    .line 132
    .line 133
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 134
    .line 135
    .line 136
    move-result-wide v7

    .line 137
    move-wide/from16 v20, v7

    .line 138
    .line 139
    goto :goto_4

    .line 140
    :cond_5
    move-wide/from16 v20, v5

    .line 141
    .line 142
    :goto_4
    sget-object v4, Ld1/i$b;->ColumnTotalBlockedTrackers:Ld1/i$b;

    .line 143
    .line 144
    invoke-virtual {v4}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-interface {v0, v4}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    if-eqz v4, :cond_6

    .line 153
    .line 154
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 155
    .line 156
    .line 157
    move-result-wide v7

    .line 158
    move-wide/from16 v22, v7

    .line 159
    .line 160
    goto :goto_5

    .line 161
    :cond_6
    move-wide/from16 v22, v5

    .line 162
    .line 163
    :goto_5
    sget-object v4, Ld1/i$b;->ColumnTotalRequests:Ld1/i$b;

    .line 164
    .line 165
    invoke-virtual {v4}, Ld1/i$b;->getKey()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    invoke-interface {v0, v4}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    if-eqz v0, :cond_7

    .line 174
    .line 175
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 176
    .line 177
    .line 178
    move-result-wide v5

    .line 179
    :cond_7
    move-wide/from16 v24, v5

    .line 180
    .line 181
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 182
    .line 183
    iget-object v4, v1, Ld1/i$c;->e:Ljava/lang/String;

    .line 184
    .line 185
    iget-object v5, v1, Ld1/i$c;->i:Ld1/i;

    .line 186
    .line 187
    invoke-static {v5}, Ld1/i;->b(Ld1/i;)LF5/f;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    invoke-virtual {v5}, LF5/f;->a()LF5/e;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    invoke-virtual {v5}, LF5/e;->b()LF5/c;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    invoke-virtual {v5}, LF5/c;->a()Ljava/util/Locale;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    invoke-direct {v0, v4, v5}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v0, v3}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    if-eqz v0, :cond_8

    .line 211
    .line 212
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 213
    .line 214
    .line 215
    move-result-wide v26

    .line 216
    iget-object v9, v1, Ld1/i$c;->j:Lh1/c;

    .line 217
    .line 218
    iget-boolean v10, v1, Ld1/i$c;->k:Z

    .line 219
    .line 220
    iget-object v0, v1, Ld1/i$c;->i:Ld1/i;

    .line 221
    .line 222
    invoke-static {v0}, Ld1/i;->c(Ld1/i;)Lc1/l;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    invoke-interface {v0, v2}, Lc1/l;->a(I)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 231
    .line 232
    .line 233
    move-result-object v11

    .line 234
    iget-wide v2, v1, Ld1/i$c;->l:J

    .line 235
    .line 236
    move-wide/from16 v28, v2

    .line 237
    .line 238
    invoke-virtual/range {v9 .. v29}, Lh1/c;->j(ZLcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JJJJJJJJJ)Lh1/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 239
    .line 240
    .line 241
    goto :goto_8

    .line 242
    :cond_8
    :goto_6
    return-void

    .line 243
    :goto_7
    invoke-static {}, Ld1/i;->a()LC3/n;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    const-string v3, "An error occurred while accessing the cursor\'s row"

    .line 248
    .line 249
    invoke-interface {v2, v3, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 250
    .line 251
    .line 252
    :goto_8
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lh4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ld1/i$c;->a(Lh4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
