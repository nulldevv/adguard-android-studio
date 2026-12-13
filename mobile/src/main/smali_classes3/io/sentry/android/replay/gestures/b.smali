.class public final Lio/sentry/android/replay/gestures/b;
.super Ljava/lang/Object;
.source "ReplayGestureConverter.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/StabilityInferred;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/sentry/android/replay/gestures/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u000cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J%\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u000eRP\u0010\u0017\u001a>\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\u0008\u0012\u0004\u0012\u00020\u0012`\u00130\u000fj\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\u0008\u0012\u0004\u0012\u00020\u0012`\u0013`\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001a\u00a8\u0006\u001f"
    }
    d2 = {
        "Lio/sentry/android/replay/gestures/b;",
        "",
        "Lio/sentry/transport/p;",
        "dateProvider",
        "<init>",
        "(Lio/sentry/transport/p;)V",
        "Landroid/view/MotionEvent;",
        "event",
        "Lio/sentry/android/replay/s;",
        "recorderConfig",
        "",
        "Lio/sentry/rrweb/d;",
        "a",
        "(Landroid/view/MotionEvent;Lio/sentry/android/replay/s;)Ljava/util/List;",
        "Lio/sentry/transport/p;",
        "Ljava/util/LinkedHashMap;",
        "",
        "Ljava/util/ArrayList;",
        "Lio/sentry/rrweb/f$b;",
        "Lkotlin/collections/ArrayList;",
        "Lkotlin/collections/LinkedHashMap;",
        "b",
        "Ljava/util/LinkedHashMap;",
        "currentPositions",
        "",
        "c",
        "J",
        "touchMoveBaseline",
        "d",
        "lastCapturedMoveEvent",
        "e",
        "sentry-android-replay_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# static fields
.field public static final e:Lio/sentry/android/replay/gestures/b$a;

.field public static final f:I


# instance fields
.field public final a:Lio/sentry/transport/p;

.field public final b:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/Integer;",
            "Ljava/util/ArrayList<",
            "Lio/sentry/rrweb/f$b;",
            ">;>;"
        }
    .end annotation
.end field

.field public c:J

.field public d:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lio/sentry/android/replay/gestures/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lio/sentry/android/replay/gestures/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lio/sentry/android/replay/gestures/b;->e:Lio/sentry/android/replay/gestures/b$a;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lio/sentry/android/replay/gestures/b;->f:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lio/sentry/transport/p;)V
    .locals 1

    .line 1
    const-string v0, "dateProvider"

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
    iput-object p1, p0, Lio/sentry/android/replay/gestures/b;->a:Lio/sentry/transport/p;

    .line 10
    .line 11
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 12
    .line 13
    const/16 v0, 0xa

    .line 14
    .line 15
    invoke-direct {p1, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lio/sentry/android/replay/gestures/b;->b:Ljava/util/LinkedHashMap;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/MotionEvent;Lio/sentry/android/replay/s;)Ljava/util/List;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/MotionEvent;",
            "Lio/sentry/android/replay/s;",
            ")",
            "Ljava/util/List<",
            "Lio/sentry/rrweb/d;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "event"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "recorderConfig"

    .line 11
    .line 12
    move-object/from16 v3, p2

    .line 13
    .line 14
    invoke-static {v3, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v4, -0x1

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    if-eqz v2, :cond_c

    .line 25
    .line 26
    const/4 v7, 0x1

    .line 27
    if-eq v2, v7, :cond_a

    .line 28
    .line 29
    const/4 v8, 0x2

    .line 30
    if-eq v2, v8, :cond_1

    .line 31
    .line 32
    const/4 v7, 0x3

    .line 33
    if-eq v2, v7, :cond_0

    .line 34
    .line 35
    const/4 v7, 0x5

    .line 36
    if-eq v2, v7, :cond_c

    .line 37
    .line 38
    const/4 v7, 0x6

    .line 39
    if-eq v2, v7, :cond_a

    .line 40
    .line 41
    goto/16 :goto_5

    .line 42
    .line 43
    :cond_0
    iget-object v2, v0, Lio/sentry/android/replay/gestures/b;->b:Ljava/util/LinkedHashMap;

    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->clear()V

    .line 46
    .line 47
    .line 48
    new-instance v2, Lio/sentry/rrweb/e;

    .line 49
    .line 50
    invoke-direct {v2}, Lio/sentry/rrweb/e;-><init>()V

    .line 51
    .line 52
    .line 53
    iget-object v4, v0, Lio/sentry/android/replay/gestures/b;->a:Lio/sentry/transport/p;

    .line 54
    .line 55
    invoke-interface {v4}, Lio/sentry/transport/p;->a()J

    .line 56
    .line 57
    .line 58
    move-result-wide v6

    .line 59
    invoke-virtual {v2, v6, v7}, Lio/sentry/rrweb/b;->f(J)V

    .line 60
    .line 61
    .line 62
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    invoke-virtual/range {p2 .. p2}, Lio/sentry/android/replay/s;->e()F

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    mul-float/2addr v4, v6

    .line 71
    invoke-virtual {v2, v4}, Lio/sentry/rrweb/e;->u(F)V

    .line 72
    .line 73
    .line 74
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    invoke-virtual/range {p2 .. p2}, Lio/sentry/android/replay/s;->f()F

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    mul-float/2addr v1, v3

    .line 83
    invoke-virtual {v2, v1}, Lio/sentry/rrweb/e;->v(F)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v5}, Lio/sentry/rrweb/e;->q(I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2, v5}, Lio/sentry/rrweb/e;->s(I)V

    .line 90
    .line 91
    .line 92
    sget-object v1, Lio/sentry/rrweb/e$b;->TouchCancel:Lio/sentry/rrweb/e$b;

    .line 93
    .line 94
    invoke-virtual {v2, v1}, Lio/sentry/rrweb/e;->r(Lio/sentry/rrweb/e$b;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    goto/16 :goto_5

    .line 102
    .line 103
    :cond_1
    iget-object v2, v0, Lio/sentry/android/replay/gestures/b;->a:Lio/sentry/transport/p;

    .line 104
    .line 105
    invoke-interface {v2}, Lio/sentry/transport/p;->a()J

    .line 106
    .line 107
    .line 108
    move-result-wide v8

    .line 109
    iget-wide v10, v0, Lio/sentry/android/replay/gestures/b;->d:J

    .line 110
    .line 111
    const-wide/16 v12, 0x0

    .line 112
    .line 113
    cmp-long v2, v10, v12

    .line 114
    .line 115
    if-eqz v2, :cond_2

    .line 116
    .line 117
    const/16 v2, 0x32

    .line 118
    .line 119
    int-to-long v14, v2

    .line 120
    add-long/2addr v10, v14

    .line 121
    cmp-long v2, v10, v8

    .line 122
    .line 123
    if-lez v2, :cond_2

    .line 124
    .line 125
    return-object v6

    .line 126
    :cond_2
    iput-wide v8, v0, Lio/sentry/android/replay/gestures/b;->d:J

    .line 127
    .line 128
    iget-object v2, v0, Lio/sentry/android/replay/gestures/b;->b:Ljava/util/LinkedHashMap;

    .line 129
    .line 130
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    const-string v10, "currentPositions.keys"

    .line 135
    .line 136
    invoke-static {v2, v10}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 144
    .line 145
    .line 146
    move-result v10

    .line 147
    if-eqz v10, :cond_5

    .line 148
    .line 149
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v10

    .line 153
    check-cast v10, Ljava/lang/Integer;

    .line 154
    .line 155
    const-string v11, "pId"

    .line 156
    .line 157
    invoke-static {v10, v11}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 161
    .line 162
    .line 163
    move-result v11

    .line 164
    invoke-virtual {v1, v11}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 165
    .line 166
    .line 167
    move-result v11

    .line 168
    if-ne v11, v4, :cond_3

    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_3
    iget-wide v14, v0, Lio/sentry/android/replay/gestures/b;->c:J

    .line 172
    .line 173
    cmp-long v14, v14, v12

    .line 174
    .line 175
    if-nez v14, :cond_4

    .line 176
    .line 177
    iput-wide v8, v0, Lio/sentry/android/replay/gestures/b;->c:J

    .line 178
    .line 179
    :cond_4
    iget-object v14, v0, Lio/sentry/android/replay/gestures/b;->b:Ljava/util/LinkedHashMap;

    .line 180
    .line 181
    invoke-virtual {v14, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v10

    .line 185
    invoke-static {v10}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    check-cast v10, Ljava/util/Collection;

    .line 189
    .line 190
    new-instance v14, Lio/sentry/rrweb/f$b;

    .line 191
    .line 192
    invoke-direct {v14}, Lio/sentry/rrweb/f$b;-><init>()V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1, v11}, Landroid/view/MotionEvent;->getX(I)F

    .line 196
    .line 197
    .line 198
    move-result v15

    .line 199
    invoke-virtual/range {p2 .. p2}, Lio/sentry/android/replay/s;->e()F

    .line 200
    .line 201
    .line 202
    move-result v16

    .line 203
    mul-float v15, v15, v16

    .line 204
    .line 205
    invoke-virtual {v14, v15}, Lio/sentry/rrweb/f$b;->i(F)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v1, v11}, Landroid/view/MotionEvent;->getY(I)F

    .line 209
    .line 210
    .line 211
    move-result v11

    .line 212
    invoke-virtual/range {p2 .. p2}, Lio/sentry/android/replay/s;->f()F

    .line 213
    .line 214
    .line 215
    move-result v15

    .line 216
    mul-float/2addr v11, v15

    .line 217
    invoke-virtual {v14, v11}, Lio/sentry/rrweb/f$b;->j(F)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v14, v5}, Lio/sentry/rrweb/f$b;->f(I)V

    .line 221
    .line 222
    .line 223
    iget-wide v5, v0, Lio/sentry/android/replay/gestures/b;->c:J

    .line 224
    .line 225
    sub-long v5, v8, v5

    .line 226
    .line 227
    invoke-virtual {v14, v5, v6}, Lio/sentry/rrweb/f$b;->g(J)V

    .line 228
    .line 229
    .line 230
    invoke-interface {v10, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    :goto_1
    const/4 v5, 0x0

    .line 234
    const/4 v6, 0x0

    .line 235
    goto :goto_0

    .line 236
    :cond_5
    iget-wide v1, v0, Lio/sentry/android/replay/gestures/b;->c:J

    .line 237
    .line 238
    sub-long v1, v8, v1

    .line 239
    .line 240
    const-wide/16 v3, 0x1f4

    .line 241
    .line 242
    cmp-long v3, v1, v3

    .line 243
    .line 244
    if-lez v3, :cond_9

    .line 245
    .line 246
    new-instance v6, Ljava/util/ArrayList;

    .line 247
    .line 248
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 249
    .line 250
    .line 251
    iget-object v3, v0, Lio/sentry/android/replay/gestures/b;->b:Ljava/util/LinkedHashMap;

    .line 252
    .line 253
    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 258
    .line 259
    .line 260
    move-result-object v3

    .line 261
    :cond_6
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    if-eqz v4, :cond_8

    .line 266
    .line 267
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    check-cast v4, Ljava/util/Map$Entry;

    .line 272
    .line 273
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    check-cast v5, Ljava/lang/Number;

    .line 278
    .line 279
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 280
    .line 281
    .line 282
    move-result v5

    .line 283
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v4

    .line 287
    check-cast v4, Ljava/util/ArrayList;

    .line 288
    .line 289
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 290
    .line 291
    .line 292
    move-result v10

    .line 293
    xor-int/2addr v10, v7

    .line 294
    if-eqz v10, :cond_6

    .line 295
    .line 296
    new-instance v10, Lio/sentry/rrweb/f;

    .line 297
    .line 298
    invoke-direct {v10}, Lio/sentry/rrweb/f;-><init>()V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v10, v8, v9}, Lio/sentry/rrweb/b;->f(J)V

    .line 302
    .line 303
    .line 304
    new-instance v11, Ljava/util/ArrayList;

    .line 305
    .line 306
    const/16 v14, 0xa

    .line 307
    .line 308
    invoke-static {v4, v14}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 309
    .line 310
    .line 311
    move-result v14

    .line 312
    invoke-direct {v11, v14}, Ljava/util/ArrayList;-><init>(I)V

    .line 313
    .line 314
    .line 315
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 316
    .line 317
    .line 318
    move-result-object v4

    .line 319
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 320
    .line 321
    .line 322
    move-result v14

    .line 323
    if-eqz v14, :cond_7

    .line 324
    .line 325
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v14

    .line 329
    check-cast v14, Lio/sentry/rrweb/f$b;

    .line 330
    .line 331
    invoke-virtual {v14}, Lio/sentry/rrweb/f$b;->e()J

    .line 332
    .line 333
    .line 334
    move-result-wide v15

    .line 335
    move-wide/from16 v17, v8

    .line 336
    .line 337
    sub-long v7, v15, v1

    .line 338
    .line 339
    invoke-virtual {v14, v7, v8}, Lio/sentry/rrweb/f$b;->g(J)V

    .line 340
    .line 341
    .line 342
    invoke-interface {v11, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    move-wide/from16 v8, v17

    .line 346
    .line 347
    const/4 v7, 0x1

    .line 348
    goto :goto_3

    .line 349
    :cond_7
    move-wide/from16 v17, v8

    .line 350
    .line 351
    invoke-virtual {v10, v11}, Lio/sentry/rrweb/f;->n(Ljava/util/List;)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v10, v5}, Lio/sentry/rrweb/f;->m(I)V

    .line 355
    .line 356
    .line 357
    invoke-interface {v6, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    iget-object v4, v0, Lio/sentry/android/replay/gestures/b;->b:Ljava/util/LinkedHashMap;

    .line 361
    .line 362
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 363
    .line 364
    .line 365
    move-result-object v5

    .line 366
    invoke-virtual {v4, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v4

    .line 370
    invoke-static {v4}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    check-cast v4, Ljava/util/ArrayList;

    .line 374
    .line 375
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 376
    .line 377
    .line 378
    const/4 v7, 0x1

    .line 379
    goto :goto_2

    .line 380
    :cond_8
    iput-wide v12, v0, Lio/sentry/android/replay/gestures/b;->c:J

    .line 381
    .line 382
    goto :goto_4

    .line 383
    :cond_9
    const/4 v6, 0x0

    .line 384
    :goto_4
    return-object v6

    .line 385
    :cond_a
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 386
    .line 387
    .line 388
    move-result v2

    .line 389
    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 390
    .line 391
    .line 392
    move-result v2

    .line 393
    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 394
    .line 395
    .line 396
    move-result v5

    .line 397
    if-ne v5, v4, :cond_b

    .line 398
    .line 399
    const/4 v4, 0x0

    .line 400
    return-object v4

    .line 401
    :cond_b
    iget-object v4, v0, Lio/sentry/android/replay/gestures/b;->b:Ljava/util/LinkedHashMap;

    .line 402
    .line 403
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 404
    .line 405
    .line 406
    move-result-object v6

    .line 407
    invoke-virtual {v4, v6}, Ljava/util/AbstractMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    new-instance v4, Lio/sentry/rrweb/e;

    .line 411
    .line 412
    invoke-direct {v4}, Lio/sentry/rrweb/e;-><init>()V

    .line 413
    .line 414
    .line 415
    iget-object v6, v0, Lio/sentry/android/replay/gestures/b;->a:Lio/sentry/transport/p;

    .line 416
    .line 417
    invoke-interface {v6}, Lio/sentry/transport/p;->a()J

    .line 418
    .line 419
    .line 420
    move-result-wide v6

    .line 421
    invoke-virtual {v4, v6, v7}, Lio/sentry/rrweb/b;->f(J)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->getX(I)F

    .line 425
    .line 426
    .line 427
    move-result v6

    .line 428
    invoke-virtual/range {p2 .. p2}, Lio/sentry/android/replay/s;->e()F

    .line 429
    .line 430
    .line 431
    move-result v7

    .line 432
    mul-float/2addr v6, v7

    .line 433
    invoke-virtual {v4, v6}, Lio/sentry/rrweb/e;->u(F)V

    .line 434
    .line 435
    .line 436
    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->getY(I)F

    .line 437
    .line 438
    .line 439
    move-result v1

    .line 440
    invoke-virtual/range {p2 .. p2}, Lio/sentry/android/replay/s;->f()F

    .line 441
    .line 442
    .line 443
    move-result v3

    .line 444
    mul-float/2addr v1, v3

    .line 445
    invoke-virtual {v4, v1}, Lio/sentry/rrweb/e;->v(F)V

    .line 446
    .line 447
    .line 448
    const/4 v1, 0x0

    .line 449
    invoke-virtual {v4, v1}, Lio/sentry/rrweb/e;->q(I)V

    .line 450
    .line 451
    .line 452
    invoke-virtual {v4, v2}, Lio/sentry/rrweb/e;->s(I)V

    .line 453
    .line 454
    .line 455
    sget-object v1, Lio/sentry/rrweb/e$b;->TouchEnd:Lio/sentry/rrweb/e$b;

    .line 456
    .line 457
    invoke-virtual {v4, v1}, Lio/sentry/rrweb/e;->r(Lio/sentry/rrweb/e$b;)V

    .line 458
    .line 459
    .line 460
    invoke-static {v4}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 461
    .line 462
    .line 463
    move-result-object v6

    .line 464
    goto :goto_5

    .line 465
    :cond_c
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 466
    .line 467
    .line 468
    move-result v2

    .line 469
    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 470
    .line 471
    .line 472
    move-result v2

    .line 473
    invoke-virtual {v1, v2}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 474
    .line 475
    .line 476
    move-result v5

    .line 477
    if-ne v5, v4, :cond_d

    .line 478
    .line 479
    const/4 v4, 0x0

    .line 480
    return-object v4

    .line 481
    :cond_d
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    iget-object v6, v0, Lio/sentry/android/replay/gestures/b;->b:Ljava/util/LinkedHashMap;

    .line 486
    .line 487
    new-instance v7, Ljava/util/ArrayList;

    .line 488
    .line 489
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 490
    .line 491
    .line 492
    invoke-interface {v6, v4, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    new-instance v4, Lio/sentry/rrweb/e;

    .line 496
    .line 497
    invoke-direct {v4}, Lio/sentry/rrweb/e;-><init>()V

    .line 498
    .line 499
    .line 500
    iget-object v6, v0, Lio/sentry/android/replay/gestures/b;->a:Lio/sentry/transport/p;

    .line 501
    .line 502
    invoke-interface {v6}, Lio/sentry/transport/p;->a()J

    .line 503
    .line 504
    .line 505
    move-result-wide v6

    .line 506
    invoke-virtual {v4, v6, v7}, Lio/sentry/rrweb/b;->f(J)V

    .line 507
    .line 508
    .line 509
    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->getX(I)F

    .line 510
    .line 511
    .line 512
    move-result v6

    .line 513
    invoke-virtual/range {p2 .. p2}, Lio/sentry/android/replay/s;->e()F

    .line 514
    .line 515
    .line 516
    move-result v7

    .line 517
    mul-float/2addr v6, v7

    .line 518
    invoke-virtual {v4, v6}, Lio/sentry/rrweb/e;->u(F)V

    .line 519
    .line 520
    .line 521
    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->getY(I)F

    .line 522
    .line 523
    .line 524
    move-result v1

    .line 525
    invoke-virtual/range {p2 .. p2}, Lio/sentry/android/replay/s;->f()F

    .line 526
    .line 527
    .line 528
    move-result v3

    .line 529
    mul-float/2addr v1, v3

    .line 530
    invoke-virtual {v4, v1}, Lio/sentry/rrweb/e;->v(F)V

    .line 531
    .line 532
    .line 533
    const/4 v1, 0x0

    .line 534
    invoke-virtual {v4, v1}, Lio/sentry/rrweb/e;->q(I)V

    .line 535
    .line 536
    .line 537
    invoke-virtual {v4, v2}, Lio/sentry/rrweb/e;->s(I)V

    .line 538
    .line 539
    .line 540
    sget-object v1, Lio/sentry/rrweb/e$b;->TouchStart:Lio/sentry/rrweb/e$b;

    .line 541
    .line 542
    invoke-virtual {v4, v1}, Lio/sentry/rrweb/e;->r(Lio/sentry/rrweb/e$b;)V

    .line 543
    .line 544
    .line 545
    invoke-static {v4}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 546
    .line 547
    .line 548
    move-result-object v6

    .line 549
    :goto_5
    return-object v6
.end method
