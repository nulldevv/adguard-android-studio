.class public final enum LW3/f$a;
.super Ljava/lang/Enum;
.source "Respawner.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LW3/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LW3/f$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\u0008\u0011\u0008\u0082\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0008\u001a\u0004\u0008\t\u0010\u0007j\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "LW3/f$a;",
        "",
        "",
        "stateName",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "toString",
        "()Ljava/lang/String;",
        "Ljava/lang/String;",
        "getStateName",
        "Initial",
        "Spawning",
        "Failed",
        "Active",
        "Hibernating",
        "Hibernated",
        "Resuming",
        "Terminating",
        "Terminated",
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

.field private static final synthetic $VALUES:[LW3/f$a;

.field public static final enum Active:LW3/f$a;

.field public static final enum Failed:LW3/f$a;

.field public static final enum Hibernated:LW3/f$a;

.field public static final enum Hibernating:LW3/f$a;

.field public static final enum Initial:LW3/f$a;

.field public static final enum Resuming:LW3/f$a;

.field public static final enum Spawning:LW3/f$a;

.field public static final enum Terminated:LW3/f$a;

.field public static final enum Terminating:LW3/f$a;


# instance fields
.field private final stateName:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[LW3/f$a;
    .locals 9

    .line 1
    sget-object v0, LW3/f$a;->Initial:LW3/f$a;

    .line 2
    .line 3
    sget-object v1, LW3/f$a;->Spawning:LW3/f$a;

    .line 4
    .line 5
    sget-object v2, LW3/f$a;->Failed:LW3/f$a;

    .line 6
    .line 7
    sget-object v3, LW3/f$a;->Active:LW3/f$a;

    .line 8
    .line 9
    sget-object v4, LW3/f$a;->Hibernating:LW3/f$a;

    .line 10
    .line 11
    sget-object v5, LW3/f$a;->Hibernated:LW3/f$a;

    .line 12
    .line 13
    sget-object v6, LW3/f$a;->Resuming:LW3/f$a;

    .line 14
    .line 15
    sget-object v7, LW3/f$a;->Terminating:LW3/f$a;

    .line 16
    .line 17
    sget-object v8, LW3/f$a;->Terminated:LW3/f$a;

    .line 18
    .line 19
    filled-new-array/range {v0 .. v8}, [LW3/f$a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LW3/f$a;

    .line 2
    .line 3
    const-string v1, "Initial"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v1}, LW3/f$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LW3/f$a;->Initial:LW3/f$a;

    .line 10
    .line 11
    new-instance v0, LW3/f$a;

    .line 12
    .line 13
    const-string v1, "Spawning"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v1}, LW3/f$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LW3/f$a;->Spawning:LW3/f$a;

    .line 20
    .line 21
    new-instance v0, LW3/f$a;

    .line 22
    .line 23
    const-string v1, "Failed"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v1}, LW3/f$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LW3/f$a;->Failed:LW3/f$a;

    .line 30
    .line 31
    new-instance v0, LW3/f$a;

    .line 32
    .line 33
    const-string v1, "Active"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v1}, LW3/f$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LW3/f$a;->Active:LW3/f$a;

    .line 40
    .line 41
    new-instance v0, LW3/f$a;

    .line 42
    .line 43
    const-string v1, "Hibernating"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v1}, LW3/f$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, LW3/f$a;->Hibernating:LW3/f$a;

    .line 50
    .line 51
    new-instance v0, LW3/f$a;

    .line 52
    .line 53
    const-string v1, "Hibernated"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2, v1}, LW3/f$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LW3/f$a;->Hibernated:LW3/f$a;

    .line 60
    .line 61
    new-instance v0, LW3/f$a;

    .line 62
    .line 63
    const-string v1, "Resuming"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2, v1}, LW3/f$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 67
    .line 68
    .line 69
    sput-object v0, LW3/f$a;->Resuming:LW3/f$a;

    .line 70
    .line 71
    new-instance v0, LW3/f$a;

    .line 72
    .line 73
    const-string v1, "Terminating"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2, v1}, LW3/f$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 77
    .line 78
    .line 79
    sput-object v0, LW3/f$a;->Terminating:LW3/f$a;

    .line 80
    .line 81
    new-instance v0, LW3/f$a;

    .line 82
    .line 83
    const-string v1, "Terminated"

    .line 84
    .line 85
    const/16 v2, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v2, v1}, LW3/f$a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 88
    .line 89
    .line 90
    sput-object v0, LW3/f$a;->Terminated:LW3/f$a;

    .line 91
    .line 92
    invoke-static {}, LW3/f$a;->$values()[LW3/f$a;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    sput-object v0, LW3/f$a;->$VALUES:[LW3/f$a;

    .line 97
    .line 98
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    sput-object v0, LW3/f$a;->$ENTRIES:Lm7/a;

    .line 103
    .line 104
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
    iput-object p3, p0, LW3/f$a;->stateName:Ljava/lang/String;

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
            "LW3/f$a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LW3/f$a;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LW3/f$a;
    .locals 1

    .line 1
    const-class v0, LW3/f$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LW3/f$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LW3/f$a;
    .locals 1

    .line 1
    sget-object v0, LW3/f$a;->$VALUES:[LW3/f$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LW3/f$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getStateName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/f$a;->stateName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LW3/f$a;->stateName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
