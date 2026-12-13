.class public final enum LT2/h;
.super Ljava/lang/Enum;
.source "RuleDestination.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LT2/h;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0005\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "LT2/h;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "UserRules",
        "DnsUserRules",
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

.field private static final synthetic $VALUES:[LT2/h;

.field public static final enum DnsUserRules:LT2/h;

.field public static final enum UserRules:LT2/h;


# direct methods
.method private static final synthetic $values()[LT2/h;
    .locals 2

    .line 1
    sget-object v0, LT2/h;->UserRules:LT2/h;

    .line 2
    .line 3
    sget-object v1, LT2/h;->DnsUserRules:LT2/h;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [LT2/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LT2/h;

    .line 2
    .line 3
    const-string v1, "UserRules"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LT2/h;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LT2/h;->UserRules:LT2/h;

    .line 10
    .line 11
    new-instance v0, LT2/h;

    .line 12
    .line 13
    const-string v1, "DnsUserRules"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, LT2/h;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LT2/h;->DnsUserRules:LT2/h;

    .line 20
    .line 21
    invoke-static {}, LT2/h;->$values()[LT2/h;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, LT2/h;->$VALUES:[LT2/h;

    .line 26
    .line 27
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, LT2/h;->$ENTRIES:Lm7/a;

    .line 32
    .line 33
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
            "LT2/h;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LT2/h;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LT2/h;
    .locals 1

    .line 1
    const-class v0, LT2/h;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LT2/h;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LT2/h;
    .locals 1

    .line 1
    sget-object v0, LT2/h;->$VALUES:[LT2/h;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LT2/h;

    .line 8
    .line 9
    return-object v0
.end method
