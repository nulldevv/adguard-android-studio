.class public final Lc1/p;
.super Lkotlin/jvm/internal/r;
.source "StatisticsManager.kt"

# interfaces
.implements Lt7/a;


# annotations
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
.field public final synthetic e:Lc1/n;

.field public final synthetic i:J

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:J

.field public final synthetic l:J

.field public final synthetic m:J

.field public final synthetic n:J

.field public final synthetic o:J


# direct methods
.method public constructor <init>(Lc1/n;JLjava/lang/String;JJJJJ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc1/p;->e:Lc1/n;

    .line 2
    .line 3
    iput-wide p2, p0, Lc1/p;->i:J

    .line 4
    .line 5
    iput-object p4, p0, Lc1/p;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-wide p5, p0, Lc1/p;->k:J

    .line 8
    .line 9
    iput-wide p7, p0, Lc1/p;->l:J

    .line 10
    .line 11
    iput-wide p9, p0, Lc1/p;->m:J

    .line 12
    .line 13
    iput-wide p11, p0, Lc1/p;->n:J

    .line 14
    .line 15
    iput-wide p13, p0, Lc1/p;->o:J

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lc1/p;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 20

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, Lc1/p;->e:Lc1/n;

    invoke-static {v1}, Lc1/n;->q(Lc1/n;)Ljava/util/HashMap;

    move-result-object v1

    iget-wide v2, v0, Lc1/p;->i:J

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc1/k;

    if-nez v1, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v2, v0, Lc1/p;->e:Lc1/n;

    .line 4
    iget-object v4, v0, Lc1/p;->j:Ljava/lang/String;

    iget-wide v5, v0, Lc1/p;->k:J

    iget-wide v7, v0, Lc1/p;->l:J

    iget-wide v9, v0, Lc1/p;->m:J

    iget-wide v11, v0, Lc1/p;->n:J

    iget-wide v13, v0, Lc1/p;->o:J

    move-object v3, v1

    .line 5
    invoke-static/range {v2 .. v14}, Lc1/n;->y(Lc1/n;Lc1/k;Ljava/lang/String;JJJJJ)Le7/s;

    move-result-object v2

    invoke-virtual {v2}, Le7/s;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v8

    invoke-virtual {v2}, Le7/s;->b()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v6

    invoke-virtual {v2}, Le7/s;->c()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v18

    .line 6
    iget-object v2, v0, Lc1/p;->e:Lc1/n;

    invoke-static {v2}, Lc1/n;->k(Lc1/n;)Lf1/a;

    move-result-object v4

    .line 7
    invoke-virtual {v1}, Lc1/k;->a()Lc1/k;

    move-result-object v5

    .line 8
    iget-wide v10, v0, Lc1/p;->l:J

    .line 9
    iget-wide v12, v0, Lc1/p;->m:J

    .line 10
    iget-wide v14, v0, Lc1/p;->n:J

    .line 11
    iget-wide v1, v0, Lc1/p;->o:J

    move-wide/from16 v16, v1

    .line 12
    invoke-virtual/range {v4 .. v19}, Lf1/a;->g(Lc1/k;JJJJJJJ)V

    .line 13
    iget-object v1, v0, Lc1/p;->e:Lc1/n;

    invoke-static {v1}, Lc1/n;->a(Lc1/n;)V

    return-void
.end method
