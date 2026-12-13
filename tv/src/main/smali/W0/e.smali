.class public final LW0/e;
.super Lkotlin/jvm/internal/r;
.source "StatisticsManager.kt"

# interfaces
.implements LB6/a;


# annotations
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

.field public final synthetic j:J

.field public final synthetic k:J


# direct methods
.method public constructor <init>(LW0/d;JJJ)V
    .locals 0

    .line 1
    iput-object p1, p0, LW0/e;->e:LW0/d;

    .line 2
    .line 3
    iput-wide p2, p0, LW0/e;->i:J

    .line 4
    .line 5
    iput-wide p4, p0, LW0/e;->j:J

    .line 6
    .line 7
    iput-wide p6, p0, LW0/e;->k:J

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW0/e;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 21

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, LW0/e;->e:LW0/d;

    invoke-static {v1}, LW0/d;->i(LW0/d;)Ljava/util/HashMap;

    move-result-object v1

    iget-wide v2, v0, LW0/e;->i:J

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW0/a;

    if-nez v1, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-virtual {v1}, LW0/a;->g()J

    move-result-wide v2

    iget-wide v4, v0, LW0/e;->j:J

    add-long/2addr v2, v4

    invoke-virtual {v1, v2, v3}, LW0/a;->s(J)V

    .line 4
    invoke-virtual {v1}, LW0/a;->e()J

    move-result-wide v2

    iget-wide v4, v0, LW0/e;->k:J

    add-long/2addr v2, v4

    invoke-virtual {v1, v2, v3}, LW0/a;->q(J)V

    .line 5
    iget-object v2, v0, LW0/e;->e:LW0/d;

    invoke-static {v2}, LW0/d;->e(LW0/d;)LZ0/a;

    move-result-object v3

    .line 6
    invoke-virtual {v1}, LW0/a;->a()LW0/a;

    move-result-object v4

    .line 7
    iget-wide v13, v0, LW0/e;->j:J

    .line 8
    iget-wide v1, v0, LW0/e;->k:J

    move-wide v15, v1

    const/16 v19, 0x9e

    const/16 v20, 0x0

    const-wide/16 v5, 0x0

    const-wide/16 v7, 0x0

    const-wide/16 v9, 0x0

    const-wide/16 v11, 0x0

    const-wide/16 v17, 0x0

    .line 9
    invoke-static/range {v3 .. v20}, LZ0/a;->h(LZ0/a;LW0/a;JJJJJJJILjava/lang/Object;)V

    .line 10
    iget-object v1, v0, LW0/e;->e:LW0/d;

    invoke-static {v1}, LW0/d;->a(LW0/d;)V

    return-void
.end method
