.class public final LU6/J;
.super LU6/p;
.source "TypeAliasConstructorDescriptor.kt"

# interfaces
.implements LU6/I;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU6/J$a;
    }
.end annotation


# static fields
.field public static final P:LU6/J$a;

.field public static final synthetic Q:[LI6/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LI6/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final L:LH7/n;

.field public final M:LR6/f0;

.field public final N:LH7/j;

.field public O:LR6/d;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    const-class v1, LU6/J;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "withDispatchReceiver"

    .line 10
    .line 11
    const-string v3, "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, v3}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x1

    .line 21
    new-array v1, v1, [LI6/k;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    aput-object v0, v1, v2

    .line 25
    .line 26
    sput-object v1, LU6/J;->Q:[LI6/k;

    .line 27
    .line 28
    new-instance v0, LU6/J$a;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-direct {v0, v1}, LU6/J$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 32
    .line 33
    .line 34
    sput-object v0, LU6/J;->P:LU6/J$a;

    .line 35
    .line 36
    return-void
.end method

.method public constructor <init>(LH7/n;LR6/f0;LR6/d;LU6/I;LS6/g;LR6/b$a;LR6/b0;)V
    .locals 7

    .line 2
    sget-object v4, Lq7/h;->i:Lq7/f;

    move-object v0, p0

    move-object v1, p2

    move-object v2, p4

    move-object v3, p5

    move-object v5, p6

    move-object v6, p7

    invoke-direct/range {v0 .. v6}, LU6/p;-><init>(LR6/m;LR6/y;LS6/g;Lq7/f;LR6/b$a;LR6/b0;)V

    .line 3
    iput-object p1, p0, LU6/J;->L:LH7/n;

    .line 4
    iput-object p2, p0, LU6/J;->M:LR6/f0;

    .line 5
    invoke-virtual {p0}, LU6/J;->l1()LR6/f0;

    move-result-object p2

    invoke-interface {p2}, LR6/D;->C0()Z

    move-result p2

    invoke-virtual {p0, p2}, LU6/p;->S0(Z)V

    .line 6
    new-instance p2, LU6/J$b;

    invoke-direct {p2, p0, p3}, LU6/J$b;-><init>(LU6/J;LR6/d;)V

    invoke-interface {p1, p2}, LH7/n;->d(LB6/a;)LH7/j;

    move-result-object p1

    iput-object p1, p0, LU6/J;->N:LH7/j;

    .line 7
    iput-object p3, p0, LU6/J;->O:LR6/d;

    return-void
.end method

.method public synthetic constructor <init>(LH7/n;LR6/f0;LR6/d;LU6/I;LS6/g;LR6/b$a;LR6/b0;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, LU6/J;-><init>(LH7/n;LR6/f0;LR6/d;LU6/I;LS6/g;LR6/b$a;LR6/b0;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic H0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/y;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, LU6/J;->h1(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LU6/I;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic I0(LR6/m;LR6/y;LR6/b$a;Lq7/f;LS6/g;LR6/b0;)LU6/p;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, LU6/J;->i1(LR6/m;LR6/y;LR6/b$a;Lq7/f;LS6/g;LR6/b0;)LU6/J;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic a()LR6/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/J;->k1()LU6/I;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LR6/b;
    .locals 1

    .line 2
    invoke-virtual {p0}, LU6/J;->k1()LU6/I;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LR6/m;
    .locals 1

    .line 3
    invoke-virtual {p0}, LU6/J;->k1()LU6/I;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LR6/y;
    .locals 1

    .line 4
    invoke-virtual {p0}, LU6/J;->k1()LU6/I;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic b()LR6/i;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/J;->j1()LR6/f0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic b()LR6/m;
    .locals 1

    .line 2
    invoke-virtual {p0}, LU6/J;->j1()LR6/f0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic c(LI7/q0;)LR6/l;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/J;->m1(LI7/q0;)LU6/I;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic c(LI7/q0;)LR6/n;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, LU6/J;->m1(LI7/q0;)LU6/I;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic c(LI7/q0;)LR6/y;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, LU6/J;->m1(LI7/q0;)LU6/I;

    move-result-object p1

    return-object p1
.end method

.method public final e0()LH7/n;
    .locals 1

    .line 1
    iget-object v0, p0, LU6/J;->L:LH7/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public getReturnType()LI7/G;
    .locals 1

    .line 1
    invoke-super {p0}, LU6/p;->getReturnType()LI7/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public h1(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LU6/I;
    .locals 1

    .line 1
    const-string v0, "newOwner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "modality"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "visibility"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "kind"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LU6/p;->s()LR6/y$a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0, p1}, LR6/y$a;->m(LR6/m;)LR6/y$a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-interface {p1, p2}, LR6/y$a;->e(LR6/E;)LR6/y$a;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1, p3}, LR6/y$a;->c(LR6/u;)LR6/y$a;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-interface {p1, p4}, LR6/y$a;->r(LR6/b$a;)LR6/y$a;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-interface {p1, p5}, LR6/y$a;->l(Z)LR6/y$a;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p1}, LR6/y$a;->build()LR6/y;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string p2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor"

    .line 50
    .line 51
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast p1, LU6/I;

    .line 55
    .line 56
    return-object p1
.end method

.method public i1(LR6/m;LR6/y;LR6/b$a;Lq7/f;LS6/g;LR6/b0;)LU6/J;
    .locals 8

    .line 1
    const-string p2, "newOwner"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "kind"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "annotations"

    .line 12
    .line 13
    invoke-static {p5, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "source"

    .line 17
    .line 18
    invoke-static {p6, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v6, LR6/b$a;->DECLARATION:LR6/b$a;

    .line 22
    .line 23
    if-eq p3, v6, :cond_0

    .line 24
    .line 25
    sget-object p1, LR6/b$a;->SYNTHESIZED:LR6/b$a;

    .line 26
    .line 27
    :cond_0
    new-instance p1, LU6/J;

    .line 28
    .line 29
    iget-object v1, p0, LU6/J;->L:LH7/n;

    .line 30
    .line 31
    invoke-virtual {p0}, LU6/J;->l1()LR6/f0;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {p0}, LU6/J;->k0()LR6/d;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    move-object v0, p1

    .line 40
    move-object v4, p0

    .line 41
    move-object v5, p5

    .line 42
    move-object v7, p6

    .line 43
    invoke-direct/range {v0 .. v7}, LU6/J;-><init>(LH7/n;LR6/f0;LR6/d;LU6/I;LS6/g;LR6/b$a;LR6/b0;)V

    .line 44
    .line 45
    .line 46
    return-object p1
.end method

.method public j1()LR6/f0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/J;->l1()LR6/f0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public k0()LR6/d;
    .locals 1

    .line 1
    iget-object v0, p0, LU6/J;->O:LR6/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public k1()LU6/I;
    .locals 2

    .line 1
    invoke-super {p0}, LU6/p;->a()LR6/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, LU6/I;

    .line 11
    .line 12
    return-object v0
.end method

.method public l1()LR6/f0;
    .locals 1

    .line 1
    iget-object v0, p0, LU6/J;->M:LR6/f0;

    .line 2
    .line 3
    return-object v0
.end method

.method public m1(LI7/q0;)LU6/I;
    .locals 2

    .line 1
    const-string v0, "substitutor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LU6/p;->c(LI7/q0;)LR6/y;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast p1, LU6/J;

    .line 16
    .line 17
    invoke-virtual {p1}, LU6/J;->getReturnType()LI7/G;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, LI7/q0;->f(LI7/G;)LI7/q0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "create(...)"

    .line 26
    .line 27
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, LU6/J;->k0()LR6/d;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v1}, LR6/d;->a()LR6/d;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v1, v0}, LR6/d;->c(LI7/q0;)LR6/d;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-nez v0, :cond_0

    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    return-object p1

    .line 46
    :cond_0
    iput-object v0, p1, LU6/J;->O:LR6/d;

    .line 47
    .line 48
    return-object p1
.end method

.method public bridge synthetic t0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/b;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, LU6/J;->h1(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LU6/I;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public x()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/J;->k0()LR6/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LR6/l;->x()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public y()LR6/e;
    .locals 2

    .line 1
    invoke-virtual {p0}, LU6/J;->k0()LR6/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LR6/l;->y()LR6/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "getConstructedClass(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public bridge synthetic y0()LR6/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/J;->k1()LU6/I;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
