.class public final Ld1/j;
.super Ljava/lang/Object;
.source "SubdomainStatisticsAssistant.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld1/j$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0012B-\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00060\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R2\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Ld1/j;",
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
        "subdomain",
        "Lc1/q;",
        "c",
        "(LL5/l;Ljava/lang/String;)Lc1/q;",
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
.field public static final b:Ld1/j$a;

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
    new-instance v0, Ld1/j$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ld1/j$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ld1/j;->b:Ld1/j$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Ld1/j;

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
    sput-object v0, Ld1/j;->c:LC3/n;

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
    iput-object p1, p0, Ld1/j;->a:Lkotlin/jvm/functions/Function2;

    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic a()LC3/n;
    .locals 1

    .line 1
    sget-object v0, Ld1/j;->c:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final b(LL5/l;Ljava/lang/String;)Ljava/lang/String;
    .locals 8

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
    sget-object v1, LC1/b;->ColumnServerAddress:LC1/b;

    .line 8
    .line 9
    invoke-virtual {v1}, LC1/b;->getKey()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, LC1/b;->ColumnAverageTime:LC1/b;

    .line 14
    .line 15
    invoke-virtual {v2}, LC1/b;->getKey()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {p1}, LL5/l;->c()J

    .line 20
    .line 21
    .line 22
    move-result-wide v3

    .line 23
    invoke-virtual {p1}, LL5/l;->e()J

    .line 24
    .line 25
    .line 26
    move-result-wide v5

    .line 27
    new-instance p1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v7, "\n            SELECT * FROM "

    .line 33
    .line 34
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v0, "\n            WHERE "

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v0, " = \'"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p2, "\'\n            AND "

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string p2, " BETWEEN "

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string p2, " AND "

    .line 73
    .line 74
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string p2, "\n        "

    .line 81
    .line 82
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-static {p1}, LN8/o;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    return-object p1
.end method

.method public final c(LL5/l;Ljava/lang/String;)Lc1/q;
    .locals 25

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
    const-string v2, "subdomain"

    .line 11
    .line 12
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Ld1/j;->c:LC3/n;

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
    const-string v8, "Request \'get statistics for subdomain "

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
    invoke-virtual/range {p0 .. p2}, Ld1/j;->b(LL5/l;Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    new-instance v12, Lkotlin/jvm/internal/F;

    .line 79
    .line 80
    invoke-direct {v12}, Lkotlin/jvm/internal/F;-><init>()V

    .line 81
    .line 82
    .line 83
    new-instance v13, Lkotlin/jvm/internal/F;

    .line 84
    .line 85
    invoke-direct {v13}, Lkotlin/jvm/internal/F;-><init>()V

    .line 86
    .line 87
    .line 88
    new-instance v14, Lkotlin/jvm/internal/F;

    .line 89
    .line 90
    invoke-direct {v14}, Lkotlin/jvm/internal/F;-><init>()V

    .line 91
    .line 92
    .line 93
    new-instance v15, Lkotlin/jvm/internal/F;

    .line 94
    .line 95
    invoke-direct {v15}, Lkotlin/jvm/internal/F;-><init>()V

    .line 96
    .line 97
    .line 98
    new-instance v11, Lkotlin/jvm/internal/F;

    .line 99
    .line 100
    invoke-direct {v11}, Lkotlin/jvm/internal/F;-><init>()V

    .line 101
    .line 102
    .line 103
    new-instance v10, Lkotlin/jvm/internal/F;

    .line 104
    .line 105
    invoke-direct {v10}, Lkotlin/jvm/internal/F;-><init>()V

    .line 106
    .line 107
    .line 108
    new-instance v9, Lkotlin/jvm/internal/F;

    .line 109
    .line 110
    invoke-direct {v9}, Lkotlin/jvm/internal/F;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 114
    .line 115
    .line 116
    move-result-wide v1

    .line 117
    iput-wide v1, v9, Lkotlin/jvm/internal/F;->e:J

    .line 118
    .line 119
    new-instance v18, Ljava/util/ArrayList;

    .line 120
    .line 121
    invoke-direct/range {v18 .. v18}, Ljava/util/ArrayList;-><init>()V

    .line 122
    .line 123
    .line 124
    new-instance v20, Ljava/util/ArrayList;

    .line 125
    .line 126
    invoke-direct/range {v20 .. v20}, Ljava/util/ArrayList;-><init>()V

    .line 127
    .line 128
    .line 129
    new-instance v21, Ljava/util/HashMap;

    .line 130
    .line 131
    invoke-direct/range {v21 .. v21}, Ljava/util/HashMap;-><init>()V

    .line 132
    .line 133
    .line 134
    move-object/from16 v8, p0

    .line 135
    .line 136
    iget-object v7, v8, Ld1/j;->a:Lkotlin/jvm/functions/Function2;

    .line 137
    .line 138
    new-instance v6, Ld1/j$b;

    .line 139
    .line 140
    move-object v1, v6

    .line 141
    move-object v2, v12

    .line 142
    move-object v3, v13

    .line 143
    move-object v4, v14

    .line 144
    move-object v5, v15

    .line 145
    move-object/from16 p1, v13

    .line 146
    .line 147
    move-object v13, v6

    .line 148
    move-object v6, v11

    .line 149
    move-object/from16 p2, v12

    .line 150
    .line 151
    move-object v12, v7

    .line 152
    move-object v7, v10

    .line 153
    move-object v8, v9

    .line 154
    move-object/from16 v24, v9

    .line 155
    .line 156
    move-object/from16 v9, v18

    .line 157
    .line 158
    move-object/from16 v16, v14

    .line 159
    .line 160
    move-object v14, v10

    .line 161
    move-object/from16 v10, v20

    .line 162
    .line 163
    move-object/from16 v17, v14

    .line 164
    .line 165
    move-object v14, v11

    .line 166
    move-object/from16 v11, v21

    .line 167
    .line 168
    invoke-direct/range {v1 .. v11}, Ld1/j$b;-><init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/HashMap;)V

    .line 169
    .line 170
    .line 171
    invoke-interface {v12, v0, v13}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    new-instance v0, Lc1/q;

    .line 175
    .line 176
    new-instance v8, Lc1/j;

    .line 177
    .line 178
    iget-wide v2, v15, Lkotlin/jvm/internal/F;->e:J

    .line 179
    .line 180
    iget-wide v4, v14, Lkotlin/jvm/internal/F;->e:J

    .line 181
    .line 182
    move-object/from16 v1, v17

    .line 183
    .line 184
    iget-wide v6, v1, Lkotlin/jvm/internal/F;->e:J

    .line 185
    .line 186
    move-object v1, v8

    .line 187
    invoke-direct/range {v1 .. v7}, Lc1/j;-><init>(JJJ)V

    .line 188
    .line 189
    .line 190
    new-instance v19, Lc1/j;

    .line 191
    .line 192
    move-object/from16 v1, v16

    .line 193
    .line 194
    iget-wide v10, v1, Lkotlin/jvm/internal/F;->e:J

    .line 195
    .line 196
    move-object/from16 v1, p2

    .line 197
    .line 198
    iget-wide v12, v1, Lkotlin/jvm/internal/F;->e:J

    .line 199
    .line 200
    move-object/from16 v1, p1

    .line 201
    .line 202
    iget-wide v14, v1, Lkotlin/jvm/internal/F;->e:J

    .line 203
    .line 204
    move-object/from16 v9, v19

    .line 205
    .line 206
    invoke-direct/range {v9 .. v15}, Lc1/j;-><init>(JJJ)V

    .line 207
    .line 208
    .line 209
    move-object/from16 v1, v24

    .line 210
    .line 211
    iget-wide v1, v1, Lkotlin/jvm/internal/F;->e:J

    .line 212
    .line 213
    move-object/from16 v16, v0

    .line 214
    .line 215
    move-object/from16 v17, v8

    .line 216
    .line 217
    move-wide/from16 v22, v1

    .line 218
    .line 219
    invoke-direct/range {v16 .. v23}, Lc1/q;-><init>(Lc1/j;Ljava/util/List;Lc1/j;Ljava/util/List;Ljava/util/Map;J)V

    .line 220
    .line 221
    .line 222
    return-object v0
.end method
