.class public final enum Lcom/adguard/corelibs/proxy/ModifiedContentReason;
.super Ljava/lang/Enum;
.source "ModifiedContentReason.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/corelibs/proxy/ModifiedContentReason;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/corelibs/proxy/ModifiedContentReason;

.field public static final enum COSMETIC_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

.field public static final enum HLS_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

.field public static final enum HTML_ELEM_REMOVED:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

.field public static final enum JSONPRUNE_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

.field public static final enum NONE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

.field public static final enum REPLACE_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

.field public static final enum SERVICE_WORKER_INJECT:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

.field public static final enum XMLPRUNE_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;


# instance fields
.field private final rawValue:I


# direct methods
.method private static synthetic $values()[Lcom/adguard/corelibs/proxy/ModifiedContentReason;
    .locals 8

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->NONE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->REPLACE_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->HTML_ELEM_REMOVED:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->COSMETIC_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->HLS_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 10
    .line 11
    sget-object v5, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->JSONPRUNE_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 12
    .line 13
    sget-object v6, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->XMLPRUNE_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 14
    .line 15
    sget-object v7, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->SERVICE_WORKER_INJECT:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 16
    .line 17
    filled-new-array/range {v0 .. v7}, [Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/corelibs/proxy/ModifiedContentReason;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->NONE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 12
    .line 13
    const-string v1, "REPLACE_RULE"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/corelibs/proxy/ModifiedContentReason;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->REPLACE_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 22
    .line 23
    const-string v1, "HTML_ELEM_REMOVED"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/corelibs/proxy/ModifiedContentReason;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->HTML_ELEM_REMOVED:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 32
    .line 33
    const-string v1, "COSMETIC_RULE"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    const/4 v3, 0x4

    .line 37
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/corelibs/proxy/ModifiedContentReason;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->COSMETIC_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 41
    .line 42
    new-instance v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 43
    .line 44
    const-string v1, "HLS_RULE"

    .line 45
    .line 46
    const/16 v2, 0x8

    .line 47
    .line 48
    invoke-direct {v0, v1, v3, v2}, Lcom/adguard/corelibs/proxy/ModifiedContentReason;-><init>(Ljava/lang/String;II)V

    .line 49
    .line 50
    .line 51
    sput-object v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->HLS_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 52
    .line 53
    new-instance v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 54
    .line 55
    const/4 v1, 0x5

    .line 56
    const/16 v2, 0x10

    .line 57
    .line 58
    const-string v3, "JSONPRUNE_RULE"

    .line 59
    .line 60
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/corelibs/proxy/ModifiedContentReason;-><init>(Ljava/lang/String;II)V

    .line 61
    .line 62
    .line 63
    sput-object v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->JSONPRUNE_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 64
    .line 65
    new-instance v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 66
    .line 67
    const/4 v1, 0x6

    .line 68
    const/16 v2, 0x20

    .line 69
    .line 70
    const-string v3, "XMLPRUNE_RULE"

    .line 71
    .line 72
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/corelibs/proxy/ModifiedContentReason;-><init>(Ljava/lang/String;II)V

    .line 73
    .line 74
    .line 75
    sput-object v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->XMLPRUNE_RULE:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 76
    .line 77
    new-instance v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 78
    .line 79
    const/4 v1, 0x7

    .line 80
    const/16 v2, 0x40

    .line 81
    .line 82
    const-string v3, "SERVICE_WORKER_INJECT"

    .line 83
    .line 84
    invoke-direct {v0, v3, v1, v2}, Lcom/adguard/corelibs/proxy/ModifiedContentReason;-><init>(Ljava/lang/String;II)V

    .line 85
    .line 86
    .line 87
    sput-object v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->SERVICE_WORKER_INJECT:Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 88
    .line 89
    invoke-static {}, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->$values()[Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    sput-object v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->$VALUES:[Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 94
    .line 95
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
    iput p3, p0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->rawValue:I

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
            "Lcom/adguard/corelibs/proxy/ModifiedContentReason;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->values()[Lcom/adguard/corelibs/proxy/ModifiedContentReason;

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
    iget v5, v4, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->rawValue:I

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

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/corelibs/proxy/ModifiedContentReason;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/corelibs/proxy/ModifiedContentReason;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/ModifiedContentReason;->$VALUES:[Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/corelibs/proxy/ModifiedContentReason;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/corelibs/proxy/ModifiedContentReason;

    .line 8
    .line 9
    return-object v0
.end method
