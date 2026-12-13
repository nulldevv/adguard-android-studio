.class public final enum LV2/l$j;
.super Ljava/lang/Enum;
.source "RecentActivityViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV2/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "j"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LV2/l$j;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u000c\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\u0008\u0002\u0012\u0008\u0008\u0001\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\r\u00a8\u0006\u000e"
    }
    d2 = {
        "LV2/l$j;",
        "",
        "",
        "backgroundId",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "getBackgroundId",
        "()I",
        "Danger",
        "Warning",
        "MinimalWarning",
        "Default",
        "Good",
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

.field private static final synthetic $VALUES:[LV2/l$j;

.field public static final enum Danger:LV2/l$j;

.field public static final enum Default:LV2/l$j;

.field public static final enum Good:LV2/l$j;

.field public static final enum MinimalWarning:LV2/l$j;

.field public static final enum Warning:LV2/l$j;


# instance fields
.field private final backgroundId:I


# direct methods
.method private static final synthetic $values()[LV2/l$j;
    .locals 5

    .line 1
    sget-object v0, LV2/l$j;->Danger:LV2/l$j;

    .line 2
    .line 3
    sget-object v1, LV2/l$j;->Warning:LV2/l$j;

    .line 4
    .line 5
    sget-object v2, LV2/l$j;->MinimalWarning:LV2/l$j;

    .line 6
    .line 7
    sget-object v3, LV2/l$j;->Default:LV2/l$j;

    .line 8
    .line 9
    sget-object v4, LV2/l$j;->Good:LV2/l$j;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [LV2/l$j;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LV2/l$j;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget v2, Le/e;->z3:I

    .line 5
    .line 6
    const-string v3, "Danger"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LV2/l$j;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LV2/l$j;->Danger:LV2/l$j;

    .line 12
    .line 13
    new-instance v0, LV2/l$j;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    sget v2, Le/e;->C3:I

    .line 17
    .line 18
    const-string v3, "Warning"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, LV2/l$j;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LV2/l$j;->Warning:LV2/l$j;

    .line 24
    .line 25
    new-instance v0, LV2/l$j;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    sget v2, Le/e;->B3:I

    .line 29
    .line 30
    const-string v3, "MinimalWarning"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, LV2/l$j;-><init>(Ljava/lang/String;II)V

    .line 33
    .line 34
    .line 35
    sput-object v0, LV2/l$j;->MinimalWarning:LV2/l$j;

    .line 36
    .line 37
    new-instance v0, LV2/l$j;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    sget v2, Le/e;->x3:I

    .line 41
    .line 42
    const-string v3, "Default"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, LV2/l$j;-><init>(Ljava/lang/String;II)V

    .line 45
    .line 46
    .line 47
    sput-object v0, LV2/l$j;->Default:LV2/l$j;

    .line 48
    .line 49
    new-instance v0, LV2/l$j;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    sget v2, Le/e;->A3:I

    .line 53
    .line 54
    const-string v3, "Good"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, LV2/l$j;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LV2/l$j;->Good:LV2/l$j;

    .line 60
    .line 61
    invoke-static {}, LV2/l$j;->$values()[LV2/l$j;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, LV2/l$j;->$VALUES:[LV2/l$j;

    .line 66
    .line 67
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, LV2/l$j;->$ENTRIES:Lm7/a;

    .line 72
    .line 73
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/DrawableRes;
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
    iput p3, p0, LV2/l$j;->backgroundId:I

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
            "LV2/l$j;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LV2/l$j;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LV2/l$j;
    .locals 1

    .line 1
    const-class v0, LV2/l$j;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LV2/l$j;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LV2/l$j;
    .locals 1

    .line 1
    sget-object v0, LV2/l$j;->$VALUES:[LV2/l$j;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LV2/l$j;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getBackgroundId()I
    .locals 1

    .line 1
    iget v0, p0, LV2/l$j;->backgroundId:I

    .line 2
    .line 3
    return v0
.end method
