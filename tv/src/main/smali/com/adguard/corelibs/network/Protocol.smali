.class public final enum Lcom/adguard/corelibs/network/Protocol;
.super Ljava/lang/Enum;
.source "Protocol.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/corelibs/network/Protocol;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/corelibs/network/Protocol;

.field public static final enum GQUIC:Lcom/adguard/corelibs/network/Protocol;

.field public static final enum HTTP1:Lcom/adguard/corelibs/network/Protocol;

.field public static final enum HTTP2:Lcom/adguard/corelibs/network/Protocol;

.field public static final enum HTTP3:Lcom/adguard/corelibs/network/Protocol;

.field public static final enum IQUIC:Lcom/adguard/corelibs/network/Protocol;

.field public static final enum STUN_TURN:Lcom/adguard/corelibs/network/Protocol;

.field public static final enum TCP:Lcom/adguard/corelibs/network/Protocol;

.field public static final enum TLS:Lcom/adguard/corelibs/network/Protocol;

.field public static final enum UDP:Lcom/adguard/corelibs/network/Protocol;

.field private static final map:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/adguard/corelibs/network/Protocol;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final code:I


# direct methods
.method private static synthetic $values()[Lcom/adguard/corelibs/network/Protocol;
    .locals 9

    .line 1
    sget-object v0, Lcom/adguard/corelibs/network/Protocol;->TCP:Lcom/adguard/corelibs/network/Protocol;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/corelibs/network/Protocol;->UDP:Lcom/adguard/corelibs/network/Protocol;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/corelibs/network/Protocol;->STUN_TURN:Lcom/adguard/corelibs/network/Protocol;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/corelibs/network/Protocol;->GQUIC:Lcom/adguard/corelibs/network/Protocol;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/corelibs/network/Protocol;->TLS:Lcom/adguard/corelibs/network/Protocol;

    .line 10
    .line 11
    sget-object v5, Lcom/adguard/corelibs/network/Protocol;->HTTP1:Lcom/adguard/corelibs/network/Protocol;

    .line 12
    .line 13
    sget-object v6, Lcom/adguard/corelibs/network/Protocol;->HTTP2:Lcom/adguard/corelibs/network/Protocol;

    .line 14
    .line 15
    sget-object v7, Lcom/adguard/corelibs/network/Protocol;->IQUIC:Lcom/adguard/corelibs/network/Protocol;

    .line 16
    .line 17
    sget-object v8, Lcom/adguard/corelibs/network/Protocol;->HTTP3:Lcom/adguard/corelibs/network/Protocol;

    .line 18
    .line 19
    filled-new-array/range {v0 .. v8}, [Lcom/adguard/corelibs/network/Protocol;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/adguard/corelibs/network/Protocol;

    .line 2
    .line 3
    const-string v1, "TCP"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/corelibs/network/Protocol;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/corelibs/network/Protocol;->TCP:Lcom/adguard/corelibs/network/Protocol;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/corelibs/network/Protocol;

    .line 12
    .line 13
    const-string v1, "UDP"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/network/Protocol;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/corelibs/network/Protocol;->UDP:Lcom/adguard/corelibs/network/Protocol;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/corelibs/network/Protocol;

    .line 22
    .line 23
    const-string v1, "STUN_TURN"

    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/network/Protocol;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/corelibs/network/Protocol;->STUN_TURN:Lcom/adguard/corelibs/network/Protocol;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/corelibs/network/Protocol;

    .line 32
    .line 33
    const-string v1, "GQUIC"

    .line 34
    .line 35
    const/4 v3, 0x3

    .line 36
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/network/Protocol;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/adguard/corelibs/network/Protocol;->GQUIC:Lcom/adguard/corelibs/network/Protocol;

    .line 40
    .line 41
    new-instance v0, Lcom/adguard/corelibs/network/Protocol;

    .line 42
    .line 43
    const-string v1, "TLS"

    .line 44
    .line 45
    const/4 v3, 0x4

    .line 46
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/network/Protocol;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/adguard/corelibs/network/Protocol;->TLS:Lcom/adguard/corelibs/network/Protocol;

    .line 50
    .line 51
    new-instance v0, Lcom/adguard/corelibs/network/Protocol;

    .line 52
    .line 53
    const-string v1, "HTTP1"

    .line 54
    .line 55
    const/4 v3, 0x5

    .line 56
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/network/Protocol;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/adguard/corelibs/network/Protocol;->HTTP1:Lcom/adguard/corelibs/network/Protocol;

    .line 60
    .line 61
    new-instance v0, Lcom/adguard/corelibs/network/Protocol;

    .line 62
    .line 63
    const-string v1, "HTTP2"

    .line 64
    .line 65
    const/4 v3, 0x6

    .line 66
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/network/Protocol;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/adguard/corelibs/network/Protocol;->HTTP2:Lcom/adguard/corelibs/network/Protocol;

    .line 70
    .line 71
    new-instance v0, Lcom/adguard/corelibs/network/Protocol;

    .line 72
    .line 73
    const-string v1, "IQUIC"

    .line 74
    .line 75
    const/4 v3, 0x7

    .line 76
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/network/Protocol;-><init>(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lcom/adguard/corelibs/network/Protocol;->IQUIC:Lcom/adguard/corelibs/network/Protocol;

    .line 80
    .line 81
    new-instance v0, Lcom/adguard/corelibs/network/Protocol;

    .line 82
    .line 83
    const-string v1, "HTTP3"

    .line 84
    .line 85
    const/16 v3, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/network/Protocol;-><init>(Ljava/lang/String;II)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lcom/adguard/corelibs/network/Protocol;->HTTP3:Lcom/adguard/corelibs/network/Protocol;

    .line 91
    .line 92
    invoke-static {}, Lcom/adguard/corelibs/network/Protocol;->$values()[Lcom/adguard/corelibs/network/Protocol;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    sput-object v0, Lcom/adguard/corelibs/network/Protocol;->$VALUES:[Lcom/adguard/corelibs/network/Protocol;

    .line 97
    .line 98
    new-instance v0, Ljava/util/HashMap;

    .line 99
    .line 100
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 101
    .line 102
    .line 103
    sput-object v0, Lcom/adguard/corelibs/network/Protocol;->map:Ljava/util/Map;

    .line 104
    .line 105
    invoke-static {}, Lcom/adguard/corelibs/network/Protocol;->values()[Lcom/adguard/corelibs/network/Protocol;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    array-length v1, v0

    .line 110
    :goto_0
    if-ge v2, v1, :cond_0

    .line 111
    .line 112
    aget-object v3, v0, v2

    .line 113
    .line 114
    sget-object v4, Lcom/adguard/corelibs/network/Protocol;->map:Ljava/util/Map;

    .line 115
    .line 116
    iget v5, v3, Lcom/adguard/corelibs/network/Protocol;->code:I

    .line 117
    .line 118
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    add-int/lit8 v2, v2, 0x1

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_0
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
    iput p3, p0, Lcom/adguard/corelibs/network/Protocol;->code:I

    .line 5
    .line 6
    return-void
.end method

.method public static getByCode(I)Lcom/adguard/corelibs/network/Protocol;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/corelibs/network/Protocol;->map:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/adguard/corelibs/network/Protocol;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v2, "Invalid protocol code "

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/corelibs/network/Protocol;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/corelibs/network/Protocol;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/corelibs/network/Protocol;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/corelibs/network/Protocol;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/network/Protocol;->$VALUES:[Lcom/adguard/corelibs/network/Protocol;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/corelibs/network/Protocol;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/corelibs/network/Protocol;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/network/Protocol;->code:I

    .line 2
    .line 3
    return v0
.end method
