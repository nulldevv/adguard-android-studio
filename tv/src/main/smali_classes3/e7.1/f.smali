.class public final Le7/f;
.super LU6/g;
.source "LazyJavaClassDescriptor.kt"

# interfaces
.implements Lc7/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le7/f$a;,
        Le7/f$b;
    }
.end annotation


# static fields
.field public static final F:Le7/f$a;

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
.field public final A:LR6/Z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LR6/Z<",
            "Le7/g;",
            ">;"
        }
    .end annotation
.end field

.field public final B:LB7/f;

.field public final C:Le7/l;

.field public final D:LS6/g;

.field public final E:LH7/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/i<",
            "Ljava/util/List<",
            "LR6/g0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final p:Ld7/g;

.field public final q:Lh7/g;

.field public final r:LR6/e;

.field public final s:Ld7/g;

.field public final t:Lm6/g;

.field public final u:LR6/f;

.field public final v:LR6/E;

.field public final w:LR6/o0;

.field public final x:Z

.field public final y:Le7/f$b;

.field public final z:Le7/g;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Le7/f$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Le7/f$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Le7/f;->F:Le7/f$a;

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
    invoke-static {v0}, Ln6/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Le7/f;->G:Ljava/util/Set;

    .line 32
    .line 33
    return-void
.end method

.method public constructor <init>(Ld7/g;LR6/m;Lh7/g;LR6/e;)V
    .locals 12

    move-object v8, p0

    move-object v6, p1

    move-object v9, p3

    move-object/from16 v7, p4

    const-string v0, "outerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "containingDeclaration"

    move-object v2, p2

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jClass"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Ld7/g;->e()LH7/n;

    move-result-object v1

    invoke-interface {p3}, Lh7/t;->getName()Lq7/f;

    move-result-object v3

    .line 3
    invoke-virtual {p1}, Ld7/g;->a()Ld7/b;

    move-result-object v0

    invoke-virtual {v0}, Ld7/b;->t()Lg7/b;

    move-result-object v0

    invoke-interface {v0, p3}, Lg7/b;->a(Lh7/l;)Lg7/a;

    move-result-object v4

    const/4 v5, 0x0

    move-object v0, p0

    .line 4
    invoke-direct/range {v0 .. v5}, LU6/g;-><init>(LH7/n;LR6/m;Lq7/f;LR6/b0;Z)V

    .line 5
    iput-object v6, v8, Le7/f;->p:Ld7/g;

    .line 6
    iput-object v9, v8, Le7/f;->q:Lh7/g;

    .line 7
    iput-object v7, v8, Le7/f;->r:LR6/e;

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p1

    move-object v1, p0

    move-object v2, p3

    .line 8
    invoke-static/range {v0 .. v5}, Ld7/a;->d(Ld7/g;LR6/g;Lh7/z;IILjava/lang/Object;)Ld7/g;

    move-result-object v10

    iput-object v10, v8, Le7/f;->s:Ld7/g;

    .line 9
    invoke-virtual {v10}, Ld7/g;->a()Ld7/b;

    move-result-object v0

    invoke-virtual {v0}, Ld7/b;->h()Lb7/g;

    move-result-object v0

    invoke-interface {v0, p3, p0}, Lb7/g;->e(Lh7/g;LR6/e;)V

    .line 10
    invoke-interface {p3}, Lh7/g;->I()Lh7/D;

    .line 11
    new-instance v0, Le7/f$e;

    invoke-direct {v0, p0}, Le7/f$e;-><init>(Le7/f;)V

    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    move-result-object v0

    iput-object v0, v8, Le7/f;->t:Lm6/g;

    .line 12
    invoke-interface {p3}, Lh7/g;->t()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, LR6/f;->ANNOTATION_CLASS:LR6/f;

    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {p3}, Lh7/g;->H()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, LR6/f;->INTERFACE:LR6/f;

    goto :goto_0

    .line 14
    :cond_1
    invoke-interface {p3}, Lh7/g;->C()Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, LR6/f;->ENUM_CLASS:LR6/f;

    goto :goto_0

    .line 15
    :cond_2
    sget-object v0, LR6/f;->CLASS:LR6/f;

    .line 16
    :goto_0
    iput-object v0, v8, Le7/f;->u:LR6/f;

    .line 17
    invoke-interface {p3}, Lh7/g;->t()Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_6

    invoke-interface {p3}, Lh7/g;->C()Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_3

    .line 18
    :cond_3
    sget-object v0, LR6/E;->Companion:LR6/E$a;

    .line 19
    invoke-interface {p3}, Lh7/g;->c()Z

    move-result v3

    .line 20
    invoke-interface {p3}, Lh7/g;->c()Z

    move-result v4

    if-nez v4, :cond_5

    invoke-interface {p3}, Lh7/s;->isAbstract()Z

    move-result v4

    if-nez v4, :cond_5

    invoke-interface {p3}, Lh7/g;->H()Z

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
    invoke-interface {p3}, Lh7/s;->isFinal()Z

    move-result v5

    xor-int/2addr v5, v2

    .line 22
    invoke-virtual {v0, v3, v4, v5}, LR6/E$a;->a(ZZZ)LR6/E;

    move-result-object v0

    goto :goto_4

    .line 23
    :cond_6
    :goto_3
    sget-object v0, LR6/E;->FINAL:LR6/E;

    :goto_4
    iput-object v0, v8, Le7/f;->v:LR6/E;

    .line 24
    invoke-interface {p3}, Lh7/s;->getVisibility()LR6/o0;

    move-result-object v0

    iput-object v0, v8, Le7/f;->w:LR6/o0;

    .line 25
    invoke-interface {p3}, Lh7/g;->m()Lh7/g;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-interface {p3}, Lh7/s;->l()Z

    move-result v0

    if-nez v0, :cond_7

    move v0, v2

    goto :goto_5

    :cond_7
    move v0, v1

    :goto_5
    iput-boolean v0, v8, Le7/f;->x:Z

    .line 26
    new-instance v0, Le7/f$b;

    invoke-direct {v0, p0}, Le7/f$b;-><init>(Le7/f;)V

    iput-object v0, v8, Le7/f;->y:Le7/f$b;

    .line 27
    new-instance v11, Le7/g;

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

    invoke-direct/range {v0 .. v7}, Le7/g;-><init>(Ld7/g;LR6/e;Lh7/g;ZLe7/g;ILkotlin/jvm/internal/h;)V

    iput-object v11, v8, Le7/f;->z:Le7/g;

    .line 28
    sget-object v0, LR6/Z;->e:LR6/Z$a;

    invoke-virtual {v10}, Ld7/g;->e()LH7/n;

    move-result-object v1

    invoke-virtual {v10}, Ld7/g;->a()Ld7/b;

    move-result-object v2

    invoke-virtual {v2}, Ld7/b;->k()LJ7/l;

    move-result-object v2

    invoke-interface {v2}, LJ7/l;->d()LJ7/g;

    move-result-object v2

    new-instance v3, Le7/f$f;

    invoke-direct {v3, p0}, Le7/f$f;-><init>(Le7/f;)V

    invoke-virtual {v0, p0, v1, v2, v3}, LR6/Z$a;->a(LR6/e;LH7/n;LJ7/g;Lkotlin/jvm/functions/Function1;)LR6/Z;

    move-result-object v0

    iput-object v0, v8, Le7/f;->A:LR6/Z;

    .line 29
    new-instance v0, LB7/f;

    invoke-direct {v0, v11}, LB7/f;-><init>(LB7/h;)V

    iput-object v0, v8, Le7/f;->B:LB7/f;

    .line 30
    new-instance v0, Le7/l;

    invoke-direct {v0, v10, p3, p0}, Le7/l;-><init>(Ld7/g;Lh7/g;Lc7/c;)V

    iput-object v0, v8, Le7/f;->C:Le7/l;

    .line 31
    invoke-static {v10, p3}, Ld7/e;->a(Ld7/g;Lh7/d;)LS6/g;

    move-result-object v0

    iput-object v0, v8, Le7/f;->D:LS6/g;

    .line 32
    invoke-virtual {v10}, Ld7/g;->e()LH7/n;

    move-result-object v0

    new-instance v1, Le7/f$c;

    invoke-direct {v1, p0}, Le7/f$c;-><init>(Le7/f;)V

    invoke-interface {v0, v1}, LH7/n;->a(LB6/a;)LH7/i;

    move-result-object v0

    iput-object v0, v8, Le7/f;->E:LH7/i;

    return-void
.end method

.method public synthetic constructor <init>(Ld7/g;LR6/m;Lh7/g;LR6/e;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Le7/f;-><init>(Ld7/g;LR6/m;Lh7/g;LR6/e;)V

    return-void
.end method

.method public static final synthetic H0(Le7/f;)LR6/e;
    .locals 0

    .line 1
    iget-object p0, p0, Le7/f;->r:LR6/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic I0(Le7/f;)Ld7/g;
    .locals 0

    .line 1
    iget-object p0, p0, Le7/f;->s:Ld7/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic J0(Le7/f;)Le7/g;
    .locals 0

    .line 1
    iget-object p0, p0, Le7/f;->z:Le7/g;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public bridge synthetic B0()LB7/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, Le7/f;->P0()Le7/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public C0()Z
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

.method public G()Z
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
    iget-boolean v0, p0, Le7/f;->x:Z

    .line 2
    .line 3
    return v0
.end method

.method public final K0(Lb7/g;LR6/e;)Le7/f;
    .locals 3

    .line 1
    const-string v0, "javaResolverCache"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Le7/f;

    .line 7
    .line 8
    iget-object v1, p0, Le7/f;->s:Ld7/g;

    .line 9
    .line 10
    invoke-virtual {v1}, Ld7/g;->a()Ld7/b;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2, p1}, Ld7/b;->x(Lb7/g;)Ld7/b;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {v1, p1}, Ld7/a;->i(Ld7/g;Ld7/b;)Ld7/g;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0}, LU6/g;->b()LR6/m;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "getContainingDeclaration(...)"

    .line 27
    .line 28
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, Le7/f;->q:Lh7/g;

    .line 32
    .line 33
    invoke-direct {v0, p1, v1, v2, p2}, Le7/f;-><init>(Ld7/g;LR6/m;Lh7/g;LR6/e;)V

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
            "LR6/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/f;->z:Le7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Le7/g;->x0()LH7/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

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

.method public final M0()Lh7/g;
    .locals 1

    .line 1
    iget-object v0, p0, Le7/f;->q:Lh7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public final N0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lh7/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/f;->t:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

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

.method public O()LR6/d;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final O0()Ld7/g;
    .locals 1

    .line 1
    iget-object v0, p0, Le7/f;->p:Ld7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public P()LB7/h;
    .locals 1

    .line 1
    iget-object v0, p0, Le7/f;->C:Le7/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public P0()Le7/g;
    .locals 2

    .line 1
    invoke-super {p0}, LU6/a;->B0()LB7/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Le7/g;

    .line 11
    .line 12
    return-object v0
.end method

.method public Q0(LJ7/g;)Le7/g;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Le7/f;->A:LR6/Z;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LR6/Z;->c(LJ7/g;)LB7/h;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Le7/g;

    .line 13
    .line 14
    return-object p1
.end method

.method public R()LR6/e;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public bridge synthetic g()Ljava/util/Collection;
    .locals 1

    .line 1
    invoke-virtual {p0}, Le7/f;->L0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getAnnotations()LS6/g;
    .locals 1

    .line 1
    iget-object v0, p0, Le7/f;->D:LS6/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVisibility()LR6/u;
    .locals 2

    .line 1
    iget-object v0, p0, Le7/f;->w:LR6/o0;

    .line 2
    .line 3
    sget-object v1, LR6/t;->a:LR6/u;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Le7/f;->q:Lh7/g;

    .line 12
    .line 13
    invoke-interface {v0}, Lh7/g;->m()Lh7/g;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    sget-object v0, La7/s;->a:LR6/u;

    .line 20
    .line 21
    invoke-static {v0}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Le7/f;->w:LR6/o0;

    .line 26
    .line 27
    invoke-static {v0}, La7/J;->d(LR6/o0;)LR6/u;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :goto_0
    return-object v0
.end method

.method public h()LI7/h0;
    .locals 1

    .line 1
    iget-object v0, p0, Le7/f;->y:Le7/f$b;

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

.method public j()LR6/f;
    .locals 1

    .line 1
    iget-object v0, p0, Le7/f;->u:LR6/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()LR6/E;
    .locals 1

    .line 1
    iget-object v0, p0, Le7/f;->v:LR6/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Ljava/util/Collection;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LR6/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/f;->v:LR6/E;

    .line 2
    .line 3
    sget-object v1, LR6/E;->SEALED:LR6/E;

    .line 4
    .line 5
    if-ne v0, v1, :cond_3

    .line 6
    .line 7
    sget-object v2, LI7/s0;->COMMON:LI7/s0;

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
    invoke-static/range {v2 .. v7}, Lf7/b;->b(LI7/s0;ZZLR6/g0;ILjava/lang/Object;)Lf7/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Le7/f;->q:Lh7/g;

    .line 19
    .line 20
    invoke-interface {v1}, Lh7/g;->N()Ljava/util/Collection;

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
    check-cast v3, Lh7/j;

    .line 44
    .line 45
    iget-object v4, p0, Le7/f;->s:Ld7/g;

    .line 46
    .line 47
    invoke-virtual {v4}, Ld7/g;->g()Lf7/d;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v4, v3, v0}, Lf7/d;->o(Lh7/x;Lf7/a;)LI7/G;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3}, LI7/G;->J0()LI7/h0;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-interface {v3}, LI7/h0;->q()LR6/h;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    instance-of v4, v3, LR6/e;

    .line 64
    .line 65
    if-eqz v4, :cond_1

    .line 66
    .line 67
    check-cast v3, LR6/e;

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
    new-instance v0, Le7/f$d;

    .line 78
    .line 79
    invoke-direct {v0}, Le7/f$d;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-static {v2, v0}, Ln6/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    :goto_2
    return-object v0
.end method

.method public bridge synthetic n0(LJ7/g;)LB7/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Le7/f;->Q0(LJ7/g;)Le7/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public t()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/f;->E:LH7/i;

    .line 2
    .line 3
    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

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
    invoke-static {p0}, Ly7/c;->m(LR6/m;)Lq7/d;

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

.method public v()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public w0()LB7/h;
    .locals 1

    .line 1
    iget-object v0, p0, Le7/f;->B:LB7/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public x0()LR6/i0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LR6/i0<",
            "LI7/O;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public z()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
