.class public final LS2/h$d;
.super Lkotlin/jvm/internal/r;
.source "RoutingModeViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/h;->e()V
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
.field public final synthetic e:LS2/h;


# direct methods
.method public constructor <init>(LS2/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/h$d;->e:LS2/h;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LS2/h$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 9

    .line 2
    sget-object v0, Lk3/a;->a:Lk3/a;

    invoke-virtual {v0}, Lk3/a;->d()Z

    move-result v5

    .line 3
    sget-object v0, LI5/c;->a:LI5/c;

    invoke-virtual {v0}, LI5/c;->f()LI5/b;

    move-result-object v0

    sget-object v1, LI5/b$a;->a:LI5/b$a;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    xor-int/lit8 v6, v0, 0x1

    .line 4
    iget-object v0, p0, LS2/h$d;->e:LS2/h;

    invoke-static {v0}, LS2/h;->b(LS2/h;)LY0/c;

    move-result-object v0

    invoke-interface {v0}, LY0/c;->w3()Lcom/adguard/android/storage/RoutingMode;

    move-result-object v0

    .line 5
    new-instance v2, LS2/h$c;

    .line 6
    sget-object v3, Lcom/adguard/android/storage/RoutingMode;->LocalVpn:Lcom/adguard/android/storage/RoutingMode;

    const/4 v4, 0x0

    if-ne v3, v0, :cond_0

    move v7, v1

    goto :goto_0

    :cond_0
    move v7, v4

    .line 7
    :goto_0
    invoke-direct {v2, v3, v7, v1}, LS2/h$c;-><init>(Lcom/adguard/android/storage/RoutingMode;ZZ)V

    .line 8
    new-instance v3, LS2/h$c;

    .line 9
    sget-object v7, Lcom/adguard/android/storage/RoutingMode;->AutoProxy:Lcom/adguard/android/storage/RoutingMode;

    if-ne v7, v0, :cond_1

    move v8, v1

    goto :goto_1

    :cond_1
    move v8, v4

    .line 10
    :goto_1
    invoke-direct {v3, v7, v8, v6}, LS2/h$c;-><init>(Lcom/adguard/android/storage/RoutingMode;ZZ)V

    .line 11
    new-instance v7, LS2/h$c;

    .line 12
    sget-object v8, Lcom/adguard/android/storage/RoutingMode;->ManualProxy:Lcom/adguard/android/storage/RoutingMode;

    if-ne v8, v0, :cond_2

    move v0, v1

    goto :goto_2

    :cond_2
    move v0, v4

    :goto_2
    if-nez v5, :cond_4

    if-eqz v6, :cond_3

    goto :goto_3

    :cond_3
    move v1, v4

    .line 13
    :cond_4
    :goto_3
    invoke-direct {v7, v8, v0, v1}, LS2/h$c;-><init>(Lcom/adguard/android/storage/RoutingMode;ZZ)V

    filled-new-array {v2, v3, v7}, [LS2/h$c;

    move-result-object v0

    .line 14
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    .line 15
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, LS2/h$c;

    invoke-virtual {v3}, LS2/h$c;->b()Lcom/adguard/android/storage/RoutingMode;

    move-result-object v3

    sget-object v7, Lcom/adguard/android/storage/RoutingMode;->ManualProxy:Lcom/adguard/android/storage/RoutingMode;

    if-ne v3, v7, :cond_5

    goto :goto_4

    :cond_6
    const/4 v1, 0x0

    :goto_4
    check-cast v1, LS2/h$c;

    if-eqz v1, :cond_7

    invoke-virtual {v1}, LS2/h$c;->a()Z

    move-result v0

    move v3, v0

    goto :goto_5

    :cond_7
    move v3, v4

    .line 16
    :goto_5
    iget-object v0, p0, LS2/h$d;->e:LS2/h;

    invoke-static {v0}, LS2/h;->a(LS2/h;)LC5/b;

    move-result-object v0

    new-instance v7, LS2/h$b;

    iget-object v1, p0, LS2/h$d;->e:LS2/h;

    invoke-static {v1}, LS2/h;->b(LS2/h;)LY0/c;

    move-result-object v1

    invoke-interface {v1}, LY0/c;->y0()I

    move-result v4

    move-object v1, v7

    invoke-direct/range {v1 .. v6}, LS2/h$b;-><init>(Ljava/util/List;ZIZZ)V

    invoke-virtual {v0, v7}, LC5/b;->e(Ljava/lang/Object;)V

    .line 17
    iget-object v0, p0, LS2/h$d;->e:LS2/h;

    invoke-virtual {v0}, LS2/h;->d()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LS2/h$d;->e:LS2/h;

    invoke-static {v1}, LS2/h;->a(LS2/h;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
