.class public final enum LE/g;
.super Ljava/lang/Enum;
.source "FilterRequestType.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LE/g;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000c\u0008\u0086\u0081\u0002\u0018\u0000 \u00072\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0008B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "LE/g;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "",
        "toJsonString",
        "()Ljava/lang/String;",
        "Companion",
        "a",
        "Regular",
        "Blocked",
        "Failed",
        "Modified",
        "Whitelisted",
        "Bypassed",
        "MetaModified",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lu6/a;

.field private static final synthetic $VALUES:[LE/g;

.field public static final enum Blocked:LE/g;

.field public static final enum Bypassed:LE/g;

.field public static final Companion:LE/g$a;

.field public static final enum Failed:LE/g;

.field public static final enum MetaModified:LE/g;

.field public static final enum Modified:LE/g;

.field public static final enum Regular:LE/g;

.field public static final enum Whitelisted:LE/g;


# direct methods
.method private static final synthetic $values()[LE/g;
    .locals 7

    .line 1
    sget-object v0, LE/g;->Regular:LE/g;

    .line 2
    .line 3
    sget-object v1, LE/g;->Blocked:LE/g;

    .line 4
    .line 5
    sget-object v2, LE/g;->Failed:LE/g;

    .line 6
    .line 7
    sget-object v3, LE/g;->Modified:LE/g;

    .line 8
    .line 9
    sget-object v4, LE/g;->Whitelisted:LE/g;

    .line 10
    .line 11
    sget-object v5, LE/g;->Bypassed:LE/g;

    .line 12
    .line 13
    sget-object v6, LE/g;->MetaModified:LE/g;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [LE/g;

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
    new-instance v0, LE/g;

    .line 2
    .line 3
    const-string v1, "Regular"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LE/g;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LE/g;->Regular:LE/g;

    .line 10
    .line 11
    new-instance v0, LE/g;

    .line 12
    .line 13
    const-string v1, "Blocked"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, LE/g;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LE/g;->Blocked:LE/g;

    .line 20
    .line 21
    new-instance v0, LE/g;

    .line 22
    .line 23
    const-string v1, "Failed"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, LE/g;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LE/g;->Failed:LE/g;

    .line 30
    .line 31
    new-instance v0, LE/g;

    .line 32
    .line 33
    const-string v1, "Modified"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, LE/g;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LE/g;->Modified:LE/g;

    .line 40
    .line 41
    new-instance v0, LE/g;

    .line 42
    .line 43
    const-string v1, "Whitelisted"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, LE/g;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, LE/g;->Whitelisted:LE/g;

    .line 50
    .line 51
    new-instance v0, LE/g;

    .line 52
    .line 53
    const-string v1, "Bypassed"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, LE/g;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LE/g;->Bypassed:LE/g;

    .line 60
    .line 61
    new-instance v0, LE/g;

    .line 62
    .line 63
    const-string v1, "MetaModified"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, LE/g;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v0, LE/g;->MetaModified:LE/g;

    .line 70
    .line 71
    invoke-static {}, LE/g;->$values()[LE/g;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, LE/g;->$VALUES:[LE/g;

    .line 76
    .line 77
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sput-object v0, LE/g;->$ENTRIES:Lu6/a;

    .line 82
    .line 83
    new-instance v0, LE/g$a;

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    invoke-direct {v0, v1}, LE/g$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 87
    .line 88
    .line 89
    sput-object v0, LE/g;->Companion:LE/g$a;

    .line 90
    .line 91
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

.method public static getEntries()Lu6/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lu6/a<",
            "LE/g;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LE/g;->$ENTRIES:Lu6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LE/g;
    .locals 1

    .line 1
    const-class v0, LE/g;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LE/g;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LE/g;
    .locals 1

    .line 1
    sget-object v0, LE/g;->$VALUES:[LE/g;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LE/g;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final toJsonString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
