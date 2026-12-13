.class public final LE/l$r;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogManager.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/l;->t2(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Lcom/adguard/filter/NativeFilterRule;JJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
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
.field public final synthetic e:LE/l;

.field public final synthetic i:Lcom/adguard/corelibs/proxy/ConnectionInfo;

.field public final synthetic j:Lcom/adguard/corelibs/network/Protocol;

.field public final synthetic k:Lcom/adguard/filter/NativeFilterRule;

.field public final synthetic l:J

.field public final synthetic m:J


# direct methods
.method public constructor <init>(LE/l;Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Lcom/adguard/filter/NativeFilterRule;JJ)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/l$r;->e:LE/l;

    .line 2
    .line 3
    iput-object p2, p0, LE/l$r;->i:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 4
    .line 5
    iput-object p3, p0, LE/l$r;->j:Lcom/adguard/corelibs/network/Protocol;

    .line 6
    .line 7
    iput-object p4, p0, LE/l$r;->k:Lcom/adguard/filter/NativeFilterRule;

    .line 8
    .line 9
    iput-wide p5, p0, LE/l$r;->l:J

    .line 10
    .line 11
    iput-wide p7, p0, LE/l$r;->m:J

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LE/l$r;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 15

    .line 2
    iget-object v0, p0, LE/l$r;->e:LE/l;

    invoke-static {v0}, LE/l;->Z1(LE/l;)V

    .line 3
    iget-object v0, p0, LE/l$r;->i:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getDstAddress()Ljava/net/InetSocketAddress;

    move-result-object v3

    if-eqz v3, :cond_0

    .line 4
    sget-object v0, LC4/e;->n:LC4/e;

    invoke-virtual {v0, v3}, LC4/e;->t(Ljava/net/InetSocketAddress;)Ljava/lang/String;

    move-result-object v0

    :goto_0
    move-object v4, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    .line 5
    :goto_1
    new-instance v0, LE/h$s;

    .line 6
    iget-object v1, p0, LE/l$r;->i:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    invoke-static {v1}, Lg/b;->a(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;

    move-result-object v2

    .line 7
    iget-object v1, p0, LE/l$r;->j:Lcom/adguard/corelibs/network/Protocol;

    invoke-static {v1, v4}, LE/j;->c(Lcom/adguard/corelibs/network/Protocol;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 8
    iget-object v1, p0, LE/l$r;->i:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getCreationTime()J

    move-result-wide v6

    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    iget-object v1, p0, LE/l$r;->i:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    invoke-virtual {v1}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getCreationTime()J

    move-result-wide v10

    sub-long/2addr v8, v10

    .line 10
    iget-object v10, p0, LE/l$r;->k:Lcom/adguard/filter/NativeFilterRule;

    .line 11
    iget-wide v11, p0, LE/l$r;->l:J

    .line 12
    iget-wide v13, p0, LE/l$r;->m:J

    move-object v1, v0

    .line 13
    invoke-direct/range {v1 .. v14}, LE/h$s;-><init>(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLcom/adguard/filter/NativeFilterRule;JJ)V

    .line 14
    iget-object v1, p0, LE/l$r;->i:Lcom/adguard/corelibs/proxy/ConnectionInfo;

    invoke-static {v1}, Lg/b;->a(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;

    move-result-object v1

    .line 15
    invoke-static {v0, v1}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lm6/n;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LE/h;

    invoke-virtual {v0}, Lm6/n;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 17
    iget-object v2, p0, LE/l$r;->e:LE/l;

    invoke-static {v2}, LE/l;->R1(LE/l;)Ljava/util/ArrayDeque;

    move-result-object v2

    new-instance v3, Lm6/n;

    iget-object v4, p0, LE/l$r;->e:LE/l;

    invoke-static {v4}, LE/l;->S1(LE/l;)LE/l$d;

    move-result-object v4

    invoke-virtual {v4}, LE/l$d;->a()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-direct {v3, v4, v1}, Lm6/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayDeque;->addFirst(Ljava/lang/Object;)V

    .line 18
    :goto_2
    iget-object v1, p0, LE/l$r;->e:LE/l;

    invoke-static {v1}, LE/l;->R1(LE/l;)Ljava/util/ArrayDeque;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->size()I

    move-result v1

    const/16 v2, 0x2710

    if-le v1, v2, :cond_1

    .line 19
    iget-object v1, p0, LE/l$r;->e:LE/l;

    invoke-static {v1}, LE/l;->R1(LE/l;)Ljava/util/ArrayDeque;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pollLast()Ljava/lang/Object;

    goto :goto_2

    .line 20
    :cond_1
    iget-object v1, p0, LE/l$r;->e:LE/l;

    invoke-static {v1}, LE/l;->O0(LE/l;)Lp2/e;

    move-result-object v1

    new-instance v2, LE/m;

    invoke-direct {v2, v0}, LE/m;-><init>(Ljava/lang/String;)V

    .line 21
    const-class v0, LE/m;

    invoke-static {v0}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
