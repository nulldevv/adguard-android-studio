.class public final enum Ld5/b;
.super Ljava/lang/Enum;
.source "StoryViewerCloseReason.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ld5/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\t\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008j\u0002\u0008\t\u00a8\u0006\n"
    }
    d2 = {
        "Ld5/b;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "CloseButton",
        "SwipeBeyondBoundary",
        "VerticalDismiss",
        "ContentExhausted",
        "EmptyContent",
        "HostRequest",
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

.field private static final synthetic $VALUES:[Ld5/b;

.field public static final enum CloseButton:Ld5/b;

.field public static final enum ContentExhausted:Ld5/b;

.field public static final enum EmptyContent:Ld5/b;

.field public static final enum HostRequest:Ld5/b;

.field public static final enum SwipeBeyondBoundary:Ld5/b;

.field public static final enum VerticalDismiss:Ld5/b;


# direct methods
.method private static final synthetic $values()[Ld5/b;
    .locals 6

    .line 1
    sget-object v0, Ld5/b;->CloseButton:Ld5/b;

    .line 2
    .line 3
    sget-object v1, Ld5/b;->SwipeBeyondBoundary:Ld5/b;

    .line 4
    .line 5
    sget-object v2, Ld5/b;->VerticalDismiss:Ld5/b;

    .line 6
    .line 7
    sget-object v3, Ld5/b;->ContentExhausted:Ld5/b;

    .line 8
    .line 9
    sget-object v4, Ld5/b;->EmptyContent:Ld5/b;

    .line 10
    .line 11
    sget-object v5, Ld5/b;->HostRequest:Ld5/b;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Ld5/b;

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
    new-instance v0, Ld5/b;

    .line 2
    .line 3
    const-string v1, "CloseButton"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ld5/b;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Ld5/b;->CloseButton:Ld5/b;

    .line 10
    .line 11
    new-instance v0, Ld5/b;

    .line 12
    .line 13
    const-string v1, "SwipeBeyondBoundary"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ld5/b;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Ld5/b;->SwipeBeyondBoundary:Ld5/b;

    .line 20
    .line 21
    new-instance v0, Ld5/b;

    .line 22
    .line 23
    const-string v1, "VerticalDismiss"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ld5/b;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Ld5/b;->VerticalDismiss:Ld5/b;

    .line 30
    .line 31
    new-instance v0, Ld5/b;

    .line 32
    .line 33
    const-string v1, "ContentExhausted"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ld5/b;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Ld5/b;->ContentExhausted:Ld5/b;

    .line 40
    .line 41
    new-instance v0, Ld5/b;

    .line 42
    .line 43
    const-string v1, "EmptyContent"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Ld5/b;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Ld5/b;->EmptyContent:Ld5/b;

    .line 50
    .line 51
    new-instance v0, Ld5/b;

    .line 52
    .line 53
    const-string v1, "HostRequest"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Ld5/b;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Ld5/b;->HostRequest:Ld5/b;

    .line 60
    .line 61
    invoke-static {}, Ld5/b;->$values()[Ld5/b;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Ld5/b;->$VALUES:[Ld5/b;

    .line 66
    .line 67
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, Ld5/b;->$ENTRIES:Lm7/a;

    .line 72
    .line 73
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

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Ld5/b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ld5/b;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Ld5/b;
    .locals 1

    .line 1
    const-class v0, Ld5/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ld5/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ld5/b;
    .locals 1

    .line 1
    sget-object v0, Ld5/b;->$VALUES:[Ld5/b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ld5/b;

    .line 8
    .line 9
    return-object v0
.end method
