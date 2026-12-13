.class public final enum Lcom/adguard/filter/NativeFilterRule$RuleType;
.super Ljava/lang/Enum;
.source "NativeFilterRule.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/filter/NativeFilterRule;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "RuleType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/filter/NativeFilterRule$RuleType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/adguard/filter/NativeFilterRule$RuleType;

.field public static final enum BASIC_BLOCKING:Lcom/adguard/filter/NativeFilterRule$RuleType;

.field public static final enum BASIC_EXCEPTIONS:Lcom/adguard/filter/NativeFilterRule$RuleType;

.field public static final enum CONTENT:Lcom/adguard/filter/NativeFilterRule$RuleType;

.field public static final enum CSS_INJECTION:Lcom/adguard/filter/NativeFilterRule$RuleType;

.field public static final enum ELEMENT_HIDING:Lcom/adguard/filter/NativeFilterRule$RuleType;

.field public static final enum INVALID_RULE:Lcom/adguard/filter/NativeFilterRule$RuleType;

.field public static final enum SCRIPT:Lcom/adguard/filter/NativeFilterRule$RuleType;


# direct methods
.method private static synthetic $values()[Lcom/adguard/filter/NativeFilterRule$RuleType;
    .locals 7

    .line 1
    sget-object v0, Lcom/adguard/filter/NativeFilterRule$RuleType;->INVALID_RULE:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/filter/NativeFilterRule$RuleType;->BASIC_BLOCKING:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/filter/NativeFilterRule$RuleType;->BASIC_EXCEPTIONS:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/filter/NativeFilterRule$RuleType;->ELEMENT_HIDING:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/filter/NativeFilterRule$RuleType;->CSS_INJECTION:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 10
    .line 11
    sget-object v5, Lcom/adguard/filter/NativeFilterRule$RuleType;->SCRIPT:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 12
    .line 13
    sget-object v6, Lcom/adguard/filter/NativeFilterRule$RuleType;->CONTENT:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 2
    .line 3
    const-string v1, "INVALID_RULE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/adguard/filter/NativeFilterRule$RuleType;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/filter/NativeFilterRule$RuleType;->INVALID_RULE:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 12
    .line 13
    const-string v1, "BASIC_BLOCKING"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/adguard/filter/NativeFilterRule$RuleType;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/filter/NativeFilterRule$RuleType;->BASIC_BLOCKING:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 22
    .line 23
    const-string v1, "BASIC_EXCEPTIONS"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/adguard/filter/NativeFilterRule$RuleType;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/filter/NativeFilterRule$RuleType;->BASIC_EXCEPTIONS:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 32
    .line 33
    const-string v1, "ELEMENT_HIDING"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Lcom/adguard/filter/NativeFilterRule$RuleType;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/adguard/filter/NativeFilterRule$RuleType;->ELEMENT_HIDING:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 40
    .line 41
    new-instance v0, Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 42
    .line 43
    const-string v1, "CSS_INJECTION"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Lcom/adguard/filter/NativeFilterRule$RuleType;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/adguard/filter/NativeFilterRule$RuleType;->CSS_INJECTION:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 50
    .line 51
    new-instance v0, Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 52
    .line 53
    const-string v1, "SCRIPT"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Lcom/adguard/filter/NativeFilterRule$RuleType;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/adguard/filter/NativeFilterRule$RuleType;->SCRIPT:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 60
    .line 61
    new-instance v0, Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 62
    .line 63
    const-string v1, "CONTENT"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Lcom/adguard/filter/NativeFilterRule$RuleType;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/adguard/filter/NativeFilterRule$RuleType;->CONTENT:Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 70
    .line 71
    invoke-static {}, Lcom/adguard/filter/NativeFilterRule$RuleType;->$values()[Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Lcom/adguard/filter/NativeFilterRule$RuleType;->$VALUES:[Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 76
    .line 77
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule$RuleType;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/filter/NativeFilterRule$RuleType;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/filter/NativeFilterRule$RuleType;->$VALUES:[Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/adguard/filter/NativeFilterRule$RuleType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/filter/NativeFilterRule$RuleType;

    .line 8
    .line 9
    return-object v0
.end method
