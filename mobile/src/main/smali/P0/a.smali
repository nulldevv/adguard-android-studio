.class public final LP0/a;
.super Lw3/h;
.source "PrivateDnsConflictManagerImpl.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP0/a$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0017"
    }
    d2 = {
        "LP0/a;",
        "Lw3/h;",
        "Lw3/l;",
        "watcher",
        "LT0/g;",
        "protectionManager",
        "LY0/c;",
        "protectionSettingsManager",
        "Lw3/i;",
        "presenter",
        "Lm3/e;",
        "bus",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Lw3/l;LT0/g;LY0/c;Lw3/i;Lm3/e;Lm3/N;)V",
        "Le4/b;",
        "event",
        "Le7/E;",
        "k",
        "(Le4/b;)V",
        "j",
        "c",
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
.field public static final j:LP0/a$c;

.field public static final k:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lz1/p;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LP0/a$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LP0/a$c;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LP0/a;->j:LP0/a$c;

    .line 8
    .line 9
    sget-object v0, Lz1/p;->DnsEnabled:Lz1/p;

    .line 10
    .line 11
    sget-object v1, Lz1/p;->RoutingMode:Lz1/p;

    .line 12
    .line 13
    filled-new-array {v0, v1}, [Lz1/p;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LP0/a;->k:Ljava/util/Set;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lw3/l;LT0/g;LY0/c;Lw3/i;Lm3/e;Lm3/N;)V
    .locals 7

    .line 1
    const-string/jumbo v0, "watcher"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "protectionManager"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "protectionSettingsManager"

    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "presenter"

    .line 18
    .line 19
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "bus"

    .line 23
    .line 24
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "threading"

    .line 28
    .line 29
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-direct/range {p0 .. p6}, Lw3/h;-><init>(Lw3/l;Lw3/a;Lw3/b;Lw3/i;Lm3/e;Lm3/N;)V

    .line 33
    .line 34
    .line 35
    new-instance v6, LP0/a$a;

    .line 36
    .line 37
    invoke-direct {v6, p0}, LP0/a$a;-><init>(LP0/a;)V

    .line 38
    .line 39
    .line 40
    const-class p1, LT0/i;

    .line 41
    .line 42
    invoke-static {p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    const/4 v3, 0x0

    .line 47
    const/4 v4, 0x0

    .line 48
    const/4 v5, 0x1

    .line 49
    move-object v1, p5

    .line 50
    invoke-interface/range {v1 .. v6}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 51
    .line 52
    .line 53
    new-instance p6, LP0/a$b;

    .line 54
    .line 55
    invoke-direct {p6, p0}, LP0/a$b;-><init>(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    const-class p1, Le4/b;

    .line 59
    .line 60
    invoke-static {p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    const/4 p3, 0x0

    .line 65
    const/4 p4, 0x0

    .line 66
    const/4 v0, 0x1

    .line 67
    move-object p1, p5

    .line 68
    move p5, v0

    .line 69
    invoke-interface/range {p1 .. p6}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lw3/h;->i()V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public static final synthetic j(LP0/a;Le4/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP0/a;->k(Le4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final k(Le4/b;)V
    .locals 1

    .line 1
    sget-object v0, LP0/a;->k:Ljava/util/Set;

    .line 2
    .line 3
    invoke-virtual {p1}, Le4/b;->a()Le4/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, Lf7/q;->b0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0}, Lw3/h;->i()V

    .line 15
    .line 16
    .line 17
    return-void
.end method
