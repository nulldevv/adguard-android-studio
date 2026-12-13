.class public final enum LL0/g$b;
.super Ljava/lang/Enum;
.source "SubscriptionStatusResponse.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL0/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL0/g$b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LL0/g$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\u0008\u000b\u0008\u0086\u0081\u0002\u0018\u0000 \t2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\u000bj\u0002\u0008\u000c\u00a8\u0006\r"
    }
    d2 = {
        "LL0/g$b;",
        "",
        "",
        "wire",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Ljava/lang/String;",
        "getWire",
        "()Ljava/lang/String;",
        "Companion",
        "a",
        "Monthly",
        "Yearly",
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

.field private static final synthetic $VALUES:[LL0/g$b;

.field public static final Companion:LL0/g$b$a;

.field public static final enum Monthly:LL0/g$b;

.field public static final enum Yearly:LL0/g$b;


# instance fields
.field private final wire:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[LL0/g$b;
    .locals 2

    .line 1
    sget-object v0, LL0/g$b;->Monthly:LL0/g$b;

    .line 2
    .line 3
    sget-object v1, LL0/g$b;->Yearly:LL0/g$b;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [LL0/g$b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LL0/g$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "MONTHLY"

    .line 5
    .line 6
    const-string v3, "Monthly"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LL0/g$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LL0/g$b;->Monthly:LL0/g$b;

    .line 12
    .line 13
    new-instance v0, LL0/g$b;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "YEARLY"

    .line 17
    .line 18
    const-string v3, "Yearly"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, LL0/g$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LL0/g$b;->Yearly:LL0/g$b;

    .line 24
    .line 25
    invoke-static {}, LL0/g$b;->$values()[LL0/g$b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, LL0/g$b;->$VALUES:[LL0/g$b;

    .line 30
    .line 31
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, LL0/g$b;->$ENTRIES:Lm7/a;

    .line 36
    .line 37
    new-instance v0, LL0/g$b$a;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-direct {v0, v1}, LL0/g$b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 41
    .line 42
    .line 43
    sput-object v0, LL0/g$b;->Companion:LL0/g$b$a;

    .line 44
    .line 45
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
    iput-object p3, p0, LL0/g$b;->wire:Ljava/lang/String;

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
            "LL0/g$b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LL0/g$b;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LL0/g$b;
    .locals 1

    .line 1
    const-class v0, LL0/g$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LL0/g$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LL0/g$b;
    .locals 1

    .line 1
    sget-object v0, LL0/g$b;->$VALUES:[LL0/g$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LL0/g$b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getWire()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LL0/g$b;->wire:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
