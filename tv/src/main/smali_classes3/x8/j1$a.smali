.class public Lx8/j1$a;
.super Ljava/lang/Object;
.source "ZoneTransferIn.java"

# interfaces
.implements Lx8/j1$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx8/j1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Ljava/util/List;

.field public b:Ljava/util/List;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lx8/i1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lx8/j1$a;-><init>()V

    return-void
.end method

.method public static synthetic f(Lx8/j1$a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lx8/j1$a;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(Lx8/j1$a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lx8/j1$a;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Lx8/v0;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lx8/j1$a;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lx8/j1$b;

    .line 14
    .line 15
    iget-object v1, v0, Lx8/j1$b;->c:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    invoke-static {p1}, Lx8/j1;->a(Lx8/v0;)J

    .line 21
    .line 22
    .line 23
    move-result-wide v1

    .line 24
    iput-wide v1, v0, Lx8/j1$b;->b:J

    .line 25
    .line 26
    return-void
.end method

.method public b()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lx8/j1$a;->a:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public c()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lx8/j1$a;->b:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public d(Lx8/v0;)V
    .locals 3

    .line 1
    new-instance v0, Lx8/j1$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lx8/j1$b;-><init>(Lx8/i1;)V

    .line 5
    .line 6
    .line 7
    iget-object v1, v0, Lx8/j1$b;->d:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lx8/j1;->a(Lx8/v0;)J

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    iput-wide v1, v0, Lx8/j1$b;->a:J

    .line 17
    .line 18
    iget-object p1, p0, Lx8/j1$a;->b:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public e(Lx8/v0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx8/j1$a;->b:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lx8/j1$b;

    .line 16
    .line 17
    iget-object v1, v0, Lx8/j1$b;->c:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-lez v1, :cond_0

    .line 24
    .line 25
    iget-object v0, v0, Lx8/j1$b;->c:Ljava/util/List;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, v0, Lx8/j1$b;->d:Ljava/util/List;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v0, p0, Lx8/j1$a;->a:Ljava/util/List;

    .line 32
    .line 33
    :goto_0
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    return-void
.end method
