.class public LM7/r;
.super LM7/j;
.source "LazyPackageViewDescriptorImpl.kt"

# interfaces
.implements LJ7/Q;


# static fields
.field public static final synthetic o:[LA7/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LA7/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final j:LM7/x;

.field public final k:Li8/c;

.field public final l:Lz8/i;

.field public final m:Lz8/i;

.field public final n:Lt8/h;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    const-class v1, LM7/r;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "fragments"

    .line 10
    .line 11
    const-string v4, "getFragments()Ljava/util/List;"

    .line 12
    .line 13
    invoke-direct {v0, v2, v3, v4}, Lkotlin/jvm/internal/B;-><init>(LA7/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/H;->h(Lkotlin/jvm/internal/A;)LA7/m;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v2, Lkotlin/jvm/internal/B;

    .line 21
    .line 22
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v3, "empty"

    .line 27
    .line 28
    const-string v4, "getEmpty()Z"

    .line 29
    .line 30
    invoke-direct {v2, v1, v3, v4}, Lkotlin/jvm/internal/B;-><init>(LA7/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v2}, Lkotlin/jvm/internal/H;->h(Lkotlin/jvm/internal/A;)LA7/m;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const/4 v2, 0x2

    .line 38
    new-array v2, v2, [LA7/k;

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    aput-object v0, v2, v3

    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    aput-object v1, v2, v0

    .line 45
    .line 46
    sput-object v2, LM7/r;->o:[LA7/k;

    .line 47
    .line 48
    return-void
.end method

.method public constructor <init>(LM7/x;Li8/c;Lz8/n;)V
    .locals 2

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fqName"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "storageManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, LK7/g;->a:LK7/g$a;

    .line 17
    .line 18
    invoke-virtual {v0}, LK7/g$a;->b()LK7/g;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p2}, Li8/c;->h()Li8/f;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-direct {p0, v0, v1}, LM7/j;-><init>(LK7/g;Li8/f;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LM7/r;->j:LM7/x;

    .line 30
    .line 31
    iput-object p2, p0, LM7/r;->k:Li8/c;

    .line 32
    .line 33
    new-instance p1, LM7/r$b;

    .line 34
    .line 35
    invoke-direct {p1, p0}, LM7/r$b;-><init>(LM7/r;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p3, p1}, Lz8/n;->f(Lt7/a;)Lz8/i;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, LM7/r;->l:Lz8/i;

    .line 43
    .line 44
    new-instance p1, LM7/r$a;

    .line 45
    .line 46
    invoke-direct {p1, p0}, LM7/r$a;-><init>(LM7/r;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p3, p1}, Lz8/n;->f(Lt7/a;)Lz8/i;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, LM7/r;->m:Lz8/i;

    .line 54
    .line 55
    new-instance p1, Lt8/g;

    .line 56
    .line 57
    new-instance p2, LM7/r$c;

    .line 58
    .line 59
    invoke-direct {p2, p0}, LM7/r$c;-><init>(LM7/r;)V

    .line 60
    .line 61
    .line 62
    invoke-direct {p1, p3, p2}, Lt8/g;-><init>(Lz8/n;Lt7/a;)V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, LM7/r;->n:Lt8/h;

    .line 66
    .line 67
    return-void
.end method


# virtual methods
.method public A0()LJ7/Q;
    .locals 3

    .line 1
    invoke-virtual {p0}, LM7/r;->d()Li8/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Li8/c;->d()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p0}, LM7/r;->H0()LM7/x;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0}, LM7/r;->d()Li8/c;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Li8/c;->e()Li8/c;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "parent(...)"

    .line 26
    .line 27
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, LM7/x;->n0(Li8/c;)LJ7/Q;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :goto_0
    return-object v0
.end method

.method public final G0()Z
    .locals 3

    .line 1
    iget-object v0, p0, LM7/r;->m:Lz8/i;

    .line 2
    .line 3
    sget-object v1, LM7/r;->o:[LA7/k;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, Lz8/m;->a(Lz8/i;Ljava/lang/Object;LA7/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
.end method

.method public H()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/L;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM7/r;->l:Lz8/i;

    .line 2
    .line 3
    sget-object v1, LM7/r;->o:[LA7/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, Lz8/m;->a(Lz8/i;Ljava/lang/Object;LA7/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/List;

    .line 13
    .line 14
    return-object v0
.end method

.method public H0()LM7/x;
    .locals 1

    .line 1
    iget-object v0, p0, LM7/r;->j:LM7/x;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic b()LJ7/m;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM7/r;->A0()LJ7/Q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()Li8/c;
    .locals 1

    .line 1
    iget-object v0, p0, LM7/r;->k:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    instance-of v0, p1, LJ7/Q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LJ7/Q;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    const/4 v0, 0x0

    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    return v0

    .line 13
    :cond_1
    invoke-virtual {p0}, LM7/r;->d()Li8/c;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {p1}, LJ7/Q;->d()Li8/c;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, LM7/r;->H0()LM7/x;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {p1}, LJ7/Q;->o0()LJ7/H;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {v1, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    :cond_2
    return v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    invoke-virtual {p0}, LM7/r;->H0()LM7/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    mul-int/lit8 v0, v0, 0x1f

    .line 10
    .line 11
    invoke-virtual {p0}, LM7/r;->d()Li8/c;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Li8/c;->hashCode()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    add-int/2addr v0, v1

    .line 20
    return v0
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LM7/r;->G0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic o0()LJ7/H;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM7/r;->H0()LM7/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public p()Lt8/h;
    .locals 1

    .line 1
    iget-object v0, p0, LM7/r;->n:Lt8/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public p0(LJ7/o;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "LJ7/o<",
            "TR;TD;>;TD;)TR;"
        }
    .end annotation

    .line 1
    const-string v0, "visitor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0, p2}, LJ7/o;->g(LJ7/Q;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method
