.class public final LV7/d;
.super Ljava/lang/Object;
.source "LazyJavaAnnotations.kt"

# interfaces
.implements LK7/g;


# instance fields
.field public final e:LV7/g;

.field public final i:LZ7/d;

.field public final j:Z

.field public final k:Lz8/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz8/h<",
            "LZ7/a;",
            "LK7/c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LV7/g;LZ7/d;Z)V
    .locals 1

    const-string v0, "c"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotationOwner"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LV7/d;->e:LV7/g;

    .line 3
    iput-object p2, p0, LV7/d;->i:LZ7/d;

    .line 4
    iput-boolean p3, p0, LV7/d;->j:Z

    .line 5
    invoke-virtual {p1}, LV7/g;->a()LV7/b;

    move-result-object p1

    invoke-virtual {p1}, LV7/b;->u()Lz8/n;

    move-result-object p1

    new-instance p2, LV7/d$a;

    invoke-direct {p2, p0}, LV7/d$a;-><init>(LV7/d;)V

    invoke-interface {p1, p2}, Lz8/n;->i(Lkotlin/jvm/functions/Function1;)Lz8/h;

    move-result-object p1

    iput-object p1, p0, LV7/d;->k:Lz8/h;

    return-void
.end method

.method public synthetic constructor <init>(LV7/g;LZ7/d;ZILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, LV7/d;-><init>(LV7/g;LZ7/d;Z)V

    return-void
.end method

.method public static final synthetic a(LV7/d;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LV7/d;->j:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic b(LV7/d;)LV7/g;
    .locals 0

    .line 1
    iget-object p0, p0, LV7/d;->e:LV7/g;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public E0(Li8/c;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, LK7/g$b;->b(LK7/g;Li8/c;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public f(Li8/c;)LK7/c;
    .locals 3

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LV7/d;->i:LZ7/d;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LZ7/d;->f(Li8/c;)LZ7/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, LV7/d;->k:Lz8/h;

    .line 15
    .line 16
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, LK7/c;

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    :cond_0
    sget-object v0, LT7/c;->a:LT7/c;

    .line 25
    .line 26
    iget-object v1, p0, LV7/d;->i:LZ7/d;

    .line 27
    .line 28
    iget-object v2, p0, LV7/d;->e:LV7/g;

    .line 29
    .line 30
    invoke-virtual {v0, p1, v1, v2}, LT7/c;->a(Li8/c;LZ7/d;LV7/g;)LK7/c;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :cond_1
    return-object v0
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    iget-object v0, p0, LV7/d;->i:LZ7/d;

    .line 2
    .line 3
    invoke-interface {v0}, LZ7/d;->getAnnotations()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LV7/d;->i:LZ7/d;

    .line 14
    .line 15
    invoke-interface {v0}, LZ7/d;->o()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "LK7/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LV7/d;->i:LZ7/d;

    .line 2
    .line 3
    invoke-interface {v0}, LZ7/d;->getAnnotations()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lf7/q;->Z(Ljava/lang/Iterable;)LM8/h;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, LV7/d;->k:Lz8/h;

    .line 12
    .line 13
    invoke-static {v0, v1}, LM8/k;->y(LM8/h;Lkotlin/jvm/functions/Function1;)LM8/h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, LT7/c;->a:LT7/c;

    .line 18
    .line 19
    sget-object v2, LG7/k$a;->y:Li8/c;

    .line 20
    .line 21
    iget-object v3, p0, LV7/d;->i:LZ7/d;

    .line 22
    .line 23
    iget-object v4, p0, LV7/d;->e:LV7/g;

    .line 24
    .line 25
    invoke-virtual {v1, v2, v3, v4}, LT7/c;->a(Li8/c;LZ7/d;LV7/g;)LK7/c;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v0, v1}, LM8/k;->B(LM8/h;Ljava/lang/Object;)LM8/h;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, LM8/k;->q(LM8/h;)LM8/h;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {v0}, LM8/h;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    return-object v0
.end method
