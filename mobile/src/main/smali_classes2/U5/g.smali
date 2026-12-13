.class public LU5/g;
.super LU5/b;
.source "ShapeLayer.java"


# instance fields
.field public final D:LO5/d;

.field public final E:LU5/c;


# direct methods
.method public constructor <init>(Lcom/airbnb/lottie/D;LU5/e;LU5/c;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2}, LU5/b;-><init>(Lcom/airbnb/lottie/D;LU5/e;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LU5/g;->E:LU5/c;

    .line 5
    .line 6
    new-instance p3, LT5/p;

    .line 7
    .line 8
    invoke-virtual {p2}, LU5/e;->n()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    const/4 v0, 0x0

    .line 13
    const-string v1, "__container"

    .line 14
    .line 15
    invoke-direct {p3, v1, p2, v0}, LT5/p;-><init>(Ljava/lang/String;Ljava/util/List;Z)V

    .line 16
    .line 17
    .line 18
    new-instance p2, LO5/d;

    .line 19
    .line 20
    invoke-direct {p2, p1, p0, p3}, LO5/d;-><init>(Lcom/airbnb/lottie/D;LU5/b;LT5/p;)V

    .line 21
    .line 22
    .line 23
    iput-object p2, p0, LU5/g;->D:LO5/d;

    .line 24
    .line 25
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p2, p1, p3}, LO5/d;->b(Ljava/util/List;Ljava/util/List;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public H(LR5/e;ILjava/util/List;LR5/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LR5/e;",
            "I",
            "Ljava/util/List<",
            "LR5/e;",
            ">;",
            "LR5/e;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LU5/g;->D:LO5/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, LO5/d;->c(LR5/e;ILjava/util/List;LR5/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, LU5/b;->e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, LU5/g;->D:LO5/d;

    .line 5
    .line 6
    iget-object v0, p0, LU5/b;->o:Landroid/graphics/Matrix;

    .line 7
    .line 8
    invoke-virtual {p2, p1, v0, p3}, LO5/d;->e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public t(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V
    .locals 1
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LU5/g;->D:LO5/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LO5/d;->h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public v()LT5/a;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    invoke-super {p0}, LU5/b;->v()LT5/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, LU5/g;->E:LU5/c;

    .line 9
    .line 10
    invoke-virtual {v0}, LU5/b;->v()LT5/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public x()LW5/j;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    invoke-super {p0}, LU5/b;->x()LW5/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, LU5/g;->E:LU5/c;

    .line 9
    .line 10
    invoke-virtual {v0}, LU5/b;->x()LW5/j;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method
