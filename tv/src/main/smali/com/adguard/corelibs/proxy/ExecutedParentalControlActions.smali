.class public final enum Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;
.super Ljava/lang/Enum;
.source "ExecutedParentalControlActions.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

.field public static final enum BLOCKED:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

.field public static final enum CHECKED_BY_PARENTAL_CONTROL:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

.field public static final enum EXECUTABLE_DOWNLOAD_BLOCKED:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

.field public static final enum MODIFIED_BY_SAFE_SEARCH:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

.field public static final enum NONE:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;


# instance fields
.field private final rawValue:I


# direct methods
.method private static synthetic $values()[Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;
    .locals 5

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->NONE:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->BLOCKED:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->MODIFIED_BY_SAFE_SEARCH:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->EXECUTABLE_DOWNLOAD_BLOCKED:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->CHECKED_BY_PARENTAL_CONTROL:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->NONE:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 12
    .line 13
    const-string v1, "BLOCKED"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->BLOCKED:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 22
    .line 23
    const-string v1, "MODIFIED_BY_SAFE_SEARCH"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->MODIFIED_BY_SAFE_SEARCH:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 32
    .line 33
    const-string v1, "EXECUTABLE_DOWNLOAD_BLOCKED"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    const/4 v3, 0x4

    .line 37
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->EXECUTABLE_DOWNLOAD_BLOCKED:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 41
    .line 42
    new-instance v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 43
    .line 44
    const-string v1, "CHECKED_BY_PARENTAL_CONTROL"

    .line 45
    .line 46
    const/16 v2, 0x8

    .line 47
    .line 48
    invoke-direct {v0, v1, v3, v2}, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;-><init>(Ljava/lang/String;II)V

    .line 49
    .line 50
    .line 51
    sput-object v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->CHECKED_BY_PARENTAL_CONTROL:Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 52
    .line 53
    invoke-static {}, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->$values()[Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    sput-object v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->$VALUES:[Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 58
    .line 59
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
    iput p3, p0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->rawValue:I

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
            "Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->values()[Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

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
    iget v5, v4, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->rawValue:I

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

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->$VALUES:[Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/corelibs/proxy/ExecutedParentalControlActions;

    .line 8
    .line 9
    return-object v0
.end method
