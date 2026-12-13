.class public final Lio/sentry/android/sqlite/a;
.super Ljava/lang/Object;
.source "SQLiteSpanManager.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J)\u0010\u000c\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00082\u0006\u0010\t\u001a\u00020\u00042\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\n\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Lio/sentry/android/sqlite/a;",
        "",
        "Lio/sentry/O;",
        "hub",
        "",
        "databaseName",
        "<init>",
        "(Lio/sentry/O;Ljava/lang/String;)V",
        "T",
        "sql",
        "Lkotlin/Function0;",
        "operation",
        "a",
        "(Ljava/lang/String;LB6/a;)Ljava/lang/Object;",
        "Lio/sentry/O;",
        "b",
        "Ljava/lang/String;",
        "Lio/sentry/w2;",
        "c",
        "Lio/sentry/w2;",
        "stackTraceFactory",
        "sentry-android-sqlite_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lio/sentry/O;

.field public final b:Ljava/lang/String;

.field public final c:Lio/sentry/w2;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, Lio/sentry/android/sqlite/a;-><init>(Lio/sentry/O;Ljava/lang/String;ILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Lio/sentry/O;Ljava/lang/String;)V
    .locals 1

    const-string v0, "hub"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lio/sentry/android/sqlite/a;->a:Lio/sentry/O;

    .line 4
    iput-object p2, p0, Lio/sentry/android/sqlite/a;->b:Ljava/lang/String;

    .line 5
    new-instance p2, Lio/sentry/w2;

    invoke-interface {p1}, Lio/sentry/O;->v()Lio/sentry/q2;

    move-result-object p1

    invoke-direct {p2, p1}, Lio/sentry/w2;-><init>(Lio/sentry/q2;)V

    iput-object p2, p0, Lio/sentry/android/sqlite/a;->c:Lio/sentry/w2;

    .line 6
    invoke-static {}, Lio/sentry/f2;->c()Lio/sentry/f2;

    move-result-object p1

    const-string p2, "SQLite"

    invoke-virtual {p1, p2}, Lio/sentry/f2;->a(Ljava/lang/String;)V

    return-void
.end method

.method public synthetic constructor <init>(Lio/sentry/O;Ljava/lang/String;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    .line 7
    invoke-static {}, Lio/sentry/K;->a()Lio/sentry/K;

    move-result-object p1

    const-string p4, "getInstance()"

    invoke-static {p1, p4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    const/4 p2, 0x0

    .line 8
    :cond_1
    invoke-direct {p0, p1, p2}, Lio/sentry/android/sqlite/a;-><init>(Lio/sentry/O;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;LB6/a;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "LB6/a<",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "in-memory"

    .line 2
    .line 3
    const-string v1, "db.name"

    .line 4
    .line 5
    const-string v2, "sqlite"

    .line 6
    .line 7
    const-string v3, "call_stack"

    .line 8
    .line 9
    const-string v4, "blocked_main_thread"

    .line 10
    .line 11
    const-string v5, "auto.db.sqlite"

    .line 12
    .line 13
    const-string v6, "db.sql.query"

    .line 14
    .line 15
    const-string v7, "db.system"

    .line 16
    .line 17
    const-string v8, "sql"

    .line 18
    .line 19
    invoke-static {p1, v8}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v8, "operation"

    .line 23
    .line 24
    invoke-static {p2, v8}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v8, p0, Lio/sentry/android/sqlite/a;->a:Lio/sentry/O;

    .line 28
    .line 29
    invoke-interface {v8}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    invoke-virtual {v8}, Lio/sentry/q2;->getDateProvider()Lio/sentry/A1;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    invoke-interface {v8}, Lio/sentry/A1;->now()Lio/sentry/z1;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    const/4 v9, 0x0

    .line 42
    :try_start_0
    invoke-interface {p2}, LB6/a;->invoke()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    instance-of v10, p2, Landroid/database/CrossProcessCursor;

    .line 47
    .line 48
    if-eqz v10, :cond_0

    .line 49
    .line 50
    new-instance v10, Lio/sentry/android/sqlite/b;

    .line 51
    .line 52
    check-cast p2, Landroid/database/CrossProcessCursor;

    .line 53
    .line 54
    invoke-direct {v10, p2, p0, p1}, Lio/sentry/android/sqlite/b;-><init>(Landroid/database/CrossProcessCursor;Lio/sentry/android/sqlite/a;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-object v10

    .line 58
    :catchall_0
    move-exception p2

    .line 59
    move-object v10, v9

    .line 60
    goto :goto_5

    .line 61
    :cond_0
    iget-object v10, p0, Lio/sentry/android/sqlite/a;->a:Lio/sentry/O;

    .line 62
    .line 63
    invoke-interface {v10}, Lio/sentry/O;->i()Lio/sentry/a0;

    .line 64
    .line 65
    .line 66
    move-result-object v10

    .line 67
    if-eqz v10, :cond_1

    .line 68
    .line 69
    sget-object v11, Lio/sentry/e0;->SENTRY:Lio/sentry/e0;

    .line 70
    .line 71
    invoke-interface {v10, v6, p1, v8, v11}, Lio/sentry/a0;->i(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;)Lio/sentry/a0;

    .line 72
    .line 73
    .line 74
    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    goto :goto_0

    .line 76
    :cond_1
    move-object v10, v9

    .line 77
    :goto_0
    if-eqz v10, :cond_2

    .line 78
    .line 79
    :try_start_1
    invoke-interface {v10}, Lio/sentry/a0;->q()Lio/sentry/L2;

    .line 80
    .line 81
    .line 82
    move-result-object v11

    .line 83
    goto :goto_1

    .line 84
    :catchall_1
    move-exception p2

    .line 85
    goto :goto_5

    .line 86
    :cond_2
    move-object v11, v9

    .line 87
    :goto_1
    if-nez v11, :cond_3

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_3
    invoke-virtual {v11, v5}, Lio/sentry/L2;->m(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    :goto_2
    if-nez v10, :cond_4

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_4
    sget-object v11, Lio/sentry/P2;->OK:Lio/sentry/P2;

    .line 97
    .line 98
    invoke-interface {v10, v11}, Lio/sentry/a0;->a(Lio/sentry/P2;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 99
    .line 100
    .line 101
    :goto_3
    if-eqz v10, :cond_7

    .line 102
    .line 103
    iget-object p1, p0, Lio/sentry/android/sqlite/a;->a:Lio/sentry/O;

    .line 104
    .line 105
    invoke-interface {p1}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p1}, Lio/sentry/q2;->getMainThreadChecker()Lio/sentry/util/thread/a;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-interface {p1}, Lio/sentry/util/thread/a;->a()Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    invoke-interface {v10, v4, v5}, Lio/sentry/a0;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    if-eqz p1, :cond_5

    .line 125
    .line 126
    iget-object p1, p0, Lio/sentry/android/sqlite/a;->c:Lio/sentry/w2;

    .line 127
    .line 128
    invoke-virtual {p1}, Lio/sentry/w2;->c()Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-interface {v10, v3, p1}, Lio/sentry/a0;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_5
    iget-object p1, p0, Lio/sentry/android/sqlite/a;->b:Ljava/lang/String;

    .line 136
    .line 137
    if-eqz p1, :cond_6

    .line 138
    .line 139
    invoke-interface {v10, v7, v2}, Lio/sentry/a0;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    iget-object p1, p0, Lio/sentry/android/sqlite/a;->b:Ljava/lang/String;

    .line 143
    .line 144
    invoke-interface {v10, v1, p1}, Lio/sentry/a0;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_6
    invoke-interface {v10, v7, v0}, Lio/sentry/a0;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    :goto_4
    invoke-interface {v10}, Lio/sentry/a0;->j()V

    .line 152
    .line 153
    .line 154
    :cond_7
    return-object p2

    .line 155
    :goto_5
    :try_start_2
    iget-object v11, p0, Lio/sentry/android/sqlite/a;->a:Lio/sentry/O;

    .line 156
    .line 157
    invoke-interface {v11}, Lio/sentry/O;->i()Lio/sentry/a0;

    .line 158
    .line 159
    .line 160
    move-result-object v11

    .line 161
    if-eqz v11, :cond_8

    .line 162
    .line 163
    sget-object v12, Lio/sentry/e0;->SENTRY:Lio/sentry/e0;

    .line 164
    .line 165
    invoke-interface {v11, v6, p1, v8, v12}, Lio/sentry/a0;->i(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;)Lio/sentry/a0;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    move-object v10, p1

    .line 170
    goto :goto_6

    .line 171
    :catchall_2
    move-exception p1

    .line 172
    goto :goto_a

    .line 173
    :cond_8
    move-object v10, v9

    .line 174
    :goto_6
    if-eqz v10, :cond_9

    .line 175
    .line 176
    invoke-interface {v10}, Lio/sentry/a0;->q()Lio/sentry/L2;

    .line 177
    .line 178
    .line 179
    move-result-object v9

    .line 180
    :cond_9
    if-nez v9, :cond_a

    .line 181
    .line 182
    goto :goto_7

    .line 183
    :cond_a
    invoke-virtual {v9, v5}, Lio/sentry/L2;->m(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    :goto_7
    if-nez v10, :cond_b

    .line 187
    .line 188
    goto :goto_8

    .line 189
    :cond_b
    sget-object p1, Lio/sentry/P2;->INTERNAL_ERROR:Lio/sentry/P2;

    .line 190
    .line 191
    invoke-interface {v10, p1}, Lio/sentry/a0;->a(Lio/sentry/P2;)V

    .line 192
    .line 193
    .line 194
    :goto_8
    if-nez v10, :cond_c

    .line 195
    .line 196
    goto :goto_9

    .line 197
    :cond_c
    invoke-interface {v10, p2}, Lio/sentry/a0;->g(Ljava/lang/Throwable;)V

    .line 198
    .line 199
    .line 200
    :goto_9
    throw p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 201
    :goto_a
    if-eqz v10, :cond_f

    .line 202
    .line 203
    iget-object p2, p0, Lio/sentry/android/sqlite/a;->a:Lio/sentry/O;

    .line 204
    .line 205
    invoke-interface {p2}, Lio/sentry/O;->v()Lio/sentry/q2;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    invoke-virtual {p2}, Lio/sentry/q2;->getMainThreadChecker()Lio/sentry/util/thread/a;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    invoke-interface {p2}, Lio/sentry/util/thread/a;->a()Z

    .line 214
    .line 215
    .line 216
    move-result p2

    .line 217
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 218
    .line 219
    .line 220
    move-result-object v5

    .line 221
    invoke-interface {v10, v4, v5}, Lio/sentry/a0;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    if-eqz p2, :cond_d

    .line 225
    .line 226
    iget-object p2, p0, Lio/sentry/android/sqlite/a;->c:Lio/sentry/w2;

    .line 227
    .line 228
    invoke-virtual {p2}, Lio/sentry/w2;->c()Ljava/util/List;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    invoke-interface {v10, v3, p2}, Lio/sentry/a0;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    :cond_d
    iget-object p2, p0, Lio/sentry/android/sqlite/a;->b:Ljava/lang/String;

    .line 236
    .line 237
    if-eqz p2, :cond_e

    .line 238
    .line 239
    invoke-interface {v10, v7, v2}, Lio/sentry/a0;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    iget-object p2, p0, Lio/sentry/android/sqlite/a;->b:Ljava/lang/String;

    .line 243
    .line 244
    invoke-interface {v10, v1, p2}, Lio/sentry/a0;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    goto :goto_b

    .line 248
    :cond_e
    invoke-interface {v10, v7, v0}, Lio/sentry/a0;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    :goto_b
    invoke-interface {v10}, Lio/sentry/a0;->j()V

    .line 252
    .line 253
    .line 254
    :cond_f
    throw p1
.end method
