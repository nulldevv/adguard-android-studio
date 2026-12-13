.class public final enum Lo5/c;
.super Ljava/lang/Enum;
.source "EncodeHintType.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lo5/c;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lo5/c;

.field public static final enum AZTEC_LAYERS:Lo5/c;

.field public static final enum CHARACTER_SET:Lo5/c;

.field public static final enum CODE128_COMPACT:Lo5/c;

.field public static final enum DATA_MATRIX_COMPACT:Lo5/c;

.field public static final enum DATA_MATRIX_SHAPE:Lo5/c;

.field public static final enum ERROR_CORRECTION:Lo5/c;

.field public static final enum FORCE_C40:Lo5/c;

.field public static final enum FORCE_CODE_SET:Lo5/c;

.field public static final enum GS1_FORMAT:Lo5/c;

.field public static final enum MARGIN:Lo5/c;

.field public static final enum MAX_SIZE:Lo5/c;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final enum MIN_SIZE:Lo5/c;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final enum PDF417_AUTO_ECI:Lo5/c;

.field public static final enum PDF417_COMPACT:Lo5/c;

.field public static final enum PDF417_COMPACTION:Lo5/c;

.field public static final enum PDF417_DIMENSIONS:Lo5/c;

.field public static final enum QR_COMPACT:Lo5/c;

.field public static final enum QR_MASK_PATTERN:Lo5/c;

.field public static final enum QR_VERSION:Lo5/c;


# direct methods
.method static constructor <clinit>()V
    .locals 22

    .line 1
    new-instance v1, Lo5/c;

    .line 2
    .line 3
    move-object v0, v1

    .line 4
    const-string v2, "ERROR_CORRECTION"

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v1, v2, v3}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    sput-object v1, Lo5/c;->ERROR_CORRECTION:Lo5/c;

    .line 11
    .line 12
    new-instance v2, Lo5/c;

    .line 13
    .line 14
    move-object v1, v2

    .line 15
    const-string v3, "CHARACTER_SET"

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    invoke-direct {v2, v3, v4}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 19
    .line 20
    .line 21
    sput-object v2, Lo5/c;->CHARACTER_SET:Lo5/c;

    .line 22
    .line 23
    new-instance v3, Lo5/c;

    .line 24
    .line 25
    move-object v2, v3

    .line 26
    const-string v4, "DATA_MATRIX_SHAPE"

    .line 27
    .line 28
    const/4 v5, 0x2

    .line 29
    invoke-direct {v3, v4, v5}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 30
    .line 31
    .line 32
    sput-object v3, Lo5/c;->DATA_MATRIX_SHAPE:Lo5/c;

    .line 33
    .line 34
    new-instance v4, Lo5/c;

    .line 35
    .line 36
    move-object v3, v4

    .line 37
    const-string v5, "DATA_MATRIX_COMPACT"

    .line 38
    .line 39
    const/4 v6, 0x3

    .line 40
    invoke-direct {v4, v5, v6}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    sput-object v4, Lo5/c;->DATA_MATRIX_COMPACT:Lo5/c;

    .line 44
    .line 45
    new-instance v5, Lo5/c;

    .line 46
    .line 47
    move-object v4, v5

    .line 48
    const-string v6, "MIN_SIZE"

    .line 49
    .line 50
    const/4 v7, 0x4

    .line 51
    invoke-direct {v5, v6, v7}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 52
    .line 53
    .line 54
    sput-object v5, Lo5/c;->MIN_SIZE:Lo5/c;

    .line 55
    .line 56
    new-instance v6, Lo5/c;

    .line 57
    .line 58
    move-object v5, v6

    .line 59
    const-string v7, "MAX_SIZE"

    .line 60
    .line 61
    const/4 v8, 0x5

    .line 62
    invoke-direct {v6, v7, v8}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 63
    .line 64
    .line 65
    sput-object v6, Lo5/c;->MAX_SIZE:Lo5/c;

    .line 66
    .line 67
    new-instance v7, Lo5/c;

    .line 68
    .line 69
    move-object v6, v7

    .line 70
    const-string v8, "MARGIN"

    .line 71
    .line 72
    const/4 v9, 0x6

    .line 73
    invoke-direct {v7, v8, v9}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 74
    .line 75
    .line 76
    sput-object v7, Lo5/c;->MARGIN:Lo5/c;

    .line 77
    .line 78
    new-instance v8, Lo5/c;

    .line 79
    .line 80
    move-object v7, v8

    .line 81
    const-string v9, "PDF417_COMPACT"

    .line 82
    .line 83
    const/4 v10, 0x7

    .line 84
    invoke-direct {v8, v9, v10}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 85
    .line 86
    .line 87
    sput-object v8, Lo5/c;->PDF417_COMPACT:Lo5/c;

    .line 88
    .line 89
    new-instance v9, Lo5/c;

    .line 90
    .line 91
    move-object v8, v9

    .line 92
    const-string v10, "PDF417_COMPACTION"

    .line 93
    .line 94
    const/16 v11, 0x8

    .line 95
    .line 96
    invoke-direct {v9, v10, v11}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 97
    .line 98
    .line 99
    sput-object v9, Lo5/c;->PDF417_COMPACTION:Lo5/c;

    .line 100
    .line 101
    new-instance v10, Lo5/c;

    .line 102
    .line 103
    move-object v9, v10

    .line 104
    const-string v11, "PDF417_DIMENSIONS"

    .line 105
    .line 106
    const/16 v12, 0x9

    .line 107
    .line 108
    invoke-direct {v10, v11, v12}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 109
    .line 110
    .line 111
    sput-object v10, Lo5/c;->PDF417_DIMENSIONS:Lo5/c;

    .line 112
    .line 113
    new-instance v11, Lo5/c;

    .line 114
    .line 115
    move-object v10, v11

    .line 116
    const-string v12, "PDF417_AUTO_ECI"

    .line 117
    .line 118
    const/16 v13, 0xa

    .line 119
    .line 120
    invoke-direct {v11, v12, v13}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 121
    .line 122
    .line 123
    sput-object v11, Lo5/c;->PDF417_AUTO_ECI:Lo5/c;

    .line 124
    .line 125
    new-instance v12, Lo5/c;

    .line 126
    .line 127
    move-object v11, v12

    .line 128
    const-string v13, "AZTEC_LAYERS"

    .line 129
    .line 130
    const/16 v14, 0xb

    .line 131
    .line 132
    invoke-direct {v12, v13, v14}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 133
    .line 134
    .line 135
    sput-object v12, Lo5/c;->AZTEC_LAYERS:Lo5/c;

    .line 136
    .line 137
    new-instance v13, Lo5/c;

    .line 138
    .line 139
    move-object v12, v13

    .line 140
    const-string v14, "QR_VERSION"

    .line 141
    .line 142
    const/16 v15, 0xc

    .line 143
    .line 144
    invoke-direct {v13, v14, v15}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 145
    .line 146
    .line 147
    sput-object v13, Lo5/c;->QR_VERSION:Lo5/c;

    .line 148
    .line 149
    new-instance v14, Lo5/c;

    .line 150
    .line 151
    move-object v13, v14

    .line 152
    const-string v15, "QR_MASK_PATTERN"

    .line 153
    .line 154
    move-object/from16 v19, v0

    .line 155
    .line 156
    const/16 v0, 0xd

    .line 157
    .line 158
    invoke-direct {v14, v15, v0}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 159
    .line 160
    .line 161
    sput-object v14, Lo5/c;->QR_MASK_PATTERN:Lo5/c;

    .line 162
    .line 163
    new-instance v0, Lo5/c;

    .line 164
    .line 165
    move-object v14, v0

    .line 166
    const-string v15, "QR_COMPACT"

    .line 167
    .line 168
    move-object/from16 v20, v1

    .line 169
    .line 170
    const/16 v1, 0xe

    .line 171
    .line 172
    invoke-direct {v0, v15, v1}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 173
    .line 174
    .line 175
    sput-object v0, Lo5/c;->QR_COMPACT:Lo5/c;

    .line 176
    .line 177
    new-instance v0, Lo5/c;

    .line 178
    .line 179
    move-object v15, v0

    .line 180
    const-string v1, "GS1_FORMAT"

    .line 181
    .line 182
    move-object/from16 v21, v2

    .line 183
    .line 184
    const/16 v2, 0xf

    .line 185
    .line 186
    invoke-direct {v0, v1, v2}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 187
    .line 188
    .line 189
    sput-object v0, Lo5/c;->GS1_FORMAT:Lo5/c;

    .line 190
    .line 191
    new-instance v0, Lo5/c;

    .line 192
    .line 193
    move-object/from16 v16, v0

    .line 194
    .line 195
    const-string v1, "FORCE_CODE_SET"

    .line 196
    .line 197
    const/16 v2, 0x10

    .line 198
    .line 199
    invoke-direct {v0, v1, v2}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 200
    .line 201
    .line 202
    sput-object v0, Lo5/c;->FORCE_CODE_SET:Lo5/c;

    .line 203
    .line 204
    new-instance v0, Lo5/c;

    .line 205
    .line 206
    move-object/from16 v17, v0

    .line 207
    .line 208
    const-string v1, "FORCE_C40"

    .line 209
    .line 210
    const/16 v2, 0x11

    .line 211
    .line 212
    invoke-direct {v0, v1, v2}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 213
    .line 214
    .line 215
    sput-object v0, Lo5/c;->FORCE_C40:Lo5/c;

    .line 216
    .line 217
    new-instance v0, Lo5/c;

    .line 218
    .line 219
    move-object/from16 v18, v0

    .line 220
    .line 221
    const-string v1, "CODE128_COMPACT"

    .line 222
    .line 223
    const/16 v2, 0x12

    .line 224
    .line 225
    invoke-direct {v0, v1, v2}, Lo5/c;-><init>(Ljava/lang/String;I)V

    .line 226
    .line 227
    .line 228
    sput-object v0, Lo5/c;->CODE128_COMPACT:Lo5/c;

    .line 229
    .line 230
    move-object/from16 v0, v19

    .line 231
    .line 232
    move-object/from16 v1, v20

    .line 233
    .line 234
    move-object/from16 v2, v21

    .line 235
    .line 236
    filled-new-array/range {v0 .. v18}, [Lo5/c;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    sput-object v0, Lo5/c;->$VALUES:[Lo5/c;

    .line 241
    .line 242
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lo5/c;
    .locals 1

    .line 1
    const-class v0, Lo5/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lo5/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lo5/c;
    .locals 1

    .line 1
    sget-object v0, Lo5/c;->$VALUES:[Lo5/c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lo5/c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lo5/c;

    .line 8
    .line 9
    return-object v0
.end method
