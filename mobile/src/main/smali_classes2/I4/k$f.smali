.class public final LI4/k$f;
.super Lkotlin/jvm/internal/r;
.source "SceneDialogViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI4/k;->E(JLD4/b;Landroid/content/Context;)V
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
.field public final synthetic e:LD4/b;

.field public final synthetic i:LI4/k;

.field public final synthetic j:Landroid/content/Context;

.field public final synthetic k:J


# direct methods
.method public constructor <init>(LD4/b;LI4/k;Landroid/content/Context;J)V
    .locals 0

    .line 1
    iput-object p1, p0, LI4/k$f;->e:LD4/b;

    .line 2
    .line 3
    iput-object p2, p0, LI4/k$f;->i:LI4/k;

    .line 4
    .line 5
    iput-object p3, p0, LI4/k$f;->j:Landroid/content/Context;

    .line 6
    .line 7
    iput-wide p4, p0, LI4/k$f;->k:J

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
    invoke-virtual {p0}, LI4/k$f;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 12

    .line 2
    iget-object v0, p0, LI4/k$f;->e:LD4/b;

    iget-object v1, p0, LI4/k$f;->i:LI4/k;

    iget-object v2, p0, LI4/k$f;->j:Landroid/content/Context;

    .line 3
    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v0, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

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
    check-cast v4, LD4/a;

    .line 6
    invoke-static {v1, v4, v2}, LI4/k;->m(LI4/k;LD4/a;Landroid/content/Context;)LB4/a;

    move-result-object v4

    .line 7
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, LI4/k$f;->i:LI4/k;

    iget-wide v5, p0, LI4/k$f;->k:J

    .line 9
    invoke-static {v0, v3}, LI4/k;->t(LI4/k;Ljava/util/List;)V

    .line 10
    invoke-static {v0}, LI4/k;->n(LI4/k;)Lm3/e;

    move-result-object v1

    new-instance v2, LI4/i;

    .line 11
    invoke-static {v0}, LI4/k;->p(LI4/k;)Ljava/util/List;

    move-result-object v3

    if-nez v3, :cond_1

    const-string v3, "inflaters"

    invoke-static {v3}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    const/4 v3, 0x0

    :cond_1
    move-object v7, v3

    .line 12
    invoke-static {v0}, LI4/k;->q(LI4/k;)LA4/A;

    move-result-object v8

    .line 13
    new-instance v9, LI4/k$f$a;

    invoke-direct {v9, v0}, LI4/k$f$a;-><init>(LI4/k;)V

    new-instance v10, LI4/k$f$b;

    invoke-direct {v10, v0}, LI4/k$f$b;-><init>(LI4/k;)V

    new-instance v11, LI4/k$f$c;

    invoke-direct {v11, v0}, LI4/k$f$c;-><init>(LI4/k;)V

    move-object v4, v2

    invoke-direct/range {v4 .. v11}, LI4/i;-><init>(JLjava/util/List;LA4/A;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 14
    const-class v0, LI4/i;

    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
