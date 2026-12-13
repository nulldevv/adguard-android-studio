.class public LT5/f;
.super Ljava/lang/Object;
.source "GradientStroke.java"

# interfaces
.implements LT5/c;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LT5/g;

.field public final c:LS5/c;

.field public final d:LS5/d;

.field public final e:LS5/f;

.field public final f:LS5/f;

.field public final g:LS5/b;

.field public final h:LT5/r$b;

.field public final i:LT5/r$c;

.field public final j:F

.field public final k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LS5/b;",
            ">;"
        }
    .end annotation
.end field

.field public final l:LS5/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final m:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LT5/g;LS5/c;LS5/d;LS5/f;LS5/f;LS5/b;LT5/r$b;LT5/r$c;FLjava/util/List;LS5/b;Z)V
    .locals 0
    .param p12    # LS5/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LT5/g;",
            "LS5/c;",
            "LS5/d;",
            "LS5/f;",
            "LS5/f;",
            "LS5/b;",
            "LT5/r$b;",
            "LT5/r$c;",
            "F",
            "Ljava/util/List<",
            "LS5/b;",
            ">;",
            "LS5/b;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT5/f;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LT5/f;->b:LT5/g;

    .line 7
    .line 8
    iput-object p3, p0, LT5/f;->c:LS5/c;

    .line 9
    .line 10
    iput-object p4, p0, LT5/f;->d:LS5/d;

    .line 11
    .line 12
    iput-object p5, p0, LT5/f;->e:LS5/f;

    .line 13
    .line 14
    iput-object p6, p0, LT5/f;->f:LS5/f;

    .line 15
    .line 16
    iput-object p7, p0, LT5/f;->g:LS5/b;

    .line 17
    .line 18
    iput-object p8, p0, LT5/f;->h:LT5/r$b;

    .line 19
    .line 20
    iput-object p9, p0, LT5/f;->i:LT5/r$c;

    .line 21
    .line 22
    iput p10, p0, LT5/f;->j:F

    .line 23
    .line 24
    iput-object p11, p0, LT5/f;->k:Ljava/util/List;

    .line 25
    .line 26
    iput-object p12, p0, LT5/f;->l:LS5/b;

    .line 27
    .line 28
    iput-boolean p13, p0, LT5/f;->m:Z

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public a(Lcom/airbnb/lottie/D;LU5/b;)LO5/c;
    .locals 1

    .line 1
    new-instance v0, LO5/i;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, LO5/i;-><init>(Lcom/airbnb/lottie/D;LU5/b;LT5/f;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public b()LT5/r$b;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/f;->h:LT5/r$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()LS5/b;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LT5/f;->l:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()LS5/f;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/f;->f:LS5/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()LS5/c;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/f;->c:LS5/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()LT5/g;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/f;->b:LT5/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()LT5/r$c;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/f;->i:LT5/r$c;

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
            "LS5/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LT5/f;->k:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()F
    .locals 1

    .line 1
    iget v0, p0, LT5/f;->j:F

    .line 2
    .line 3
    return v0
.end method

.method public j()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/f;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()LS5/d;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/f;->d:LS5/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()LS5/f;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/f;->e:LS5/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()LS5/b;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/f;->g:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LT5/f;->m:Z

    .line 2
    .line 3
    return v0
.end method
