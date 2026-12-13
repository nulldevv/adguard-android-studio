.class public LT5/e;
.super Ljava/lang/Object;
.source "GradientFill.java"

# interfaces
.implements LT5/c;


# instance fields
.field public final a:LT5/g;

.field public final b:Landroid/graphics/Path$FillType;

.field public final c:LS5/c;

.field public final d:LS5/d;

.field public final e:LS5/f;

.field public final f:LS5/f;

.field public final g:Ljava/lang/String;

.field public final h:LS5/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final i:LS5/b;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation
.end field

.field public final j:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LT5/g;Landroid/graphics/Path$FillType;LS5/c;LS5/d;LS5/f;LS5/f;LS5/b;LS5/b;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LT5/e;->a:LT5/g;

    .line 5
    .line 6
    iput-object p3, p0, LT5/e;->b:Landroid/graphics/Path$FillType;

    .line 7
    .line 8
    iput-object p4, p0, LT5/e;->c:LS5/c;

    .line 9
    .line 10
    iput-object p5, p0, LT5/e;->d:LS5/d;

    .line 11
    .line 12
    iput-object p6, p0, LT5/e;->e:LS5/f;

    .line 13
    .line 14
    iput-object p7, p0, LT5/e;->f:LS5/f;

    .line 15
    .line 16
    iput-object p1, p0, LT5/e;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, LT5/e;->h:LS5/b;

    .line 19
    .line 20
    iput-object p9, p0, LT5/e;->i:LS5/b;

    .line 21
    .line 22
    iput-boolean p10, p0, LT5/e;->j:Z

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public a(Lcom/airbnb/lottie/D;LU5/b;)LO5/c;
    .locals 1

    .line 1
    new-instance v0, LO5/h;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, LO5/h;-><init>(Lcom/airbnb/lottie/D;LU5/b;LT5/e;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public b()LS5/f;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/e;->f:LS5/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Landroid/graphics/Path$FillType;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/e;->b:Landroid/graphics/Path$FillType;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()LS5/c;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/e;->c:LS5/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()LT5/g;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/e;->a:LT5/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/e;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()LS5/d;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/e;->d:LS5/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()LS5/f;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/e;->e:LS5/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LT5/e;->j:Z

    .line 2
    .line 3
    return v0
.end method
