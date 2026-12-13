.class public final enum LL1/H;
.super Ljava/lang/Enum;
.source "SearchEngine_N93_3707ec4543.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LL1/H;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\r\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "LL1/H;",
        "",
        "",
        "code",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "getCode",
        "()I",
        "DuckDuckGo",
        "Google",
        "Bing",
        "Yahoo",
        "Baidu",
        "Yandex",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lm7/a;

.field private static final synthetic $VALUES:[LL1/H;

.field public static final enum Baidu:LL1/H;

.field public static final enum Bing:LL1/H;

.field public static final enum DuckDuckGo:LL1/H;

.field public static final enum Google:LL1/H;

.field public static final enum Yahoo:LL1/H;

.field public static final enum Yandex:LL1/H;


# instance fields
.field private final code:I


# direct methods
.method private static final synthetic $values()[LL1/H;
    .locals 6

    .line 1
    sget-object v0, LL1/H;->DuckDuckGo:LL1/H;

    .line 2
    .line 3
    sget-object v1, LL1/H;->Google:LL1/H;

    .line 4
    .line 5
    sget-object v2, LL1/H;->Bing:LL1/H;

    .line 6
    .line 7
    sget-object v3, LL1/H;->Yahoo:LL1/H;

    .line 8
    .line 9
    sget-object v4, LL1/H;->Baidu:LL1/H;

    .line 10
    .line 11
    sget-object v5, LL1/H;->Yandex:LL1/H;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [LL1/H;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LL1/H;

    .line 2
    .line 3
    const-string v1, "DuckDuckGo"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, LL1/H;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LL1/H;->DuckDuckGo:LL1/H;

    .line 10
    .line 11
    new-instance v0, LL1/H;

    .line 12
    .line 13
    const-string v1, "Google"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, LL1/H;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LL1/H;->Google:LL1/H;

    .line 20
    .line 21
    new-instance v0, LL1/H;

    .line 22
    .line 23
    const-string v1, "Bing"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, LL1/H;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LL1/H;->Bing:LL1/H;

    .line 30
    .line 31
    new-instance v0, LL1/H;

    .line 32
    .line 33
    const-string v1, "Yahoo"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, LL1/H;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LL1/H;->Yahoo:LL1/H;

    .line 40
    .line 41
    new-instance v0, LL1/H;

    .line 42
    .line 43
    const-string v1, "Baidu"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, LL1/H;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, LL1/H;->Baidu:LL1/H;

    .line 50
    .line 51
    new-instance v0, LL1/H;

    .line 52
    .line 53
    const-string v1, "Yandex"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2, v2}, LL1/H;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LL1/H;->Yandex:LL1/H;

    .line 60
    .line 61
    invoke-static {}, LL1/H;->$values()[LL1/H;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, LL1/H;->$VALUES:[LL1/H;

    .line 66
    .line 67
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, LL1/H;->$ENTRIES:Lm7/a;

    .line 72
    .line 73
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
    iput p3, p0, LL1/H;->code:I

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "LL1/H;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LL1/H;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LL1/H;
    .locals 1

    .line 1
    const-class v0, LL1/H;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LL1/H;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LL1/H;
    .locals 1

    .line 1
    sget-object v0, LL1/H;->$VALUES:[LL1/H;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LL1/H;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getCode()I
    .locals 1

    .line 1
    iget v0, p0, LL1/H;->code:I

    .line 2
    .line 3
    return v0
.end method
