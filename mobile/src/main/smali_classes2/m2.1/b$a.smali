.class public final synthetic Lm2/b$a;
.super Ljava/lang/Object;
.source "RequestDetailsExtensions.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm2/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic a:[I

.field public static final synthetic b:[I

.field public static final synthetic c:[I

.field public static final synthetic d:[I

.field public static final synthetic e:[I

.field public static final synthetic f:[I

.field public static final synthetic g:[I

.field public static final synthetic h:[I


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    invoke-static {}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->values()[Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v0, v0

    .line 6
    new-array v0, v0, [I

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    :try_start_0
    sget-object v2, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->HIDING_IP:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    aput v1, v0, v2
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    :catch_0
    const/4 v2, 0x2

    .line 18
    :try_start_1
    sget-object v3, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->PREVENTING_WEBRTC_IP_LEAK:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    aput v2, v0, v3
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 25
    .line 26
    :catch_1
    const/4 v3, 0x3

    .line 27
    :try_start_2
    sget-object v4, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->HIDING_REFERRER:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 28
    .line 29
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    aput v3, v0, v4
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    .line 34
    .line 35
    :catch_2
    const/4 v4, 0x4

    .line 36
    :try_start_3
    sget-object v5, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->REMOVING_XCLIENT_DATA_HEADER:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 37
    .line 38
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    aput v4, v0, v5
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    .line 43
    .line 44
    :catch_3
    const/4 v5, 0x5

    .line 45
    :try_start_4
    sget-object v6, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_BROWSER_LOCATION_API:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 46
    .line 47
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    aput v5, v0, v6
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    .line 52
    .line 53
    :catch_4
    const/4 v6, 0x6

    .line 54
    :try_start_5
    sget-object v7, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->HIDING_USER_AGENT:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 55
    .line 56
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    aput v6, v0, v7
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    .line 61
    .line 62
    :catch_5
    const/4 v7, 0x7

    .line 63
    :try_start_6
    sget-object v8, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->SENDING_DO_NOT_TRACK_SIGNALS:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 64
    .line 65
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 66
    .line 67
    .line 68
    move-result v8

    .line 69
    aput v7, v0, v8
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    .line 70
    .line 71
    :catch_6
    const/16 v8, 0x8

    .line 72
    .line 73
    :try_start_7
    sget-object v9, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_BROWSER_PUSH_API:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 74
    .line 75
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    aput v8, v0, v9
    :try_end_7
    .catch Ljava/lang/NoSuchFieldError; {:try_start_7 .. :try_end_7} :catch_7

    .line 80
    .line 81
    :catch_7
    const/16 v9, 0x9

    .line 82
    .line 83
    :try_start_8
    sget-object v10, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->DISABLING_THIRD_PARTY_CACHE:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 84
    .line 85
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 86
    .line 87
    .line 88
    move-result v10

    .line 89
    aput v9, v0, v10
    :try_end_8
    .catch Ljava/lang/NoSuchFieldError; {:try_start_8 .. :try_end_8} :catch_8

    .line 90
    .line 91
    :catch_8
    const/16 v10, 0xa

    .line 92
    .line 93
    :try_start_9
    sget-object v11, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_THIRD_PARTY_AUTHORIZATION:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 94
    .line 95
    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    .line 96
    .line 97
    .line 98
    move-result v11

    .line 99
    aput v10, v0, v11
    :try_end_9
    .catch Ljava/lang/NoSuchFieldError; {:try_start_9 .. :try_end_9} :catch_9

    .line 100
    .line 101
    :catch_9
    const/16 v11, 0xb

    .line 102
    .line 103
    :try_start_a
    sget-object v12, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_FIRST_PARTY_COOKIES:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 104
    .line 105
    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    .line 106
    .line 107
    .line 108
    move-result v12

    .line 109
    aput v11, v0, v12
    :try_end_a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_a .. :try_end_a} :catch_a

    .line 110
    .line 111
    :catch_a
    const/16 v12, 0xc

    .line 112
    .line 113
    :try_start_b
    sget-object v13, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_THIRD_PARTY_COOKIES:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 114
    .line 115
    invoke-virtual {v13}, Ljava/lang/Enum;->ordinal()I

    .line 116
    .line 117
    .line 118
    move-result v13

    .line 119
    aput v12, v0, v13
    :try_end_b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_b .. :try_end_b} :catch_b

    .line 120
    .line 121
    :catch_b
    const/16 v13, 0xd

    .line 122
    .line 123
    :try_start_c
    sget-object v14, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->ANTI_DPI:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 124
    .line 125
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 126
    .line 127
    .line 128
    move-result v14

    .line 129
    aput v13, v0, v14
    :try_end_c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_c .. :try_end_c} :catch_c

    .line 130
    .line 131
    :catch_c
    :try_start_d
    sget-object v14, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->NONE:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 132
    .line 133
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 134
    .line 135
    .line 136
    move-result v14

    .line 137
    const/16 v15, 0xe

    .line 138
    .line 139
    aput v15, v0, v14
    :try_end_d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_d .. :try_end_d} :catch_d

    .line 140
    .line 141
    :catch_d
    :try_start_e
    sget-object v14, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_BROWSER_FLASH:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 142
    .line 143
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 144
    .line 145
    .line 146
    move-result v14

    .line 147
    const/16 v15, 0xf

    .line 148
    .line 149
    aput v15, v0, v14
    :try_end_e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_e .. :try_end_e} :catch_e

    .line 150
    .line 151
    :catch_e
    :try_start_f
    sget-object v14, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_BROWSER_JAVA:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 152
    .line 153
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 154
    .line 155
    .line 156
    move-result v14

    .line 157
    const/16 v15, 0x10

    .line 158
    .line 159
    aput v15, v0, v14
    :try_end_f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_f .. :try_end_f} :catch_f

    .line 160
    .line 161
    :catch_f
    sput-object v0, Lm2/b$a;->a:[I

    .line 162
    .line 163
    invoke-static {}, LG/q;->values()[LG/q;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    array-length v0, v0

    .line 168
    new-array v0, v0, [I

    .line 169
    .line 170
    :try_start_10
    sget-object v14, LG/q;->WebRequest:LG/q;

    .line 171
    .line 172
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 173
    .line 174
    .line 175
    move-result v14

    .line 176
    aput v1, v0, v14
    :try_end_10
    .catch Ljava/lang/NoSuchFieldError; {:try_start_10 .. :try_end_10} :catch_10

    .line 177
    .line 178
    :catch_10
    :try_start_11
    sget-object v14, LG/q;->TunnelRequest:LG/q;

    .line 179
    .line 180
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 181
    .line 182
    .line 183
    move-result v14

    .line 184
    aput v2, v0, v14
    :try_end_11
    .catch Ljava/lang/NoSuchFieldError; {:try_start_11 .. :try_end_11} :catch_11

    .line 185
    .line 186
    :catch_11
    :try_start_12
    sget-object v14, LG/q;->Connection:LG/q;

    .line 187
    .line 188
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 189
    .line 190
    .line 191
    move-result v14

    .line 192
    aput v3, v0, v14
    :try_end_12
    .catch Ljava/lang/NoSuchFieldError; {:try_start_12 .. :try_end_12} :catch_12

    .line 193
    .line 194
    :catch_12
    sput-object v0, Lm2/b$a;->b:[I

    .line 195
    .line 196
    invoke-static {}, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->values()[Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    array-length v0, v0

    .line 201
    new-array v0, v0, [I

    .line 202
    .line 203
    :try_start_13
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->REPLACE_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 204
    .line 205
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 206
    .line 207
    .line 208
    move-result v14

    .line 209
    aput v1, v0, v14
    :try_end_13
    .catch Ljava/lang/NoSuchFieldError; {:try_start_13 .. :try_end_13} :catch_13

    .line 210
    .line 211
    :catch_13
    :try_start_14
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->HTML_ELEM_REMOVED:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 212
    .line 213
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 214
    .line 215
    .line 216
    move-result v14

    .line 217
    aput v2, v0, v14
    :try_end_14
    .catch Ljava/lang/NoSuchFieldError; {:try_start_14 .. :try_end_14} :catch_14

    .line 218
    .line 219
    :catch_14
    :try_start_15
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->COSMETIC_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 220
    .line 221
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 222
    .line 223
    .line 224
    move-result v14

    .line 225
    aput v3, v0, v14
    :try_end_15
    .catch Ljava/lang/NoSuchFieldError; {:try_start_15 .. :try_end_15} :catch_15

    .line 226
    .line 227
    :catch_15
    :try_start_16
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->HLS_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 228
    .line 229
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 230
    .line 231
    .line 232
    move-result v14

    .line 233
    aput v4, v0, v14
    :try_end_16
    .catch Ljava/lang/NoSuchFieldError; {:try_start_16 .. :try_end_16} :catch_16

    .line 234
    .line 235
    :catch_16
    :try_start_17
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->JSONPRUNE_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 236
    .line 237
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 238
    .line 239
    .line 240
    move-result v14

    .line 241
    aput v5, v0, v14
    :try_end_17
    .catch Ljava/lang/NoSuchFieldError; {:try_start_17 .. :try_end_17} :catch_17

    .line 242
    .line 243
    :catch_17
    :try_start_18
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->XMLPRUNE_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 244
    .line 245
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 246
    .line 247
    .line 248
    move-result v14

    .line 249
    aput v6, v0, v14
    :try_end_18
    .catch Ljava/lang/NoSuchFieldError; {:try_start_18 .. :try_end_18} :catch_18

    .line 250
    .line 251
    :catch_18
    :try_start_19
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->SERVICE_WORKER_INJECT:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 252
    .line 253
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 254
    .line 255
    .line 256
    move-result v14

    .line 257
    aput v7, v0, v14
    :try_end_19
    .catch Ljava/lang/NoSuchFieldError; {:try_start_19 .. :try_end_19} :catch_19

    .line 258
    .line 259
    :catch_19
    :try_start_1a
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->NONE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 260
    .line 261
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 262
    .line 263
    .line 264
    move-result v14

    .line 265
    aput v8, v0, v14
    :try_end_1a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1a .. :try_end_1a} :catch_1a

    .line 266
    .line 267
    :catch_1a
    sput-object v0, Lm2/b$a;->c:[I

    .line 268
    .line 269
    invoke-static {}, Lcom/adguard/corelibs/proxy/ModifiedMetaReason;->values()[Lcom/adguard/corelibs/proxy/ModifiedMetaReason;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    array-length v0, v0

    .line 274
    new-array v0, v0, [I

    .line 275
    .line 276
    :try_start_1b
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedMetaReason;->CSP_RULE:Lcom/adguard/corelibs/proxy/ModifiedMetaReason;

    .line 277
    .line 278
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 279
    .line 280
    .line 281
    move-result v14

    .line 282
    aput v1, v0, v14
    :try_end_1b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1b .. :try_end_1b} :catch_1b

    .line 283
    .line 284
    :catch_1b
    :try_start_1c
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedMetaReason;->COOKIE_RULE:Lcom/adguard/corelibs/proxy/ModifiedMetaReason;

    .line 285
    .line 286
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 287
    .line 288
    .line 289
    move-result v14

    .line 290
    aput v2, v0, v14
    :try_end_1c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1c .. :try_end_1c} :catch_1c

    .line 291
    .line 292
    :catch_1c
    :try_start_1d
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedMetaReason;->STEALTHMODE:Lcom/adguard/corelibs/proxy/ModifiedMetaReason;

    .line 293
    .line 294
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 295
    .line 296
    .line 297
    move-result v14

    .line 298
    aput v3, v0, v14
    :try_end_1d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1d .. :try_end_1d} :catch_1d

    .line 299
    .line 300
    :catch_1d
    :try_start_1e
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedMetaReason;->PARENTAL_CONTROL:Lcom/adguard/corelibs/proxy/ModifiedMetaReason;

    .line 301
    .line 302
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 303
    .line 304
    .line 305
    move-result v14

    .line 306
    aput v4, v0, v14
    :try_end_1e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1e .. :try_end_1e} :catch_1e

    .line 307
    .line 308
    :catch_1e
    :try_start_1f
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedMetaReason;->REMOVEHEADER_RULE:Lcom/adguard/corelibs/proxy/ModifiedMetaReason;

    .line 309
    .line 310
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 311
    .line 312
    .line 313
    move-result v14

    .line 314
    aput v5, v0, v14
    :try_end_1f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1f .. :try_end_1f} :catch_1f

    .line 315
    .line 316
    :catch_1f
    :try_start_20
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedMetaReason;->REMOVEPARAM_RULE:Lcom/adguard/corelibs/proxy/ModifiedMetaReason;

    .line 317
    .line 318
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 319
    .line 320
    .line 321
    move-result v14

    .line 322
    aput v6, v0, v14
    :try_end_20
    .catch Ljava/lang/NoSuchFieldError; {:try_start_20 .. :try_end_20} :catch_20

    .line 323
    .line 324
    :catch_20
    :try_start_21
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedMetaReason;->PERMISSIONS_RULE:Lcom/adguard/corelibs/proxy/ModifiedMetaReason;

    .line 325
    .line 326
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 327
    .line 328
    .line 329
    move-result v14

    .line 330
    aput v7, v0, v14
    :try_end_21
    .catch Ljava/lang/NoSuchFieldError; {:try_start_21 .. :try_end_21} :catch_21

    .line 331
    .line 332
    :catch_21
    :try_start_22
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedMetaReason;->REFERRERPOLICY_RULE:Lcom/adguard/corelibs/proxy/ModifiedMetaReason;

    .line 333
    .line 334
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 335
    .line 336
    .line 337
    move-result v14

    .line 338
    aput v8, v0, v14
    :try_end_22
    .catch Ljava/lang/NoSuchFieldError; {:try_start_22 .. :try_end_22} :catch_22

    .line 339
    .line 340
    :catch_22
    :try_start_23
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedMetaReason;->URLTRANSFORM_RULE:Lcom/adguard/corelibs/proxy/ModifiedMetaReason;

    .line 341
    .line 342
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 343
    .line 344
    .line 345
    move-result v14

    .line 346
    aput v9, v0, v14
    :try_end_23
    .catch Ljava/lang/NoSuchFieldError; {:try_start_23 .. :try_end_23} :catch_23

    .line 347
    .line 348
    :catch_23
    :try_start_24
    sget-object v14, Lcom/adguard/corelibs/proxy/ModifiedMetaReason;->NONE:Lcom/adguard/corelibs/proxy/ModifiedMetaReason;

    .line 349
    .line 350
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 351
    .line 352
    .line 353
    move-result v14

    .line 354
    aput v10, v0, v14
    :try_end_24
    .catch Ljava/lang/NoSuchFieldError; {:try_start_24 .. :try_end_24} :catch_24

    .line 355
    .line 356
    :catch_24
    sput-object v0, Lm2/b$a;->d:[I

    .line 357
    .line 358
    invoke-static {}, Lcom/adguard/dnslibs/proxy/DnsBlockingReason;->values()[Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    array-length v0, v0

    .line 363
    new-array v0, v0, [I

    .line 364
    .line 365
    :try_start_25
    sget-object v14, Lcom/adguard/dnslibs/proxy/DnsBlockingReason;->NONE:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 366
    .line 367
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 368
    .line 369
    .line 370
    move-result v14

    .line 371
    aput v1, v0, v14
    :try_end_25
    .catch Ljava/lang/NoSuchFieldError; {:try_start_25 .. :try_end_25} :catch_25

    .line 372
    .line 373
    :catch_25
    :try_start_26
    sget-object v14, Lcom/adguard/dnslibs/proxy/DnsBlockingReason;->MOZILLA_DOH_DETECTION:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 374
    .line 375
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 376
    .line 377
    .line 378
    move-result v14

    .line 379
    aput v2, v0, v14
    :try_end_26
    .catch Ljava/lang/NoSuchFieldError; {:try_start_26 .. :try_end_26} :catch_26

    .line 380
    .line 381
    :catch_26
    :try_start_27
    sget-object v14, Lcom/adguard/dnslibs/proxy/DnsBlockingReason;->DDR:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 382
    .line 383
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 384
    .line 385
    .line 386
    move-result v14

    .line 387
    aput v3, v0, v14
    :try_end_27
    .catch Ljava/lang/NoSuchFieldError; {:try_start_27 .. :try_end_27} :catch_27

    .line 388
    .line 389
    :catch_27
    :try_start_28
    sget-object v14, Lcom/adguard/dnslibs/proxy/DnsBlockingReason;->IPV6:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 390
    .line 391
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 392
    .line 393
    .line 394
    move-result v14

    .line 395
    aput v4, v0, v14
    :try_end_28
    .catch Ljava/lang/NoSuchFieldError; {:try_start_28 .. :try_end_28} :catch_28

    .line 396
    .line 397
    :catch_28
    :try_start_29
    sget-object v14, Lcom/adguard/dnslibs/proxy/DnsBlockingReason;->QUERY_MATCHED_BY_RULE:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 398
    .line 399
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 400
    .line 401
    .line 402
    move-result v14

    .line 403
    aput v5, v0, v14
    :try_end_29
    .catch Ljava/lang/NoSuchFieldError; {:try_start_29 .. :try_end_29} :catch_29

    .line 404
    .line 405
    :catch_29
    :try_start_2a
    sget-object v14, Lcom/adguard/dnslibs/proxy/DnsBlockingReason;->CNAME_MATCHED_BY_RULE:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 406
    .line 407
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 408
    .line 409
    .line 410
    move-result v14

    .line 411
    aput v6, v0, v14
    :try_end_2a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2a .. :try_end_2a} :catch_2a

    .line 412
    .line 413
    :catch_2a
    :try_start_2b
    sget-object v14, Lcom/adguard/dnslibs/proxy/DnsBlockingReason;->IP_MATCHED_BY_RULE:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 414
    .line 415
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 416
    .line 417
    .line 418
    move-result v14

    .line 419
    aput v7, v0, v14
    :try_end_2b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2b .. :try_end_2b} :catch_2b

    .line 420
    .line 421
    :catch_2b
    :try_start_2c
    sget-object v14, Lcom/adguard/dnslibs/proxy/DnsBlockingReason;->HTTPS_MATCHED_BY_RULE:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 422
    .line 423
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 424
    .line 425
    .line 426
    move-result v14

    .line 427
    aput v8, v0, v14
    :try_end_2c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2c .. :try_end_2c} :catch_2c

    .line 428
    .line 429
    :catch_2c
    sput-object v0, Lm2/b$a;->e:[I

    .line 430
    .line 431
    invoke-static {}, Ld3/a;->values()[Ld3/a;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    array-length v0, v0

    .line 436
    new-array v0, v0, [I

    .line 437
    .line 438
    :try_start_2d
    sget-object v14, Ld3/a;->OTHER:Ld3/a;

    .line 439
    .line 440
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 441
    .line 442
    .line 443
    move-result v14

    .line 444
    aput v1, v0, v14
    :try_end_2d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2d .. :try_end_2d} :catch_2d

    .line 445
    .line 446
    :catch_2d
    :try_start_2e
    sget-object v14, Ld3/a;->IMAGE:Ld3/a;

    .line 447
    .line 448
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 449
    .line 450
    .line 451
    move-result v14

    .line 452
    aput v2, v0, v14
    :try_end_2e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2e .. :try_end_2e} :catch_2e

    .line 453
    .line 454
    :catch_2e
    :try_start_2f
    sget-object v14, Ld3/a;->SCRIPT:Ld3/a;

    .line 455
    .line 456
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 457
    .line 458
    .line 459
    move-result v14

    .line 460
    aput v3, v0, v14
    :try_end_2f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2f .. :try_end_2f} :catch_2f

    .line 461
    .line 462
    :catch_2f
    :try_start_30
    sget-object v14, Ld3/a;->STYLESHEET:Ld3/a;

    .line 463
    .line 464
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 465
    .line 466
    .line 467
    move-result v14

    .line 468
    aput v4, v0, v14
    :try_end_30
    .catch Ljava/lang/NoSuchFieldError; {:try_start_30 .. :try_end_30} :catch_30

    .line 469
    .line 470
    :catch_30
    :try_start_31
    sget-object v14, Ld3/a;->OBJECT:Ld3/a;

    .line 471
    .line 472
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 473
    .line 474
    .line 475
    move-result v14

    .line 476
    aput v5, v0, v14
    :try_end_31
    .catch Ljava/lang/NoSuchFieldError; {:try_start_31 .. :try_end_31} :catch_31

    .line 477
    .line 478
    :catch_31
    :try_start_32
    sget-object v14, Ld3/a;->XML_HTTP_REQUEST:Ld3/a;

    .line 479
    .line 480
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 481
    .line 482
    .line 483
    move-result v14

    .line 484
    aput v6, v0, v14
    :try_end_32
    .catch Ljava/lang/NoSuchFieldError; {:try_start_32 .. :try_end_32} :catch_32

    .line 485
    .line 486
    :catch_32
    :try_start_33
    sget-object v14, Ld3/a;->MEDIA:Ld3/a;

    .line 487
    .line 488
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 489
    .line 490
    .line 491
    move-result v14

    .line 492
    aput v7, v0, v14
    :try_end_33
    .catch Ljava/lang/NoSuchFieldError; {:try_start_33 .. :try_end_33} :catch_33

    .line 493
    .line 494
    :catch_33
    :try_start_34
    sget-object v7, Ld3/a;->FONT:Ld3/a;

    .line 495
    .line 496
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 497
    .line 498
    .line 499
    move-result v7

    .line 500
    aput v8, v0, v7
    :try_end_34
    .catch Ljava/lang/NoSuchFieldError; {:try_start_34 .. :try_end_34} :catch_34

    .line 501
    .line 502
    :catch_34
    :try_start_35
    sget-object v7, Ld3/a;->DOCUMENT:Ld3/a;

    .line 503
    .line 504
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 505
    .line 506
    .line 507
    move-result v7

    .line 508
    aput v9, v0, v7
    :try_end_35
    .catch Ljava/lang/NoSuchFieldError; {:try_start_35 .. :try_end_35} :catch_35

    .line 509
    .line 510
    :catch_35
    :try_start_36
    sget-object v7, Ld3/a;->WEBSOCKET:Ld3/a;

    .line 511
    .line 512
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 513
    .line 514
    .line 515
    move-result v7

    .line 516
    aput v10, v0, v7
    :try_end_36
    .catch Ljava/lang/NoSuchFieldError; {:try_start_36 .. :try_end_36} :catch_36

    .line 517
    .line 518
    :catch_36
    :try_start_37
    sget-object v7, Ld3/a;->PING:Ld3/a;

    .line 519
    .line 520
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 521
    .line 522
    .line 523
    move-result v7

    .line 524
    aput v11, v0, v7
    :try_end_37
    .catch Ljava/lang/NoSuchFieldError; {:try_start_37 .. :try_end_37} :catch_37

    .line 525
    .line 526
    :catch_37
    :try_start_38
    sget-object v7, Ld3/a;->SUBDOCUMENT:Ld3/a;

    .line 527
    .line 528
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 529
    .line 530
    .line 531
    move-result v7

    .line 532
    aput v12, v0, v7
    :try_end_38
    .catch Ljava/lang/NoSuchFieldError; {:try_start_38 .. :try_end_38} :catch_38

    .line 533
    .line 534
    :catch_38
    :try_start_39
    sget-object v7, Ld3/a;->ANY:Ld3/a;

    .line 535
    .line 536
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 537
    .line 538
    .line 539
    move-result v7

    .line 540
    aput v13, v0, v7
    :try_end_39
    .catch Ljava/lang/NoSuchFieldError; {:try_start_39 .. :try_end_39} :catch_39

    .line 541
    .line 542
    :catch_39
    sput-object v0, Lm2/b$a;->f:[I

    .line 543
    .line 544
    invoke-static {}, Lcom/adguard/corelibs/proxy/RequestBlockedReason;->values()[Lcom/adguard/corelibs/proxy/RequestBlockedReason;

    .line 545
    .line 546
    .line 547
    move-result-object v0

    .line 548
    array-length v0, v0

    .line 549
    new-array v0, v0, [I

    .line 550
    .line 551
    :try_start_3a
    sget-object v7, Lcom/adguard/corelibs/proxy/RequestBlockedReason;->NONE:Lcom/adguard/corelibs/proxy/RequestBlockedReason;

    .line 552
    .line 553
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 554
    .line 555
    .line 556
    move-result v7

    .line 557
    aput v1, v0, v7
    :try_end_3a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3a .. :try_end_3a} :catch_3a

    .line 558
    .line 559
    :catch_3a
    :try_start_3b
    sget-object v7, Lcom/adguard/corelibs/proxy/RequestBlockedReason;->APP_REJECTED:Lcom/adguard/corelibs/proxy/RequestBlockedReason;

    .line 560
    .line 561
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 562
    .line 563
    .line 564
    move-result v7

    .line 565
    aput v2, v0, v7
    :try_end_3b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3b .. :try_end_3b} :catch_3b

    .line 566
    .line 567
    :catch_3b
    :try_start_3c
    sget-object v7, Lcom/adguard/corelibs/proxy/RequestBlockedReason;->RULE:Lcom/adguard/corelibs/proxy/RequestBlockedReason;

    .line 568
    .line 569
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 570
    .line 571
    .line 572
    move-result v7

    .line 573
    aput v3, v0, v7
    :try_end_3c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3c .. :try_end_3c} :catch_3c

    .line 574
    .line 575
    :catch_3c
    :try_start_3d
    sget-object v7, Lcom/adguard/corelibs/proxy/RequestBlockedReason;->NETWORK_RULE:Lcom/adguard/corelibs/proxy/RequestBlockedReason;

    .line 576
    .line 577
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 578
    .line 579
    .line 580
    move-result v7

    .line 581
    aput v4, v0, v7
    :try_end_3d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3d .. :try_end_3d} :catch_3d

    .line 582
    .line 583
    :catch_3d
    :try_start_3e
    sget-object v7, Lcom/adguard/corelibs/proxy/RequestBlockedReason;->ESTABLISHED_QUIC:Lcom/adguard/corelibs/proxy/RequestBlockedReason;

    .line 584
    .line 585
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 586
    .line 587
    .line 588
    move-result v7

    .line 589
    aput v5, v0, v7
    :try_end_3e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3e .. :try_end_3e} :catch_3e

    .line 590
    .line 591
    :catch_3e
    :try_start_3f
    sget-object v7, Lcom/adguard/corelibs/proxy/RequestBlockedReason;->HTTP3_DISABLED:Lcom/adguard/corelibs/proxy/RequestBlockedReason;

    .line 592
    .line 593
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 594
    .line 595
    .line 596
    move-result v7

    .line 597
    aput v6, v0, v7
    :try_end_3f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3f .. :try_end_3f} :catch_3f

    .line 598
    .line 599
    :catch_3f
    sput-object v0, Lm2/b$a;->g:[I

    .line 600
    .line 601
    invoke-static {}, Lcom/adguard/corelibs/proxy/RequestFailedReason;->values()[Lcom/adguard/corelibs/proxy/RequestFailedReason;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    array-length v0, v0

    .line 606
    new-array v0, v0, [I

    .line 607
    .line 608
    :try_start_40
    sget-object v6, Lcom/adguard/corelibs/proxy/RequestFailedReason;->NONE:Lcom/adguard/corelibs/proxy/RequestFailedReason;

    .line 609
    .line 610
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 611
    .line 612
    .line 613
    move-result v6

    .line 614
    aput v1, v0, v6
    :try_end_40
    .catch Ljava/lang/NoSuchFieldError; {:try_start_40 .. :try_end_40} :catch_40

    .line 615
    .line 616
    :catch_40
    :try_start_41
    sget-object v1, Lcom/adguard/corelibs/proxy/RequestFailedReason;->UNKNOWN_CA:Lcom/adguard/corelibs/proxy/RequestFailedReason;

    .line 617
    .line 618
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 619
    .line 620
    .line 621
    move-result v1

    .line 622
    aput v2, v0, v1
    :try_end_41
    .catch Ljava/lang/NoSuchFieldError; {:try_start_41 .. :try_end_41} :catch_41

    .line 623
    .line 624
    :catch_41
    :try_start_42
    sget-object v1, Lcom/adguard/corelibs/proxy/RequestFailedReason;->CLIENT_CERT:Lcom/adguard/corelibs/proxy/RequestFailedReason;

    .line 625
    .line 626
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 627
    .line 628
    .line 629
    move-result v1

    .line 630
    aput v3, v0, v1
    :try_end_42
    .catch Ljava/lang/NoSuchFieldError; {:try_start_42 .. :try_end_42} :catch_42

    .line 631
    .line 632
    :catch_42
    :try_start_43
    sget-object v1, Lcom/adguard/corelibs/proxy/RequestFailedReason;->LOCAL_TLS_ERROR:Lcom/adguard/corelibs/proxy/RequestFailedReason;

    .line 633
    .line 634
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 635
    .line 636
    .line 637
    move-result v1

    .line 638
    aput v4, v0, v1
    :try_end_43
    .catch Ljava/lang/NoSuchFieldError; {:try_start_43 .. :try_end_43} :catch_43

    .line 639
    .line 640
    :catch_43
    :try_start_44
    sget-object v1, Lcom/adguard/corelibs/proxy/RequestFailedReason;->REMOTE_TLS_ERROR:Lcom/adguard/corelibs/proxy/RequestFailedReason;

    .line 641
    .line 642
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 643
    .line 644
    .line 645
    move-result v1

    .line 646
    aput v5, v0, v1
    :try_end_44
    .catch Ljava/lang/NoSuchFieldError; {:try_start_44 .. :try_end_44} :catch_44

    .line 647
    .line 648
    :catch_44
    sput-object v0, Lm2/b$a;->h:[I

    .line 649
    .line 650
    return-void
.end method
