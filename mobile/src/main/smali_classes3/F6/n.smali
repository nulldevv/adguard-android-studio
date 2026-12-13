.class public LF6/n;
.super Ljava/lang/Object;
.source "MarkwonVisitorImpl.java"

# interfaces
.implements LF6/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF6/n$a;
    }
.end annotation


# instance fields
.field public final a:LF6/g;

.field public final b:LF6/q;

.field public final c:LF6/t;

.field public final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "+",
            "Le9/r;",
            ">;",
            "LF6/l$c<",
            "+",
            "Le9/r;",
            ">;>;"
        }
    .end annotation
.end field

.field public final e:LF6/l$a;


# direct methods
.method public constructor <init>(LF6/g;LF6/q;LF6/t;Ljava/util/Map;LF6/l$a;)V
    .locals 0
    .param p1    # LF6/g;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # LF6/q;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p3    # LF6/t;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p4    # Ljava/util/Map;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p5    # LF6/l$a;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF6/g;",
            "LF6/q;",
            "LF6/t;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "+",
            "Le9/r;",
            ">;",
            "LF6/l$c<",
            "+",
            "Le9/r;",
            ">;>;",
            "LF6/l$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF6/n;->a:LF6/g;

    .line 5
    .line 6
    iput-object p2, p0, LF6/n;->b:LF6/q;

    .line 7
    .line 8
    iput-object p3, p0, LF6/n;->c:LF6/t;

    .line 9
    .line 10
    iput-object p4, p0, LF6/n;->d:Ljava/util/Map;

    .line 11
    .line 12
    iput-object p5, p0, LF6/n;->e:LF6/l$a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public A()LF6/q;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LF6/n;->b:LF6/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public B(Le9/e;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public C(Le9/f;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public D(Le9/k;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public E(Le9/r;)V
    .locals 1
    .param p1    # Le9/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Le9/r;->c()Le9/r;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Le9/r;->e()Le9/r;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, p0}, Le9/r;->a(Le9/y;)V

    .line 12
    .line 13
    .line 14
    move-object p1, v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void
.end method

.method public F(Ljava/lang/Class;I)V
    .locals 2
    .param p1    # Ljava/lang/Class;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<N:",
            "Le9/r;",
            ">(",
            "Ljava/lang/Class<",
            "TN;>;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF6/n;->a:LF6/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LF6/g;->c()LF6/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, LF6/j;->get(Ljava/lang/Class;)LF6/s;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LF6/n;->a:LF6/g;

    .line 14
    .line 15
    iget-object v1, p0, LF6/n;->b:LF6/q;

    .line 16
    .line 17
    invoke-interface {p1, v0, v1}, LF6/s;->a(LF6/g;LF6/q;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0, p2, p1}, LF6/n;->d(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final G(Le9/r;)V
    .locals 2
    .param p1    # Le9/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LF6/n;->d:Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LF6/l$c;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p0, p1}, LF6/l$c;->a(LF6/l;Le9/r;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0, p1}, LF6/n;->E(Le9/r;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void
.end method

.method public a(Le9/v;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public b(Le9/o;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public builder()LF6/t;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LF6/n;->c:LF6/t;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(Le9/w;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public d(ILjava/lang/Object;)V
    .locals 2
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LF6/n;->c:LF6/t;

    .line 2
    .line 3
    invoke-virtual {v0}, LF6/t;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {v0, p2, p1, v1}, LF6/t;->j(LF6/t;Ljava/lang/Object;II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public e(Le9/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public f(Le9/i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public g(Le9/r;)V
    .locals 1
    .param p1    # Le9/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LF6/n;->e:LF6/l$a;

    .line 2
    .line 3
    invoke-interface {v0, p0, p1}, LF6/l$a;->a(LF6/l;Le9/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public h(Le9/q;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public i(Le9/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public j(Le9/l;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public k(Le9/n;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public l()LF6/g;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LF6/n;->a:LF6/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public length()I
    .locals 1

    .line 1
    iget-object v0, p0, LF6/n;->c:LF6/t;

    .line 2
    .line 3
    invoke-virtual {v0}, LF6/t;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public m()V
    .locals 2

    .line 1
    iget-object v0, p0, LF6/n;->c:LF6/t;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LF6/t;->a(C)LF6/t;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public n(Le9/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o(Le9/x;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public p(Le9/t;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public q(Le9/h;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public r(Le9/j;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public s(Le9/r;)V
    .locals 1
    .param p1    # Le9/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LF6/n;->e:LF6/l$a;

    .line 2
    .line 3
    invoke-interface {v0, p0, p1}, LF6/l$a;->b(LF6/l;Le9/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public t()V
    .locals 2

    .line 1
    iget-object v0, p0, LF6/n;->c:LF6/t;

    .line 2
    .line 3
    invoke-virtual {v0}, LF6/t;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LF6/n;->c:LF6/t;

    .line 10
    .line 11
    invoke-virtual {v0}, LF6/t;->h()C

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/16 v1, 0xa

    .line 16
    .line 17
    if-eq v1, v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, LF6/n;->c:LF6/t;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LF6/t;->a(C)LF6/t;

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public u(Le9/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public v(Le9/u;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public w(Le9/s;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public x(Le9/r;)Z
    .locals 0
    .param p1    # Le9/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Le9/r;->e()Le9/r;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    return p1
.end method

.method public y(Le9/m;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LF6/n;->G(Le9/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public z(Le9/r;I)V
    .locals 0
    .param p1    # Le9/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<N:",
            "Le9/r;",
            ">(TN;I)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, LF6/n;->F(Ljava/lang/Class;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
