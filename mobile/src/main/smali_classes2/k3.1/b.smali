.class public final enum Lk3/b;
.super Ljava/lang/Enum;
.source "DeviceName.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk3/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lk3/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0011\u0008\u0086\u0081\u0002\u0018\u0000 \u00042\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lk3/b;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "Companion",
        "a",
        "NEXUS_6P",
        "NEXUS_5X",
        "NEXUS_9",
        "PIXEL",
        "PIXEL_C",
        "PIXEL_XL",
        "ONE_PLUS_2",
        "ONE_PLUS_3",
        "Zenfone_2",
        "Zenfone_5",
        "Zenfone_6",
        "OTHER",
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
.field private static final synthetic $ENTRIES:Lm7/a;

.field private static final synthetic $VALUES:[Lk3/b;

.field public static final Companion:Lk3/b$a;

.field public static final enum NEXUS_5X:Lk3/b;

.field public static final enum NEXUS_6P:Lk3/b;

.field public static final enum NEXUS_9:Lk3/b;

.field public static final enum ONE_PLUS_2:Lk3/b;

.field public static final enum ONE_PLUS_3:Lk3/b;

.field public static final enum OTHER:Lk3/b;

.field public static final enum PIXEL:Lk3/b;

.field public static final enum PIXEL_C:Lk3/b;

.field public static final enum PIXEL_XL:Lk3/b;

.field public static final enum Zenfone_2:Lk3/b;

.field public static final enum Zenfone_5:Lk3/b;

.field public static final enum Zenfone_6:Lk3/b;

.field private static currentDevice:Lk3/b;

.field private static final problematicManufacturers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final problematicManufacturersWithModels:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;>;"
        }
    .end annotation
.end field

.field private static final problematicManufacturersWithPowerSavers:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method private static final synthetic $values()[Lk3/b;
    .locals 12

    .line 1
    sget-object v0, Lk3/b;->NEXUS_6P:Lk3/b;

    .line 2
    .line 3
    sget-object v1, Lk3/b;->NEXUS_5X:Lk3/b;

    .line 4
    .line 5
    sget-object v2, Lk3/b;->NEXUS_9:Lk3/b;

    .line 6
    .line 7
    sget-object v3, Lk3/b;->PIXEL:Lk3/b;

    .line 8
    .line 9
    sget-object v4, Lk3/b;->PIXEL_C:Lk3/b;

    .line 10
    .line 11
    sget-object v5, Lk3/b;->PIXEL_XL:Lk3/b;

    .line 12
    .line 13
    sget-object v6, Lk3/b;->ONE_PLUS_2:Lk3/b;

    .line 14
    .line 15
    sget-object v7, Lk3/b;->ONE_PLUS_3:Lk3/b;

    .line 16
    .line 17
    sget-object v8, Lk3/b;->Zenfone_2:Lk3/b;

    .line 18
    .line 19
    sget-object v9, Lk3/b;->Zenfone_5:Lk3/b;

    .line 20
    .line 21
    sget-object v10, Lk3/b;->Zenfone_6:Lk3/b;

    .line 22
    .line 23
    sget-object v11, Lk3/b;->OTHER:Lk3/b;

    .line 24
    .line 25
    filled-new-array/range {v0 .. v11}, [Lk3/b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lk3/b;

    .line 2
    .line 3
    const-string v1, "NEXUS_6P"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lk3/b;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lk3/b;->NEXUS_6P:Lk3/b;

    .line 10
    .line 11
    new-instance v0, Lk3/b;

    .line 12
    .line 13
    const-string v1, "NEXUS_5X"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lk3/b;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lk3/b;->NEXUS_5X:Lk3/b;

    .line 20
    .line 21
    new-instance v0, Lk3/b;

    .line 22
    .line 23
    const-string v1, "NEXUS_9"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lk3/b;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lk3/b;->NEXUS_9:Lk3/b;

    .line 30
    .line 31
    new-instance v0, Lk3/b;

    .line 32
    .line 33
    const-string v1, "PIXEL"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Lk3/b;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lk3/b;->PIXEL:Lk3/b;

    .line 40
    .line 41
    new-instance v0, Lk3/b;

    .line 42
    .line 43
    const-string v1, "PIXEL_C"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Lk3/b;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lk3/b;->PIXEL_C:Lk3/b;

    .line 50
    .line 51
    new-instance v0, Lk3/b;

    .line 52
    .line 53
    const-string v1, "PIXEL_XL"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Lk3/b;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lk3/b;->PIXEL_XL:Lk3/b;

    .line 60
    .line 61
    new-instance v0, Lk3/b;

    .line 62
    .line 63
    const-string v1, "ONE_PLUS_2"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Lk3/b;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lk3/b;->ONE_PLUS_2:Lk3/b;

    .line 70
    .line 71
    new-instance v0, Lk3/b;

    .line 72
    .line 73
    const-string v1, "ONE_PLUS_3"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2}, Lk3/b;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lk3/b;->ONE_PLUS_3:Lk3/b;

    .line 80
    .line 81
    new-instance v0, Lk3/b;

    .line 82
    .line 83
    const-string v1, "Zenfone_2"

    .line 84
    .line 85
    const/16 v2, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v2}, Lk3/b;-><init>(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lk3/b;->Zenfone_2:Lk3/b;

    .line 91
    .line 92
    new-instance v0, Lk3/b;

    .line 93
    .line 94
    const-string v1, "Zenfone_5"

    .line 95
    .line 96
    const/16 v2, 0x9

    .line 97
    .line 98
    invoke-direct {v0, v1, v2}, Lk3/b;-><init>(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    sput-object v0, Lk3/b;->Zenfone_5:Lk3/b;

    .line 102
    .line 103
    new-instance v0, Lk3/b;

    .line 104
    .line 105
    const-string v1, "Zenfone_6"

    .line 106
    .line 107
    const/16 v2, 0xa

    .line 108
    .line 109
    invoke-direct {v0, v1, v2}, Lk3/b;-><init>(Ljava/lang/String;I)V

    .line 110
    .line 111
    .line 112
    sput-object v0, Lk3/b;->Zenfone_6:Lk3/b;

    .line 113
    .line 114
    new-instance v0, Lk3/b;

    .line 115
    .line 116
    const-string v1, "OTHER"

    .line 117
    .line 118
    const/16 v2, 0xb

    .line 119
    .line 120
    invoke-direct {v0, v1, v2}, Lk3/b;-><init>(Ljava/lang/String;I)V

    .line 121
    .line 122
    .line 123
    sput-object v0, Lk3/b;->OTHER:Lk3/b;

    .line 124
    .line 125
    invoke-static {}, Lk3/b;->$values()[Lk3/b;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    sput-object v0, Lk3/b;->$VALUES:[Lk3/b;

    .line 130
    .line 131
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    sput-object v0, Lk3/b;->$ENTRIES:Lm7/a;

    .line 136
    .line 137
    new-instance v0, Lk3/b$a;

    .line 138
    .line 139
    const/4 v1, 0x0

    .line 140
    invoke-direct {v0, v1}, Lk3/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 141
    .line 142
    .line 143
    sput-object v0, Lk3/b;->Companion:Lk3/b$a;

    .line 144
    .line 145
    const-string v8, "wiko"

    .line 146
    .line 147
    const-string v9, "oppo"

    .line 148
    .line 149
    const-string v2, "oneplus"

    .line 150
    .line 151
    const-string v3, "samsung"

    .line 152
    .line 153
    const-string v4, "huawei"

    .line 154
    .line 155
    const-string v5, "xiaomi"

    .line 156
    .line 157
    const-string v6, "meizu"

    .line 158
    .line 159
    const-string v7, "asus"

    .line 160
    .line 161
    filled-new-array/range {v2 .. v9}, [Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    sput-object v0, Lk3/b;->problematicManufacturers:Ljava/util/List;

    .line 170
    .line 171
    const-string v0, "com.evenwell.powersaving.g3"

    .line 172
    .line 173
    const-string v1, "com.evenwell.emm"

    .line 174
    .line 175
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    const-string v1, "nokia"

    .line 184
    .line 185
    invoke-static {v1, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    filled-new-array {v0}, [Le7/n;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    invoke-static {v0}, Lf7/L;->j([Le7/n;)Ljava/util/HashMap;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    sput-object v0, Lk3/b;->problematicManufacturersWithPowerSavers:Ljava/util/HashMap;

    .line 198
    .line 199
    new-instance v0, Landroid/util/Pair;

    .line 200
    .line 201
    const-string v6, "TA-1081"

    .line 202
    .line 203
    const-string v7, "TA-1088"

    .line 204
    .line 205
    const-string v2, "TA-1049"

    .line 206
    .line 207
    const-string v3, "TA-1061"

    .line 208
    .line 209
    const-string v4, "TA-1063"

    .line 210
    .line 211
    const-string v5, "TA-1075"

    .line 212
    .line 213
    filled-new-array/range {v2 .. v7}, [Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    const-string v3, "00WW_3_180"

    .line 222
    .line 223
    invoke-direct {v0, v3, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    invoke-static {v1, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    filled-new-array {v0}, [Le7/n;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-static {v0}, Lf7/L;->j([Le7/n;)Ljava/util/HashMap;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    sput-object v0, Lk3/b;->problematicManufacturersWithModels:Ljava/util/HashMap;

    .line 239
    .line 240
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

.method public static final synthetic access$getCurrentDevice$cp()Lk3/b;
    .locals 1

    .line 1
    sget-object v0, Lk3/b;->currentDevice:Lk3/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getProblematicManufacturers$cp()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lk3/b;->problematicManufacturers:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getProblematicManufacturersWithModels$cp()Ljava/util/HashMap;
    .locals 1

    .line 1
    sget-object v0, Lk3/b;->problematicManufacturersWithModels:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getProblematicManufacturersWithPowerSavers$cp()Ljava/util/HashMap;
    .locals 1

    .line 1
    sget-object v0, Lk3/b;->problematicManufacturersWithPowerSavers:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$setCurrentDevice$cp(Lk3/b;)V
    .locals 0

    .line 1
    sput-object p0, Lk3/b;->currentDevice:Lk3/b;

    .line 2
    .line 3
    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Lk3/b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lk3/b;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lk3/b;
    .locals 1

    .line 1
    const-class v0, Lk3/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lk3/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lk3/b;
    .locals 1

    .line 1
    sget-object v0, Lk3/b;->$VALUES:[Lk3/b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lk3/b;

    .line 8
    .line 9
    return-object v0
.end method
