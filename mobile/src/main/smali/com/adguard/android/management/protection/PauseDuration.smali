.class public final enum Lcom/adguard/android/management/protection/PauseDuration;
.super Ljava/lang/Enum;
.source "PauseDuration.kt"

# interfaces
.implements Lx5/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/management/protection/PauseDuration$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/management/protection/PauseDuration;",
        ">;",
        "Lx5/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u000e\u0008\u0086\u0081\u0002\u0018\u0000 \u000f2\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000fB\u0019\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u000c\u001a\u0004\u0008\r\u0010\u000ej\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adguard/android/management/protection/PauseDuration;",
        "",
        "Lx5/e;",
        "",
        "code",
        "",
        "millis",
        "<init>",
        "(Ljava/lang/String;IIJ)V",
        "I",
        "getCode",
        "()I",
        "J",
        "getMillis",
        "()J",
        "Companion",
        "Seconds_30",
        "Minutes_2",
        "Minutes_5",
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

.field private static final synthetic $VALUES:[Lcom/adguard/android/management/protection/PauseDuration;

.field public static final Companion:Lcom/adguard/android/management/protection/PauseDuration$Companion;

.field public static final enum Minutes_2:Lcom/adguard/android/management/protection/PauseDuration;

.field public static final enum Minutes_5:Lcom/adguard/android/management/protection/PauseDuration;

.field public static final enum Seconds_30:Lcom/adguard/android/management/protection/PauseDuration;


# instance fields
.field private final code:I

.field private final millis:J


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/management/protection/PauseDuration;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/android/management/protection/PauseDuration;->Seconds_30:Lcom/adguard/android/management/protection/PauseDuration;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/management/protection/PauseDuration;->Minutes_2:Lcom/adguard/android/management/protection/PauseDuration;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/management/protection/PauseDuration;->Minutes_5:Lcom/adguard/android/management/protection/PauseDuration;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/adguard/android/management/protection/PauseDuration;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 13

    .line 1
    new-instance v6, Lcom/adguard/android/management/protection/PauseDuration;

    .line 2
    .line 3
    const/4 v3, 0x0

    .line 4
    const-wide/16 v4, 0x7530

    .line 5
    .line 6
    const-string v1, "Seconds_30"

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    move-object v0, v6

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/management/protection/PauseDuration;-><init>(Ljava/lang/String;IIJ)V

    .line 11
    .line 12
    .line 13
    sput-object v6, Lcom/adguard/android/management/protection/PauseDuration;->Seconds_30:Lcom/adguard/android/management/protection/PauseDuration;

    .line 14
    .line 15
    new-instance v0, Lcom/adguard/android/management/protection/PauseDuration;

    .line 16
    .line 17
    const/4 v10, 0x1

    .line 18
    const-wide/32 v11, 0x1d4c0

    .line 19
    .line 20
    .line 21
    const-string v8, "Minutes_2"

    .line 22
    .line 23
    const/4 v9, 0x1

    .line 24
    move-object v7, v0

    .line 25
    invoke-direct/range {v7 .. v12}, Lcom/adguard/android/management/protection/PauseDuration;-><init>(Ljava/lang/String;IIJ)V

    .line 26
    .line 27
    .line 28
    sput-object v0, Lcom/adguard/android/management/protection/PauseDuration;->Minutes_2:Lcom/adguard/android/management/protection/PauseDuration;

    .line 29
    .line 30
    new-instance v0, Lcom/adguard/android/management/protection/PauseDuration;

    .line 31
    .line 32
    const/4 v4, 0x2

    .line 33
    const-wide/32 v5, 0x493e0

    .line 34
    .line 35
    .line 36
    const-string v2, "Minutes_5"

    .line 37
    .line 38
    const/4 v3, 0x2

    .line 39
    move-object v1, v0

    .line 40
    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/management/protection/PauseDuration;-><init>(Ljava/lang/String;IIJ)V

    .line 41
    .line 42
    .line 43
    sput-object v0, Lcom/adguard/android/management/protection/PauseDuration;->Minutes_5:Lcom/adguard/android/management/protection/PauseDuration;

    .line 44
    .line 45
    invoke-static {}, Lcom/adguard/android/management/protection/PauseDuration;->$values()[Lcom/adguard/android/management/protection/PauseDuration;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sput-object v0, Lcom/adguard/android/management/protection/PauseDuration;->$VALUES:[Lcom/adguard/android/management/protection/PauseDuration;

    .line 50
    .line 51
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/adguard/android/management/protection/PauseDuration;->$ENTRIES:Lm7/a;

    .line 56
    .line 57
    new-instance v0, Lcom/adguard/android/management/protection/PauseDuration$Companion;

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-direct {v0, v1}, Lcom/adguard/android/management/protection/PauseDuration$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 61
    .line 62
    .line 63
    sput-object v0, Lcom/adguard/android/management/protection/PauseDuration;->Companion:Lcom/adguard/android/management/protection/PauseDuration$Companion;

    .line 64
    .line 65
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IIJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/adguard/android/management/protection/PauseDuration;->code:I

    .line 5
    .line 6
    iput-wide p4, p0, Lcom/adguard/android/management/protection/PauseDuration;->millis:J

    .line 7
    .line 8
    return-void
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "Lcom/adguard/android/management/protection/PauseDuration;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/management/protection/PauseDuration;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/management/protection/PauseDuration;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/management/protection/PauseDuration;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/management/protection/PauseDuration;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/management/protection/PauseDuration;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/management/protection/PauseDuration;->$VALUES:[Lcom/adguard/android/management/protection/PauseDuration;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/management/protection/PauseDuration;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/management/protection/PauseDuration;->code:I

    .line 2
    .line 3
    return v0
.end method

.method public final getMillis()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/android/management/protection/PauseDuration;->millis:J

    .line 2
    .line 3
    return-wide v0
.end method
