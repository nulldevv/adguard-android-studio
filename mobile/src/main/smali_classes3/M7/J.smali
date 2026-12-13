.class public final LM7/J;
.super LM7/p;
.source "TypeAliasConstructorDescriptor.kt"

# interfaces
.implements LM7/I;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM7/J$a;
    }
.end annotation


# static fields
.field public static final P:LM7/J$a;

.field public static final synthetic Q:[LA7/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LA7/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final L:Lz8/n;

.field public final M:LJ7/f0;

.field public final N:Lz8/j;

.field public O:LJ7/d;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    const-class v1, LM7/J;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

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
    invoke-direct {v0, v1, v2, v3}, Lkotlin/jvm/internal/B;-><init>(LA7/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/H;->h(Lkotlin/jvm/internal/A;)LA7/m;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x1

    .line 21
    new-array v1, v1, [LA7/k;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    aput-object v0, v1, v2

    .line 25
    .line 26
    sput-object v1, LM7/J;->Q:[LA7/k;

    .line 27
    .line 28
    new-instance v0, LM7/J$a;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-direct {v0, v1}, LM7/J$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 32
    .line 33
    .line 34
    sput-object v0, LM7/J;->P:LM7/J$a;

    .line 35
    .line 36
    return-void
.end method

.method public constructor <init>(Lz8/n;LJ7/f0;LJ7/d;LM7/I;LK7/g;LJ7/b$a;LJ7/b0;)V
    .locals 7

    .line 2
    sget-object v4, Li8/h;->i:Li8/f;

    move-object v0, p0

    move-object v1, p2

    move-object v2, p4

    move-object v3, p5

    move-object v5, p6

    move-object v6, p7

    invoke-direct/range {v0 .. v6}, LM7/p;-><init>(LJ7/m;LJ7/y;LK7/g;Li8/f;LJ7/b$a;LJ7/b0;)V

    .line 3
    iput-object p1, p0, LM7/J;->L:Lz8/n;

    .line 4
    iput-object p2, p0, LM7/J;->M:LJ7/f0;

    .line 5
    invoke-virtual {p0}, LM7/J;->l1()LJ7/f0;

    move-result-object p2

    invoke-interface {p2}, LJ7/D;->y0()Z

    move-result p2

    invoke-virtual {p0, p2}, LM7/p;->S0(Z)V

    .line 6
    new-instance p2, LM7/J$b;

    invoke-direct {p2, p0, p3}, LM7/J$b;-><init>(LM7/J;LJ7/d;)V

    invoke-interface {p1, p2}, Lz8/n;->a(Lt7/a;)Lz8/j;

    move-result-object p1

    iput-object p1, p0, LM7/J;->N:Lz8/j;

    .line 7
    iput-object p3, p0, LM7/J;->O:LJ7/d;

    return-void
.end method

.method public synthetic constructor <init>(Lz8/n;LJ7/f0;LJ7/d;LM7/I;LK7/g;LJ7/b$a;LJ7/b0;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, LM7/J;-><init>(Lz8/n;LJ7/f0;LJ7/d;LM7/I;LK7/g;LJ7/b$a;LJ7/b0;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic A0()LJ7/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM7/J;->k1()LM7/I;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic C0(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LJ7/b;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, LM7/J;->h1(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LM7/I;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic H0(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LJ7/y;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, LM7/J;->h1(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LM7/I;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic I0(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/p;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, LM7/J;->i1(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/J;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic a()LJ7/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM7/J;->k1()LM7/I;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LJ7/b;
    .locals 1

    .line 2
    invoke-virtual {p0}, LM7/J;->k1()LM7/I;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LJ7/m;
    .locals 1

    .line 3
    invoke-virtual {p0}, LM7/J;->k1()LM7/I;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LJ7/y;
    .locals 1

    .line 4
    invoke-virtual {p0}, LM7/J;->k1()LM7/I;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic b()LJ7/i;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM7/J;->j1()LJ7/f0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic b()LJ7/m;
    .locals 1

    .line 2
    invoke-virtual {p0}, LM7/J;->j1()LJ7/f0;

    move-result-object v0

    return-object v0
.end method

.method public final b0()Lz8/n;
    .locals 1

    .line 1
    iget-object v0, p0, LM7/J;->L:Lz8/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic c(LA8/q0;)LJ7/l;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM7/J;->m1(LA8/q0;)LM7/I;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic c(LA8/q0;)LJ7/n;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, LM7/J;->m1(LA8/q0;)LM7/I;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic c(LA8/q0;)LJ7/y;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, LM7/J;->m1(LA8/q0;)LM7/I;

    move-result-object p1

    return-object p1
.end method

.method public getReturnType()LA8/G;
    .locals 1

    .line 1
    invoke-super {p0}, LM7/p;->getReturnType()LA8/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public h0()LJ7/d;
    .locals 1

    .line 1
    iget-object v0, p0, LM7/J;->O:LJ7/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public h1(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LM7/I;
    .locals 1

    .line 1
    const-string v0, "newOwner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "modality"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "visibility"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "kind"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LM7/p;->s()LJ7/y$a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0, p1}, LJ7/y$a;->j(LJ7/m;)LJ7/y$a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-interface {p1, p2}, LJ7/y$a;->q(LJ7/E;)LJ7/y$a;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1, p3}, LJ7/y$a;->k(LJ7/u;)LJ7/y$a;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-interface {p1, p4}, LJ7/y$a;->g(LJ7/b$a;)LJ7/y$a;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-interface {p1, p5}, LJ7/y$a;->i(Z)LJ7/y$a;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p1}, LJ7/y$a;->build()LJ7/y;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string p2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor"

    .line 50
    .line 51
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast p1, LM7/I;

    .line 55
    .line 56
    return-object p1
.end method

.method public i1(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/J;
    .locals 8

    .line 1
    const-string p2, "newOwner"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "kind"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "annotations"

    .line 12
    .line 13
    invoke-static {p5, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "source"

    .line 17
    .line 18
    invoke-static {p6, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v6, LJ7/b$a;->DECLARATION:LJ7/b$a;

    .line 22
    .line 23
    if-eq p3, v6, :cond_0

    .line 24
    .line 25
    sget-object p1, LJ7/b$a;->SYNTHESIZED:LJ7/b$a;

    .line 26
    .line 27
    :cond_0
    new-instance p1, LM7/J;

    .line 28
    .line 29
    iget-object v1, p0, LM7/J;->L:Lz8/n;

    .line 30
    .line 31
    invoke-virtual {p0}, LM7/J;->l1()LJ7/f0;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {p0}, LM7/J;->h0()LJ7/d;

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
    invoke-direct/range {v0 .. v7}, LM7/J;-><init>(Lz8/n;LJ7/f0;LJ7/d;LM7/I;LK7/g;LJ7/b$a;LJ7/b0;)V

    .line 44
    .line 45
    .line 46
    return-object p1
.end method

.method public j1()LJ7/f0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM7/J;->l1()LJ7/f0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public k1()LM7/I;
    .locals 2

    .line 1
    invoke-super {p0}, LM7/p;->a()LJ7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, LM7/I;

    .line 11
    .line 12
    return-object v0
.end method

.method public l1()LJ7/f0;
    .locals 1

    .line 1
    iget-object v0, p0, LM7/J;->M:LJ7/f0;

    .line 2
    .line 3
    return-object v0
.end method

.method public m1(LA8/q0;)LM7/I;
    .locals 2

    .line 1
    const-string v0, "substitutor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LM7/p;->c(LA8/q0;)LJ7/y;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast p1, LM7/J;

    .line 16
    .line 17
    invoke-virtual {p1}, LM7/J;->getReturnType()LA8/G;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, LA8/q0;->f(LA8/G;)LA8/q0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "create(...)"

    .line 26
    .line 27
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, LM7/J;->h0()LJ7/d;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v1}, LJ7/d;->a()LJ7/d;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v1, v0}, LJ7/d;->c(LA8/q0;)LJ7/d;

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
    iput-object v0, p1, LM7/J;->O:LJ7/d;

    .line 47
    .line 48
    return-object p1
.end method

.method public y()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LM7/J;->h0()LJ7/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LJ7/l;->y()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public z()LJ7/e;
    .locals 2

    .line 1
    invoke-virtual {p0}, LM7/J;->h0()LJ7/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LJ7/l;->z()LJ7/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "getConstructedClass(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
