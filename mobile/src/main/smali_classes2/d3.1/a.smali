.class public final enum Ld3/a;
.super Ljava/lang/Enum;
.source "ResourceType.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ld3/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ld3/a;

.field public static final enum ANY:Ld3/a;

.field public static final enum DOCUMENT:Ld3/a;

.field public static final enum FONT:Ld3/a;

.field public static final enum IMAGE:Ld3/a;

.field public static final enum MEDIA:Ld3/a;

.field public static final enum OBJECT:Ld3/a;

.field public static final enum OTHER:Ld3/a;

.field public static final enum PING:Ld3/a;

.field public static final enum SCRIPT:Ld3/a;

.field public static final enum STYLESHEET:Ld3/a;

.field public static final enum SUBDOCUMENT:Ld3/a;

.field public static final enum WEBSOCKET:Ld3/a;

.field public static final enum XML_HTTP_REQUEST:Ld3/a;


# instance fields
.field private final flagValue:I


# direct methods
.method private static synthetic $values()[Ld3/a;
    .locals 13

    .line 1
    sget-object v0, Ld3/a;->ANY:Ld3/a;

    .line 2
    .line 3
    sget-object v1, Ld3/a;->OTHER:Ld3/a;

    .line 4
    .line 5
    sget-object v2, Ld3/a;->IMAGE:Ld3/a;

    .line 6
    .line 7
    sget-object v3, Ld3/a;->SCRIPT:Ld3/a;

    .line 8
    .line 9
    sget-object v4, Ld3/a;->STYLESHEET:Ld3/a;

    .line 10
    .line 11
    sget-object v5, Ld3/a;->OBJECT:Ld3/a;

    .line 12
    .line 13
    sget-object v6, Ld3/a;->XML_HTTP_REQUEST:Ld3/a;

    .line 14
    .line 15
    sget-object v7, Ld3/a;->MEDIA:Ld3/a;

    .line 16
    .line 17
    sget-object v8, Ld3/a;->FONT:Ld3/a;

    .line 18
    .line 19
    sget-object v9, Ld3/a;->DOCUMENT:Ld3/a;

    .line 20
    .line 21
    sget-object v10, Ld3/a;->WEBSOCKET:Ld3/a;

    .line 22
    .line 23
    sget-object v11, Ld3/a;->PING:Ld3/a;

    .line 24
    .line 25
    sget-object v12, Ld3/a;->SUBDOCUMENT:Ld3/a;

    .line 26
    .line 27
    filled-new-array/range {v0 .. v12}, [Ld3/a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Ld3/a;

    .line 2
    .line 3
    const-string v1, "ANY"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Ld3/a;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Ld3/a;->ANY:Ld3/a;

    .line 10
    .line 11
    new-instance v0, Ld3/a;

    .line 12
    .line 13
    const-string v1, "OTHER"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Ld3/a;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Ld3/a;->OTHER:Ld3/a;

    .line 20
    .line 21
    new-instance v0, Ld3/a;

    .line 22
    .line 23
    const-string v1, "IMAGE"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Ld3/a;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Ld3/a;->IMAGE:Ld3/a;

    .line 30
    .line 31
    new-instance v0, Ld3/a;

    .line 32
    .line 33
    const-string v1, "SCRIPT"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    const/4 v3, 0x4

    .line 37
    invoke-direct {v0, v1, v2, v3}, Ld3/a;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Ld3/a;->SCRIPT:Ld3/a;

    .line 41
    .line 42
    new-instance v0, Ld3/a;

    .line 43
    .line 44
    const-string v1, "STYLESHEET"

    .line 45
    .line 46
    const/16 v2, 0x8

    .line 47
    .line 48
    invoke-direct {v0, v1, v3, v2}, Ld3/a;-><init>(Ljava/lang/String;II)V

    .line 49
    .line 50
    .line 51
    sput-object v0, Ld3/a;->STYLESHEET:Ld3/a;

    .line 52
    .line 53
    new-instance v0, Ld3/a;

    .line 54
    .line 55
    const/4 v1, 0x5

    .line 56
    const/16 v3, 0x10

    .line 57
    .line 58
    const-string v4, "OBJECT"

    .line 59
    .line 60
    invoke-direct {v0, v4, v1, v3}, Ld3/a;-><init>(Ljava/lang/String;II)V

    .line 61
    .line 62
    .line 63
    sput-object v0, Ld3/a;->OBJECT:Ld3/a;

    .line 64
    .line 65
    new-instance v0, Ld3/a;

    .line 66
    .line 67
    const/4 v1, 0x6

    .line 68
    const/16 v3, 0x20

    .line 69
    .line 70
    const-string v4, "XML_HTTP_REQUEST"

    .line 71
    .line 72
    invoke-direct {v0, v4, v1, v3}, Ld3/a;-><init>(Ljava/lang/String;II)V

    .line 73
    .line 74
    .line 75
    sput-object v0, Ld3/a;->XML_HTTP_REQUEST:Ld3/a;

    .line 76
    .line 77
    new-instance v0, Ld3/a;

    .line 78
    .line 79
    const/4 v1, 0x7

    .line 80
    const/16 v3, 0x40

    .line 81
    .line 82
    const-string v4, "MEDIA"

    .line 83
    .line 84
    invoke-direct {v0, v4, v1, v3}, Ld3/a;-><init>(Ljava/lang/String;II)V

    .line 85
    .line 86
    .line 87
    sput-object v0, Ld3/a;->MEDIA:Ld3/a;

    .line 88
    .line 89
    new-instance v0, Ld3/a;

    .line 90
    .line 91
    const-string v1, "FONT"

    .line 92
    .line 93
    const/16 v3, 0x80

    .line 94
    .line 95
    invoke-direct {v0, v1, v2, v3}, Ld3/a;-><init>(Ljava/lang/String;II)V

    .line 96
    .line 97
    .line 98
    sput-object v0, Ld3/a;->FONT:Ld3/a;

    .line 99
    .line 100
    new-instance v0, Ld3/a;

    .line 101
    .line 102
    const/16 v1, 0x9

    .line 103
    .line 104
    const/16 v2, 0x100

    .line 105
    .line 106
    const-string v3, "DOCUMENT"

    .line 107
    .line 108
    invoke-direct {v0, v3, v1, v2}, Ld3/a;-><init>(Ljava/lang/String;II)V

    .line 109
    .line 110
    .line 111
    sput-object v0, Ld3/a;->DOCUMENT:Ld3/a;

    .line 112
    .line 113
    new-instance v0, Ld3/a;

    .line 114
    .line 115
    const/16 v1, 0xa

    .line 116
    .line 117
    const/16 v2, 0x200

    .line 118
    .line 119
    const-string v3, "WEBSOCKET"

    .line 120
    .line 121
    invoke-direct {v0, v3, v1, v2}, Ld3/a;-><init>(Ljava/lang/String;II)V

    .line 122
    .line 123
    .line 124
    sput-object v0, Ld3/a;->WEBSOCKET:Ld3/a;

    .line 125
    .line 126
    new-instance v0, Ld3/a;

    .line 127
    .line 128
    const/16 v1, 0xb

    .line 129
    .line 130
    const/16 v2, 0x400

    .line 131
    .line 132
    const-string v3, "PING"

    .line 133
    .line 134
    invoke-direct {v0, v3, v1, v2}, Ld3/a;-><init>(Ljava/lang/String;II)V

    .line 135
    .line 136
    .line 137
    sput-object v0, Ld3/a;->PING:Ld3/a;

    .line 138
    .line 139
    new-instance v0, Ld3/a;

    .line 140
    .line 141
    const/16 v1, 0xc

    .line 142
    .line 143
    const/16 v2, 0x800

    .line 144
    .line 145
    const-string v3, "SUBDOCUMENT"

    .line 146
    .line 147
    invoke-direct {v0, v3, v1, v2}, Ld3/a;-><init>(Ljava/lang/String;II)V

    .line 148
    .line 149
    .line 150
    sput-object v0, Ld3/a;->SUBDOCUMENT:Ld3/a;

    .line 151
    .line 152
    invoke-static {}, Ld3/a;->$values()[Ld3/a;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    sput-object v0, Ld3/a;->$VALUES:[Ld3/a;

    .line 157
    .line 158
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
    iput p3, p0, Ld3/a;->flagValue:I

    .line 5
    .line 6
    return-void
.end method

.method public static fromMask(I)Ld3/a;
    .locals 5

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Ld3/a;->ANY:Ld3/a;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-static {}, Ld3/a;->values()[Ld3/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    array-length v1, v0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_2

    .line 13
    .line 14
    aget-object v3, v0, v2

    .line 15
    .line 16
    iget v4, v3, Ld3/a;->flagValue:I

    .line 17
    .line 18
    and-int/2addr v4, p0

    .line 19
    if-eqz v4, :cond_1

    .line 20
    .line 21
    return-object v3

    .line 22
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v2, "fromMask() was given unknown mask "

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v0
.end method

.method public static getMask(Ljava/util/EnumSet;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/EnumSet<",
            "Ld3/a;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ld3/a;

    .line 17
    .line 18
    invoke-virtual {v1}, Ld3/a;->getFlagValue()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    or-int/2addr v0, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return v0
.end method

.method public static toEnumSet(I)Ljava/util/EnumSet;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/EnumSet<",
            "Ld3/a;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Ld3/a;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Ld3/a;->values()[Ld3/a;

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
    iget v5, v4, Ld3/a;->flagValue:I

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

.method public static valueOf(Ljava/lang/String;)Ld3/a;
    .locals 1

    .line 1
    const-class v0, Ld3/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ld3/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ld3/a;
    .locals 1

    .line 1
    sget-object v0, Ld3/a;->$VALUES:[Ld3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ld3/a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ld3/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getFlagValue()I
    .locals 1

    .line 1
    iget v0, p0, Ld3/a;->flagValue:I

    .line 2
    .line 3
    return v0
.end method
