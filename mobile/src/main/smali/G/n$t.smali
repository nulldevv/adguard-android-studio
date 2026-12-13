.class public final LG/n$t;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/n;->cc(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LG/n;

.field public final synthetic i:Lcom/adguard/corelibs/proxy/RequestProcessedEvent;

.field public final synthetic j:Lcom/adguard/corelibs/proxy/TlsInfoEvent;


# direct methods
.method public constructor <init>(LG/n;Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG/n$t;->e:LG/n;

    .line 2
    .line 3
    iput-object p2, p0, LG/n$t;->i:Lcom/adguard/corelibs/proxy/RequestProcessedEvent;

    .line 4
    .line 5
    iput-object p3, p0, LG/n$t;->j:Lcom/adguard/corelibs/proxy/TlsInfoEvent;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG/n$t;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, LG/n$t;->e:LG/n;

    invoke-static {v0}, LG/n;->Ib(LG/n;)V

    .line 3
    iget-object v0, p0, LG/n$t;->i:Lcom/adguard/corelibs/proxy/RequestProcessedEvent;

    iget-object v1, p0, LG/n$t;->j:Lcom/adguard/corelibs/proxy/TlsInfoEvent;

    invoke-static {v0, v1}, LG/l;->e(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)LG/h$o;

    move-result-object v0

    iget-object v1, p0, LG/n$t;->i:Lcom/adguard/corelibs/proxy/RequestProcessedEvent;

    iget-object v1, v1, Lcom/adguard/corelibs/proxy/RequestProcessedEvent;->appName:Ljava/lang/String;

    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v0

    .line 4
    invoke-virtual {v0}, Le7/n;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LG/h;

    invoke-virtual {v0}, Le7/n;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 5
    iget-object v2, p0, LG/n$t;->e:LG/n;

    invoke-static {v2}, LG/n;->zb(LG/n;)Ljava/util/ArrayDeque;

    move-result-object v2

    new-instance v3, Le7/n;

    iget-object v4, p0, LG/n$t;->e:LG/n;

    invoke-static {v4}, LG/n;->Bb(LG/n;)LG/n$h;

    move-result-object v4

    invoke-virtual {v4}, LG/n$h;->a()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-direct {v3, v4, v1}, Le7/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayDeque;->addFirst(Ljava/lang/Object;)V

    .line 6
    :goto_0
    iget-object v1, p0, LG/n$t;->e:LG/n;

    invoke-static {v1}, LG/n;->zb(LG/n;)Ljava/util/ArrayDeque;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->size()I

    move-result v1

    const/16 v2, 0x2710

    if-le v1, v2, :cond_0

    .line 7
    iget-object v1, p0, LG/n$t;->e:LG/n;

    invoke-static {v1}, LG/n;->zb(LG/n;)Ljava/util/ArrayDeque;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pollLast()Ljava/lang/Object;

    goto :goto_0

    .line 8
    :cond_0
    iget-object v1, p0, LG/n$t;->e:LG/n;

    invoke-static {v1}, LG/n;->yb(LG/n;)Lm3/e;

    move-result-object v1

    new-instance v2, LG/o;

    invoke-direct {v2, v0}, LG/o;-><init>(Ljava/lang/String;)V

    .line 9
    const-class v0, LG/o;

    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
