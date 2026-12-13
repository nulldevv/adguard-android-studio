.class final enum Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;
.super Ljava/lang/Enum;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lch/qos/logback/core/pattern/parser/TokenStream;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "TokenizerState"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

.field public static final enum FORMAT_MODIFIER_STATE:Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

.field public static final enum KEYWORD_STATE:Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

.field public static final enum LITERAL_STATE:Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

.field public static final enum OPTION_STATE:Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

.field public static final enum RIGHT_PARENTHESIS_STATE:Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 2
    .line 3
    const-string v1, "LITERAL_STATE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;->LITERAL_STATE:Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 10
    .line 11
    new-instance v1, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 12
    .line 13
    const-string v2, "FORMAT_MODIFIER_STATE"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;->FORMAT_MODIFIER_STATE:Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 20
    .line 21
    new-instance v2, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 22
    .line 23
    const-string v3, "KEYWORD_STATE"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;->KEYWORD_STATE:Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 30
    .line 31
    new-instance v3, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 32
    .line 33
    const-string v4, "OPTION_STATE"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;->OPTION_STATE:Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 40
    .line 41
    new-instance v4, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 42
    .line 43
    const-string v5, "RIGHT_PARENTHESIS_STATE"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;->RIGHT_PARENTHESIS_STATE:Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 50
    .line 51
    filled-new-array {v0, v1, v2, v3, v4}, [Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;->$VALUES:[Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 56
    .line 57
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

.method public static valueOf(Ljava/lang/String;)Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;
    .locals 1

    .line 1
    const-class v0, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;
    .locals 1

    .line 1
    sget-object v0, Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;->$VALUES:[Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lch/qos/logback/core/pattern/parser/TokenStream$TokenizerState;

    .line 8
    .line 9
    return-object v0
.end method
