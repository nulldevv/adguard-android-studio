.class public final LR6/c;
.super Ljava/lang/Object;
.source "typeParameterUtils.kt"

# interfaces
.implements LR6/g0;


# instance fields
.field public final e:LR6/g0;

.field public final i:LR6/m;

.field public final j:I


# direct methods
.method public constructor <init>(LR6/g0;LR6/m;I)V
    .locals 1

    .line 1
    const-string v0, "originalDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "declarationDescriptor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LR6/c;->e:LR6/g0;

    .line 15
    .line 16
    iput-object p2, p0, LR6/c;->i:LR6/m;

    .line 17
    .line 18
    iput p3, p0, LR6/c;->j:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public B()Z
    .locals 1

    .line 1
    iget-object v0, p0, LR6/c;->e:LR6/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LR6/g0;->B()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "LR6/o<",
            "TR;TD;>;TD;)TR;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LR6/c;->e:LR6/g0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LR6/m;->N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public a()LR6/g0;
    .locals 2

    .line 3
    iget-object v0, p0, LR6/c;->e:LR6/g0;

    invoke-interface {v0}, LR6/g0;->a()LR6/g0;

    move-result-object v0

    const-string v1, "getOriginal(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public bridge synthetic a()LR6/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LR6/c;->a()LR6/g0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LR6/m;
    .locals 1

    .line 2
    invoke-virtual {p0}, LR6/c;->a()LR6/g0;

    move-result-object v0

    return-object v0
.end method

.method public b()LR6/m;
    .locals 1

    .line 1
    iget-object v0, p0, LR6/c;->i:LR6/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public e0()LH7/n;
    .locals 1

    .line 1
    iget-object v0, p0, LR6/c;->e:LR6/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LR6/g0;->e0()LH7/n;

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
    iget v0, p0, LR6/c;->j:I

    .line 2
    .line 3
    iget-object v1, p0, LR6/c;->e:LR6/g0;

    .line 4
    .line 5
    invoke-interface {v1}, LR6/g0;->f()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public getAnnotations()LS6/g;
    .locals 1

    .line 1
    iget-object v0, p0, LR6/c;->e:LR6/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LS6/a;->getAnnotations()LS6/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getName()Lq7/f;
    .locals 1

    .line 1
    iget-object v0, p0, LR6/c;->e:LR6/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LR6/J;->getName()Lq7/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSource()LR6/b0;
    .locals 1

    .line 1
    iget-object v0, p0, LR6/c;->e:LR6/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LR6/p;->getSource()LR6/b0;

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
            "LI7/G;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LR6/c;->e:LR6/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LR6/g0;->getUpperBounds()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public h()LI7/h0;
    .locals 1

    .line 1
    iget-object v0, p0, LR6/c;->e:LR6/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LR6/g0;->h()LI7/h0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public j0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public m()LI7/x0;
    .locals 1

    .line 1
    iget-object v0, p0, LR6/c;->e:LR6/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LR6/g0;->m()LI7/x0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public r()LI7/O;
    .locals 1

    .line 1
    iget-object v0, p0, LR6/c;->e:LR6/g0;

    .line 2
    .line 3
    invoke-interface {v0}, LR6/h;->r()LI7/O;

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
    iget-object v1, p0, LR6/c;->e:LR6/g0;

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
