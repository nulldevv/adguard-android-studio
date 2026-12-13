.class public final LG/n$w;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/n;->fc(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;JJ)V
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

.field public final synthetic i:Lcom/adguard/corelibs/proxy/ConnectionInfo;

.field public final synthetic j:Lcom/adguard/corelibs/network/Protocol;

.field public final synthetic k:J

.field public final synthetic l:J


# direct methods
.method public constructor <init>(LG/n;Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;JJ)V
    .locals 0

    .line 1
    iput-object p1, p0, LG/n$w;->e:LG/n;

    .line 2
    .line 3
    iput-object p2, p0, LG/n$w;->i:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 4
    .line 5
    iput-object p3, p0, LG/n$w;->j:Lcom/adguard/corelibs/network/Protocol;

    .line 6
    .line 7
    iput-wide p4, p0, LG/n$w;->k:J

    .line 8
    .line 9
    iput-wide p6, p0, LG/n$w;->l:J

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG/n$w;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 14

    .line 2
    iget-object v0, p0, LG/n$w;->e:LG/n;

    invoke-static {v0}, LG/n;->Ib(LG/n;)V

    .line 3
    iget-object v0, p0, LG/n$w;->i:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getDstAddress()Ljava/net/InetSocketAddress;

    move-result-object v7

    if-eqz v7, :cond_0

    .line 4
    sget-object v0, LG5/e;->n:LG5/e;

    invoke-virtual {v0, v7}, LG5/e;->z(Ljava/net/InetSocketAddress;)Ljava/lang/String;

    move-result-object v0

    :goto_0
    move-object v8, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    .line 5
    :goto_1
    new-instance v0, LG/h$h;

    .line 6
    iget-object v1, p0, LG/n$w;->i:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    invoke-static {v1}, Lg/d;->a(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;

    move-result-object v2

    .line 7
    iget-object v1, p0, LG/n$w;->i:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getCreationTime()J

    move-result-wide v3

    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    iget-object v1, p0, LG/n$w;->i:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getCreationTime()J

    move-result-wide v9

    sub-long/2addr v5, v9

    .line 9
    iget-object v1, p0, LG/n$w;->j:Lcom/adguard/corelibs/network/Protocol;

    invoke-static {v1, v8}, LG/l;->c(Lcom/adguard/corelibs/network/Protocol;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 10
    iget-wide v10, p0, LG/n$w;->k:J

    .line 11
    iget-wide v12, p0, LG/n$w;->l:J

    move-object v1, v0

    .line 12
    invoke-direct/range {v1 .. v13}, LG/h$h;-><init>(Ljava/lang/String;JJLjava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJ)V

    .line 13
    iget-object v1, p0, LG/n$w;->i:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    invoke-static {v1}, Lg/d;->a(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;

    move-result-object v1

    .line 14
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v0

    .line 15
    invoke-virtual {v0}, Le7/n;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LG/h;

    invoke-virtual {v0}, Le7/n;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 16
    iget-object v2, p0, LG/n$w;->e:LG/n;

    invoke-static {v2}, LG/n;->zb(LG/n;)Ljava/util/ArrayDeque;

    move-result-object v2

    new-instance v3, Le7/n;

    iget-object v4, p0, LG/n$w;->e:LG/n;

    invoke-static {v4}, LG/n;->Bb(LG/n;)LG/n$h;

    move-result-object v4

    invoke-virtual {v4}, LG/n$h;->a()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-direct {v3, v4, v1}, Le7/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayDeque;->addFirst(Ljava/lang/Object;)V

    .line 17
    :goto_2
    iget-object v1, p0, LG/n$w;->e:LG/n;

    invoke-static {v1}, LG/n;->zb(LG/n;)Ljava/util/ArrayDeque;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->size()I

    move-result v1

    const/16 v2, 0x2710

    if-le v1, v2, :cond_1

    .line 18
    iget-object v1, p0, LG/n$w;->e:LG/n;

    invoke-static {v1}, LG/n;->zb(LG/n;)Ljava/util/ArrayDeque;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pollLast()Ljava/lang/Object;

    goto :goto_2

    .line 19
    :cond_1
    iget-object v1, p0, LG/n$w;->e:LG/n;

    invoke-static {v1}, LG/n;->yb(LG/n;)Lm3/e;

    move-result-object v1

    new-instance v2, LG/o;

    invoke-direct {v2, v0}, LG/o;-><init>(Ljava/lang/String;)V

    .line 20
    const-class v0, LG/o;

    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
