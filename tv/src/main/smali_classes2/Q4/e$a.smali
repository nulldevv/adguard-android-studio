.class public final enum LQ4/e$a;
.super Ljava/lang/Enum;
.source "Layer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQ4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LQ4/e$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LQ4/e$a;

.field public static final enum IMAGE:LQ4/e$a;

.field public static final enum NULL:LQ4/e$a;

.field public static final enum PRE_COMP:LQ4/e$a;

.field public static final enum SHAPE:LQ4/e$a;

.field public static final enum SOLID:LQ4/e$a;

.field public static final enum TEXT:LQ4/e$a;

.field public static final enum UNKNOWN:LQ4/e$a;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, LQ4/e$a;

    .line 2
    .line 3
    const-string v1, "PRE_COMP"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LQ4/e$a;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LQ4/e$a;->PRE_COMP:LQ4/e$a;

    .line 10
    .line 11
    new-instance v1, LQ4/e$a;

    .line 12
    .line 13
    const-string v2, "SOLID"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, LQ4/e$a;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LQ4/e$a;->SOLID:LQ4/e$a;

    .line 20
    .line 21
    new-instance v2, LQ4/e$a;

    .line 22
    .line 23
    const-string v3, "IMAGE"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, LQ4/e$a;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, LQ4/e$a;->IMAGE:LQ4/e$a;

    .line 30
    .line 31
    new-instance v3, LQ4/e$a;

    .line 32
    .line 33
    const-string v4, "NULL"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, LQ4/e$a;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, LQ4/e$a;->NULL:LQ4/e$a;

    .line 40
    .line 41
    new-instance v4, LQ4/e$a;

    .line 42
    .line 43
    const-string v5, "SHAPE"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, LQ4/e$a;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v4, LQ4/e$a;->SHAPE:LQ4/e$a;

    .line 50
    .line 51
    new-instance v5, LQ4/e$a;

    .line 52
    .line 53
    const-string v6, "TEXT"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7}, LQ4/e$a;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v5, LQ4/e$a;->TEXT:LQ4/e$a;

    .line 60
    .line 61
    new-instance v6, LQ4/e$a;

    .line 62
    .line 63
    const-string v7, "UNKNOWN"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8}, LQ4/e$a;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v6, LQ4/e$a;->UNKNOWN:LQ4/e$a;

    .line 70
    .line 71
    filled-new-array/range {v0 .. v6}, [LQ4/e$a;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, LQ4/e$a;->$VALUES:[LQ4/e$a;

    .line 76
    .line 77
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

.method public static valueOf(Ljava/lang/String;)LQ4/e$a;
    .locals 1

    .line 1
    const-class v0, LQ4/e$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LQ4/e$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LQ4/e$a;
    .locals 1

    .line 1
    sget-object v0, LQ4/e$a;->$VALUES:[LQ4/e$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [LQ4/e$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LQ4/e$a;

    .line 8
    .line 9
    return-object v0
.end method
