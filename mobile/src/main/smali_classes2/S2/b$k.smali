.class public final LS2/b$k;
.super Lkotlin/jvm/internal/r;
.source "HttpsFilteredAppsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/b;->p()V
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
.field public final synthetic e:LS2/b;


# direct methods
.method public constructor <init>(LS2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/b$k;->e:LS2/b;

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
    invoke-virtual {p0}, LS2/b$k;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LS2/b$k;->e:LS2/b;

    invoke-static {v0}, LS2/b;->a(LS2/b;)Lh/d;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lh/d;->a(Z)Ljava/util/List;

    move-result-object v0

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 5
    check-cast v2, Lh/d$d;

    .line 6
    invoke-virtual {v2}, Lh/d$d;->c()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 7
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, LS2/b$k;->e:LS2/b;

    invoke-static {v0}, LS2/b;->e(LS2/b;)LJ/i;

    move-result-object v0

    sget-object v2, LS2/b$k$a;->e:LS2/b$k$a;

    invoke-interface {v0, v1, v2}, LJ/i;->B6(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 9
    iget-object v0, p0, LS2/b$k;->e:LS2/b;

    invoke-static {v0}, LS2/b;->c(LS2/b;)LJ/h;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v1, p0, LS2/b$k;->e:LS2/b;

    invoke-static {v1}, LS2/b;->e(LS2/b;)LJ/i;

    move-result-object v1

    invoke-interface {v1}, LJ/i;->C1()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v0, v1}, LJ/h;->e(Ljava/util/Map;)V

    .line 10
    :cond_1
    iget-object v0, p0, LS2/b$k;->e:LS2/b;

    invoke-static {v0}, LS2/b;->l(LS2/b;)V

    return-void
.end method
