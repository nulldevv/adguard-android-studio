.class public final enum Ld1/b$b;
.super Ljava/lang/Enum;
.source "AggregatedCompaniesStatisticsAssistant.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ld1/b$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000b\u0008\u0082\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Ld1/b$b;",
        "",
        "",
        "",
        "key",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Ljava/lang/String;",
        "getKey",
        "()Ljava/lang/String;",
        "ColumnCompany",
        "ColumnBlockedAds",
        "ColumnBlockedTrackers",
        "ColumnTotalRequests",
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

.field private static final synthetic $VALUES:[Ld1/b$b;

.field public static final enum ColumnBlockedAds:Ld1/b$b;

.field public static final enum ColumnBlockedTrackers:Ld1/b$b;

.field public static final enum ColumnCompany:Ld1/b$b;

.field public static final enum ColumnTotalRequests:Ld1/b$b;


# instance fields
.field private final key:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[Ld1/b$b;
    .locals 4

    .line 1
    sget-object v0, Ld1/b$b;->ColumnCompany:Ld1/b$b;

    .line 2
    .line 3
    sget-object v1, Ld1/b$b;->ColumnBlockedAds:Ld1/b$b;

    .line 4
    .line 5
    sget-object v2, Ld1/b$b;->ColumnBlockedTrackers:Ld1/b$b;

    .line 6
    .line 7
    sget-object v3, Ld1/b$b;->ColumnTotalRequests:Ld1/b$b;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Ld1/b$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Ld1/b$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "company"

    .line 5
    .line 6
    const-string v3, "ColumnCompany"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Ld1/b$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Ld1/b$b;->ColumnCompany:Ld1/b$b;

    .line 12
    .line 13
    new-instance v0, Ld1/b$b;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "blockedAds"

    .line 17
    .line 18
    const-string v3, "ColumnBlockedAds"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Ld1/b$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Ld1/b$b;->ColumnBlockedAds:Ld1/b$b;

    .line 24
    .line 25
    new-instance v0, Ld1/b$b;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "blockedTrackers"

    .line 29
    .line 30
    const-string v3, "ColumnBlockedTrackers"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Ld1/b$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Ld1/b$b;->ColumnBlockedTrackers:Ld1/b$b;

    .line 36
    .line 37
    new-instance v0, Ld1/b$b;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string/jumbo v2, "totalRequests"

    .line 41
    .line 42
    .line 43
    const-string v3, "ColumnTotalRequests"

    .line 44
    .line 45
    invoke-direct {v0, v3, v1, v2}, Ld1/b$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 46
    .line 47
    .line 48
    sput-object v0, Ld1/b$b;->ColumnTotalRequests:Ld1/b$b;

    .line 49
    .line 50
    invoke-static {}, Ld1/b$b;->$values()[Ld1/b$b;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sput-object v0, Ld1/b$b;->$VALUES:[Ld1/b$b;

    .line 55
    .line 56
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    sput-object v0, Ld1/b$b;->$ENTRIES:Lm7/a;

    .line 61
    .line 62
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Ld1/b$b;->key:Ljava/lang/String;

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
            "Ld1/b$b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ld1/b$b;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Ld1/b$b;
    .locals 1

    .line 1
    const-class v0, Ld1/b$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ld1/b$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ld1/b$b;
    .locals 1

    .line 1
    sget-object v0, Ld1/b$b;->$VALUES:[Ld1/b$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ld1/b$b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ld1/b$b;->key:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
