.class public final enum Lq0/a$e;
.super Ljava/lang/Enum;
.source "LogDataManager.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lq0/a$e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0013\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B!\u0008\u0002\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J!\u0010\u0008\u001a\u00020\u00002\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010\n\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013j\u0002\u0008\u0014j\u0002\u0008\u0015j\u0002\u0008\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Lq0/a$e;",
        "",
        "",
        "databasePath",
        "Landroid/net/Uri;",
        "uri",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;)V",
        "with",
        "(Ljava/lang/String;Landroid/net/Uri;)Lq0/a$e;",
        "Ljava/lang/String;",
        "getDatabasePath",
        "()Ljava/lang/String;",
        "setDatabasePath",
        "(Ljava/lang/String;)V",
        "Landroid/net/Uri;",
        "getUri",
        "()Landroid/net/Uri;",
        "setUri",
        "(Landroid/net/Uri;)V",
        "Success",
        "Fail",
        "Final",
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

.field private static final synthetic $VALUES:[Lq0/a$e;

.field public static final enum Fail:Lq0/a$e;

.field public static final enum Final:Lq0/a$e;

.field public static final enum Success:Lq0/a$e;


# instance fields
.field private databasePath:Ljava/lang/String;

.field private uri:Landroid/net/Uri;


# direct methods
.method private static final synthetic $values()[Lq0/a$e;
    .locals 3

    .line 1
    sget-object v0, Lq0/a$e;->Success:Lq0/a$e;

    .line 2
    .line 3
    sget-object v1, Lq0/a$e;->Fail:Lq0/a$e;

    .line 4
    .line 5
    sget-object v2, Lq0/a$e;->Final:Lq0/a$e;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lq0/a$e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 15

    .line 1
    new-instance v7, Lq0/a$e;

    .line 2
    .line 3
    const/4 v5, 0x3

    .line 4
    const/4 v6, 0x0

    .line 5
    const-string v1, "Success"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    move-object v0, v7

    .line 11
    invoke-direct/range {v0 .. v6}, Lq0/a$e;-><init>(Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;ILkotlin/jvm/internal/h;)V

    .line 12
    .line 13
    .line 14
    sput-object v7, Lq0/a$e;->Success:Lq0/a$e;

    .line 15
    .line 16
    new-instance v0, Lq0/a$e;

    .line 17
    .line 18
    const/4 v13, 0x3

    .line 19
    const/4 v14, 0x0

    .line 20
    const-string v9, "Fail"

    .line 21
    .line 22
    const/4 v10, 0x1

    .line 23
    const/4 v11, 0x0

    .line 24
    const/4 v12, 0x0

    .line 25
    move-object v8, v0

    .line 26
    invoke-direct/range {v8 .. v14}, Lq0/a$e;-><init>(Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;ILkotlin/jvm/internal/h;)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lq0/a$e;->Fail:Lq0/a$e;

    .line 30
    .line 31
    new-instance v0, Lq0/a$e;

    .line 32
    .line 33
    const/4 v6, 0x3

    .line 34
    const/4 v7, 0x0

    .line 35
    const-string v2, "Final"

    .line 36
    .line 37
    const/4 v3, 0x2

    .line 38
    const/4 v5, 0x0

    .line 39
    move-object v1, v0

    .line 40
    invoke-direct/range {v1 .. v7}, Lq0/a$e;-><init>(Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;ILkotlin/jvm/internal/h;)V

    .line 41
    .line 42
    .line 43
    sput-object v0, Lq0/a$e;->Final:Lq0/a$e;

    .line 44
    .line 45
    invoke-static {}, Lq0/a$e;->$values()[Lq0/a$e;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sput-object v0, Lq0/a$e;->$VALUES:[Lq0/a$e;

    .line 50
    .line 51
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lq0/a$e;->$ENTRIES:Lm7/a;

    .line 56
    .line 57
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/net/Uri;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lq0/a$e;->databasePath:Ljava/lang/String;

    iput-object p4, p0, Lq0/a$e;->uri:Landroid/net/Uri;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;ILkotlin/jvm/internal/h;)V
    .locals 1

    and-int/lit8 p6, p5, 0x1

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move-object p3, v0

    :cond_0
    and-int/lit8 p5, p5, 0x2

    if-eqz p5, :cond_1

    move-object p4, v0

    .line 2
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lq0/a$e;-><init>(Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;)V

    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Lq0/a$e;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lq0/a$e;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lq0/a$e;
    .locals 1

    .line 1
    const-class v0, Lq0/a$e;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lq0/a$e;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lq0/a$e;
    .locals 1

    .line 1
    sget-object v0, Lq0/a$e;->$VALUES:[Lq0/a$e;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lq0/a$e;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDatabasePath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/a$e;->databasePath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getUri()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/a$e;->uri:Landroid/net/Uri;

    .line 2
    .line 3
    return-object v0
.end method

.method public final setDatabasePath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq0/a$e;->databasePath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setUri(Landroid/net/Uri;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq0/a$e;->uri:Landroid/net/Uri;

    .line 2
    .line 3
    return-void
.end method

.method public final with(Ljava/lang/String;Landroid/net/Uri;)Lq0/a$e;
    .locals 0

    .line 1
    iput-object p1, p0, Lq0/a$e;->databasePath:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lq0/a$e;->uri:Landroid/net/Uri;

    .line 4
    .line 5
    return-object p0
.end method
