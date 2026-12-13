.class public final LW0/d$r;
.super Lkotlin/jvm/internal/r;
.source "StatisticsManager.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW0/d;->J(Ljava/lang/String;Ljava/lang/String;JJJJJ)J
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

.field public final synthetic m:LW0/d;

.field public final synthetic n:J

.field public final synthetic o:J

.field public final synthetic p:J

.field public final synthetic q:J

.field public final synthetic r:J


# direct methods
.method public constructor <init>(LW0/d;JLjava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Ljava/lang/String;LW0/d;JJJJJ)V
    .locals 3

    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p1

    .line 3
    iput-object v1, v0, LW0/d$r;->e:LW0/d;

    .line 4
    .line 5
    move-wide v1, p2

    .line 6
    iput-wide v1, v0, LW0/d$r;->i:J

    .line 7
    .line 8
    move-object v1, p4

    .line 9
    iput-object v1, v0, LW0/d$r;->j:Ljava/lang/String;

    .line 10
    .line 11
    move-object v1, p5

    .line 12
    iput-object v1, v0, LW0/d$r;->k:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 13
    .line 14
    move-object v1, p6

    .line 15
    iput-object v1, v0, LW0/d$r;->l:Ljava/lang/String;

    .line 16
    .line 17
    move-object v1, p7

    .line 18
    iput-object v1, v0, LW0/d$r;->m:LW0/d;

    .line 19
    .line 20
    move-wide v1, p8

    .line 21
    iput-wide v1, v0, LW0/d$r;->n:J

    .line 22
    .line 23
    move-wide v1, p10

    .line 24
    iput-wide v1, v0, LW0/d$r;->o:J

    .line 25
    .line 26
    move-wide v1, p12

    .line 27
    iput-wide v1, v0, LW0/d$r;->p:J

    .line 28
    .line 29
    move-wide/from16 v1, p14

    .line 30
    .line 31
    iput-wide v1, v0, LW0/d$r;->q:J

    .line 32
    .line 33
    move-wide/from16 v1, p16

    .line 34
    .line 35
    iput-wide v1, v0, LW0/d$r;->r:J

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-direct {p0, v1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 39
    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW0/d$r;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 15

    .line 2
    iget-wide v0, p0, LW0/d$r;->i:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v14, LW0/a;

    iget-object v2, p0, LW0/d$r;->j:Ljava/lang/String;

    iget-object v3, p0, LW0/d$r;->k:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iget-object v6, p0, LW0/d$r;->l:Ljava/lang/String;

    move-object v1, v14

    invoke-direct/range {v1 .. v6}, LW0/a;-><init>(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JLjava/lang/String;)V

    .line 3
    iget-object v1, p0, LW0/d$r;->m:LW0/d;

    iget-object v3, p0, LW0/d$r;->l:Ljava/lang/String;

    iget-wide v4, p0, LW0/d$r;->n:J

    iget-wide v6, p0, LW0/d$r;->o:J

    iget-wide v8, p0, LW0/d$r;->p:J

    iget-wide v10, p0, LW0/d$r;->q:J

    iget-wide v12, p0, LW0/d$r;->r:J

    move-object v2, v14

    invoke-static/range {v1 .. v13}, LW0/d;->q(LW0/d;LW0/a;Ljava/lang/String;JJJJJ)Lm6/s;

    .line 4
    invoke-static {v0, v14}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    move-result-object v0

    .line 5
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

    .line 6
    iget-object v2, p0, LW0/d$r;->e:LW0/d;

    invoke-static {v2}, LW0/d;->i(LW0/d;)Ljava/util/HashMap;

    move-result-object v2

    invoke-interface {v2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    iget-object v1, p0, LW0/d$r;->e:LW0/d;

    invoke-static {v1}, LW0/d;->e(LW0/d;)LZ0/a;

    move-result-object v1

    invoke-virtual {v0}, LW0/a;->a()LW0/a;

    move-result-object v0

    invoke-virtual {v1, v0}, LZ0/a;->f(LW0/a;)V

    .line 8
    iget-object v0, p0, LW0/d$r;->e:LW0/d;

    invoke-static {v0}, LW0/d;->a(LW0/d;)V

    return-void
.end method
