.class public final LR2/c$d;
.super Lkotlin/jvm/internal/r;
.source "SettingsSearchViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR2/c;->n(Ljava/lang/String;)V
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
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:LR2/c;


# direct methods
.method public constructor <init>(Ljava/lang/String;LR2/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR2/c$d;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LR2/c$d;->i:LR2/c;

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
    invoke-virtual {p0}, LR2/c$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, LR2/c$d;->e:Ljava/lang/String;

    invoke-static {v0}, Lr2/c;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 3
    iget-object v1, p0, LR2/c$d;->i:LR2/c;

    invoke-static {v1}, LR2/c;->i(LR2/c;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    .line 4
    :cond_0
    iget-object v1, p0, LR2/c$d;->i:LR2/c;

    invoke-static {v1, v0}, LR2/c;->k(LR2/c;Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, LR2/c$d;->i:LR2/c;

    invoke-static {v0}, LR2/c;->h(LR2/c;)LC5/b;

    move-result-object v0

    new-instance v1, LR2/c$b;

    iget-object v2, p0, LR2/c$d;->i:LR2/c;

    invoke-static {v2}, LR2/c;->j(LR2/c;)Ljava/util/LinkedHashMap;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v3

    const-string v4, "<get-values>(...)"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3}, Lf7/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v3

    invoke-static {v2, v3}, LR2/c;->g(LR2/c;Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    invoke-direct {v1, v2}, LR2/c$b;-><init>(Ljava/util/List;)V

    invoke-virtual {v0, v1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 6
    iget-object v0, p0, LR2/c$d;->i:LR2/c;

    invoke-virtual {v0}, LR2/c;->m()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LR2/c$d;->i:LR2/c;

    invoke-static {v1}, LR2/c;->h(LR2/c;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
