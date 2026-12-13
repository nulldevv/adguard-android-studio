.class public final enum Lt2/c$b;
.super Ljava/lang/Enum;
.source "Traffic.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt2/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lt2/c$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\n\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\u0008\u0002\u0012\u0008\u0008\u0001\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lt2/c$b;",
        "",
        "",
        "placeholderId",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "getPlaceholderId",
        "()I",
        "KB",
        "MB",
        "GB",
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

.field private static final synthetic $VALUES:[Lt2/c$b;

.field public static final enum GB:Lt2/c$b;

.field public static final enum KB:Lt2/c$b;

.field public static final enum MB:Lt2/c$b;


# instance fields
.field private final placeholderId:I


# direct methods
.method private static final synthetic $values()[Lt2/c$b;
    .locals 3

    .line 1
    sget-object v0, Lt2/c$b;->KB:Lt2/c$b;

    .line 2
    .line 3
    sget-object v1, Lt2/c$b;->MB:Lt2/c$b;

    .line 4
    .line 5
    sget-object v2, Lt2/c$b;->GB:Lt2/c$b;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lt2/c$b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lt2/c$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget v2, Le/l;->oD:I

    .line 5
    .line 6
    const-string v3, "KB"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lt2/c$b;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lt2/c$b;->KB:Lt2/c$b;

    .line 12
    .line 13
    new-instance v0, Lt2/c$b;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    sget v2, Le/l;->pD:I

    .line 17
    .line 18
    const-string v3, "MB"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lt2/c$b;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lt2/c$b;->MB:Lt2/c$b;

    .line 24
    .line 25
    new-instance v0, Lt2/c$b;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    sget v2, Le/l;->nD:I

    .line 29
    .line 30
    const-string v3, "GB"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lt2/c$b;-><init>(Ljava/lang/String;II)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lt2/c$b;->GB:Lt2/c$b;

    .line 36
    .line 37
    invoke-static {}, Lt2/c$b;->$values()[Lt2/c$b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lt2/c$b;->$VALUES:[Lt2/c$b;

    .line 42
    .line 43
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lt2/c$b;->$ENTRIES:Lm7/a;

    .line 48
    .line 49
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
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
    iput p3, p0, Lt2/c$b;->placeholderId:I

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
            "Lt2/c$b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lt2/c$b;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lt2/c$b;
    .locals 1

    .line 1
    const-class v0, Lt2/c$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lt2/c$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lt2/c$b;
    .locals 1

    .line 1
    sget-object v0, Lt2/c$b;->$VALUES:[Lt2/c$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lt2/c$b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getPlaceholderId()I
    .locals 1

    .line 1
    iget v0, p0, Lt2/c$b;->placeholderId:I

    .line 2
    .line 3
    return v0
.end method
