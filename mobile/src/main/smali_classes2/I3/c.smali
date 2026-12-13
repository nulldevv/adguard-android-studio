.class public final enum LI3/c;
.super Ljava/lang/Enum;
.source "DnsServerType.kt"

# interfaces
.implements LX3/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI3/c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LI3/c;",
        ">;",
        "LX3/b;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0086\u0081\u0002\u0018\u0000 \r2\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000eB\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u000cj\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012j\u0002\u0008\u0013j\u0002\u0008\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "LI3/c;",
        "",
        "LX3/b;",
        "",
        "value",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "Lc4/b;",
        "view",
        "Le7/E;",
        "serialize",
        "(Lc4/b;)V",
        "Ljava/lang/String;",
        "Companion",
        "a",
        "Regular",
        "Encrypted",
        "DoH",
        "DoT",
        "DoQ",
        "Multitypes",
        "dns_servers_release"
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

.field private static final synthetic $VALUES:[LI3/c;

.field public static final Companion:LI3/c$a;

.field public static final enum DoH:LI3/c;

.field public static final enum DoQ:LI3/c;

.field public static final enum DoT:LI3/c;

.field public static final enum Encrypted:LI3/c;

.field public static final enum Multitypes:LI3/c;

.field public static final enum Regular:LI3/c;


# instance fields
.field private final value:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[LI3/c;
    .locals 6

    .line 1
    sget-object v0, LI3/c;->Regular:LI3/c;

    .line 2
    .line 3
    sget-object v1, LI3/c;->Encrypted:LI3/c;

    .line 4
    .line 5
    sget-object v2, LI3/c;->DoH:LI3/c;

    .line 6
    .line 7
    sget-object v3, LI3/c;->DoT:LI3/c;

    .line 8
    .line 9
    sget-object v4, LI3/c;->DoQ:LI3/c;

    .line 10
    .line 11
    sget-object v5, LI3/c;->Multitypes:LI3/c;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [LI3/c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LI3/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "dns"

    .line 5
    .line 6
    const-string v3, "Regular"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, LI3/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LI3/c;->Regular:LI3/c;

    .line 12
    .line 13
    new-instance v0, LI3/c;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "dnscrypt"

    .line 17
    .line 18
    const-string v3, "Encrypted"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, LI3/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LI3/c;->Encrypted:LI3/c;

    .line 24
    .line 25
    new-instance v0, LI3/c;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "doh"

    .line 29
    .line 30
    const-string v3, "DoH"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, LI3/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, LI3/c;->DoH:LI3/c;

    .line 36
    .line 37
    new-instance v0, LI3/c;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "dot"

    .line 41
    .line 42
    const-string v3, "DoT"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, LI3/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, LI3/c;->DoT:LI3/c;

    .line 48
    .line 49
    new-instance v0, LI3/c;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "doq"

    .line 53
    .line 54
    const-string v3, "DoQ"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, LI3/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LI3/c;->DoQ:LI3/c;

    .line 60
    .line 61
    new-instance v0, LI3/c;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const-string v2, "multi"

    .line 65
    .line 66
    const-string v3, "Multitypes"

    .line 67
    .line 68
    invoke-direct {v0, v3, v1, v2}, LI3/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, LI3/c;->Multitypes:LI3/c;

    .line 72
    .line 73
    invoke-static {}, LI3/c;->$values()[LI3/c;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sput-object v0, LI3/c;->$VALUES:[LI3/c;

    .line 78
    .line 79
    invoke-static {v0}, Lm7/b;->a([Ljava/lang/Enum;)Lm7/a;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    sput-object v0, LI3/c;->$ENTRIES:Lm7/a;

    .line 84
    .line 85
    new-instance v0, LI3/c$a;

    .line 86
    .line 87
    const/4 v1, 0x0

    .line 88
    invoke-direct {v0, v1}, LI3/c$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 89
    .line 90
    .line 91
    sput-object v0, LI3/c;->Companion:LI3/c$a;

    .line 92
    .line 93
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
    iput-object p3, p0, LI3/c;->value:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static final synthetic access$getValue$p(LI3/c;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LI3/c;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static getEntries()Lm7/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm7/a<",
            "LI3/c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LI3/c;->$ENTRIES:Lm7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LI3/c;
    .locals 1

    .line 1
    const-class v0, LI3/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LI3/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LI3/c;
    .locals 1

    .line 1
    sget-object v0, LI3/c;->$VALUES:[LI3/c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LI3/c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public serialize(Lc4/b;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI3/c;->value:Ljava/lang/String;

    .line 7
    .line 8
    invoke-interface {p1, v0}, Lc4/b;->k(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
