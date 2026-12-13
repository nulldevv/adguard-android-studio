.class public final LZ0/a$f;
.super Lkotlin/jvm/internal/r;
.source "ReduceAssistant.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ0/a;->g(LW0/a;JJJJJJJ)V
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
.field public final synthetic e:LZ0/a;

.field public final synthetic i:LW0/a;

.field public final synthetic j:J

.field public final synthetic k:J

.field public final synthetic l:J

.field public final synthetic m:J

.field public final synthetic n:J

.field public final synthetic o:J

.field public final synthetic p:J


# direct methods
.method public constructor <init>(LZ0/a;LW0/a;JJJJJJJ)V
    .locals 3

    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p1

    .line 3
    iput-object v1, v0, LZ0/a$f;->e:LZ0/a;

    .line 4
    .line 5
    move-object v1, p2

    .line 6
    iput-object v1, v0, LZ0/a$f;->i:LW0/a;

    .line 7
    .line 8
    move-wide v1, p3

    .line 9
    iput-wide v1, v0, LZ0/a$f;->j:J

    .line 10
    .line 11
    move-wide v1, p5

    .line 12
    iput-wide v1, v0, LZ0/a$f;->k:J

    .line 13
    .line 14
    move-wide v1, p7

    .line 15
    iput-wide v1, v0, LZ0/a$f;->l:J

    .line 16
    .line 17
    move-wide v1, p9

    .line 18
    iput-wide v1, v0, LZ0/a$f;->m:J

    .line 19
    .line 20
    move-wide v1, p11

    .line 21
    iput-wide v1, v0, LZ0/a$f;->n:J

    .line 22
    .line 23
    move-wide/from16 v1, p13

    .line 24
    .line 25
    iput-wide v1, v0, LZ0/a$f;->o:J

    .line 26
    .line 27
    move-wide/from16 v1, p15

    .line 28
    .line 29
    iput-wide v1, v0, LZ0/a$f;->p:J

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-direct {p0, v1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 33
    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ0/a$f;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 33

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, LZ0/a$f;->e:LZ0/a;

    invoke-static {v1}, LZ0/a;->a(LZ0/a;)Ljava/util/Map;

    move-result-object v1

    iget-object v14, v0, LZ0/a$f;->i:LW0/a;

    iget-wide v12, v0, LZ0/a$f;->j:J

    iget-wide v10, v0, LZ0/a$f;->k:J

    iget-wide v8, v0, LZ0/a$f;->l:J

    iget-wide v6, v0, LZ0/a$f;->m:J

    iget-wide v4, v0, LZ0/a$f;->n:J

    iget-wide v2, v0, LZ0/a$f;->o:J

    move-wide v15, v8

    iget-wide v8, v0, LZ0/a$f;->p:J

    .line 3
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Ljava/util/Map$Entry;

    .line 4
    invoke-interface/range {v17 .. v17}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v17

    check-cast v17, La1/b;

    move-wide/from16 v18, v2

    move-object/from16 v2, v17

    move-object v3, v14

    move-wide/from16 v20, v4

    move-wide v4, v12

    move-wide/from16 v22, v6

    move-wide v6, v10

    move-wide/from16 v26, v8

    move-wide/from16 v24, v15

    move-wide/from16 v8, v24

    move-wide/from16 v28, v10

    move-wide/from16 v10, v22

    move-wide/from16 v30, v12

    move-wide/from16 v12, v20

    move-object/from16 v32, v14

    move-wide/from16 v14, v18

    move-wide/from16 v16, v26

    .line 5
    invoke-virtual/range {v2 .. v17}, La1/b;->d(LW0/a;JJJJJJJ)V

    move-wide/from16 v2, v18

    move-wide/from16 v4, v20

    move-wide/from16 v6, v22

    move-wide/from16 v15, v24

    move-wide/from16 v8, v26

    move-wide/from16 v10, v28

    move-wide/from16 v12, v30

    move-object/from16 v14, v32

    goto :goto_0

    :cond_0
    return-void
.end method
