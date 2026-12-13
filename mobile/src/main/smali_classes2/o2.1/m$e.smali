.class public final Lo2/m$e;
.super Lkotlin/jvm/internal/r;
.source "CatalogSupply.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/m;->v(Le4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/m;

.field public final synthetic i:Le4/b;


# direct methods
.method public constructor <init>(Lo2/m;Le4/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/m$e;->e:Lo2/m;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/m$e;->i:Le4/b;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/m$e;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, Lo2/m$e;->e:Lo2/m;

    invoke-static {v0}, Lo2/m;->d(Lo2/m;)Ljava/util/LinkedHashMap;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    const-string v1, "<get-values>(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v1, p0, Lo2/m$e;->i:Le4/b;

    .line 4
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v5, v3

    check-cast v5, Lo2/k;

    .line 6
    invoke-virtual {v5}, Lo2/k;->a()Lo2/y0;

    move-result-object v5

    invoke-virtual {v5}, Lo2/y0;->c()Lo2/p0;

    move-result-object v5

    if-eqz v5, :cond_1

    invoke-virtual {v5}, Lo2/p0;->g()Ljava/util/Set;

    move-result-object v4

    :cond_1
    if-nez v4, :cond_2

    invoke-static {}, Lf7/V;->d()Ljava/util/Set;

    move-result-object v4

    :cond_2
    invoke-virtual {v1}, Le4/b;->a()Le4/c;

    move-result-object v5

    invoke-static {v4, v5}, Lf7/q;->b0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 7
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v2, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 9
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 10
    check-cast v2, Lo2/k;

    .line 11
    invoke-virtual {v2}, Lo2/k;->a()Lo2/y0;

    move-result-object v2

    invoke-virtual {v2}, Lo2/y0;->e()Lo2/A0;

    move-result-object v2

    .line 12
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 13
    :cond_4
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    if-eqz v1, :cond_5

    iget-object v1, p0, Lo2/m$e;->e:Lo2/m;

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-static {v1, v0, v2, v3, v4}, Lo2/m;->B(Lo2/m;Ljava/util/Collection;ZILjava/lang/Object;)V

    .line 14
    :cond_5
    iget-object v0, p0, Lo2/m$e;->e:Lo2/m;

    invoke-static {v0}, Lo2/m;->l(Lo2/m;)V

    return-void
.end method
