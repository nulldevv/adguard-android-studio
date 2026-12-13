.class public final enum LB5/a;
.super Ljava/lang/Enum;
.source "FileType.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LB5/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LB5/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\u0008\u0012\u0008\u0086\u0081\u0002\u0018\u0000 \u000b2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000cB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u0011\u0010\n\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008\t\u0010\u0008j\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012j\u0002\u0008\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "LB5/a;",
        "",
        "",
        "extension",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Ljava/lang/String;",
        "getExtension",
        "()Ljava/lang/String;",
        "getExtensionWithDot",
        "extensionWithDot",
        "Companion",
        "a",
        "Zip",
        "Txt",
        "Json",
        "Binary",
        "Manifest",
        "Db",
        "Plist",
        "common_release"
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

.field private static final synthetic $VALUES:[LB5/a;

.field public static final enum Binary:LB5/a;

.field public static final Companion:LB5/a$a;

.field public static final enum Db:LB5/a;

.field public static final enum Json:LB5/a;

.field public static final enum Manifest:LB5/a;

.field public static final enum Plist:LB5/a;

.field public static final enum Txt:LB5/a;

.field public static final enum Zip:LB5/a;


# instance fields
.field private final extension:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[LB5/a;
    .locals 7

    .line 1
    sget-object v0, LB5/a;->Zip:LB5/a;

    .line 2
    .line 3
    sget-object v1, LB5/a;->Txt:LB5/a;

    .line 4
    .line 5
    sget-object v2, LB5/a;->Json:LB5/a;

    .line 6
    .line 7
    sget-object v3, LB5/a;->Binary:LB5/a;

    .line 8
    .line 9
    sget-object v4, LB5/a;->Manifest:LB5/a;

    .line 10
    .line 11
    sget-object v5, LB5/a;->Db:LB5/a;

    .line 12
    .line 13
    sget-object v6, LB5/a;->Plist:LB5/a;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [LB5/a;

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
    new-instance v0, LB5/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "zip"

    .line 5
    .line 6
    const-string v3, "Zip"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LB5/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LB5/a;->Zip:LB5/a;

    .line 12
    .line 13
    new-instance v0, LB5/a;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "txt"

    .line 17
    .line 18
    const-string v3, "Txt"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, LB5/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LB5/a;->Txt:LB5/a;

    .line 24
    .line 25
    new-instance v0, LB5/a;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "json"

    .line 29
    .line 30
    const-string v3, "Json"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, LB5/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, LB5/a;->Json:LB5/a;

    .line 36
    .line 37
    new-instance v0, LB5/a;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "bin"

    .line 41
    .line 42
    const-string v3, "Binary"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, LB5/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, LB5/a;->Binary:LB5/a;

    .line 48
    .line 49
    new-instance v0, LB5/a;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "mf"

    .line 53
    .line 54
    const-string v3, "Manifest"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, LB5/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LB5/a;->Manifest:LB5/a;

    .line 60
    .line 61
    new-instance v0, LB5/a;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const-string v2, "db"

    .line 65
    .line 66
    const-string v3, "Db"

    .line 67
    .line 68
    invoke-direct {v0, v3, v1, v2}, LB5/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, LB5/a;->Db:LB5/a;

    .line 72
    .line 73
    new-instance v0, LB5/a;

    .line 74
    .line 75
    const/4 v1, 0x6

    .line 76
    const-string v2, "plist"

    .line 77
    .line 78
    const-string v3, "Plist"

    .line 79
    .line 80
    invoke-direct {v0, v3, v1, v2}, LB5/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, LB5/a;->Plist:LB5/a;

    .line 84
    .line 85
    invoke-static {}, LB5/a;->$values()[LB5/a;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sput-object v0, LB5/a;->$VALUES:[LB5/a;

    .line 90
    .line 91
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sput-object v0, LB5/a;->$ENTRIES:Lm7/a;

    .line 96
    .line 97
    new-instance v0, LB5/a$a;

    .line 98
    .line 99
    const/4 v1, 0x0

    .line 100
    invoke-direct {v0, v1}, LB5/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 101
    .line 102
    .line 103
    sput-object v0, LB5/a;->Companion:LB5/a$a;

    .line 104
    .line 105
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
    iput-object p3, p0, LB5/a;->extension:Ljava/lang/String;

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
            "LB5/a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LB5/a;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LB5/a;
    .locals 1

    .line 1
    const-class v0, LB5/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LB5/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LB5/a;
    .locals 1

    .line 1
    sget-object v0, LB5/a;->$VALUES:[LB5/a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LB5/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getExtension()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LB5/a;->extension:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getExtensionWithDot()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LB5/a;->extension:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "."

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method
