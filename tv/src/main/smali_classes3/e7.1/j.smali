.class public abstract Le7/j;
.super LB7/i;
.source "LazyJavaScope.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le7/j$a;,
        Le7/j$b;
    }
.end annotation


# static fields
.field public static final synthetic m:[LI6/k;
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
.field public final b:Ld7/g;

.field public final c:Le7/j;

.field public final d:LH7/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/i<",
            "Ljava/util/Collection<",
            "LR6/m;",
            ">;>;"
        }
    .end annotation
.end field

.field public final e:LH7/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/i<",
            "Le7/b;",
            ">;"
        }
    .end annotation
.end field

.field public final f:LH7/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/g<",
            "Lq7/f;",
            "Ljava/util/Collection<",
            "LR6/a0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final g:LH7/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/h<",
            "Lq7/f;",
            "LR6/V;",
            ">;"
        }
    .end annotation
.end field

.field public final h:LH7/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/g<",
            "Lq7/f;",
            "Ljava/util/Collection<",
            "LR6/a0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final i:LH7/i;

.field public final j:LH7/i;

.field public final k:LH7/i;

.field public final l:LH7/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/g<",
            "Lq7/f;",
            "Ljava/util/List<",
            "LR6/V;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    const-class v1, Le7/j;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "functionNamesLazy"

    .line 10
    .line 11
    const-string v4, "getFunctionNamesLazy()Ljava/util/Set;"

    .line 12
    .line 13
    invoke-direct {v0, v2, v3, v4}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v2, Lkotlin/jvm/internal/B;

    .line 21
    .line 22
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const-string v4, "propertyNamesLazy"

    .line 27
    .line 28
    const-string v5, "getPropertyNamesLazy()Ljava/util/Set;"

    .line 29
    .line 30
    invoke-direct {v2, v3, v4, v5}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v2}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    new-instance v3, Lkotlin/jvm/internal/B;

    .line 38
    .line 39
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v4, "classNamesLazy"

    .line 44
    .line 45
    const-string v5, "getClassNamesLazy()Ljava/util/Set;"

    .line 46
    .line 47
    invoke-direct {v3, v1, v4, v5}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v3}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const/4 v3, 0x3

    .line 55
    new-array v3, v3, [LI6/k;

    .line 56
    .line 57
    const/4 v4, 0x0

    .line 58
    aput-object v0, v3, v4

    .line 59
    .line 60
    const/4 v0, 0x1

    .line 61
    aput-object v2, v3, v0

    .line 62
    .line 63
    const/4 v0, 0x2

    .line 64
    aput-object v1, v3, v0

    .line 65
    .line 66
    sput-object v3, Le7/j;->m:[LI6/k;

    .line 67
    .line 68
    return-void
.end method

.method public constructor <init>(Ld7/g;Le7/j;)V
    .locals 2

    const-string v0, "c"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, LB7/i;-><init>()V

    .line 3
    iput-object p1, p0, Le7/j;->b:Ld7/g;

    .line 4
    iput-object p2, p0, Le7/j;->c:Le7/j;

    .line 5
    invoke-virtual {p1}, Ld7/g;->e()LH7/n;

    move-result-object p2

    new-instance v0, Le7/j$c;

    invoke-direct {v0, p0}, Le7/j$c;-><init>(Le7/j;)V

    .line 6
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    move-result-object v1

    .line 7
    invoke-interface {p2, v0, v1}, LH7/n;->f(LB6/a;Ljava/lang/Object;)LH7/i;

    move-result-object p2

    iput-object p2, p0, Le7/j;->d:LH7/i;

    .line 8
    invoke-virtual {p1}, Ld7/g;->e()LH7/n;

    move-result-object p2

    new-instance v0, Le7/j$g;

    invoke-direct {v0, p0}, Le7/j$g;-><init>(Le7/j;)V

    invoke-interface {p2, v0}, LH7/n;->a(LB6/a;)LH7/i;

    move-result-object p2

    iput-object p2, p0, Le7/j;->e:LH7/i;

    .line 9
    invoke-virtual {p1}, Ld7/g;->e()LH7/n;

    move-result-object p2

    new-instance v0, Le7/j$f;

    invoke-direct {v0, p0}, Le7/j$f;-><init>(Le7/j;)V

    invoke-interface {p2, v0}, LH7/n;->g(Lkotlin/jvm/functions/Function1;)LH7/g;

    move-result-object p2

    iput-object p2, p0, Le7/j;->f:LH7/g;

    .line 10
    invoke-virtual {p1}, Ld7/g;->e()LH7/n;

    move-result-object p2

    new-instance v0, Le7/j$e;

    invoke-direct {v0, p0}, Le7/j$e;-><init>(Le7/j;)V

    invoke-interface {p2, v0}, LH7/n;->i(Lkotlin/jvm/functions/Function1;)LH7/h;

    move-result-object p2

    iput-object p2, p0, Le7/j;->g:LH7/h;

    .line 11
    invoke-virtual {p1}, Ld7/g;->e()LH7/n;

    move-result-object p2

    new-instance v0, Le7/j$i;

    invoke-direct {v0, p0}, Le7/j$i;-><init>(Le7/j;)V

    invoke-interface {p2, v0}, LH7/n;->g(Lkotlin/jvm/functions/Function1;)LH7/g;

    move-result-object p2

    iput-object p2, p0, Le7/j;->h:LH7/g;

    .line 12
    invoke-virtual {p1}, Ld7/g;->e()LH7/n;

    move-result-object p2

    new-instance v0, Le7/j$h;

    invoke-direct {v0, p0}, Le7/j$h;-><init>(Le7/j;)V

    invoke-interface {p2, v0}, LH7/n;->a(LB6/a;)LH7/i;

    move-result-object p2

    iput-object p2, p0, Le7/j;->i:LH7/i;

    .line 13
    invoke-virtual {p1}, Ld7/g;->e()LH7/n;

    move-result-object p2

    new-instance v0, Le7/j$k;

    invoke-direct {v0, p0}, Le7/j$k;-><init>(Le7/j;)V

    invoke-interface {p2, v0}, LH7/n;->a(LB6/a;)LH7/i;

    move-result-object p2

    iput-object p2, p0, Le7/j;->j:LH7/i;

    .line 14
    invoke-virtual {p1}, Ld7/g;->e()LH7/n;

    move-result-object p2

    new-instance v0, Le7/j$d;

    invoke-direct {v0, p0}, Le7/j$d;-><init>(Le7/j;)V

    invoke-interface {p2, v0}, LH7/n;->a(LB6/a;)LH7/i;

    move-result-object p2

    iput-object p2, p0, Le7/j;->k:LH7/i;

    .line 15
    invoke-virtual {p1}, Ld7/g;->e()LH7/n;

    move-result-object p1

    new-instance p2, Le7/j$j;

    invoke-direct {p2, p0}, Le7/j$j;-><init>(Le7/j;)V

    invoke-interface {p1, p2}, LH7/n;->g(Lkotlin/jvm/functions/Function1;)LH7/g;

    move-result-object p1

    iput-object p1, p0, Le7/j;->l:LH7/g;

    return-void
.end method

.method public synthetic constructor <init>(Ld7/g;Le7/j;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2}, Le7/j;-><init>(Ld7/g;Le7/j;)V

    return-void
.end method

.method public static final synthetic h(Le7/j;)LH7/h;
    .locals 0

    .line 1
    iget-object p0, p0, Le7/j;->g:LH7/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic i(Le7/j;)LH7/g;
    .locals 0

    .line 1
    iget-object p0, p0, Le7/j;->f:LH7/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(Le7/j;Lh7/n;)LR6/V;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Le7/j;->J(Lh7/n;)LR6/V;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic k(Le7/j;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Le7/j;->L(Ljava/util/Set;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A()Ljava/util/Set;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lq7/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/j;->i:LH7/i;

    .line 2
    .line 3
    sget-object v1, Le7/j;->m:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/Set;

    .line 13
    .line 14
    return-object v0
.end method

.method public final B()Le7/j;
    .locals 1

    .line 1
    iget-object v0, p0, Le7/j;->c:Le7/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract C()LR6/m;
.end method

.method public final D()Ljava/util/Set;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lq7/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/j;->j:LH7/i;

    .line 2
    .line 3
    sget-object v1, Le7/j;->m:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/Set;

    .line 13
    .line 14
    return-object v0
.end method

.method public final E(Lh7/n;)LI7/G;
    .locals 8

    .line 1
    iget-object v0, p0, Le7/j;->b:Ld7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld7/g;->g()Lf7/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1}, Lh7/n;->getType()Lh7/x;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, LI7/s0;->COMMON:LI7/s0;

    .line 12
    .line 13
    const/4 v6, 0x7

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    const/4 v5, 0x0

    .line 18
    invoke-static/range {v2 .. v7}, Lf7/b;->b(LI7/s0;ZZLR6/g0;ILjava/lang/Object;)Lf7/a;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v0, v1, v2}, Lf7/d;->o(Lh7/x;Lf7/a;)LI7/G;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, LO6/h;->s0(LI7/G;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_0

    .line 31
    .line 32
    invoke-static {v0}, LO6/h;->v0(LI7/G;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    :cond_0
    invoke-virtual {p0, p1}, Le7/j;->F(Lh7/n;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    invoke-interface {p1}, Lh7/n;->O()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    invoke-static {v0}, LI7/t0;->n(LI7/G;)LI7/G;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-string v0, "makeNotNullable(...)"

    .line 55
    .line 56
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-object p1

    .line 60
    :cond_1
    return-object v0
.end method

.method public final F(Lh7/n;)Z
    .locals 1

    .line 1
    invoke-interface {p1}, Lh7/s;->isFinal()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Lh7/s;->l()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public G(Lc7/e;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public abstract H(Lh7/r;Ljava/util/List;LI7/G;Ljava/util/List;)Le7/j$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh7/r;",
            "Ljava/util/List<",
            "+",
            "LR6/g0;",
            ">;",
            "LI7/G;",
            "Ljava/util/List<",
            "+",
            "LR6/k0;",
            ">;)",
            "Le7/j$a;"
        }
    .end annotation
.end method

.method public final I(Lh7/r;)Lc7/e;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    const-string v1, "method"

    .line 6
    .line 7
    invoke-static {v7, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, Le7/j;->b:Ld7/g;

    .line 11
    .line 12
    invoke-static {v1, v7}, Ld7/e;->a(Ld7/g;Lh7/d;)LS6/g;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual/range {p0 .. p0}, Le7/j;->C()LR6/m;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface/range {p1 .. p1}, Lh7/t;->getName()Lq7/f;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    iget-object v4, v0, Le7/j;->b:Ld7/g;

    .line 25
    .line 26
    invoke-virtual {v4}, Ld7/g;->a()Ld7/b;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4}, Ld7/b;->t()Lg7/b;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-interface {v4, v7}, Lg7/b;->a(Lh7/l;)Lg7/a;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    iget-object v5, v0, Le7/j;->e:LH7/i;

    .line 39
    .line 40
    invoke-interface {v5}, LB6/a;->invoke()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    check-cast v5, Le7/b;

    .line 45
    .line 46
    invoke-interface/range {p1 .. p1}, Lh7/t;->getName()Lq7/f;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    invoke-interface {v5, v6}, Le7/b;->d(Lq7/f;)Lh7/w;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    const/4 v8, 0x0

    .line 55
    const/4 v9, 0x1

    .line 56
    if-eqz v5, :cond_0

    .line 57
    .line 58
    invoke-interface/range {p1 .. p1}, Lh7/r;->i()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_0

    .line 67
    .line 68
    move v5, v9

    .line 69
    goto :goto_0

    .line 70
    :cond_0
    move v5, v8

    .line 71
    :goto_0
    invoke-static {v2, v1, v3, v4, v5}, Lc7/e;->m1(LR6/m;LS6/g;Lq7/f;LR6/b0;Z)Lc7/e;

    .line 72
    .line 73
    .line 74
    move-result-object v15

    .line 75
    const-string v1, "createJavaMethod(...)"

    .line 76
    .line 77
    invoke-static {v15, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object v1, v0, Le7/j;->b:Ld7/g;

    .line 81
    .line 82
    const/4 v5, 0x4

    .line 83
    const/4 v6, 0x0

    .line 84
    const/4 v4, 0x0

    .line 85
    move-object v2, v15

    .line 86
    move-object/from16 v3, p1

    .line 87
    .line 88
    invoke-static/range {v1 .. v6}, Ld7/a;->f(Ld7/g;LR6/m;Lh7/z;IILjava/lang/Object;)Ld7/g;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-interface/range {p1 .. p1}, Lh7/z;->getTypeParameters()Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    new-instance v3, Ljava/util/ArrayList;

    .line 97
    .line 98
    const/16 v4, 0xa

    .line 99
    .line 100
    invoke-static {v2, v4}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 105
    .line 106
    .line 107
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    if-eqz v4, :cond_1

    .line 116
    .line 117
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    check-cast v4, Lh7/y;

    .line 122
    .line 123
    invoke-virtual {v1}, Ld7/g;->f()Ld7/k;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    invoke-interface {v5, v4}, Ld7/k;->a(Lh7/y;)LR6/g0;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    invoke-static {v4}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_1
    invoke-interface/range {p1 .. p1}, Lh7/r;->i()Ljava/util/List;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {v0, v1, v15, v2}, Le7/j;->K(Ld7/g;LR6/y;Ljava/util/List;)Le7/j$b;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v0, v7, v1}, Le7/j;->q(Lh7/r;Ld7/g;)LI7/G;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-virtual {v2}, Le7/j$b;->a()Ljava/util/List;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    invoke-virtual {v0, v7, v3, v4, v5}, Le7/j;->H(Lh7/r;Ljava/util/List;LI7/G;Ljava/util/List;)Le7/j$a;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    invoke-virtual {v3}, Le7/j$a;->c()LI7/G;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    if-eqz v4, :cond_2

    .line 163
    .line 164
    sget-object v5, LS6/g;->b:LS6/g$a;

    .line 165
    .line 166
    invoke-virtual {v5}, LS6/g$a;->b()LS6/g;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    invoke-static {v15, v4, v5}, Lu7/e;->i(LR6/a;LI7/G;LS6/g;)LR6/Y;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    :goto_2
    move-object v11, v4

    .line 175
    goto :goto_3

    .line 176
    :cond_2
    const/4 v4, 0x0

    .line 177
    goto :goto_2

    .line 178
    :goto_3
    invoke-virtual/range {p0 .. p0}, Le7/j;->z()LR6/Y;

    .line 179
    .line 180
    .line 181
    move-result-object v12

    .line 182
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 183
    .line 184
    .line 185
    move-result-object v13

    .line 186
    invoke-virtual {v3}, Le7/j$a;->e()Ljava/util/List;

    .line 187
    .line 188
    .line 189
    move-result-object v14

    .line 190
    invoke-virtual {v3}, Le7/j$a;->f()Ljava/util/List;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    invoke-virtual {v3}, Le7/j$a;->d()LI7/G;

    .line 195
    .line 196
    .line 197
    move-result-object v16

    .line 198
    sget-object v5, LR6/E;->Companion:LR6/E$a;

    .line 199
    .line 200
    invoke-interface/range {p1 .. p1}, Lh7/s;->isAbstract()Z

    .line 201
    .line 202
    .line 203
    move-result v6

    .line 204
    invoke-interface/range {p1 .. p1}, Lh7/s;->isFinal()Z

    .line 205
    .line 206
    .line 207
    move-result v10

    .line 208
    xor-int/2addr v10, v9

    .line 209
    invoke-virtual {v5, v8, v6, v10}, LR6/E$a;->a(ZZZ)LR6/E;

    .line 210
    .line 211
    .line 212
    move-result-object v17

    .line 213
    invoke-interface/range {p1 .. p1}, Lh7/s;->getVisibility()LR6/o0;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    invoke-static {v5}, La7/J;->d(LR6/o0;)LR6/u;

    .line 218
    .line 219
    .line 220
    move-result-object v18

    .line 221
    invoke-virtual {v3}, Le7/j$a;->c()LI7/G;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    if-eqz v5, :cond_3

    .line 226
    .line 227
    sget-object v5, Lc7/e;->N:LR6/a$a;

    .line 228
    .line 229
    invoke-virtual {v2}, Le7/j$b;->a()Ljava/util/List;

    .line 230
    .line 231
    .line 232
    move-result-object v6

    .line 233
    invoke-static {v6}, Ln6/q;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v6

    .line 237
    invoke-static {v5, v6}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    invoke-static {v5}, Ln6/L;->e(Lm6/n;)Ljava/util/Map;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    :goto_4
    move-object/from16 v19, v5

    .line 246
    .line 247
    goto :goto_5

    .line 248
    :cond_3
    invoke-static {}, Ln6/L;->h()Ljava/util/Map;

    .line 249
    .line 250
    .line 251
    move-result-object v5

    .line 252
    goto :goto_4

    .line 253
    :goto_5
    move-object v10, v15

    .line 254
    move-object v5, v15

    .line 255
    move-object v15, v4

    .line 256
    invoke-virtual/range {v10 .. v19}, Lc7/e;->l1(LR6/Y;LR6/Y;Ljava/util/List;Ljava/util/List;Ljava/util/List;LI7/G;LR6/E;LR6/u;Ljava/util/Map;)LU6/G;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v3}, Le7/j$a;->b()Z

    .line 260
    .line 261
    .line 262
    move-result v4

    .line 263
    invoke-virtual {v2}, Le7/j$b;->b()Z

    .line 264
    .line 265
    .line 266
    move-result v2

    .line 267
    invoke-virtual {v5, v4, v2}, Lc7/e;->p1(ZZ)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v3}, Le7/j$a;->a()Ljava/util/List;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    xor-int/2addr v2, v9

    .line 279
    if-eqz v2, :cond_4

    .line 280
    .line 281
    invoke-virtual {v1}, Ld7/g;->a()Ld7/b;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    invoke-virtual {v1}, Ld7/b;->s()Lb7/j;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    invoke-virtual {v3}, Le7/j$a;->a()Ljava/util/List;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    invoke-interface {v1, v5, v2}, Lb7/j;->a(LR6/b;Ljava/util/List;)V

    .line 294
    .line 295
    .line 296
    :cond_4
    return-object v5
.end method

.method public final J(Lh7/n;)LR6/V;
    .locals 9

    .line 1
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Le7/j;->u(Lh7/n;)LU6/C;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iput-object v1, v0, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {v1, v2, v2, v2, v2}, LU6/C;->S0(LU6/D;LR6/X;LR6/w;LR6/w;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Le7/j;->E(Lh7/n;)LI7/G;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    iget-object v1, v0, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 21
    .line 22
    move-object v3, v1

    .line 23
    check-cast v3, LU6/C;

    .line 24
    .line 25
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {p0}, Le7/j;->z()LR6/Y;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    const/4 v7, 0x0

    .line 34
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v8

    .line 38
    invoke-virtual/range {v3 .. v8}, LU6/C;->Y0(LI7/G;Ljava/util/List;LR6/Y;LR6/Y;Ljava/util/List;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Le7/j;->C()LR6/m;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    instance-of v3, v1, LR6/e;

    .line 46
    .line 47
    if-eqz v3, :cond_0

    .line 48
    .line 49
    move-object v2, v1

    .line 50
    check-cast v2, LR6/e;

    .line 51
    .line 52
    :cond_0
    if-eqz v2, :cond_1

    .line 53
    .line 54
    iget-object v1, p0, Le7/j;->b:Ld7/g;

    .line 55
    .line 56
    invoke-virtual {v1}, Ld7/g;->a()Ld7/b;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v3}, Ld7/b;->w()Lz7/f;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    iget-object v4, v0, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v4, LU6/C;

    .line 67
    .line 68
    invoke-interface {v3, v1, v2, v4}, Lz7/f;->a(Ld7/g;LR6/e;LU6/C;)LU6/C;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iput-object v1, v0, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 73
    .line 74
    :cond_1
    iget-object v1, v0, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 75
    .line 76
    move-object v2, v1

    .line 77
    check-cast v2, LR6/l0;

    .line 78
    .line 79
    check-cast v1, LU6/C;

    .line 80
    .line 81
    invoke-virtual {v1}, LU6/M;->getType()LI7/G;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-static {v2, v1}, Lu7/f;->K(LR6/l0;LI7/G;)Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-eqz v1, :cond_2

    .line 90
    .line 91
    iget-object v1, v0, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v1, LU6/C;

    .line 94
    .line 95
    new-instance v2, Le7/j$l;

    .line 96
    .line 97
    invoke-direct {v2, p0, p1, v0}, Le7/j$l;-><init>(Le7/j;Lh7/n;Lkotlin/jvm/internal/F;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, v2}, LU6/N;->I0(LB6/a;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    iget-object v1, p0, Le7/j;->b:Ld7/g;

    .line 104
    .line 105
    invoke-virtual {v1}, Ld7/g;->a()Ld7/b;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v1}, Ld7/b;->h()Lb7/g;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    iget-object v2, v0, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v2, LR6/V;

    .line 116
    .line 117
    invoke-interface {v1, p1, v2}, Lb7/g;->b(Lh7/n;LR6/V;)V

    .line 118
    .line 119
    .line 120
    iget-object p1, v0, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast p1, LR6/V;

    .line 123
    .line 124
    return-object p1
.end method

.method public final K(Ld7/g;LR6/y;Ljava/util/List;)Le7/j$b;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld7/g;",
            "LR6/y;",
            "Ljava/util/List<",
            "+",
            "Lh7/B;",
            ">;)",
            "Le7/j$b;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "c"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "function"

    .line 9
    .line 10
    move-object/from16 v14, p2

    .line 11
    .line 12
    invoke-static {v14, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "jValueParameters"

    .line 16
    .line 17
    move-object/from16 v15, p3

    .line 18
    .line 19
    invoke-static {v15, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static/range {p3 .. p3}, Ln6/q;->g1(Ljava/lang/Iterable;)Ljava/lang/Iterable;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v13, Ljava/util/ArrayList;

    .line 27
    .line 28
    const/16 v2, 0xa

    .line 29
    .line 30
    invoke-static {v1, v2}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-direct {v13, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const/4 v2, 0x0

    .line 42
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_6

    .line 47
    .line 48
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    check-cast v3, Ln6/F;

    .line 53
    .line 54
    invoke-virtual {v3}, Ln6/F;->a()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    invoke-virtual {v3}, Ln6/F;->b()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, Lh7/B;

    .line 63
    .line 64
    invoke-static {v0, v3}, Ld7/e;->a(Ld7/g;Lh7/d;)LS6/g;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    sget-object v7, LI7/s0;->COMMON:LI7/s0;

    .line 69
    .line 70
    const/4 v11, 0x7

    .line 71
    const/4 v12, 0x0

    .line 72
    const/4 v8, 0x0

    .line 73
    const/4 v9, 0x0

    .line 74
    const/4 v10, 0x0

    .line 75
    invoke-static/range {v7 .. v12}, Lf7/b;->b(LI7/s0;ZZLR6/g0;ILjava/lang/Object;)Lf7/a;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-interface {v3}, Lh7/B;->h()Z

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    const/4 v8, 0x0

    .line 84
    const/4 v9, 0x1

    .line 85
    if-eqz v7, :cond_2

    .line 86
    .line 87
    invoke-interface {v3}, Lh7/B;->getType()Lh7/x;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    instance-of v10, v7, Lh7/f;

    .line 92
    .line 93
    if-eqz v10, :cond_0

    .line 94
    .line 95
    move-object v8, v7

    .line 96
    check-cast v8, Lh7/f;

    .line 97
    .line 98
    :cond_0
    if-eqz v8, :cond_1

    .line 99
    .line 100
    invoke-virtual/range {p1 .. p1}, Ld7/g;->g()Lf7/d;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    invoke-virtual {v7, v8, v4, v9}, Lf7/d;->k(Lh7/f;Lf7/a;Z)LI7/G;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-virtual/range {p1 .. p1}, Ld7/g;->d()LR6/H;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    invoke-interface {v7}, LR6/H;->n()LO6/h;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    invoke-virtual {v7, v4}, LO6/h;->k(LI7/G;)LI7/G;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    invoke-static {v4, v7}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    goto :goto_1

    .line 125
    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 126
    .line 127
    new-instance v1, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    const-string v2, "Vararg parameter should be an array: "

    .line 133
    .line 134
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    throw v0

    .line 148
    :cond_2
    invoke-virtual/range {p1 .. p1}, Ld7/g;->g()Lf7/d;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    invoke-interface {v3}, Lh7/B;->getType()Lh7/x;

    .line 153
    .line 154
    .line 155
    move-result-object v10

    .line 156
    invoke-virtual {v7, v10, v4}, Lf7/d;->o(Lh7/x;Lf7/a;)LI7/G;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    invoke-static {v4, v8}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    :goto_1
    invoke-virtual {v4}, Lm6/n;->a()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    move-object v8, v7

    .line 169
    check-cast v8, LI7/G;

    .line 170
    .line 171
    invoke-virtual {v4}, Lm6/n;->b()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    move-object v12, v4

    .line 176
    check-cast v12, LI7/G;

    .line 177
    .line 178
    invoke-interface/range {p2 .. p2}, LR6/J;->getName()Lq7/f;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    invoke-virtual {v4}, Lq7/f;->e()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    const-string v7, "equals"

    .line 187
    .line 188
    invoke-static {v4, v7}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v4

    .line 192
    if-eqz v4, :cond_4

    .line 193
    .line 194
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    .line 195
    .line 196
    .line 197
    move-result v4

    .line 198
    if-ne v4, v9, :cond_4

    .line 199
    .line 200
    invoke-virtual/range {p1 .. p1}, Ld7/g;->d()LR6/H;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    invoke-interface {v4}, LR6/H;->n()LO6/h;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    invoke-virtual {v4}, LO6/h;->I()LI7/O;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    invoke-static {v4, v8}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    if-eqz v4, :cond_4

    .line 217
    .line 218
    const-string v4, "other"

    .line 219
    .line 220
    invoke-static {v4}, Lq7/f;->j(Ljava/lang/String;)Lq7/f;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    :cond_3
    :goto_2
    move/from16 v16, v2

    .line 225
    .line 226
    move-object v7, v4

    .line 227
    goto :goto_3

    .line 228
    :cond_4
    invoke-interface {v3}, Lh7/B;->getName()Lq7/f;

    .line 229
    .line 230
    .line 231
    move-result-object v4

    .line 232
    if-nez v4, :cond_5

    .line 233
    .line 234
    move v2, v9

    .line 235
    :cond_5
    if-nez v4, :cond_3

    .line 236
    .line 237
    new-instance v4, Ljava/lang/StringBuilder;

    .line 238
    .line 239
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 240
    .line 241
    .line 242
    const/16 v7, 0x70

    .line 243
    .line 244
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    invoke-static {v4}, Lq7/f;->j(Ljava/lang/String;)Lq7/f;

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    const-string v7, "identifier(...)"

    .line 259
    .line 260
    invoke-static {v4, v7}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    goto :goto_2

    .line 264
    :goto_3
    invoke-static {v7}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    new-instance v11, LU6/L;

    .line 268
    .line 269
    invoke-virtual/range {p1 .. p1}, Ld7/g;->a()Ld7/b;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    invoke-virtual {v2}, Ld7/b;->t()Lg7/b;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    invoke-interface {v2, v3}, Lg7/b;->a(Lh7/l;)Lg7/a;

    .line 278
    .line 279
    .line 280
    move-result-object v17

    .line 281
    const/4 v4, 0x0

    .line 282
    const/4 v9, 0x0

    .line 283
    const/4 v10, 0x0

    .line 284
    const/16 v18, 0x0

    .line 285
    .line 286
    move-object v2, v11

    .line 287
    move-object/from16 v3, p2

    .line 288
    .line 289
    move-object/from16 v19, v11

    .line 290
    .line 291
    move/from16 v11, v18

    .line 292
    .line 293
    move-object v0, v13

    .line 294
    move-object/from16 v13, v17

    .line 295
    .line 296
    invoke-direct/range {v2 .. v13}, LU6/L;-><init>(LR6/a;LR6/k0;ILS6/g;Lq7/f;LI7/G;ZZZLI7/G;LR6/b0;)V

    .line 297
    .line 298
    .line 299
    move-object/from16 v2, v19

    .line 300
    .line 301
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-object v13, v0

    .line 305
    move/from16 v2, v16

    .line 306
    .line 307
    move-object/from16 v0, p1

    .line 308
    .line 309
    goto/16 :goto_0

    .line 310
    .line 311
    :cond_6
    move-object v0, v13

    .line 312
    invoke-static {v0}, Ln6/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    new-instance v1, Le7/j$b;

    .line 317
    .line 318
    invoke-direct {v1, v0, v2}, Le7/j$b;-><init>(Ljava/util/List;Z)V

    .line 319
    .line 320
    .line 321
    return-object v1
.end method

.method public final L(Ljava/util/Set;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "LR6/a0;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    move-object v3, v2

    .line 21
    check-cast v3, LR6/a0;

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    const/4 v5, 0x0

    .line 25
    const/4 v6, 0x0

    .line 26
    invoke-static {v3, v6, v6, v4, v5}, Lj7/y;->c(LR6/y;ZZILjava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    if-nez v4, :cond_0

    .line 35
    .line 36
    new-instance v4, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    :cond_0
    check-cast v4, Ljava/util/List;

    .line 45
    .line 46
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_3

    .line 63
    .line 64
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Ljava/util/List;

    .line 69
    .line 70
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    const/4 v3, 0x1

    .line 75
    if-eq v2, v3, :cond_2

    .line 76
    .line 77
    sget-object v2, Le7/j$m;->e:Le7/j$m;

    .line 78
    .line 79
    invoke-static {v1, v2}, Lu7/n;->a(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-interface {p1, v1}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    .line 84
    .line 85
    .line 86
    invoke-interface {p1, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    return-void
.end method

.method public a(Lq7/f;LZ6/b;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/f;",
            "LZ6/b;",
            ")",
            "Ljava/util/Collection<",
            "LR6/a0;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "location"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Le7/j;->b()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_0
    iget-object p2, p0, Le7/j;->h:LH7/g;

    .line 27
    .line 28
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Ljava/util/Collection;

    .line 33
    .line 34
    return-object p1
.end method

.method public b()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lq7/f;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Le7/j;->A()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c(Lq7/f;LZ6/b;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/f;",
            "LZ6/b;",
            ")",
            "Ljava/util/Collection<",
            "LR6/V;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "location"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Le7/j;->d()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_0
    iget-object p2, p0, Le7/j;->l:LH7/g;

    .line 27
    .line 28
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Ljava/util/Collection;

    .line 33
    .line 34
    return-object p1
.end method

.method public d()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lq7/f;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Le7/j;->D()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public f()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lq7/f;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Le7/j;->x()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public g(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB7/d;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lq7/f;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/Collection<",
            "LR6/m;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "nameFilter"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Le7/j;->d:LH7/i;

    .line 12
    .line 13
    invoke-interface {p1}, LB6/a;->invoke()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Ljava/util/Collection;

    .line 18
    .line 19
    return-object p1
.end method

.method public abstract l(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB7/d;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lq7/f;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/Set<",
            "Lq7/f;",
            ">;"
        }
    .end annotation
.end method

.method public final m(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB7/d;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lq7/f;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/List<",
            "LR6/m;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "kindFilter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameFilter"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LZ6/d;->WHEN_GET_ALL_DESCRIPTORS:LZ6/d;

    .line 12
    .line 13
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 16
    .line 17
    .line 18
    sget-object v2, LB7/d;->c:LB7/d$a;

    .line 19
    .line 20
    invoke-virtual {v2}, LB7/d$a;->c()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-virtual {p1, v2}, LB7/d;->a(I)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, p1, p2}, Le7/j;->l(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Lq7/f;

    .line 49
    .line 50
    invoke-interface {p2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_0

    .line 61
    .line 62
    invoke-virtual {p0, v3, v0}, LB7/i;->e(Lq7/f;LZ6/b;)LR6/h;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-static {v1, v3}, LS7/a;->a(Ljava/util/Collection;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    sget-object v2, LB7/d;->c:LB7/d$a;

    .line 71
    .line 72
    invoke-virtual {v2}, LB7/d$a;->d()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    invoke-virtual {p1, v2}, LB7/d;->a(I)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_3

    .line 81
    .line 82
    invoke-virtual {p1}, LB7/d;->l()Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    sget-object v3, LB7/c$a;->a:LB7/c$a;

    .line 87
    .line 88
    invoke-interface {v2, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-nez v2, :cond_3

    .line 93
    .line 94
    invoke-virtual {p0, p1, p2}, Le7/j;->n(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    :cond_2
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-eqz v3, :cond_3

    .line 107
    .line 108
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    check-cast v3, Lq7/f;

    .line 113
    .line 114
    invoke-interface {p2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    check-cast v4, Ljava/lang/Boolean;

    .line 119
    .line 120
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    if-eqz v4, :cond_2

    .line 125
    .line 126
    invoke-virtual {p0, v3, v0}, Le7/j;->a(Lq7/f;LZ6/b;)Ljava/util/Collection;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {v1, v3}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_3
    sget-object v2, LB7/d;->c:LB7/d$a;

    .line 135
    .line 136
    invoke-virtual {v2}, LB7/d$a;->i()I

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    invoke-virtual {p1, v2}, LB7/d;->a(I)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-eqz v2, :cond_5

    .line 145
    .line 146
    invoke-virtual {p1}, LB7/d;->l()Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    sget-object v3, LB7/c$a;->a:LB7/c$a;

    .line 151
    .line 152
    invoke-interface {v2, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    if-nez v2, :cond_5

    .line 157
    .line 158
    invoke-virtual {p0, p1, p2}, Le7/j;->t(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    :cond_4
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-eqz v2, :cond_5

    .line 171
    .line 172
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    check-cast v2, Lq7/f;

    .line 177
    .line 178
    invoke-interface {p2, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    check-cast v3, Ljava/lang/Boolean;

    .line 183
    .line 184
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 185
    .line 186
    .line 187
    move-result v3

    .line 188
    if-eqz v3, :cond_4

    .line 189
    .line 190
    invoke-virtual {p0, v2, v0}, Le7/j;->c(Lq7/f;LZ6/b;)Ljava/util/Collection;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-virtual {v1, v2}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 195
    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_5
    invoke-static {v1}, Ln6/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    return-object p1
.end method

.method public abstract n(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB7/d;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lq7/f;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/Set<",
            "Lq7/f;",
            ">;"
        }
    .end annotation
.end method

.method public o(Ljava/util/Collection;Lq7/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "LR6/a0;",
            ">;",
            "Lq7/f;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "name"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public abstract p()Le7/b;
.end method

.method public final q(Lh7/r;Ld7/g;)LI7/G;
    .locals 7

    .line 1
    const-string v0, "method"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "c"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Lh7/q;->P()Lh7/g;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lh7/g;->t()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    sget-object v1, LI7/s0;->COMMON:LI7/s0;

    .line 20
    .line 21
    const/4 v5, 0x6

    .line 22
    const/4 v6, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-static/range {v1 .. v6}, Lf7/b;->b(LI7/s0;ZZLR6/g0;ILjava/lang/Object;)Lf7/a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p2}, Ld7/g;->g()Lf7/d;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-interface {p1}, Lh7/r;->getReturnType()Lh7/x;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p2, p1, v0}, Lf7/d;->o(Lh7/x;Lf7/a;)LI7/G;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1
.end method

.method public abstract r(Ljava/util/Collection;Lq7/f;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "LR6/a0;",
            ">;",
            "Lq7/f;",
            ")V"
        }
    .end annotation
.end method

.method public abstract s(Lq7/f;Ljava/util/Collection;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/f;",
            "Ljava/util/Collection<",
            "LR6/V;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract t(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB7/d;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lq7/f;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/Set<",
            "Lq7/f;",
            ">;"
        }
    .end annotation
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Lazy scope for "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Le7/j;->C()LR6/m;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final u(Lh7/n;)LU6/C;
    .locals 9

    .line 1
    invoke-interface {p1}, Lh7/s;->isFinal()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    xor-int/lit8 v5, v0, 0x1

    .line 6
    .line 7
    iget-object v0, p0, Le7/j;->b:Ld7/g;

    .line 8
    .line 9
    invoke-static {v0, p1}, Ld7/e;->a(Ld7/g;Lh7/d;)LS6/g;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0}, Le7/j;->C()LR6/m;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v3, LR6/E;->FINAL:LR6/E;

    .line 18
    .line 19
    invoke-interface {p1}, Lh7/s;->getVisibility()LR6/o0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, La7/J;->d(LR6/o0;)LR6/u;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-interface {p1}, Lh7/t;->getName()Lq7/f;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    iget-object v0, p0, Le7/j;->b:Ld7/g;

    .line 32
    .line 33
    invoke-virtual {v0}, Ld7/g;->a()Ld7/b;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Ld7/b;->t()Lg7/b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-interface {v0, p1}, Lg7/b;->a(Lh7/l;)Lg7/a;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    invoke-virtual {p0, p1}, Le7/j;->F(Lh7/n;)Z

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    invoke-static/range {v1 .. v8}, Lc7/f;->c1(LR6/m;LS6/g;LR6/E;LR6/u;ZLq7/f;LR6/b0;Z)Lc7/f;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string v0, "create(...)"

    .line 54
    .line 55
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-object p1
.end method

.method public final v()LH7/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LH7/i<",
            "Ljava/util/Collection<",
            "LR6/m;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/j;->d:LH7/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final w()Ld7/g;
    .locals 1

    .line 1
    iget-object v0, p0, Le7/j;->b:Ld7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public final x()Ljava/util/Set;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lq7/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/j;->k:LH7/i;

    .line 2
    .line 3
    sget-object v1, Le7/j;->m:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/Set;

    .line 13
    .line 14
    return-object v0
.end method

.method public final y()LH7/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LH7/i<",
            "Le7/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/j;->e:LH7/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract z()LR6/Y;
.end method
