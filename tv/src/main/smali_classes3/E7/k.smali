.class public final LE7/k;
.super Ljava/lang/Object;
.source "context.kt"


# instance fields
.field public final a:LH7/n;

.field public final b:LR6/H;

.field public final c:LE7/l;

.field public final d:LE7/h;

.field public final e:LE7/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LE7/c<",
            "LS6/c;",
            "Lw7/g<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final f:LR6/M;

.field public final g:LE7/w;

.field public final h:LE7/r;

.field public final i:LZ6/c;

.field public final j:LE7/s;

.field public final k:Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "LT6/b;",
            ">;"
        }
    .end annotation
.end field

.field public final l:LR6/K;

.field public final m:LE7/j;

.field public final n:LT6/a;

.field public final o:LT6/c;

.field public final p:Ls7/g;

.field public final q:LJ7/l;

.field public final r:LA7/a;

.field public final s:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LI7/c0;",
            ">;"
        }
    .end annotation
.end field

.field public final t:LE7/q;

.field public final u:LE7/i;


# direct methods
.method public constructor <init>(LH7/n;LR6/H;LE7/l;LE7/h;LE7/c;LR6/M;LE7/w;LE7/r;LZ6/c;LE7/s;Ljava/lang/Iterable;LR6/K;LE7/j;LT6/a;LT6/c;Ls7/g;LJ7/l;LA7/a;Ljava/util/List;LE7/q;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH7/n;",
            "LR6/H;",
            "LE7/l;",
            "LE7/h;",
            "LE7/c<",
            "+",
            "LS6/c;",
            "+",
            "Lw7/g<",
            "*>;>;",
            "LR6/M;",
            "LE7/w;",
            "LE7/r;",
            "LZ6/c;",
            "LE7/s;",
            "Ljava/lang/Iterable<",
            "+",
            "LT6/b;",
            ">;",
            "LR6/K;",
            "LE7/j;",
            "LT6/a;",
            "LT6/c;",
            "Ls7/g;",
            "LJ7/l;",
            "LA7/a;",
            "Ljava/util/List<",
            "+",
            "LI7/c0;",
            ">;",
            "LE7/q;",
            ")V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    move-object/from16 v13, p13

    move-object/from16 v14, p14

    move-object/from16 v15, p15

    move-object/from16 v0, p16

    const-string v0, "storageManager"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "moduleDescriptor"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configuration"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "classDataFinder"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotationAndConstantLoader"

    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "packageFragmentProvider"

    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "localClassifierTypeSettings"

    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorReporter"

    invoke-static {v8, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lookupTracker"

    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flexibleTypeDeserializer"

    invoke-static {v10, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fictitiousClassDescriptorFactories"

    invoke-static {v11, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "notFoundClasses"

    invoke-static {v12, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "contractDeserializer"

    invoke-static {v13, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "additionalClassPartsProvider"

    invoke-static {v14, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "platformDependentDeclarationFilter"

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "extensionRegistryLite"

    move-object/from16 v15, p16

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kotlinTypeChecker"

    move-object/from16 v15, p17

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "samConversionResolver"

    move-object/from16 v15, p18

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeAttributeTranslators"

    move-object/from16 v15, p19

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "enumEntriesDeserializationSupport"

    move-object/from16 v15, p20

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v0, p0

    move-object/from16 v15, p16

    .line 2
    iput-object v1, v0, LE7/k;->a:LH7/n;

    .line 3
    iput-object v2, v0, LE7/k;->b:LR6/H;

    .line 4
    iput-object v3, v0, LE7/k;->c:LE7/l;

    .line 5
    iput-object v4, v0, LE7/k;->d:LE7/h;

    .line 6
    iput-object v5, v0, LE7/k;->e:LE7/c;

    .line 7
    iput-object v6, v0, LE7/k;->f:LR6/M;

    .line 8
    iput-object v7, v0, LE7/k;->g:LE7/w;

    .line 9
    iput-object v8, v0, LE7/k;->h:LE7/r;

    .line 10
    iput-object v9, v0, LE7/k;->i:LZ6/c;

    .line 11
    iput-object v10, v0, LE7/k;->j:LE7/s;

    .line 12
    iput-object v11, v0, LE7/k;->k:Ljava/lang/Iterable;

    .line 13
    iput-object v12, v0, LE7/k;->l:LR6/K;

    .line 14
    iput-object v13, v0, LE7/k;->m:LE7/j;

    .line 15
    iput-object v14, v0, LE7/k;->n:LT6/a;

    move-object/from16 v1, p15

    .line 16
    iput-object v1, v0, LE7/k;->o:LT6/c;

    .line 17
    iput-object v15, v0, LE7/k;->p:Ls7/g;

    move-object/from16 v1, p17

    move-object/from16 v2, p18

    .line 18
    iput-object v1, v0, LE7/k;->q:LJ7/l;

    .line 19
    iput-object v2, v0, LE7/k;->r:LA7/a;

    move-object/from16 v1, p19

    move-object/from16 v2, p20

    .line 20
    iput-object v1, v0, LE7/k;->s:Ljava/util/List;

    .line 21
    iput-object v2, v0, LE7/k;->t:LE7/q;

    .line 22
    new-instance v1, LE7/i;

    invoke-direct {v1, v0}, LE7/i;-><init>(LE7/k;)V

    iput-object v1, v0, LE7/k;->u:LE7/i;

    return-void
.end method

.method public synthetic constructor <init>(LH7/n;LR6/H;LE7/l;LE7/h;LE7/c;LR6/M;LE7/w;LE7/r;LZ6/c;LE7/s;Ljava/lang/Iterable;LR6/K;LE7/j;LT6/a;LT6/c;Ls7/g;LJ7/l;LA7/a;Ljava/util/List;LE7/q;ILkotlin/jvm/internal/h;)V
    .locals 23

    move/from16 v0, p21

    and-int/lit16 v1, v0, 0x2000

    if-eqz v1, :cond_0

    .line 23
    sget-object v1, LT6/a$a;->a:LT6/a$a;

    move-object/from16 v16, v1

    goto :goto_0

    :cond_0
    move-object/from16 v16, p14

    :goto_0
    and-int/lit16 v1, v0, 0x4000

    if-eqz v1, :cond_1

    .line 24
    sget-object v1, LT6/c$a;->a:LT6/c$a;

    move-object/from16 v17, v1

    goto :goto_1

    :cond_1
    move-object/from16 v17, p15

    :goto_1
    const/high16 v1, 0x10000

    and-int/2addr v1, v0

    if-eqz v1, :cond_2

    .line 25
    sget-object v1, LJ7/l;->b:LJ7/l$a;

    invoke-virtual {v1}, LJ7/l$a;->a()LJ7/m;

    move-result-object v1

    move-object/from16 v19, v1

    goto :goto_2

    :cond_2
    move-object/from16 v19, p17

    :goto_2
    const/high16 v1, 0x40000

    and-int/2addr v1, v0

    if-eqz v1, :cond_3

    .line 26
    sget-object v1, LI7/o;->a:LI7/o;

    invoke-static {v1}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    move-object/from16 v21, v1

    goto :goto_3

    :cond_3
    move-object/from16 v21, p19

    :goto_3
    const/high16 v1, 0x80000

    and-int/2addr v0, v1

    if-eqz v0, :cond_4

    .line 27
    sget-object v0, LE7/q$a;->a:LE7/q$a;

    move-object/from16 v22, v0

    goto :goto_4

    :cond_4
    move-object/from16 v22, p20

    :goto_4
    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move-object/from16 v9, p7

    move-object/from16 v10, p8

    move-object/from16 v11, p9

    move-object/from16 v12, p10

    move-object/from16 v13, p11

    move-object/from16 v14, p12

    move-object/from16 v15, p13

    move-object/from16 v18, p16

    move-object/from16 v20, p18

    .line 28
    invoke-direct/range {v2 .. v22}, LE7/k;-><init>(LH7/n;LR6/H;LE7/l;LE7/h;LE7/c;LR6/M;LE7/w;LE7/r;LZ6/c;LE7/s;Ljava/lang/Iterable;LR6/K;LE7/j;LT6/a;LT6/c;Ls7/g;LJ7/l;LA7/a;Ljava/util/List;LE7/q;)V

    return-void
.end method


# virtual methods
.method public final a(LR6/L;Ln7/c;Ln7/g;Ln7/h;Ln7/a;LG7/f;)LE7/m;
    .locals 11

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    move-object v4, p1

    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "nameResolver"

    .line 8
    .line 9
    move-object v3, p2

    .line 10
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "typeTable"

    .line 14
    .line 15
    move-object v5, p3

    .line 16
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "versionRequirementTable"

    .line 20
    .line 21
    move-object v6, p4

    .line 22
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "metadataVersion"

    .line 26
    .line 27
    move-object/from16 v7, p5

    .line 28
    .line 29
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, LE7/m;

    .line 33
    .line 34
    const/4 v9, 0x0

    .line 35
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v10

    .line 39
    move-object v1, v0

    .line 40
    move-object v2, p0

    .line 41
    move-object/from16 v8, p6

    .line 42
    .line 43
    invoke-direct/range {v1 .. v10}, LE7/m;-><init>(LE7/k;Ln7/c;LR6/m;Ln7/g;Ln7/h;Ln7/a;LG7/f;LE7/E;Ljava/util/List;)V

    .line 44
    .line 45
    .line 46
    return-object v0
.end method

.method public final b(Lq7/b;)LR6/e;
    .locals 3

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE7/k;->u:LE7/i;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-static {v0, p1, v1, v2, v1}, LE7/i;->e(LE7/i;Lq7/b;LE7/g;ILjava/lang/Object;)LR6/e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final c()LT6/a;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->n:LT6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()LE7/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LE7/c<",
            "LS6/c;",
            "Lw7/g<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE7/k;->e:LE7/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()LE7/h;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->d:LE7/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()LE7/i;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->u:LE7/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()LE7/l;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->c:LE7/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()LE7/j;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->m:LE7/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()LE7/q;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->t:LE7/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()LE7/r;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->h:LE7/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()Ls7/g;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->p:Ls7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "LT6/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE7/k;->k:Ljava/lang/Iterable;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()LE7/s;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->j:LE7/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()LJ7/l;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->q:LJ7/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o()LE7/w;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->g:LE7/w;

    .line 2
    .line 3
    return-object v0
.end method

.method public final p()LZ6/c;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->i:LZ6/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final q()LR6/H;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->b:LR6/H;

    .line 2
    .line 3
    return-object v0
.end method

.method public final r()LR6/K;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->l:LR6/K;

    .line 2
    .line 3
    return-object v0
.end method

.method public final s()LR6/M;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->f:LR6/M;

    .line 2
    .line 3
    return-object v0
.end method

.method public final t()LT6/c;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->o:LT6/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final u()LH7/n;
    .locals 1

    .line 1
    iget-object v0, p0, LE7/k;->a:LH7/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public final v()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LI7/c0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE7/k;->s:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method
