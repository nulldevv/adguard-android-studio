.class public LP4/f;
.super Ljava/lang/Object;
.source "GradientStroke.java"

# interfaces
.implements LP4/c;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LP4/g;

.field public final c:LO4/c;

.field public final d:LO4/d;

.field public final e:LO4/f;

.field public final f:LO4/f;

.field public final g:LO4/b;

.field public final h:LP4/r$b;

.field public final i:LP4/r$c;

.field public final j:F

.field public final k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LO4/b;",
            ">;"
        }
    .end annotation
.end field

.field public final l:LO4/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final m:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LP4/g;LO4/c;LO4/d;LO4/f;LO4/f;LO4/b;LP4/r$b;LP4/r$c;FLjava/util/List;LO4/b;Z)V
    .locals 0
    .param p12    # LO4/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LP4/g;",
            "LO4/c;",
            "LO4/d;",
            "LO4/f;",
            "LO4/f;",
            "LO4/b;",
            "LP4/r$b;",
            "LP4/r$c;",
            "F",
            "Ljava/util/List<",
            "LO4/b;",
            ">;",
            "LO4/b;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP4/f;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LP4/f;->b:LP4/g;

    .line 7
    .line 8
    iput-object p3, p0, LP4/f;->c:LO4/c;

    .line 9
    .line 10
    iput-object p4, p0, LP4/f;->d:LO4/d;

    .line 11
    .line 12
    iput-object p5, p0, LP4/f;->e:LO4/f;

    .line 13
    .line 14
    iput-object p6, p0, LP4/f;->f:LO4/f;

    .line 15
    .line 16
    iput-object p7, p0, LP4/f;->g:LO4/b;

    .line 17
    .line 18
    iput-object p8, p0, LP4/f;->h:LP4/r$b;

    .line 19
    .line 20
    iput-object p9, p0, LP4/f;->i:LP4/r$c;

    .line 21
    .line 22
    iput p10, p0, LP4/f;->j:F

    .line 23
    .line 24
    iput-object p11, p0, LP4/f;->k:Ljava/util/List;

    .line 25
    .line 26
    iput-object p12, p0, LP4/f;->l:LO4/b;

    .line 27
    .line 28
    iput-boolean p13, p0, LP4/f;->m:Z

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public a(Lcom/airbnb/lottie/D;LQ4/b;)LK4/c;
    .locals 1

    .line 1
    new-instance v0, LK4/i;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, LK4/i;-><init>(Lcom/airbnb/lottie/D;LQ4/b;LP4/f;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public b()LP4/r$b;
    .locals 1

    .line 1
    iget-object v0, p0, LP4/f;->h:LP4/r$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()LO4/b;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LP4/f;->l:LO4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()LO4/f;
    .locals 1

    .line 1
    iget-object v0, p0, LP4/f;->f:LO4/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()LO4/c;
    .locals 1

    .line 1
    iget-object v0, p0, LP4/f;->c:LO4/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()LP4/g;
    .locals 1

    .line 1
    iget-object v0, p0, LP4/f;->b:LP4/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()LP4/r$c;
    .locals 1

    .line 1
    iget-object v0, p0, LP4/f;->i:LP4/r$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LO4/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LP4/f;->k:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()F
    .locals 1

    .line 1
    iget v0, p0, LP4/f;->j:F

    .line 2
    .line 3
    return v0
.end method

.method public j()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LP4/f;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()LO4/d;
    .locals 1

    .line 1
    iget-object v0, p0, LP4/f;->d:LO4/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()LO4/f;
    .locals 1

    .line 1
    iget-object v0, p0, LP4/f;->e:LO4/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()LO4/b;
    .locals 1

    .line 1
    iget-object v0, p0, LP4/f;->g:LO4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LP4/f;->m:Z

    .line 2
    .line 3
    return v0
.end method
