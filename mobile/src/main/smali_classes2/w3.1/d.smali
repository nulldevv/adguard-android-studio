.class public final Lw3/d;
.super Ljava/lang/Object;
.source "PrivateDnsConflictEvaluator.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lw3/d;",
        "",
        "<init>",
        "()V",
        "Lw3/j;",
        "state",
        "",
        "dnsProtectionRunning",
        "routingThroughLocalVpn",
        "ignoreAppState",
        "Lw3/c;",
        "a",
        "(Lw3/j;ZZZ)Lw3/c;",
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
.field public static final a:Lw3/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw3/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lw3/d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw3/d;->a:Lw3/d;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Lw3/j;ZZZ)Lw3/c;
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p3, :cond_0

    .line 7
    .line 8
    new-instance p1, Lw3/c$c;

    .line 9
    .line 10
    const-string p2, "Routing mode is not \'Local VPN\'"

    .line 11
    .line 12
    invoke-direct {p1, p2}, Lw3/c$c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    if-nez p2, :cond_1

    .line 17
    .line 18
    if-nez p4, :cond_1

    .line 19
    .line 20
    new-instance p1, Lw3/c$c;

    .line 21
    .line 22
    const-string p2, "DNS protection is not running"

    .line 23
    .line 24
    invoke-direct {p1, p2}, Lw3/c$c;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    instance-of p2, p1, Lw3/j$a;

    .line 29
    .line 30
    if-eqz p2, :cond_2

    .line 31
    .line 32
    new-instance p1, Lw3/c$c;

    .line 33
    .line 34
    const-string p2, "Private DNS is disabled"

    .line 35
    .line 36
    invoke-direct {p1, p2}, Lw3/c$c;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    new-instance p2, Lw3/c$b;

    .line 41
    .line 42
    invoke-direct {p2, p1}, Lw3/c$b;-><init>(Lw3/j;)V

    .line 43
    .line 44
    .line 45
    move-object p1, p2

    .line 46
    :goto_0
    return-object p1
.end method
