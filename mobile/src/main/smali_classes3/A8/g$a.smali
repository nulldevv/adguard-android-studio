.class public final LA8/g$a;
.super Ljava/lang/Object;
.source "AbstractTypeConstructor.kt"

# interfaces
.implements LA8/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA8/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:LB8/g;

.field public final b:Le7/g;

.field public final synthetic c:LA8/g;


# direct methods
.method public constructor <init>(LA8/g;LB8/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB8/g;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LA8/g$a;->c:LA8/g;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, LA8/g$a;->a:LB8/g;

    .line 12
    .line 13
    sget-object p2, Le7/k;->PUBLICATION:Le7/k;

    .line 14
    .line 15
    new-instance v0, LA8/g$a$a;

    .line 16
    .line 17
    invoke-direct {v0, p0, p1}, LA8/g$a$a;-><init>(LA8/g$a;LA8/g;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p2, v0}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, LA8/g$a;->b:Le7/g;

    .line 25
    .line 26
    return-void
.end method

.method public static final synthetic c(LA8/g$a;)LB8/g;
    .locals 0

    .line 1
    iget-object p0, p0, LA8/g$a;->a:LB8/g;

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
            "LA8/G;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA8/g$a;->b:Le7/g;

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

.method public e()Ljava/util/List;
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
    invoke-virtual {p0}, LA8/g$a;->d()Ljava/util/List;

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
    iget-object v0, p0, LA8/g$a;->c:LA8/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LA8/m;->equals(Ljava/lang/Object;)Z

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
            "LJ7/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA8/g$a;->c:LA8/g;

    .line 2
    .line 3
    invoke-interface {v0}, LA8/h0;->getParameters()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getParameters(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LA8/g$a;->c:LA8/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LA8/m;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public o()LG7/h;
    .locals 2

    .line 1
    iget-object v0, p0, LA8/g$a;->c:LA8/g;

    .line 2
    .line 3
    invoke-interface {v0}, LA8/h0;->o()LG7/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getBuiltIns(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public bridge synthetic p()Ljava/util/Collection;
    .locals 1

    .line 1
    invoke-virtual {p0}, LA8/g$a;->e()Ljava/util/List;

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
    iget-object v0, p0, LA8/g$a;->c:LA8/g;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LA8/g;->q(LB8/g;)LA8/h0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public r()LJ7/h;
    .locals 1

    .line 1
    iget-object v0, p0, LA8/g$a;->c:LA8/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LA8/m;->r()LJ7/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public s()Z
    .locals 1

    .line 1
    iget-object v0, p0, LA8/g$a;->c:LA8/g;

    .line 2
    .line 3
    invoke-interface {v0}, LA8/h0;->s()Z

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
    iget-object v0, p0, LA8/g$a;->c:LA8/g;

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
