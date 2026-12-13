.class public LS5/l;
.super Ljava/lang/Object;
.source "AnimatableTransform.java"

# interfaces
.implements LT5/c;


# instance fields
.field public final a:LS5/e;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final b:LS5/m;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS5/m<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LS5/g;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final d:LS5/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final e:LS5/d;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final f:LS5/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final g:LS5/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final h:LS5/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final i:LS5/b;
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
    invoke-direct/range {v0 .. v9}, LS5/l;-><init>(LS5/e;LS5/m;LS5/g;LS5/b;LS5/d;LS5/b;LS5/b;LS5/b;LS5/b;)V

    return-void
.end method

.method public constructor <init>(LS5/e;LS5/m;LS5/g;LS5/b;LS5/d;LS5/b;LS5/b;LS5/b;LS5/b;)V
    .locals 0
    .param p1    # LS5/e;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p2    # LS5/m;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p3    # LS5/g;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p4    # LS5/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p5    # LS5/d;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p6    # LS5/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p7    # LS5/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p8    # LS5/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p9    # LS5/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS5/e;",
            "LS5/m<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;",
            "LS5/g;",
            "LS5/b;",
            "LS5/d;",
            "LS5/b;",
            "LS5/b;",
            "LS5/b;",
            "LS5/b;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LS5/l;->a:LS5/e;

    .line 4
    iput-object p2, p0, LS5/l;->b:LS5/m;

    .line 5
    iput-object p3, p0, LS5/l;->c:LS5/g;

    .line 6
    iput-object p4, p0, LS5/l;->d:LS5/b;

    .line 7
    iput-object p5, p0, LS5/l;->e:LS5/d;

    .line 8
    iput-object p6, p0, LS5/l;->h:LS5/b;

    .line 9
    iput-object p7, p0, LS5/l;->i:LS5/b;

    .line 10
    iput-object p8, p0, LS5/l;->f:LS5/b;

    .line 11
    iput-object p9, p0, LS5/l;->g:LS5/b;

    return-void
.end method


# virtual methods
.method public a(Lcom/airbnb/lottie/D;LU5/b;)LO5/c;
    .locals 0
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public b()LP5/p;
    .locals 1

    .line 1
    new-instance v0, LP5/p;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP5/p;-><init>(LS5/l;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public c()LS5/e;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LS5/l;->a:LS5/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()LS5/b;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LS5/l;->i:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()LS5/d;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LS5/l;->e:LS5/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()LS5/m;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LS5/m<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LS5/l;->b:LS5/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()LS5/b;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LS5/l;->d:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()LS5/g;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LS5/l;->c:LS5/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()LS5/b;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LS5/l;->f:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()LS5/b;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LS5/l;->g:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()LS5/b;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LS5/l;->h:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method
