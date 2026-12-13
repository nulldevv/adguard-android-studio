.class public final LW0/d$q;
.super Lkotlin/jvm/internal/r;
.source "StatisticsManager.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW0/d;->I(Ljava/lang/String;Ljava/lang/String;)J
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
.field public final synthetic e:LW0/d;

.field public final synthetic i:J

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

.field public final synthetic l:Ljava/lang/String;


# direct methods
.method public constructor <init>(LW0/d;JLjava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW0/d$q;->e:LW0/d;

    .line 2
    .line 3
    iput-wide p2, p0, LW0/d$q;->i:J

    .line 4
    .line 5
    iput-object p4, p0, LW0/d$q;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p5, p0, LW0/d$q;->k:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 8
    .line 9
    iput-object p6, p0, LW0/d$q;->l:Ljava/lang/String;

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
    invoke-virtual {p0}, LW0/d$q;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    iget-wide v0, p0, LW0/d$q;->i:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v7, LW0/a;

    iget-object v2, p0, LW0/d$q;->j:Ljava/lang/String;

    iget-object v3, p0, LW0/d$q;->k:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iget-object v6, p0, LW0/d$q;->l:Ljava/lang/String;

    move-object v1, v7

    invoke-direct/range {v1 .. v6}, LW0/a;-><init>(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JLjava/lang/String;)V

    invoke-static {v0, v7}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lm6/n;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    invoke-virtual {v0}, Lm6/n;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW0/a;

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    .line 4
    iget-object v2, p0, LW0/d$q;->e:LW0/d;

    invoke-static {v2}, LW0/d;->i(LW0/d;)Ljava/util/HashMap;

    move-result-object v2

    invoke-interface {v2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    iget-object v1, p0, LW0/d$q;->e:LW0/d;

    invoke-static {v1}, LW0/d;->e(LW0/d;)LZ0/a;

    move-result-object v1

    invoke-virtual {v0}, LW0/a;->a()LW0/a;

    move-result-object v0

    invoke-virtual {v1, v0}, LZ0/a;->f(LW0/a;)V

    .line 6
    iget-object v0, p0, LW0/d$q;->e:LW0/d;

    invoke-static {v0}, LW0/d;->a(LW0/d;)V

    return-void
.end method
