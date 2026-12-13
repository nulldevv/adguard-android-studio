.class public final enum Lcom/adguard/android/model/private_browser/SearchEngine;
.super Ljava/lang/Enum;
.source "SearchEngine.kt"

# interfaces
.implements Lx5/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/model/private_browser/SearchEngine$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/model/private_browser/SearchEngine;",
        ">;",
        "Lx5/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000e\u0008\u0086\u0081\u0002\u0018\u0000 \n2\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/adguard/android/model/private_browser/SearchEngine;",
        "",
        "Lx5/e;",
        "",
        "code",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "getCode",
        "()I",
        "Companion",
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

.field private static final synthetic $VALUES:[Lcom/adguard/android/model/private_browser/SearchEngine;

.field public static final enum Baidu:Lcom/adguard/android/model/private_browser/SearchEngine;

.field public static final enum Bing:Lcom/adguard/android/model/private_browser/SearchEngine;

.field public static final Companion:Lcom/adguard/android/model/private_browser/SearchEngine$Companion;

.field public static final enum DuckDuckGo:Lcom/adguard/android/model/private_browser/SearchEngine;

.field public static final enum Google:Lcom/adguard/android/model/private_browser/SearchEngine;

.field public static final enum Yahoo:Lcom/adguard/android/model/private_browser/SearchEngine;

.field public static final enum Yandex:Lcom/adguard/android/model/private_browser/SearchEngine;


# instance fields
.field private final code:I


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/model/private_browser/SearchEngine;
    .locals 6

    .line 1
    sget-object v0, Lcom/adguard/android/model/private_browser/SearchEngine;->DuckDuckGo:Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/model/private_browser/SearchEngine;->Google:Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/model/private_browser/SearchEngine;->Bing:Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/android/model/private_browser/SearchEngine;->Yahoo:Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/android/model/private_browser/SearchEngine;->Baidu:Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 10
    .line 11
    sget-object v5, Lcom/adguard/android/model/private_browser/SearchEngine;->Yandex:Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/adguard/android/model/private_browser/SearchEngine;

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
    new-instance v0, Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 2
    .line 3
    const-string v1, "DuckDuckGo"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/android/model/private_browser/SearchEngine;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/android/model/private_browser/SearchEngine;->DuckDuckGo:Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 12
    .line 13
    const-string v1, "Google"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/android/model/private_browser/SearchEngine;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/android/model/private_browser/SearchEngine;->Google:Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 22
    .line 23
    const-string v1, "Bing"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/android/model/private_browser/SearchEngine;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/android/model/private_browser/SearchEngine;->Bing:Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 32
    .line 33
    const-string v1, "Yahoo"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/android/model/private_browser/SearchEngine;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/adguard/android/model/private_browser/SearchEngine;->Yahoo:Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 40
    .line 41
    new-instance v0, Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 42
    .line 43
    const-string v1, "Baidu"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/android/model/private_browser/SearchEngine;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/adguard/android/model/private_browser/SearchEngine;->Baidu:Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 50
    .line 51
    new-instance v0, Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 52
    .line 53
    const-string v1, "Yandex"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/android/model/private_browser/SearchEngine;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/adguard/android/model/private_browser/SearchEngine;->Yandex:Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 60
    .line 61
    invoke-static {}, Lcom/adguard/android/model/private_browser/SearchEngine;->$values()[Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lcom/adguard/android/model/private_browser/SearchEngine;->$VALUES:[Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 66
    .line 67
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, Lcom/adguard/android/model/private_browser/SearchEngine;->$ENTRIES:Lm7/a;

    .line 72
    .line 73
    new-instance v0, Lcom/adguard/android/model/private_browser/SearchEngine$Companion;

    .line 74
    .line 75
    const/4 v1, 0x0

    .line 76
    invoke-direct {v0, v1}, Lcom/adguard/android/model/private_browser/SearchEngine$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lcom/adguard/android/model/private_browser/SearchEngine;->Companion:Lcom/adguard/android/model/private_browser/SearchEngine$Companion;

    .line 80
    .line 81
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
    iput p3, p0, Lcom/adguard/android/model/private_browser/SearchEngine;->code:I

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
            "Lcom/adguard/android/model/private_browser/SearchEngine;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/model/private_browser/SearchEngine;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/model/private_browser/SearchEngine;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/model/private_browser/SearchEngine;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/model/private_browser/SearchEngine;->$VALUES:[Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/model/private_browser/SearchEngine;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/model/private_browser/SearchEngine;->code:I

    .line 2
    .line 3
    return v0
.end method
