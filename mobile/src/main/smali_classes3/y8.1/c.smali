.class public final Ly8/c;
.super LM7/f;
.source "DeserializedMemberDescriptor.kt"

# interfaces
.implements Ly8/b;


# instance fields
.field public final M:Ld8/d;

.field public final N:Lf8/c;

.field public final O:Lf8/g;

.field public final P:Lf8/h;

.field public final Q:Ly8/f;


# direct methods
.method public constructor <init>(LJ7/e;LJ7/l;LK7/g;ZLJ7/b$a;Ld8/d;Lf8/c;Lf8/g;Lf8/h;Ly8/f;LJ7/b0;)V
    .locals 12

    move-object v7, p0

    move-object/from16 v8, p6

    move-object/from16 v9, p7

    move-object/from16 v10, p8

    move-object/from16 v11, p9

    const-string v0, "containingDeclaration"

    move-object v1, p1

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotations"

    move-object v3, p3

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kind"

    move-object/from16 v5, p5

    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "proto"

    invoke-static {v8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nameResolver"

    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeTable"

    invoke-static {v10, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "versionRequirementTable"

    invoke-static {v11, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p11, :cond_0

    .line 2
    sget-object v0, LJ7/b0;->a:LJ7/b0;

    move-object v6, v0

    goto :goto_0

    :cond_0
    move-object/from16 v6, p11

    :goto_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move/from16 v4, p4

    move-object/from16 v5, p5

    invoke-direct/range {v0 .. v6}, LM7/f;-><init>(LJ7/e;LJ7/l;LK7/g;ZLJ7/b$a;LJ7/b0;)V

    .line 3
    iput-object v8, v7, Ly8/c;->M:Ld8/d;

    .line 4
    iput-object v9, v7, Ly8/c;->N:Lf8/c;

    .line 5
    iput-object v10, v7, Ly8/c;->O:Lf8/g;

    .line 6
    iput-object v11, v7, Ly8/c;->P:Lf8/h;

    move-object/from16 v0, p10

    .line 7
    iput-object v0, v7, Ly8/c;->Q:Ly8/f;

    return-void
.end method

.method public synthetic constructor <init>(LJ7/e;LJ7/l;LK7/g;ZLJ7/b$a;Ld8/d;Lf8/c;Lf8/g;Lf8/h;Ly8/f;LJ7/b0;ILkotlin/jvm/internal/h;)V
    .locals 13

    move/from16 v0, p12

    and-int/lit16 v0, v0, 0x400

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    move-object v12, v0

    goto :goto_0

    :cond_0
    move-object/from16 v12, p11

    :goto_0
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    .line 1
    invoke-direct/range {v1 .. v12}, Ly8/c;-><init>(LJ7/e;LJ7/l;LK7/g;ZLJ7/b$a;Ld8/d;Lf8/c;Lf8/g;Lf8/h;Ly8/f;LJ7/b0;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic C()Lk8/q;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly8/c;->q1()Ld8/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic I0(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/p;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Ly8/c;->p1(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)Ly8/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public M()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public P()Lf8/g;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/c;->O:Lf8/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public V()Lf8/c;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/c;->N:Lf8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public X()Ly8/f;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/c;->Q:Ly8/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public isExternal()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public isInline()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public isSuspend()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic l1(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/f;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Ly8/c;->p1(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)Ly8/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p1(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)Ly8/c;
    .locals 14

    .line 1
    move-object v0, p1

    .line 2
    const-string v1, "newOwner"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v1, "kind"

    .line 8
    .line 9
    move-object/from16 v7, p3

    .line 10
    .line 11
    invoke-static {v7, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "annotations"

    .line 15
    .line 16
    move-object/from16 v5, p5

    .line 17
    .line 18
    invoke-static {v5, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v1, "source"

    .line 22
    .line 23
    move-object/from16 v13, p6

    .line 24
    .line 25
    invoke-static {v13, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v1, Ly8/c;

    .line 29
    .line 30
    move-object v3, v0

    .line 31
    check-cast v3, LJ7/e;

    .line 32
    .line 33
    move-object/from16 v4, p2

    .line 34
    .line 35
    check-cast v4, LJ7/l;

    .line 36
    .line 37
    move-object v0, p0

    .line 38
    iget-boolean v6, v0, LM7/f;->L:Z

    .line 39
    .line 40
    invoke-virtual {p0}, Ly8/c;->q1()Ld8/d;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    invoke-virtual {p0}, Ly8/c;->V()Lf8/c;

    .line 45
    .line 46
    .line 47
    move-result-object v9

    .line 48
    invoke-virtual {p0}, Ly8/c;->P()Lf8/g;

    .line 49
    .line 50
    .line 51
    move-result-object v10

    .line 52
    invoke-virtual {p0}, Ly8/c;->r1()Lf8/h;

    .line 53
    .line 54
    .line 55
    move-result-object v11

    .line 56
    invoke-virtual {p0}, Ly8/c;->X()Ly8/f;

    .line 57
    .line 58
    .line 59
    move-result-object v12

    .line 60
    move-object v2, v1

    .line 61
    invoke-direct/range {v2 .. v13}, Ly8/c;-><init>(LJ7/e;LJ7/l;LK7/g;ZLJ7/b$a;Ld8/d;Lf8/c;Lf8/g;Lf8/h;Ly8/f;LJ7/b0;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, LM7/p;->N0()Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    invoke-virtual {v1, v2}, LM7/p;->V0(Z)V

    .line 69
    .line 70
    .line 71
    return-object v1
.end method

.method public q1()Ld8/d;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/c;->M:Ld8/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public r1()Lf8/h;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/c;->P:Lf8/h;

    .line 2
    .line 3
    return-object v0
.end method
