.class public final enum Li1/g;
.super Ljava/lang/Enum;
.source "IPv6RoutingStrategy.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li1/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Li1/g;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008\u0005\u0010\u0006j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Li1/g;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "",
        "getExplanation",
        "()Ljava/lang/String;",
        "explanation",
        "DisableRouting",
        "DoNothing",
        "RouteUsingTransparentProxy",
        "RouteUsingNatTable",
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

.field private static final synthetic $VALUES:[Li1/g;

.field public static final enum DisableRouting:Li1/g;

.field public static final enum DoNothing:Li1/g;

.field public static final enum RouteUsingNatTable:Li1/g;

.field public static final enum RouteUsingTransparentProxy:Li1/g;


# direct methods
.method private static final synthetic $values()[Li1/g;
    .locals 4

    .line 1
    sget-object v0, Li1/g;->DisableRouting:Li1/g;

    .line 2
    .line 3
    sget-object v1, Li1/g;->DoNothing:Li1/g;

    .line 4
    .line 5
    sget-object v2, Li1/g;->RouteUsingTransparentProxy:Li1/g;

    .line 6
    .line 7
    sget-object v3, Li1/g;->RouteUsingNatTable:Li1/g;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Li1/g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Li1/g;

    .line 2
    .line 3
    const-string v1, "DisableRouting"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Li1/g;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Li1/g;->DisableRouting:Li1/g;

    .line 10
    .line 11
    new-instance v0, Li1/g;

    .line 12
    .line 13
    const-string v1, "DoNothing"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Li1/g;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Li1/g;->DoNothing:Li1/g;

    .line 20
    .line 21
    new-instance v0, Li1/g;

    .line 22
    .line 23
    const-string v1, "RouteUsingTransparentProxy"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Li1/g;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Li1/g;->RouteUsingTransparentProxy:Li1/g;

    .line 30
    .line 31
    new-instance v0, Li1/g;

    .line 32
    .line 33
    const-string v1, "RouteUsingNatTable"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Li1/g;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Li1/g;->RouteUsingNatTable:Li1/g;

    .line 40
    .line 41
    invoke-static {}, Li1/g;->$values()[Li1/g;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Li1/g;->$VALUES:[Li1/g;

    .line 46
    .line 47
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Li1/g;->$ENTRIES:Lm7/a;

    .line 52
    .line 53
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
            "Li1/g;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Li1/g;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Li1/g;
    .locals 1

    .line 1
    const-class v0, Li1/g;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Li1/g;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Li1/g;
    .locals 1

    .line 1
    sget-object v0, Li1/g;->$VALUES:[Li1/g;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Li1/g;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getExplanation()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Li1/g$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_3

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_2

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    const-string v0, "Route using a nat table"

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v0, Le7/l;

    .line 25
    .line 26
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0

    .line 30
    :cond_1
    const-string v0, "Route using transparent proxy"

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const-string v0, "Do nothing"

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    const-string v0, "Disable routing"

    .line 37
    .line 38
    :goto_0
    return-object v0
.end method
