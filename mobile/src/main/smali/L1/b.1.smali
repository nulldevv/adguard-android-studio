.class public final enum LL1/b;
.super Ljava/lang/Enum;
.source "BlockingMode_N93_3707ec4543.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LL1/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u000b\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000c\u00a8\u0006\r"
    }
    d2 = {
        "LL1/b;",
        "",
        "",
        "code",
        "<init>",
        "(Ljava/lang/String;II)V",
        "I",
        "getCode",
        "()I",
        "REFUSED",
        "NXDOMAIN",
        "ADDRESS",
        "UNSPECIFIED_ADDRESS",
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

.field private static final synthetic $VALUES:[LL1/b;

.field public static final enum ADDRESS:LL1/b;

.field public static final enum NXDOMAIN:LL1/b;

.field public static final enum REFUSED:LL1/b;

.field public static final enum UNSPECIFIED_ADDRESS:LL1/b;


# instance fields
.field private final code:I


# direct methods
.method private static final synthetic $values()[LL1/b;
    .locals 4

    .line 1
    sget-object v0, LL1/b;->REFUSED:LL1/b;

    .line 2
    .line 3
    sget-object v1, LL1/b;->NXDOMAIN:LL1/b;

    .line 4
    .line 5
    sget-object v2, LL1/b;->ADDRESS:LL1/b;

    .line 6
    .line 7
    sget-object v3, LL1/b;->UNSPECIFIED_ADDRESS:LL1/b;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [LL1/b;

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
    new-instance v0, LL1/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x4

    .line 5
    const-string v3, "REFUSED"

    .line 6
    .line 7
    invoke-direct {v0, v3, v1, v2}, LL1/b;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LL1/b;->REFUSED:LL1/b;

    .line 11
    .line 12
    new-instance v0, LL1/b;

    .line 13
    .line 14
    const-string v1, "NXDOMAIN"

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-direct {v0, v1, v2, v2}, LL1/b;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, LL1/b;->NXDOMAIN:LL1/b;

    .line 21
    .line 22
    new-instance v0, LL1/b;

    .line 23
    .line 24
    const-string v1, "ADDRESS"

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    invoke-direct {v0, v1, v2, v2}, LL1/b;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, LL1/b;->ADDRESS:LL1/b;

    .line 31
    .line 32
    new-instance v0, LL1/b;

    .line 33
    .line 34
    const/4 v1, 0x3

    .line 35
    const/4 v2, 0x5

    .line 36
    const-string v3, "UNSPECIFIED_ADDRESS"

    .line 37
    .line 38
    invoke-direct {v0, v3, v1, v2}, LL1/b;-><init>(Ljava/lang/String;II)V

    .line 39
    .line 40
    .line 41
    sput-object v0, LL1/b;->UNSPECIFIED_ADDRESS:LL1/b;

    .line 42
    .line 43
    invoke-static {}, LL1/b;->$values()[LL1/b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, LL1/b;->$VALUES:[LL1/b;

    .line 48
    .line 49
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, LL1/b;->$ENTRIES:Lm7/a;

    .line 54
    .line 55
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
    iput p3, p0, LL1/b;->code:I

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
            "LL1/b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LL1/b;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LL1/b;
    .locals 1

    .line 1
    const-class v0, LL1/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LL1/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LL1/b;
    .locals 1

    .line 1
    sget-object v0, LL1/b;->$VALUES:[LL1/b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LL1/b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getCode()I
    .locals 1

    .line 1
    iget v0, p0, LL1/b;->code:I

    .line 2
    .line 3
    return v0
.end method
