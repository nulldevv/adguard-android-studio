.class public final LF7/a;
.super Ljava/lang/Object;
.source "SpecialJvmAnnotations.kt"


# static fields
.field public static final a:LF7/a;

.field public static final b:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Li8/b;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Li8/b;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LF7/a;

    .line 2
    .line 3
    invoke-direct {v0}, LF7/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LF7/a;->a:LF7/a;

    .line 7
    .line 8
    sget-object v1, LS7/B;->a:Li8/c;

    .line 9
    .line 10
    sget-object v2, LS7/B;->l:Li8/c;

    .line 11
    .line 12
    sget-object v3, LS7/B;->m:Li8/c;

    .line 13
    .line 14
    sget-object v4, LS7/B;->d:Li8/c;

    .line 15
    .line 16
    sget-object v5, LS7/B;->f:Li8/c;

    .line 17
    .line 18
    sget-object v6, LS7/B;->i:Li8/c;

    .line 19
    .line 20
    filled-new-array/range {v1 .. v6}, [Li8/c;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Li8/c;

    .line 48
    .line 49
    invoke-static {v2}, Li8/b;->m(Li8/c;)Li8/b;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    sput-object v1, LF7/a;->b:Ljava/util/Set;

    .line 58
    .line 59
    sget-object v0, LS7/B;->j:Li8/c;

    .line 60
    .line 61
    invoke-static {v0}, Li8/b;->m(Li8/c;)Li8/b;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v1, "topLevel(...)"

    .line 66
    .line 67
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    sput-object v0, LF7/a;->c:Li8/b;

    .line 71
    .line 72
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Li8/b;
    .locals 1

    .line 1
    sget-object v0, LF7/a;->c:Li8/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Li8/b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LF7/a;->b:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c(Lb8/t;)Z
    .locals 3

    .line 1
    const-string v0, "klass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/jvm/internal/D;

    .line 7
    .line 8
    invoke-direct {v0}, Lkotlin/jvm/internal/D;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, LF7/a$a;

    .line 12
    .line 13
    invoke-direct {v1, v0}, LF7/a$a;-><init>(Lkotlin/jvm/internal/D;)V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-interface {p1, v1, v2}, Lb8/t;->c(Lb8/t$c;[B)V

    .line 18
    .line 19
    .line 20
    iget-boolean p1, v0, Lkotlin/jvm/internal/D;->e:Z

    .line 21
    .line 22
    return p1
.end method
