.class public final LH/y$L;
.super Lkotlin/jvm/internal/r;
.source "FirewallManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/y;->T7(ILjava/lang/Boolean;)Lm3/s;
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
.field public final synthetic e:LH/y;

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(LH/y;ILjava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/y$L;->e:LH/y;

    .line 2
    .line 3
    iput p2, p0, LH/y$L;->i:I

    .line 4
    .line 5
    iput-object p3, p0, LH/y$L;->j:Ljava/lang/Boolean;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH/y$L;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 17

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, LH/y$L;->e:LH/y;

    iget v2, v0, LH/y$L;->i:I

    iget-object v3, v0, LH/y$L;->j:Ljava/lang/Boolean;

    .line 3
    invoke-static {v1}, LH/y;->K1(LH/y;)Lj3/a;

    move-result-object v4

    invoke-virtual {v4}, Lj3/a;->b()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map;

    const/4 v5, 0x0

    if-eqz v4, :cond_0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LH/u;

    if-eqz v4, :cond_0

    .line 4
    invoke-virtual {v4, v3}, Lz1/l;->l(Ljava/lang/Boolean;)V

    goto :goto_0

    :cond_0
    move-object v4, v5

    :goto_0
    if-eqz v4, :cond_6

    .line 5
    invoke-static {v1}, LH/y;->S2(LH/y;)Ljava/util/List;

    move-result-object v6

    .line 6
    invoke-static {v6}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v6

    .line 7
    invoke-static {v1}, LH/y;->c2(LH/y;)Lh/d;

    move-result-object v7

    const/4 v8, 0x0

    invoke-virtual {v7, v8}, Lh/d;->w(Z)Ljava/util/Map;

    move-result-object v7

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    move-object v9, v7

    check-cast v9, Ljava/util/List;

    if-nez v9, :cond_1

    invoke-static {}, LH/y;->O2()LH/y$d;

    move-result-object v1

    invoke-virtual {v1}, LH/y$d;->a()LC3/n;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "No group associated with UID "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", cannot assemble custom firewall rule bundle"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, LC3/n;->debug(Ljava/lang/String;)V

    goto/16 :goto_3

    .line 8
    :cond_1
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Lz1/l;

    invoke-virtual {v8}, Lz1/l;->h()Ljava/util/List;

    move-result-object v8

    .line 9
    invoke-static {v8}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v8

    .line 10
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_3
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_2

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    .line 11
    invoke-interface {v8, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_3

    move-object v5, v7

    .line 12
    :cond_4
    check-cast v5, Lz1/l;

    if-nez v5, :cond_5

    .line 13
    new-instance v2, Lz1/l;

    const/16 v15, 0x3e

    const/16 v16, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-object v8, v2

    invoke-direct/range {v8 .. v16}, Lz1/l;-><init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ILkotlin/jvm/internal/h;)V

    .line 14
    invoke-virtual {v2, v3}, Lz1/l;->l(Ljava/lang/Boolean;)V

    .line 15
    invoke-interface {v6, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 16
    :cond_5
    invoke-virtual {v4, v3}, Lz1/l;->l(Ljava/lang/Boolean;)V

    .line 17
    invoke-virtual {v4}, Lz1/l;->c()Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v5, v2}, Lz1/l;->i(Ljava/lang/Boolean;)V

    .line 18
    invoke-virtual {v4}, Lz1/l;->d()Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v5, v2}, Lz1/l;->j(Ljava/lang/Boolean;)V

    .line 19
    invoke-virtual {v4}, Lz1/l;->e()Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v5, v2}, Lz1/l;->k(Ljava/lang/Boolean;)V

    .line 20
    invoke-virtual {v4}, Lz1/l;->f()Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v5, v2}, Lz1/l;->l(Ljava/lang/Boolean;)V

    .line 21
    invoke-virtual {v4}, Lz1/l;->g()Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v5, v2}, Lz1/l;->m(Ljava/lang/Boolean;)V

    .line 22
    :goto_1
    invoke-static {v1, v6}, LH/y;->Eb(LH/y;Ljava/util/List;)V

    goto :goto_2

    .line 23
    :cond_6
    new-instance v4, LH/u;

    invoke-direct {v4, v2}, LH/u;-><init>(I)V

    .line 24
    invoke-virtual {v4, v3}, Lz1/l;->l(Ljava/lang/Boolean;)V

    .line 25
    sget-object v3, Le7/E;->a:Le7/E;

    .line 26
    invoke-static {v1, v2, v4}, LH/y;->z(LH/y;ILH/u;)V

    .line 27
    :goto_2
    invoke-static {v1}, LH/y;->K1(LH/y;)Lj3/a;

    move-result-object v1

    invoke-virtual {v1}, Lj3/a;->g()V

    :goto_3
    return-void
.end method
