.class public final enum Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;
.super Ljava/lang/Enum;
.source "FilteringLogAction.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Option"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

.field public static final enum ALL_DOMAINS:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

.field public static final enum APPNAME:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

.field public static final enum IMPORTANT:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

.field public static final enum REMOVEPARAM:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

.field public static final enum THIRDPARTY:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;


# instance fields
.field final value:I


# direct methods
.method private static synthetic $values()[Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;
    .locals 5

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->ALL_DOMAINS:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->IMPORTANT:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->THIRDPARTY:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->APPNAME:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->REMOVEPARAM:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 2
    .line 3
    const-string v1, "ALL_DOMAINS"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->ALL_DOMAINS:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 11
    .line 12
    new-instance v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 13
    .line 14
    const-string v1, "IMPORTANT"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->IMPORTANT:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 21
    .line 22
    new-instance v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 23
    .line 24
    const-string v1, "THIRDPARTY"

    .line 25
    .line 26
    const/4 v3, 0x4

    .line 27
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->THIRDPARTY:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 31
    .line 32
    new-instance v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 33
    .line 34
    const/4 v1, 0x3

    .line 35
    const/16 v2, 0x8

    .line 36
    .line 37
    const-string v4, "APPNAME"

    .line 38
    .line 39
    invoke-direct {v0, v4, v1, v2}, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;-><init>(Ljava/lang/String;II)V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->APPNAME:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 43
    .line 44
    new-instance v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 45
    .line 46
    const-string v1, "REMOVEPARAM"

    .line 47
    .line 48
    const/16 v2, 0x10

    .line 49
    .line 50
    invoke-direct {v0, v1, v3, v2}, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;-><init>(Ljava/lang/String;II)V

    .line 51
    .line 52
    .line 53
    sput-object v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->REMOVEPARAM:Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 54
    .line 55
    invoke-static {}, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->$values()[Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->$VALUES:[Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 60
    .line 61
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
    iput p3, p0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static fromValues(I)Ljava/util/EnumSet;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/EnumSet<",
            "Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->values()[Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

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
    if-ge v3, v2, :cond_1

    .line 14
    .line 15
    aget-object v4, v1, v3

    .line 16
    .line 17
    iget v5, v4, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->value:I

    .line 18
    .line 19
    and-int/2addr v5, p0

    .line 20
    if-eqz v5, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, v4}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->$VALUES:[Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;

    .line 8
    .line 9
    return-object v0
.end method
