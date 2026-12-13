.class public final LG/h$i$k;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogEvents.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/h$i;->u(Lc4/a;)LG/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lc4/a;",
        "LG/h$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lc4/a;",
        "view",
        "LG/h$c;",
        "a",
        "(Lc4/a;)LG/h$c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LG/h$i$k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LG/h$i$k;

    .line 2
    .line 3
    invoke-direct {v0}, LG/h$i$k;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG/h$i$k;->e:LG/h$i$k;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(Lc4/a;)LG/h$c;
    .locals 12

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, LG/h$c;

    .line 8
    .line 9
    const-string v1, "packageName"

    .line 10
    .line 11
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    const-string v1, ""

    .line 18
    .line 19
    :cond_0
    move-object v2, v1

    .line 20
    sget-object v1, LG/h;->e:LG/h$i;

    .line 21
    .line 22
    const-string v3, "destinationAddress"

    .line 23
    .line 24
    invoke-static {v1, p1, v3}, LG/h$i;->f(LG/h$i;Lc4/a;Ljava/lang/String;)Ljava/net/InetSocketAddress;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const-string v1, "domain"

    .line 29
    .line 30
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    const-string v1, "requestUrl"

    .line 35
    .line 36
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    const-string v1, "creationTime"

    .line 41
    .line 42
    invoke-interface {p1, v1}, Lc4/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-wide/16 v6, 0x0

    .line 47
    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 51
    .line 52
    .line 53
    move-result-wide v8

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    move-wide v8, v6

    .line 56
    :goto_0
    const-string v1, "elapsedTime"

    .line 57
    .line 58
    invoke-interface {p1, v1}, Lc4/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 65
    .line 66
    .line 67
    move-result-wide v6

    .line 68
    :cond_2
    move-wide v10, v6

    .line 69
    const-string v1, "firewallBlockingStrategy"

    .line 70
    .line 71
    sget-object v6, LH/w;->k:LH/w$a;

    .line 72
    .line 73
    invoke-interface {p1, v1, v6}, Lc4/a;->q(Ljava/lang/String;LX3/a;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, LH/w;

    .line 78
    .line 79
    move-object v1, v0

    .line 80
    move-wide v6, v8

    .line 81
    move-wide v8, v10

    .line 82
    move-object v10, p1

    .line 83
    invoke-direct/range {v1 .. v10}, LG/h$c;-><init>(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLH/w;)V

    .line 84
    .line 85
    .line 86
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lc4/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG/h$i$k;->a(Lc4/a;)LG/h$c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
