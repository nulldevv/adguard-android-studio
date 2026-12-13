.class public LT5/r;
.super Ljava/lang/Object;
.source "ShapeStroke.java"

# interfaces
.implements LT5/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT5/r$c;,
        LT5/r$b;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LS5/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LS5/b;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LS5/a;

.field public final e:LS5/d;

.field public final f:LS5/b;

.field public final g:LT5/r$b;

.field public final h:LT5/r$c;

.field public final i:F

.field public final j:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LS5/b;Ljava/util/List;LS5/a;LS5/d;LS5/b;LT5/r$b;LT5/r$c;FZ)V
    .locals 0
    .param p2    # LS5/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LS5/b;",
            "Ljava/util/List<",
            "LS5/b;",
            ">;",
            "LS5/a;",
            "LS5/d;",
            "LS5/b;",
            "LT5/r$b;",
            "LT5/r$c;",
            "FZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT5/r;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LT5/r;->b:LS5/b;

    .line 7
    .line 8
    iput-object p3, p0, LT5/r;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, LT5/r;->d:LS5/a;

    .line 11
    .line 12
    iput-object p5, p0, LT5/r;->e:LS5/d;

    .line 13
    .line 14
    iput-object p6, p0, LT5/r;->f:LS5/b;

    .line 15
    .line 16
    iput-object p7, p0, LT5/r;->g:LT5/r$b;

    .line 17
    .line 18
    iput-object p8, p0, LT5/r;->h:LT5/r$c;

    .line 19
    .line 20
    iput p9, p0, LT5/r;->i:F

    .line 21
    .line 22
    iput-boolean p10, p0, LT5/r;->j:Z

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public a(Lcom/airbnb/lottie/D;LU5/b;)LO5/c;
    .locals 1

    .line 1
    new-instance v0, LO5/t;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, LO5/t;-><init>(Lcom/airbnb/lottie/D;LU5/b;LT5/r;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public b()LT5/r$b;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/r;->g:LT5/r$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()LS5/a;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/r;->d:LS5/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()LS5/b;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/r;->b:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()LT5/r$c;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/r;->h:LT5/r$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Ljava/util/List;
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
    iget-object v0, p0, LT5/r;->c:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()F
    .locals 1

    .line 1
    iget v0, p0, LT5/r;->i:F

    .line 2
    .line 3
    return v0
.end method

.method public h()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/r;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()LS5/d;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/r;->e:LS5/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()LS5/b;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/r;->f:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LT5/r;->j:Z

    .line 2
    .line 3
    return v0
.end method
