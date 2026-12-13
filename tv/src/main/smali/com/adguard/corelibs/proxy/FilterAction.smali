.class public final enum Lcom/adguard/corelibs/proxy/FilterAction;
.super Ljava/lang/Enum;
.source "FilterAction.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/corelibs/proxy/FilterAction;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/corelibs/proxy/FilterAction;

.field public static final enum BYPASS:Lcom/adguard/corelibs/proxy/FilterAction;

.field public static final enum BYPASS_HTTPS:Lcom/adguard/corelibs/proxy/FilterAction;

.field public static final enum DEFAULT:Lcom/adguard/corelibs/proxy/FilterAction;

.field public static final enum REJECT:Lcom/adguard/corelibs/proxy/FilterAction;

.field private static final map:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/adguard/corelibs/proxy/FilterAction;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final code:I


# direct methods
.method private static synthetic $values()[Lcom/adguard/corelibs/proxy/FilterAction;
    .locals 4

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/FilterAction;->DEFAULT:Lcom/adguard/corelibs/proxy/FilterAction;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/corelibs/proxy/FilterAction;->BYPASS:Lcom/adguard/corelibs/proxy/FilterAction;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/corelibs/proxy/FilterAction;->BYPASS_HTTPS:Lcom/adguard/corelibs/proxy/FilterAction;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/corelibs/proxy/FilterAction;->REJECT:Lcom/adguard/corelibs/proxy/FilterAction;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/adguard/corelibs/proxy/FilterAction;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/FilterAction;

    .line 2
    .line 3
    const-string v1, "DEFAULT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/corelibs/proxy/FilterAction;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/corelibs/proxy/FilterAction;->DEFAULT:Lcom/adguard/corelibs/proxy/FilterAction;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/corelibs/proxy/FilterAction;

    .line 12
    .line 13
    const-string v1, "BYPASS"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/proxy/FilterAction;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/corelibs/proxy/FilterAction;->BYPASS:Lcom/adguard/corelibs/proxy/FilterAction;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/corelibs/proxy/FilterAction;

    .line 22
    .line 23
    const-string v1, "BYPASS_HTTPS"

    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/proxy/FilterAction;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/corelibs/proxy/FilterAction;->BYPASS_HTTPS:Lcom/adguard/corelibs/proxy/FilterAction;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/corelibs/proxy/FilterAction;

    .line 32
    .line 33
    const-string v1, "REJECT"

    .line 34
    .line 35
    const/4 v3, 0x3

    .line 36
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/proxy/FilterAction;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/adguard/corelibs/proxy/FilterAction;->REJECT:Lcom/adguard/corelibs/proxy/FilterAction;

    .line 40
    .line 41
    invoke-static {}, Lcom/adguard/corelibs/proxy/FilterAction;->$values()[Lcom/adguard/corelibs/proxy/FilterAction;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/adguard/corelibs/proxy/FilterAction;->$VALUES:[Lcom/adguard/corelibs/proxy/FilterAction;

    .line 46
    .line 47
    new-instance v0, Ljava/util/HashMap;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 50
    .line 51
    .line 52
    sput-object v0, Lcom/adguard/corelibs/proxy/FilterAction;->map:Ljava/util/Map;

    .line 53
    .line 54
    invoke-static {}, Lcom/adguard/corelibs/proxy/FilterAction;->values()[Lcom/adguard/corelibs/proxy/FilterAction;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    array-length v1, v0

    .line 59
    :goto_0
    if-ge v2, v1, :cond_0

    .line 60
    .line 61
    aget-object v3, v0, v2

    .line 62
    .line 63
    sget-object v4, Lcom/adguard/corelibs/proxy/FilterAction;->map:Ljava/util/Map;

    .line 64
    .line 65
    iget v5, v3, Lcom/adguard/corelibs/proxy/FilterAction;->code:I

    .line 66
    .line 67
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    add-int/lit8 v2, v2, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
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
    iput p3, p0, Lcom/adguard/corelibs/proxy/FilterAction;->code:I

    .line 5
    .line 6
    return-void
.end method

.method public static getByCode(I)Lcom/adguard/corelibs/proxy/FilterAction;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/FilterAction;->map:Ljava/util/Map;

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
    check-cast v0, Lcom/adguard/corelibs/proxy/FilterAction;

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
    const-string v2, "Invalid filter action code "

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

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/corelibs/proxy/FilterAction;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/corelibs/proxy/FilterAction;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/corelibs/proxy/FilterAction;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/corelibs/proxy/FilterAction;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/FilterAction;->$VALUES:[Lcom/adguard/corelibs/proxy/FilterAction;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/corelibs/proxy/FilterAction;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/corelibs/proxy/FilterAction;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/proxy/FilterAction;->code:I

    .line 2
    .line 3
    return v0
.end method
