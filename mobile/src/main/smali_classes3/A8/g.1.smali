.class public abstract LA8/g;
.super LA8/m;
.source "AbstractTypeConstructor.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LA8/g$a;,
        LA8/g$b;
    }
.end annotation


# instance fields
.field public final b:Lz8/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz8/i<",
            "LA8/g$b;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Z


# direct methods
.method public constructor <init>(Lz8/n;)V
    .locals 3

    .line 1
    const-string v0, "storageManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LA8/m;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, LA8/g$c;

    .line 10
    .line 11
    invoke-direct {v0, p0}, LA8/g$c;-><init>(LA8/g;)V

    .line 12
    .line 13
    .line 14
    sget-object v1, LA8/g$d;->e:LA8/g$d;

    .line 15
    .line 16
    new-instance v2, LA8/g$e;

    .line 17
    .line 18
    invoke-direct {v2, p0}, LA8/g$e;-><init>(LA8/g;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p1, v0, v1, v2}, Lz8/n;->c(Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lz8/i;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, LA8/g;->b:Lz8/i;

    .line 26
    .line 27
    return-void
.end method

.method public static final synthetic f(LA8/g;LA8/h0;Z)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LA8/g;->g(LA8/h0;Z)Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final g(LA8/h0;Z)Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA8/h0;",
            "Z)",
            "Ljava/util/Collection<",
            "LA8/G;",
            ">;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, LA8/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LA8/g;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v1, v0, LA8/g;->b:Lz8/i;

    .line 13
    .line 14
    invoke-interface {v1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, LA8/g$b;

    .line 19
    .line 20
    invoke-virtual {v1}, LA8/g$b;->a()Ljava/util/Collection;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, p2}, LA8/g;->j(Z)Ljava/util/Collection;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-static {v1, p2}, Lf7/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    if-eqz p2, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-interface {p1}, LA8/h0;->p()Ljava/util/Collection;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    const-string p1, "getSupertypes(...)"

    .line 40
    .line 41
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :goto_1
    return-object p2
.end method

.method public abstract h()Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LA8/G;",
            ">;"
        }
    .end annotation
.end method

.method public i()LA8/G;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public j(Z)Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ljava/util/Collection<",
            "LA8/G;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LA8/g;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public abstract l()LJ7/e0;
.end method

.method public m()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LA8/G;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA8/g;->b:Lz8/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LA8/g$b;

    .line 8
    .line 9
    invoke-virtual {v0}, LA8/g$b;->b()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public n(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LA8/G;",
            ">;)",
            "Ljava/util/List<",
            "LA8/G;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "supertypes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method public bridge synthetic p()Ljava/util/Collection;
    .locals 1

    .line 1
    invoke-virtual {p0}, LA8/g;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public q(LB8/g;)LA8/h0;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LA8/g$a;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LA8/g$a;-><init>(LA8/g;LB8/g;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public t(LA8/G;)V
    .locals 1

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public u(LA8/G;)V
    .locals 1

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
