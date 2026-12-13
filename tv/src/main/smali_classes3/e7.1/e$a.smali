.class public final Le7/e$a;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaAnnotationDescriptor.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le7/e;-><init>(Ld7/g;Lh7/a;Z)V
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
        "Lq7/f;",
        "+",
        "Lw7/g<",
        "*>;>;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:Le7/e;


# direct methods
.method public constructor <init>(Le7/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le7/e$a;->e:Le7/e;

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
    invoke-virtual {p0}, Le7/e$a;->invoke()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lq7/f;",
            "Lw7/g<",
            "*>;>;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Le7/e$a;->e:Le7/e;

    invoke-static {v0}, Le7/e;->e(Le7/e;)Lh7/a;

    move-result-object v0

    invoke-interface {v0}, Lh7/a;->getArguments()Ljava/util/Collection;

    move-result-object v0

    iget-object v1, p0, Le7/e$a;->e:Le7/e;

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
    check-cast v3, Lh7/b;

    .line 6
    invoke-interface {v3}, Lh7/b;->getName()Lq7/f;

    move-result-object v4

    if-nez v4, :cond_1

    sget-object v4, La7/B;->c:Lq7/f;

    .line 7
    :cond_1
    invoke-static {v1, v3}, Le7/e;->f(Le7/e;Lh7/b;)Lw7/g;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-static {v4, v3}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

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
    invoke-static {v2}, Ln6/L;->s(Ljava/lang/Iterable;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method
