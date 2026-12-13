.class public final LW7/e;
.super Ljava/lang/Object;
.source "LazyJavaAnnotationDescriptor.kt"

# interfaces
.implements LK7/c;
.implements LU7/g;


# static fields
.field public static final synthetic i:[LA7/k;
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
.field public final a:LV7/g;

.field public final b:LZ7/a;

.field public final c:Lz8/j;

.field public final d:Lz8/i;

.field public final e:LY7/a;

.field public final f:Lz8/i;

.field public final g:Z

.field public final h:Z


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    const-class v1, LW7/e;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "fqName"

    .line 10
    .line 11
    const-string v4, "getFqName()Lorg/jetbrains/kotlin/name/FqName;"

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
    move-result-object v3

    .line 26
    const-string v4, "type"

    .line 27
    .line 28
    const-string v5, "getType()Lorg/jetbrains/kotlin/types/SimpleType;"

    .line 29
    .line 30
    invoke-direct {v2, v3, v4, v5}, Lkotlin/jvm/internal/B;-><init>(LA7/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v2}, Lkotlin/jvm/internal/H;->h(Lkotlin/jvm/internal/A;)LA7/m;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    new-instance v3, Lkotlin/jvm/internal/B;

    .line 38
    .line 39
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v4, "allValueArguments"

    .line 44
    .line 45
    const-string v5, "getAllValueArguments()Ljava/util/Map;"

    .line 46
    .line 47
    invoke-direct {v3, v1, v4, v5}, Lkotlin/jvm/internal/B;-><init>(LA7/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v3}, Lkotlin/jvm/internal/H;->h(Lkotlin/jvm/internal/A;)LA7/m;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const/4 v3, 0x3

    .line 55
    new-array v3, v3, [LA7/k;

    .line 56
    .line 57
    const/4 v4, 0x0

    .line 58
    aput-object v0, v3, v4

    .line 59
    .line 60
    const/4 v0, 0x1

    .line 61
    aput-object v2, v3, v0

    .line 62
    .line 63
    const/4 v0, 0x2

    .line 64
    aput-object v1, v3, v0

    .line 65
    .line 66
    sput-object v3, LW7/e;->i:[LA7/k;

    .line 67
    .line 68
    return-void
.end method

.method public constructor <init>(LV7/g;LZ7/a;Z)V
    .locals 2

    const-string v0, "c"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaAnnotation"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LW7/e;->a:LV7/g;

    .line 3
    iput-object p2, p0, LW7/e;->b:LZ7/a;

    .line 4
    invoke-virtual {p1}, LV7/g;->e()Lz8/n;

    move-result-object v0

    new-instance v1, LW7/e$b;

    invoke-direct {v1, p0}, LW7/e$b;-><init>(LW7/e;)V

    invoke-interface {v0, v1}, Lz8/n;->a(Lt7/a;)Lz8/j;

    move-result-object v0

    iput-object v0, p0, LW7/e;->c:Lz8/j;

    .line 5
    invoke-virtual {p1}, LV7/g;->e()Lz8/n;

    move-result-object v0

    new-instance v1, LW7/e$c;

    invoke-direct {v1, p0}, LW7/e$c;-><init>(LW7/e;)V

    invoke-interface {v0, v1}, Lz8/n;->f(Lt7/a;)Lz8/i;

    move-result-object v0

    iput-object v0, p0, LW7/e;->d:Lz8/i;

    .line 6
    invoke-virtual {p1}, LV7/g;->a()LV7/b;

    move-result-object v0

    invoke-virtual {v0}, LV7/b;->t()LY7/b;

    move-result-object v0

    invoke-interface {v0, p2}, LY7/b;->a(LZ7/l;)LY7/a;

    move-result-object v0

    iput-object v0, p0, LW7/e;->e:LY7/a;

    .line 7
    invoke-virtual {p1}, LV7/g;->e()Lz8/n;

    move-result-object p1

    new-instance v0, LW7/e$a;

    invoke-direct {v0, p0}, LW7/e$a;-><init>(LW7/e;)V

    invoke-interface {p1, v0}, Lz8/n;->f(Lt7/a;)Lz8/i;

    move-result-object p1

    iput-object p1, p0, LW7/e;->f:Lz8/i;

    .line 8
    invoke-interface {p2}, LZ7/a;->k()Z

    move-result p1

    iput-boolean p1, p0, LW7/e;->g:Z

    .line 9
    invoke-interface {p2}, LZ7/a;->x()Z

    move-result p1

    if-nez p1, :cond_1

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    iput-boolean p1, p0, LW7/e;->h:Z

    return-void
.end method

.method public synthetic constructor <init>(LV7/g;LZ7/a;ZILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 10
    :cond_0
    invoke-direct {p0, p1, p2, p3}, LW7/e;-><init>(LV7/g;LZ7/a;Z)V

    return-void
.end method

.method public static final synthetic b(LW7/e;Li8/c;)LJ7/e;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LW7/e;->g(Li8/c;)LJ7/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(LW7/e;)LV7/g;
    .locals 0

    .line 1
    iget-object p0, p0, LW7/e;->a:LV7/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LW7/e;)LZ7/a;
    .locals 0

    .line 1
    iget-object p0, p0, LW7/e;->b:LZ7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LW7/e;LZ7/b;)Lo8/g;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LW7/e;->l(LZ7/b;)Lo8/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Li8/f;",
            "Lo8/g<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW7/e;->f:Lz8/i;

    .line 2
    .line 3
    sget-object v1, LW7/e;->i:[LA7/k;

    .line 4
    .line 5
    const/4 v2, 0x2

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
    check-cast v0, Ljava/util/Map;

    .line 13
    .line 14
    return-object v0
.end method

.method public d()Li8/c;
    .locals 3

    .line 1
    iget-object v0, p0, LW7/e;->c:Lz8/j;

    .line 2
    .line 3
    sget-object v1, LW7/e;->i:[LA7/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, Lz8/m;->b(Lz8/j;Ljava/lang/Object;LA7/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Li8/c;

    .line 13
    .line 14
    return-object v0
.end method

.method public final g(Li8/c;)LJ7/e;
    .locals 2

    .line 1
    iget-object v0, p0, LW7/e;->a:LV7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LV7/g;->d()LJ7/H;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1}, Li8/b;->m(Li8/c;)Li8/b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v1, "topLevel(...)"

    .line 12
    .line 13
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, LW7/e;->a:LV7/g;

    .line 17
    .line 18
    invoke-virtual {v1}, LV7/g;->a()LV7/b;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, LV7/b;->b()Lb8/j;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lb8/j;->d()Lw8/k;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Lw8/k;->r()LJ7/K;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v0, p1, v1}, LJ7/x;->c(LJ7/H;Li8/b;LJ7/K;)LJ7/e;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public bridge synthetic getSource()LJ7/b0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW7/e;->h()LY7/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getType()LA8/G;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW7/e;->i()LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()LY7/a;
    .locals 1

    .line 1
    iget-object v0, p0, LW7/e;->e:LY7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()LA8/O;
    .locals 3

    .line 1
    iget-object v0, p0, LW7/e;->d:Lz8/i;

    .line 2
    .line 3
    sget-object v1, LW7/e;->i:[LA7/k;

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
    check-cast v0, LA8/O;

    .line 13
    .line 14
    return-object v0
.end method

.method public final j()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LW7/e;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LW7/e;->g:Z

    .line 2
    .line 3
    return v0
.end method

.method public final l(LZ7/b;)Lo8/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ7/b;",
            ")",
            "Lo8/g<",
            "*>;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, LZ7/o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v0, Lo8/h;->a:Lo8/h;

    .line 7
    .line 8
    check-cast p1, LZ7/o;

    .line 9
    .line 10
    invoke-interface {p1}, LZ7/o;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v2, 0x2

    .line 15
    invoke-static {v0, p1, v1, v2, v1}, Lo8/h;->d(Lo8/h;Ljava/lang/Object;LJ7/H;ILjava/lang/Object;)Lo8/g;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    instance-of v0, p1, LZ7/m;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    check-cast p1, LZ7/m;

    .line 25
    .line 26
    invoke-interface {p1}, LZ7/m;->b()Li8/b;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {p1}, LZ7/m;->d()Li8/f;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p0, v0, p1}, LW7/e;->o(Li8/b;Li8/f;)Lo8/g;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    instance-of v0, p1, LZ7/e;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    check-cast p1, LZ7/e;

    .line 44
    .line 45
    invoke-interface {p1}, LZ7/b;->getName()Li8/f;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    sget-object v0, LS7/B;->c:Li8/f;

    .line 52
    .line 53
    :cond_2
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p1}, LZ7/e;->e()Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p0, v0, p1}, LW7/e;->n(Li8/f;Ljava/util/List;)Lo8/g;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    goto :goto_0

    .line 65
    :cond_3
    instance-of v0, p1, LZ7/c;

    .line 66
    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    check-cast p1, LZ7/c;

    .line 70
    .line 71
    invoke-interface {p1}, LZ7/c;->a()LZ7/a;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p0, p1}, LW7/e;->m(LZ7/a;)Lo8/g;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    goto :goto_0

    .line 80
    :cond_4
    instance-of v0, p1, LZ7/h;

    .line 81
    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    check-cast p1, LZ7/h;

    .line 85
    .line 86
    invoke-interface {p1}, LZ7/h;->c()LZ7/x;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p0, p1}, LW7/e;->p(LZ7/x;)Lo8/g;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    :cond_5
    :goto_0
    return-object v1
.end method

.method public final m(LZ7/a;)Lo8/g;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ7/a;",
            ")",
            "Lo8/g<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lo8/a;

    .line 2
    .line 3
    new-instance v7, LW7/e;

    .line 4
    .line 5
    iget-object v2, p0, LW7/e;->a:LV7/g;

    .line 6
    .line 7
    const/4 v5, 0x4

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    move-object v1, v7

    .line 11
    move-object v3, p1

    .line 12
    invoke-direct/range {v1 .. v6}, LW7/e;-><init>(LV7/g;LZ7/a;ZILkotlin/jvm/internal/h;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v7}, Lo8/a;-><init>(LK7/c;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final n(Li8/f;Ljava/util/List;)Lo8/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/f;",
            "Ljava/util/List<",
            "+",
            "LZ7/b;",
            ">;)",
            "Lo8/g<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LW7/e;->i()LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "<get-type>(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LA8/I;->a(LA8/G;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    return-object p1

    .line 18
    :cond_0
    invoke-static {p0}, Lq8/c;->i(LK7/c;)LJ7/e;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1, v0}, LT7/a;->b(Li8/f;LJ7/e;)LJ7/k0;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    invoke-interface {p1}, LJ7/j0;->getType()LA8/G;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-nez p1, :cond_2

    .line 36
    .line 37
    :cond_1
    iget-object p1, p0, LW7/e;->a:LV7/g;

    .line 38
    .line 39
    invoke-virtual {p1}, LV7/g;->a()LV7/b;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, LV7/b;->m()LJ7/H;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-interface {p1}, LJ7/H;->o()LG7/h;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    sget-object v0, LA8/x0;->INVARIANT:LA8/x0;

    .line 52
    .line 53
    sget-object v1, LC8/j;->UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT:LC8/j;

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    new-array v2, v2, [Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v1, v2}, LC8/k;->d(LC8/j;[Ljava/lang/String;)LC8/h;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {p1, v0, v1}, LG7/h;->l(LA8/x0;LA8/G;)LA8/O;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    :cond_2
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    new-instance v0, Ljava/util/ArrayList;

    .line 70
    .line 71
    const/16 v1, 0xa

    .line 72
    .line 73
    invoke-static {p2, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 78
    .line 79
    .line 80
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_4

    .line 89
    .line 90
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, LZ7/b;

    .line 95
    .line 96
    invoke-virtual {p0, v1}, LW7/e;->l(LZ7/b;)Lo8/g;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    if-nez v1, :cond_3

    .line 101
    .line 102
    new-instance v1, Lo8/s;

    .line 103
    .line 104
    invoke-direct {v1}, Lo8/s;-><init>()V

    .line 105
    .line 106
    .line 107
    :cond_3
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_4
    sget-object p2, Lo8/h;->a:Lo8/h;

    .line 112
    .line 113
    invoke-virtual {p2, v0, p1}, Lo8/h;->a(Ljava/util/List;LA8/G;)Lo8/b;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    return-object p1
.end method

.method public final o(Li8/b;Li8/f;)Lo8/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/b;",
            "Li8/f;",
            ")",
            "Lo8/g<",
            "*>;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Lo8/j;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, Lo8/j;-><init>(Li8/b;Li8/f;)V

    .line 9
    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method public final p(LZ7/x;)Lo8/g;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ7/x;",
            ")",
            "Lo8/g<",
            "*>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lo8/q;->b:Lo8/q$a;

    .line 2
    .line 3
    iget-object v1, p0, LW7/e;->a:LV7/g;

    .line 4
    .line 5
    invoke-virtual {v1}, LV7/g;->g()LX7/d;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, LA8/s0;->COMMON:LA8/s0;

    .line 10
    .line 11
    const/4 v6, 0x7

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    invoke-static/range {v2 .. v7}, LX7/b;->b(LA8/s0;ZZLJ7/g0;ILjava/lang/Object;)LX7/a;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1, p1, v2}, LX7/d;->o(LZ7/x;LX7/a;)LA8/G;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, Lo8/q$a;->a(LA8/G;)Lo8/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Ll8/c;->g:Ll8/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-static {v0, p0, v1, v2, v1}, Ll8/c;->s(Ll8/c;LK7/c;LK7/e;ILjava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
