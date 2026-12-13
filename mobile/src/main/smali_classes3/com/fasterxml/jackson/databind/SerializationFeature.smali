.class public final enum Lcom/fasterxml/jackson/databind/SerializationFeature;
.super Ljava/lang/Enum;
.source "SerializationFeature.java"

# interfaces
.implements Lcom/fasterxml/jackson/databind/cfg/ConfigFeature;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/fasterxml/jackson/databind/SerializationFeature;",
        ">;",
        "Lcom/fasterxml/jackson/databind/cfg/ConfigFeature;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum CLOSE_CLOSEABLE:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum EAGER_SERIALIZER_FETCH:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum FAIL_ON_EMPTY_BEANS:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum FAIL_ON_SELF_REFERENCES:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum FLUSH_AFTER_WRITE_VALUE:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum INDENT_OUTPUT:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum ORDER_MAP_ENTRIES_BY_KEYS:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum USE_EQUALITY_FOR_OBJECT_ID:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum WRAP_EXCEPTIONS:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum WRAP_ROOT_VALUE:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum WRITE_BIGDECIMAL_AS_PLAIN:Lcom/fasterxml/jackson/databind/SerializationFeature;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final enum WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum WRITE_DATES_AS_TIMESTAMPS:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum WRITE_DATES_WITH_ZONE_ID:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum WRITE_DATE_KEYS_AS_TIMESTAMPS:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum WRITE_DURATIONS_AS_TIMESTAMPS:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum WRITE_EMPTY_JSON_ARRAYS:Lcom/fasterxml/jackson/databind/SerializationFeature;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final enum WRITE_ENUMS_USING_INDEX:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum WRITE_ENUMS_USING_TO_STRING:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum WRITE_ENUM_KEYS_USING_INDEX:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum WRITE_NULL_MAP_VALUES:Lcom/fasterxml/jackson/databind/SerializationFeature;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final enum WRITE_SELF_REFERENCES_AS_NULL:Lcom/fasterxml/jackson/databind/SerializationFeature;

.field public static final enum WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED:Lcom/fasterxml/jackson/databind/SerializationFeature;


# instance fields
.field private final _defaultState:Z

.field private final _mask:I


# direct methods
.method static constructor <clinit>()V
    .locals 29

    .line 1
    new-instance v1, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 2
    .line 3
    move-object v0, v1

    .line 4
    const-string v2, "WRAP_ROOT_VALUE"

    .line 5
    .line 6
    const/4 v15, 0x0

    .line 7
    invoke-direct {v1, v2, v15, v15}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 8
    .line 9
    .line 10
    sput-object v1, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRAP_ROOT_VALUE:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 11
    .line 12
    new-instance v2, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 13
    .line 14
    move-object v1, v2

    .line 15
    const-string v3, "INDENT_OUTPUT"

    .line 16
    .line 17
    const/4 v14, 0x1

    .line 18
    invoke-direct {v2, v3, v14, v15}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 19
    .line 20
    .line 21
    sput-object v2, Lcom/fasterxml/jackson/databind/SerializationFeature;->INDENT_OUTPUT:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 22
    .line 23
    new-instance v3, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 24
    .line 25
    move-object v2, v3

    .line 26
    const-string v4, "FAIL_ON_EMPTY_BEANS"

    .line 27
    .line 28
    const/4 v5, 0x2

    .line 29
    invoke-direct {v3, v4, v5, v14}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 30
    .line 31
    .line 32
    sput-object v3, Lcom/fasterxml/jackson/databind/SerializationFeature;->FAIL_ON_EMPTY_BEANS:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 33
    .line 34
    new-instance v4, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 35
    .line 36
    move-object v3, v4

    .line 37
    const-string v5, "FAIL_ON_SELF_REFERENCES"

    .line 38
    .line 39
    const/4 v6, 0x3

    .line 40
    invoke-direct {v4, v5, v6, v14}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 41
    .line 42
    .line 43
    sput-object v4, Lcom/fasterxml/jackson/databind/SerializationFeature;->FAIL_ON_SELF_REFERENCES:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 44
    .line 45
    new-instance v5, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 46
    .line 47
    move-object v4, v5

    .line 48
    const-string v6, "WRAP_EXCEPTIONS"

    .line 49
    .line 50
    const/4 v7, 0x4

    .line 51
    invoke-direct {v5, v6, v7, v14}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 52
    .line 53
    .line 54
    sput-object v5, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRAP_EXCEPTIONS:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 55
    .line 56
    new-instance v6, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 57
    .line 58
    move-object v5, v6

    .line 59
    const-string v7, "FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS"

    .line 60
    .line 61
    const/4 v8, 0x5

    .line 62
    invoke-direct {v6, v7, v8, v14}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 63
    .line 64
    .line 65
    sput-object v6, Lcom/fasterxml/jackson/databind/SerializationFeature;->FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 66
    .line 67
    new-instance v7, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 68
    .line 69
    move-object v6, v7

    .line 70
    const-string v8, "WRITE_SELF_REFERENCES_AS_NULL"

    .line 71
    .line 72
    const/4 v9, 0x6

    .line 73
    invoke-direct {v7, v8, v9, v15}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 74
    .line 75
    .line 76
    sput-object v7, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRITE_SELF_REFERENCES_AS_NULL:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 77
    .line 78
    new-instance v8, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 79
    .line 80
    move-object v7, v8

    .line 81
    const-string v9, "CLOSE_CLOSEABLE"

    .line 82
    .line 83
    const/4 v10, 0x7

    .line 84
    invoke-direct {v8, v9, v10, v15}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 85
    .line 86
    .line 87
    sput-object v8, Lcom/fasterxml/jackson/databind/SerializationFeature;->CLOSE_CLOSEABLE:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 88
    .line 89
    new-instance v9, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 90
    .line 91
    move-object v8, v9

    .line 92
    const-string v10, "FLUSH_AFTER_WRITE_VALUE"

    .line 93
    .line 94
    const/16 v11, 0x8

    .line 95
    .line 96
    invoke-direct {v9, v10, v11, v14}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 97
    .line 98
    .line 99
    sput-object v9, Lcom/fasterxml/jackson/databind/SerializationFeature;->FLUSH_AFTER_WRITE_VALUE:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 100
    .line 101
    new-instance v10, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 102
    .line 103
    move-object v9, v10

    .line 104
    const-string v11, "WRITE_DATES_AS_TIMESTAMPS"

    .line 105
    .line 106
    const/16 v12, 0x9

    .line 107
    .line 108
    invoke-direct {v10, v11, v12, v14}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 109
    .line 110
    .line 111
    sput-object v10, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRITE_DATES_AS_TIMESTAMPS:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 112
    .line 113
    new-instance v11, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 114
    .line 115
    move-object v10, v11

    .line 116
    const-string v12, "WRITE_DATE_KEYS_AS_TIMESTAMPS"

    .line 117
    .line 118
    const/16 v13, 0xa

    .line 119
    .line 120
    invoke-direct {v11, v12, v13, v15}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 121
    .line 122
    .line 123
    sput-object v11, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRITE_DATE_KEYS_AS_TIMESTAMPS:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 124
    .line 125
    new-instance v12, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 126
    .line 127
    move-object v11, v12

    .line 128
    const-string v13, "WRITE_DATES_WITH_ZONE_ID"

    .line 129
    .line 130
    const/16 v14, 0xb

    .line 131
    .line 132
    invoke-direct {v12, v13, v14, v15}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 133
    .line 134
    .line 135
    sput-object v12, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRITE_DATES_WITH_ZONE_ID:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 136
    .line 137
    new-instance v13, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 138
    .line 139
    move-object v12, v13

    .line 140
    const-string v14, "WRITE_DURATIONS_AS_TIMESTAMPS"

    .line 141
    .line 142
    const/16 v15, 0xc

    .line 143
    .line 144
    move-object/from16 v25, v0

    .line 145
    .line 146
    const/4 v0, 0x1

    .line 147
    invoke-direct {v13, v14, v15, v0}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 148
    .line 149
    .line 150
    sput-object v13, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRITE_DURATIONS_AS_TIMESTAMPS:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 151
    .line 152
    new-instance v14, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 153
    .line 154
    move-object v13, v14

    .line 155
    const-string v15, "WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS"

    .line 156
    .line 157
    const/16 v0, 0xd

    .line 158
    .line 159
    move-object/from16 v26, v1

    .line 160
    .line 161
    const/4 v1, 0x0

    .line 162
    invoke-direct {v14, v15, v0, v1}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 163
    .line 164
    .line 165
    sput-object v14, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 166
    .line 167
    new-instance v0, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 168
    .line 169
    const/4 v15, 0x1

    .line 170
    move-object v14, v0

    .line 171
    const-string v15, "WRITE_ENUMS_USING_TO_STRING"

    .line 172
    .line 173
    move-object/from16 v27, v2

    .line 174
    .line 175
    const/16 v2, 0xe

    .line 176
    .line 177
    invoke-direct {v0, v15, v2, v1}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 178
    .line 179
    .line 180
    sput-object v0, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRITE_ENUMS_USING_TO_STRING:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 181
    .line 182
    new-instance v0, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 183
    .line 184
    const/4 v2, 0x1

    .line 185
    move-object v15, v0

    .line 186
    const-string v2, "WRITE_ENUMS_USING_INDEX"

    .line 187
    .line 188
    move-object/from16 v28, v3

    .line 189
    .line 190
    const/16 v3, 0xf

    .line 191
    .line 192
    invoke-direct {v0, v2, v3, v1}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 193
    .line 194
    .line 195
    sput-object v0, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRITE_ENUMS_USING_INDEX:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 196
    .line 197
    new-instance v0, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 198
    .line 199
    move-object/from16 v16, v0

    .line 200
    .line 201
    const-string v2, "WRITE_ENUM_KEYS_USING_INDEX"

    .line 202
    .line 203
    const/16 v3, 0x10

    .line 204
    .line 205
    invoke-direct {v0, v2, v3, v1}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 206
    .line 207
    .line 208
    sput-object v0, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRITE_ENUM_KEYS_USING_INDEX:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 209
    .line 210
    new-instance v0, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 211
    .line 212
    move-object/from16 v17, v0

    .line 213
    .line 214
    const-string v2, "WRITE_NULL_MAP_VALUES"

    .line 215
    .line 216
    const/16 v3, 0x11

    .line 217
    .line 218
    const/4 v1, 0x1

    .line 219
    invoke-direct {v0, v2, v3, v1}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 220
    .line 221
    .line 222
    sput-object v0, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRITE_NULL_MAP_VALUES:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 223
    .line 224
    new-instance v0, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 225
    .line 226
    move-object/from16 v18, v0

    .line 227
    .line 228
    const-string v2, "WRITE_EMPTY_JSON_ARRAYS"

    .line 229
    .line 230
    const/16 v3, 0x12

    .line 231
    .line 232
    invoke-direct {v0, v2, v3, v1}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 233
    .line 234
    .line 235
    sput-object v0, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRITE_EMPTY_JSON_ARRAYS:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 236
    .line 237
    new-instance v0, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 238
    .line 239
    move-object/from16 v19, v0

    .line 240
    .line 241
    const-string v1, "WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED"

    .line 242
    .line 243
    const/16 v2, 0x13

    .line 244
    .line 245
    const/4 v3, 0x0

    .line 246
    invoke-direct {v0, v1, v2, v3}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 247
    .line 248
    .line 249
    sput-object v0, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 250
    .line 251
    new-instance v0, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 252
    .line 253
    move-object/from16 v20, v0

    .line 254
    .line 255
    const-string v1, "WRITE_BIGDECIMAL_AS_PLAIN"

    .line 256
    .line 257
    const/16 v2, 0x14

    .line 258
    .line 259
    invoke-direct {v0, v1, v2, v3}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 260
    .line 261
    .line 262
    sput-object v0, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRITE_BIGDECIMAL_AS_PLAIN:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 263
    .line 264
    new-instance v0, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 265
    .line 266
    move-object/from16 v21, v0

    .line 267
    .line 268
    const-string v1, "WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS"

    .line 269
    .line 270
    const/16 v2, 0x15

    .line 271
    .line 272
    const/4 v3, 0x1

    .line 273
    invoke-direct {v0, v1, v2, v3}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 274
    .line 275
    .line 276
    sput-object v0, Lcom/fasterxml/jackson/databind/SerializationFeature;->WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 277
    .line 278
    new-instance v0, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 279
    .line 280
    move-object/from16 v22, v0

    .line 281
    .line 282
    const-string v1, "ORDER_MAP_ENTRIES_BY_KEYS"

    .line 283
    .line 284
    const/16 v2, 0x16

    .line 285
    .line 286
    const/4 v3, 0x0

    .line 287
    invoke-direct {v0, v1, v2, v3}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 288
    .line 289
    .line 290
    sput-object v0, Lcom/fasterxml/jackson/databind/SerializationFeature;->ORDER_MAP_ENTRIES_BY_KEYS:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 291
    .line 292
    new-instance v0, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 293
    .line 294
    move-object/from16 v23, v0

    .line 295
    .line 296
    const-string v1, "EAGER_SERIALIZER_FETCH"

    .line 297
    .line 298
    const/16 v2, 0x17

    .line 299
    .line 300
    const/4 v3, 0x1

    .line 301
    invoke-direct {v0, v1, v2, v3}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 302
    .line 303
    .line 304
    sput-object v0, Lcom/fasterxml/jackson/databind/SerializationFeature;->EAGER_SERIALIZER_FETCH:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 305
    .line 306
    new-instance v0, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 307
    .line 308
    move-object/from16 v24, v0

    .line 309
    .line 310
    const-string v1, "USE_EQUALITY_FOR_OBJECT_ID"

    .line 311
    .line 312
    const/16 v2, 0x18

    .line 313
    .line 314
    const/4 v3, 0x0

    .line 315
    invoke-direct {v0, v1, v2, v3}, Lcom/fasterxml/jackson/databind/SerializationFeature;-><init>(Ljava/lang/String;IZ)V

    .line 316
    .line 317
    .line 318
    sput-object v0, Lcom/fasterxml/jackson/databind/SerializationFeature;->USE_EQUALITY_FOR_OBJECT_ID:Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 319
    .line 320
    move-object/from16 v0, v25

    .line 321
    .line 322
    move-object/from16 v1, v26

    .line 323
    .line 324
    move-object/from16 v2, v27

    .line 325
    .line 326
    move-object/from16 v3, v28

    .line 327
    .line 328
    filled-new-array/range {v0 .. v24}, [Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    sput-object v0, Lcom/fasterxml/jackson/databind/SerializationFeature;->$VALUES:[Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 333
    .line 334
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lcom/fasterxml/jackson/databind/SerializationFeature;->_defaultState:Z

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    shl-int/2addr p1, p2

    .line 12
    iput p1, p0, Lcom/fasterxml/jackson/databind/SerializationFeature;->_mask:I

    .line 13
    .line 14
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/SerializationFeature;
    .locals 1

    .line 1
    const-class v0, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/fasterxml/jackson/databind/SerializationFeature;
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/databind/SerializationFeature;->$VALUES:[Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/fasterxml/jackson/databind/SerializationFeature;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/fasterxml/jackson/databind/SerializationFeature;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public enabledByDefault()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/fasterxml/jackson/databind/SerializationFeature;->_defaultState:Z

    .line 2
    .line 3
    return v0
.end method

.method public enabledIn(I)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/databind/SerializationFeature;->_mask:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public getMask()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/databind/SerializationFeature;->_mask:I

    .line 2
    .line 3
    return v0
.end method
