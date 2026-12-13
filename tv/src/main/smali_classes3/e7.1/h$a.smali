.class public final Le7/h$a;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaPackageFragment.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le7/h;-><init>(Ld7/g;Lh7/u;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "+",
        "Lj7/t;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Le7/h;


# direct methods
.method public constructor <init>(Le7/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le7/h$a;->e:Le7/h;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Le7/h$a;->invoke()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/Map;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lj7/t;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Le7/h$a;->e:Le7/h;

    invoke-static {v0}, Le7/h;->G0(Le7/h;)Ld7/g;

    move-result-object v0

    invoke-virtual {v0}, Ld7/g;->a()Ld7/b;

    move-result-object v0

    invoke-virtual {v0}, Ld7/b;->o()Lj7/z;

    move-result-object v0

    iget-object v1, p0, Le7/h$a;->e:Le7/h;

    invoke-virtual {v1}, LU6/z;->d()Lq7/c;

    move-result-object v1

    invoke-virtual {v1}, Lq7/c;->b()Ljava/lang/String;

    move-result-object v1

    const-string v2, "asString(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lj7/z;->a(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, Le7/h$a;->e:Le7/h;

    .line 3
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 4
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 5
    check-cast v3, Ljava/lang/String;

    .line 6
    invoke-static {v3}, Lz7/d;->d(Ljava/lang/String;)Lz7/d;

    move-result-object v4

    invoke-virtual {v4}, Lz7/d;->e()Lq7/c;

    move-result-object v4

    invoke-static {v4}, Lq7/b;->m(Lq7/c;)Lq7/b;

    move-result-object v4

    const-string v5, "topLevel(...)"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-static {v1}, Le7/h;->G0(Le7/h;)Ld7/g;

    move-result-object v5

    invoke-virtual {v5}, Ld7/g;->a()Ld7/b;

    move-result-object v5

    invoke-virtual {v5}, Ld7/b;->j()Lj7/r;

    move-result-object v5

    invoke-static {v1}, Le7/h;->I0(Le7/h;)Lp7/e;

    move-result-object v6

    invoke-static {v5, v4, v6}, Lj7/s;->b(Lj7/r;Lq7/b;Lp7/e;)Lj7/t;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-static {v3, v4}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    move-result-object v3

    goto :goto_1

    :cond_1
    const/4 v3, 0x0

    :goto_1
    if-eqz v3, :cond_0

    .line 8
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 9
    :cond_2
    invoke-static {v2}, Ln6/L;->s(Ljava/lang/Iterable;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method
