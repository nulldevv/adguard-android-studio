.class public final LH/y$m;
.super Lkotlin/jvm/internal/r;
.source "FirewallManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/y;->Nb(I)Le7/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/n<",
        "+",
        "LH/A;",
        "+",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Le7/n;",
        "LH/A;",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "invoke",
        "()Le7/n;",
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
.field public final synthetic e:LH/y;

.field public final synthetic i:I

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

.field public final synthetic k:Z

.field public final synthetic l:Z


# direct methods
.method public constructor <init>(LH/y;ILcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/y$m;->e:LH/y;

    .line 2
    .line 3
    iput p2, p0, LH/y$m;->i:I

    .line 4
    .line 5
    iput-object p3, p0, LH/y$m;->j:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 6
    .line 7
    iput-boolean p4, p0, LH/y$m;->k:Z

    .line 8
    .line 9
    iput-boolean p5, p0, LH/y$m;->l:Z

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final invoke()Le7/n;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Le7/n<",
            "LH/A;",
            "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LH/y$m;->e:LH/y;

    invoke-static {v0}, LH/y;->K1(LH/y;)Lj3/a;

    move-result-object v0

    invoke-virtual {v0}, Lj3/a;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    const/4 v1, 0x0

    if-eqz v0, :cond_b

    iget v2, p0, LH/y$m;->i:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LH/u;

    if-eqz v0, :cond_b

    .line 3
    iget-object v2, p0, LH/y$m;->e:LH/y;

    iget-object v3, p0, LH/y$m;->j:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    iget-boolean v4, p0, LH/y$m;->k:Z

    iget-boolean v5, p0, LH/y$m;->l:Z

    .line 4
    invoke-virtual {v2}, LH/y;->Y2()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-static {}, LH/y;->O2()LH/y$d;

    move-result-object v0

    invoke-virtual {v0}, LH/y$d;->a()LC3/n;

    move-result-object v0

    const-string v2, "Cannot choose \'custom app rule firewall strategy\' since custom rules are disabled"

    invoke-interface {v0, v2}, LC3/n;->debug(Ljava/lang/String;)V

    :cond_0
    move-object v0, v1

    goto/16 :goto_0

    :cond_1
    if-eqz v4, :cond_3

    .line 5
    invoke-virtual {v0}, Lz1/l;->g()Ljava/lang/Boolean;

    move-result-object v2

    .line 6
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    new-instance v0, LH/c;

    invoke-direct {v0, v3}, LH/c;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_0

    .line 7
    :cond_2
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    new-instance v0, LH/m;

    invoke-direct {v0, v3}, LH/m;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_0

    .line 8
    :cond_3
    sget-object v2, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->Cellular:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    sget-object v4, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->Any:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    filled-new-array {v2, v4}, [Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    move-result-object v2

    invoke-static {v3, v2}, Lx3/k;->a(Ljava/lang/Enum;[Ljava/lang/Enum;)Z

    move-result v2

    if-eqz v2, :cond_7

    .line 9
    invoke-virtual {v0}, Lz1/l;->c()Ljava/lang/Boolean;

    move-result-object v2

    .line 10
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    new-instance v0, LH/a;

    invoke-direct {v0, v3}, LH/a;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_0

    .line 11
    :cond_4
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2, v6}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    new-instance v0, LH/k;

    invoke-direct {v0, v3}, LH/k;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_0

    .line 12
    :cond_5
    invoke-virtual {v0}, Lz1/l;->d()Ljava/lang/Boolean;

    move-result-object v0

    .line 13
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    if-eqz v5, :cond_0

    new-instance v0, LH/b;

    invoke-direct {v0, v3}, LH/b;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_0

    .line 14
    :cond_6
    invoke-static {v0, v6}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    if-eqz v5, :cond_0

    new-instance v0, LH/l;

    invoke-direct {v0, v3}, LH/l;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_0

    .line 15
    :cond_7
    sget-object v2, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->WiFi:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    filled-new-array {v2, v4}, [Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    move-result-object v2

    invoke-static {v3, v2}, Lx3/k;->a(Ljava/lang/Enum;[Ljava/lang/Enum;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 16
    invoke-virtual {v0}, Lz1/l;->e()Ljava/lang/Boolean;

    move-result-object v2

    .line 17
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_8

    new-instance v0, LH/d;

    invoke-direct {v0, v3}, LH/d;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_0

    .line 18
    :cond_8
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2, v6}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_9

    new-instance v0, LH/n;

    invoke-direct {v0, v3}, LH/n;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_0

    .line 19
    :cond_9
    invoke-virtual {v0}, Lz1/l;->f()Ljava/lang/Boolean;

    move-result-object v0

    .line 20
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_a

    if-eqz v5, :cond_0

    new-instance v0, LH/e;

    invoke-direct {v0, v3}, LH/e;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_0

    .line 21
    :cond_a
    invoke-static {v0, v6}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    if-eqz v5, :cond_0

    new-instance v0, LH/o;

    invoke-direct {v0, v3}, LH/o;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    :goto_0
    if-eqz v0, :cond_b

    :goto_1
    move-object v1, v0

    goto/16 :goto_2

    .line 22
    :cond_b
    iget-object v0, p0, LH/y$m;->e:LH/y;

    iget-object v2, p0, LH/y$m;->j:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    iget-boolean v3, p0, LH/y$m;->k:Z

    iget-boolean v4, p0, LH/y$m;->l:Z

    invoke-static {v0}, LH/y;->s6(LH/y;)LH/B;

    move-result-object v5

    .line 23
    invoke-virtual {v0}, LH/y;->O1()Z

    move-result v0

    if-nez v0, :cond_c

    invoke-static {}, LH/y;->O2()LH/y$d;

    move-result-object v0

    invoke-virtual {v0}, LH/y$d;->a()LC3/n;

    move-result-object v0

    const-string v2, "Cannot choose \'global firewall strategy\' since global rule is disabled"

    invoke-interface {v0, v2}, LC3/n;->debug(Ljava/lang/String;)V

    goto/16 :goto_2

    :cond_c
    if-eqz v3, :cond_f

    .line 24
    invoke-virtual {v5}, LH/B;->e()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_d

    .line 25
    new-instance v0, LH/h;

    invoke-direct {v0, v2}, LH/h;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_1

    :cond_d
    if-nez v0, :cond_e

    .line 26
    new-instance v0, LH/r;

    invoke-direct {v0, v2}, LH/r;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_1

    :cond_e
    new-instance v0, Le7/l;

    invoke-direct {v0}, Le7/l;-><init>()V

    throw v0

    .line 27
    :cond_f
    sget-object v0, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->Cellular:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    sget-object v3, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->Any:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    filled-new-array {v0, v3}, [Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    move-result-object v0

    invoke-static {v2, v0}, Lx3/k;->a(Ljava/lang/Enum;[Ljava/lang/Enum;)Z

    move-result v0

    if-eqz v0, :cond_13

    .line 28
    invoke-virtual {v5}, LH/B;->a()Z

    move-result v0

    if-nez v0, :cond_10

    new-instance v0, LH/p;

    invoke-direct {v0, v2}, LH/p;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_1

    .line 29
    :cond_10
    invoke-virtual {v5}, LH/B;->b()Z

    move-result v0

    if-nez v0, :cond_11

    if-eqz v4, :cond_11

    new-instance v0, LH/q;

    invoke-direct {v0, v2}, LH/q;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_1

    :cond_11
    if-eqz v4, :cond_12

    .line 30
    new-instance v0, LH/g;

    invoke-direct {v0, v2}, LH/g;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_1

    .line 31
    :cond_12
    new-instance v0, LH/f;

    invoke-direct {v0, v2}, LH/f;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_1

    .line 32
    :cond_13
    sget-object v0, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->WiFi:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    filled-new-array {v0, v3}, [Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    move-result-object v0

    invoke-static {v2, v0}, Lx3/k;->a(Ljava/lang/Enum;[Ljava/lang/Enum;)Z

    move-result v0

    if-eqz v0, :cond_17

    .line 33
    invoke-virtual {v5}, LH/B;->c()Z

    move-result v0

    if-nez v0, :cond_14

    new-instance v0, LH/s;

    invoke-direct {v0, v2}, LH/s;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_1

    .line 34
    :cond_14
    invoke-virtual {v5}, LH/B;->d()Z

    move-result v0

    if-nez v0, :cond_15

    if-eqz v4, :cond_15

    new-instance v0, LH/t;

    invoke-direct {v0, v2}, LH/t;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_1

    :cond_15
    if-eqz v4, :cond_16

    .line 35
    new-instance v0, LH/j;

    invoke-direct {v0, v2}, LH/j;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_1

    .line 36
    :cond_16
    new-instance v0, LH/i;

    invoke-direct {v0, v2}, LH/i;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_1

    .line 37
    :cond_17
    :goto_2
    iget-object v0, p0, LH/y$m;->j:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    invoke-static {v1, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH/y$m;->invoke()Le7/n;

    move-result-object v0

    return-object v0
.end method
