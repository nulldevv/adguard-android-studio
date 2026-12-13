.class public final Lio/sentry/android/replay/viewhierarchy/a;
.super Ljava/lang/Object;
.source "ComposeViewHierarchyNode.kt"


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x1a
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J#\u0010\u0012\u001a\u00020\n*\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J;\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\r2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J+\u0010\u001c\u001a\u00020\u001b*\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u001f\u00a8\u0006!"
    }
    d2 = {
        "Lio/sentry/android/replay/viewhierarchy/a;",
        "",
        "<init>",
        "()V",
        "Landroid/view/View;",
        "view",
        "Lio/sentry/android/replay/viewhierarchy/b;",
        "parent",
        "Lio/sentry/q2;",
        "options",
        "",
        "b",
        "(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/b;Lio/sentry/q2;)Z",
        "Landroidx/compose/ui/node/LayoutNode;",
        "isImage",
        "",
        "c",
        "(Landroidx/compose/ui/node/LayoutNode;Z)Ljava/lang/String;",
        "d",
        "(Landroidx/compose/ui/node/LayoutNode;ZLio/sentry/q2;)Z",
        "node",
        "",
        "distance",
        "isComposeRoot",
        "a",
        "(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/b;IZLio/sentry/q2;)Lio/sentry/android/replay/viewhierarchy/b;",
        "parentNode",
        "Le7/E;",
        "e",
        "(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/b;ZLio/sentry/q2;)V",
        "Landroidx/compose/ui/layout/LayoutCoordinates;",
        "Landroidx/compose/ui/layout/LayoutCoordinates;",
        "_rootCoordinates",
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
.field public static final a:Lio/sentry/android/replay/viewhierarchy/a;

.field public static b:Landroidx/compose/ui/layout/LayoutCoordinates;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/android/replay/viewhierarchy/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/android/replay/viewhierarchy/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lio/sentry/android/replay/viewhierarchy/a;->a:Lio/sentry/android/replay/viewhierarchy/a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/b;IZLio/sentry/q2;)Lio/sentry/android/replay/viewhierarchy/b;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v12, p2

    .line 6
    .line 7
    move-object/from16 v2, p5

    .line 8
    .line 9
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/node/LayoutNode;->isPlaced()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const/4 v4, 0x0

    .line 14
    if-eqz v3, :cond_15

    .line 15
    .line 16
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/node/LayoutNode;->isAttached()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_15

    .line 21
    .line 22
    if-eqz p4, :cond_0

    .line 23
    .line 24
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/node/LayoutNode;->getCoordinates()Landroidx/compose/ui/layout/LayoutCoordinates;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-static {v3}, Landroidx/compose/ui/layout/LayoutCoordinatesKt;->findRootCoordinates(Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/layout/LayoutCoordinates;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    sput-object v3, Lio/sentry/android/replay/viewhierarchy/a;->b:Landroidx/compose/ui/layout/LayoutCoordinates;

    .line 33
    .line 34
    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/node/LayoutNode;->getCollapsedSemantics$ui_release()Landroidx/compose/ui/semantics/SemanticsConfiguration;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/node/LayoutNode;->getCoordinates()Landroidx/compose/ui/layout/LayoutCoordinates;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    sget-object v6, Lio/sentry/android/replay/viewhierarchy/a;->b:Landroidx/compose/ui/layout/LayoutCoordinates;

    .line 43
    .line 44
    invoke-static {v5, v6}, Lio/sentry/android/replay/util/j;->a(Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/layout/LayoutCoordinates;)Landroid/graphics/Rect;

    .line 45
    .line 46
    .line 47
    move-result-object v15

    .line 48
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui_release()Landroidx/compose/ui/node/NodeCoordinator;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    invoke-virtual {v5}, Landroidx/compose/ui/node/NodeCoordinator;->isTransparent()Z

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    const/4 v6, 0x0

    .line 57
    const/4 v7, 0x1

    .line 58
    if-nez v5, :cond_2

    .line 59
    .line 60
    if-eqz v3, :cond_1

    .line 61
    .line 62
    sget-object v5, Landroidx/compose/ui/semantics/SemanticsProperties;->INSTANCE:Landroidx/compose/ui/semantics/SemanticsProperties;

    .line 63
    .line 64
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/SemanticsProperties;->getInvisibleToUser()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-virtual {v3, v5}, Landroidx/compose/ui/semantics/SemanticsConfiguration;->contains(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-nez v5, :cond_2

    .line 73
    .line 74
    :cond_1
    invoke-virtual {v15}, Landroid/graphics/Rect;->height()I

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-lez v5, :cond_2

    .line 79
    .line 80
    invoke-virtual {v15}, Landroid/graphics/Rect;->width()I

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-lez v5, :cond_2

    .line 85
    .line 86
    move/from16 v16, v7

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    move/from16 v16, v6

    .line 90
    .line 91
    :goto_0
    if-eqz v3, :cond_3

    .line 92
    .line 93
    sget-object v5, Landroidx/compose/ui/semantics/SemanticsActions;->INSTANCE:Landroidx/compose/ui/semantics/SemanticsActions;

    .line 94
    .line 95
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/SemanticsActions;->getSetText()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    invoke-virtual {v3, v5}, Landroidx/compose/ui/semantics/SemanticsConfiguration;->contains(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-ne v5, v7, :cond_3

    .line 104
    .line 105
    move v5, v7

    .line 106
    goto :goto_1

    .line 107
    :cond_3
    move v5, v6

    .line 108
    :goto_1
    const/4 v8, 0x0

    .line 109
    if-eqz v3, :cond_4

    .line 110
    .line 111
    sget-object v9, Landroidx/compose/ui/semantics/SemanticsProperties;->INSTANCE:Landroidx/compose/ui/semantics/SemanticsProperties;

    .line 112
    .line 113
    invoke-virtual {v9}, Landroidx/compose/ui/semantics/SemanticsProperties;->getText()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    invoke-virtual {v3, v9}, Landroidx/compose/ui/semantics/SemanticsConfiguration;->contains(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Z

    .line 118
    .line 119
    .line 120
    move-result v9

    .line 121
    if-ne v9, v7, :cond_4

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_4
    if-eqz v5, :cond_d

    .line 125
    .line 126
    :goto_2
    if-eqz v16, :cond_5

    .line 127
    .line 128
    invoke-virtual {v0, v1, v6, v2}, Lio/sentry/android/replay/viewhierarchy/a;->d(Landroidx/compose/ui/node/LayoutNode;ZLio/sentry/q2;)Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-eqz v2, :cond_5

    .line 133
    .line 134
    move v13, v7

    .line 135
    goto :goto_3

    .line 136
    :cond_5
    move v13, v6

    .line 137
    :goto_3
    if-eqz v12, :cond_6

    .line 138
    .line 139
    invoke-virtual {v12, v7}, Lio/sentry/android/replay/viewhierarchy/b;->g(Z)V

    .line 140
    .line 141
    .line 142
    :cond_6
    new-instance v2, Ljava/util/ArrayList;

    .line 143
    .line 144
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 145
    .line 146
    .line 147
    if-eqz v3, :cond_7

    .line 148
    .line 149
    sget-object v6, Landroidx/compose/ui/semantics/SemanticsActions;->INSTANCE:Landroidx/compose/ui/semantics/SemanticsActions;

    .line 150
    .line 151
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/SemanticsActions;->getGetTextLayoutResult()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    invoke-static {v3, v6}, Landroidx/compose/ui/semantics/SemanticsConfigurationKt;->getOrNull(Landroidx/compose/ui/semantics/SemanticsConfiguration;Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    check-cast v3, Landroidx/compose/ui/semantics/AccessibilityAction;

    .line 160
    .line 161
    if-eqz v3, :cond_7

    .line 162
    .line 163
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/AccessibilityAction;->getAction()Lkotlin/Function;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 168
    .line 169
    if-eqz v3, :cond_7

    .line 170
    .line 171
    invoke-interface {v3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    check-cast v3, Ljava/lang/Boolean;

    .line 176
    .line 177
    :cond_7
    invoke-static/range {p1 .. p1}, Lio/sentry/android/replay/util/j;->c(Landroidx/compose/ui/node/LayoutNode;)Lio/sentry/android/replay/util/n;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    invoke-virtual {v3}, Lio/sentry/android/replay/util/n;->a()Landroidx/compose/ui/graphics/Color;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    invoke-virtual {v3}, Lio/sentry/android/replay/util/n;->b()Z

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    invoke-static {v2}, Lf7/q;->n0(Ljava/util/List;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    check-cast v9, Landroidx/compose/ui/text/TextLayoutResult;

    .line 194
    .line 195
    if-eqz v9, :cond_8

    .line 196
    .line 197
    invoke-virtual {v9}, Landroidx/compose/ui/text/TextLayoutResult;->getLayoutInput()Landroidx/compose/ui/text/TextLayoutInput;

    .line 198
    .line 199
    .line 200
    move-result-object v9

    .line 201
    if-eqz v9, :cond_8

    .line 202
    .line 203
    invoke-virtual {v9}, Landroidx/compose/ui/text/TextLayoutInput;->getStyle()Landroidx/compose/ui/text/TextStyle;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    if-eqz v9, :cond_8

    .line 208
    .line 209
    invoke-virtual {v9}, Landroidx/compose/ui/text/TextStyle;->getColor-0d7_KjU()J

    .line 210
    .line 211
    .line 212
    move-result-wide v9

    .line 213
    invoke-static {v9, v10}, Landroidx/compose/ui/graphics/Color;->box-impl(J)Landroidx/compose/ui/graphics/Color;

    .line 214
    .line 215
    .line 216
    move-result-object v9

    .line 217
    goto :goto_4

    .line 218
    :cond_8
    move-object v9, v4

    .line 219
    :goto_4
    if-eqz v9, :cond_9

    .line 220
    .line 221
    invoke-virtual {v9}, Landroidx/compose/ui/graphics/Color;->unbox-impl()J

    .line 222
    .line 223
    .line 224
    move-result-wide v10

    .line 225
    sget-object v14, Landroidx/compose/ui/graphics/Color;->Companion:Landroidx/compose/ui/graphics/Color$Companion;

    .line 226
    .line 227
    invoke-virtual {v14}, Landroidx/compose/ui/graphics/Color$Companion;->getUnspecified-0d7_KjU()J

    .line 228
    .line 229
    .line 230
    move-result-wide v17

    .line 231
    cmp-long v10, v10, v17

    .line 232
    .line 233
    if-nez v10, :cond_9

    .line 234
    .line 235
    goto :goto_5

    .line 236
    :cond_9
    move-object v6, v9

    .line 237
    :goto_5
    new-instance v19, Lio/sentry/android/replay/viewhierarchy/b$d;

    .line 238
    .line 239
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 240
    .line 241
    .line 242
    move-result v9

    .line 243
    xor-int/2addr v7, v9

    .line 244
    if-eqz v7, :cond_a

    .line 245
    .line 246
    if-nez v5, :cond_a

    .line 247
    .line 248
    new-instance v5, Lio/sentry/android/replay/util/b;

    .line 249
    .line 250
    invoke-static {v2}, Lf7/q;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    check-cast v2, Landroidx/compose/ui/text/TextLayoutResult;

    .line 255
    .line 256
    invoke-direct {v5, v2, v3}, Lio/sentry/android/replay/util/b;-><init>(Landroidx/compose/ui/text/TextLayoutResult;Z)V

    .line 257
    .line 258
    .line 259
    move-object v2, v5

    .line 260
    goto :goto_6

    .line 261
    :cond_a
    move-object v2, v4

    .line 262
    :goto_6
    if-eqz v6, :cond_b

    .line 263
    .line 264
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/Color;->unbox-impl()J

    .line 265
    .line 266
    .line 267
    move-result-wide v3

    .line 268
    invoke-static {v3, v4}, Landroidx/compose/ui/graphics/ColorKt;->toArgb-8_81llA(J)I

    .line 269
    .line 270
    .line 271
    move-result v3

    .line 272
    invoke-static {v3}, Lio/sentry/android/replay/util/p;->e(I)I

    .line 273
    .line 274
    .line 275
    move-result v3

    .line 276
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    goto :goto_7

    .line 281
    :cond_b
    move-object v3, v4

    .line 282
    :goto_7
    iget v4, v15, Landroid/graphics/Rect;->left:I

    .line 283
    .line 284
    int-to-float v6, v4

    .line 285
    iget v4, v15, Landroid/graphics/Rect;->top:I

    .line 286
    .line 287
    int-to-float v7, v4

    .line 288
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/node/LayoutNode;->getWidth()I

    .line 289
    .line 290
    .line 291
    move-result v9

    .line 292
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/node/LayoutNode;->getHeight()I

    .line 293
    .line 294
    .line 295
    move-result v10

    .line 296
    if-eqz v12, :cond_c

    .line 297
    .line 298
    invoke-virtual/range {p2 .. p2}, Lio/sentry/android/replay/viewhierarchy/b;->a()F

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    move v11, v1

    .line 303
    goto :goto_8

    .line 304
    :cond_c
    move v11, v8

    .line 305
    :goto_8
    const/16 v17, 0xc

    .line 306
    .line 307
    const/16 v18, 0x0

    .line 308
    .line 309
    const/4 v4, 0x0

    .line 310
    const/4 v5, 0x0

    .line 311
    const/4 v14, 0x1

    .line 312
    move-object/from16 v1, v19

    .line 313
    .line 314
    move v8, v9

    .line 315
    move v9, v10

    .line 316
    move v10, v11

    .line 317
    move/from16 v11, p3

    .line 318
    .line 319
    move-object/from16 v12, p2

    .line 320
    .line 321
    move-object/from16 p4, v15

    .line 322
    .line 323
    move/from16 v15, v16

    .line 324
    .line 325
    move-object/from16 v16, p4

    .line 326
    .line 327
    invoke-direct/range {v1 .. v18}, Lio/sentry/android/replay/viewhierarchy/b$d;-><init>(Lio/sentry/android/replay/util/o;Ljava/lang/Integer;IIFFIIFILio/sentry/android/replay/viewhierarchy/b;ZZZLandroid/graphics/Rect;ILkotlin/jvm/internal/h;)V

    .line 328
    .line 329
    .line 330
    goto/16 :goto_d

    .line 331
    .line 332
    :cond_d
    move-object/from16 p4, v15

    .line 333
    .line 334
    invoke-static/range {p1 .. p1}, Lio/sentry/android/replay/util/j;->b(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/graphics/painter/Painter;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    if-eqz v3, :cond_12

    .line 339
    .line 340
    if-eqz v16, :cond_e

    .line 341
    .line 342
    invoke-virtual {v0, v1, v7, v2}, Lio/sentry/android/replay/viewhierarchy/a;->d(Landroidx/compose/ui/node/LayoutNode;ZLio/sentry/q2;)Z

    .line 343
    .line 344
    .line 345
    move-result v2

    .line 346
    if-eqz v2, :cond_e

    .line 347
    .line 348
    move v2, v7

    .line 349
    goto :goto_9

    .line 350
    :cond_e
    move v2, v6

    .line 351
    :goto_9
    if-eqz v12, :cond_f

    .line 352
    .line 353
    invoke-virtual {v12, v7}, Lio/sentry/android/replay/viewhierarchy/b;->g(Z)V

    .line 354
    .line 355
    .line 356
    :cond_f
    move-object/from16 v13, p4

    .line 357
    .line 358
    iget v4, v13, Landroid/graphics/Rect;->left:I

    .line 359
    .line 360
    int-to-float v4, v4

    .line 361
    iget v5, v13, Landroid/graphics/Rect;->top:I

    .line 362
    .line 363
    int-to-float v5, v5

    .line 364
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/node/LayoutNode;->getWidth()I

    .line 365
    .line 366
    .line 367
    move-result v9

    .line 368
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/node/LayoutNode;->getHeight()I

    .line 369
    .line 370
    .line 371
    move-result v10

    .line 372
    if-eqz v12, :cond_10

    .line 373
    .line 374
    invoke-virtual/range {p2 .. p2}, Lio/sentry/android/replay/viewhierarchy/b;->a()F

    .line 375
    .line 376
    .line 377
    move-result v1

    .line 378
    move v8, v1

    .line 379
    :cond_10
    if-eqz v2, :cond_11

    .line 380
    .line 381
    invoke-static {v3}, Lio/sentry/android/replay/util/j;->d(Landroidx/compose/ui/graphics/painter/Painter;)Z

    .line 382
    .line 383
    .line 384
    move-result v1

    .line 385
    if-eqz v1, :cond_11

    .line 386
    .line 387
    move v11, v7

    .line 388
    goto :goto_a

    .line 389
    :cond_11
    move v11, v6

    .line 390
    :goto_a
    new-instance v19, Lio/sentry/android/replay/viewhierarchy/b$c;

    .line 391
    .line 392
    const/4 v14, 0x1

    .line 393
    move-object/from16 v1, v19

    .line 394
    .line 395
    move v2, v4

    .line 396
    move v3, v5

    .line 397
    move v4, v9

    .line 398
    move v5, v10

    .line 399
    move v6, v8

    .line 400
    move/from16 v7, p3

    .line 401
    .line 402
    move-object/from16 v8, p2

    .line 403
    .line 404
    move v9, v11

    .line 405
    move v10, v14

    .line 406
    move/from16 v11, v16

    .line 407
    .line 408
    move-object v12, v13

    .line 409
    invoke-direct/range {v1 .. v12}, Lio/sentry/android/replay/viewhierarchy/b$c;-><init>(FFIIFILio/sentry/android/replay/viewhierarchy/b;ZZZLandroid/graphics/Rect;)V

    .line 410
    .line 411
    .line 412
    goto :goto_d

    .line 413
    :cond_12
    move-object/from16 v13, p4

    .line 414
    .line 415
    if-eqz v16, :cond_13

    .line 416
    .line 417
    invoke-virtual {v0, v1, v6, v2}, Lio/sentry/android/replay/viewhierarchy/a;->d(Landroidx/compose/ui/node/LayoutNode;ZLio/sentry/q2;)Z

    .line 418
    .line 419
    .line 420
    move-result v2

    .line 421
    if-eqz v2, :cond_13

    .line 422
    .line 423
    move v9, v7

    .line 424
    goto :goto_b

    .line 425
    :cond_13
    move v9, v6

    .line 426
    :goto_b
    new-instance v19, Lio/sentry/android/replay/viewhierarchy/b$b;

    .line 427
    .line 428
    iget v2, v13, Landroid/graphics/Rect;->left:I

    .line 429
    .line 430
    int-to-float v2, v2

    .line 431
    iget v3, v13, Landroid/graphics/Rect;->top:I

    .line 432
    .line 433
    int-to-float v3, v3

    .line 434
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/node/LayoutNode;->getWidth()I

    .line 435
    .line 436
    .line 437
    move-result v4

    .line 438
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/node/LayoutNode;->getHeight()I

    .line 439
    .line 440
    .line 441
    move-result v5

    .line 442
    if-eqz v12, :cond_14

    .line 443
    .line 444
    invoke-virtual/range {p2 .. p2}, Lio/sentry/android/replay/viewhierarchy/b;->a()F

    .line 445
    .line 446
    .line 447
    move-result v1

    .line 448
    move v6, v1

    .line 449
    goto :goto_c

    .line 450
    :cond_14
    move v6, v8

    .line 451
    :goto_c
    const/4 v10, 0x0

    .line 452
    move-object/from16 v1, v19

    .line 453
    .line 454
    move/from16 v7, p3

    .line 455
    .line 456
    move-object/from16 v8, p2

    .line 457
    .line 458
    move/from16 v11, v16

    .line 459
    .line 460
    move-object v12, v13

    .line 461
    invoke-direct/range {v1 .. v12}, Lio/sentry/android/replay/viewhierarchy/b$b;-><init>(FFIIFILio/sentry/android/replay/viewhierarchy/b;ZZZLandroid/graphics/Rect;)V

    .line 462
    .line 463
    .line 464
    :goto_d
    return-object v19

    .line 465
    :cond_15
    return-object v4
.end method

.method public final b(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/b;Lio/sentry/q2;)Z
    .locals 5

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "options"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "view::class.java.name"

    .line 20
    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "AndroidComposeView"

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x2

    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-static {v0, v1, v2, v3, v4}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    return v2

    .line 36
    :cond_0
    if-nez p2, :cond_1

    .line 37
    .line 38
    return v2

    .line 39
    :cond_1
    :try_start_0
    instance-of v0, p1, Landroidx/compose/ui/node/Owner;

    .line 40
    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    move-object v4, p1

    .line 44
    check-cast v4, Landroidx/compose/ui/node/Owner;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    :goto_0
    if-eqz v4, :cond_4

    .line 50
    .line 51
    invoke-interface {v4}, Landroidx/compose/ui/node/Owner;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-nez p1, :cond_3

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    const/4 v0, 0x1

    .line 59
    invoke-virtual {p0, p1, p2, v0, p3}, Lio/sentry/android/replay/viewhierarchy/a;->e(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/b;ZLio/sentry/q2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    .line 62
    return v0

    .line 63
    :cond_4
    :goto_1
    return v2

    .line 64
    :goto_2
    invoke-virtual {p3}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    sget-object p3, Lio/sentry/h2;->ERROR:Lio/sentry/h2;

    .line 69
    .line 70
    const-string v0, "Error traversing Compose tree. Most likely you\'re using an unsupported version of\nandroidx.compose.ui:ui. The minimum supported version is 1.5.0. If it\'s a newer\nversion, please open a github issue with the version you\'re using, so we can add\nsupport for it."

    .line 71
    .line 72
    new-array v1, v2, [Ljava/lang/Object;

    .line 73
    .line 74
    invoke-interface {p2, p3, p1, v0, v1}, Lio/sentry/ILogger;->a(Lio/sentry/h2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    return v2
.end method

.method public final c(Landroidx/compose/ui/node/LayoutNode;Z)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const-string p1, "android.widget.ImageView"

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->getCollapsedSemantics$ui_release()Landroidx/compose/ui/semantics/SemanticsConfiguration;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    const/4 v0, 0x1

    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    sget-object v1, Landroidx/compose/ui/semantics/SemanticsProperties;->INSTANCE:Landroidx/compose/ui/semantics/SemanticsProperties;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/SemanticsProperties;->getText()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p2, v1}, Landroidx/compose/ui/semantics/SemanticsConfiguration;->contains(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-ne p2, v0, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->getCollapsedSemantics$ui_release()Landroidx/compose/ui/semantics/SemanticsConfiguration;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    sget-object p2, Landroidx/compose/ui/semantics/SemanticsActions;->INSTANCE:Landroidx/compose/ui/semantics/SemanticsActions;

    .line 33
    .line 34
    invoke-virtual {p2}, Landroidx/compose/ui/semantics/SemanticsActions;->getSetText()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {p1, p2}, Landroidx/compose/ui/semantics/SemanticsConfiguration;->contains(Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-ne p1, v0, :cond_2

    .line 43
    .line 44
    :goto_0
    const-string p1, "android.widget.TextView"

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    const-string p1, "android.view.View"

    .line 48
    .line 49
    :goto_1
    return-object p1
.end method

.method public final d(Landroidx/compose/ui/node/LayoutNode;ZLio/sentry/q2;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->getCollapsedSemantics$ui_release()Landroidx/compose/ui/semantics/SemanticsConfiguration;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v1, Lio/sentry/android/replay/t;->a:Lio/sentry/android/replay/t;

    .line 8
    .line 9
    invoke-virtual {v1}, Lio/sentry/android/replay/t;->a()Landroidx/compose/ui/semantics/SemanticsPropertyKey;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Landroidx/compose/ui/semantics/SemanticsConfigurationKt;->getOrNull(Landroidx/compose/ui/semantics/SemanticsConfiguration;Landroidx/compose/ui/semantics/SemanticsPropertyKey;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/String;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    const-string v1, "unmask"

    .line 22
    .line 23
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x0

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    return v2

    .line 31
    :cond_1
    const-string v1, "mask"

    .line 32
    .line 33
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_2
    invoke-virtual {p0, p1, p2}, Lio/sentry/android/replay/viewhierarchy/a;->c(Landroidx/compose/ui/node/LayoutNode;Z)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p3}, Lio/sentry/q2;->getExperimental()Lio/sentry/z;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p2}, Lio/sentry/z;->a()Lio/sentry/s2;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p2}, Lio/sentry/s2;->l()Ljava/util/Set;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    if-eqz p2, :cond_3

    .line 62
    .line 63
    return v2

    .line 64
    :cond_3
    invoke-virtual {p3}, Lio/sentry/q2;->getExperimental()Lio/sentry/z;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p2}, Lio/sentry/z;->a()Lio/sentry/s2;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {p2}, Lio/sentry/s2;->e()Ljava/util/Set;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    return p1
.end method

.method public final e(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/b;ZLio/sentry/q2;)V
    .locals 11

    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->getChildren$ui_release()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x0

    .line 26
    move v9, v2

    .line 27
    :goto_0
    if-ge v9, v1, :cond_2

    .line 28
    .line 29
    invoke-interface {p1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    move-object v10, v3

    .line 34
    check-cast v10, Landroidx/compose/ui/node/LayoutNode;

    .line 35
    .line 36
    move-object v3, p0

    .line 37
    move-object v4, v10

    .line 38
    move-object v5, p2

    .line 39
    move v6, v9

    .line 40
    move v7, p3

    .line 41
    move-object v8, p4

    .line 42
    invoke-virtual/range {v3 .. v8}, Lio/sentry/android/replay/viewhierarchy/a;->a(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/b;IZLio/sentry/q2;)Lio/sentry/android/replay/viewhierarchy/b;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v10, v3, v2, p4}, Lio/sentry/android/replay/viewhierarchy/a;->e(Landroidx/compose/ui/node/LayoutNode;Lio/sentry/android/replay/viewhierarchy/b;ZLio/sentry/q2;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    add-int/lit8 v9, v9, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-virtual {p2, v0}, Lio/sentry/android/replay/viewhierarchy/b;->f(Ljava/util/List;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method
