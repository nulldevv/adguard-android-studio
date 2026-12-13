.class public final enum Lo2/J0;
.super Ljava/lang/Enum;
.source "SettingsScreen.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lo2/J0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0016\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\u0008\u0002\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00030\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012j\u0002\u0008\u0013j\u0002\u0008\u0014j\u0002\u0008\u0015j\u0002\u0008\u0016j\u0002\u0008\u0017j\u0002\u0008\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lo2/J0;",
        "",
        "Lkotlin/reflect/KClass;",
        "Lo2/G0;",
        "catalogClass",
        "<init>",
        "(Ljava/lang/String;ILkotlin/reflect/KClass;)V",
        "Lkotlin/reflect/KClass;",
        "getCatalogClass",
        "()Lkotlin/reflect/KClass;",
        "Root",
        "General",
        "Updates",
        "Advanced",
        "Automation",
        "LowLevel",
        "Filtering",
        "Filters",
        "Extensions",
        "Network",
        "HttpsFiltering",
        "HttpsFilteredWebsites",
        "Proxy",
        "Support",
        "AboutApp",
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
.field private static final synthetic $ENTRIES:Lm7/a;

.field private static final synthetic $VALUES:[Lo2/J0;

.field public static final enum AboutApp:Lo2/J0;

.field public static final enum Advanced:Lo2/J0;

.field public static final enum Automation:Lo2/J0;

.field public static final enum Extensions:Lo2/J0;

.field public static final enum Filtering:Lo2/J0;

.field public static final enum Filters:Lo2/J0;

.field public static final enum General:Lo2/J0;

.field public static final enum HttpsFilteredWebsites:Lo2/J0;

.field public static final enum HttpsFiltering:Lo2/J0;

.field public static final enum LowLevel:Lo2/J0;

.field public static final enum Network:Lo2/J0;

.field public static final enum Proxy:Lo2/J0;

.field public static final enum Root:Lo2/J0;

.field public static final enum Support:Lo2/J0;

.field public static final enum Updates:Lo2/J0;


# instance fields
.field private final catalogClass:Lkotlin/reflect/KClass;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/reflect/KClass<",
            "+",
            "Lo2/G0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private static final synthetic $values()[Lo2/J0;
    .locals 15

    .line 1
    sget-object v0, Lo2/J0;->Root:Lo2/J0;

    .line 2
    .line 3
    sget-object v1, Lo2/J0;->General:Lo2/J0;

    .line 4
    .line 5
    sget-object v2, Lo2/J0;->Updates:Lo2/J0;

    .line 6
    .line 7
    sget-object v3, Lo2/J0;->Advanced:Lo2/J0;

    .line 8
    .line 9
    sget-object v4, Lo2/J0;->Automation:Lo2/J0;

    .line 10
    .line 11
    sget-object v5, Lo2/J0;->LowLevel:Lo2/J0;

    .line 12
    .line 13
    sget-object v6, Lo2/J0;->Filtering:Lo2/J0;

    .line 14
    .line 15
    sget-object v7, Lo2/J0;->Filters:Lo2/J0;

    .line 16
    .line 17
    sget-object v8, Lo2/J0;->Extensions:Lo2/J0;

    .line 18
    .line 19
    sget-object v9, Lo2/J0;->Network:Lo2/J0;

    .line 20
    .line 21
    sget-object v10, Lo2/J0;->HttpsFiltering:Lo2/J0;

    .line 22
    .line 23
    sget-object v11, Lo2/J0;->HttpsFilteredWebsites:Lo2/J0;

    .line 24
    .line 25
    sget-object v12, Lo2/J0;->Proxy:Lo2/J0;

    .line 26
    .line 27
    sget-object v13, Lo2/J0;->Support:Lo2/J0;

    .line 28
    .line 29
    sget-object v14, Lo2/J0;->AboutApp:Lo2/J0;

    .line 30
    .line 31
    filled-new-array/range {v0 .. v14}, [Lo2/J0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lo2/J0;

    .line 2
    .line 3
    const-class v1, Lo2/d0;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "Root"

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lo2/J0;->Root:Lo2/J0;

    .line 16
    .line 17
    new-instance v0, Lo2/J0;

    .line 18
    .line 19
    const-class v1, Lo2/z;

    .line 20
    .line 21
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "General"

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lo2/J0;->General:Lo2/J0;

    .line 32
    .line 33
    new-instance v0, Lo2/J0;

    .line 34
    .line 35
    const-class v1, Lo2/O0;

    .line 36
    .line 37
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const-string v2, "Updates"

    .line 42
    .line 43
    const/4 v3, 0x2

    .line 44
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lo2/J0;->Updates:Lo2/J0;

    .line 48
    .line 49
    new-instance v0, Lo2/J0;

    .line 50
    .line 51
    const-class v1, Lo2/c;

    .line 52
    .line 53
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const-string v2, "Advanced"

    .line 58
    .line 59
    const/4 v3, 0x3

    .line 60
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 61
    .line 62
    .line 63
    sput-object v0, Lo2/J0;->Advanced:Lo2/J0;

    .line 64
    .line 65
    new-instance v0, Lo2/J0;

    .line 66
    .line 67
    const-class v1, Lo2/g;

    .line 68
    .line 69
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    const-string v2, "Automation"

    .line 74
    .line 75
    const/4 v3, 0x4

    .line 76
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lo2/J0;->Automation:Lo2/J0;

    .line 80
    .line 81
    new-instance v0, Lo2/J0;

    .line 82
    .line 83
    const-class v1, Lo2/a0;

    .line 84
    .line 85
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    const-string v2, "LowLevel"

    .line 90
    .line 91
    const/4 v3, 0x5

    .line 92
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 93
    .line 94
    .line 95
    sput-object v0, Lo2/J0;->LowLevel:Lo2/J0;

    .line 96
    .line 97
    new-instance v0, Lo2/J0;

    .line 98
    .line 99
    const-class v1, Lo2/s;

    .line 100
    .line 101
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    const-string v2, "Filtering"

    .line 106
    .line 107
    const/4 v3, 0x6

    .line 108
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 109
    .line 110
    .line 111
    sput-object v0, Lo2/J0;->Filtering:Lo2/J0;

    .line 112
    .line 113
    new-instance v0, Lo2/J0;

    .line 114
    .line 115
    const-class v1, Lo2/t;

    .line 116
    .line 117
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    const-string v2, "Filters"

    .line 122
    .line 123
    const/4 v3, 0x7

    .line 124
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 125
    .line 126
    .line 127
    sput-object v0, Lo2/J0;->Filters:Lo2/J0;

    .line 128
    .line 129
    new-instance v0, Lo2/J0;

    .line 130
    .line 131
    const-class v1, Lo2/r;

    .line 132
    .line 133
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    const-string v2, "Extensions"

    .line 138
    .line 139
    const/16 v3, 0x8

    .line 140
    .line 141
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 142
    .line 143
    .line 144
    sput-object v0, Lo2/J0;->Extensions:Lo2/J0;

    .line 145
    .line 146
    new-instance v0, Lo2/J0;

    .line 147
    .line 148
    const-class v1, Lo2/b0;

    .line 149
    .line 150
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    const-string v2, "Network"

    .line 155
    .line 156
    const/16 v3, 0x9

    .line 157
    .line 158
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 159
    .line 160
    .line 161
    sput-object v0, Lo2/J0;->Network:Lo2/J0;

    .line 162
    .line 163
    new-instance v0, Lo2/J0;

    .line 164
    .line 165
    const-class v1, Lo2/L;

    .line 166
    .line 167
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    const-string v2, "HttpsFiltering"

    .line 172
    .line 173
    const/16 v3, 0xa

    .line 174
    .line 175
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 176
    .line 177
    .line 178
    sput-object v0, Lo2/J0;->HttpsFiltering:Lo2/J0;

    .line 179
    .line 180
    new-instance v0, Lo2/J0;

    .line 181
    .line 182
    const-class v1, Lo2/K;

    .line 183
    .line 184
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    const-string v2, "HttpsFilteredWebsites"

    .line 189
    .line 190
    const/16 v3, 0xb

    .line 191
    .line 192
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 193
    .line 194
    .line 195
    sput-object v0, Lo2/J0;->HttpsFilteredWebsites:Lo2/J0;

    .line 196
    .line 197
    new-instance v0, Lo2/J0;

    .line 198
    .line 199
    const-class v1, Lo2/i0;

    .line 200
    .line 201
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    const-string v2, "Proxy"

    .line 206
    .line 207
    const/16 v3, 0xc

    .line 208
    .line 209
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 210
    .line 211
    .line 212
    sput-object v0, Lo2/J0;->Proxy:Lo2/J0;

    .line 213
    .line 214
    new-instance v0, Lo2/J0;

    .line 215
    .line 216
    const-class v1, Lo2/L0;

    .line 217
    .line 218
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    const-string v2, "Support"

    .line 223
    .line 224
    const/16 v3, 0xd

    .line 225
    .line 226
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 227
    .line 228
    .line 229
    sput-object v0, Lo2/J0;->Support:Lo2/J0;

    .line 230
    .line 231
    new-instance v0, Lo2/J0;

    .line 232
    .line 233
    const-class v1, Lo2/a;

    .line 234
    .line 235
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    const-string v2, "AboutApp"

    .line 240
    .line 241
    const/16 v3, 0xe

    .line 242
    .line 243
    invoke-direct {v0, v2, v3, v1}, Lo2/J0;-><init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V

    .line 244
    .line 245
    .line 246
    sput-object v0, Lo2/J0;->AboutApp:Lo2/J0;

    .line 247
    .line 248
    invoke-static {}, Lo2/J0;->$values()[Lo2/J0;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    sput-object v0, Lo2/J0;->$VALUES:[Lo2/J0;

    .line 253
    .line 254
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    sput-object v0, Lo2/J0;->$ENTRIES:Lm7/a;

    .line 259
    .line 260
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILkotlin/reflect/KClass;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KClass<",
            "+",
            "Lo2/G0;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lo2/J0;->catalogClass:Lkotlin/reflect/KClass;

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Lo2/J0;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lo2/J0;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lo2/J0;
    .locals 1

    .line 1
    const-class v0, Lo2/J0;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lo2/J0;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lo2/J0;
    .locals 1

    .line 1
    sget-object v0, Lo2/J0;->$VALUES:[Lo2/J0;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lo2/J0;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getCatalogClass()Lkotlin/reflect/KClass;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/reflect/KClass<",
            "+",
            "Lo2/G0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lo2/J0;->catalogClass:Lkotlin/reflect/KClass;

    .line 2
    .line 3
    return-object v0
.end method
