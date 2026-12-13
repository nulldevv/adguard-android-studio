.class public final LJ7/c;
.super Ljava/lang/Object;
.source "typeParameterUtils.kt"

# interfaces
.implements LJ7/g0;


# instance fields
.field public final e:LJ7/g0;

.field public final i:LJ7/m;

.field public final j:I


# direct methods
.method public constructor <init>(LJ7/g0;LJ7/m;I)V
    .locals 1

    .line 1
    const-string v0, "originalDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "declarationDescriptor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LJ7/c;->e:LJ7/g0;

    .line 15
    .line 16
    iput-object p2, p0, LJ7/c;->i:LJ7/m;

    .line 17
    .line 18
    iput p3, p0, LJ7/c;->j:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public D()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/c;->e:LJ7/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LJ7/g0;->D()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public a()LJ7/g0;
    .locals 2

    .line 3
    iget-object v0, p0, LJ7/c;->e:LJ7/g0;

    invoke-interface {v0}, LJ7/g0;->a()LJ7/g0;

    move-result-object v0

    const-string v1, "getOriginal(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public bridge synthetic a()LJ7/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ7/c;->a()LJ7/g0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LJ7/m;
    .locals 1

    .line 2
    invoke-virtual {p0}, LJ7/c;->a()LJ7/g0;

    move-result-object v0

    return-object v0
.end method

.method public b()LJ7/m;
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/c;->i:LJ7/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public b0()Lz8/n;
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/c;->e:LJ7/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LJ7/g0;->b0()Lz8/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f()I
    .locals 2

    .line 1
    iget v0, p0, LJ7/c;->j:I

    .line 2
    .line 3
    iget-object v1, p0, LJ7/c;->e:LJ7/g0;

    .line 4
    .line 5
    invoke-interface {v1}, LJ7/g0;->f()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public g0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public getAnnotations()LK7/g;
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/c;->e:LJ7/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LK7/a;->getAnnotations()LK7/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getName()Li8/f;
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/c;->e:LJ7/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LJ7/J;->getName()Li8/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSource()LJ7/b0;
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/c;->e:LJ7/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LJ7/p;->getSource()LJ7/b0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getUpperBounds()Ljava/util/List;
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
    iget-object v0, p0, LJ7/c;->e:LJ7/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LJ7/g0;->getUpperBounds()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public h()LA8/h0;
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/c;->e:LJ7/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LJ7/g0;->h()LA8/h0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public n()LA8/x0;
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/c;->e:LJ7/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LJ7/g0;->n()LA8/x0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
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
    iget-object v0, p0, LJ7/c;->e:LJ7/g0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LJ7/m;->p0(LJ7/o;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public r()LA8/O;
    .locals 1

    .line 1
    iget-object v0, p0, LJ7/c;->e:LJ7/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LJ7/h;->r()LA8/O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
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
    iget-object v1, p0, LJ7/c;->e:LJ7/g0;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, "[inner-copy]"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method
