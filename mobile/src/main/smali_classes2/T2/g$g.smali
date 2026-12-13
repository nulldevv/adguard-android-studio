.class public final LT2/g$g;
.super Lkotlin/jvm/internal/r;
.source "RequestDetailsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT2/g;->A(J)V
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
.field public final synthetic e:LT2/g;

.field public final synthetic i:J


# direct methods
.method public constructor <init>(LT2/g;J)V
    .locals 0

    .line 1
    iput-object p1, p0, LT2/g$g;->e:LT2/g;

    .line 2
    .line 3
    iput-wide p2, p0, LT2/g$g;->i:J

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
    invoke-virtual {p0}, LT2/g$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 9

    .line 2
    iget-object v0, p0, LT2/g$g;->e:LT2/g;

    invoke-static {v0}, LT2/g;->a(LT2/g;)Lh/d;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lh/d;->w(Z)Ljava/util/Map;

    move-result-object v0

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 4
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    .line 5
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    .line 6
    new-instance v4, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v2, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    .line 8
    check-cast v5, Ljava/lang/String;

    .line 9
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v5

    .line 10
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 11
    :cond_0
    invoke-static {v1, v4}, Lf7/q;->C(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    goto :goto_0

    .line 12
    :cond_1
    invoke-static {v1}, Lf7/L;->s(Ljava/lang/Iterable;)Ljava/util/Map;

    move-result-object v0

    .line 13
    iget-object v1, p0, LT2/g$g;->e:LT2/g;

    invoke-static {v1}, LT2/g;->c(LT2/g;)LG/n;

    move-result-object v1

    iget-wide v2, p0, LT2/g$g;->i:J

    invoke-virtual {v1, v2, v3}, LG/n;->hc(J)LG/h;

    move-result-object v1

    .line 14
    instance-of v2, v1, LG/h$c;

    if-eqz v2, :cond_2

    new-instance v2, LT2/g$b$b$a;

    check-cast v1, LG/h$c;

    invoke-virtual {v1}, LG/h$c;->f()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    iget-object v3, p0, LT2/g$g;->e:LT2/g;

    invoke-virtual {v1}, LG/h$c;->f()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, LT2/g;->e(LT2/g;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v1, v0, v3}, LT2/g$b$b$a;-><init>(LG/h$c;Ljava/lang/Integer;Ljava/lang/String;)V

    goto/16 :goto_4

    .line 15
    :cond_2
    instance-of v2, v1, LG/h$d;

    if-eqz v2, :cond_3

    new-instance v2, LT2/g$b$b$b;

    check-cast v1, LG/h$d;

    invoke-virtual {v1}, LG/h$d;->f()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    iget-object v3, p0, LT2/g$g;->e:LT2/g;

    invoke-virtual {v1}, LG/h$d;->f()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, LT2/g;->e(LT2/g;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v1, v0, v3}, LT2/g$b$b$b;-><init>(LG/h$d;Ljava/lang/Integer;Ljava/lang/String;)V

    goto/16 :goto_4

    .line 16
    :cond_3
    instance-of v2, v1, LG/h$f;

    if-eqz v2, :cond_4

    new-instance v2, LT2/g$b$b$c;

    check-cast v1, LG/h$f;

    invoke-virtual {v1}, LG/h$f;->e()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    iget-object v3, p0, LT2/g$g;->e:LT2/g;

    invoke-virtual {v1}, LG/h$f;->e()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, LT2/g;->e(LT2/g;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v1, v0, v3}, LT2/g$b$b$c;-><init>(LG/h$f;Ljava/lang/Integer;Ljava/lang/String;)V

    goto/16 :goto_4

    .line 17
    :cond_4
    instance-of v2, v1, LG/h$h;

    if-eqz v2, :cond_5

    new-instance v2, LT2/g$b$b$d;

    check-cast v1, LG/h$h;

    invoke-virtual {v1}, LG/h$h;->e()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    iget-object v3, p0, LT2/g$g;->e:LT2/g;

    invoke-virtual {v1}, LG/h$h;->e()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, LT2/g;->e(LT2/g;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v1, v0, v3}, LT2/g$b$b$d;-><init>(LG/h$h;Ljava/lang/Integer;Ljava/lang/String;)V

    goto/16 :goto_4

    .line 18
    :cond_5
    instance-of v2, v1, LG/h$k;

    if-eqz v2, :cond_6

    new-instance v2, LT2/g$b$b$e;

    check-cast v1, LG/h$k;

    invoke-virtual {v1}, LG/h$k;->b()LG/a;

    move-result-object v3

    invoke-virtual {v3}, LG/a;->e()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    iget-object v3, p0, LT2/g$g;->e:LT2/g;

    invoke-virtual {v1}, LG/h$k;->b()LG/a;

    move-result-object v4

    invoke-virtual {v4}, LG/a;->e()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, LT2/g;->e(LT2/g;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v1, v0, v3}, LT2/g$b$b$e;-><init>(LG/h$k;Ljava/lang/Integer;Ljava/lang/String;)V

    goto/16 :goto_4

    .line 19
    :cond_6
    instance-of v2, v1, LG/h$n;

    if-eqz v2, :cond_7

    new-instance v2, LT2/g$b$b$f;

    iget-object v3, p0, LT2/g$g;->e:LT2/g;

    check-cast v1, LG/h$n;

    invoke-static {v3, v1}, LT2/g;->h(LT2/g;LG/h$n;)LG/h$n;

    move-result-object v3

    invoke-virtual {v1}, LG/h$n;->j()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    iget-object v4, p0, LT2/g$g;->e:LT2/g;

    invoke-virtual {v1}, LG/h$n;->j()Ljava/lang/String;

    move-result-object v1

    invoke-static {v4, v1}, LT2/g;->e(LT2/g;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v3, v0, v1}, LT2/g$b$b$f;-><init>(LG/h$n;Ljava/lang/Integer;Ljava/lang/String;)V

    goto/16 :goto_4

    .line 20
    :cond_7
    instance-of v2, v1, LG/h$o;

    if-eqz v2, :cond_a

    new-instance v2, LT2/g$b$b$g;

    iget-object v3, p0, LT2/g$g;->e:LT2/g;

    check-cast v1, LG/h$o;

    invoke-static {v3, v1}, LT2/g;->i(LT2/g;LG/h$o;)LG/h$o;

    move-result-object v4

    invoke-virtual {v1}, LG/h$o;->b()LG/p;

    move-result-object v3

    invoke-virtual {v3}, LG/p;->m()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Ljava/lang/Integer;

    iget-object v0, p0, LT2/g$g;->e:LT2/g;

    invoke-virtual {v1}, LG/h$o;->b()LG/p;

    move-result-object v3

    invoke-virtual {v3}, LG/p;->m()Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, LT2/g;->e(LT2/g;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1}, LG/h$o;->b()LG/p;

    move-result-object v0

    invoke-virtual {v0}, LG/p;->y()LG/s;

    move-result-object v0

    const/4 v3, 0x0

    if-eqz v0, :cond_8

    iget-object v7, p0, LT2/g$g;->e:LT2/g;

    invoke-static {v7, v0}, LT2/g;->g(LT2/g;LG/s;)LH0/a;

    move-result-object v0

    move-object v7, v0

    goto :goto_2

    :cond_8
    move-object v7, v3

    :goto_2
    invoke-virtual {v1}, LG/h$o;->b()LG/p;

    move-result-object v0

    invoke-virtual {v0}, LG/p;->y()LG/s;

    move-result-object v0

    if-eqz v0, :cond_9

    iget-object v1, p0, LT2/g$g;->e:LT2/g;

    invoke-static {v1, v0}, LT2/g;->f(LT2/g;LG/s;)LG/r;

    move-result-object v0

    move-object v8, v0

    goto :goto_3

    :cond_9
    move-object v8, v3

    :goto_3
    move-object v3, v2

    invoke-direct/range {v3 .. v8}, LT2/g$b$b$g;-><init>(LG/h$o;Ljava/lang/Integer;Ljava/lang/String;LH0/a;LG/r;)V

    goto :goto_4

    .line 21
    :cond_a
    instance-of v2, v1, LG/h$r;

    if-eqz v2, :cond_b

    new-instance v2, LT2/g$b$b$h;

    check-cast v1, LG/h$r;

    invoke-virtual {v1}, LG/h$r;->g()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    iget-object v3, p0, LT2/g$g;->e:LT2/g;

    invoke-virtual {v1}, LG/h$r;->g()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, LT2/g;->e(LT2/g;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v1, v0, v3}, LT2/g$b$b$h;-><init>(LG/h$r;Ljava/lang/Integer;Ljava/lang/String;)V

    goto :goto_4

    .line 22
    :cond_b
    instance-of v2, v1, LG/h$s;

    if-eqz v2, :cond_c

    new-instance v2, LT2/g$b$b$i;

    check-cast v1, LG/h$s;

    invoke-virtual {v1}, LG/h$s;->f()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    iget-object v3, p0, LT2/g$g;->e:LT2/g;

    invoke-virtual {v1}, LG/h$s;->f()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, LT2/g;->e(LT2/g;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v1, v0, v3}, LT2/g$b$b$i;-><init>(LG/h$s;Ljava/lang/Integer;Ljava/lang/String;)V

    goto :goto_4

    .line 23
    :cond_c
    sget-object v2, LT2/g$b$a;->a:LT2/g$b$a;

    .line 24
    :goto_4
    iget-object v0, p0, LT2/g$g;->e:LT2/g;

    invoke-virtual {v0}, LT2/g;->v()Lg5/l;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
