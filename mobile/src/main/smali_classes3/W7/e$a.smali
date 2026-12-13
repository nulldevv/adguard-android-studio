.class public final LW7/e$a;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaAnnotationDescriptor.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW7/e;-><init>(LV7/g;LZ7/a;Z)V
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
        "Li8/f;",
        "+",
        "Lo8/g<",
        "*>;>;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LW7/e;


# direct methods
.method public constructor <init>(LW7/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW7/e$a;->e:LW7/e;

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
    invoke-virtual {p0}, LW7/e$a;->invoke()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Li8/f;",
            "Lo8/g<",
            "*>;>;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LW7/e$a;->e:LW7/e;

    invoke-static {v0}, LW7/e;->e(LW7/e;)LZ7/a;

    move-result-object v0

    invoke-interface {v0}, LZ7/a;->getArguments()Ljava/util/Collection;

    move-result-object v0

    iget-object v1, p0, LW7/e$a;->e:LW7/e;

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

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 5
    check-cast v3, LZ7/b;

    .line 6
    invoke-interface {v3}, LZ7/b;->getName()Li8/f;

    move-result-object v4

    if-nez v4, :cond_1

    sget-object v4, LS7/B;->c:Li8/f;

    .line 7
    :cond_1
    invoke-static {v1, v3}, LW7/e;->f(LW7/e;LZ7/b;)Lo8/g;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-static {v4, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v3

    goto :goto_1

    :cond_2
    const/4 v3, 0x0

    :goto_1
    if-eqz v3, :cond_0

    .line 8
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 9
    :cond_3
    invoke-static {v2}, Lf7/L;->s(Ljava/lang/Iterable;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method
