.class public final LI3/k$f;
.super Lkotlin/jvm/internal/r;
.source "SceneDialogViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI3/k;->E(JLE3/b;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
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
.field public final synthetic e:LE3/b;

.field public final synthetic i:LI3/k;

.field public final synthetic j:Landroid/content/Context;

.field public final synthetic k:J


# direct methods
.method public constructor <init>(LE3/b;LI3/k;Landroid/content/Context;J)V
    .locals 0

    .line 1
    iput-object p1, p0, LI3/k$f;->e:LE3/b;

    .line 2
    .line 3
    iput-object p2, p0, LI3/k$f;->i:LI3/k;

    .line 4
    .line 5
    iput-object p3, p0, LI3/k$f;->j:Landroid/content/Context;

    .line 6
    .line 7
    iput-wide p4, p0, LI3/k$f;->k:J

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI3/k$f;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 12

    .line 2
    iget-object v0, p0, LI3/k$f;->e:LE3/b;

    iget-object v1, p0, LI3/k$f;->i:LI3/k;

    iget-object v2, p0, LI3/k$f;->j:Landroid/content/Context;

    .line 3
    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v0, v4}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 5
    check-cast v4, LE3/a;

    .line 6
    invoke-static {v1, v4, v2}, LI3/k;->m(LI3/k;LE3/a;Landroid/content/Context;)LC3/a;

    move-result-object v4

    .line 7
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, LI3/k$f;->i:LI3/k;

    iget-wide v5, p0, LI3/k$f;->k:J

    .line 9
    invoke-static {v0, v3}, LI3/k;->t(LI3/k;Ljava/util/List;)V

    .line 10
    invoke-static {v0}, LI3/k;->n(LI3/k;)Lp2/e;

    move-result-object v1

    new-instance v2, LI3/i;

    .line 11
    invoke-static {v0}, LI3/k;->p(LI3/k;)Ljava/util/List;

    move-result-object v3

    if-nez v3, :cond_1

    const-string v3, "inflaters"

    invoke-static {v3}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    const/4 v3, 0x0

    :cond_1
    move-object v7, v3

    .line 12
    invoke-static {v0}, LI3/k;->q(LI3/k;)LB3/t;

    move-result-object v8

    .line 13
    new-instance v9, LI3/k$f$a;

    invoke-direct {v9, v0}, LI3/k$f$a;-><init>(LI3/k;)V

    new-instance v10, LI3/k$f$b;

    invoke-direct {v10, v0}, LI3/k$f$b;-><init>(LI3/k;)V

    new-instance v11, LI3/k$f$c;

    invoke-direct {v11, v0}, LI3/k$f$c;-><init>(LI3/k;)V

    move-object v4, v2

    invoke-direct/range {v4 .. v11}, LI3/i;-><init>(JLjava/util/List;LB3/t;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 14
    const-class v0, LI3/i;

    invoke-static {v0}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
