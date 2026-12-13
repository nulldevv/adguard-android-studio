.class public final enum Lcom/adguard/corelibs/proxy/SplitStrategy;
.super Ljava/lang/Enum;
.source "SplitStrategy.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/corelibs/proxy/SplitStrategy;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/corelibs/proxy/SplitStrategy;

.field public static final enum FIXED:Lcom/adguard/corelibs/proxy/SplitStrategy;

.field public static final enum SNI_END:Lcom/adguard/corelibs/proxy/SplitStrategy;

.field public static final enum SNI_MIDDLE:Lcom/adguard/corelibs/proxy/SplitStrategy;

.field public static final enum SNI_RANDOM:Lcom/adguard/corelibs/proxy/SplitStrategy;

.field public static final enum SNI_START:Lcom/adguard/corelibs/proxy/SplitStrategy;

.field public static final enum TCP_FIXED:Lcom/adguard/corelibs/proxy/SplitStrategy;

.field private static final map:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/adguard/corelibs/proxy/SplitStrategy;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final code:I


# direct methods
.method private static synthetic $values()[Lcom/adguard/corelibs/proxy/SplitStrategy;
    .locals 6

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/SplitStrategy;->TCP_FIXED:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/corelibs/proxy/SplitStrategy;->FIXED:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/corelibs/proxy/SplitStrategy;->SNI_START:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/corelibs/proxy/SplitStrategy;->SNI_END:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/corelibs/proxy/SplitStrategy;->SNI_MIDDLE:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 10
    .line 11
    sget-object v5, Lcom/adguard/corelibs/proxy/SplitStrategy;->SNI_RANDOM:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/adguard/corelibs/proxy/SplitStrategy;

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
    new-instance v0, Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 2
    .line 3
    const-string v1, "TCP_FIXED"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/corelibs/proxy/SplitStrategy;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/corelibs/proxy/SplitStrategy;->TCP_FIXED:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 12
    .line 13
    const-string v1, "FIXED"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/proxy/SplitStrategy;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/corelibs/proxy/SplitStrategy;->FIXED:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 22
    .line 23
    const-string v1, "SNI_START"

    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/proxy/SplitStrategy;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/corelibs/proxy/SplitStrategy;->SNI_START:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 32
    .line 33
    const-string v1, "SNI_END"

    .line 34
    .line 35
    const/4 v3, 0x3

    .line 36
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/proxy/SplitStrategy;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/adguard/corelibs/proxy/SplitStrategy;->SNI_END:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 40
    .line 41
    new-instance v0, Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 42
    .line 43
    const-string v1, "SNI_MIDDLE"

    .line 44
    .line 45
    const/4 v3, 0x4

    .line 46
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/proxy/SplitStrategy;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/adguard/corelibs/proxy/SplitStrategy;->SNI_MIDDLE:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 50
    .line 51
    new-instance v0, Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 52
    .line 53
    const-string v1, "SNI_RANDOM"

    .line 54
    .line 55
    const/4 v3, 0x5

    .line 56
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/proxy/SplitStrategy;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/adguard/corelibs/proxy/SplitStrategy;->SNI_RANDOM:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 60
    .line 61
    invoke-static {}, Lcom/adguard/corelibs/proxy/SplitStrategy;->$values()[Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lcom/adguard/corelibs/proxy/SplitStrategy;->$VALUES:[Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 66
    .line 67
    new-instance v0, Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 70
    .line 71
    .line 72
    sput-object v0, Lcom/adguard/corelibs/proxy/SplitStrategy;->map:Ljava/util/Map;

    .line 73
    .line 74
    invoke-static {}, Lcom/adguard/corelibs/proxy/SplitStrategy;->values()[Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    array-length v1, v0

    .line 79
    :goto_0
    if-ge v2, v1, :cond_0

    .line 80
    .line 81
    aget-object v3, v0, v2

    .line 82
    .line 83
    sget-object v4, Lcom/adguard/corelibs/proxy/SplitStrategy;->map:Ljava/util/Map;

    .line 84
    .line 85
    iget v5, v3, Lcom/adguard/corelibs/proxy/SplitStrategy;->code:I

    .line 86
    .line 87
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    add-int/lit8 v2, v2, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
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
    iput p3, p0, Lcom/adguard/corelibs/proxy/SplitStrategy;->code:I

    .line 5
    .line 6
    return-void
.end method

.method public static fromCode(I)Lcom/adguard/corelibs/proxy/SplitStrategy;
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/SplitStrategy;->map:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object v1, Lcom/adguard/corelibs/proxy/SplitStrategy;->TCP_FIXED:Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 8
    .line 9
    invoke-interface {v0, p0, v1}, Ljava/util/Map;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 14
    .line 15
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/corelibs/proxy/SplitStrategy;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/corelibs/proxy/SplitStrategy;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/SplitStrategy;->$VALUES:[Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/corelibs/proxy/SplitStrategy;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/corelibs/proxy/SplitStrategy;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/SplitStrategy;->code:I

    .line 2
    .line 3
    return v0
.end method
