.class public final Lw8/k;
.super Ljava/lang/Object;
.source "context.kt"


# instance fields
.field public final a:Lz8/n;

.field public final b:LJ7/H;

.field public final c:Lw8/l;

.field public final d:Lw8/h;

.field public final e:Lw8/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw8/c<",
            "LK7/c;",
            "Lo8/g<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final f:LJ7/M;

.field public final g:Lw8/w;

.field public final h:Lw8/r;

.field public final i:LR7/c;

.field public final j:Lw8/s;

.field public final k:Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "LL7/b;",
            ">;"
        }
    .end annotation
.end field

.field public final l:LJ7/K;

.field public final m:Lw8/j;

.field public final n:LL7/a;

.field public final o:LL7/c;

.field public final p:Lk8/g;

.field public final q:LB8/l;

.field public final r:Ls8/a;

.field public final s:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LA8/c0;",
            ">;"
        }
    .end annotation
.end field

.field public final t:Lw8/q;

.field public final u:Lw8/i;


# direct methods
.method public constructor <init>(Lz8/n;LJ7/H;Lw8/l;Lw8/h;Lw8/c;LJ7/M;Lw8/w;Lw8/r;LR7/c;Lw8/s;Ljava/lang/Iterable;LJ7/K;Lw8/j;LL7/a;LL7/c;Lk8/g;LB8/l;Ls8/a;Ljava/util/List;Lw8/q;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz8/n;",
            "LJ7/H;",
            "Lw8/l;",
            "Lw8/h;",
            "Lw8/c<",
            "+",
            "LK7/c;",
            "+",
            "Lo8/g<",
            "*>;>;",
            "LJ7/M;",
            "Lw8/w;",
            "Lw8/r;",
            "LR7/c;",
            "Lw8/s;",
            "Ljava/lang/Iterable<",
            "+",
            "LL7/b;",
            ">;",
            "LJ7/K;",
            "Lw8/j;",
            "LL7/a;",
            "LL7/c;",
            "Lk8/g;",
            "LB8/l;",
            "Ls8/a;",
            "Ljava/util/List<",
            "+",
            "LA8/c0;",
            ">;",
            "Lw8/q;",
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

    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "moduleDescriptor"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configuration"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "classDataFinder"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotationAndConstantLoader"

    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "packageFragmentProvider"

    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "localClassifierTypeSettings"

    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorReporter"

    invoke-static {v8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lookupTracker"

    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flexibleTypeDeserializer"

    invoke-static {v10, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fictitiousClassDescriptorFactories"

    invoke-static {v11, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "notFoundClasses"

    invoke-static {v12, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "contractDeserializer"

    invoke-static {v13, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "additionalClassPartsProvider"

    invoke-static {v14, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "platformDependentDeclarationFilter"

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "extensionRegistryLite"

    move-object/from16 v15, p16

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kotlinTypeChecker"

    move-object/from16 v15, p17

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "samConversionResolver"

    move-object/from16 v15, p18

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeAttributeTranslators"

    move-object/from16 v15, p19

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "enumEntriesDeserializationSupport"

    move-object/from16 v15, p20

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v0, p0

    move-object/from16 v15, p16

    .line 2
    iput-object v1, v0, Lw8/k;->a:Lz8/n;

    .line 3
    iput-object v2, v0, Lw8/k;->b:LJ7/H;

    .line 4
    iput-object v3, v0, Lw8/k;->c:Lw8/l;

    .line 5
    iput-object v4, v0, Lw8/k;->d:Lw8/h;

    .line 6
    iput-object v5, v0, Lw8/k;->e:Lw8/c;

    .line 7
    iput-object v6, v0, Lw8/k;->f:LJ7/M;

    .line 8
    iput-object v7, v0, Lw8/k;->g:Lw8/w;

    .line 9
    iput-object v8, v0, Lw8/k;->h:Lw8/r;

    .line 10
    iput-object v9, v0, Lw8/k;->i:LR7/c;

    .line 11
    iput-object v10, v0, Lw8/k;->j:Lw8/s;

    .line 12
    iput-object v11, v0, Lw8/k;->k:Ljava/lang/Iterable;

    .line 13
    iput-object v12, v0, Lw8/k;->l:LJ7/K;

    .line 14
    iput-object v13, v0, Lw8/k;->m:Lw8/j;

    .line 15
    iput-object v14, v0, Lw8/k;->n:LL7/a;

    move-object/from16 v1, p15

    .line 16
    iput-object v1, v0, Lw8/k;->o:LL7/c;

    .line 17
    iput-object v15, v0, Lw8/k;->p:Lk8/g;

    move-object/from16 v1, p17

    move-object/from16 v2, p18

    .line 18
    iput-object v1, v0, Lw8/k;->q:LB8/l;

    .line 19
    iput-object v2, v0, Lw8/k;->r:Ls8/a;

    move-object/from16 v1, p19

    move-object/from16 v2, p20

    .line 20
    iput-object v1, v0, Lw8/k;->s:Ljava/util/List;

    .line 21
    iput-object v2, v0, Lw8/k;->t:Lw8/q;

    .line 22
    new-instance v1, Lw8/i;

    invoke-direct {v1, v0}, Lw8/i;-><init>(Lw8/k;)V

    iput-object v1, v0, Lw8/k;->u:Lw8/i;

    return-void
.end method

.method public synthetic constructor <init>(Lz8/n;LJ7/H;Lw8/l;Lw8/h;Lw8/c;LJ7/M;Lw8/w;Lw8/r;LR7/c;Lw8/s;Ljava/lang/Iterable;LJ7/K;Lw8/j;LL7/a;LL7/c;Lk8/g;LB8/l;Ls8/a;Ljava/util/List;Lw8/q;ILkotlin/jvm/internal/h;)V
    .locals 23

    move/from16 v0, p21

    and-int/lit16 v1, v0, 0x2000

    if-eqz v1, :cond_0

    .line 23
    sget-object v1, LL7/a$a;->a:LL7/a$a;

    move-object/from16 v16, v1

    goto :goto_0

    :cond_0
    move-object/from16 v16, p14

    :goto_0
    and-int/lit16 v1, v0, 0x4000

    if-eqz v1, :cond_1

    .line 24
    sget-object v1, LL7/c$a;->a:LL7/c$a;

    move-object/from16 v17, v1

    goto :goto_1

    :cond_1
    move-object/from16 v17, p15

    :goto_1
    const/high16 v1, 0x10000

    and-int/2addr v1, v0

    if-eqz v1, :cond_2

    .line 25
    sget-object v1, LB8/l;->b:LB8/l$a;

    invoke-virtual {v1}, LB8/l$a;->a()LB8/m;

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
    sget-object v1, LA8/o;->a:LA8/o;

    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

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
    sget-object v0, Lw8/q$a;->a:Lw8/q$a;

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
    invoke-direct/range {v2 .. v22}, Lw8/k;-><init>(Lz8/n;LJ7/H;Lw8/l;Lw8/h;Lw8/c;LJ7/M;Lw8/w;Lw8/r;LR7/c;Lw8/s;Ljava/lang/Iterable;LJ7/K;Lw8/j;LL7/a;LL7/c;Lk8/g;LB8/l;Ls8/a;Ljava/util/List;Lw8/q;)V

    return-void
.end method


# virtual methods
.method public final a(LJ7/L;Lf8/c;Lf8/g;Lf8/h;Lf8/a;Ly8/f;)Lw8/m;
    .locals 11

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    move-object v4, p1

    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "nameResolver"

    .line 8
    .line 9
    move-object v3, p2

    .line 10
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "typeTable"

    .line 14
    .line 15
    move-object v5, p3

    .line 16
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "versionRequirementTable"

    .line 20
    .line 21
    move-object v6, p4

    .line 22
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, "metadataVersion"

    .line 26
    .line 27
    move-object/from16 v7, p5

    .line 28
    .line 29
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Lw8/m;

    .line 33
    .line 34
    const/4 v9, 0x0

    .line 35
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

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
    invoke-direct/range {v1 .. v10}, Lw8/m;-><init>(Lw8/k;Lf8/c;LJ7/m;Lf8/g;Lf8/h;Lf8/a;Ly8/f;Lw8/E;Ljava/util/List;)V

    .line 44
    .line 45
    .line 46
    return-object v0
.end method

.method public final b(Li8/b;)LJ7/e;
    .locals 3

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lw8/k;->u:Lw8/i;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-static {v0, p1, v1, v2, v1}, Lw8/i;->e(Lw8/i;Li8/b;Lw8/g;ILjava/lang/Object;)LJ7/e;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final c()LL7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->n:LL7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Lw8/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lw8/c<",
            "LK7/c;",
            "Lo8/g<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw8/k;->e:Lw8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()Lw8/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->d:Lw8/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()Lw8/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->u:Lw8/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Lw8/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->c:Lw8/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()Lw8/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->m:Lw8/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()Lw8/q;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->t:Lw8/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()Lw8/r;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->h:Lw8/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()Lk8/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->p:Lk8/g;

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
            "LL7/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw8/k;->k:Ljava/lang/Iterable;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()Lw8/s;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->j:Lw8/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()LB8/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->q:LB8/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o()Lw8/w;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->g:Lw8/w;

    .line 2
    .line 3
    return-object v0
.end method

.method public final p()LR7/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->i:LR7/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final q()LJ7/H;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->b:LJ7/H;

    .line 2
    .line 3
    return-object v0
.end method

.method public final r()LJ7/K;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->l:LJ7/K;

    .line 2
    .line 3
    return-object v0
.end method

.method public final s()LJ7/M;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->f:LJ7/M;

    .line 2
    .line 3
    return-object v0
.end method

.method public final t()LL7/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->o:LL7/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final u()Lz8/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/k;->a:Lz8/n;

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
            "LA8/c0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw8/k;->s:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method
