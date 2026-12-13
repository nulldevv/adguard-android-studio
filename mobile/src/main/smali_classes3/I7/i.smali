.class public final LI7/i;
.super Ljava/lang/Object;
.source "JvmBuiltInsCustomizer.kt"

# interfaces
.implements LL7/a;
.implements LL7/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI7/i$a;,
        LI7/i$b;
    }
.end annotation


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
.field public final a:LJ7/H;

.field public final b:LI7/d;

.field public final c:Lz8/i;

.field public final d:LA8/G;

.field public final e:Lz8/i;

.field public final f:Lz8/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz8/a<",
            "Li8/c;",
            "LJ7/e;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Lz8/i;

.field public final h:Lz8/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz8/g<",
            "Le7/n<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LK7/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    const-class v1, LI7/i;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "settings"

    .line 10
    .line 11
    const-string v4, "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;"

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
    const-string v4, "cloneableType"

    .line 27
    .line 28
    const-string v5, "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;"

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
    const-string v4, "notConsideredDeprecation"

    .line 44
    .line 45
    const-string v5, "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"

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
    sput-object v3, LI7/i;->i:[LA7/k;

    .line 67
    .line 68
    return-void
.end method

.method public constructor <init>(LJ7/H;Lz8/n;Lt7/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ7/H;",
            "Lz8/n;",
            "Lt7/a<",
            "LI7/f$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "moduleDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "storageManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "settingsComputation"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LI7/i;->a:LJ7/H;

    .line 20
    .line 21
    sget-object p1, LI7/d;->a:LI7/d;

    .line 22
    .line 23
    iput-object p1, p0, LI7/i;->b:LI7/d;

    .line 24
    .line 25
    invoke-interface {p2, p3}, Lz8/n;->f(Lt7/a;)Lz8/i;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, LI7/i;->c:Lz8/i;

    .line 30
    .line 31
    invoke-virtual {p0, p2}, LI7/i;->l(Lz8/n;)LA8/G;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, LI7/i;->d:LA8/G;

    .line 36
    .line 37
    new-instance p1, LI7/i$c;

    .line 38
    .line 39
    invoke-direct {p1, p0, p2}, LI7/i$c;-><init>(LI7/i;Lz8/n;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p2, p1}, Lz8/n;->f(Lt7/a;)Lz8/i;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, LI7/i;->e:Lz8/i;

    .line 47
    .line 48
    invoke-interface {p2}, Lz8/n;->d()Lz8/a;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, LI7/i;->f:Lz8/a;

    .line 53
    .line 54
    new-instance p1, LI7/i$k;

    .line 55
    .line 56
    invoke-direct {p1, p0}, LI7/i$k;-><init>(LI7/i;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p2, p1}, Lz8/n;->f(Lt7/a;)Lz8/i;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p1, p0, LI7/i;->g:Lz8/i;

    .line 64
    .line 65
    new-instance p1, LI7/i$f;

    .line 66
    .line 67
    invoke-direct {p1, p0}, LI7/i$f;-><init>(LI7/i;)V

    .line 68
    .line 69
    .line 70
    invoke-interface {p2, p1}, Lz8/n;->h(Lkotlin/jvm/functions/Function1;)Lz8/g;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iput-object p1, p0, LI7/i;->h:Lz8/g;

    .line 75
    .line 76
    return-void
.end method

.method public static final synthetic f(LI7/i;)LI7/d;
    .locals 0

    .line 1
    iget-object p0, p0, LI7/i;->b:LI7/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(LI7/i;)LJ7/H;
    .locals 0

    .line 1
    iget-object p0, p0, LI7/i;->a:LJ7/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(LI7/i;)LI7/f$b;
    .locals 0

    .line 1
    invoke-virtual {p0}, LI7/i;->u()LI7/f$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(LJ7/b;)Ljava/lang/Iterable;
    .locals 0

    .line 1
    invoke-static {p0}, LI7/i;->w(LJ7/b;)Ljava/lang/Iterable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(LI7/i;LJ7/e;)Ljava/lang/Iterable;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LI7/i;->s(LI7/i;LJ7/e;)Ljava/lang/Iterable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final o(LJ7/l;LA8/q0;LJ7/l;)Z
    .locals 0

    .line 1
    invoke-interface {p2, p1}, LJ7/l;->c(LA8/q0;)LJ7/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, Lm8/l;->x(LJ7/a;LJ7/a;)Lm8/l$i$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Lm8/l$i$a;->OVERRIDABLE:Lm8/l$i$a;

    .line 10
    .line 11
    if-ne p0, p1, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :goto_0
    return p0
.end method

.method public static final s(LI7/i;LJ7/e;)Ljava/lang/Iterable;
    .locals 4

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, LJ7/h;->h()LA8/h0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p1}, LA8/h0;->p()Ljava/util/Collection;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v0, "getSupertypes(...)"

    .line 15
    .line 16
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_5

    .line 33
    .line 34
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, LA8/G;

    .line 39
    .line 40
    invoke-virtual {v1}, LA8/G;->J0()LA8/h0;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v1}, LA8/h0;->r()LJ7/h;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const/4 v2, 0x0

    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    invoke-interface {v1}, LJ7/h;->a()LJ7/h;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    move-object v1, v2

    .line 57
    :goto_1
    instance-of v3, v1, LJ7/e;

    .line 58
    .line 59
    if-eqz v3, :cond_2

    .line 60
    .line 61
    check-cast v1, LJ7/e;

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    move-object v1, v2

    .line 65
    :goto_2
    if-nez v1, :cond_3

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_3
    invoke-virtual {p0, v1}, LI7/i;->q(LJ7/e;)LW7/f;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    if-eqz v2, :cond_4

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    move-object v2, v1

    .line 76
    :goto_3
    if-eqz v2, :cond_0

    .line 77
    .line 78
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_5
    return-object v0
.end method

.method public static final w(LJ7/b;)Ljava/lang/Iterable;
    .locals 0

    .line 1
    invoke-interface {p0}, LJ7/b;->a()LJ7/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LJ7/b;->e()Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public a(LJ7/e;)Ljava/util/Collection;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ7/e;",
            ")",
            "Ljava/util/Collection<",
            "LA8/G;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "classDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lq8/c;->m(LJ7/m;)Li8/d;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, LI7/l;->a:LI7/l;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, LI7/l;->j(Li8/d;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, LI7/i;->n()LA8/O;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string v0, "<get-cloneableType>(...)"

    .line 23
    .line 24
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, LI7/i;->d:LA8/G;

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    new-array v1, v1, [LA8/G;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    aput-object p1, v1, v2

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    aput-object v0, v1, p1

    .line 37
    .line 38
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-virtual {v0, p1}, LI7/l;->k(Li8/d;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    iget-object p1, p0, LI7/i;->d:LA8/G;

    .line 50
    .line 51
    invoke-static {p1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    :goto_0
    return-object p1
.end method

.method public b(Li8/f;LJ7/e;)Ljava/util/Collection;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/f;",
            "LJ7/e;",
            ")",
            "Ljava/util/Collection<",
            "LJ7/a0;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "classDescriptor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LI7/a;->e:LI7/a$a;

    .line 12
    .line 13
    invoke-virtual {v0}, LI7/a$a;->a()Li8/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_3

    .line 22
    .line 23
    instance-of v0, p2, Ly8/d;

    .line 24
    .line 25
    if-eqz v0, :cond_3

    .line 26
    .line 27
    invoke-static {p2}, LG7/h;->e0(LJ7/e;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    check-cast p2, Ly8/d;

    .line 34
    .line 35
    invoke-virtual {p2}, Ly8/d;->X0()Ld8/c;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Ld8/c;->I0()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v1, "getFunctionList(...)"

    .line 44
    .line 45
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    instance-of v1, v0, Ljava/util/Collection;

    .line 49
    .line 50
    if-eqz v1, :cond_0

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_0

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_2

    .line 68
    .line 69
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Ld8/i;

    .line 74
    .line 75
    invoke-virtual {p2}, Ly8/d;->W0()Lw8/m;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v2}, Lw8/m;->g()Lf8/c;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v1}, Ld8/i;->e0()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    invoke-static {v2, v1}, Lw8/y;->b(Lf8/c;I)Li8/f;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    sget-object v2, LI7/a;->e:LI7/a$a;

    .line 92
    .line 93
    invoke-virtual {v2}, LI7/a$a;->a()Li8/f;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_1

    .line 102
    .line 103
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    return-object p1

    .line 108
    :cond_2
    :goto_0
    invoke-virtual {p0}, LI7/i;->n()LA8/O;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v0}, LA8/G;->p()Lt8/h;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    sget-object v1, LR7/d;->FROM_BUILTINS:LR7/d;

    .line 117
    .line 118
    invoke-interface {v0, p1, v1}, Lt8/h;->c(Li8/f;LR7/b;)Ljava/util/Collection;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-static {p1}, Lf7/q;->L0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    check-cast p1, LJ7/a0;

    .line 127
    .line 128
    invoke-virtual {p0, p2, p1}, LI7/i;->k(Ly8/d;LJ7/a0;)LJ7/a0;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-static {p1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    return-object p1

    .line 137
    :cond_3
    invoke-virtual {p0}, LI7/i;->u()LI7/f$b;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v0}, LI7/f$b;->b()Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-nez v0, :cond_4

    .line 146
    .line 147
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    return-object p1

    .line 152
    :cond_4
    new-instance v0, LI7/i$h;

    .line 153
    .line 154
    invoke-direct {v0, p1}, LI7/i$h;-><init>(Li8/f;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0, p2, v0}, LI7/i;->m(LJ7/e;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    new-instance v0, Ljava/util/ArrayList;

    .line 162
    .line 163
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 164
    .line 165
    .line 166
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    :cond_5
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-eqz v1, :cond_d

    .line 175
    .line 176
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    check-cast v1, LJ7/a0;

    .line 181
    .line 182
    invoke-interface {v1}, LJ7/y;->b()LJ7/m;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    const-string v3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 187
    .line 188
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    check-cast v2, LJ7/e;

    .line 192
    .line 193
    invoke-static {v2, p2}, LI7/m;->a(LJ7/e;LJ7/e;)LA8/i0;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    invoke-virtual {v2}, LA8/o0;->c()LA8/q0;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    invoke-interface {v1, v2}, LJ7/y;->c(LA8/q0;)LJ7/y;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    const-string v3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor"

    .line 206
    .line 207
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    check-cast v2, LJ7/a0;

    .line 211
    .line 212
    invoke-interface {v2}, LJ7/a0;->s()LJ7/y$a;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-interface {v2, p2}, LJ7/y$a;->j(LJ7/m;)LJ7/y$a;

    .line 217
    .line 218
    .line 219
    invoke-interface {p2}, LJ7/e;->F0()LJ7/Y;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    invoke-interface {v2, v3}, LJ7/y$a;->d(LJ7/Y;)LJ7/y$a;

    .line 224
    .line 225
    .line 226
    invoke-interface {v2}, LJ7/y$a;->e()LJ7/y$a;

    .line 227
    .line 228
    .line 229
    invoke-virtual {p0, v1}, LI7/i;->r(LJ7/y;)LI7/i$a;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    sget-object v4, LI7/i$b;->a:[I

    .line 234
    .line 235
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 236
    .line 237
    .line 238
    move-result v3

    .line 239
    aget v3, v4, v3

    .line 240
    .line 241
    const/4 v4, 0x1

    .line 242
    const/4 v5, 0x0

    .line 243
    if-eq v3, v4, :cond_a

    .line 244
    .line 245
    const/4 v4, 0x2

    .line 246
    if-eq v3, v4, :cond_7

    .line 247
    .line 248
    const/4 v1, 0x3

    .line 249
    if-eq v3, v1, :cond_6

    .line 250
    .line 251
    const/4 v1, 0x4

    .line 252
    if-eq v3, v1, :cond_c

    .line 253
    .line 254
    goto/16 :goto_3

    .line 255
    .line 256
    :cond_6
    invoke-virtual {p0}, LI7/i;->t()LK7/g;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    invoke-interface {v2, v1}, LJ7/y$a;->n(LK7/g;)LJ7/y$a;

    .line 261
    .line 262
    .line 263
    goto :goto_3

    .line 264
    :cond_7
    invoke-interface {v1}, LJ7/J;->getName()Li8/f;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    invoke-static {}, LI7/j;->a()Li8/f;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v4

    .line 276
    if-eqz v4, :cond_8

    .line 277
    .line 278
    iget-object v3, p0, LI7/i;->h:Lz8/g;

    .line 279
    .line 280
    invoke-interface {v1}, LJ7/J;->getName()Li8/f;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-virtual {v1}, Li8/f;->d()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    const-string v4, "first"

    .line 289
    .line 290
    invoke-static {v1, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    invoke-interface {v3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    check-cast v1, LK7/g;

    .line 299
    .line 300
    goto :goto_2

    .line 301
    :cond_8
    invoke-static {}, LI7/j;->b()Li8/f;

    .line 302
    .line 303
    .line 304
    move-result-object v4

    .line 305
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    if-eqz v3, :cond_9

    .line 310
    .line 311
    iget-object v3, p0, LI7/i;->h:Lz8/g;

    .line 312
    .line 313
    invoke-interface {v1}, LJ7/J;->getName()Li8/f;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    invoke-virtual {v1}, Li8/f;->d()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    const-string v4, "last"

    .line 322
    .line 323
    invoke-static {v1, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    invoke-interface {v3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    check-cast v1, LK7/g;

    .line 332
    .line 333
    :goto_2
    invoke-interface {v2, v1}, LJ7/y$a;->n(LK7/g;)LJ7/y$a;

    .line 334
    .line 335
    .line 336
    goto :goto_3

    .line 337
    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 338
    .line 339
    new-instance p2, Ljava/lang/StringBuilder;

    .line 340
    .line 341
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 342
    .line 343
    .line 344
    const-string v0, "Unexpected name: "

    .line 345
    .line 346
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 347
    .line 348
    .line 349
    invoke-interface {v1}, LJ7/J;->getName()Li8/f;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object p2

    .line 360
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object p2

    .line 364
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    throw p1

    .line 368
    :cond_a
    invoke-static {p2}, LJ7/F;->a(LJ7/e;)Z

    .line 369
    .line 370
    .line 371
    move-result v1

    .line 372
    if-eqz v1, :cond_b

    .line 373
    .line 374
    goto :goto_4

    .line 375
    :cond_b
    invoke-interface {v2}, LJ7/y$a;->h()LJ7/y$a;

    .line 376
    .line 377
    .line 378
    :goto_3
    invoke-interface {v2}, LJ7/y$a;->build()LJ7/y;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 383
    .line 384
    .line 385
    move-object v5, v1

    .line 386
    check-cast v5, LJ7/a0;

    .line 387
    .line 388
    :cond_c
    :goto_4
    if-eqz v5, :cond_5

    .line 389
    .line 390
    invoke-interface {v0, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    goto/16 :goto_1

    .line 394
    .line 395
    :cond_d
    return-object v0
.end method

.method public c(LJ7/e;)Ljava/util/Collection;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ7/e;",
            ")",
            "Ljava/util/Collection<",
            "LJ7/d;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "classDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, LJ7/e;->j()LJ7/f;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, LJ7/f;->CLASS:LJ7/f;

    .line 11
    .line 12
    if-ne v0, v1, :cond_a

    .line 13
    .line 14
    invoke-virtual {p0}, LI7/i;->u()LI7/f$b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LI7/f$b;->b()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto/16 :goto_3

    .line 25
    .line 26
    :cond_0
    invoke-virtual {p0, p1}, LI7/i;->q(LJ7/e;)LW7/f;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1

    .line 37
    :cond_1
    iget-object v1, p0, LI7/i;->b:LI7/d;

    .line 38
    .line 39
    invoke-static {v0}, Lq8/c;->l(LJ7/m;)Li8/c;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    sget-object v3, LI7/b;->h:LI7/b$a;

    .line 44
    .line 45
    invoke-virtual {v3}, LI7/b$a;->a()LG7/h;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    const/4 v5, 0x4

    .line 50
    const/4 v6, 0x0

    .line 51
    const/4 v4, 0x0

    .line 52
    invoke-static/range {v1 .. v6}, LI7/d;->f(LI7/d;Li8/c;LG7/h;Ljava/lang/Integer;ILjava/lang/Object;)LJ7/e;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    if-nez v1, :cond_2

    .line 57
    .line 58
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1

    .line 63
    :cond_2
    invoke-static {v1, v0}, LI7/m;->a(LJ7/e;LJ7/e;)LA8/i0;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2}, LA8/o0;->c()LA8/q0;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v0}, LW7/f;->L0()Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    new-instance v4, Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    :cond_3
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    const/4 v6, 0x0

    .line 89
    const/4 v7, 0x3

    .line 90
    const/4 v8, 0x0

    .line 91
    if-eqz v5, :cond_7

    .line 92
    .line 93
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    move-object v9, v5

    .line 98
    check-cast v9, LJ7/d;

    .line 99
    .line 100
    invoke-interface {v9}, LJ7/D;->getVisibility()LJ7/u;

    .line 101
    .line 102
    .line 103
    move-result-object v10

    .line 104
    invoke-virtual {v10}, LJ7/u;->d()Z

    .line 105
    .line 106
    .line 107
    move-result v10

    .line 108
    if-eqz v10, :cond_3

    .line 109
    .line 110
    invoke-interface {v1}, LJ7/e;->g()Ljava/util/Collection;

    .line 111
    .line 112
    .line 113
    move-result-object v10

    .line 114
    const-string v11, "getConstructors(...)"

    .line 115
    .line 116
    invoke-static {v10, v11}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    instance-of v11, v10, Ljava/util/Collection;

    .line 120
    .line 121
    if-eqz v11, :cond_4

    .line 122
    .line 123
    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    .line 124
    .line 125
    .line 126
    move-result v11

    .line 127
    if-eqz v11, :cond_4

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_4
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 131
    .line 132
    .line 133
    move-result-object v10

    .line 134
    :cond_5
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 135
    .line 136
    .line 137
    move-result v11

    .line 138
    if-eqz v11, :cond_6

    .line 139
    .line 140
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v11

    .line 144
    check-cast v11, LJ7/d;

    .line 145
    .line 146
    invoke-static {v11}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-static {v11, v2, v9}, LI7/i;->o(LJ7/l;LA8/q0;LJ7/l;)Z

    .line 150
    .line 151
    .line 152
    move-result v11

    .line 153
    if-eqz v11, :cond_5

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_6
    :goto_1
    invoke-virtual {p0, v9, p1}, LI7/i;->x(LJ7/l;LJ7/e;)Z

    .line 157
    .line 158
    .line 159
    move-result v10

    .line 160
    if-nez v10, :cond_3

    .line 161
    .line 162
    invoke-static {v9}, LG7/h;->k0(LJ7/m;)Z

    .line 163
    .line 164
    .line 165
    move-result v10

    .line 166
    if-nez v10, :cond_3

    .line 167
    .line 168
    sget-object v10, LI7/l;->a:LI7/l;

    .line 169
    .line 170
    invoke-virtual {v10}, LI7/l;->e()Ljava/util/Set;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    sget-object v11, Lb8/A;->a:Lb8/A;

    .line 175
    .line 176
    invoke-static {v9, v8, v8, v7, v6}, Lb8/y;->c(LJ7/y;ZZILjava/lang/Object;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    invoke-static {v11, v0, v6}, Lb8/x;->a(Lb8/A;LJ7/e;Ljava/lang/String;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v6

    .line 184
    invoke-interface {v10, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v6

    .line 188
    if-nez v6, :cond_3

    .line 189
    .line 190
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    goto :goto_0

    .line 194
    :cond_7
    new-instance v1, Ljava/util/ArrayList;

    .line 195
    .line 196
    const/16 v3, 0xa

    .line 197
    .line 198
    invoke-static {v4, v3}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 203
    .line 204
    .line 205
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    if-eqz v4, :cond_9

    .line 214
    .line 215
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    check-cast v4, LJ7/d;

    .line 220
    .line 221
    invoke-interface {v4}, LJ7/y;->s()LJ7/y$a;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    invoke-interface {v5, p1}, LJ7/y$a;->j(LJ7/m;)LJ7/y$a;

    .line 226
    .line 227
    .line 228
    invoke-interface {p1}, LJ7/e;->r()LA8/O;

    .line 229
    .line 230
    .line 231
    move-result-object v9

    .line 232
    invoke-interface {v5, v9}, LJ7/y$a;->s(LA8/G;)LJ7/y$a;

    .line 233
    .line 234
    .line 235
    invoke-interface {v5}, LJ7/y$a;->e()LJ7/y$a;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v2}, LA8/q0;->j()LA8/o0;

    .line 239
    .line 240
    .line 241
    move-result-object v9

    .line 242
    invoke-interface {v5, v9}, LJ7/y$a;->b(LA8/o0;)LJ7/y$a;

    .line 243
    .line 244
    .line 245
    sget-object v9, LI7/l;->a:LI7/l;

    .line 246
    .line 247
    invoke-virtual {v9}, LI7/l;->h()Ljava/util/Set;

    .line 248
    .line 249
    .line 250
    move-result-object v9

    .line 251
    sget-object v10, Lb8/A;->a:Lb8/A;

    .line 252
    .line 253
    invoke-static {v4, v8, v8, v7, v6}, Lb8/y;->c(LJ7/y;ZZILjava/lang/Object;)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    invoke-static {v10, v0, v4}, Lb8/x;->a(Lb8/A;LJ7/e;Ljava/lang/String;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    invoke-interface {v9, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    if-nez v4, :cond_8

    .line 266
    .line 267
    invoke-virtual {p0}, LI7/i;->t()LK7/g;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    invoke-interface {v5, v4}, LJ7/y$a;->n(LK7/g;)LJ7/y$a;

    .line 272
    .line 273
    .line 274
    :cond_8
    invoke-interface {v5}, LJ7/y$a;->build()LJ7/y;

    .line 275
    .line 276
    .line 277
    move-result-object v4

    .line 278
    const-string v5, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor"

    .line 279
    .line 280
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    check-cast v4, LJ7/d;

    .line 284
    .line 285
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    goto :goto_2

    .line 289
    :cond_9
    return-object v1

    .line 290
    :cond_a
    :goto_3
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    return-object p1
.end method

.method public d(LJ7/e;LJ7/a0;)Z
    .locals 6

    .line 1
    const-string v0, "classDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "functionDescriptor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, LI7/i;->q(LJ7/e;)LW7/f;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v0, 0x1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    return v0

    .line 19
    :cond_0
    invoke-interface {p2}, LK7/a;->getAnnotations()LK7/g;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {}, LL7/d;->a()Li8/c;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-interface {v1, v2}, LK7/g;->E0(Li8/c;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    return v0

    .line 34
    :cond_1
    invoke-virtual {p0}, LI7/i;->u()LI7/f$b;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, LI7/f$b;->b()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/4 v2, 0x0

    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    return v2

    .line 46
    :cond_2
    const/4 v1, 0x3

    .line 47
    const/4 v3, 0x0

    .line 48
    invoke-static {p2, v2, v2, v1, v3}, Lb8/y;->c(LJ7/y;ZZILjava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {p1}, LW7/f;->P0()LW7/g;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-interface {p2}, LJ7/J;->getName()Li8/f;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    const-string v5, "getName(...)"

    .line 61
    .line 62
    invoke-static {p2, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    sget-object v5, LR7/d;->FROM_BUILTINS:LR7/d;

    .line 66
    .line 67
    invoke-virtual {p1, p2, v5}, LW7/g;->c(Li8/f;LR7/b;)Ljava/util/Collection;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    instance-of p2, p1, Ljava/util/Collection;

    .line 72
    .line 73
    if-eqz p2, :cond_4

    .line 74
    .line 75
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    if-eqz p2, :cond_4

    .line 80
    .line 81
    :cond_3
    move v0, v2

    .line 82
    goto :goto_0

    .line 83
    :cond_4
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    :cond_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 88
    .line 89
    .line 90
    move-result p2

    .line 91
    if-eqz p2, :cond_3

    .line 92
    .line 93
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    check-cast p2, LJ7/a0;

    .line 98
    .line 99
    invoke-static {p2, v2, v2, v1, v3}, Lb8/y;->c(LJ7/y;ZZILjava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    invoke-static {p2, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    if-eqz p2, :cond_5

    .line 108
    .line 109
    :goto_0
    return v0
.end method

.method public bridge synthetic e(LJ7/e;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI7/i;->p(LJ7/e;)Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final k(Ly8/d;LJ7/a0;)LJ7/a0;
    .locals 1

    .line 1
    invoke-interface {p2}, LJ7/a0;->s()LJ7/y$a;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p2, p1}, LJ7/y$a;->j(LJ7/m;)LJ7/y$a;

    .line 6
    .line 7
    .line 8
    sget-object v0, LJ7/t;->e:LJ7/u;

    .line 9
    .line 10
    invoke-interface {p2, v0}, LJ7/y$a;->k(LJ7/u;)LJ7/y$a;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, LM7/a;->r()LA8/O;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {p2, v0}, LJ7/y$a;->s(LA8/G;)LJ7/y$a;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, LM7/a;->F0()LJ7/Y;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p2, p1}, LJ7/y$a;->d(LJ7/Y;)LJ7/y$a;

    .line 25
    .line 26
    .line 27
    invoke-interface {p2}, LJ7/y$a;->build()LJ7/y;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    check-cast p1, LJ7/a0;

    .line 35
    .line 36
    return-object p1
.end method

.method public final l(Lz8/n;)LA8/G;
    .locals 12

    .line 1
    iget-object v0, p0, LI7/i;->a:LJ7/H;

    .line 2
    .line 3
    new-instance v1, Li8/c;

    .line 4
    .line 5
    const-string v2, "java.io"

    .line 6
    .line 7
    invoke-direct {v1, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v4, LI7/i$d;

    .line 11
    .line 12
    invoke-direct {v4, v0, v1}, LI7/i$d;-><init>(LJ7/H;Li8/c;)V

    .line 13
    .line 14
    .line 15
    new-instance v0, LA8/J;

    .line 16
    .line 17
    new-instance v1, LI7/i$e;

    .line 18
    .line 19
    invoke-direct {v1, p0}, LI7/i$e;-><init>(LI7/i;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {v0, p1, v1}, LA8/J;-><init>(Lz8/n;Lt7/a;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v8

    .line 29
    new-instance v0, LM7/h;

    .line 30
    .line 31
    const-string v1, "Serializable"

    .line 32
    .line 33
    invoke-static {v1}, Li8/f;->j(Ljava/lang/String;)Li8/f;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    sget-object v6, LJ7/E;->ABSTRACT:LJ7/E;

    .line 38
    .line 39
    sget-object v7, LJ7/f;->INTERFACE:LJ7/f;

    .line 40
    .line 41
    sget-object v9, LJ7/b0;->a:LJ7/b0;

    .line 42
    .line 43
    const/4 v10, 0x0

    .line 44
    move-object v3, v0

    .line 45
    move-object v11, p1

    .line 46
    invoke-direct/range {v3 .. v11}, LM7/h;-><init>(LJ7/m;Li8/f;LJ7/E;LJ7/f;Ljava/util/Collection;LJ7/b0;ZLz8/n;)V

    .line 47
    .line 48
    .line 49
    sget-object p1, Lt8/h$b;->b:Lt8/h$b;

    .line 50
    .line 51
    invoke-static {}, Lf7/V;->d()Ljava/util/Set;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-virtual {v0, p1, v1, v2}, LM7/h;->H0(Lt8/h;Ljava/util/Set;LJ7/d;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, LM7/a;->r()LA8/O;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-string v0, "getDefaultType(...)"

    .line 64
    .line 65
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-object p1
.end method

.method public final m(LJ7/e;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ7/e;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lt8/h;",
            "+",
            "Ljava/util/Collection<",
            "+",
            "LJ7/a0;",
            ">;>;)",
            "Ljava/util/Collection<",
            "LJ7/a0;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LI7/i;->q(LJ7/e;)LW7/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    iget-object v1, p0, LI7/i;->b:LI7/d;

    .line 13
    .line 14
    invoke-static {v0}, Lq8/c;->l(LJ7/m;)Li8/c;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    sget-object v3, LI7/b;->h:LI7/b$a;

    .line 19
    .line 20
    invoke-virtual {v3}, LI7/b$a;->a()LG7/h;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v1, v2, v3}, LI7/d;->g(Li8/c;LG7/h;)Ljava/util/Collection;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, Lf7/q;->x0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, LJ7/e;

    .line 33
    .line 34
    if-nez v2, :cond_1

    .line 35
    .line 36
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_1
    sget-object v3, LK8/g;->j:LK8/g$b;

    .line 42
    .line 43
    new-instance v4, Ljava/util/ArrayList;

    .line 44
    .line 45
    const/16 v5, 0xa

    .line 46
    .line 47
    invoke-static {v1, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_2

    .line 63
    .line 64
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    check-cast v5, LJ7/e;

    .line 69
    .line 70
    invoke-static {v5}, Lq8/c;->l(LJ7/m;)Li8/c;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    invoke-virtual {v3, v4}, LK8/g$b;->b(Ljava/util/Collection;)LK8/g;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iget-object v3, p0, LI7/i;->b:LI7/d;

    .line 83
    .line 84
    invoke-virtual {v3, p1}, LI7/d;->c(LJ7/e;)Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    iget-object v3, p0, LI7/i;->f:Lz8/a;

    .line 89
    .line 90
    invoke-static {v0}, Lq8/c;->l(LJ7/m;)Li8/c;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    new-instance v5, LI7/i$g;

    .line 95
    .line 96
    invoke-direct {v5, v0, v2}, LI7/i$g;-><init>(LW7/f;LJ7/e;)V

    .line 97
    .line 98
    .line 99
    invoke-interface {v3, v4, v5}, Lz8/a;->a(Ljava/lang/Object;Lt7/a;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    check-cast v0, LJ7/e;

    .line 104
    .line 105
    invoke-interface {v0}, LJ7/e;->x0()Lt8/h;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    const-string v2, "getUnsubstitutedMemberScope(...)"

    .line 110
    .line 111
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    check-cast p2, Ljava/lang/Iterable;

    .line 119
    .line 120
    new-instance v0, Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    :cond_3
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_a

    .line 134
    .line 135
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    move-object v3, v2

    .line 140
    check-cast v3, LJ7/a0;

    .line 141
    .line 142
    invoke-interface {v3}, LJ7/b;->j()LJ7/b$a;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    sget-object v5, LJ7/b$a;->DECLARATION:LJ7/b$a;

    .line 147
    .line 148
    if-eq v4, v5, :cond_4

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_4
    invoke-interface {v3}, LJ7/D;->getVisibility()LJ7/u;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    invoke-virtual {v4}, LJ7/u;->d()Z

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    if-nez v4, :cond_5

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_5
    invoke-static {v3}, LG7/h;->k0(LJ7/m;)Z

    .line 163
    .line 164
    .line 165
    move-result v4

    .line 166
    if-eqz v4, :cond_6

    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_6
    invoke-interface {v3}, LJ7/y;->e()Ljava/util/Collection;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    const-string v5, "getOverriddenDescriptors(...)"

    .line 174
    .line 175
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    instance-of v5, v4, Ljava/util/Collection;

    .line 179
    .line 180
    if-eqz v5, :cond_7

    .line 181
    .line 182
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 183
    .line 184
    .line 185
    move-result v5

    .line 186
    if-eqz v5, :cond_7

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_7
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    :cond_8
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    if-eqz v5, :cond_9

    .line 198
    .line 199
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    check-cast v5, LJ7/y;

    .line 204
    .line 205
    invoke-interface {v5}, LJ7/y;->b()LJ7/m;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    const-string v6, "getContainingDeclaration(...)"

    .line 210
    .line 211
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-static {v5}, Lq8/c;->l(LJ7/m;)Li8/c;

    .line 215
    .line 216
    .line 217
    move-result-object v5

    .line 218
    invoke-virtual {v1, v5}, LK8/g;->contains(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v5

    .line 222
    if-eqz v5, :cond_8

    .line 223
    .line 224
    goto :goto_1

    .line 225
    :cond_9
    :goto_2
    invoke-virtual {p0, v3, p1}, LI7/i;->v(LJ7/a0;Z)Z

    .line 226
    .line 227
    .line 228
    move-result v3

    .line 229
    if-nez v3, :cond_3

    .line 230
    .line 231
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    goto :goto_1

    .line 235
    :cond_a
    return-object v0
.end method

.method public final n()LA8/O;
    .locals 3

    .line 1
    iget-object v0, p0, LI7/i;->e:Lz8/i;

    .line 2
    .line 3
    sget-object v1, LI7/i;->i:[LA7/k;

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

.method public p(LJ7/e;)Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ7/e;",
            ")",
            "Ljava/util/Set<",
            "Li8/f;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "classDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LI7/i;->u()LI7/f$b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, LI7/f$b;->b()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lf7/V;->d()Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :cond_0
    invoke-virtual {p0, p1}, LI7/i;->q(LJ7/e;)LW7/f;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, LW7/f;->P0()LW7/g;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p1}, LW7/j;->b()Ljava/util/Set;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-nez p1, :cond_2

    .line 38
    .line 39
    :cond_1
    invoke-static {}, Lf7/V;->d()Ljava/util/Set;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    :cond_2
    return-object p1
.end method

.method public final q(LJ7/e;)LW7/f;
    .locals 3

    .line 1
    invoke-static {p1}, LG7/h;->a0(LJ7/e;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-static {p1}, LG7/h;->B0(LJ7/m;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_1
    invoke-static {p1}, Lq8/c;->m(LJ7/m;)Li8/d;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Li8/d;->f()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    return-object v1

    .line 27
    :cond_2
    sget-object v0, LI7/c;->a:LI7/c;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, LI7/c;->n(Li8/d;)Li8/b;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_4

    .line 34
    .line 35
    invoke-virtual {p1}, Li8/b;->b()Li8/c;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-nez p1, :cond_3

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_3
    invoke-virtual {p0}, LI7/i;->u()LI7/f$b;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, LI7/f$b;->a()LJ7/H;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sget-object v2, LR7/d;->FROM_BUILTINS:LR7/d;

    .line 51
    .line 52
    invoke-static {v0, p1, v2}, LJ7/s;->d(LJ7/H;Li8/c;LR7/b;)LJ7/e;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    instance-of v0, p1, LW7/f;

    .line 57
    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    move-object v1, p1

    .line 61
    check-cast v1, LW7/f;

    .line 62
    .line 63
    :cond_4
    :goto_0
    return-object v1
.end method

.method public final r(LJ7/y;)LI7/i$a;
    .locals 4

    .line 1
    invoke-interface {p1}, LJ7/y;->b()LJ7/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, LJ7/e;

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-static {p1, v3, v3, v1, v2}, Lb8/y;->c(LJ7/y;ZZILjava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v1, Lkotlin/jvm/internal/G;

    .line 20
    .line 21
    invoke-direct {v1}, Lkotlin/jvm/internal/G;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v2, LI7/h;

    .line 29
    .line 30
    invoke-direct {v2, p0}, LI7/h;-><init>(LI7/i;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, LI7/i$i;

    .line 34
    .line 35
    invoke-direct {v3, p1, v1}, LI7/i$i;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/G;)V

    .line 36
    .line 37
    .line 38
    invoke-static {v0, v2, v3}, LK8/b;->b(Ljava/util/Collection;LK8/b$c;LK8/b$d;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const-string v0, "dfs(...)"

    .line 43
    .line 44
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    check-cast p1, LI7/i$a;

    .line 48
    .line 49
    return-object p1
.end method

.method public final t()LK7/g;
    .locals 3

    .line 1
    iget-object v0, p0, LI7/i;->g:Lz8/i;

    .line 2
    .line 3
    sget-object v1, LI7/i;->i:[LA7/k;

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
    check-cast v0, LK7/g;

    .line 13
    .line 14
    return-object v0
.end method

.method public final u()LI7/f$b;
    .locals 3

    .line 1
    iget-object v0, p0, LI7/i;->c:Lz8/i;

    .line 2
    .line 3
    sget-object v1, LI7/i;->i:[LA7/k;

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
    check-cast v0, LI7/f$b;

    .line 13
    .line 14
    return-object v0
.end method

.method public final v(LJ7/a0;Z)Z
    .locals 4

    .line 1
    invoke-interface {p1}, LJ7/y;->b()LJ7/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, LJ7/e;

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-static {p1, v3, v3, v1, v2}, Lb8/y;->c(LJ7/y;ZZILjava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, LI7/l;->a:LI7/l;

    .line 20
    .line 21
    invoke-virtual {v2}, LI7/l;->g()Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    sget-object v3, Lb8/A;->a:Lb8/A;

    .line 26
    .line 27
    invoke-static {v3, v0, v1}, Lb8/x;->a(Lb8/A;LJ7/e;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    xor-int/2addr p2, v0

    .line 36
    if-eqz p2, :cond_0

    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    return p1

    .line 40
    :cond_0
    invoke-static {p1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sget-object p2, LI7/g;->a:LI7/g;

    .line 45
    .line 46
    new-instance v0, LI7/i$j;

    .line 47
    .line 48
    invoke-direct {v0, p0}, LI7/i$j;-><init>(LI7/i;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1, p2, v0}, LK8/b;->e(Ljava/util/Collection;LK8/b$c;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const-string p2, "ifAny(...)"

    .line 56
    .line 57
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    return p1
.end method

.method public final x(LJ7/l;LJ7/e;)Z
    .locals 2

    .line 1
    invoke-interface {p1}, LJ7/a;->i()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    invoke-interface {p1}, LJ7/a;->i()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string v0, "getValueParameters(...)"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1}, Lf7/q;->M0(Ljava/util/List;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, LJ7/k0;

    .line 26
    .line 27
    invoke-interface {p1}, LJ7/j0;->getType()LA8/G;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, LA8/G;->J0()LA8/h0;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p1}, LA8/h0;->r()LJ7/h;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    invoke-static {p1}, Lq8/c;->m(LJ7/m;)Li8/d;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const/4 p1, 0x0

    .line 47
    :goto_0
    invoke-static {p2}, Lq8/c;->m(LJ7/m;)Li8/d;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    const/4 v1, 0x0

    .line 59
    :goto_1
    return v1
.end method
