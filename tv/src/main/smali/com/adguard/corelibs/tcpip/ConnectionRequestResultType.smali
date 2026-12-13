.class public final enum Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;
.super Ljava/lang/Enum;
.source "ConnectionRequestResultType.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

.field public static final enum BYPASS:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

.field public static final enum DROP:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

.field public static final enum REDIRECT:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

.field public static final enum REJECT:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

.field public static final enum UNREACHABLE:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

.field public static final enum UNREACHABLE_PROHIBITED:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

.field private static final valueByCode:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final code:I


# direct methods
.method private static synthetic $values()[Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;
    .locals 6

    .line 1
    sget-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->REJECT:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->REDIRECT:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->BYPASS:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->DROP:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->UNREACHABLE:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 10
    .line 11
    sget-object v5, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->UNREACHABLE_PROHIBITED:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 2
    .line 3
    const-string v1, "REJECT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->REJECT:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 11
    .line 12
    new-instance v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 13
    .line 14
    const-string v1, "REDIRECT"

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v4}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->REDIRECT:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 21
    .line 22
    new-instance v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 23
    .line 24
    const-string v1, "BYPASS"

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v4, v3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->BYPASS:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 31
    .line 32
    new-instance v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 33
    .line 34
    const-string v1, "DROP"

    .line 35
    .line 36
    const/4 v4, 0x4

    .line 37
    invoke-direct {v0, v1, v3, v4}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->DROP:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 41
    .line 42
    new-instance v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 43
    .line 44
    const-string v1, "UNREACHABLE"

    .line 45
    .line 46
    const/4 v3, 0x5

    .line 47
    invoke-direct {v0, v1, v4, v3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->UNREACHABLE:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 51
    .line 52
    new-instance v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 53
    .line 54
    const-string v1, "UNREACHABLE_PROHIBITED"

    .line 55
    .line 56
    const/4 v4, 0x6

    .line 57
    invoke-direct {v0, v1, v3, v4}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;-><init>(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->UNREACHABLE_PROHIBITED:Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 61
    .line 62
    invoke-static {}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->$values()[Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    sput-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->$VALUES:[Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 67
    .line 68
    new-instance v0, Ljava/util/HashMap;

    .line 69
    .line 70
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 71
    .line 72
    .line 73
    sput-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->valueByCode:Ljava/util/Map;

    .line 74
    .line 75
    invoke-static {}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->values()[Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    array-length v1, v0

    .line 80
    :goto_0
    if-ge v2, v1, :cond_0

    .line 81
    .line 82
    aget-object v3, v0, v2

    .line 83
    .line 84
    sget-object v4, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->valueByCode:Ljava/util/Map;

    .line 85
    .line 86
    iget v5, v3, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->code:I

    .line 87
    .line 88
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    add-int/lit8 v2, v2, 0x1

    .line 96
    .line 97
    goto :goto_0

    .line 98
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
    iput p3, p0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->code:I

    .line 5
    .line 6
    return-void
.end method

.method public static getByCode(I)Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->valueByCode:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 12
    .line 13
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->$VALUES:[Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/tcpip/ConnectionRequestResultType;->code:I

    .line 2
    .line 3
    return v0
.end method
