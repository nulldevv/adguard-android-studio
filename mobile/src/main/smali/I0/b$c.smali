.class public final enum LI0/b$c;
.super Ljava/lang/Enum;
.source "OrbotSupporter.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI0/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI0/b$c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LI0/b$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\u0008\u000e\u0008\u0086\u0081\u0002\u0018\u0000 \t2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "LI0/b$c;",
        "",
        "",
        "status",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Ljava/lang/String;",
        "getStatus",
        "()Ljava/lang/String;",
        "Companion",
        "a",
        "Stopped",
        "Starting",
        "Started",
        "Stopping",
        "Unavailable",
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

.field private static final synthetic $VALUES:[LI0/b$c;

.field public static final Companion:LI0/b$c$a;

.field public static final enum Started:LI0/b$c;

.field public static final enum Starting:LI0/b$c;

.field public static final enum Stopped:LI0/b$c;

.field public static final enum Stopping:LI0/b$c;

.field public static final enum Unavailable:LI0/b$c;


# instance fields
.field private final status:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[LI0/b$c;
    .locals 5

    .line 1
    sget-object v0, LI0/b$c;->Stopped:LI0/b$c;

    .line 2
    .line 3
    sget-object v1, LI0/b$c;->Starting:LI0/b$c;

    .line 4
    .line 5
    sget-object v2, LI0/b$c;->Started:LI0/b$c;

    .line 6
    .line 7
    sget-object v3, LI0/b$c;->Stopping:LI0/b$c;

    .line 8
    .line 9
    sget-object v4, LI0/b$c;->Unavailable:LI0/b$c;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [LI0/b$c;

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
    new-instance v0, LI0/b$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "OFF"

    .line 5
    .line 6
    const-string v3, "Stopped"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LI0/b$c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LI0/b$c;->Stopped:LI0/b$c;

    .line 12
    .line 13
    new-instance v0, LI0/b$c;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "STARTING"

    .line 17
    .line 18
    const-string v3, "Starting"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, LI0/b$c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LI0/b$c;->Starting:LI0/b$c;

    .line 24
    .line 25
    new-instance v0, LI0/b$c;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "ON"

    .line 29
    .line 30
    const-string v3, "Started"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, LI0/b$c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, LI0/b$c;->Started:LI0/b$c;

    .line 36
    .line 37
    new-instance v0, LI0/b$c;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "STOPPING"

    .line 41
    .line 42
    const-string v3, "Stopping"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, LI0/b$c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, LI0/b$c;->Stopping:LI0/b$c;

    .line 48
    .line 49
    new-instance v0, LI0/b$c;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    invoke-static {}, LI0/b;->a()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    const-string v3, "Unavailable"

    .line 57
    .line 58
    invoke-direct {v0, v3, v1, v2}, LI0/b$c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sput-object v0, LI0/b$c;->Unavailable:LI0/b$c;

    .line 62
    .line 63
    invoke-static {}, LI0/b$c;->$values()[LI0/b$c;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sput-object v0, LI0/b$c;->$VALUES:[LI0/b$c;

    .line 68
    .line 69
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sput-object v0, LI0/b$c;->$ENTRIES:Lm7/a;

    .line 74
    .line 75
    new-instance v0, LI0/b$c$a;

    .line 76
    .line 77
    const/4 v1, 0x0

    .line 78
    invoke-direct {v0, v1}, LI0/b$c$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 79
    .line 80
    .line 81
    sput-object v0, LI0/b$c;->Companion:LI0/b$c$a;

    .line 82
    .line 83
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
    iput-object p3, p0, LI0/b$c;->status:Ljava/lang/String;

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
            "LI0/b$c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LI0/b$c;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LI0/b$c;
    .locals 1

    .line 1
    const-class v0, LI0/b$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LI0/b$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LI0/b$c;
    .locals 1

    .line 1
    sget-object v0, LI0/b$c;->$VALUES:[LI0/b$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LI0/b$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getStatus()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LI0/b$c;->status:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
