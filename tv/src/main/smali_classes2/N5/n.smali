.class public LN5/n;
.super Ljava/lang/Object;
.source "MarkwonVisitorImpl.java"

# interfaces
.implements LN5/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN5/n$a;
    }
.end annotation


# instance fields
.field public final a:LN5/g;

.field public final b:LN5/q;

.field public final c:LN5/t;

.field public final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "+",
            "Lm8/r;",
            ">;",
            "LN5/l$c<",
            "+",
            "Lm8/r;",
            ">;>;"
        }
    .end annotation
.end field

.field public final e:LN5/l$a;


# direct methods
.method public constructor <init>(LN5/g;LN5/q;LN5/t;Ljava/util/Map;LN5/l$a;)V
    .locals 0
    .param p1    # LN5/g;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # LN5/q;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p3    # LN5/t;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p4    # Ljava/util/Map;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p5    # LN5/l$a;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN5/g;",
            "LN5/q;",
            "LN5/t;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "+",
            "Lm8/r;",
            ">;",
            "LN5/l$c<",
            "+",
            "Lm8/r;",
            ">;>;",
            "LN5/l$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN5/n;->a:LN5/g;

    .line 5
    .line 6
    iput-object p2, p0, LN5/n;->b:LN5/q;

    .line 7
    .line 8
    iput-object p3, p0, LN5/n;->c:LN5/t;

    .line 9
    .line 10
    iput-object p4, p0, LN5/n;->d:Ljava/util/Map;

    .line 11
    .line 12
    iput-object p5, p0, LN5/n;->e:LN5/l$a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public A(Lm8/s;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public B(Lm8/f;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public C(Lm8/r;I)V
    .locals 0
    .param p1    # Lm8/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<N:",
            "Lm8/r;",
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
    invoke-virtual {p0, p1, p2}, LN5/n;->F(Ljava/lang/Class;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public D()LN5/q;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LN5/n;->b:LN5/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public E(Lm8/e;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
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
            "Lm8/r;",
            ">(",
            "Ljava/lang/Class<",
            "TN;>;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LN5/n;->a:LN5/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LN5/g;->c()LN5/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, LN5/j;->get(Ljava/lang/Class;)LN5/s;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LN5/n;->a:LN5/g;

    .line 14
    .line 15
    iget-object v1, p0, LN5/n;->b:LN5/q;

    .line 16
    .line 17
    invoke-interface {p1, v0, v1}, LN5/s;->a(LN5/g;LN5/q;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0, p2, p1}, LN5/n;->e(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final G(Lm8/r;)V
    .locals 2
    .param p1    # Lm8/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LN5/n;->d:Ljava/util/Map;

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
    check-cast v0, LN5/l$c;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p0, p1}, LN5/l$c;->a(LN5/l;Lm8/r;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0, p1}, LN5/n;->g(Lm8/r;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void
.end method

.method public a(Lm8/k;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public b(Lm8/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public builder()LN5/t;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LN5/n;->c:LN5/t;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(Lm8/o;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public d(Lm8/l;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public e(ILjava/lang/Object;)V
    .locals 2
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LN5/n;->c:LN5/t;

    .line 2
    .line 3
    invoke-virtual {v0}, LN5/t;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {v0, p2, p1, v1}, LN5/t;->j(LN5/t;Ljava/lang/Object;II)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public f(Lm8/v;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public g(Lm8/r;)V
    .locals 1
    .param p1    # Lm8/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Lm8/r;->c()Lm8/r;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lm8/r;->e()Lm8/r;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, p0}, Lm8/r;->a(Lm8/y;)V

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

.method public h(Lm8/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public i(Lm8/x;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public j(Lm8/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public k(Lm8/t;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public l(Lm8/j;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public length()I
    .locals 1

    .line 1
    iget-object v0, p0, LN5/n;->c:LN5/t;

    .line 2
    .line 3
    invoke-virtual {v0}, LN5/t;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public m(Lm8/r;)Z
    .locals 0
    .param p1    # Lm8/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Lm8/r;->e()Lm8/r;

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

.method public n(Lm8/q;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o(Lm8/u;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public p()LN5/g;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LN5/n;->a:LN5/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public q()V
    .locals 2

    .line 1
    iget-object v0, p0, LN5/n;->c:LN5/t;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LN5/t;->a(C)LN5/t;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public r(Lm8/h;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public s(Lm8/r;)V
    .locals 1
    .param p1    # Lm8/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LN5/n;->e:LN5/l$a;

    .line 2
    .line 3
    invoke-interface {v0, p0, p1}, LN5/l$a;->a(LN5/l;Lm8/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public t(Lm8/m;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public u(Lm8/w;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public v()V
    .locals 2

    .line 1
    iget-object v0, p0, LN5/n;->c:LN5/t;

    .line 2
    .line 3
    invoke-virtual {v0}, LN5/t;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LN5/n;->c:LN5/t;

    .line 10
    .line 11
    invoke-virtual {v0}, LN5/t;->h()C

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
    iget-object v0, p0, LN5/n;->c:LN5/t;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LN5/t;->a(C)LN5/t;

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public w(Lm8/r;)V
    .locals 1
    .param p1    # Lm8/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LN5/n;->e:LN5/l$a;

    .line 2
    .line 3
    invoke-interface {v0, p0, p1}, LN5/l$a;->b(LN5/l;Lm8/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public x(Lm8/i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public y(Lm8/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public z(Lm8/n;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN5/n;->G(Lm8/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
