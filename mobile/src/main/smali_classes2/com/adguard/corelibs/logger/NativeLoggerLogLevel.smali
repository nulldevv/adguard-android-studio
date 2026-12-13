.class public final enum Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;
.super Ljava/lang/Enum;
.source "NativeLoggerLogLevel.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

.field public static final enum DEBUG:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

.field public static final enum ERROR:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

.field public static final enum INFO:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

.field public static final enum TRACE:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

.field public static final enum WARN:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

.field private static final map:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final code:I


# direct methods
.method private static synthetic $values()[Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;
    .locals 5

    .line 1
    sget-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->ERROR:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->WARN:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->INFO:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->DEBUG:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->TRACE:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 2
    .line 3
    const-string v1, "ERROR"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->ERROR:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 12
    .line 13
    const-string v1, "WARN"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->WARN:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 22
    .line 23
    const-string v1, "INFO"

    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->INFO:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 32
    .line 33
    const-string v1, "DEBUG"

    .line 34
    .line 35
    const/4 v3, 0x3

    .line 36
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->DEBUG:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 40
    .line 41
    new-instance v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 42
    .line 43
    const-string v1, "TRACE"

    .line 44
    .line 45
    const/4 v3, 0x4

    .line 46
    invoke-direct {v0, v1, v3, v3}, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->TRACE:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 50
    .line 51
    invoke-static {}, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->$values()[Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->$VALUES:[Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 56
    .line 57
    new-instance v0, Ljava/util/HashMap;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 60
    .line 61
    .line 62
    sput-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->map:Ljava/util/Map;

    .line 63
    .line 64
    invoke-static {}, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->values()[Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    array-length v1, v0

    .line 69
    :goto_0
    if-ge v2, v1, :cond_0

    .line 70
    .line 71
    aget-object v3, v0, v2

    .line 72
    .line 73
    sget-object v4, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->map:Ljava/util/Map;

    .line 74
    .line 75
    iget v5, v3, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->code:I

    .line 76
    .line 77
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    add-int/lit8 v2, v2, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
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
    iput p3, p0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->code:I

    .line 5
    .line 6
    return-void
.end method

.method public static getByCode(I)Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->map:Ljava/util/Map;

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
    check-cast v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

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
    const-string v2, "Invalid log level code "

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

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->$VALUES:[Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->code:I

    .line 2
    .line 3
    return v0
.end method
