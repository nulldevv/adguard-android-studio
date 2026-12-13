.class public abstract LM7/d;
.super LM7/k;
.source "AbstractTypeAliasDescriptor.kt"

# interfaces
.implements LJ7/f0;


# static fields
.field public static final synthetic q:[LA7/k;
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
.field public final l:Lz8/n;

.field public final m:LJ7/u;

.field public final n:Lz8/i;

.field public o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "LJ7/g0;",
            ">;"
        }
    .end annotation
.end field

.field public final p:LM7/d$d;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    const-class v1, LM7/d;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "constructors"

    .line 10
    .line 11
    const-string v3, "getConstructors()Ljava/util/Collection;"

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
    sput-object v1, LM7/d;->q:[LA7/k;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Lz8/n;LJ7/m;LK7/g;Li8/f;LJ7/b0;LJ7/u;)V
    .locals 1

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containingDeclaration"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "annotations"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "name"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "sourceElement"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "visibilityImpl"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0, p2, p3, p4, p5}, LM7/k;-><init>(LJ7/m;LK7/g;Li8/f;LJ7/b0;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, LM7/d;->l:Lz8/n;

    .line 35
    .line 36
    iput-object p6, p0, LM7/d;->m:LJ7/u;

    .line 37
    .line 38
    new-instance p2, LM7/d$b;

    .line 39
    .line 40
    invoke-direct {p2, p0}, LM7/d$b;-><init>(LM7/d;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, p2}, Lz8/n;->f(Lt7/a;)Lz8/i;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, LM7/d;->n:Lz8/i;

    .line 48
    .line 49
    new-instance p1, LM7/d$d;

    .line 50
    .line 51
    invoke-direct {p1, p0}, LM7/d$d;-><init>(LM7/d;)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, LM7/d;->p:LM7/d$d;

    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public bridge synthetic A0()LJ7/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM7/d;->H0()LJ7/f0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final G0()LA8/O;
    .locals 2

    .line 1
    invoke-interface {p0}, LJ7/f0;->q()LJ7/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, LJ7/e;->x0()Lt8/h;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    :cond_0
    sget-object v0, Lt8/h$b;->b:Lt8/h$b;

    .line 14
    .line 15
    :cond_1
    new-instance v1, LM7/d$a;

    .line 16
    .line 17
    invoke-direct {v1, p0}, LM7/d$a;-><init>(LM7/d;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p0, v0, v1}, LA8/t0;->v(LJ7/h;Lt8/h;Lkotlin/jvm/functions/Function1;)LA8/O;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "makeUnsubstitutedType(...)"

    .line 25
    .line 26
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public H0()LJ7/f0;
    .locals 2

    .line 1
    invoke-super {p0}, LM7/k;->A0()LJ7/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, LJ7/f0;

    .line 11
    .line 12
    return-object v0
.end method

.method public final I0()Ljava/util/Collection;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LM7/I;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, LJ7/f0;->q()LJ7/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-interface {v0}, LJ7/e;->g()Ljava/util/Collection;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "getConstructors(...)"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, LJ7/d;

    .line 41
    .line 42
    sget-object v3, LM7/J;->P:LM7/J$a;

    .line 43
    .line 44
    iget-object v4, p0, LM7/d;->l:Lz8/n;

    .line 45
    .line 46
    invoke-static {v2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3, v4, p0, v2}, LM7/J$a;->b(Lz8/n;LJ7/f0;LJ7/d;)LM7/I;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    if-eqz v2, :cond_1

    .line 54
    .line 55
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    return-object v1
.end method

.method public J()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public abstract J0()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/g0;",
            ">;"
        }
    .end annotation
.end method

.method public K()Z
    .locals 2

    .line 1
    invoke-interface {p0}, LJ7/f0;->a0()LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LM7/d$c;

    .line 6
    .line 7
    invoke-direct {v1, p0}, LM7/d$c;-><init>(LM7/d;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v1}, LA8/t0;->c(LA8/G;Lkotlin/jvm/functions/Function1;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public final K0(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LJ7/g0;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "declaredTypeParameters"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LM7/d;->o:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic a()LJ7/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM7/d;->H0()LJ7/f0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LJ7/m;
    .locals 1

    .line 2
    invoke-virtual {p0}, LM7/d;->H0()LJ7/f0;

    move-result-object v0

    return-object v0
.end method

.method public final b0()Lz8/n;
    .locals 1

    .line 1
    iget-object v0, p0, LM7/d;->l:Lz8/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVisibility()LJ7/u;
    .locals 1

    .line 1
    iget-object v0, p0, LM7/d;->m:LJ7/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()LA8/h0;
    .locals 1

    .line 1
    iget-object v0, p0, LM7/d;->p:LM7/d$d;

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

.method public p0(LJ7/o;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "LJ7/o<",
            "TR;TD;>;TD;)TR;"
        }
    .end annotation

    .line 1
    const-string v0, "visitor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0, p2}, LJ7/o;->e(LJ7/f0;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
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
    iget-object v0, p0, LM7/d;->o:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "declaredTypeParametersImpl"

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :cond_0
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
    const-string v1, "typealias "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LM7/j;->getName()Li8/f;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Li8/f;->d()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method

.method public y0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
