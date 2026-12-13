.class public LT5/j;
.super Ljava/lang/Object;
.source "PolystarShape.java"

# interfaces
.implements LT5/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT5/j$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LT5/j$a;

.field public final c:LS5/b;

.field public final d:LS5/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS5/m<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LS5/b;

.field public final f:LS5/b;

.field public final g:LS5/b;

.field public final h:LS5/b;

.field public final i:LS5/b;

.field public final j:Z

.field public final k:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LT5/j$a;LS5/b;LS5/m;LS5/b;LS5/b;LS5/b;LS5/b;LS5/b;ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LT5/j$a;",
            "LS5/b;",
            "LS5/m<",
            "Landroid/graphics/PointF;",
            "Landroid/graphics/PointF;",
            ">;",
            "LS5/b;",
            "LS5/b;",
            "LS5/b;",
            "LS5/b;",
            "LS5/b;",
            "ZZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT5/j;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LT5/j;->b:LT5/j$a;

    .line 7
    .line 8
    iput-object p3, p0, LT5/j;->c:LS5/b;

    .line 9
    .line 10
    iput-object p4, p0, LT5/j;->d:LS5/m;

    .line 11
    .line 12
    iput-object p5, p0, LT5/j;->e:LS5/b;

    .line 13
    .line 14
    iput-object p6, p0, LT5/j;->f:LS5/b;

    .line 15
    .line 16
    iput-object p7, p0, LT5/j;->g:LS5/b;

    .line 17
    .line 18
    iput-object p8, p0, LT5/j;->h:LS5/b;

    .line 19
    .line 20
    iput-object p9, p0, LT5/j;->i:LS5/b;

    .line 21
    .line 22
    iput-boolean p10, p0, LT5/j;->j:Z

    .line 23
    .line 24
    iput-boolean p11, p0, LT5/j;->k:Z

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public a(Lcom/airbnb/lottie/D;LU5/b;)LO5/c;
    .locals 1

    .line 1
    new-instance v0, LO5/n;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, LO5/n;-><init>(Lcom/airbnb/lottie/D;LU5/b;LT5/j;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public b()LS5/b;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/j;->f:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()LS5/b;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/j;->h:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/j;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()LS5/b;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/j;->g:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()LS5/b;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/j;->i:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()LS5/b;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/j;->c:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()LS5/m;
    .locals 1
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
    iget-object v0, p0, LT5/j;->d:LS5/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()LS5/b;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/j;->e:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()LT5/j$a;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/j;->b:LT5/j$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LT5/j;->j:Z

    .line 2
    .line 3
    return v0
.end method

.method public l()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LT5/j;->k:Z

    .line 2
    .line 3
    return v0
.end method
