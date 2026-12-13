.class public final enum Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
.super Ljava/lang/Enum;
.source "GroupedStatisticsSortedBy.kt"

# interfaces
.implements Lx5/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;",
        ">;",
        "Lx5/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000b\u0008\u0086\u0081\u0002\u0018\u0000 \n2\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;",
        "",
        "Lx5/e;",
        "",
        "code",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "getCode",
        "()I",
        "Companion",
        "MostBlocked",
        "MostTracked",
        "MostRequested",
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

.field private static final synthetic $VALUES:[Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

.field public static final Companion:Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy$Companion;

.field public static final enum MostBlocked:Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

.field public static final enum MostRequested:Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

.field public static final enum MostTracked:Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;


# instance fields
.field private final code:I


# direct methods
.method private static final synthetic $values()[Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;->MostBlocked:Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;->MostTracked:Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;->MostRequested:Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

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
    new-instance v0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 2
    .line 3
    const-string v1, "MostBlocked"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;->MostBlocked:Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 11
    .line 12
    new-instance v0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 13
    .line 14
    const-string v1, "MostTracked"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;->MostTracked:Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 21
    .line 22
    new-instance v0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 23
    .line 24
    const-string v1, "MostRequested"

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;->MostRequested:Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 31
    .line 32
    invoke-static {}, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;->$values()[Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;->$VALUES:[Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 37
    .line 38
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sput-object v0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;->$ENTRIES:Lm7/a;

    .line 43
    .line 44
    new-instance v0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy$Companion;

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;->Companion:Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy$Companion;

    .line 51
    .line 52
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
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
    iput p3, p0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;->code:I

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
            "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;->$VALUES:[Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;->code:I

    .line 2
    .line 3
    return v0
.end method
