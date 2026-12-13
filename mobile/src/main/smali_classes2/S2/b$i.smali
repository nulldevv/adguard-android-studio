.class public final LS2/b$i;
.super Lkotlin/jvm/internal/r;
.source "HttpsFilteredAppsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/b;->n(Ljava/util/Map;Z)V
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
.field public final synthetic e:Ljava/util/Map;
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

.field public final synthetic i:LS2/b;

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(Ljava/util/Map;LS2/b;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "LS2/b;",
            "Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LS2/b$i;->e:Ljava/util/Map;

    .line 2
    .line 3
    iput-object p2, p0, LS2/b$i;->i:LS2/b;

    .line 4
    .line 5
    iput-boolean p3, p0, LS2/b$i;->j:Z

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
    invoke-virtual {p0}, LS2/b$i;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, LS2/b$i;->e:Ljava/util/Map;

    iget-object v1, p0, LS2/b$i;->i:LS2/b;

    iget-boolean v2, p0, LS2/b$i;->j:Z

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    .line 4
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    .line 5
    invoke-static {v1}, LS2/b;->e(LS2/b;)LJ/i;

    move-result-object v4

    new-instance v5, LS2/b$i$a;

    invoke-direct {v5, v2}, LS2/b$i$a;-><init>(Z)V

    invoke-interface {v4, v3, v5}, LJ/i;->T6(ILkotlin/jvm/functions/Function1;)Lm3/s;

    move-result-object v3

    invoke-virtual {v3}, Lm3/s;->c()Ljava/lang/Object;

    .line 6
    invoke-static {v1}, LS2/b;->c(LS2/b;)LJ/h;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-static {v1}, LS2/b;->e(LS2/b;)LJ/i;

    move-result-object v4

    invoke-interface {v4}, LJ/i;->C1()Ljava/util/Map;

    move-result-object v4

    invoke-virtual {v3, v4}, LJ/h;->e(Ljava/util/Map;)V

    goto :goto_0

    .line 7
    :cond_1
    iget-object v0, p0, LS2/b$i;->i:LS2/b;

    invoke-static {v0}, LS2/b;->l(LS2/b;)V

    return-void
.end method
