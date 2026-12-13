.class public final LI0/f$j;
.super Lkotlin/jvm/internal/r;
.source "OutboundProxyManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI0/f;->Fb(Lh/d$e;)V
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
.field public final synthetic e:LI0/f;

.field public final synthetic i:Lh/d$e;


# direct methods
.method public constructor <init>(LI0/f;Lh/d$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI0/f$j;->e:LI0/f;

    .line 2
    .line 3
    iput-object p2, p0, LI0/f$j;->i:Lh/d$e;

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
    invoke-virtual {p0}, LI0/f$j;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    invoke-static {}, LI0/f;->O2()LC3/n;

    move-result-object v0

    const-string v1, "\'Apps list changed\' event received"

    invoke-interface {v0, v1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LI0/f$j;->e:LI0/f;

    invoke-virtual {v0}, LI0/f;->Cb()Ljava/util/List;

    move-result-object v0

    .line 4
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 6
    check-cast v2, Lz1/n;

    .line 7
    invoke-virtual {v2}, Lz1/n;->c()Ljava/util/List;

    move-result-object v2

    .line 8
    invoke-static {v1, v2}, Lf7/q;->C(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    goto :goto_0

    .line 9
    :cond_0
    invoke-static {v1}, Lf7/q;->X0(Ljava/lang/Iterable;)Ljava/util/HashSet;

    move-result-object v0

    .line 10
    iget-object v1, p0, LI0/f$j;->i:Lh/d$e;

    invoke-virtual {v1}, Lh/d$e;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    .line 11
    iget-object v1, p0, LI0/f$j;->e:LI0/f;

    invoke-static {v1}, LI0/f;->S2(LI0/f;)Lj3/a;

    move-result-object v1

    invoke-virtual {v1}, Lj3/a;->b()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    const-class v2, LI0/d$a;

    if-eqz v1, :cond_1

    iget-object v3, p0, LI0/f$j;->i:Lh/d$e;

    invoke-virtual {v3}, Lh/d$e;->b()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v1, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_1

    goto :goto_1

    :cond_1
    if-nez v0, :cond_2

    iget-object v0, p0, LI0/f$j;->e:LI0/f;

    invoke-static {v0}, LI0/f;->c2(LI0/f;)Lm3/e;

    move-result-object v0

    sget-object v1, LI0/d$a;->a:LI0/d$a;

    .line 12
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    .line 13
    :cond_2
    :goto_1
    iget-object v0, p0, LI0/f$j;->e:LI0/f;

    invoke-static {v0}, LI0/f;->S2(LI0/f;)Lj3/a;

    move-result-object v0

    invoke-virtual {v0}, Lj3/a;->g()V

    .line 14
    iget-object v0, p0, LI0/f$j;->e:LI0/f;

    invoke-static {v0}, LI0/f;->S2(LI0/f;)Lj3/a;

    move-result-object v0

    invoke-virtual {v0}, Lj3/a;->b()Ljava/lang/Object;

    .line 15
    iget-object v0, p0, LI0/f$j;->e:LI0/f;

    invoke-static {v0}, LI0/f;->c2(LI0/f;)Lm3/e;

    move-result-object v0

    sget-object v1, LI0/d$a;->a:LI0/d$a;

    .line 16
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
