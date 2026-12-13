.class public final LW7/h$a;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaPackageFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW7/h;-><init>(LV7/g;LZ7/u;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "+",
        "Lb8/t;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LW7/h;


# direct methods
.method public constructor <init>(LW7/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW7/h$a;->e:LW7/h;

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
    invoke-virtual {p0}, LW7/h$a;->invoke()Ljava/util/Map;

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
            "Lb8/t;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LW7/h$a;->e:LW7/h;

    invoke-static {v0}, LW7/h;->G0(LW7/h;)LV7/g;

    move-result-object v0

    invoke-virtual {v0}, LV7/g;->a()LV7/b;

    move-result-object v0

    invoke-virtual {v0}, LV7/b;->o()Lb8/z;

    move-result-object v0

    iget-object v1, p0, LW7/h$a;->e:LW7/h;

    invoke-virtual {v1}, LM7/z;->d()Li8/c;

    move-result-object v1

    invoke-virtual {v1}, Li8/c;->b()Ljava/lang/String;

    move-result-object v1

    const-string v2, "asString(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lb8/z;->a(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, LW7/h$a;->e:LW7/h;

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
    invoke-static {v3}, Lr8/d;->d(Ljava/lang/String;)Lr8/d;

    move-result-object v4

    invoke-virtual {v4}, Lr8/d;->e()Li8/c;

    move-result-object v4

    invoke-static {v4}, Li8/b;->m(Li8/c;)Li8/b;

    move-result-object v4

    const-string v5, "topLevel(...)"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-static {v1}, LW7/h;->G0(LW7/h;)LV7/g;

    move-result-object v5

    invoke-virtual {v5}, LV7/g;->a()LV7/b;

    move-result-object v5

    invoke-virtual {v5}, LV7/b;->j()Lb8/r;

    move-result-object v5

    invoke-static {v1}, LW7/h;->I0(LW7/h;)Lh8/e;

    move-result-object v6

    invoke-static {v5, v4, v6}, Lb8/s;->b(Lb8/r;Li8/b;Lh8/e;)Lb8/t;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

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
    invoke-static {v2}, Lf7/L;->s(Ljava/lang/Iterable;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method
