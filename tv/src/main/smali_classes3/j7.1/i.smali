.class public final Lj7/i;
.super Ljava/lang/Object;
.source "DeserializationComponentsForJava.kt"


# direct methods
.method public static final a(LR6/H;LH7/n;LR6/K;Ld7/f;Lj7/r;Lj7/j;LE7/r;Lp7/e;)Lj7/h;
    .locals 15

    .line 1
    move-object v2, p0

    .line 2
    move-object/from16 v1, p1

    .line 3
    .line 4
    move-object/from16 v7, p2

    .line 5
    .line 6
    move-object/from16 v0, p4

    .line 7
    .line 8
    move-object/from16 v3, p5

    .line 9
    .line 10
    move-object/from16 v4, p7

    .line 11
    .line 12
    const-string v5, "module"

    .line 13
    .line 14
    invoke-static {p0, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v5, "storageManager"

    .line 18
    .line 19
    invoke-static {v1, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v5, "notFoundClasses"

    .line 23
    .line 24
    invoke-static {v7, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v5, "lazyJavaPackageFragmentProvider"

    .line 28
    .line 29
    move-object/from16 v6, p3

    .line 30
    .line 31
    invoke-static {v6, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v5, "reflectKotlinClassFinder"

    .line 35
    .line 36
    invoke-static {v0, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v5, "deserializedDescriptorResolver"

    .line 40
    .line 41
    invoke-static {v3, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v5, "errorReporter"

    .line 45
    .line 46
    move-object/from16 v8, p6

    .line 47
    .line 48
    invoke-static {v8, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string v5, "jvmMetadataVersion"

    .line 52
    .line 53
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    new-instance v5, Lj7/k;

    .line 57
    .line 58
    invoke-direct {v5, v0, v3}, Lj7/k;-><init>(Lj7/r;Lj7/j;)V

    .line 59
    .line 60
    .line 61
    invoke-static {p0, v7, v1, v0, v4}, Lj7/f;->a(LR6/H;LR6/K;LH7/n;Lj7/r;Lp7/e;)Lj7/e;

    .line 62
    .line 63
    .line 64
    move-result-object v9

    .line 65
    new-instance v13, Lj7/h;

    .line 66
    .line 67
    sget-object v3, LE7/l$a;->a:LE7/l$a;

    .line 68
    .line 69
    sget-object v10, LZ6/c$a;->a:LZ6/c$a;

    .line 70
    .line 71
    sget-object v0, LE7/j;->a:LE7/j$a;

    .line 72
    .line 73
    invoke-virtual {v0}, LE7/j$a;->a()LE7/j;

    .line 74
    .line 75
    .line 76
    move-result-object v11

    .line 77
    sget-object v0, LJ7/l;->b:LJ7/l$a;

    .line 78
    .line 79
    invoke-virtual {v0}, LJ7/l$a;->a()LJ7/m;

    .line 80
    .line 81
    .line 82
    move-result-object v12

    .line 83
    new-instance v14, LL7/a;

    .line 84
    .line 85
    sget-object v0, LI7/o;->a:LI7/o;

    .line 86
    .line 87
    invoke-static {v0}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-direct {v14, v0}, LL7/a;-><init>(Ljava/util/List;)V

    .line 92
    .line 93
    .line 94
    move-object v0, v13

    .line 95
    move-object v4, v5

    .line 96
    move-object v5, v9

    .line 97
    move-object v9, v10

    .line 98
    move-object v10, v11

    .line 99
    move-object v11, v12

    .line 100
    move-object v12, v14

    .line 101
    invoke-direct/range {v0 .. v12}, Lj7/h;-><init>(LH7/n;LR6/H;LE7/l;Lj7/k;Lj7/e;Ld7/f;LR6/K;LE7/r;LZ6/c;LE7/j;LJ7/l;LL7/a;)V

    .line 102
    .line 103
    .line 104
    return-object v13
.end method

.method public static final b(La7/p;LR6/H;LH7/n;LR6/K;Lj7/r;Lj7/j;LE7/r;Lg7/b;Ld7/i;Lj7/z;)Ld7/f;
    .locals 31

    move-object/from16 v14, p1

    move-object/from16 v13, p2

    move-object/from16 v9, p3

    move-object/from16 v2, p0

    move-object/from16 v15, p1

    move-object/from16 v1, p2

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v6, p6

    move-object/from16 v10, p7

    move-object/from16 v11, p8

    move-object/from16 v12, p9

    const-string v0, "javaClassFinder"

    move-object/from16 v5, p0

    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "module"

    invoke-static {v14, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "storageManager"

    invoke-static {v13, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "notFoundClasses"

    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reflectKotlinClassFinder"

    move-object/from16 v5, p4

    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deserializedDescriptorResolver"

    move-object/from16 v5, p5

    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorReporter"

    move-object/from16 v5, p6

    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaSourceElementFactory"

    move-object/from16 v5, p7

    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "singleModuleClassResolver"

    move-object/from16 v5, p8

    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "packagePartProvider"

    move-object/from16 v5, p9

    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v8, Ld7/b;

    move-object v0, v8

    .line 2
    sget-object v7, Lb7/j;->a:Lb7/j;

    move-object v5, v7

    move-object/from16 p0, v8

    const-string v8, "DO_NOTHING"

    invoke-static {v7, v8}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v8, Lb7/g;->a:Lb7/g;

    move-object v7, v8

    const-string v9, "EMPTY"

    invoke-static {v8, v9}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v8, Lb7/f$a;->a:Lb7/f$a;

    move-object/from16 v9, p0

    new-instance v14, LA7/b;

    move-object/from16 p0, v0

    move-object/from16 v27, v9

    move-object/from16 v0, p3

    move-object v9, v14

    move-object/from16 v28, v1

    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    move-result-object v1

    invoke-direct {v14, v13, v1}, LA7/b;-><init>(LH7/n;Ljava/lang/Iterable;)V

    .line 4
    sget-object v13, LR6/e0$a;->a:LR6/e0$a;

    sget-object v14, LZ6/c$a;->a:LZ6/c$a;

    move-object/from16 v1, p1

    move-object/from16 v29, v2

    .line 5
    new-instance v2, LO6/j;

    move-object/from16 v16, v2

    invoke-direct {v2, v1, v0}, LO6/j;-><init>(LR6/H;LR6/K;)V

    new-instance v0, La7/d;

    move-object/from16 v17, v0

    sget-object v1, La7/x;->d:La7/x$b;

    invoke-virtual {v1}, La7/x$b;->a()La7/x;

    move-result-object v2

    invoke-direct {v0, v2}, La7/d;-><init>(La7/x;)V

    .line 6
    new-instance v0, Li7/l;

    move-object/from16 v18, v0

    new-instance v2, Li7/d;

    move-object/from16 v30, v3

    sget-object v3, Ld7/c$a;->a:Ld7/c$a;

    move-object/from16 v20, v3

    invoke-direct {v2, v3}, Li7/d;-><init>(Ld7/c;)V

    invoke-direct {v0, v2}, Li7/l;-><init>(Li7/d;)V

    .line 7
    sget-object v19, La7/q$a;->a:La7/q$a;

    sget-object v0, LJ7/l;->b:LJ7/l$a;

    invoke-virtual {v0}, LJ7/l$a;->a()LJ7/m;

    move-result-object v21

    invoke-virtual {v1}, La7/x$b;->a()La7/x;

    move-result-object v22

    .line 8
    new-instance v0, Lj7/i$a;

    move-object/from16 v23, v0

    invoke-direct {v0}, Lj7/i$a;-><init>()V

    const/high16 v25, 0x800000

    const/16 v26, 0x0

    const/16 v24, 0x0

    move-object/from16 v0, p0

    move-object/from16 v1, v28

    move-object/from16 v2, v29

    move-object/from16 v3, v30

    .line 9
    invoke-direct/range {v0 .. v26}, Ld7/b;-><init>(LH7/n;La7/p;Lj7/r;Lj7/j;Lb7/j;LE7/r;Lb7/g;Lb7/f;LA7/a;Lg7/b;Ld7/i;Lj7/z;LR6/e0;LZ6/c;LR6/H;LO6/j;La7/d;Li7/l;La7/q;Ld7/c;LJ7/l;La7/x;La7/u;Lz7/f;ILkotlin/jvm/internal/h;)V

    .line 10
    new-instance v0, Ld7/f;

    move-object/from16 v1, v27

    invoke-direct {v0, v1}, Ld7/f;-><init>(Ld7/b;)V

    return-object v0
.end method

.method public static synthetic c(La7/p;LR6/H;LH7/n;LR6/K;Lj7/r;Lj7/j;LE7/r;Lg7/b;Ld7/i;Lj7/z;ILjava/lang/Object;)Ld7/f;
    .locals 11

    .line 1
    move/from16 v0, p10

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x200

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lj7/z$a;->a:Lj7/z$a;

    .line 8
    .line 9
    move-object v10, v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object/from16 v10, p9

    .line 12
    .line 13
    :goto_0
    move-object v1, p0

    .line 14
    move-object v2, p1

    .line 15
    move-object v3, p2

    .line 16
    move-object v4, p3

    .line 17
    move-object v5, p4

    .line 18
    move-object/from16 v6, p5

    .line 19
    .line 20
    move-object/from16 v7, p6

    .line 21
    .line 22
    move-object/from16 v8, p7

    .line 23
    .line 24
    move-object/from16 v9, p8

    .line 25
    .line 26
    invoke-static/range {v1 .. v10}, Lj7/i;->b(La7/p;LR6/H;LH7/n;LR6/K;Lj7/r;Lj7/j;LE7/r;Lg7/b;Ld7/i;Lj7/z;)Ld7/f;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method
