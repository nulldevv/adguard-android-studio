.class public final LL6/j$a;
.super Lkotlin/jvm/internal/r;
.source "KCallableImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL6/j;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "[",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0008\u0004\u0010\u0000\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0002 \u0003*\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00010\u0001\"\u0006\u0008\u0000\u0010\u0004 \u0001H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "<anonymous>",
        "",
        "",
        "kotlin.jvm.PlatformType",
        "R",
        "invoke",
        "()[Ljava/lang/Object;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final synthetic e:LL6/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LL6/j<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LL6/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL6/j<",
            "+TR;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LL6/j$a;->e:LL6/j;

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
    invoke-virtual {p0}, LL6/j$a;->invoke()[Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()[Ljava/lang/Object;
    .locals 9

    .line 2
    iget-object v0, p0, LL6/j$a;->e:LL6/j;

    invoke-virtual {v0}, LL6/j;->getParameters()Ljava/util/List;

    move-result-object v0

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    iget-object v2, p0, LL6/j$a;->e:LL6/j;

    invoke-interface {v2}, LI6/c;->isSuspend()Z

    move-result v2

    add-int/2addr v1, v2

    .line 4
    iget-object v2, p0, LL6/j$a;->e:LL6/j;

    invoke-static {v2}, LL6/j;->w(LL6/j;)Lm6/g;

    move-result-object v2

    invoke-interface {v2}, Lm6/g;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    .line 5
    iget-object v2, p0, LL6/j$a;->e:LL6/j;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move v5, v3

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LI6/j;

    .line 6
    invoke-interface {v6}, LI6/j;->j()LI6/j$a;

    move-result-object v7

    sget-object v8, LI6/j$a;->VALUE:LI6/j$a;

    if-ne v7, v8, :cond_0

    invoke-static {v2, v6}, LL6/j;->v(LL6/j;LI6/j;)I

    move-result v6

    goto :goto_1

    :cond_0
    move v6, v3

    :goto_1
    add-int/2addr v5, v6

    goto :goto_0

    .line 7
    :cond_1
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2

    move v5, v3

    goto :goto_3

    .line 8
    :cond_2
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move v5, v3

    :cond_3
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LI6/j;

    .line 9
    invoke-interface {v4}, LI6/j;->j()LI6/j$a;

    move-result-object v4

    sget-object v6, LI6/j$a;->VALUE:LI6/j$a;

    if-ne v4, v6, :cond_3

    add-int/lit8 v5, v5, 0x1

    if-gez v5, :cond_3

    .line 10
    invoke-static {}, Ln6/q;->v()V

    goto :goto_2

    :cond_4
    :goto_3
    add-int/lit8 v5, v5, 0x1f

    .line 11
    div-int/lit8 v5, v5, 0x20

    add-int v2, v1, v5

    add-int/lit8 v2, v2, 0x1

    .line 12
    new-array v2, v2, [Ljava/lang/Object;

    .line 13
    iget-object v4, p0, LL6/j$a;->e:LL6/j;

    .line 14
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LI6/j;

    .line 15
    invoke-interface {v6}, LI6/j;->s()Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-interface {v6}, LI6/j;->getType()LI6/n;

    move-result-object v7

    invoke-static {v7}, LL6/N;->n(LI6/n;)Z

    move-result v7

    if-nez v7, :cond_6

    .line 16
    invoke-interface {v6}, LI6/j;->f()I

    move-result v7

    invoke-interface {v6}, LI6/j;->getType()LI6/n;

    move-result-object v6

    invoke-static {v6}, LK6/c;->h(LI6/n;)Ljava/lang/reflect/Type;

    move-result-object v6

    invoke-static {v6}, LL6/N;->g(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v6

    aput-object v6, v2, v7

    goto :goto_4

    .line 17
    :cond_6
    invoke-interface {v6}, LI6/j;->h()Z

    move-result v7

    if-eqz v7, :cond_5

    .line 18
    invoke-interface {v6}, LI6/j;->f()I

    move-result v7

    invoke-interface {v6}, LI6/j;->getType()LI6/n;

    move-result-object v6

    invoke-static {v4, v6}, LL6/j;->t(LL6/j;LI6/n;)Ljava/lang/Object;

    move-result-object v6

    aput-object v6, v2, v7

    goto :goto_4

    :cond_7
    move v0, v3

    :goto_5
    if-ge v0, v5, :cond_8

    add-int v4, v1, v0

    .line 19
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v2, v4

    add-int/lit8 v0, v0, 0x1

    goto :goto_5

    :cond_8
    return-object v2
.end method
