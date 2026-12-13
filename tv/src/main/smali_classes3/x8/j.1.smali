.class public Lx8/j;
.super Ljava/lang/Object;
.source "Cache.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx8/j$a;,
        Lx8/j$d;,
        Lx8/j$b;,
        Lx8/j$c;
    }
.end annotation


# instance fields
.field public a:Lx8/j$a;

.field public b:I

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    .line 6
    invoke-direct {p0, v0}, Lx8/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lx8/j;->b:I

    .line 3
    iput v0, p0, Lx8/j;->c:I

    .line 4
    iput p1, p0, Lx8/j;->d:I

    .line 5
    new-instance p1, Lx8/j$a;

    const v0, 0xc350

    invoke-direct {p1, v0}, Lx8/j$a;-><init>(I)V

    iput-object p1, p0, Lx8/j;->a:Lx8/j$a;

    return-void
.end method

.method public static synthetic a(JJ)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lx8/j;->k(JJ)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static k(JJ)I
    .locals 4

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-ltz v2, :cond_0

    .line 6
    .line 7
    cmp-long v2, p2, p0

    .line 8
    .line 9
    if-gez v2, :cond_0

    .line 10
    .line 11
    move-wide p0, p2

    .line 12
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide p2

    .line 16
    const-wide/16 v2, 0x3e8

    .line 17
    .line 18
    div-long/2addr p2, v2

    .line 19
    add-long/2addr p2, p0

    .line 20
    cmp-long p0, p2, v0

    .line 21
    .line 22
    if-ltz p0, :cond_2

    .line 23
    .line 24
    const-wide/32 p0, 0x7fffffff

    .line 25
    .line 26
    .line 27
    cmp-long p0, p2, p0

    .line 28
    .line 29
    if-lez p0, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    long-to-int p0, p2

    .line 33
    return p0

    .line 34
    :cond_2
    :goto_0
    const p0, 0x7fffffff

    .line 35
    .line 36
    .line 37
    return p0
.end method

.method public static n(Lx8/s0;Ljava/util/Set;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lx8/s0;->d()Lx8/v0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lx8/v0;->k()Lx8/j0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0}, Lx8/s0;->j()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lx8/v0;

    .line 27
    .line 28
    invoke-virtual {v0}, Lx8/v0;->k()Lx8/j0;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-interface {p1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    return-void
.end method


# virtual methods
.method public final declared-synchronized b(Lx8/j0;Lx8/j$c;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lx8/j;->a:Lx8/j$a;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Ljava/util/AbstractMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lx8/j;->a:Lx8/j$a;

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    :try_start_1
    invoke-interface {p2}, Lx8/j$c;->getType()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    instance-of v2, v0, Ljava/util/List;

    .line 24
    .line 25
    if-eqz v2, :cond_3

    .line 26
    .line 27
    check-cast v0, Ljava/util/List;

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-ge p1, v2, :cond_2

    .line 35
    .line 36
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Lx8/j$c;

    .line 41
    .line 42
    invoke-interface {v2}, Lx8/j$c;->getType()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-ne v2, v1, :cond_1

    .line 47
    .line 48
    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return-void

    .line 53
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    :try_start_2
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    check-cast v0, Lx8/j$c;

    .line 61
    .line 62
    invoke-interface {v0}, Lx8/j$c;->getType()I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-ne v2, v1, :cond_4

    .line 67
    .line 68
    iget-object v0, p0, Lx8/j;->a:Lx8/j$a;

    .line 69
    .line 70
    invoke-virtual {v0, p1, p2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_4
    new-instance v1, Ljava/util/LinkedList;

    .line 75
    .line 76
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, v0}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, p2}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    iget-object p2, p0, Lx8/j;->a:Lx8/j$a;

    .line 86
    .line 87
    invoke-virtual {p2, p1, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 88
    .line 89
    .line 90
    :goto_1
    monitor-exit p0

    .line 91
    return-void

    .line 92
    :goto_2
    monitor-exit p0

    .line 93
    throw p1
.end method

.method public c(Lx8/X;)Lx8/K0;
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    invoke-virtual/range {p1 .. p1}, Lx8/X;->b()Lx8/E;

    move-result-object v2

    const/4 v3, 0x5

    invoke-virtual {v2, v3}, Lx8/E;->c(I)Z

    move-result v2

    .line 2
    invoke-virtual/range {p1 .. p1}, Lx8/X;->d()Lx8/v0;

    move-result-object v4

    .line 3
    invoke-virtual/range {p1 .. p1}, Lx8/X;->b()Lx8/E;

    move-result-object v5

    invoke-virtual {v5}, Lx8/E;->g()I

    move-result v5

    .line 4
    const-string v6, "verbosecache"

    invoke-static {v6}, Lx8/n0;->a(Ljava/lang/String;)Z

    move-result v6

    const/4 v7, 0x3

    const/4 v8, 0x0

    if-eqz v5, :cond_0

    if-ne v5, v7, :cond_1

    :cond_0
    if-nez v4, :cond_2

    :cond_1
    return-object v8

    .line 5
    :cond_2
    invoke-virtual {v4}, Lx8/v0;->o()Lx8/j0;

    move-result-object v9

    .line 6
    invoke-virtual {v4}, Lx8/v0;->s()I

    move-result v10

    .line 7
    invoke-virtual {v4}, Lx8/v0;->l()I

    move-result v4

    .line 8
    new-instance v11, Ljava/util/HashSet;

    invoke-direct {v11}, Ljava/util/HashSet;-><init>()V

    const/4 v12, 0x1

    .line 9
    invoke-virtual {v1, v12}, Lx8/X;->g(I)[Lx8/s0;

    move-result-object v13

    move-object/from16 v16, v8

    move-object v8, v9

    const/4 v15, 0x0

    const/16 v17, 0x0

    .line 10
    :goto_0
    array-length v14, v13

    if-ge v15, v14, :cond_c

    .line 11
    aget-object v14, v13, v15

    invoke-virtual {v14}, Lx8/s0;->e()I

    move-result v14

    if-eq v14, v4, :cond_3

    move v12, v3

    goto/16 :goto_5

    .line 12
    :cond_3
    aget-object v14, v13, v15

    invoke-virtual {v14}, Lx8/s0;->getType()I

    move-result v14

    .line 13
    aget-object v18, v13, v15

    invoke-virtual/range {v18 .. v18}, Lx8/s0;->f()Lx8/j0;

    move-result-object v3

    .line 14
    invoke-virtual {v0, v12, v2}, Lx8/j;->j(IZ)I

    move-result v7

    if-eq v14, v10, :cond_5

    const/16 v12, 0xff

    if-ne v10, v12, :cond_4

    goto :goto_1

    :cond_4
    const/4 v12, 0x5

    goto :goto_3

    .line 15
    :cond_5
    :goto_1
    invoke-virtual {v3, v8}, Lx8/j0;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_4

    .line 16
    aget-object v3, v13, v15

    invoke-virtual {v0, v3, v7}, Lx8/j;->e(Lx8/s0;I)V

    if-ne v8, v9, :cond_7

    if-nez v16, :cond_6

    .line 17
    new-instance v3, Lx8/K0;

    const/4 v7, 0x6

    invoke-direct {v3, v7}, Lx8/K0;-><init>(I)V

    goto :goto_2

    :cond_6
    move-object/from16 v3, v16

    .line 18
    :goto_2
    aget-object v7, v13, v15

    invoke-virtual {v3, v7}, Lx8/K0;->a(Lx8/s0;)V

    move-object/from16 v16, v3

    .line 19
    :cond_7
    aget-object v3, v13, v15

    invoke-static {v3, v11}, Lx8/j;->n(Lx8/s0;Ljava/util/Set;)V

    const/4 v12, 0x5

    const/16 v17, 0x1

    goto :goto_5

    :goto_3
    if-ne v14, v12, :cond_a

    .line 20
    invoke-virtual {v3, v8}, Lx8/j0;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_a

    .line 21
    aget-object v3, v13, v15

    invoke-virtual {v0, v3, v7}, Lx8/j;->e(Lx8/s0;I)V

    if-ne v8, v9, :cond_8

    .line 22
    new-instance v3, Lx8/K0;

    const/4 v7, 0x4

    aget-object v8, v13, v15

    invoke-direct {v3, v7, v8}, Lx8/K0;-><init>(ILx8/s0;)V

    move-object/from16 v16, v3

    .line 23
    :cond_8
    aget-object v3, v13, v15

    invoke-virtual {v3}, Lx8/s0;->d()Lx8/v0;

    move-result-object v3

    check-cast v3, Lx8/i;

    .line 24
    invoke-virtual {v3}, Lx8/i;->J()Lx8/j0;

    move-result-object v8

    :cond_9
    const/4 v12, 0x5

    goto :goto_5

    :cond_a
    const/16 v12, 0x27

    if-ne v14, v12, :cond_9

    .line 25
    invoke-virtual {v8, v3}, Lx8/j0;->x(Lx8/j0;)Z

    move-result v3

    if-eqz v3, :cond_9

    .line 26
    aget-object v3, v13, v15

    invoke-virtual {v0, v3, v7}, Lx8/j;->e(Lx8/s0;I)V

    if-ne v8, v9, :cond_b

    .line 27
    new-instance v3, Lx8/K0;

    aget-object v7, v13, v15

    const/4 v12, 0x5

    invoke-direct {v3, v12, v7}, Lx8/K0;-><init>(ILx8/s0;)V

    move-object/from16 v16, v3

    goto :goto_4

    :cond_b
    const/4 v12, 0x5

    .line 28
    :goto_4
    aget-object v3, v13, v15

    invoke-virtual {v3}, Lx8/s0;->d()Lx8/v0;

    move-result-object v3

    check-cast v3, Lx8/r;

    .line 29
    :try_start_0
    invoke-virtual {v8, v3}, Lx8/j0;->m(Lx8/r;)Lx8/j0;

    move-result-object v8
    :try_end_0
    .catch Lx8/k0; {:try_start_0 .. :try_end_0} :catch_0

    :goto_5
    add-int/lit8 v15, v15, 0x1

    move v3, v12

    const/4 v7, 0x3

    const/4 v12, 0x1

    goto/16 :goto_0

    :catch_0
    :cond_c
    const/4 v3, 0x2

    .line 30
    invoke-virtual {v1, v3}, Lx8/X;->g(I)[Lx8/s0;

    move-result-object v4

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x0

    .line 31
    :goto_6
    array-length v13, v4

    if-ge v7, v13, :cond_f

    .line 32
    aget-object v13, v4, v7

    invoke-virtual {v13}, Lx8/s0;->getType()I

    move-result v13

    const/4 v14, 0x6

    if-ne v13, v14, :cond_d

    aget-object v13, v4, v7

    invoke-virtual {v13}, Lx8/s0;->f()Lx8/j0;

    move-result-object v13

    invoke-virtual {v8, v13}, Lx8/j0;->x(Lx8/j0;)Z

    move-result v13

    if-eqz v13, :cond_d

    .line 33
    aget-object v12, v4, v7

    goto :goto_7

    .line 34
    :cond_d
    aget-object v13, v4, v7

    invoke-virtual {v13}, Lx8/s0;->getType()I

    move-result v13

    if-ne v13, v3, :cond_e

    aget-object v13, v4, v7

    invoke-virtual {v13}, Lx8/s0;->f()Lx8/j0;

    move-result-object v13

    invoke-virtual {v8, v13}, Lx8/j0;->x(Lx8/j0;)Z

    move-result v13

    if-eqz v13, :cond_e

    .line 35
    aget-object v9, v4, v7

    :cond_e
    :goto_7
    add-int/lit8 v7, v7, 0x1

    goto :goto_6

    :cond_f
    if-nez v17, :cond_16

    const/4 v4, 0x3

    if-ne v5, v4, :cond_10

    const/4 v10, 0x0

    :cond_10
    if-eq v5, v4, :cond_12

    if-nez v12, :cond_12

    if-nez v9, :cond_11

    goto :goto_8

    .line 36
    :cond_11
    invoke-virtual {v0, v3, v2}, Lx8/j;->j(IZ)I

    move-result v3

    .line 37
    invoke-virtual {v0, v9, v3}, Lx8/j;->e(Lx8/s0;I)V

    .line 38
    invoke-static {v9, v11}, Lx8/j;->n(Lx8/s0;Ljava/util/Set;)V

    if-nez v16, :cond_15

    .line 39
    new-instance v3, Lx8/K0;

    invoke-direct {v3, v4, v9}, Lx8/K0;-><init>(ILx8/s0;)V

    move-object/from16 v16, v3

    goto :goto_a

    .line 40
    :cond_12
    :goto_8
    invoke-virtual {v0, v3, v2}, Lx8/j;->j(IZ)I

    move-result v4

    if-eqz v12, :cond_13

    .line 41
    invoke-virtual {v12}, Lx8/s0;->d()Lx8/v0;

    move-result-object v7

    check-cast v7, Lx8/E0;

    goto :goto_9

    :cond_13
    const/4 v7, 0x0

    .line 42
    :goto_9
    invoke-virtual {v0, v8, v10, v7, v4}, Lx8/j;->d(Lx8/j0;ILx8/E0;I)V

    if-nez v16, :cond_15

    const/4 v4, 0x3

    if-ne v5, v4, :cond_14

    const/4 v3, 0x1

    .line 43
    :cond_14
    invoke-static {v3}, Lx8/K0;->k(I)Lx8/K0;

    move-result-object v16

    :cond_15
    :goto_a
    move-object/from16 v3, v16

    const/4 v4, 0x3

    goto :goto_b

    :cond_16
    if-nez v5, :cond_15

    if-eqz v9, :cond_15

    .line 44
    invoke-virtual {v0, v3, v2}, Lx8/j;->j(IZ)I

    move-result v3

    .line 45
    invoke-virtual {v0, v9, v3}, Lx8/j;->e(Lx8/s0;I)V

    .line 46
    invoke-static {v9, v11}, Lx8/j;->n(Lx8/s0;Ljava/util/Set;)V

    goto :goto_a

    .line 47
    :goto_b
    invoke-virtual {v1, v4}, Lx8/X;->g(I)[Lx8/s0;

    move-result-object v1

    const/4 v14, 0x0

    .line 48
    :goto_c
    array-length v4, v1

    if-ge v14, v4, :cond_19

    .line 49
    aget-object v4, v1, v14

    invoke-virtual {v4}, Lx8/s0;->getType()I

    move-result v4

    const/4 v5, 0x1

    if-eq v4, v5, :cond_17

    const/16 v7, 0x1c

    if-eq v4, v7, :cond_17

    const/16 v7, 0x26

    if-eq v4, v7, :cond_17

    :goto_d
    const/4 v4, 0x3

    goto :goto_e

    .line 50
    :cond_17
    aget-object v4, v1, v14

    invoke-virtual {v4}, Lx8/s0;->f()Lx8/j0;

    move-result-object v4

    .line 51
    invoke-virtual {v11, v4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_18

    goto :goto_d

    :cond_18
    const/4 v4, 0x3

    .line 52
    invoke-virtual {v0, v4, v2}, Lx8/j;->j(IZ)I

    move-result v7

    .line 53
    aget-object v8, v1, v14

    invoke-virtual {v0, v8, v7}, Lx8/j;->e(Lx8/s0;I)V

    :goto_e
    add-int/lit8 v14, v14, 0x1

    goto :goto_c

    :cond_19
    if-eqz v6, :cond_1a

    .line 54
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2}, Ljava/lang/StringBuffer;-><init>()V

    const-string v4, "addMessage: "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_1a
    return-object v3
.end method

.method public declared-synchronized d(Lx8/j0;ILx8/E0;I)V
    .locals 12

    .line 1
    move-object v1, p0

    .line 2
    move-object v0, p1

    .line 3
    move/from16 v6, p4

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    const-wide/16 v2, 0x0

    .line 7
    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    :try_start_0
    invoke-virtual {p3}, Lx8/v0;->r()J

    .line 11
    .line 12
    .line 13
    move-result-wide v4

    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    goto :goto_2

    .line 17
    :cond_0
    move-wide v4, v2

    .line 18
    :goto_0
    const/4 v7, 0x0

    .line 19
    move v8, p2

    .line 20
    invoke-virtual {p0, p1, p2, v7}, Lx8/j;->i(Lx8/j0;II)Lx8/j$c;

    .line 21
    .line 22
    .line 23
    move-result-object v7

    .line 24
    cmp-long v2, v4, v2

    .line 25
    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    if-eqz v7, :cond_3

    .line 29
    .line 30
    invoke-interface {v7, v6}, Lx8/j$c;->a(I)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-gtz v2, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0, p1, p2}, Lx8/j;->p(Lx8/j0;I)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    if-eqz v7, :cond_2

    .line 41
    .line 42
    invoke-interface {v7, v6}, Lx8/j$c;->a(I)I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-gtz v2, :cond_2

    .line 47
    .line 48
    const/4 v7, 0x0

    .line 49
    :cond_2
    if-nez v7, :cond_3

    .line 50
    .line 51
    new-instance v9, Lx8/j$d;

    .line 52
    .line 53
    iget v2, v1, Lx8/j;->b:I

    .line 54
    .line 55
    int-to-long v10, v2

    .line 56
    move-object v2, v9

    .line 57
    move-object v3, p1

    .line 58
    move v4, p2

    .line 59
    move-object v5, p3

    .line 60
    move/from16 v6, p4

    .line 61
    .line 62
    move-wide v7, v10

    .line 63
    invoke-direct/range {v2 .. v8}, Lx8/j$d;-><init>(Lx8/j0;ILx8/E0;IJ)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, p1, v9}, Lx8/j;->b(Lx8/j0;Lx8/j$c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    .line 68
    .line 69
    :cond_3
    :goto_1
    monitor-exit p0

    .line 70
    return-void

    .line 71
    :goto_2
    monitor-exit p0

    .line 72
    throw v0
.end method

.method public declared-synchronized e(Lx8/s0;I)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Lx8/s0;->g()J

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    invoke-virtual {p1}, Lx8/s0;->f()Lx8/j0;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {p1}, Lx8/s0;->getType()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-virtual {p0, v2, v3, v4}, Lx8/j;->i(Lx8/j0;II)Lx8/j$c;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const-wide/16 v5, 0x0

    .line 20
    .line 21
    cmp-long v0, v0, v5

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    if-eqz v4, :cond_3

    .line 26
    .line 27
    invoke-interface {v4, p2}, Lx8/j$c;->a(I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-gtz p1, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0, v2, v3}, Lx8/j;->p(Lx8/j0;I)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_2

    .line 39
    :cond_0
    if-eqz v4, :cond_1

    .line 40
    .line 41
    invoke-interface {v4, p2}, Lx8/j$c;->a(I)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-gtz v0, :cond_1

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    :cond_1
    if-nez v4, :cond_3

    .line 49
    .line 50
    instance-of v0, p1, Lx8/j$b;

    .line 51
    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    check-cast p1, Lx8/j$b;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    new-instance v0, Lx8/j$b;

    .line 58
    .line 59
    iget v1, p0, Lx8/j;->c:I

    .line 60
    .line 61
    int-to-long v3, v1

    .line 62
    invoke-direct {v0, p1, p2, v3, v4}, Lx8/j$b;-><init>(Lx8/s0;IJ)V

    .line 63
    .line 64
    .line 65
    move-object p1, v0

    .line 66
    :goto_0
    invoke-virtual {p0, v2, p1}, Lx8/j;->b(Lx8/j0;Lx8/j$c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    .line 68
    .line 69
    :cond_3
    :goto_1
    monitor-exit p0

    .line 70
    return-void

    .line 71
    :goto_2
    monitor-exit p0

    .line 72
    throw p1
.end method

.method public final declared-synchronized f(Ljava/lang/Object;)[Lx8/j$c;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    instance-of v0, p1, Ljava/util/List;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    new-array v0, v0, [Lx8/j$c;

    .line 13
    .line 14
    invoke-interface {p1, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, [Lx8/j$c;

    .line 19
    .line 20
    check-cast p1, [Lx8/j$c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    monitor-exit p0

    .line 23
    return-object p1

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    :try_start_1
    check-cast p1, Lx8/j$c;

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    new-array v0, v0, [Lx8/j$c;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    aput-object p1, v0, v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return-object v0

    .line 36
    :goto_0
    monitor-exit p0

    .line 37
    throw p1
.end method

.method public declared-synchronized g()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lx8/j;->a:Lx8/j$a;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/util/AbstractMap;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0

    .line 11
    throw v0
.end method

.method public final declared-synchronized h(Lx8/j0;)Ljava/lang/Object;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lx8/j;->a:Lx8/j$a;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Ljava/util/AbstractMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object p1

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    monitor-exit p0

    .line 12
    throw p1
.end method

.method public final declared-synchronized i(Lx8/j0;II)Lx8/j$c;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1}, Lx8/j;->h(Lx8/j0;)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    :try_start_1
    invoke-virtual {p0, p1, v0, p2, p3}, Lx8/j;->o(Lx8/j0;Ljava/lang/Object;II)Lx8/j$c;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    monitor-exit p0

    .line 16
    return-object p1

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    monitor-exit p0

    .line 19
    throw p1
.end method

.method public final j(IZ)I
    .locals 4

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x1

    .line 4
    if-ne p1, v2, :cond_1

    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    return v1

    .line 10
    :cond_1
    const/4 v3, 0x2

    .line 11
    if-ne p1, v3, :cond_3

    .line 12
    .line 13
    if-eqz p2, :cond_2

    .line 14
    .line 15
    return v0

    .line 16
    :cond_2
    return v1

    .line 17
    :cond_3
    if-ne p1, v1, :cond_4

    .line 18
    .line 19
    return v2

    .line 20
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    const-string p2, "getCred: invalid section"

    .line 23
    .line 24
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1
.end method

.method public declared-synchronized l(Lx8/j0;II)Lx8/K0;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    invoke-virtual/range {p1 .. p1}, Lx8/j0;->r()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    move v4, v3

    .line 13
    :goto_0
    const/4 v6, 0x1

    .line 14
    if-lt v4, v6, :cond_10

    .line 15
    .line 16
    if-ne v4, v6, :cond_0

    .line 17
    .line 18
    move v7, v6

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 v7, 0x0

    .line 21
    :goto_1
    if-ne v4, v3, :cond_1

    .line 22
    .line 23
    move v8, v6

    .line 24
    goto :goto_2

    .line 25
    :cond_1
    const/4 v8, 0x0

    .line 26
    :goto_2
    if-eqz v7, :cond_2

    .line 27
    .line 28
    sget-object v7, Lx8/j0;->m:Lx8/j0;

    .line 29
    .line 30
    move-object/from16 v10, p1

    .line 31
    .line 32
    goto :goto_3

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    goto/16 :goto_7

    .line 35
    .line 36
    :cond_2
    if-eqz v8, :cond_3

    .line 37
    .line 38
    move-object/from16 v7, p1

    .line 39
    .line 40
    move-object v10, v7

    .line 41
    goto :goto_3

    .line 42
    :cond_3
    new-instance v7, Lx8/j0;

    .line 43
    .line 44
    sub-int v9, v3, v4

    .line 45
    .line 46
    move-object/from16 v10, p1

    .line 47
    .line 48
    invoke-direct {v7, v10, v9}, Lx8/j0;-><init>(Lx8/j0;I)V

    .line 49
    .line 50
    .line 51
    :goto_3
    iget-object v9, v1, Lx8/j;->a:Lx8/j$a;

    .line 52
    .line 53
    invoke-virtual {v9, v7}, Ljava/util/AbstractMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    if-nez v9, :cond_4

    .line 58
    .line 59
    goto/16 :goto_6

    .line 60
    .line 61
    :cond_4
    const/4 v11, 0x2

    .line 62
    const/4 v12, 0x6

    .line 63
    if-eqz v8, :cond_9

    .line 64
    .line 65
    const/16 v13, 0xff

    .line 66
    .line 67
    if-ne v0, v13, :cond_9

    .line 68
    .line 69
    new-instance v13, Lx8/K0;

    .line 70
    .line 71
    invoke-direct {v13, v12}, Lx8/K0;-><init>(I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, v9}, Lx8/j;->f(Ljava/lang/Object;)[Lx8/j$c;

    .line 75
    .line 76
    .line 77
    move-result-object v12

    .line 78
    const/4 v14, 0x0

    .line 79
    const/4 v15, 0x0

    .line 80
    :goto_4
    array-length v6, v12

    .line 81
    if-ge v14, v6, :cond_8

    .line 82
    .line 83
    aget-object v6, v12, v14

    .line 84
    .line 85
    invoke-interface {v6}, Lx8/j$c;->b()Z

    .line 86
    .line 87
    .line 88
    move-result v16

    .line 89
    if-eqz v16, :cond_5

    .line 90
    .line 91
    invoke-interface {v6}, Lx8/j$c;->getType()I

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    invoke-virtual {v1, v7, v6}, Lx8/j;->p(Lx8/j0;I)V

    .line 96
    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_5
    instance-of v5, v6, Lx8/j$b;

    .line 100
    .line 101
    if-nez v5, :cond_6

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_6
    invoke-interface {v6, v2}, Lx8/j$c;->a(I)I

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    if-gez v5, :cond_7

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_7
    check-cast v6, Lx8/j$b;

    .line 112
    .line 113
    invoke-virtual {v13, v6}, Lx8/K0;->a(Lx8/s0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 114
    .line 115
    .line 116
    add-int/lit8 v15, v15, 0x1

    .line 117
    .line 118
    :goto_5
    add-int/lit8 v14, v14, 0x1

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_8
    if-lez v15, :cond_d

    .line 122
    .line 123
    monitor-exit p0

    .line 124
    return-object v13

    .line 125
    :cond_9
    const/4 v5, 0x5

    .line 126
    if-eqz v8, :cond_c

    .line 127
    .line 128
    :try_start_1
    invoke-virtual {v1, v7, v9, v0, v2}, Lx8/j;->o(Lx8/j0;Ljava/lang/Object;II)Lx8/j$c;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    if-eqz v6, :cond_a

    .line 133
    .line 134
    instance-of v13, v6, Lx8/j$b;

    .line 135
    .line 136
    if-eqz v13, :cond_a

    .line 137
    .line 138
    new-instance v0, Lx8/K0;

    .line 139
    .line 140
    invoke-direct {v0, v12}, Lx8/K0;-><init>(I)V

    .line 141
    .line 142
    .line 143
    check-cast v6, Lx8/j$b;

    .line 144
    .line 145
    invoke-virtual {v0, v6}, Lx8/K0;->a(Lx8/s0;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 146
    .line 147
    .line 148
    monitor-exit p0

    .line 149
    return-object v0

    .line 150
    :cond_a
    if-eqz v6, :cond_b

    .line 151
    .line 152
    :try_start_2
    new-instance v0, Lx8/K0;

    .line 153
    .line 154
    invoke-direct {v0, v11}, Lx8/K0;-><init>(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 155
    .line 156
    .line 157
    monitor-exit p0

    .line 158
    return-object v0

    .line 159
    :cond_b
    :try_start_3
    invoke-virtual {v1, v7, v9, v5, v2}, Lx8/j;->o(Lx8/j0;Ljava/lang/Object;II)Lx8/j$c;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    if-eqz v5, :cond_d

    .line 164
    .line 165
    instance-of v6, v5, Lx8/j$b;

    .line 166
    .line 167
    if-eqz v6, :cond_d

    .line 168
    .line 169
    new-instance v0, Lx8/K0;

    .line 170
    .line 171
    check-cast v5, Lx8/j$b;

    .line 172
    .line 173
    const/4 v2, 0x4

    .line 174
    invoke-direct {v0, v2, v5}, Lx8/K0;-><init>(ILx8/s0;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 175
    .line 176
    .line 177
    monitor-exit p0

    .line 178
    return-object v0

    .line 179
    :cond_c
    const/16 v6, 0x27

    .line 180
    .line 181
    :try_start_4
    invoke-virtual {v1, v7, v9, v6, v2}, Lx8/j;->o(Lx8/j0;Ljava/lang/Object;II)Lx8/j$c;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    if-eqz v6, :cond_d

    .line 186
    .line 187
    instance-of v12, v6, Lx8/j$b;

    .line 188
    .line 189
    if-eqz v12, :cond_d

    .line 190
    .line 191
    new-instance v0, Lx8/K0;

    .line 192
    .line 193
    check-cast v6, Lx8/j$b;

    .line 194
    .line 195
    invoke-direct {v0, v5, v6}, Lx8/K0;-><init>(ILx8/s0;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 196
    .line 197
    .line 198
    monitor-exit p0

    .line 199
    return-object v0

    .line 200
    :cond_d
    :try_start_5
    invoke-virtual {v1, v7, v9, v11, v2}, Lx8/j;->o(Lx8/j0;Ljava/lang/Object;II)Lx8/j$c;

    .line 201
    .line 202
    .line 203
    move-result-object v5

    .line 204
    if-eqz v5, :cond_e

    .line 205
    .line 206
    instance-of v6, v5, Lx8/j$b;

    .line 207
    .line 208
    if-eqz v6, :cond_e

    .line 209
    .line 210
    new-instance v0, Lx8/K0;

    .line 211
    .line 212
    check-cast v5, Lx8/j$b;

    .line 213
    .line 214
    const/4 v2, 0x3

    .line 215
    invoke-direct {v0, v2, v5}, Lx8/K0;-><init>(ILx8/s0;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 216
    .line 217
    .line 218
    monitor-exit p0

    .line 219
    return-object v0

    .line 220
    :cond_e
    if-eqz v8, :cond_f

    .line 221
    .line 222
    const/4 v5, 0x0

    .line 223
    :try_start_6
    invoke-virtual {v1, v7, v9, v5, v2}, Lx8/j;->o(Lx8/j0;Ljava/lang/Object;II)Lx8/j$c;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    if-eqz v5, :cond_f

    .line 228
    .line 229
    const/4 v5, 0x1

    .line 230
    invoke-static {v5}, Lx8/K0;->k(I)Lx8/K0;

    .line 231
    .line 232
    .line 233
    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 234
    monitor-exit p0

    .line 235
    return-object v0

    .line 236
    :cond_f
    :goto_6
    add-int/lit8 v4, v4, -0x1

    .line 237
    .line 238
    goto/16 :goto_0

    .line 239
    .line 240
    :cond_10
    const/4 v0, 0x0

    .line 241
    :try_start_7
    invoke-static {v0}, Lx8/K0;->k(I)Lx8/K0;

    .line 242
    .line 243
    .line 244
    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 245
    monitor-exit p0

    .line 246
    return-object v0

    .line 247
    :goto_7
    monitor-exit p0

    .line 248
    throw v0
.end method

.method public m(Lx8/j0;II)Lx8/K0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lx8/j;->l(Lx8/j0;II)Lx8/K0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final declared-synchronized o(Lx8/j0;Ljava/lang/Object;II)Lx8/j$c;
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    const/16 v0, 0xff

    .line 3
    .line 4
    if-eq p3, v0, :cond_6

    .line 5
    .line 6
    :try_start_0
    instance-of v0, p2, Ljava/util/List;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    check-cast p2, Ljava/util/List;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-ge v0, v2, :cond_2

    .line 19
    .line 20
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lx8/j$c;

    .line 25
    .line 26
    invoke-interface {v2}, Lx8/j$c;->getType()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-ne v3, p3, :cond_0

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    goto :goto_2

    .line 38
    :cond_1
    move-object v2, p2

    .line 39
    check-cast v2, Lx8/j$c;

    .line 40
    .line 41
    invoke-interface {v2}, Lx8/j$c;->getType()I

    .line 42
    .line 43
    .line 44
    move-result p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    if-ne p2, p3, :cond_2

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move-object v2, v1

    .line 49
    :goto_1
    if-nez v2, :cond_3

    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return-object v1

    .line 53
    :cond_3
    :try_start_1
    invoke-interface {v2}, Lx8/j$c;->b()Z

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    if-eqz p2, :cond_4

    .line 58
    .line 59
    invoke-virtual {p0, p1, p3}, Lx8/j;->p(Lx8/j0;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    .line 61
    .line 62
    monitor-exit p0

    .line 63
    return-object v1

    .line 64
    :cond_4
    :try_start_2
    invoke-interface {v2, p4}, Lx8/j$c;->a(I)I

    .line 65
    .line 66
    .line 67
    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 68
    if-gez p1, :cond_5

    .line 69
    .line 70
    monitor-exit p0

    .line 71
    return-object v1

    .line 72
    :cond_5
    monitor-exit p0

    .line 73
    return-object v2

    .line 74
    :cond_6
    :try_start_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 75
    .line 76
    const-string p2, "oneElement(ANY)"

    .line 77
    .line 78
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 82
    :goto_2
    monitor-exit p0

    .line 83
    throw p1
.end method

.method public final declared-synchronized p(Lx8/j0;I)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lx8/j;->a:Lx8/j$a;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Ljava/util/AbstractMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :cond_0
    :try_start_1
    instance-of v1, v0, Ljava/util/List;

    .line 13
    .line 14
    if-eqz v1, :cond_3

    .line 15
    .line 16
    check-cast v0, Ljava/util/List;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-ge v1, v2, :cond_5

    .line 24
    .line 25
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lx8/j$c;

    .line 30
    .line 31
    invoke-interface {v2}, Lx8/j$c;->getType()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-ne v2, p2, :cond_2

    .line 36
    .line 37
    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    if-nez p2, :cond_1

    .line 45
    .line 46
    iget-object p2, p0, Lx8/j;->a:Lx8/j$a;

    .line 47
    .line 48
    invoke-virtual {p2, p1}, Ljava/util/AbstractMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto :goto_2

    .line 54
    :cond_1
    :goto_1
    monitor-exit p0

    .line 55
    return-void

    .line 56
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    :try_start_2
    check-cast v0, Lx8/j$c;

    .line 60
    .line 61
    invoke-interface {v0}, Lx8/j$c;->getType()I

    .line 62
    .line 63
    .line 64
    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 65
    if-eq v0, p2, :cond_4

    .line 66
    .line 67
    monitor-exit p0

    .line 68
    return-void

    .line 69
    :cond_4
    :try_start_3
    iget-object p2, p0, Lx8/j;->a:Lx8/j$a;

    .line 70
    .line 71
    invoke-virtual {p2, p1}, Ljava/util/AbstractMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 72
    .line 73
    .line 74
    :cond_5
    monitor-exit p0

    .line 75
    return-void

    .line 76
    :goto_2
    monitor-exit p0

    .line 77
    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v1, p0, Lx8/j;->a:Lx8/j$a;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/AbstractMap;->values()Ljava/util/Collection;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {p0, v2}, Lx8/j;->f(Ljava/lang/Object;)[Lx8/j$c;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const/4 v3, 0x0

    .line 32
    :goto_0
    array-length v4, v2

    .line 33
    if-ge v3, v4, :cond_0

    .line 34
    .line 35
    aget-object v4, v2, v3

    .line 36
    .line 37
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 38
    .line 39
    .line 40
    const-string v4, "\n"

    .line 41
    .line 42
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    add-int/lit8 v3, v3, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception v0

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0

    .line 56
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    throw v0
.end method
