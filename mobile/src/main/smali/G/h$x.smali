.class public final LG/h$x;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogEvents.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/h;->serialize(Lc4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lc4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lc4/b;",
        "view",
        "Le7/E;",
        "a",
        "(Lc4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LG/h;


# direct methods
.method public constructor <init>(LG/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG/h$x;->e:LG/h;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lc4/b;)V
    .locals 3

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, LG/h;->e:LG/h$i;

    .line 8
    .line 9
    iget-object v1, p0, LG/h$x;->e:LG/h;

    .line 10
    .line 11
    check-cast v1, LG/h$e;

    .line 12
    .line 13
    invoke-virtual {v1}, LG/h$e;->b()LG/a;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, p1, v1}, LG/h$i;->h(LG/h$i;Lc4/b;LG/a;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LG/h$x;->e:LG/h;

    .line 21
    .line 22
    check-cast v1, LG/h$e;

    .line 23
    .line 24
    invoke-virtual {v1}, LG/h$e;->c()Ljava/util/Map;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "rules"

    .line 29
    .line 30
    invoke-static {v0, p1, v2, v1}, LG/h$i;->l(LG/h$i;Lc4/b;Ljava/lang/String;Ljava/util/Map;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, LG/h$x;->e:LG/h;

    .line 34
    .line 35
    check-cast v0, LG/h$e;

    .line 36
    .line 37
    invoke-virtual {v0}, LG/h$e;->d()Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "blockingReason"

    .line 46
    .line 47
    invoke-interface {p1, v1, v0}, Lc4/b;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lc4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG/h$x;->a(Lc4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
