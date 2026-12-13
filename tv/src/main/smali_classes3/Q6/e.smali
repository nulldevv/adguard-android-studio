.class public final LQ6/e;
.super Ljava/lang/Object;
.source "JvmBuiltInClassDescriptorFactory.kt"

# interfaces
.implements LT6/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LQ6/e$b;
    }
.end annotation


# static fields
.field public static final d:LQ6/e$b;

.field public static final synthetic e:[LI6/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "LI6/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:Lq7/c;

.field public static final g:Lq7/f;

.field public static final h:Lq7/b;


# instance fields
.field public final a:LR6/H;

.field public final b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "LR6/H;",
            "LR6/m;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LH7/i;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 2
    .line 3
    const-class v1, LQ6/e;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "cloneable"

    .line 10
    .line 11
    const-string v3, "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, v3}, Lkotlin/jvm/internal/B;-><init>(LI6/e;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/G;->h(Lkotlin/jvm/internal/A;)LI6/m;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x1

    .line 21
    new-array v1, v1, [LI6/k;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    aput-object v0, v1, v2

    .line 25
    .line 26
    sput-object v1, LQ6/e;->e:[LI6/k;

    .line 27
    .line 28
    new-instance v0, LQ6/e$b;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-direct {v0, v1}, LQ6/e$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 32
    .line 33
    .line 34
    sput-object v0, LQ6/e;->d:LQ6/e$b;

    .line 35
    .line 36
    sget-object v0, LO6/k;->y:Lq7/c;

    .line 37
    .line 38
    sput-object v0, LQ6/e;->f:Lq7/c;

    .line 39
    .line 40
    sget-object v0, LO6/k$a;->d:Lq7/d;

    .line 41
    .line 42
    invoke-virtual {v0}, Lq7/d;->i()Lq7/f;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v2, "shortName(...)"

    .line 47
    .line 48
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    sput-object v1, LQ6/e;->g:Lq7/f;

    .line 52
    .line 53
    invoke-virtual {v0}, Lq7/d;->l()Lq7/c;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {v0}, Lq7/b;->m(Lq7/c;)Lq7/b;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v1, "topLevel(...)"

    .line 62
    .line 63
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    sput-object v0, LQ6/e;->h:Lq7/b;

    .line 67
    .line 68
    return-void
.end method

.method public constructor <init>(LH7/n;LR6/H;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH7/n;",
            "LR6/H;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LR6/H;",
            "+",
            "LR6/m;",
            ">;)V"
        }
    .end annotation

    const-string v0, "storageManager"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "moduleDescriptor"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "computeContainingDeclaration"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, LQ6/e;->a:LR6/H;

    .line 3
    iput-object p3, p0, LQ6/e;->b:Lkotlin/jvm/functions/Function1;

    .line 4
    new-instance p2, LQ6/e$c;

    invoke-direct {p2, p0, p1}, LQ6/e$c;-><init>(LQ6/e;LH7/n;)V

    invoke-interface {p1, p2}, LH7/n;->a(LB6/a;)LH7/i;

    move-result-object p1

    iput-object p1, p0, LQ6/e;->c:LH7/i;

    return-void
.end method

.method public synthetic constructor <init>(LH7/n;LR6/H;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 5
    sget-object p3, LQ6/e$a;->e:LQ6/e$a;

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, LQ6/e;-><init>(LH7/n;LR6/H;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public static final synthetic d()Lq7/b;
    .locals 1

    .line 1
    sget-object v0, LQ6/e;->h:Lq7/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic e()Lq7/f;
    .locals 1

    .line 1
    sget-object v0, LQ6/e;->g:Lq7/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic f(LQ6/e;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .line 1
    iget-object p0, p0, LQ6/e;->b:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g()Lq7/c;
    .locals 1

    .line 1
    sget-object v0, LQ6/e;->f:Lq7/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic h(LQ6/e;)LR6/H;
    .locals 0

    .line 1
    iget-object p0, p0, LQ6/e;->a:LR6/H;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Lq7/c;Lq7/f;)Z
    .locals 1

    .line 1
    const-string v0, "packageFqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "name"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LQ6/e;->g:Lq7/f;

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    sget-object p2, LQ6/e;->f:Lq7/c;

    .line 20
    .line 21
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    :goto_0
    return p1
.end method

.method public b(Lq7/c;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/c;",
            ")",
            "Ljava/util/Collection<",
            "LR6/e;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "packageFqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LQ6/e;->f:Lq7/c;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, LQ6/e;->i()LU6/h;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Ln6/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {}, Ln6/V;->d()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    :goto_0
    return-object p1
.end method

.method public c(Lq7/b;)LR6/e;
    .locals 1

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LQ6/e;->h:Lq7/b;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, LQ6/e;->i()LU6/h;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    return-object p1
.end method

.method public final i()LU6/h;
    .locals 3

    .line 1
    iget-object v0, p0, LQ6/e;->c:LH7/i;

    .line 2
    .line 3
    sget-object v1, LQ6/e;->e:[LI6/k;

    .line 4
    .line 5
    const/4 v2, 0x0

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
    check-cast v0, LU6/h;

    .line 13
    .line 14
    return-object v0
.end method
