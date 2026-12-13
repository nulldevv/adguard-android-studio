.class public final LZ0/a;
.super Ljava/lang/Object;
.source "ReduceAssistant.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B+\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J[\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u001d\u0010\u001cJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008 \u0010!R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u0014\u0010\'\u001a\u00020$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&\u00a8\u0006("
    }
    d2 = {
        "LZ0/a;",
        "",
        "",
        "LZ0/b;",
        "La1/b;",
        "reduceStrategies",
        "Lp2/e;",
        "bus",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Ljava/util/Map;Lp2/e;Lp2/M;)V",
        "LW0/a;",
        "data",
        "Lm6/E;",
        "f",
        "(LW0/a;)V",
        "",
        "blockedAds",
        "blockedTrackers",
        "blockedThreats",
        "totalRequests",
        "bytesSent",
        "bytesReceived",
        "bytesSaved",
        "g",
        "(LW0/a;JJJJJJJ)V",
        "d",
        "()V",
        "e",
        "LN0/i;",
        "event",
        "c",
        "(LN0/i;)V",
        "a",
        "Ljava/util/Map;",
        "Lp2/K;",
        "b",
        "Lp2/K;",
        "singleThread",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "LZ0/b;",
            "La1/b;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lp2/K;


# direct methods
.method public constructor <init>(Ljava/util/Map;Lp2/e;Lp2/M;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "LZ0/b;",
            "+",
            "La1/b;",
            ">;",
            "Lp2/e;",
            "Lp2/M;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "reduceStrategies"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bus"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string/jumbo v0, "threading"

    .line 12
    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LZ0/a;->a:Ljava/util/Map;

    .line 21
    .line 22
    const-string p1, "reduce-assistant"

    .line 23
    .line 24
    invoke-interface {p3, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, LZ0/a;->b:Lp2/K;

    .line 29
    .line 30
    new-instance v5, LZ0/a$a;

    .line 31
    .line 32
    invoke-direct {v5, p0}, LZ0/a$a;-><init>(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const-class p1, LN0/i;

    .line 36
    .line 37
    invoke-static {p1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const/4 v2, 0x0

    .line 42
    const/4 v3, 0x0

    .line 43
    const/4 v4, 0x1

    .line 44
    move-object v0, p2

    .line 45
    invoke-interface/range {v0 .. v5}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public static final synthetic a(LZ0/a;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, LZ0/a;->a:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(LZ0/a;LN0/i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ0/a;->c(LN0/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h(LZ0/a;LW0/a;JJJJJJJILjava/lang/Object;)V
    .locals 16

    .line 1
    move/from16 v0, p16

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-wide v4, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-wide/from16 v4, p2

    .line 12
    .line 13
    :goto_0
    and-int/lit8 v1, v0, 0x4

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    move-wide v6, v2

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-wide/from16 v6, p4

    .line 20
    .line 21
    :goto_1
    and-int/lit8 v1, v0, 0x8

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    move-wide v8, v2

    .line 26
    goto :goto_2

    .line 27
    :cond_2
    move-wide/from16 v8, p6

    .line 28
    .line 29
    :goto_2
    and-int/lit8 v1, v0, 0x10

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    move-wide v10, v2

    .line 34
    goto :goto_3

    .line 35
    :cond_3
    move-wide/from16 v10, p8

    .line 36
    .line 37
    :goto_3
    and-int/lit8 v1, v0, 0x20

    .line 38
    .line 39
    if-eqz v1, :cond_4

    .line 40
    .line 41
    move-wide v12, v2

    .line 42
    goto :goto_4

    .line 43
    :cond_4
    move-wide/from16 v12, p10

    .line 44
    .line 45
    :goto_4
    and-int/lit8 v1, v0, 0x40

    .line 46
    .line 47
    if-eqz v1, :cond_5

    .line 48
    .line 49
    move-wide v14, v2

    .line 50
    goto :goto_5

    .line 51
    :cond_5
    move-wide/from16 v14, p12

    .line 52
    .line 53
    :goto_5
    and-int/lit16 v0, v0, 0x80

    .line 54
    .line 55
    if-eqz v0, :cond_6

    .line 56
    .line 57
    goto :goto_6

    .line 58
    :cond_6
    move-wide/from16 v2, p14

    .line 59
    .line 60
    :goto_6
    move-object/from16 p2, p0

    .line 61
    .line 62
    move-object/from16 p3, p1

    .line 63
    .line 64
    move-wide/from16 p4, v4

    .line 65
    .line 66
    move-wide/from16 p6, v6

    .line 67
    .line 68
    move-wide/from16 p8, v8

    .line 69
    .line 70
    move-wide/from16 p10, v10

    .line 71
    .line 72
    move-wide/from16 p12, v12

    .line 73
    .line 74
    move-wide/from16 p14, v14

    .line 75
    .line 76
    move-wide/from16 p16, v2

    .line 77
    .line 78
    invoke-virtual/range {p2 .. p17}, LZ0/a;->g(LW0/a;JJJJJJJ)V

    .line 79
    .line 80
    .line 81
    return-void
.end method


# virtual methods
.method public final c(LN0/i;)V
    .locals 2

    .line 1
    iget-object v0, p0, LZ0/a;->b:Lp2/K;

    .line 2
    .line 3
    new-instance v1, LZ0/a$b;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, LZ0/a$b;-><init>(LN0/i;LZ0/a;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ0/a;->b:Lp2/K;

    .line 2
    .line 3
    new-instance v1, LZ0/a$c;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LZ0/a$c;-><init>(LZ0/a;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final e()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ0/a;->b:Lp2/K;

    .line 2
    .line 3
    new-instance v1, LZ0/a$d;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LZ0/a$d;-><init>(LZ0/a;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final f(LW0/a;)V
    .locals 2

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LZ0/a;->b:Lp2/K;

    .line 7
    .line 8
    new-instance v1, LZ0/a$e;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LZ0/a$e;-><init>(LZ0/a;LW0/a;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final g(LW0/a;JJJJJJJ)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-wide/from16 v3, p2

    .line 6
    .line 7
    move-wide/from16 v5, p4

    .line 8
    .line 9
    move-wide/from16 v7, p6

    .line 10
    .line 11
    move-wide/from16 v9, p8

    .line 12
    .line 13
    move-wide/from16 v11, p10

    .line 14
    .line 15
    move-wide/from16 v13, p12

    .line 16
    .line 17
    move-wide/from16 v15, p14

    .line 18
    .line 19
    const-string v0, "data"

    .line 20
    .line 21
    move-object/from16 v17, v1

    .line 22
    .line 23
    move-object/from16 v1, p1

    .line 24
    .line 25
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    move-object/from16 v1, p0

    .line 29
    .line 30
    iget-object v0, v1, LZ0/a;->b:Lp2/K;

    .line 31
    .line 32
    new-instance v1, LZ0/a$f;

    .line 33
    .line 34
    move-object/from16 v18, v0

    .line 35
    .line 36
    move-object v0, v1

    .line 37
    move-object/from16 v19, v1

    .line 38
    .line 39
    move-object/from16 v1, v17

    .line 40
    .line 41
    invoke-direct/range {v0 .. v16}, LZ0/a$f;-><init>(LZ0/a;LW0/a;JJJJJJJ)V

    .line 42
    .line 43
    .line 44
    move-object/from16 v0, v18

    .line 45
    .line 46
    move-object/from16 v1, v19

    .line 47
    .line 48
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
