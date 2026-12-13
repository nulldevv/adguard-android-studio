.class public final enum Lio/sentry/s2$a;
.super Ljava/lang/Enum;
.source "SentryReplayOptions.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/s2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/sentry/s2$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lio/sentry/s2$a;

.field public static final enum HIGH:Lio/sentry/s2$a;

.field public static final enum LOW:Lio/sentry/s2$a;

.field public static final enum MEDIUM:Lio/sentry/s2$a;


# instance fields
.field public final bitRate:I

.field public final sizeScale:F


# direct methods
.method private static synthetic $values()[Lio/sentry/s2$a;
    .locals 3

    .line 1
    sget-object v0, Lio/sentry/s2$a;->LOW:Lio/sentry/s2$a;

    .line 2
    .line 3
    sget-object v1, Lio/sentry/s2$a;->MEDIUM:Lio/sentry/s2$a;

    .line 4
    .line 5
    sget-object v2, Lio/sentry/s2$a;->HIGH:Lio/sentry/s2$a;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lio/sentry/s2$a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lio/sentry/s2$a;

    .line 2
    .line 3
    const v1, 0x3f4ccccd    # 0.8f

    .line 4
    .line 5
    .line 6
    const v2, 0xc350

    .line 7
    .line 8
    .line 9
    const-string v3, "LOW"

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-direct {v0, v3, v4, v1, v2}, Lio/sentry/s2$a;-><init>(Ljava/lang/String;IFI)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lio/sentry/s2$a;->LOW:Lio/sentry/s2$a;

    .line 16
    .line 17
    new-instance v0, Lio/sentry/s2$a;

    .line 18
    .line 19
    const v1, 0x124f8

    .line 20
    .line 21
    .line 22
    const-string v2, "MEDIUM"

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    const/high16 v4, 0x3f800000    # 1.0f

    .line 26
    .line 27
    invoke-direct {v0, v2, v3, v4, v1}, Lio/sentry/s2$a;-><init>(Ljava/lang/String;IFI)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lio/sentry/s2$a;->MEDIUM:Lio/sentry/s2$a;

    .line 31
    .line 32
    new-instance v0, Lio/sentry/s2$a;

    .line 33
    .line 34
    const/4 v1, 0x2

    .line 35
    const v2, 0x186a0

    .line 36
    .line 37
    .line 38
    const-string v3, "HIGH"

    .line 39
    .line 40
    invoke-direct {v0, v3, v1, v4, v2}, Lio/sentry/s2$a;-><init>(Ljava/lang/String;IFI)V

    .line 41
    .line 42
    .line 43
    sput-object v0, Lio/sentry/s2$a;->HIGH:Lio/sentry/s2$a;

    .line 44
    .line 45
    invoke-static {}, Lio/sentry/s2$a;->$values()[Lio/sentry/s2$a;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sput-object v0, Lio/sentry/s2$a;->$VALUES:[Lio/sentry/s2$a;

    .line 50
    .line 51
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IFI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FI)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lio/sentry/s2$a;->sizeScale:F

    .line 5
    .line 6
    iput p4, p0, Lio/sentry/s2$a;->bitRate:I

    .line 7
    .line 8
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lio/sentry/s2$a;
    .locals 1

    .line 1
    const-class v0, Lio/sentry/s2$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lio/sentry/s2$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lio/sentry/s2$a;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/s2$a;->$VALUES:[Lio/sentry/s2$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lio/sentry/s2$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/sentry/s2$a;

    .line 8
    .line 9
    return-object v0
.end method
