.class public final Le7/e;
.super Ljava/lang/Object;
.source "LazyJavaAnnotationDescriptor.kt"

# interfaces
.implements LS6/c;
.implements Lc7/g;


# static fields
.field public static final synthetic i:[LI6/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LI6/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Ld7/g;

.field public final b:Lh7/a;

.field public final c:LH7/j;

.field public final d:LH7/i;

.field public final e:Lg7/a;

.field public final f:LH7/i;

.field public final g:Z

.field public final h:Z


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    const-class v1, Le7/e;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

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
    invoke-direct {v0, v2, v3, v4}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v2, Lkotlin/jvm/internal/B;

    .line 21
    .line 22
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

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
    invoke-direct {v2, v3, v4, v5}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v2}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    new-instance v3, Lkotlin/jvm/internal/B;

    .line 38
    .line 39
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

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
    invoke-direct {v3, v1, v4, v5}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v3}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const/4 v3, 0x3

    .line 55
    new-array v3, v3, [LI6/k;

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
    sput-object v3, Le7/e;->i:[LI6/k;

    .line 67
    .line 68
    return-void
.end method

.method public constructor <init>(Ld7/g;Lh7/a;Z)V
    .locals 2

    const-string v0, "c"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaAnnotation"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Le7/e;->a:Ld7/g;

    .line 3
    iput-object p2, p0, Le7/e;->b:Lh7/a;

    .line 4
    invoke-virtual {p1}, Ld7/g;->e()LH7/n;

    move-result-object v0

    new-instance v1, Le7/e$b;

    invoke-direct {v1, p0}, Le7/e$b;-><init>(Le7/e;)V

    invoke-interface {v0, v1}, LH7/n;->d(LB6/a;)LH7/j;

    move-result-object v0

    iput-object v0, p0, Le7/e;->c:LH7/j;

    .line 5
    invoke-virtual {p1}, Ld7/g;->e()LH7/n;

    move-result-object v0

    new-instance v1, Le7/e$c;

    invoke-direct {v1, p0}, Le7/e$c;-><init>(Le7/e;)V

    invoke-interface {v0, v1}, LH7/n;->a(LB6/a;)LH7/i;

    move-result-object v0

    iput-object v0, p0, Le7/e;->d:LH7/i;

    .line 6
    invoke-virtual {p1}, Ld7/g;->a()Ld7/b;

    move-result-object v0

    invoke-virtual {v0}, Ld7/b;->t()Lg7/b;

    move-result-object v0

    invoke-interface {v0, p2}, Lg7/b;->a(Lh7/l;)Lg7/a;

    move-result-object v0

    iput-object v0, p0, Le7/e;->e:Lg7/a;

    .line 7
    invoke-virtual {p1}, Ld7/g;->e()LH7/n;

    move-result-object p1

    new-instance v0, Le7/e$a;

    invoke-direct {v0, p0}, Le7/e$a;-><init>(Le7/e;)V

    invoke-interface {p1, v0}, LH7/n;->a(LB6/a;)LH7/i;

    move-result-object p1

    iput-object p1, p0, Le7/e;->f:LH7/i;

    .line 8
    invoke-interface {p2}, Lh7/a;->k()Z

    move-result p1

    iput-boolean p1, p0, Le7/e;->g:Z

    .line 9
    invoke-interface {p2}, Lh7/a;->x()Z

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
    iput-boolean p1, p0, Le7/e;->h:Z

    return-void
.end method

.method public synthetic constructor <init>(Ld7/g;Lh7/a;ZILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 10
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Le7/e;-><init>(Ld7/g;Lh7/a;Z)V

    return-void
.end method

.method public static final synthetic b(Le7/e;Lq7/c;)LR6/e;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Le7/e;->g(Lq7/c;)LR6/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Le7/e;)Ld7/g;
    .locals 0

    .line 1
    iget-object p0, p0, Le7/e;->a:Ld7/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Le7/e;)Lh7/a;
    .locals 0

    .line 1
    iget-object p0, p0, Le7/e;->b:Lh7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Le7/e;Lh7/b;)Lw7/g;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Le7/e;->l(Lh7/b;)Lw7/g;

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
            "Lq7/f;",
            "Lw7/g<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le7/e;->f:LH7/i;

    .line 2
    .line 3
    sget-object v1, Le7/e;->i:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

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

.method public d()Lq7/c;
    .locals 3

    .line 1
    iget-object v0, p0, Le7/e;->c:LH7/j;

    .line 2
    .line 3
    sget-object v1, Le7/e;->i:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->b(LH7/j;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lq7/c;

    .line 13
    .line 14
    return-object v0
.end method

.method public final g(Lq7/c;)LR6/e;
    .locals 2

    .line 1
    iget-object v0, p0, Le7/e;->a:Ld7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld7/g;->d()LR6/H;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1}, Lq7/b;->m(Lq7/c;)Lq7/b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v1, "topLevel(...)"

    .line 12
    .line 13
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Le7/e;->a:Ld7/g;

    .line 17
    .line 18
    invoke-virtual {v1}, Ld7/g;->a()Ld7/b;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Ld7/b;->b()Lj7/j;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lj7/j;->d()LE7/k;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, LE7/k;->r()LR6/K;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v0, p1, v1}, LR6/x;->c(LR6/H;Lq7/b;LR6/K;)LR6/e;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public bridge synthetic getSource()LR6/b0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Le7/e;->h()Lg7/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic getType()LI7/G;
    .locals 1

    .line 1
    invoke-virtual {p0}, Le7/e;->i()LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Lg7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Le7/e;->e:Lg7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()LI7/O;
    .locals 3

    .line 1
    iget-object v0, p0, Le7/e;->d:LH7/i;

    .line 2
    .line 3
    sget-object v1, Le7/e;->i:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-static {v0, p0, v1}, LH7/m;->a(LH7/i;Ljava/lang/Object;LI6/k;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, LI7/O;

    .line 13
    .line 14
    return-object v0
.end method

.method public final j()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Le7/e;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Le7/e;->g:Z

    .line 2
    .line 3
    return v0
.end method

.method public final l(Lh7/b;)Lw7/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh7/b;",
            ")",
            "Lw7/g<",
            "*>;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lh7/o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v0, Lw7/h;->a:Lw7/h;

    .line 7
    .line 8
    check-cast p1, Lh7/o;

    .line 9
    .line 10
    invoke-interface {p1}, Lh7/o;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v2, 0x2

    .line 15
    invoke-static {v0, p1, v1, v2, v1}, Lw7/h;->d(Lw7/h;Ljava/lang/Object;LR6/H;ILjava/lang/Object;)Lw7/g;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    instance-of v0, p1, Lh7/m;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    check-cast p1, Lh7/m;

    .line 25
    .line 26
    invoke-interface {p1}, Lh7/m;->b()Lq7/b;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {p1}, Lh7/m;->d()Lq7/f;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p0, v0, p1}, Le7/e;->o(Lq7/b;Lq7/f;)Lw7/g;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    instance-of v0, p1, Lh7/e;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    check-cast p1, Lh7/e;

    .line 44
    .line 45
    invoke-interface {p1}, Lh7/b;->getName()Lq7/f;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    sget-object v0, La7/B;->c:Lq7/f;

    .line 52
    .line 53
    :cond_2
    invoke-static {v0}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p1}, Lh7/e;->e()Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p0, v0, p1}, Le7/e;->n(Lq7/f;Ljava/util/List;)Lw7/g;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    goto :goto_0

    .line 65
    :cond_3
    instance-of v0, p1, Lh7/c;

    .line 66
    .line 67
    if-eqz v0, :cond_4

    .line 68
    .line 69
    check-cast p1, Lh7/c;

    .line 70
    .line 71
    invoke-interface {p1}, Lh7/c;->a()Lh7/a;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p0, p1}, Le7/e;->m(Lh7/a;)Lw7/g;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    goto :goto_0

    .line 80
    :cond_4
    instance-of v0, p1, Lh7/h;

    .line 81
    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    check-cast p1, Lh7/h;

    .line 85
    .line 86
    invoke-interface {p1}, Lh7/h;->c()Lh7/x;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p0, p1}, Le7/e;->p(Lh7/x;)Lw7/g;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    :cond_5
    :goto_0
    return-object v1
.end method

.method public final m(Lh7/a;)Lw7/g;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh7/a;",
            ")",
            "Lw7/g<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lw7/a;

    .line 2
    .line 3
    new-instance v7, Le7/e;

    .line 4
    .line 5
    iget-object v2, p0, Le7/e;->a:Ld7/g;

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
    invoke-direct/range {v1 .. v6}, Le7/e;-><init>(Ld7/g;Lh7/a;ZILkotlin/jvm/internal/h;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v7}, Lw7/a;-><init>(LS6/c;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final n(Lq7/f;Ljava/util/List;)Lw7/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/f;",
            "Ljava/util/List<",
            "+",
            "Lh7/b;",
            ">;)",
            "Lw7/g<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Le7/e;->i()LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "<get-type>(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, LI7/I;->a(LI7/G;)Z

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
    invoke-static {p0}, Ly7/c;->i(LS6/c;)LR6/e;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1, v0}, Lb7/a;->b(Lq7/f;LR6/e;)LR6/k0;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    invoke-interface {p1}, LR6/j0;->getType()LI7/G;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-nez p1, :cond_2

    .line 36
    .line 37
    :cond_1
    iget-object p1, p0, Le7/e;->a:Ld7/g;

    .line 38
    .line 39
    invoke-virtual {p1}, Ld7/g;->a()Ld7/b;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Ld7/b;->m()LR6/H;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-interface {p1}, LR6/H;->n()LO6/h;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    sget-object v0, LI7/x0;->INVARIANT:LI7/x0;

    .line 52
    .line 53
    sget-object v1, LK7/j;->UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT:LK7/j;

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    new-array v2, v2, [Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v1, v2}, LK7/k;->d(LK7/j;[Ljava/lang/String;)LK7/h;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {p1, v0, v1}, LO6/h;->l(LI7/x0;LI7/G;)LI7/O;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    :cond_2
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    new-instance v0, Ljava/util/ArrayList;

    .line 70
    .line 71
    const/16 v1, 0xa

    .line 72
    .line 73
    invoke-static {p2, v1}, Ln6/q;->x(Ljava/lang/Iterable;I)I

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
    check-cast v1, Lh7/b;

    .line 95
    .line 96
    invoke-virtual {p0, v1}, Le7/e;->l(Lh7/b;)Lw7/g;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    if-nez v1, :cond_3

    .line 101
    .line 102
    new-instance v1, Lw7/s;

    .line 103
    .line 104
    invoke-direct {v1}, Lw7/s;-><init>()V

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
    sget-object p2, Lw7/h;->a:Lw7/h;

    .line 112
    .line 113
    invoke-virtual {p2, v0, p1}, Lw7/h;->a(Ljava/util/List;LI7/G;)Lw7/b;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    return-object p1
.end method

.method public final o(Lq7/b;Lq7/f;)Lw7/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/b;",
            "Lq7/f;",
            ")",
            "Lw7/g<",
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
    new-instance v0, Lw7/j;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, Lw7/j;-><init>(Lq7/b;Lq7/f;)V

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

.method public final p(Lh7/x;)Lw7/g;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh7/x;",
            ")",
            "Lw7/g<",
            "*>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lw7/q;->b:Lw7/q$a;

    .line 2
    .line 3
    iget-object v1, p0, Le7/e;->a:Ld7/g;

    .line 4
    .line 5
    invoke-virtual {v1}, Ld7/g;->g()Lf7/d;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, LI7/s0;->COMMON:LI7/s0;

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
    invoke-static/range {v2 .. v7}, Lf7/b;->b(LI7/s0;ZZLR6/g0;ILjava/lang/Object;)Lf7/a;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1, p1, v2}, Lf7/d;->o(Lh7/x;Lf7/a;)LI7/G;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, Lw7/q$a;->a(LI7/G;)Lw7/g;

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
    sget-object v0, Lt7/c;->g:Lt7/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-static {v0, p0, v1, v2, v1}, Lt7/c;->s(Lt7/c;LS6/c;LS6/e;ILjava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
