.class public final enum LJ0/b;
.super Ljava/lang/Enum;
.source "PeriodicUpdateJobId.kt"

# interfaces
.implements LL3/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LJ0/b;",
        ">;",
        "LL3/a;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000e\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "LJ0/b;",
        "",
        "LL3/a;",
        "",
        "tag",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Ljava/lang/String;",
        "getTag",
        "()Ljava/lang/String;",
        "Unknown",
        "ApplicationUpdate",
        "Filters",
        "DnsFilters",
        "Extension",
        "Safebrowsing",
        "CrLiteDbUpdate",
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

.field private static final synthetic $VALUES:[LJ0/b;

.field public static final enum ApplicationUpdate:LJ0/b;

.field public static final enum CrLiteDbUpdate:LJ0/b;

.field public static final enum DnsFilters:LJ0/b;

.field public static final enum Extension:LJ0/b;

.field public static final enum Filters:LJ0/b;

.field public static final enum Safebrowsing:LJ0/b;

.field public static final enum Unknown:LJ0/b;


# instance fields
.field private final tag:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[LJ0/b;
    .locals 7

    .line 1
    sget-object v0, LJ0/b;->Unknown:LJ0/b;

    .line 2
    .line 3
    sget-object v1, LJ0/b;->ApplicationUpdate:LJ0/b;

    .line 4
    .line 5
    sget-object v2, LJ0/b;->Filters:LJ0/b;

    .line 6
    .line 7
    sget-object v3, LJ0/b;->DnsFilters:LJ0/b;

    .line 8
    .line 9
    sget-object v4, LJ0/b;->Extension:LJ0/b;

    .line 10
    .line 11
    sget-object v5, LJ0/b;->Safebrowsing:LJ0/b;

    .line 12
    .line 13
    sget-object v6, LJ0/b;->CrLiteDbUpdate:LJ0/b;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [LJ0/b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LJ0/b;

    .line 2
    .line 3
    const-string v1, "Unknown"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v1}, LJ0/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LJ0/b;->Unknown:LJ0/b;

    .line 10
    .line 11
    new-instance v0, LJ0/b;

    .line 12
    .line 13
    const-string v1, "ApplicationUpdate"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v1}, LJ0/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LJ0/b;->ApplicationUpdate:LJ0/b;

    .line 20
    .line 21
    new-instance v0, LJ0/b;

    .line 22
    .line 23
    const-string v1, "Filters"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v1}, LJ0/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LJ0/b;->Filters:LJ0/b;

    .line 30
    .line 31
    new-instance v0, LJ0/b;

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    const-string v2, "Dns filters"

    .line 35
    .line 36
    const-string v3, "DnsFilters"

    .line 37
    .line 38
    invoke-direct {v0, v3, v1, v2}, LJ0/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sput-object v0, LJ0/b;->DnsFilters:LJ0/b;

    .line 42
    .line 43
    new-instance v0, LJ0/b;

    .line 44
    .line 45
    const/4 v1, 0x4

    .line 46
    const-string v2, "Extensions"

    .line 47
    .line 48
    const-string v3, "Extension"

    .line 49
    .line 50
    invoke-direct {v0, v3, v1, v2}, LJ0/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sput-object v0, LJ0/b;->Extension:LJ0/b;

    .line 54
    .line 55
    new-instance v0, LJ0/b;

    .line 56
    .line 57
    const-string v1, "Safebrowsing"

    .line 58
    .line 59
    const/4 v2, 0x5

    .line 60
    invoke-direct {v0, v1, v2, v1}, LJ0/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 61
    .line 62
    .line 63
    sput-object v0, LJ0/b;->Safebrowsing:LJ0/b;

    .line 64
    .line 65
    new-instance v0, LJ0/b;

    .line 66
    .line 67
    const/4 v1, 0x6

    .line 68
    const-string v2, "CRLite DB update"

    .line 69
    .line 70
    const-string v3, "CrLiteDbUpdate"

    .line 71
    .line 72
    invoke-direct {v0, v3, v1, v2}, LJ0/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 73
    .line 74
    .line 75
    sput-object v0, LJ0/b;->CrLiteDbUpdate:LJ0/b;

    .line 76
    .line 77
    invoke-static {}, LJ0/b;->$values()[LJ0/b;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sput-object v0, LJ0/b;->$VALUES:[LJ0/b;

    .line 82
    .line 83
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sput-object v0, LJ0/b;->$ENTRIES:Lm7/a;

    .line 88
    .line 89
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
    iput-object p3, p0, LJ0/b;->tag:Ljava/lang/String;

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
            "LJ0/b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LJ0/b;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LJ0/b;
    .locals 1

    .line 1
    const-class v0, LJ0/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LJ0/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LJ0/b;
    .locals 1

    .line 1
    sget-object v0, LJ0/b;->$VALUES:[LJ0/b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LJ0/b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getTag()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJ0/b;->tag:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
