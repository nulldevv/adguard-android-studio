.class public final enum LL1/c;
.super Ljava/lang/Enum;
.source "DatePeriod_N93_3707ec4543.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LL1/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u000b\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000c\u00a8\u0006\r"
    }
    d2 = {
        "LL1/c;",
        "",
        "",
        "code",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "getCode",
        "()I",
        "Today",
        "LastWeek",
        "LastMonth",
        "AllTime",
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

.field private static final synthetic $VALUES:[LL1/c;

.field public static final enum AllTime:LL1/c;

.field public static final enum LastMonth:LL1/c;

.field public static final enum LastWeek:LL1/c;

.field public static final enum Today:LL1/c;


# instance fields
.field private final code:I


# direct methods
.method private static final synthetic $values()[LL1/c;
    .locals 4

    .line 1
    sget-object v0, LL1/c;->Today:LL1/c;

    .line 2
    .line 3
    sget-object v1, LL1/c;->LastWeek:LL1/c;

    .line 4
    .line 5
    sget-object v2, LL1/c;->LastMonth:LL1/c;

    .line 6
    .line 7
    sget-object v3, LL1/c;->AllTime:LL1/c;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [LL1/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LL1/c;

    .line 2
    .line 3
    const-string v1, "Today"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, LL1/c;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LL1/c;->Today:LL1/c;

    .line 11
    .line 12
    new-instance v0, LL1/c;

    .line 13
    .line 14
    const-string v1, "LastWeek"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, LL1/c;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, LL1/c;->LastWeek:LL1/c;

    .line 21
    .line 22
    new-instance v0, LL1/c;

    .line 23
    .line 24
    const-string v1, "LastMonth"

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v2, v3}, LL1/c;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, LL1/c;->LastMonth:LL1/c;

    .line 31
    .line 32
    new-instance v0, LL1/c;

    .line 33
    .line 34
    const-string v1, "AllTime"

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    invoke-direct {v0, v1, v3, v2}, LL1/c;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, LL1/c;->AllTime:LL1/c;

    .line 41
    .line 42
    invoke-static {}, LL1/c;->$values()[LL1/c;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, LL1/c;->$VALUES:[LL1/c;

    .line 47
    .line 48
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    sput-object v0, LL1/c;->$ENTRIES:Lm7/a;

    .line 53
    .line 54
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
    iput p3, p0, LL1/c;->code:I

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
            "LL1/c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LL1/c;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LL1/c;
    .locals 1

    .line 1
    const-class v0, LL1/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LL1/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LL1/c;
    .locals 1

    .line 1
    sget-object v0, LL1/c;->$VALUES:[LL1/c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LL1/c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getCode()I
    .locals 1

    .line 1
    iget v0, p0, LL1/c;->code:I

    .line 2
    .line 3
    return v0
.end method
