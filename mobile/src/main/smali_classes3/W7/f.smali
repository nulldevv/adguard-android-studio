.class public final LW7/f;
.super LM7/g;
.source "LazyJavaClassDescriptor.kt"

# interfaces
.implements LU7/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW7/f$a;,
        LW7/f$b;
    }
.end annotation


# static fields
.field public static final F:LW7/f$a;

.field public static final G:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final A:LJ7/Z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ7/Z<",
            "LW7/g;",
            ">;"
        }
    .end annotation
.end field

.field public final B:Lt8/f;

.field public final C:LW7/l;

.field public final D:LK7/g;

.field public final E:Lz8/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz8/i<",
            "Ljava/util/List<",
            "LJ7/g0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final p:LV7/g;

.field public final q:LZ7/g;

.field public final r:LJ7/e;

.field public final s:LV7/g;

.field public final t:Le7/g;

.field public final u:LJ7/f;

.field public final v:LJ7/E;

.field public final w:LJ7/o0;

.field public final x:Z

.field public final y:LW7/f$b;

.field public final z:LW7/g;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, LW7/f$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LW7/f$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LW7/f;->F:LW7/f$a;

    .line 8
    .line 9
    const-string v7, "notifyAll"

    .line 10
    .line 11
    const-string v8, "toString"

    .line 12
    .line 13
    const-string v2, "equals"

    .line 14
    .line 15
    const-string v3, "hashCode"

    .line 16
    .line 17
    const-string v4, "getClass"

    .line 18
    .line 19
    const-string v5, "wait"

    .line 20
    .line 21
    const-string v6, "notify"

    .line 22
    .line 23
    filled-new-array/range {v2 .. v8}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, LW7/f;->G:Ljava/util/Set;

    .line 32
    .line 33
    return-void
.end method

.method public constructor <init>(LV7/g;LJ7/m;LZ7/g;LJ7/e;)V
    .locals 12

    move-object v8, p0

    move-object v6, p1

    move-object v9, p3

    move-object/from16 v7, p4

    const-string v0, "outerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "containingDeclaration"

    move-object v2, p2

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jClass"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, LV7/g;->e()Lz8/n;

    move-result-object v1

    invoke-interface {p3}, LZ7/t;->getName()Li8/f;

    move-result-object v3

    .line 3
    invoke-virtual {p1}, LV7/g;->a()LV7/b;

    move-result-object v0

    invoke-virtual {v0}, LV7/b;->t()LY7/b;

    move-result-object v0

    invoke-interface {v0, p3}, LY7/b;->a(LZ7/l;)LY7/a;

    move-result-object v4

    const/4 v5, 0x0

    move-object v0, p0

    .line 4
    invoke-direct/range {v0 .. v5}, LM7/g;-><init>(Lz8/n;LJ7/m;Li8/f;LJ7/b0;Z)V

    .line 5
    iput-object v6, v8, LW7/f;->p:LV7/g;

    .line 6
    iput-object v9, v8, LW7/f;->q:LZ7/g;

    .line 7
    iput-object v7, v8, LW7/f;->r:LJ7/e;

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p1

    move-object v1, p0

    move-object v2, p3

    .line 8
    invoke-static/range {v0 .. v5}, LV7/a;->d(LV7/g;LJ7/g;LZ7/z;IILjava/lang/Object;)LV7/g;

    move-result-object v10

    iput-object v10, v8, LW7/f;->s:LV7/g;

    .line 9
    invoke-virtual {v10}, LV7/g;->a()LV7/b;

    move-result-object v0

    invoke-virtual {v0}, LV7/b;->h()LT7/g;

    move-result-object v0

    invoke-interface {v0, p3, p0}, LT7/g;->c(LZ7/g;LJ7/e;)V

    .line 10
    invoke-interface {p3}, LZ7/g;->I()LZ7/D;

    .line 11
    new-instance v0, LW7/f$e;

    invoke-direct {v0, p0}, LW7/f$e;-><init>(LW7/f;)V

    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    move-result-object v0

    iput-object v0, v8, LW7/f;->t:Le7/g;

    .line 12
    invoke-interface {p3}, LZ7/g;->t()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, LJ7/f;->ANNOTATION_CLASS:LJ7/f;

    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {p3}, LZ7/g;->H()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, LJ7/f;->INTERFACE:LJ7/f;

    goto :goto_0

    .line 14
    :cond_1
    invoke-interface {p3}, LZ7/g;->C()Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, LJ7/f;->ENUM_CLASS:LJ7/f;

    goto :goto_0

    .line 15
    :cond_2
    sget-object v0, LJ7/f;->CLASS:LJ7/f;

    .line 16
    :goto_0
    iput-object v0, v8, LW7/f;->u:LJ7/f;

    .line 17
    invoke-interface {p3}, LZ7/g;->t()Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_6

    invoke-interface {p3}, LZ7/g;->C()Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_3

    .line 18
    :cond_3
    sget-object v0, LJ7/E;->Companion:LJ7/E$a;

    .line 19
    invoke-interface {p3}, LZ7/g;->c()Z

    move-result v3

    .line 20
    invoke-interface {p3}, LZ7/g;->c()Z

    move-result v4

    if-nez v4, :cond_5

    invoke-interface {p3}, LZ7/s;->isAbstract()Z

    move-result v4

    if-nez v4, :cond_5

    invoke-interface {p3}, LZ7/g;->H()Z

    move-result v4

    if-eqz v4, :cond_4

    goto :goto_1

    :cond_4
    move v4, v1

    goto :goto_2

    :cond_5
    :goto_1
    move v4, v2

    .line 21
    :goto_2
    invoke-interface {p3}, LZ7/s;->isFinal()Z

    move-result v5

    xor-int/2addr v5, v2

    .line 22
    invoke-virtual {v0, v3, v4, v5}, LJ7/E$a;->a(ZZZ)LJ7/E;

    move-result-object v0

    goto :goto_4

    .line 23
    :cond_6
    :goto_3
    sget-object v0, LJ7/E;->FINAL:LJ7/E;

    :goto_4
    iput-object v0, v8, LW7/f;->v:LJ7/E;

    .line 24
    invoke-interface {p3}, LZ7/s;->getVisibility()LJ7/o0;

    move-result-object v0

    iput-object v0, v8, LW7/f;->w:LJ7/o0;

    .line 25
    invoke-interface {p3}, LZ7/g;->m()LZ7/g;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-interface {p3}, LZ7/s;->l()Z

    move-result v0

    if-nez v0, :cond_7

    move v0, v2

    goto :goto_5

    :cond_7
    move v0, v1

    :goto_5
    iput-boolean v0, v8, LW7/f;->x:Z

    .line 26
    new-instance v0, LW7/f$b;

    invoke-direct {v0, p0}, LW7/f$b;-><init>(LW7/f;)V

    iput-object v0, v8, LW7/f;->y:LW7/f$b;

    .line 27
    new-instance v11, LW7/g;

    if-eqz v7, :cond_8

    move v4, v2

    goto :goto_6

    :cond_8
    move v4, v1

    :goto_6
    const/16 v6, 0x10

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v0, v11

    move-object v1, v10

    move-object v2, p0

    move-object v3, p3

    invoke-direct/range {v0 .. v7}, LW7/g;-><init>(LV7/g;LJ7/e;LZ7/g;ZLW7/g;ILkotlin/jvm/internal/h;)V

    iput-object v11, v8, LW7/f;->z:LW7/g;

    .line 28
    sget-object v0, LJ7/Z;->e:LJ7/Z$a;

    invoke-virtual {v10}, LV7/g;->e()Lz8/n;

    move-result-object v1

    invoke-virtual {v10}, LV7/g;->a()LV7/b;

    move-result-object v2

    invoke-virtual {v2}, LV7/b;->k()LB8/l;

    move-result-object v2

    invoke-interface {v2}, LB8/l;->d()LB8/g;

    move-result-object v2

    new-instance v3, LW7/f$f;

    invoke-direct {v3, p0}, LW7/f$f;-><init>(LW7/f;)V

    invoke-virtual {v0, p0, v1, v2, v3}, LJ7/Z$a;->a(LJ7/e;Lz8/n;LB8/g;Lkotlin/jvm/functions/Function1;)LJ7/Z;

    move-result-object v0

    iput-object v0, v8, LW7/f;->A:LJ7/Z;

    .line 29
    new-instance v0, Lt8/f;

    invoke-direct {v0, v11}, Lt8/f;-><init>(Lt8/h;)V

    iput-object v0, v8, LW7/f;->B:Lt8/f;

    .line 30
    new-instance v0, LW7/l;

    invoke-direct {v0, v10, p3, p0}, LW7/l;-><init>(LV7/g;LZ7/g;LU7/c;)V

    iput-object v0, v8, LW7/f;->C:LW7/l;

    .line 31
    invoke-static {v10, p3}, LV7/e;->a(LV7/g;LZ7/d;)LK7/g;

    move-result-object v0

    iput-object v0, v8, LW7/f;->D:LK7/g;

    .line 32
    invoke-virtual {v10}, LV7/g;->e()Lz8/n;

    move-result-object v0

    new-instance v1, LW7/f$c;

    invoke-direct {v1, p0}, LW7/f$c;-><init>(LW7/f;)V

    invoke-interface {v0, v1}, Lz8/n;->f(Lt7/a;)Lz8/i;

    move-result-object v0

    iput-object v0, v8, LW7/f;->E:Lz8/i;

    return-void
.end method

.method public synthetic constructor <init>(LV7/g;LJ7/m;LZ7/g;LJ7/e;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, LW7/f;-><init>(LV7/g;LJ7/m;LZ7/g;LJ7/e;)V

    return-void
.end method

.method public static final synthetic H0(LW7/f;)LJ7/e;
    .locals 0

    .line 1
    iget-object p0, p0, LW7/f;->r:LJ7/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic I0(LW7/f;)LV7/g;
    .locals 0

    .line 1
    iget-object p0, p0, LW7/f;->s:LV7/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic J0(LW7/f;)LW7/g;
    .locals 0

    .line 1
    iget-object p0, p0, LW7/f;->z:LW7/g;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public B()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public E0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public I()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public J()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public K()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LW7/f;->x:Z

    .line 2
    .line 3
    return v0
.end method

.method public final K0(LT7/g;LJ7/e;)LW7/f;
    .locals 3

    .line 1
    const-string v0, "javaResolverCache"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LW7/f;

    .line 7
    .line 8
    iget-object v1, p0, LW7/f;->s:LV7/g;

    .line 9
    .line 10
    invoke-virtual {v1}, LV7/g;->a()LV7/b;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2, p1}, LV7/b;->x(LT7/g;)LV7/b;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {v1, p1}, LV7/a;->i(LV7/g;LV7/b;)LV7/g;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0}, LM7/g;->b()LJ7/m;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "getContainingDeclaration(...)"

    .line 27
    .line 28
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, LW7/f;->q:LZ7/g;

    .line 32
    .line 33
    invoke-direct {v0, p1, v1, v2, p2}, LW7/f;-><init>(LV7/g;LJ7/m;LZ7/g;LJ7/e;)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public L0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW7/f;->z:LW7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LW7/g;->x0()Lz8/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/util/List;

    .line 12
    .line 13
    return-object v0
.end method

.method public final M0()LZ7/g;
    .locals 1

    .line 1
    iget-object v0, p0, LW7/f;->q:LZ7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public N()LJ7/d;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final N0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LZ7/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW7/f;->t:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 8
    .line 9
    return-object v0
.end method

.method public O()Lt8/h;
    .locals 1

    .line 1
    iget-object v0, p0, LW7/f;->C:LW7/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final O0()LV7/g;
    .locals 1

    .line 1
    iget-object v0, p0, LW7/f;->p:LV7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public P0()LW7/g;
    .locals 2

    .line 1
    invoke-super {p0}, LM7/a;->x0()Lt8/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, LW7/g;

    .line 11
    .line 12
    return-object v0
.end method

.method public Q()LJ7/e;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public Q0(LB8/g;)LW7/g;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LW7/f;->A:LJ7/Z;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LJ7/Z;->c(LB8/g;)Lt8/h;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, LW7/g;

    .line 13
    .line 14
    return-object p1
.end method

.method public bridge synthetic g()Ljava/util/Collection;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW7/f;->L0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getAnnotations()LK7/g;
    .locals 1

    .line 1
    iget-object v0, p0, LW7/f;->D:LK7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVisibility()LJ7/u;
    .locals 2

    .line 1
    iget-object v0, p0, LW7/f;->w:LJ7/o0;

    .line 2
    .line 3
    sget-object v1, LJ7/t;->a:LJ7/u;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LW7/f;->q:LZ7/g;

    .line 12
    .line 13
    invoke-interface {v0}, LZ7/g;->m()LZ7/g;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    sget-object v0, LS7/s;->a:LJ7/u;

    .line 20
    .line 21
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, LW7/f;->w:LJ7/o0;

    .line 26
    .line 27
    invoke-static {v0}, LS7/J;->d(LJ7/o0;)LJ7/u;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :goto_0
    return-object v0
.end method

.method public h()LA8/h0;
    .locals 1

    .line 1
    iget-object v0, p0, LW7/f;->y:LW7/f$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public isInline()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public j()LJ7/f;
    .locals 1

    .line 1
    iget-object v0, p0, LW7/f;->u:LJ7/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()LJ7/E;
    .locals 1

    .line 1
    iget-object v0, p0, LW7/f;->v:LJ7/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Ljava/util/Collection;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LJ7/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW7/f;->v:LJ7/E;

    .line 2
    .line 3
    sget-object v1, LJ7/E;->SEALED:LJ7/E;

    .line 4
    .line 5
    if-ne v0, v1, :cond_3

    .line 6
    .line 7
    sget-object v2, LA8/s0;->COMMON:LA8/s0;

    .line 8
    .line 9
    const/4 v6, 0x7

    .line 10
    const/4 v7, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    invoke-static/range {v2 .. v7}, LX7/b;->b(LA8/s0;ZZLJ7/g0;ILjava/lang/Object;)LX7/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, LW7/f;->q:LZ7/g;

    .line 19
    .line 20
    invoke-interface {v1}, LZ7/g;->N()Ljava/util/Collection;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, LZ7/j;

    .line 44
    .line 45
    iget-object v4, p0, LW7/f;->s:LV7/g;

    .line 46
    .line 47
    invoke-virtual {v4}, LV7/g;->g()LX7/d;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v4, v3, v0}, LX7/d;->o(LZ7/x;LX7/a;)LA8/G;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3}, LA8/G;->J0()LA8/h0;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-interface {v3}, LA8/h0;->r()LJ7/h;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    instance-of v4, v3, LJ7/e;

    .line 64
    .line 65
    if-eqz v4, :cond_1

    .line 66
    .line 67
    check-cast v3, LJ7/e;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    const/4 v3, 0x0

    .line 71
    :goto_1
    if-eqz v3, :cond_0

    .line 72
    .line 73
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    new-instance v0, LW7/f$d;

    .line 78
    .line 79
    invoke-direct {v0}, LW7/f$d;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-static {v2, v0}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    :goto_2
    return-object v0
.end method

.method public s0()Lt8/h;
    .locals 1

    .line 1
    iget-object v0, p0, LW7/f;->B:Lt8/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW7/f;->E:Lz8/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 8
    .line 9
    return-object v0
.end method

.method public t0()LJ7/i0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LJ7/i0<",
            "LA8/O;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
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
    const-string v1, "Lazy Java class "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lq8/c;->m(LJ7/m;)Li8/d;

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

.method public bridge synthetic u0(LB8/g;)Lt8/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LW7/f;->Q0(LB8/g;)LW7/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public w()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic x0()Lt8/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW7/f;->P0()LW7/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public y0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
