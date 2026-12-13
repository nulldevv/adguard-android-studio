.class public final enum LB5/b;
.super Ljava/lang/Enum;
.source "MimeType.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LB5/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\u0008\u000b\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000c\u00a8\u0006\r"
    }
    d2 = {
        "LB5/b;",
        "",
        "",
        "mime",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Ljava/lang/String;",
        "getMime",
        "()Ljava/lang/String;",
        "Application_Json",
        "Application_OctetStream",
        "Application_Zip",
        "Text_Plain",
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

.field private static final synthetic $VALUES:[LB5/b;

.field public static final enum Application_Json:LB5/b;

.field public static final enum Application_OctetStream:LB5/b;

.field public static final enum Application_Zip:LB5/b;

.field public static final enum Text_Plain:LB5/b;


# instance fields
.field private final mime:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[LB5/b;
    .locals 4

    .line 1
    sget-object v0, LB5/b;->Application_Json:LB5/b;

    .line 2
    .line 3
    sget-object v1, LB5/b;->Application_OctetStream:LB5/b;

    .line 4
    .line 5
    sget-object v2, LB5/b;->Application_Zip:LB5/b;

    .line 6
    .line 7
    sget-object v3, LB5/b;->Text_Plain:LB5/b;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [LB5/b;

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
    new-instance v0, LB5/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "application/json"

    .line 5
    .line 6
    const-string v3, "Application_Json"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LB5/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LB5/b;->Application_Json:LB5/b;

    .line 12
    .line 13
    new-instance v0, LB5/b;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "application/octet-stream"

    .line 17
    .line 18
    const-string v3, "Application_OctetStream"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, LB5/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LB5/b;->Application_OctetStream:LB5/b;

    .line 24
    .line 25
    new-instance v0, LB5/b;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "application/zip"

    .line 29
    .line 30
    const-string v3, "Application_Zip"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, LB5/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, LB5/b;->Application_Zip:LB5/b;

    .line 36
    .line 37
    new-instance v0, LB5/b;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "text/plain"

    .line 41
    .line 42
    const-string v3, "Text_Plain"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, LB5/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, LB5/b;->Text_Plain:LB5/b;

    .line 48
    .line 49
    invoke-static {}, LB5/b;->$values()[LB5/b;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, LB5/b;->$VALUES:[LB5/b;

    .line 54
    .line 55
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, LB5/b;->$ENTRIES:Lm7/a;

    .line 60
    .line 61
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
    iput-object p3, p0, LB5/b;->mime:Ljava/lang/String;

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
            "LB5/b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LB5/b;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LB5/b;
    .locals 1

    .line 1
    const-class v0, LB5/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LB5/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LB5/b;
    .locals 1

    .line 1
    sget-object v0, LB5/b;->$VALUES:[LB5/b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LB5/b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getMime()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LB5/b;->mime:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
