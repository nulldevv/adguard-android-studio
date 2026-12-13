.class public Lx8/y;
.super Ljava/lang/Object;
.source "ExtendedResolver.java"

# interfaces
.implements Lx8/y0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx8/y$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;

.field public b:Z

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lx8/y;->b:Z

    .line 3
    iput v0, p0, Lx8/y;->c:I

    const/4 v1, 0x3

    .line 4
    iput v1, p0, Lx8/y;->d:I

    .line 5
    invoke-virtual {p0}, Lx8/y;->k()V

    .line 6
    invoke-static {}, Lx8/z0;->p()Lx8/z0;

    move-result-object v1

    invoke-virtual {v1}, Lx8/z0;->v()[Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 7
    :goto_0
    array-length v2, v1

    if-ge v0, v2, :cond_1

    .line 8
    new-instance v2, Lx8/L0;

    aget-object v3, v1, v0

    invoke-direct {v2, v3}, Lx8/L0;-><init>(Ljava/lang/String;)V

    const/4 v3, 0x5

    .line 9
    invoke-interface {v2, v3}, Lx8/y0;->a(I)V

    .line 10
    iget-object v3, p0, Lx8/y;->a:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Lx8/y;->a:Ljava/util/List;

    new-instance v1, Lx8/L0;

    invoke-direct {v1}, Lx8/L0;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method

.method public constructor <init>([Ljava/lang/String;)V
    .locals 3

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lx8/y;->b:Z

    .line 14
    iput v0, p0, Lx8/y;->c:I

    const/4 v1, 0x3

    .line 15
    iput v1, p0, Lx8/y;->d:I

    .line 16
    invoke-virtual {p0}, Lx8/y;->k()V

    .line 17
    :goto_0
    array-length v1, p1

    if-ge v0, v1, :cond_0

    .line 18
    new-instance v1, Lx8/L0;

    aget-object v2, p1, v0

    invoke-direct {v1, v2}, Lx8/L0;-><init>(Ljava/lang/String;)V

    const/4 v2, 0x5

    .line 19
    invoke-interface {v1, v2}, Lx8/y0;->a(I)V

    .line 20
    iget-object v2, p0, Lx8/y;->a:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static synthetic e(Lx8/y;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lx8/y;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(Lx8/y;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lx8/y;->b:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic g(Lx8/y;)I
    .locals 0

    .line 1
    iget p0, p0, Lx8/y;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic h(Lx8/y;)I
    .locals 2

    .line 1
    iget v0, p0, Lx8/y;->c:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lx8/y;->c:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic i(Lx8/y;I)I
    .locals 1

    .line 1
    iget v0, p0, Lx8/y;->c:I

    .line 2
    .line 3
    rem-int/2addr v0, p1

    .line 4
    iput v0, p0, Lx8/y;->c:I

    .line 5
    .line 6
    return v0
.end method

.method public static synthetic j(Lx8/y;)I
    .locals 0

    .line 1
    iget p0, p0, Lx8/y;->d:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public a(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lx8/y;->c(II)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public b(Lx8/X;)Lx8/X;
    .locals 1

    .line 1
    new-instance v0, Lx8/y$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lx8/y$a;-><init>(Lx8/y;Lx8/X;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lx8/y$a;->d()Lx8/X;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public c(II)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lx8/y;->a:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lx8/y;->a:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lx8/y0;

    .line 17
    .line 18
    invoke-interface {v1, p1, p2}, Lx8/y0;->c(II)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public d(Lx8/X;Lx8/A0;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lx8/y$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lx8/y$a;-><init>(Lx8/y;Lx8/X;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p2}, Lx8/y$a;->e(Lx8/A0;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public final k()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lx8/y;->a:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method
