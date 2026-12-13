.class public final enum Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;
.super Ljava/lang/Enum;
.source "Ellipsize.kt"

# interfaces
.implements Lx5/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;",
        ">;",
        "Lx5/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\r\u0008\u0086\u0081\u0002\u0018\u0000 \n2\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;",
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
        "None",
        "Start",
        "Middle",
        "End",
        "Marquee",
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

.field private static final synthetic $VALUES:[Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

.field public static final Companion:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion;

.field public static final enum End:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

.field public static final enum Marquee:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

.field public static final enum Middle:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

.field public static final enum None:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

.field public static final enum Start:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;


# instance fields
.field private final code:I


# direct methods
.method private static final synthetic $values()[Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;
    .locals 5

    .line 1
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->None:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->Start:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->Middle:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 6
    .line 7
    sget-object v3, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->End:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 8
    .line 9
    sget-object v4, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->Marquee:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 2
    .line 3
    const-string v1, "None"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->None:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 12
    .line 13
    const-string v1, "Start"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->Start:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 20
    .line 21
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 22
    .line 23
    const-string v1, "Middle"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->Middle:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 30
    .line 31
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 32
    .line 33
    const-string v1, "End"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->End:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 40
    .line 41
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 42
    .line 43
    const-string v1, "Marquee"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->Marquee:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 50
    .line 51
    invoke-static {}, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->$values()[Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->$VALUES:[Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 56
    .line 57
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->$ENTRIES:Lm7/a;

    .line 62
    .line 63
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion;

    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion;-><init>(Lkotlin/jvm/internal/h;)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->Companion:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion;

    .line 70
    .line 71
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
    iput p3, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->code:I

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
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;
    .locals 1

    .line 1
    const-class v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->$VALUES:[Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;->code:I

    .line 2
    .line 3
    return v0
.end method
