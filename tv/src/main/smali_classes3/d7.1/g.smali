.class public final Ld7/g;
.super Ljava/lang/Object;
.source "context.kt"


# instance fields
.field public final a:Ld7/b;

.field public final b:Ld7/k;

.field public final c:Lm6/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm6/g<",
            "La7/y;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lm6/g;

.field public final e:Lf7/d;


# direct methods
.method public constructor <init>(Ld7/b;Ld7/k;Lm6/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld7/b;",
            "Ld7/k;",
            "Lm6/g<",
            "La7/y;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "components"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeParameterResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "delegateForDefaultTypeQualifiers"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Ld7/g;->a:Ld7/b;

    .line 20
    .line 21
    iput-object p2, p0, Ld7/g;->b:Ld7/k;

    .line 22
    .line 23
    iput-object p3, p0, Ld7/g;->c:Lm6/g;

    .line 24
    .line 25
    iput-object p3, p0, Ld7/g;->d:Lm6/g;

    .line 26
    .line 27
    new-instance p1, Lf7/d;

    .line 28
    .line 29
    invoke-direct {p1, p0, p2}, Lf7/d;-><init>(Ld7/g;Ld7/k;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Ld7/g;->e:Lf7/d;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final a()Ld7/b;
    .locals 1

    .line 1
    iget-object v0, p0, Ld7/g;->a:Ld7/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()La7/y;
    .locals 1

    .line 1
    iget-object v0, p0, Ld7/g;->d:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, La7/y;

    .line 8
    .line 9
    return-object v0
.end method

.method public final c()Lm6/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm6/g<",
            "La7/y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ld7/g;->c:Lm6/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()LR6/H;
    .locals 1

    .line 1
    iget-object v0, p0, Ld7/g;->a:Ld7/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld7/b;->m()LR6/H;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final e()LH7/n;
    .locals 1

    .line 1
    iget-object v0, p0, Ld7/g;->a:Ld7/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld7/b;->u()LH7/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final f()Ld7/k;
    .locals 1

    .line 1
    iget-object v0, p0, Ld7/g;->b:Ld7/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Lf7/d;
    .locals 1

    .line 1
    iget-object v0, p0, Ld7/g;->e:Lf7/d;

    .line 2
    .line 3
    return-object v0
.end method
