.class public abstract Lorg/jsoup/parser/m;
.super Ljava/lang/Object;
.source "TreeBuilder.java"


# instance fields
.field public a:Lorg/jsoup/parser/g;

.field public b:Lorg/jsoup/parser/a;

.field public c:Lorg/jsoup/parser/k;

.field public d:Ll9/f;

.field public e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ll9/h;",
            ">;"
        }
    .end annotation
.end field

.field public f:Ljava/lang/String;

.field public g:Lorg/jsoup/parser/i;

.field public h:Lorg/jsoup/parser/f;

.field public i:Lorg/jsoup/parser/i$h;

.field public j:Lorg/jsoup/parser/i$g;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lorg/jsoup/parser/i$h;

    .line 5
    .line 6
    invoke-direct {v0}, Lorg/jsoup/parser/i$h;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lorg/jsoup/parser/m;->i:Lorg/jsoup/parser/i$h;

    .line 10
    .line 11
    new-instance v0, Lorg/jsoup/parser/i$g;

    .line 12
    .line 13
    invoke-direct {v0}, Lorg/jsoup/parser/i$g;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lorg/jsoup/parser/m;->j:Lorg/jsoup/parser/i$g;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a()Ll9/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/jsoup/parser/m;->e:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lorg/jsoup/parser/m;->e:Ljava/util/ArrayList;

    .line 10
    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ll9/h;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    return-object v0
.end method

.method public abstract b()Lorg/jsoup/parser/f;
.end method

.method public c(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/jsoup/parser/m;->a:Lorg/jsoup/parser/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/jsoup/parser/g;->a()Lorg/jsoup/parser/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lorg/jsoup/parser/e;->a()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Lorg/jsoup/parser/d;

    .line 14
    .line 15
    iget-object v2, p0, Lorg/jsoup/parser/m;->b:Lorg/jsoup/parser/a;

    .line 16
    .line 17
    invoke-virtual {v2}, Lorg/jsoup/parser/a;->H()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-direct {v1, v2, p1}, Lorg/jsoup/parser/d;-><init>(ILjava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public d(Ljava/io/Reader;Ljava/lang/String;Lorg/jsoup/parser/g;)V
    .locals 1

    .line 1
    const-string v0, "String input must not be null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lj9/d;->k(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "BaseURI must not be null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lj9/d;->k(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ll9/f;

    .line 12
    .line 13
    invoke-direct {v0, p2}, Ll9/f;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lorg/jsoup/parser/m;->d:Ll9/f;

    .line 17
    .line 18
    invoke-virtual {v0, p3}, Ll9/f;->S0(Lorg/jsoup/parser/g;)Ll9/f;

    .line 19
    .line 20
    .line 21
    iput-object p3, p0, Lorg/jsoup/parser/m;->a:Lorg/jsoup/parser/g;

    .line 22
    .line 23
    invoke-virtual {p3}, Lorg/jsoup/parser/g;->e()Lorg/jsoup/parser/f;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lorg/jsoup/parser/m;->h:Lorg/jsoup/parser/f;

    .line 28
    .line 29
    new-instance v0, Lorg/jsoup/parser/a;

    .line 30
    .line 31
    invoke-direct {v0, p1}, Lorg/jsoup/parser/a;-><init>(Ljava/io/Reader;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lorg/jsoup/parser/m;->b:Lorg/jsoup/parser/a;

    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    iput-object p1, p0, Lorg/jsoup/parser/m;->g:Lorg/jsoup/parser/i;

    .line 38
    .line 39
    new-instance p1, Lorg/jsoup/parser/k;

    .line 40
    .line 41
    iget-object v0, p0, Lorg/jsoup/parser/m;->b:Lorg/jsoup/parser/a;

    .line 42
    .line 43
    invoke-virtual {p3}, Lorg/jsoup/parser/g;->a()Lorg/jsoup/parser/e;

    .line 44
    .line 45
    .line 46
    move-result-object p3

    .line 47
    invoke-direct {p1, v0, p3}, Lorg/jsoup/parser/k;-><init>(Lorg/jsoup/parser/a;Lorg/jsoup/parser/e;)V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lorg/jsoup/parser/m;->c:Lorg/jsoup/parser/k;

    .line 51
    .line 52
    new-instance p1, Ljava/util/ArrayList;

    .line 53
    .line 54
    const/16 p3, 0x20

    .line 55
    .line 56
    invoke-direct {p1, p3}, Ljava/util/ArrayList;-><init>(I)V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lorg/jsoup/parser/m;->e:Ljava/util/ArrayList;

    .line 60
    .line 61
    iput-object p2, p0, Lorg/jsoup/parser/m;->f:Ljava/lang/String;

    .line 62
    .line 63
    return-void
.end method

.method public e(Ljava/io/Reader;Ljava/lang/String;Lorg/jsoup/parser/g;)Ll9/f;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lorg/jsoup/parser/m;->d(Ljava/io/Reader;Ljava/lang/String;Lorg/jsoup/parser/g;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lorg/jsoup/parser/m;->j()V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lorg/jsoup/parser/m;->b:Lorg/jsoup/parser/a;

    .line 8
    .line 9
    invoke-virtual {p1}, Lorg/jsoup/parser/a;->d()V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput-object p1, p0, Lorg/jsoup/parser/m;->b:Lorg/jsoup/parser/a;

    .line 14
    .line 15
    iput-object p1, p0, Lorg/jsoup/parser/m;->c:Lorg/jsoup/parser/k;

    .line 16
    .line 17
    iput-object p1, p0, Lorg/jsoup/parser/m;->e:Ljava/util/ArrayList;

    .line 18
    .line 19
    iget-object p1, p0, Lorg/jsoup/parser/m;->d:Ll9/f;

    .line 20
    .line 21
    return-object p1
.end method

.method public abstract f(Lorg/jsoup/parser/i;)Z
.end method

.method public g(Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/jsoup/parser/m;->g:Lorg/jsoup/parser/i;

    .line 2
    .line 3
    iget-object v1, p0, Lorg/jsoup/parser/m;->j:Lorg/jsoup/parser/i$g;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lorg/jsoup/parser/i$g;

    .line 8
    .line 9
    invoke-direct {v0}, Lorg/jsoup/parser/i$g;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lorg/jsoup/parser/i$i;->B(Ljava/lang/String;)Lorg/jsoup/parser/i$i;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, Lorg/jsoup/parser/m;->f(Lorg/jsoup/parser/i;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_0
    invoke-virtual {v1}, Lorg/jsoup/parser/i$i;->E()Lorg/jsoup/parser/i$i;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lorg/jsoup/parser/i$i;->B(Ljava/lang/String;)Lorg/jsoup/parser/i$i;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p1}, Lorg/jsoup/parser/m;->f(Lorg/jsoup/parser/i;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1
.end method

.method public h(Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/jsoup/parser/m;->i:Lorg/jsoup/parser/i$h;

    .line 2
    .line 3
    iget-object v1, p0, Lorg/jsoup/parser/m;->g:Lorg/jsoup/parser/i;

    .line 4
    .line 5
    if-ne v1, v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lorg/jsoup/parser/i$h;

    .line 8
    .line 9
    invoke-direct {v0}, Lorg/jsoup/parser/i$h;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lorg/jsoup/parser/i$i;->B(Ljava/lang/String;)Lorg/jsoup/parser/i$i;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, Lorg/jsoup/parser/m;->f(Lorg/jsoup/parser/i;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_0
    invoke-virtual {v0}, Lorg/jsoup/parser/i$h;->E()Lorg/jsoup/parser/i$i;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lorg/jsoup/parser/i$i;->B(Ljava/lang/String;)Lorg/jsoup/parser/i$i;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p1}, Lorg/jsoup/parser/m;->f(Lorg/jsoup/parser/i;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1
.end method

.method public i(Ljava/lang/String;Ll9/b;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/jsoup/parser/m;->i:Lorg/jsoup/parser/i$h;

    .line 2
    .line 3
    iget-object v1, p0, Lorg/jsoup/parser/m;->g:Lorg/jsoup/parser/i;

    .line 4
    .line 5
    if-ne v1, v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lorg/jsoup/parser/i$h;

    .line 8
    .line 9
    invoke-direct {v0}, Lorg/jsoup/parser/i$h;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1, p2}, Lorg/jsoup/parser/i$h;->G(Ljava/lang/String;Ll9/b;)Lorg/jsoup/parser/i$h;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, Lorg/jsoup/parser/m;->f(Lorg/jsoup/parser/i;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_0
    invoke-virtual {v0}, Lorg/jsoup/parser/i$h;->E()Lorg/jsoup/parser/i$i;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p1, p2}, Lorg/jsoup/parser/i$h;->G(Ljava/lang/String;Ll9/b;)Lorg/jsoup/parser/i$h;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Lorg/jsoup/parser/m;->f(Lorg/jsoup/parser/i;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    return p1
.end method

.method public j()V
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/jsoup/parser/m;->c:Lorg/jsoup/parser/k;

    .line 2
    .line 3
    sget-object v1, Lorg/jsoup/parser/i$j;->EOF:Lorg/jsoup/parser/i$j;

    .line 4
    .line 5
    :cond_0
    invoke-virtual {v0}, Lorg/jsoup/parser/k;->u()Lorg/jsoup/parser/i;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {p0, v2}, Lorg/jsoup/parser/m;->f(Lorg/jsoup/parser/i;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2}, Lorg/jsoup/parser/i;->m()Lorg/jsoup/parser/i;

    .line 13
    .line 14
    .line 15
    iget-object v2, v2, Lorg/jsoup/parser/i;->a:Lorg/jsoup/parser/i$j;

    .line 16
    .line 17
    if-ne v2, v1, :cond_0

    .line 18
    .line 19
    return-void
.end method
