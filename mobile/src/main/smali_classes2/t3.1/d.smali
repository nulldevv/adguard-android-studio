.class public final Lt3/d;
.super Ljava/lang/Object;
.source "LogPagesCollector.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt3/d$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010$\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0006\u0008\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u000bB\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J-\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ?\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u000fj\u0008\u0012\u0004\u0012\u00020\u0006`\u00102\u0006\u0010\u0012\u001a\u00020\u00082\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "Lt3/d;",
        "",
        "LH5/d;",
        "regexPattern",
        "<init>",
        "(LH5/d;)V",
        "",
        "logFilePath",
        "",
        "pagesCount",
        "",
        "a",
        "(Ljava/lang/String;I)Ljava/util/Map;",
        "Lz3/c;",
        "logFile",
        "Ljava/util/ArrayList;",
        "Lkotlin/collections/ArrayList;",
        "resultBuffer",
        "bufferSizeBytes",
        "",
        "offsetSizeBytes",
        "c",
        "(Lz3/c;Ljava/util/ArrayList;IJ)J",
        "LH5/d;",
        "b",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final b:Lt3/d$a;

.field public static final c:LC3/n;


# instance fields
.field public final a:LH5/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lt3/d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lt3/d$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lt3/d;->b:Lt3/d$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Lt3/d;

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
    sput-object v0, Lt3/d;->c:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 1
    invoke-direct {p0, v0, v1, v0}, Lt3/d;-><init>(LH5/d;ILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(LH5/d;)V
    .locals 1

    const-string v0, "regexPattern"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lt3/d;->a:LH5/d;

    return-void
.end method

.method public synthetic constructor <init>(LH5/d;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 4
    new-instance p1, LH5/d;

    invoke-direct {p1}, LH5/d;-><init>()V

    .line 5
    :cond_0
    invoke-direct {p0, p1}, Lt3/d;-><init>(LH5/d;)V

    return-void
.end method

.method public static synthetic b(Lt3/d;Ljava/lang/String;IILjava/lang/Object;)Ljava/util/Map;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x3

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lt3/d;->a(Ljava/lang/String;I)Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;I)Ljava/util/Map;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    invoke-static {}, Lf7/L;->c()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lt3/d;->c:LC3/n;

    .line 12
    .line 13
    const-string v1, "Log file path is null, skipping log pages collection"

    .line 14
    .line 15
    invoke-interface {v0, v1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    goto/16 :goto_3

    .line 19
    .line 20
    :cond_0
    new-instance v9, Lz3/c;

    .line 21
    .line 22
    invoke-direct {v9, v0}, Lz3/c;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v9}, Lz3/c;->e()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    sget-object v1, Lt3/d;->c:LC3/n;

    .line 32
    .line 33
    new-instance v3, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v4, "Log file does not exist or is not a file: "

    .line 39
    .line 40
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-interface {v1, v0}, LC3/n;->warn(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    goto/16 :goto_3

    .line 54
    .line 55
    :cond_1
    new-instance v10, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {v10, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 58
    .line 59
    .line 60
    const/4 v11, 0x0

    .line 61
    move v3, v11

    .line 62
    :goto_0
    if-ge v3, v1, :cond_2

    .line 63
    .line 64
    new-instance v4, Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v10, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    add-int/lit8 v3, v3, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    invoke-virtual {v9}, Lz3/c;->b()J

    .line 76
    .line 77
    .line 78
    move-result-wide v3

    .line 79
    const-wide/16 v12, 0x0

    .line 80
    .line 81
    cmp-long v1, v3, v12

    .line 82
    .line 83
    if-nez v1, :cond_3

    .line 84
    .line 85
    sget-object v1, Lt3/d;->c:LC3/n;

    .line 86
    .line 87
    new-instance v3, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    const-string v4, "Log file is empty: "

    .line 93
    .line 94
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-interface {v1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_3

    .line 108
    .line 109
    :cond_3
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    move-wide v14, v3

    .line 114
    :cond_4
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_5

    .line 119
    .line 120
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    move-object v5, v1

    .line 125
    check-cast v5, Ljava/util/ArrayList;

    .line 126
    .line 127
    const/16 v6, 0x4000

    .line 128
    .line 129
    move-object/from16 v3, p0

    .line 130
    .line 131
    move-object v4, v9

    .line 132
    move-wide v7, v14

    .line 133
    invoke-virtual/range {v3 .. v8}, Lt3/d;->c(Lz3/c;Ljava/util/ArrayList;IJ)J

    .line 134
    .line 135
    .line 136
    move-result-wide v3

    .line 137
    cmp-long v1, v3, v12

    .line 138
    .line 139
    if-lez v1, :cond_4

    .line 140
    .line 141
    sub-long/2addr v14, v3

    .line 142
    goto :goto_1

    .line 143
    :cond_5
    invoke-static {v10}, Lf7/q;->S(Ljava/util/List;)Ljava/util/List;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    if-eqz v1, :cond_8

    .line 156
    .line 157
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    add-int/lit8 v3, v11, 0x1

    .line 162
    .line 163
    if-gez v11, :cond_6

    .line 164
    .line 165
    invoke-static {}, Lf7/q;->w()V

    .line 166
    .line 167
    .line 168
    :cond_6
    move-object v12, v1

    .line 169
    check-cast v12, Ljava/util/ArrayList;

    .line 170
    .line 171
    const/16 v19, 0x3e

    .line 172
    .line 173
    const/16 v20, 0x0

    .line 174
    .line 175
    const-string v13, "\n"

    .line 176
    .line 177
    const/4 v14, 0x0

    .line 178
    const/4 v15, 0x0

    .line 179
    const/16 v16, 0x0

    .line 180
    .line 181
    const/16 v17, 0x0

    .line 182
    .line 183
    const/16 v18, 0x0

    .line 184
    .line 185
    invoke-static/range {v12 .. v20}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    if-lez v4, :cond_7

    .line 194
    .line 195
    new-instance v4, Ljava/lang/StringBuilder;

    .line 196
    .line 197
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 198
    .line 199
    .line 200
    const-string v5, "Log file, page "

    .line 201
    .line 202
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    invoke-interface {v2, v4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    :cond_7
    move v11, v3

    .line 216
    goto :goto_2

    .line 217
    :cond_8
    :goto_3
    invoke-static {v2}, Lf7/L;->b(Ljava/util/Map;)Ljava/util/Map;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    return-object v0
.end method

.method public final c(Lz3/c;Ljava/util/ArrayList;IJ)J
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz3/c;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;IJ)J"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    new-instance v12, LA3/c;

    .line 5
    .line 6
    const/4 v10, 0x2

    .line 7
    const/4 v11, 0x0

    .line 8
    const-wide/16 v4, 0x0

    .line 9
    .line 10
    const-wide/16 v8, 0x1000

    .line 11
    .line 12
    move-object v2, v12

    .line 13
    move-object/from16 v3, p1

    .line 14
    .line 15
    move-wide/from16 v6, p4

    .line 16
    .line 17
    invoke-direct/range {v2 .. v11}, LA3/c;-><init>(Lz3/c;JJJILkotlin/jvm/internal/h;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 18
    .line 19
    .line 20
    const/16 v1, 0x78

    .line 21
    .line 22
    :try_start_1
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->ensureCapacity(I)V

    .line 23
    .line 24
    .line 25
    const-wide/16 v1, 0x0

    .line 26
    .line 27
    move/from16 v5, p3

    .line 28
    .line 29
    move-wide v3, v1

    .line 30
    :goto_0
    int-to-long v6, v5

    .line 31
    cmp-long v8, v1, v6

    .line 32
    .line 33
    if-gez v8, :cond_1

    .line 34
    .line 35
    invoke-virtual {v12}, LA3/c;->m()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 39
    if-eqz v8, :cond_1

    .line 40
    .line 41
    move-object v9, p0

    .line 42
    :try_start_2
    iget-object v10, v9, Lt3/d;->a:LH5/d;

    .line 43
    .line 44
    invoke-virtual {v10, v8}, LH5/a;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v10

    .line 48
    sub-long/2addr v6, v1

    .line 49
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 50
    .line 51
    .line 52
    move-result v11

    .line 53
    int-to-long v13, v11

    .line 54
    cmp-long v6, v6, v13

    .line 55
    .line 56
    if-gez v6, :cond_0

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_0
    const/4 v6, 0x0

    .line 60
    invoke-virtual {v0, v6, v10}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    add-int/lit8 v6, v6, 0x1

    .line 68
    .line 69
    int-to-long v6, v6

    .line 70
    add-long/2addr v3, v6

    .line 71
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 72
    .line 73
    .line 74
    move-result v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 75
    add-int/lit8 v6, v6, 0x1

    .line 76
    .line 77
    int-to-long v6, v6

    .line 78
    add-long/2addr v1, v6

    .line 79
    goto :goto_0

    .line 80
    :catchall_0
    move-exception v0

    .line 81
    :goto_1
    move-object v1, v12

    .line 82
    goto :goto_3

    .line 83
    :cond_1
    move-object v9, p0

    .line 84
    goto :goto_2

    .line 85
    :catchall_1
    move-exception v0

    .line 86
    move-object v9, p0

    .line 87
    goto :goto_1

    .line 88
    :goto_2
    invoke-virtual {v12}, LA3/a;->a()V

    .line 89
    .line 90
    .line 91
    return-wide v3

    .line 92
    :catchall_2
    move-exception v0

    .line 93
    move-object v9, p0

    .line 94
    :goto_3
    :try_start_3
    sget-object v2, Lt3/d;->c:LC3/n;

    .line 95
    .line 96
    const-string v3, "Error occurred while reading log file"

    .line 97
    .line 98
    invoke-interface {v2, v3, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 99
    .line 100
    .line 101
    if-eqz v1, :cond_2

    .line 102
    .line 103
    invoke-virtual {v1}, LA3/a;->a()V

    .line 104
    .line 105
    .line 106
    :cond_2
    const-wide/16 v0, -0x1

    .line 107
    .line 108
    return-wide v0

    .line 109
    :catchall_3
    move-exception v0

    .line 110
    if-eqz v1, :cond_3

    .line 111
    .line 112
    invoke-virtual {v1}, LA3/a;->a()V

    .line 113
    .line 114
    .line 115
    :cond_3
    throw v0
.end method
