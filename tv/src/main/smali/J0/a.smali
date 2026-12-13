.class public final LJ0/a;
.super Lz2/h;
.source "PrivateDnsConflictManagerImpl.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ0/a$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0017"
    }
    d2 = {
        "LJ0/a;",
        "Lz2/h;",
        "Lz2/l;",
        "watcher",
        "LN0/g;",
        "protectionManager",
        "LS0/a;",
        "protectionSettingsManager",
        "Lz2/i;",
        "presenter",
        "Lp2/e;",
        "bus",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Lz2/l;LN0/g;LS0/a;Lz2/i;Lp2/e;Lp2/M;)V",
        "Lh3/b;",
        "event",
        "Lm6/E;",
        "k",
        "(Lh3/b;)V",
        "j",
        "c",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final j:LJ0/a$c;

.field public static final k:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lo1/p;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LJ0/a$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LJ0/a$c;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LJ0/a;->j:LJ0/a$c;

    .line 8
    .line 9
    sget-object v0, Lo1/p;->DnsEnabled:Lo1/p;

    .line 10
    .line 11
    sget-object v1, Lo1/p;->RoutingMode:Lo1/p;

    .line 12
    .line 13
    filled-new-array {v0, v1}, [Lo1/p;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Ln6/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LJ0/a;->k:Ljava/util/Set;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lz2/l;LN0/g;LS0/a;Lz2/i;Lp2/e;Lp2/M;)V
    .locals 7

    .line 1
    const-string/jumbo v0, "watcher"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "protectionManager"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "protectionSettingsManager"

    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "presenter"

    .line 18
    .line 19
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "bus"

    .line 23
    .line 24
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string/jumbo v0, "threading"

    .line 28
    .line 29
    .line 30
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-direct/range {p0 .. p6}, Lz2/h;-><init>(Lz2/l;Lz2/a;Lz2/b;Lz2/i;Lp2/e;Lp2/M;)V

    .line 34
    .line 35
    .line 36
    new-instance v6, LJ0/a$a;

    .line 37
    .line 38
    invoke-direct {v6, p0}, LJ0/a$a;-><init>(LJ0/a;)V

    .line 39
    .line 40
    .line 41
    const-class p1, LN0/i;

    .line 42
    .line 43
    invoke-static {p1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const/4 v3, 0x0

    .line 48
    const/4 v4, 0x0

    .line 49
    const/4 v5, 0x1

    .line 50
    move-object v1, p5

    .line 51
    invoke-interface/range {v1 .. v6}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 52
    .line 53
    .line 54
    new-instance p6, LJ0/a$b;

    .line 55
    .line 56
    invoke-direct {p6, p0}, LJ0/a$b;-><init>(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    const-class p1, Lh3/b;

    .line 60
    .line 61
    invoke-static {p1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    const/4 p3, 0x0

    .line 66
    const/4 p4, 0x0

    .line 67
    const/4 v0, 0x1

    .line 68
    move-object p1, p5

    .line 69
    move p5, v0

    .line 70
    invoke-interface/range {p1 .. p6}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lz2/h;->i()V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public static final synthetic j(LJ0/a;Lh3/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ0/a;->k(Lh3/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final k(Lh3/b;)V
    .locals 1

    .line 1
    sget-object v0, LJ0/a;->k:Ljava/util/Set;

    .line 2
    .line 3
    invoke-virtual {p1}, Lh3/b;->a()Lh3/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, Ln6/q;->b0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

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
    invoke-virtual {p0}, Lz2/h;->i()V

    .line 15
    .line 16
    .line 17
    return-void
.end method
