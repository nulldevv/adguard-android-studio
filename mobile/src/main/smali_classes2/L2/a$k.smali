.class public final LL2/a$k;
.super Lkotlin/jvm/internal/r;
.source "AutomaticDnsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL2/a;->q()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL2/a$k$a;
    }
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
.field public final synthetic e:LL2/a;


# direct methods
.method public constructor <init>(LL2/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL2/a$k;->e:LL2/a;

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
    invoke-virtual {p0}, LL2/a$k;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 15

    .line 2
    iget-object v0, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v0}, LL2/a;->d(LL2/a;)LI0/d;

    move-result-object v0

    invoke-interface {v0}, LI0/d;->h5()LI0/c;

    move-result-object v11

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz v11, :cond_0

    .line 3
    invoke-virtual {v11}, LI0/c;->h()LI0/c$a;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, LI0/c$a;->e()Z

    move-result v2

    if-ne v2, v1, :cond_0

    iget-object v2, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v2}, LL2/a;->d(LL2/a;)LI0/d;

    move-result-object v2

    invoke-interface {v2}, LI0/d;->f0()Z

    move-result v2

    if-eqz v2, :cond_0

    move v10, v1

    goto :goto_0

    :cond_0
    move v10, v0

    .line 4
    :goto_0
    iget-object v2, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v2}, LL2/a;->f(LL2/a;)LY0/c;

    move-result-object v2

    invoke-interface {v2}, LY0/c;->w3()Lcom/adguard/android/storage/RoutingMode;

    move-result-object v2

    sget-object v3, Lcom/adguard/android/storage/RoutingMode;->ManualProxy:Lcom/adguard/android/storage/RoutingMode;

    if-ne v2, v3, :cond_1

    move v9, v1

    goto :goto_1

    :cond_1
    move v9, v0

    .line 5
    :goto_1
    iget-object v2, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v2}, LL2/a;->e(LL2/a;)Lw3/f;

    move-result-object v2

    const/4 v3, 0x0

    invoke-static {v2, v0, v1, v3}, Lw3/f$a;->a(Lw3/f;ZILjava/lang/Object;)Lw3/c;

    move-result-object v2

    instance-of v2, v2, Lw3/c$c;

    xor-int/lit8 v8, v2, 0x1

    .line 6
    iget-object v2, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v2}, LL2/a;->b(LL2/a;)Ly/c;

    move-result-object v2

    invoke-interface {v2}, Ly/c;->d2()Z

    move-result v7

    .line 7
    iget-object v2, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v2}, LL2/a;->a(LL2/a;)LC5/b;

    move-result-object v13

    .line 8
    iget-object v2, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v2}, LL2/a;->b(LL2/a;)Ly/c;

    move-result-object v2

    invoke-interface {v2}, Ly/c;->C5()Z

    move-result v2

    if-eqz v2, :cond_2

    sget-object v2, LL2/a$e$b;->a:LL2/a$e$b;

    goto :goto_2

    .line 9
    :cond_2
    new-instance v2, LL2/a$e$a;

    iget-object v4, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v4}, LL2/a;->b(LL2/a;)Ly/c;

    move-result-object v4

    const/4 v5, 0x2

    invoke-static {v4, v1, v0, v5, v3}, Ly/c$a;->a(Ly/c;ZZILjava/lang/Object;)Ljava/util/List;

    move-result-object v4

    invoke-direct {v2, v4}, LL2/a$e$a;-><init>(Ljava/util/List;)V

    .line 10
    :goto_2
    iget-object v4, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v4}, LL2/a;->b(LL2/a;)Ly/c;

    move-result-object v4

    invoke-interface {v4}, Ly/c;->i2()Ljava/util/List;

    move-result-object v4

    .line 11
    iget-object v5, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v5}, LL2/a;->b(LL2/a;)Ly/c;

    move-result-object v5

    invoke-interface {v5}, Ly/c;->l4()Ljava/util/List;

    move-result-object v5

    .line 12
    iget-object v6, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v6}, LL2/a;->d(LL2/a;)LI0/d;

    move-result-object v6

    invoke-interface {v6}, LI0/d;->h5()LI0/c;

    move-result-object v6

    if-eqz v6, :cond_5

    .line 13
    invoke-virtual {v6}, LI0/c;->h()LI0/c$a;

    move-result-object v6

    if-eqz v6, :cond_5

    .line 14
    iget-object v12, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v12}, LL2/a;->d(LL2/a;)LI0/d;

    move-result-object v12

    invoke-interface {v12}, LI0/d;->f0()Z

    move-result v12

    if-eqz v12, :cond_3

    invoke-virtual {v6}, LI0/c$a;->i()Lcom/adguard/corelibs/network/OutboundProxyMode;

    move-result-object v12

    sget-object v14, Lcom/adguard/corelibs/network/OutboundProxyMode;->SOCKS5:Lcom/adguard/corelibs/network/OutboundProxyMode;

    if-ne v12, v14, :cond_3

    goto :goto_3

    :cond_3
    move-object v6, v3

    :goto_3
    if-eqz v6, :cond_5

    .line 15
    invoke-virtual {v6}, LI0/c$a;->f()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-virtual {v6}, LI0/c$a;->l()Z

    move-result v3

    if-eqz v3, :cond_4

    move v3, v1

    goto :goto_4

    :cond_4
    move v3, v0

    :goto_4
    move v6, v3

    goto :goto_6

    .line 16
    :cond_5
    iget-object v6, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v6}, LL2/a;->c(LL2/a;)Ln0/b;

    move-result-object v6

    invoke-interface {v6}, Ln0/b;->u8()Ln0/d;

    move-result-object v6

    if-eqz v6, :cond_6

    invoke-virtual {v6}, Ln0/d;->e()Lcom/adguard/kit/integration/WorkState;

    move-result-object v3

    :cond_6
    if-nez v3, :cond_7

    goto :goto_5

    :cond_7
    sget-object v6, LL2/a$k$a;->a:[I

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v3, v6, v3

    if-ne v3, v1, :cond_8

    move v6, v1

    goto :goto_6

    :cond_8
    :goto_5
    move v6, v0

    .line 17
    :goto_6
    iget-object v3, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v3}, LL2/a;->b(LL2/a;)Ly/c;

    move-result-object v3

    invoke-interface {v3}, Ly/c;->D7()LI3/b;

    move-result-object v3

    if-nez v3, :cond_9

    move v12, v1

    goto :goto_7

    :cond_9
    move v12, v0

    :goto_7
    if-nez v10, :cond_a

    if-nez v9, :cond_a

    if-nez v8, :cond_a

    if-eqz v7, :cond_a

    move v0, v1

    .line 18
    :cond_a
    invoke-static {v0}, LX4/b;->j(Z)LX4/a;

    move-result-object v0

    .line 19
    new-instance v14, LL2/a$d;

    move-object v1, v14

    move-object v3, v4

    move-object v4, v5

    move v5, v6

    move v6, v12

    move-object v12, v0

    invoke-direct/range {v1 .. v12}, LL2/a$d;-><init>(LL2/a$e;Ljava/util/List;Ljava/util/List;ZZZZZZLI0/c;LX4/a;)V

    invoke-virtual {v13, v14}, LC5/b;->e(Ljava/lang/Object;)V

    .line 20
    iget-object v0, p0, LL2/a$k;->e:LL2/a;

    invoke-virtual {v0}, LL2/a;->l()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LL2/a$k;->e:LL2/a;

    invoke-static {v1}, LL2/a;->a(LL2/a;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
