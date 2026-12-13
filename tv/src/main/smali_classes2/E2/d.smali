.class public final enum LE2/d;
.super Ljava/lang/Enum;
.source "ViewLifecycleState.kt"

# interfaces
.implements LE2/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LE2/d;",
        ">;",
        "LE2/c;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LE2/d;",
        "",
        "LE2/c;",
        "<init>",
        "(Ljava/lang/String;I)V",
        "Created",
        "Resumed",
        "Paused",
        "Destroyed",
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
.field private static final synthetic $ENTRIES:Lu6/a;

.field private static final synthetic $VALUES:[LE2/d;

.field public static final enum Created:LE2/d;

.field public static final enum Destroyed:LE2/d;

.field public static final enum Paused:LE2/d;

.field public static final enum Resumed:LE2/d;


# direct methods
.method private static final synthetic $values()[LE2/d;
    .locals 4

    .line 1
    sget-object v0, LE2/d;->Created:LE2/d;

    .line 2
    .line 3
    sget-object v1, LE2/d;->Resumed:LE2/d;

    .line 4
    .line 5
    sget-object v2, LE2/d;->Paused:LE2/d;

    .line 6
    .line 7
    sget-object v3, LE2/d;->Destroyed:LE2/d;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [LE2/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LE2/d;

    .line 2
    .line 3
    const-string v1, "Created"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LE2/d;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LE2/d;->Created:LE2/d;

    .line 10
    .line 11
    new-instance v0, LE2/d;

    .line 12
    .line 13
    const-string v1, "Resumed"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, LE2/d;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LE2/d;->Resumed:LE2/d;

    .line 20
    .line 21
    new-instance v0, LE2/d;

    .line 22
    .line 23
    const-string v1, "Paused"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, LE2/d;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LE2/d;->Paused:LE2/d;

    .line 30
    .line 31
    new-instance v0, LE2/d;

    .line 32
    .line 33
    const-string v1, "Destroyed"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, LE2/d;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LE2/d;->Destroyed:LE2/d;

    .line 40
    .line 41
    invoke-static {}, LE2/d;->$values()[LE2/d;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, LE2/d;->$VALUES:[LE2/d;

    .line 46
    .line 47
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, LE2/d;->$ENTRIES:Lu6/a;

    .line 52
    .line 53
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
            "LE2/d;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LE2/d;->$ENTRIES:Lu6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LE2/d;
    .locals 1

    .line 1
    const-class v0, LE2/d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LE2/d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LE2/d;
    .locals 1

    .line 1
    sget-object v0, LE2/d;->$VALUES:[LE2/d;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LE2/d;

    .line 8
    .line 9
    return-object v0
.end method
