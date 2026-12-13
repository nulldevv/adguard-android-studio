.class public final LV7/b;
.super Ljava/lang/Object;
.source "context.kt"


# instance fields
.field public final a:Lz8/n;

.field public final b:LS7/p;

.field public final c:Lb8/r;

.field public final d:Lb8/j;

.field public final e:LT7/j;

.field public final f:Lw8/r;

.field public final g:LT7/g;

.field public final h:LT7/f;

.field public final i:Ls8/a;

.field public final j:LY7/b;

.field public final k:LV7/i;

.field public final l:Lb8/z;

.field public final m:LJ7/e0;

.field public final n:LR7/c;

.field public final o:LJ7/H;

.field public final p:LG7/j;

.field public final q:LS7/d;

.field public final r:La8/l;

.field public final s:LS7/q;

.field public final t:LV7/c;

.field public final u:LB8/l;

.field public final v:LS7/x;

.field public final w:LS7/u;

.field public final x:Lr8/f;


# direct methods
.method public constructor <init>(Lz8/n;LS7/p;Lb8/r;Lb8/j;LT7/j;Lw8/r;LT7/g;LT7/f;Ls8/a;LY7/b;LV7/i;Lb8/z;LJ7/e0;LR7/c;LJ7/H;LG7/j;LS7/d;La8/l;LS7/q;LV7/c;LB8/l;LS7/x;LS7/u;Lr8/f;)V
    .locals 16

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

    const-string v0, "finder"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kotlinClassFinder"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deserializedDescriptorResolver"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signaturePropagator"

    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorReporter"

    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaResolverCache"

    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaPropertyInitializerEvaluator"

    invoke-static {v8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "samConversionResolver"

    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sourceElementFactory"

    invoke-static {v10, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "moduleClassResolver"

    invoke-static {v11, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "packagePartProvider"

    invoke-static {v12, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "supertypeLoopChecker"

    invoke-static {v13, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lookupTracker"

    invoke-static {v14, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "module"

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reflectionTypes"

    move-object/from16 v15, p16

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotationTypeQualifierResolver"

    move-object/from16 v15, p17

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signatureEnhancement"

    move-object/from16 v15, p18

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaClassesTracker"

    move-object/from16 v15, p19

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "settings"

    move-object/from16 v15, p20

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kotlinTypeChecker"

    move-object/from16 v15, p21

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaTypeEnhancementState"

    move-object/from16 v15, p22

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaModuleResolver"

    move-object/from16 v15, p23

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "syntheticPartsProvider"

    move-object/from16 v15, p24

    invoke-static {v15, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v0, p0

    move-object/from16 v15, p16

    .line 2
    iput-object v1, v0, LV7/b;->a:Lz8/n;

    .line 3
    iput-object v2, v0, LV7/b;->b:LS7/p;

    .line 4
    iput-object v3, v0, LV7/b;->c:Lb8/r;

    .line 5
    iput-object v4, v0, LV7/b;->d:Lb8/j;

    .line 6
    iput-object v5, v0, LV7/b;->e:LT7/j;

    .line 7
    iput-object v6, v0, LV7/b;->f:Lw8/r;

    .line 8
    iput-object v7, v0, LV7/b;->g:LT7/g;

    .line 9
    iput-object v8, v0, LV7/b;->h:LT7/f;

    .line 10
    iput-object v9, v0, LV7/b;->i:Ls8/a;

    .line 11
    iput-object v10, v0, LV7/b;->j:LY7/b;

    .line 12
    iput-object v11, v0, LV7/b;->k:LV7/i;

    .line 13
    iput-object v12, v0, LV7/b;->l:Lb8/z;

    .line 14
    iput-object v13, v0, LV7/b;->m:LJ7/e0;

    .line 15
    iput-object v14, v0, LV7/b;->n:LR7/c;

    move-object/from16 v1, p15

    .line 16
    iput-object v1, v0, LV7/b;->o:LJ7/H;

    .line 17
    iput-object v15, v0, LV7/b;->p:LG7/j;

    move-object/from16 v1, p17

    move-object/from16 v2, p18

    .line 18
    iput-object v1, v0, LV7/b;->q:LS7/d;

    .line 19
    iput-object v2, v0, LV7/b;->r:La8/l;

    move-object/from16 v1, p19

    move-object/from16 v2, p20

    .line 20
    iput-object v1, v0, LV7/b;->s:LS7/q;

    .line 21
    iput-object v2, v0, LV7/b;->t:LV7/c;

    move-object/from16 v1, p21

    move-object/from16 v2, p22

    .line 22
    iput-object v1, v0, LV7/b;->u:LB8/l;

    .line 23
    iput-object v2, v0, LV7/b;->v:LS7/x;

    move-object/from16 v1, p23

    move-object/from16 v2, p24

    .line 24
    iput-object v1, v0, LV7/b;->w:LS7/u;

    .line 25
    iput-object v2, v0, LV7/b;->x:Lr8/f;

    return-void
.end method

.method public synthetic constructor <init>(Lz8/n;LS7/p;Lb8/r;Lb8/j;LT7/j;Lw8/r;LT7/g;LT7/f;Ls8/a;LY7/b;LV7/i;Lb8/z;LJ7/e0;LR7/c;LJ7/H;LG7/j;LS7/d;La8/l;LS7/q;LV7/c;LB8/l;LS7/x;LS7/u;Lr8/f;ILkotlin/jvm/internal/h;)V
    .locals 26

    const/high16 v0, 0x800000

    and-int v0, p25, v0

    if-eqz v0, :cond_0

    .line 26
    sget-object v0, Lr8/f;->a:Lr8/f$a;

    invoke-virtual {v0}, Lr8/f$a;->a()Lr8/a;

    move-result-object v0

    move-object/from16 v25, v0

    goto :goto_0

    :cond_0
    move-object/from16 v25, p24

    :goto_0
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    move-object/from16 v15, p14

    move-object/from16 v16, p15

    move-object/from16 v17, p16

    move-object/from16 v18, p17

    move-object/from16 v19, p18

    move-object/from16 v20, p19

    move-object/from16 v21, p20

    move-object/from16 v22, p21

    move-object/from16 v23, p22

    move-object/from16 v24, p23

    .line 27
    invoke-direct/range {v1 .. v25}, LV7/b;-><init>(Lz8/n;LS7/p;Lb8/r;Lb8/j;LT7/j;Lw8/r;LT7/g;LT7/f;Ls8/a;LY7/b;LV7/i;Lb8/z;LJ7/e0;LR7/c;LJ7/H;LG7/j;LS7/d;La8/l;LS7/q;LV7/c;LB8/l;LS7/x;LS7/u;Lr8/f;)V

    return-void
.end method


# virtual methods
.method public final a()LS7/d;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->q:LS7/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lb8/j;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->d:Lb8/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Lw8/r;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->f:Lw8/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()LS7/p;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->b:LS7/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()LS7/q;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->s:LS7/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()LS7/u;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->w:LS7/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()LT7/f;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->h:LT7/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()LT7/g;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->g:LT7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()LS7/x;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->v:LS7/x;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()Lb8/r;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->c:Lb8/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()LB8/l;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->u:LB8/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()LR7/c;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->n:LR7/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()LJ7/H;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->o:LJ7/H;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()LV7/i;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->k:LV7/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o()Lb8/z;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->l:Lb8/z;

    .line 2
    .line 3
    return-object v0
.end method

.method public final p()LG7/j;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->p:LG7/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public final q()LV7/c;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->t:LV7/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final r()La8/l;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->r:La8/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final s()LT7/j;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->e:LT7/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public final t()LY7/b;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->j:LY7/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final u()Lz8/n;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->a:Lz8/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public final v()LJ7/e0;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->m:LJ7/e0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final w()Lr8/f;
    .locals 1

    .line 1
    iget-object v0, p0, LV7/b;->x:Lr8/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public final x(LT7/g;)LV7/b;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    const-string v1, "javaResolverCache"

    .line 6
    .line 7
    move-object/from16 v2, p1

    .line 8
    .line 9
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v28, LV7/b;

    .line 13
    .line 14
    move-object/from16 v1, v28

    .line 15
    .line 16
    iget-object v2, v0, LV7/b;->a:Lz8/n;

    .line 17
    .line 18
    iget-object v3, v0, LV7/b;->b:LS7/p;

    .line 19
    .line 20
    iget-object v4, v0, LV7/b;->c:Lb8/r;

    .line 21
    .line 22
    iget-object v5, v0, LV7/b;->d:Lb8/j;

    .line 23
    .line 24
    iget-object v6, v0, LV7/b;->e:LT7/j;

    .line 25
    .line 26
    iget-object v7, v0, LV7/b;->f:Lw8/r;

    .line 27
    .line 28
    iget-object v9, v0, LV7/b;->h:LT7/f;

    .line 29
    .line 30
    iget-object v10, v0, LV7/b;->i:Ls8/a;

    .line 31
    .line 32
    iget-object v11, v0, LV7/b;->j:LY7/b;

    .line 33
    .line 34
    iget-object v12, v0, LV7/b;->k:LV7/i;

    .line 35
    .line 36
    iget-object v13, v0, LV7/b;->l:Lb8/z;

    .line 37
    .line 38
    iget-object v14, v0, LV7/b;->m:LJ7/e0;

    .line 39
    .line 40
    iget-object v15, v0, LV7/b;->n:LR7/c;

    .line 41
    .line 42
    move-object/from16 p1, v1

    .line 43
    .line 44
    iget-object v1, v0, LV7/b;->o:LJ7/H;

    .line 45
    .line 46
    move-object/from16 v16, v1

    .line 47
    .line 48
    iget-object v1, v0, LV7/b;->p:LG7/j;

    .line 49
    .line 50
    move-object/from16 v17, v1

    .line 51
    .line 52
    iget-object v1, v0, LV7/b;->q:LS7/d;

    .line 53
    .line 54
    move-object/from16 v18, v1

    .line 55
    .line 56
    iget-object v1, v0, LV7/b;->r:La8/l;

    .line 57
    .line 58
    move-object/from16 v19, v1

    .line 59
    .line 60
    iget-object v1, v0, LV7/b;->s:LS7/q;

    .line 61
    .line 62
    move-object/from16 v20, v1

    .line 63
    .line 64
    iget-object v1, v0, LV7/b;->t:LV7/c;

    .line 65
    .line 66
    move-object/from16 v21, v1

    .line 67
    .line 68
    iget-object v1, v0, LV7/b;->u:LB8/l;

    .line 69
    .line 70
    move-object/from16 v22, v1

    .line 71
    .line 72
    iget-object v1, v0, LV7/b;->v:LS7/x;

    .line 73
    .line 74
    move-object/from16 v23, v1

    .line 75
    .line 76
    iget-object v1, v0, LV7/b;->w:LS7/u;

    .line 77
    .line 78
    move-object/from16 v24, v1

    .line 79
    .line 80
    const/high16 v26, 0x800000

    .line 81
    .line 82
    const/16 v27, 0x0

    .line 83
    .line 84
    const/16 v25, 0x0

    .line 85
    .line 86
    move-object/from16 v1, p1

    .line 87
    .line 88
    invoke-direct/range {v1 .. v27}, LV7/b;-><init>(Lz8/n;LS7/p;Lb8/r;Lb8/j;LT7/j;Lw8/r;LT7/g;LT7/f;Ls8/a;LY7/b;LV7/i;Lb8/z;LJ7/e0;LR7/c;LJ7/H;LG7/j;LS7/d;La8/l;LS7/q;LV7/c;LB8/l;LS7/x;LS7/u;Lr8/f;ILkotlin/jvm/internal/h;)V

    .line 89
    .line 90
    .line 91
    return-object v28
.end method
