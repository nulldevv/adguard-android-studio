.class public LO4/l;
.super Ljava/lang/Object;
.source "AnimatableTransform.java"

# interfaces
.implements LP4/c;


# instance fields
.field public final a:LO4/e;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final b:LO4/m;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO4/m<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LO4/g;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final d:LO4/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final e:LO4/d;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final f:LO4/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final g:LO4/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final h:LO4/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final i:LO4/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 10

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    .line 1
    invoke-direct/range {v0 .. v9}, LO4/l;-><init>(LO4/e;LO4/m;LO4/g;LO4/b;LO4/d;LO4/b;LO4/b;LO4/b;LO4/b;)V

    return-void
.end method

.method public constructor <init>(LO4/e;LO4/m;LO4/g;LO4/b;LO4/d;LO4/b;LO4/b;LO4/b;LO4/b;)V
    .locals 0
    .param p1    # LO4/e;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p2    # LO4/m;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p3    # LO4/g;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p4    # LO4/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p5    # LO4/d;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p6    # LO4/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p7    # LO4/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p8    # LO4/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p9    # LO4/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO4/e;",
            "LO4/m<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;",
            "LO4/g;",
            "LO4/b;",
            "LO4/d;",
            "LO4/b;",
            "LO4/b;",
            "LO4/b;",
            "LO4/b;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LO4/l;->a:LO4/e;

    .line 4
    iput-object p2, p0, LO4/l;->b:LO4/m;

    .line 5
    iput-object p3, p0, LO4/l;->c:LO4/g;

    .line 6
    iput-object p4, p0, LO4/l;->d:LO4/b;

    .line 7
    iput-object p5, p0, LO4/l;->e:LO4/d;

    .line 8
    iput-object p6, p0, LO4/l;->h:LO4/b;

    .line 9
    iput-object p7, p0, LO4/l;->i:LO4/b;

    .line 10
    iput-object p8, p0, LO4/l;->f:LO4/b;

    .line 11
    iput-object p9, p0, LO4/l;->g:LO4/b;

    return-void
.end method


# virtual methods
.method public a(Lcom/airbnb/lottie/D;LQ4/b;)LK4/c;
    .locals 0
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public b()LL4/p;
    .locals 1

    .line 1
    new-instance v0, LL4/p;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LL4/p;-><init>(LO4/l;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public c()LO4/e;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LO4/l;->a:LO4/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()LO4/b;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LO4/l;->i:LO4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()LO4/d;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LO4/l;->e:LO4/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()LO4/m;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO4/m<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO4/l;->b:LO4/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()LO4/b;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LO4/l;->d:LO4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()LO4/g;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LO4/l;->c:LO4/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()LO4/b;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LO4/l;->f:LO4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()LO4/b;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LO4/l;->g:LO4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()LO4/b;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LO4/l;->h:LO4/b;

    .line 2
    .line 3
    return-object v0
.end method
