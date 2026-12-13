.class public final LD/b$h;
.super Lkotlin/jvm/internal/r;
.source "PermissionsProvider.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LD/b;->i([LD/b$e;)V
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
        "Lo1/m;",
        ">;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "",
        "Lo1/m;",
        "list",
        "Lm6/E;",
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
.field public final synthetic e:[LD/b$e;

.field public final synthetic i:LD/b;

.field public final synthetic j:Ljava/util/Map;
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

.field public final synthetic k:Ljava/util/Map;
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
.method public constructor <init>([LD/b$e;LD/b;Ljava/util/Map;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "LD/b$e;",
            "LD/b;",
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
    iput-object p1, p0, LD/b$h;->e:[LD/b$e;

    .line 2
    .line 3
    iput-object p2, p0, LD/b$h;->i:LD/b;

    .line 4
    .line 5
    iput-object p3, p0, LD/b$h;->j:Ljava/util/Map;

    .line 6
    .line 7
    iput-object p4, p0, LD/b$h;->k:Ljava/util/Map;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, LD/b$h;->invoke(Ljava/util/List;)V

    sget-object p1, Lm6/E;->a:Lm6/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lo1/m;",
            ">;)V"
        }
    .end annotation

    const-string v0, "list"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, LD/b$h;->e:[LD/b$e;

    sget-object v1, LD/b$e;->TrafficFiltering:LD/b$e;

    invoke-static {v0, v1}, Ln6/i;->D([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/16 v8, 0xa

    if-eqz v0, :cond_1

    .line 3
    iget-object v1, p0, LD/b$h;->i:LD/b;

    .line 4
    invoke-virtual {v1}, LD/b;->o()Ljava/util/List;

    move-result-object v0

    .line 5
    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v0, v8}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 6
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 7
    check-cast v2, Ls1/g;

    .line 8
    invoke-virtual {v2}, Ls1/g;->a()Ljava/lang/String;

    move-result-object v2

    .line 9
    invoke-interface {v3, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 10
    :cond_0
    iget-object v4, p0, LD/b$h;->j:Ljava/util/Map;

    .line 11
    iget-object v5, p0, LD/b$h;->k:Ljava/util/Map;

    .line 12
    sget-object v6, LD/b$h$c;->e:LD/b$h$c;

    sget-object v7, LD/b$h$d;->e:LD/b$h$d;

    move-object v2, p1

    invoke-static/range {v1 .. v7}, LD/b;->a(LD/b;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 13
    :cond_1
    iget-object v0, p0, LD/b$h;->e:[LD/b$e;

    sget-object v1, LD/b$e;->AdBlocking:LD/b$e;

    invoke-static {v0, v1}, Ln6/i;->D([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 14
    iget-object v1, p0, LD/b$h;->i:LD/b;

    .line 15
    invoke-virtual {v1}, LD/b;->j()Ljava/util/List;

    move-result-object v0

    .line 16
    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v0, v8}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 18
    check-cast v2, Ls1/g;

    .line 19
    invoke-virtual {v2}, Ls1/g;->a()Ljava/lang/String;

    move-result-object v2

    .line 20
    invoke-interface {v3, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 21
    :cond_2
    iget-object v4, p0, LD/b$h;->j:Ljava/util/Map;

    .line 22
    iget-object v5, p0, LD/b$h;->k:Ljava/util/Map;

    .line 23
    sget-object v6, LD/b$h$e;->e:LD/b$h$e;

    sget-object v7, LD/b$h$f;->e:LD/b$h$f;

    move-object v2, p1

    invoke-static/range {v1 .. v7}, LD/b;->a(LD/b;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 24
    :cond_3
    iget-object v0, p0, LD/b$h;->e:[LD/b$e;

    sget-object v1, LD/b$e;->HttpsFiltering:LD/b$e;

    invoke-static {v0, v1}, Ln6/i;->D([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 25
    iget-object v1, p0, LD/b$h;->i:LD/b;

    .line 26
    invoke-virtual {v1}, LD/b;->k()Ljava/util/List;

    move-result-object v0

    .line 27
    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v0, v8}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 28
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 29
    check-cast v2, Ls1/g;

    .line 30
    invoke-virtual {v2}, Ls1/g;->a()Ljava/lang/String;

    move-result-object v2

    .line 31
    invoke-interface {v3, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 32
    :cond_4
    iget-object v4, p0, LD/b$h;->j:Ljava/util/Map;

    .line 33
    iget-object v5, p0, LD/b$h;->k:Ljava/util/Map;

    .line 34
    sget-object v6, LD/b$h$g;->e:LD/b$h$g;

    sget-object v7, LD/b$h$h;->e:LD/b$h$h;

    move-object v2, p1

    invoke-static/range {v1 .. v7}, LD/b;->a(LD/b;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 35
    iget-object v1, p0, LD/b$h;->i:LD/b;

    .line 36
    invoke-virtual {v1}, LD/b;->l()Ljava/util/List;

    move-result-object v3

    .line 37
    iget-object v4, p0, LD/b$h;->j:Ljava/util/Map;

    .line 38
    iget-object v5, p0, LD/b$h;->k:Ljava/util/Map;

    .line 39
    sget-object v6, LD/b$h$a;->e:LD/b$h$a;

    sget-object v7, LD/b$h$b;->e:LD/b$h$b;

    invoke-static/range {v1 .. v7}, LD/b;->a(LD/b;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    :cond_5
    return-void
.end method
