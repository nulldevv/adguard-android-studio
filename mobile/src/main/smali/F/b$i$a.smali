.class public final LF/b$i$a;
.super Lkotlin/jvm/internal/r;
.source "PermissionsProvider.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF/b$i;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/util/List<",
        "Lz1/m;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "",
        "Lz1/m;",
        "list",
        "Le7/E;",
        "invoke",
        "(Ljava/util/List;)V",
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
.field public final synthetic e:LF/b$e;

.field public final synthetic i:LF/b;

.field public final synthetic j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic l:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LF/b$e;LF/b;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF/b$e;",
            "LF/b;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LF/b$i$a;->e:LF/b$e;

    .line 2
    .line 3
    iput-object p2, p0, LF/b$i$a;->i:LF/b;

    .line 4
    .line 5
    iput-object p3, p0, LF/b$i$a;->j:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, LF/b$i$a;->k:Ljava/util/Map;

    .line 8
    .line 9
    iput-object p5, p0, LF/b$i$a;->l:Ljava/util/Map;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, LF/b$i$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz1/m;",
            ">;)V"
        }
    .end annotation

    const-string v0, "list"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, LF/b$i$a;->e:LF/b$e;

    sget-object v1, LF/b$e;->TrafficFiltering:LF/b$e;

    const/16 v2, 0xa

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LF/b$i$a;->i:LF/b;

    invoke-virtual {v0}, LF/b;->r()Ljava/util/List;

    move-result-object v0

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    invoke-static {v0, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 5
    check-cast v3, LD1/g;

    .line 6
    invoke-virtual {v3}, LD1/g;->a()Ljava/lang/String;

    move-result-object v3

    .line 7
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, LF/b$i$a;->j:Ljava/util/List;

    .line 9
    invoke-static {v1}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    .line 10
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 11
    invoke-interface {v1, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 12
    iget-object v4, p0, LF/b$i$a;->i:LF/b;

    .line 13
    iget-object v6, p0, LF/b$i$a;->j:Ljava/util/List;

    .line 14
    iget-object v7, p0, LF/b$i$a;->k:Ljava/util/Map;

    .line 15
    iget-object v8, p0, LF/b$i$a;->l:Ljava/util/Map;

    .line 16
    sget-object v9, LF/b$i$a$c;->e:LF/b$i$a$c;

    sget-object v10, LF/b$i$a$d;->e:LF/b$i$a$d;

    move-object v5, p1

    invoke-static/range {v4 .. v10}, LF/b;->a(LF/b;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    goto/16 :goto_3

    .line 17
    :cond_2
    iget-object v0, p0, LF/b$i$a;->e:LF/b$e;

    sget-object v1, LF/b$e;->AdBlocking:LF/b$e;

    if-ne v0, v1, :cond_5

    iget-object v0, p0, LF/b$i$a;->i:LF/b;

    invoke-virtual {v0}, LF/b;->l()Ljava/util/List;

    move-result-object v0

    .line 18
    new-instance v1, Ljava/util/ArrayList;

    invoke-static {v0, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 20
    check-cast v3, LD1/g;

    .line 21
    invoke-virtual {v3}, LD1/g;->a()Ljava/lang/String;

    move-result-object v3

    .line 22
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 23
    :cond_3
    iget-object v0, p0, LF/b$i$a;->j:Ljava/util/List;

    .line 24
    invoke-static {v1}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    .line 25
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 26
    invoke-interface {v1, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    .line 27
    iget-object v4, p0, LF/b$i$a;->i:LF/b;

    .line 28
    iget-object v6, p0, LF/b$i$a;->j:Ljava/util/List;

    .line 29
    iget-object v7, p0, LF/b$i$a;->k:Ljava/util/Map;

    .line 30
    iget-object v8, p0, LF/b$i$a;->l:Ljava/util/Map;

    .line 31
    sget-object v9, LF/b$i$a$e;->e:LF/b$i$a$e;

    sget-object v10, LF/b$i$a$f;->e:LF/b$i$a$f;

    move-object v5, p1

    invoke-static/range {v4 .. v10}, LF/b;->a(LF/b;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    goto/16 :goto_3

    .line 32
    :cond_5
    iget-object v0, p0, LF/b$i$a;->e:LF/b$e;

    sget-object v1, LF/b$e;->HttpsFiltering:LF/b$e;

    if-ne v0, v1, :cond_8

    iget-object v0, p0, LF/b$i$a;->i:LF/b;

    invoke-virtual {v0}, LF/b;->n()Ljava/util/List;

    move-result-object v0

    .line 33
    new-instance v1, Ljava/util/ArrayList;

    invoke-static {v0, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 34
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 35
    check-cast v2, LD1/g;

    .line 36
    invoke-virtual {v2}, LD1/g;->a()Ljava/lang/String;

    move-result-object v2

    .line 37
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 38
    :cond_6
    iget-object v0, p0, LF/b$i$a;->j:Ljava/util/List;

    .line 39
    invoke-static {v1}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    .line 40
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 41
    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    .line 42
    iget-object v3, p0, LF/b$i$a;->i:LF/b;

    .line 43
    iget-object v5, p0, LF/b$i$a;->j:Ljava/util/List;

    .line 44
    iget-object v6, p0, LF/b$i$a;->k:Ljava/util/Map;

    .line 45
    iget-object v7, p0, LF/b$i$a;->l:Ljava/util/Map;

    .line 46
    sget-object v8, LF/b$i$a$g;->e:LF/b$i$a$g;

    sget-object v9, LF/b$i$a$h;->e:LF/b$i$a$h;

    move-object v4, p1

    invoke-static/range {v3 .. v9}, LF/b;->a(LF/b;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    goto :goto_3

    .line 47
    :cond_8
    iget-object v0, p0, LF/b$i$a;->e:LF/b$e;

    sget-object v1, LF/b$e;->HttpsFiltering:LF/b$e;

    if-ne v0, v1, :cond_a

    iget-object v0, p0, LF/b$i$a;->i:LF/b;

    invoke-virtual {v0}, LF/b;->o()Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, LF/b$i$a;->j:Ljava/util/List;

    .line 48
    invoke-static {v0}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    .line 49
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 50
    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_9

    .line 51
    iget-object v3, p0, LF/b$i$a;->i:LF/b;

    .line 52
    iget-object v5, p0, LF/b$i$a;->j:Ljava/util/List;

    .line 53
    iget-object v6, p0, LF/b$i$a;->k:Ljava/util/Map;

    .line 54
    iget-object v7, p0, LF/b$i$a;->l:Ljava/util/Map;

    .line 55
    sget-object v8, LF/b$i$a$a;->e:LF/b$i$a$a;

    sget-object v9, LF/b$i$a$b;->e:LF/b$i$a$b;

    move-object v4, p1

    invoke-static/range {v3 .. v9}, LF/b;->a(LF/b;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    :cond_a
    :goto_3
    return-void
.end method
