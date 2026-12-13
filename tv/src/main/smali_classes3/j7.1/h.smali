.class public final Lj7/h;
.super Ljava/lang/Object;
.source "DeserializationComponentsForJava.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj7/h$a;
    }
.end annotation


# static fields
.field public static final b:Lj7/h$a;


# instance fields
.field public final a:LE7/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lj7/h$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lj7/h$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lj7/h;->b:Lj7/h$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LH7/n;LR6/H;LE7/l;Lj7/k;Lj7/e;Ld7/f;LR6/K;LE7/r;LZ6/c;LE7/j;LJ7/l;LL7/a;)V
    .locals 24

    move-object/from16 v1, p1

    const-string v0, "storageManager"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "moduleDescriptor"

    move-object/from16 v2, p2

    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configuration"

    move-object/from16 v3, p3

    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "classDataFinder"

    move-object/from16 v4, p4

    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotationAndConstantLoader"

    move-object/from16 v5, p5

    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "packageFragmentProvider"

    move-object/from16 v6, p6

    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "notFoundClasses"

    move-object/from16 v12, p7

    invoke-static {v12, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorReporter"

    move-object/from16 v8, p8

    invoke-static {v8, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lookupTracker"

    move-object/from16 v9, p9

    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "contractDeserializer"

    move-object/from16 v13, p10

    invoke-static {v13, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kotlinTypeChecker"

    move-object/from16 v15, p11

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeAttributeTranslators"

    move-object/from16 v7, p12

    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-interface/range {p2 .. p2}, LR6/H;->n()LO6/h;

    move-result-object v0

    instance-of v10, v0, LQ6/f;

    if-eqz v10, :cond_0

    check-cast v0, LQ6/f;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 3
    :goto_0
    new-instance v14, LE7/k;

    .line 4
    sget-object v10, LE7/w$a;->a:LE7/w$a;

    sget-object v11, Lj7/l;->a:Lj7/l;

    .line 5
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    move-result-object v17

    if-eqz v0, :cond_1

    .line 6
    invoke-virtual {v0}, LQ6/f;->I0()LQ6/i;

    move-result-object v16

    if-eqz v16, :cond_1

    :goto_1
    move-object/from16 v21, v16

    goto :goto_2

    :cond_1
    sget-object v16, LT6/a$a;->a:LT6/a$a;

    goto :goto_1

    :goto_2
    if-eqz v0, :cond_2

    .line 7
    invoke-virtual {v0}, LQ6/f;->I0()LQ6/i;

    move-result-object v0

    if-eqz v0, :cond_2

    :goto_3
    move-object/from16 v22, v0

    goto :goto_4

    :cond_2
    sget-object v0, LT6/c$b;->a:LT6/c$b;

    goto :goto_3

    .line 8
    :goto_4
    sget-object v0, Lp7/i;->a:Lp7/i;

    invoke-virtual {v0}, Lp7/i;->a()Ls7/g;

    move-result-object v16

    .line 9
    new-instance v0, LA7/b;

    move-object/from16 v18, v0

    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    move-result-object v2

    invoke-direct {v0, v1, v2}, LA7/b;-><init>(LH7/n;Ljava/lang/Iterable;)V

    .line 10
    invoke-virtual/range {p12 .. p12}, LL7/a;->a()Ljava/util/List;

    move-result-object v19

    .line 11
    sget-object v20, LE7/u;->a:LE7/u;

    move-object v0, v14

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object v7, v10

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object v10, v11

    move-object/from16 v11, v17

    move-object/from16 v12, p7

    move-object/from16 v13, p10

    move-object/from16 v23, v14

    move-object/from16 v14, v21

    move-object/from16 v15, v22

    move-object/from16 v17, p11

    .line 12
    invoke-direct/range {v0 .. v20}, LE7/k;-><init>(LH7/n;LR6/H;LE7/l;LE7/h;LE7/c;LR6/M;LE7/w;LE7/r;LZ6/c;LE7/s;Ljava/lang/Iterable;LR6/K;LE7/j;LT6/a;LT6/c;Ls7/g;LJ7/l;LA7/a;Ljava/util/List;LE7/q;)V

    move-object/from16 v0, p0

    move-object/from16 v1, v23

    iput-object v1, v0, Lj7/h;->a:LE7/k;

    return-void
.end method


# virtual methods
.method public final a()LE7/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lj7/h;->a:LE7/k;

    .line 2
    .line 3
    return-object v0
.end method
