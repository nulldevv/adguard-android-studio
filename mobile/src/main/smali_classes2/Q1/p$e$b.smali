.class public final LQ1/p$e$b;
.super Lkotlin/jvm/internal/r;
.source "AssistantWebsiteTabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ1/p$e;->a(LN4/J;)V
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
        "LN4/S<",
        "*>;>;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "LN4/S;",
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
.field public final synthetic e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LI2/m$c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:LN4/J;

.field public final synthetic j:LQ1/p;


# direct methods
.method public constructor <init>(Ljava/util/List;LN4/J;LQ1/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LI2/m$c;",
            ">;",
            "LN4/J;",
            "LQ1/p;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LQ1/p$e$b;->e:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, LQ1/p$e$b;->i:LN4/J;

    .line 4
    .line 5
    iput-object p3, p0, LQ1/p$e$b;->j:LQ1/p;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, LQ1/p$e$b;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;)V"
        }
    .end annotation

    const-string v0, "$this$entities"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, LQ1/p$e$b;->e:Ljava/util/List;

    iget-object v1, p0, LQ1/p$e$b;->j:LQ1/p;

    .line 3
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v0, v3}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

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
    check-cast v3, LI2/m$c;

    .line 6
    new-instance v4, LQ1/p$b;

    invoke-direct {v4, v1, v3}, LQ1/p$b;-><init>(LQ1/p;LI2/m$c;)V

    .line 7
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    iget-object p1, p0, LQ1/p$e$b;->i:LN4/J;

    new-instance v0, LQ1/p$a;

    iget-object v1, p0, LQ1/p$e$b;->j:LQ1/p;

    invoke-direct {v0, v1}, LQ1/p$a;-><init>(LQ1/p;)V

    sget-object v1, LQ1/p$e$b$a;->e:LQ1/p$e$b$a;

    invoke-virtual {p1, v0, v1}, LN4/a;->x(LN4/S;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
