.class public final enum Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;
.super Ljava/lang/Enum;
.source "AppliedStealthmodeOptions.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum ANTI_DPI:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum BLOCKING_BROWSER_FLASH:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum BLOCKING_BROWSER_JAVA:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum BLOCKING_BROWSER_LOCATION_API:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum BLOCKING_BROWSER_PUSH_API:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum BLOCKING_FIRST_PARTY_COOKIES:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum BLOCKING_THIRD_PARTY_AUTHORIZATION:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum BLOCKING_THIRD_PARTY_COOKIES:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum DISABLING_THIRD_PARTY_CACHE:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum HIDING_IP:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum HIDING_REFERRER:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum HIDING_USER_AGENT:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum NONE:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum PREVENTING_WEBRTC_IP_LEAK:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum REMOVING_XCLIENT_DATA_HEADER:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

.field public static final enum SENDING_DO_NOT_TRACK_SIGNALS:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;


# instance fields
.field private final rawValue:I


# direct methods
.method private static synthetic $values()[Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;
    .locals 16

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->NONE:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->HIDING_REFERRER:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_FIRST_PARTY_COOKIES:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_THIRD_PARTY_COOKIES:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->HIDING_IP:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 10
    .line 11
    sget-object v5, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->HIDING_USER_AGENT:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 12
    .line 13
    sget-object v6, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->SENDING_DO_NOT_TRACK_SIGNALS:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 14
    .line 15
    sget-object v7, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->REMOVING_XCLIENT_DATA_HEADER:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 16
    .line 17
    sget-object v8, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->DISABLING_THIRD_PARTY_CACHE:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 18
    .line 19
    sget-object v9, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_THIRD_PARTY_AUTHORIZATION:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 20
    .line 21
    sget-object v10, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->PREVENTING_WEBRTC_IP_LEAK:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 22
    .line 23
    sget-object v11, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_BROWSER_PUSH_API:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 24
    .line 25
    sget-object v12, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_BROWSER_LOCATION_API:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 26
    .line 27
    sget-object v13, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_BROWSER_FLASH:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 28
    .line 29
    sget-object v14, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_BROWSER_JAVA:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 30
    .line 31
    sget-object v15, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->ANTI_DPI:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 32
    .line 33
    filled-new-array/range {v0 .. v15}, [Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->NONE:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 12
    .line 13
    const-string v1, "HIDING_REFERRER"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->HIDING_REFERRER:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 22
    .line 23
    const-string v1, "BLOCKING_FIRST_PARTY_COOKIES"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_FIRST_PARTY_COOKIES:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 32
    .line 33
    const-string v1, "BLOCKING_THIRD_PARTY_COOKIES"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    const/4 v3, 0x4

    .line 37
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_THIRD_PARTY_COOKIES:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 41
    .line 42
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 43
    .line 44
    const-string v1, "HIDING_IP"

    .line 45
    .line 46
    const/16 v2, 0x8

    .line 47
    .line 48
    invoke-direct {v0, v1, v3, v2}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 49
    .line 50
    .line 51
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->HIDING_IP:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 52
    .line 53
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 54
    .line 55
    const/4 v1, 0x5

    .line 56
    const/16 v3, 0x10

    .line 57
    .line 58
    const-string v4, "HIDING_USER_AGENT"

    .line 59
    .line 60
    invoke-direct {v0, v4, v1, v3}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 61
    .line 62
    .line 63
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->HIDING_USER_AGENT:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 64
    .line 65
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 66
    .line 67
    const/4 v1, 0x6

    .line 68
    const/16 v3, 0x20

    .line 69
    .line 70
    const-string v4, "SENDING_DO_NOT_TRACK_SIGNALS"

    .line 71
    .line 72
    invoke-direct {v0, v4, v1, v3}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 73
    .line 74
    .line 75
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->SENDING_DO_NOT_TRACK_SIGNALS:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 76
    .line 77
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 78
    .line 79
    const/4 v1, 0x7

    .line 80
    const/16 v3, 0x40

    .line 81
    .line 82
    const-string v4, "REMOVING_XCLIENT_DATA_HEADER"

    .line 83
    .line 84
    invoke-direct {v0, v4, v1, v3}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 85
    .line 86
    .line 87
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->REMOVING_XCLIENT_DATA_HEADER:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 88
    .line 89
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 90
    .line 91
    const-string v1, "DISABLING_THIRD_PARTY_CACHE"

    .line 92
    .line 93
    const/16 v3, 0x80

    .line 94
    .line 95
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 96
    .line 97
    .line 98
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->DISABLING_THIRD_PARTY_CACHE:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 99
    .line 100
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 101
    .line 102
    const/16 v1, 0x9

    .line 103
    .line 104
    const/16 v2, 0x100

    .line 105
    .line 106
    const-string v3, "BLOCKING_THIRD_PARTY_AUTHORIZATION"

    .line 107
    .line 108
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 109
    .line 110
    .line 111
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_THIRD_PARTY_AUTHORIZATION:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 112
    .line 113
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 114
    .line 115
    const/16 v1, 0xa

    .line 116
    .line 117
    const/16 v2, 0x200

    .line 118
    .line 119
    const-string v3, "PREVENTING_WEBRTC_IP_LEAK"

    .line 120
    .line 121
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 122
    .line 123
    .line 124
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->PREVENTING_WEBRTC_IP_LEAK:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 125
    .line 126
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 127
    .line 128
    const/16 v1, 0xb

    .line 129
    .line 130
    const/16 v2, 0x400

    .line 131
    .line 132
    const-string v3, "BLOCKING_BROWSER_PUSH_API"

    .line 133
    .line 134
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 135
    .line 136
    .line 137
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_BROWSER_PUSH_API:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 138
    .line 139
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 140
    .line 141
    const/16 v1, 0xc

    .line 142
    .line 143
    const/16 v2, 0x800

    .line 144
    .line 145
    const-string v3, "BLOCKING_BROWSER_LOCATION_API"

    .line 146
    .line 147
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 148
    .line 149
    .line 150
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_BROWSER_LOCATION_API:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 151
    .line 152
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 153
    .line 154
    const/16 v1, 0xd

    .line 155
    .line 156
    const/16 v2, 0x1000

    .line 157
    .line 158
    const-string v3, "BLOCKING_BROWSER_FLASH"

    .line 159
    .line 160
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 161
    .line 162
    .line 163
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_BROWSER_FLASH:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 164
    .line 165
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 166
    .line 167
    const/16 v1, 0xe

    .line 168
    .line 169
    const/16 v2, 0x2000

    .line 170
    .line 171
    const-string v3, "BLOCKING_BROWSER_JAVA"

    .line 172
    .line 173
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 174
    .line 175
    .line 176
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->BLOCKING_BROWSER_JAVA:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 177
    .line 178
    new-instance v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 179
    .line 180
    const/16 v1, 0xf

    .line 181
    .line 182
    const/16 v2, 0x4000

    .line 183
    .line 184
    const-string v3, "ANTI_DPI"

    .line 185
    .line 186
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;-><init>(Ljava/lang/String;II)V

    .line 187
    .line 188
    .line 189
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->ANTI_DPI:Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 190
    .line 191
    invoke-static {}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->$values()[Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    sput-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->$VALUES:[Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 196
    .line 197
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->rawValue:I

    .line 5
    .line 6
    return-void
.end method

.method public static toEnumSet(I)Ljava/util/EnumSet;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/EnumSet<",
            "Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->values()[Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    array-length v2, v1

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_2

    .line 14
    .line 15
    aget-object v4, v1, v3

    .line 16
    .line 17
    iget v5, v4, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->rawValue:I

    .line 18
    .line 19
    if-nez v5, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/2addr v5, p0

    .line 23
    if-eqz v5, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0, v4}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->$VALUES:[Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;

    .line 8
    .line 9
    return-object v0
.end method
