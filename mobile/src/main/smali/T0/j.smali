.class public final enum LT0/j;
.super Ljava/lang/Enum;
.source "VpnPrepareState.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT0/j$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LT0/j;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0010\u0008\u0086\u0081\u0002\u0018\u0000 \u00102\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000fj\u0002\u0008\u0012j\u0002\u0008\u0013j\u0002\u0008\u0014j\u0002\u0008\u0015j\u0002\u0008\u0016j\u0002\u0008\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "LT0/j;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "LV4/a$a;",
        "errorType",
        "with",
        "(LV4/a$a;)LT0/j;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "LV4/a$a;",
        "getErrorType",
        "()LV4/a$a;",
        "setErrorType",
        "(LV4/a$a;)V",
        "Companion",
        "a",
        "Success",
        "Canceled",
        "NoFirmwareSupport",
        "SystemDialogDoesNotSupport",
        "NotReady",
        "Fail",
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

.field private static final synthetic $VALUES:[LT0/j;

.field public static final enum Canceled:LT0/j;

.field public static final Companion:LT0/j$a;

.field public static final enum Fail:LT0/j;

.field public static final enum NoFirmwareSupport:LT0/j;

.field public static final enum NotReady:LT0/j;

.field public static final enum Success:LT0/j;

.field public static final enum SystemDialogDoesNotSupport:LT0/j;


# instance fields
.field private errorType:LV4/a$a;


# direct methods
.method private static final synthetic $values()[LT0/j;
    .locals 6

    .line 1
    sget-object v0, LT0/j;->Success:LT0/j;

    .line 2
    .line 3
    sget-object v1, LT0/j;->Canceled:LT0/j;

    .line 4
    .line 5
    sget-object v2, LT0/j;->NoFirmwareSupport:LT0/j;

    .line 6
    .line 7
    sget-object v3, LT0/j;->SystemDialogDoesNotSupport:LT0/j;

    .line 8
    .line 9
    sget-object v4, LT0/j;->NotReady:LT0/j;

    .line 10
    .line 11
    sget-object v5, LT0/j;->Fail:LT0/j;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [LT0/j;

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
    new-instance v0, LT0/j;

    .line 2
    .line 3
    const-string v1, "Success"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LT0/j;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LT0/j;->Success:LT0/j;

    .line 10
    .line 11
    new-instance v0, LT0/j;

    .line 12
    .line 13
    const-string v1, "Canceled"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, LT0/j;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LT0/j;->Canceled:LT0/j;

    .line 20
    .line 21
    new-instance v0, LT0/j;

    .line 22
    .line 23
    const-string v1, "NoFirmwareSupport"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, LT0/j;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LT0/j;->NoFirmwareSupport:LT0/j;

    .line 30
    .line 31
    new-instance v0, LT0/j;

    .line 32
    .line 33
    const-string v1, "SystemDialogDoesNotSupport"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, LT0/j;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LT0/j;->SystemDialogDoesNotSupport:LT0/j;

    .line 40
    .line 41
    new-instance v0, LT0/j;

    .line 42
    .line 43
    const-string v1, "NotReady"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, LT0/j;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, LT0/j;->NotReady:LT0/j;

    .line 50
    .line 51
    new-instance v0, LT0/j;

    .line 52
    .line 53
    const-string v1, "Fail"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, LT0/j;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LT0/j;->Fail:LT0/j;

    .line 60
    .line 61
    invoke-static {}, LT0/j;->$values()[LT0/j;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, LT0/j;->$VALUES:[LT0/j;

    .line 66
    .line 67
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, LT0/j;->$ENTRIES:Lm7/a;

    .line 72
    .line 73
    new-instance v0, LT0/j$a;

    .line 74
    .line 75
    const/4 v1, 0x0

    .line 76
    invoke-direct {v0, v1}, LT0/j$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 77
    .line 78
    .line 79
    sput-object v0, LT0/j;->Companion:LT0/j$a;

    .line 80
    .line 81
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
            "LT0/j;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LT0/j;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LT0/j;
    .locals 1

    .line 1
    const-class v0, LT0/j;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LT0/j;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LT0/j;
    .locals 1

    .line 1
    sget-object v0, LT0/j;->$VALUES:[LT0/j;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LT0/j;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getErrorType()LV4/a$a;
    .locals 1

    .line 1
    iget-object v0, p0, LT0/j;->errorType:LV4/a$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final setErrorType(LV4/a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT0/j;->errorType:LV4/a$a;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LT0/j;->errorType:LV4/a$a;

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v3, "[state="

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v0, " errorType="

    .line 21
    .line 22
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v0, "]"

    .line 29
    .line 30
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method

.method public final with(LV4/a$a;)LT0/j;
    .locals 1

    .line 1
    const-string v0, "errorType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LT0/j;->errorType:LV4/a$a;

    .line 7
    .line 8
    return-object p0
.end method
