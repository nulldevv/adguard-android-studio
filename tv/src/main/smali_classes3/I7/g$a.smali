.class public final LI7/g$a;
.super Ljava/lang/Object;
.source "AbstractTypeConstructor.kt"

# interfaces
.implements LI7/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI7/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:LJ7/g;

.field public final b:Lm6/g;

.field public final synthetic c:LI7/g;


# direct methods
.method public constructor <init>(LI7/g;LJ7/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ7/g;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LI7/g$a;->c:LI7/g;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, LI7/g$a;->a:LJ7/g;

    .line 12
    .line 13
    sget-object p2, Lm6/k;->PUBLICATION:Lm6/k;

    .line 14
    .line 15
    new-instance v0, LI7/g$a$a;

    .line 16
    .line 17
    invoke-direct {v0, p0, p1}, LI7/g$a$a;-><init>(LI7/g$a;LI7/g;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p2, v0}, Lm6/h;->b(Lm6/k;LB6/a;)Lm6/g;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, LI7/g$a;->b:Lm6/g;

    .line 25
    .line 26
    return-void
.end method

.method public static final synthetic c(LI7/g$a;)LJ7/g;
    .locals 0

    .line 1
    iget-object p0, p0, LI7/g$a;->a:LJ7/g;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final d()Ljava/util/List;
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
    iget-object v0, p0, LI7/g$a;->b:Lm6/g;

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

.method public e()Ljava/util/List;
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
    invoke-virtual {p0}, LI7/g$a;->d()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LI7/g$a;->c:LI7/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI7/m;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getParameters()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI7/g$a;->c:LI7/g;

    .line 2
    .line 3
    invoke-interface {v0}, LI7/h0;->getParameters()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getParameters(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LI7/g$a;->c:LI7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LI7/m;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public n()LO6/h;
    .locals 2

    .line 1
    iget-object v0, p0, LI7/g$a;->c:LI7/g;

    .line 2
    .line 3
    invoke-interface {v0}, LI7/h0;->n()LO6/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getBuiltIns(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public bridge synthetic o()Ljava/util/Collection;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/g$a;->e()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public p(LJ7/g;)LI7/h0;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI7/g$a;->c:LI7/g;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LI7/g;->p(LJ7/g;)LI7/h0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public q()LR6/h;
    .locals 1

    .line 1
    iget-object v0, p0, LI7/g$a;->c:LI7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LI7/m;->q()LR6/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public r()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI7/g$a;->c:LI7/g;

    .line 2
    .line 3
    invoke-interface {v0}, LI7/h0;->r()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LI7/g$a;->c:LI7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
