.class public final LF/y$j;
.super Lkotlin/jvm/internal/r;
.source "FirewallManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF/y;->p2(I)Lm6/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/n<",
        "+",
        "LF/A;",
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
        "Lm6/n;",
        "LF/A;",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "invoke",
        "()Lm6/n;",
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
.field public final synthetic e:LF/y;

.field public final synthetic i:I

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

.field public final synthetic k:Z

.field public final synthetic l:Z


# direct methods
.method public constructor <init>(LF/y;ILcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, LF/y$j;->e:LF/y;

    .line 2
    .line 3
    iput p2, p0, LF/y$j;->i:I

    .line 4
    .line 5
    iput-object p3, p0, LF/y$j;->j:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 6
    .line 7
    iput-boolean p4, p0, LF/y$j;->k:Z

    .line 8
    .line 9
    iput-boolean p5, p0, LF/y$j;->l:Z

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LF/y$j;->invoke()Lm6/n;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Lm6/n;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm6/n<",
            "LF/A;",
            "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LF/y$j;->e:LF/y;

    invoke-static {v0}, LF/y;->S1(LF/y;)Lm2/a;

    move-result-object v0

    invoke-virtual {v0}, Lm2/a;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    const/4 v1, 0x0

    if-eqz v0, :cond_b

    iget v2, p0, LF/y$j;->i:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LF/u;

    if-eqz v0, :cond_b

    .line 3
    iget-object v2, p0, LF/y$j;->e:LF/y;

    iget-object v3, p0, LF/y$j;->j:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    iget-boolean v4, p0, LF/y$j;->k:Z

    iget-boolean v5, p0, LF/y$j;->l:Z

    .line 4
    invoke-virtual {v2}, LF/y;->s2()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-static {}, LF/y;->V1()LF/y$d;

    move-result-object v0

    invoke-virtual {v0}, LF/y$d;->a()LF2/n;

    move-result-object v0

    const-string v2, "Cannot choose \'custom app rule firewall strategy\' since custom rules are disabled"

    invoke-interface {v0, v2}, LF2/n;->debug(Ljava/lang/String;)V

    :cond_0
    move-object v0, v1

    goto/16 :goto_0

    :cond_1
    if-eqz v4, :cond_3

    .line 5
    invoke-virtual {v0}, Lo1/l;->g()Ljava/lang/Boolean;

    move-result-object v2

    .line 6
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v4}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    new-instance v0, LF/c;

    invoke-direct {v0, v3}, LF/c;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_0

    .line 7
    :cond_2
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2, v4}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    new-instance v0, LF/m;

    invoke-direct {v0, v3}, LF/m;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_0

    .line 8
    :cond_3
    sget-object v2, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->Cellular:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    sget-object v4, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->Any:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    filled-new-array {v2, v4}, [Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    move-result-object v2

    invoke-static {v3, v2}, LA2/k;->a(Ljava/lang/Enum;[Ljava/lang/Enum;)Z

    move-result v2

    if-eqz v2, :cond_7

    .line 9
    invoke-virtual {v0}, Lo1/l;->c()Ljava/lang/Boolean;

    move-result-object v2

    .line 10
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v4}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    new-instance v0, LF/a;

    invoke-direct {v0, v3}, LF/a;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_0

    .line 11
    :cond_4
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2, v6}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    new-instance v0, LF/k;

    invoke-direct {v0, v3}, LF/k;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_0

    .line 12
    :cond_5
    invoke-virtual {v0}, Lo1/l;->d()Ljava/lang/Boolean;

    move-result-object v0

    .line 13
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    if-eqz v5, :cond_0

    new-instance v0, LF/b;

    invoke-direct {v0, v3}, LF/b;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_0

    .line 14
    :cond_6
    invoke-static {v0, v6}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    if-eqz v5, :cond_0

    new-instance v0, LF/l;

    invoke-direct {v0, v3}, LF/l;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_0

    .line 15
    :cond_7
    sget-object v2, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->WiFi:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    filled-new-array {v2, v4}, [Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    move-result-object v2

    invoke-static {v3, v2}, LA2/k;->a(Ljava/lang/Enum;[Ljava/lang/Enum;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 16
    invoke-virtual {v0}, Lo1/l;->e()Ljava/lang/Boolean;

    move-result-object v2

    .line 17
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v4}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_8

    new-instance v0, LF/d;

    invoke-direct {v0, v3}, LF/d;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_0

    .line 18
    :cond_8
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2, v6}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_9

    new-instance v0, LF/n;

    invoke-direct {v0, v3}, LF/n;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_0

    .line 19
    :cond_9
    invoke-virtual {v0}, Lo1/l;->f()Ljava/lang/Boolean;

    move-result-object v0

    .line 20
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_a

    if-eqz v5, :cond_0

    new-instance v0, LF/e;

    invoke-direct {v0, v3}, LF/e;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_0

    .line 21
    :cond_a
    invoke-static {v0, v6}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    if-eqz v5, :cond_0

    new-instance v0, LF/o;

    invoke-direct {v0, v3}, LF/o;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    :goto_0
    if-eqz v0, :cond_b

    :goto_1
    move-object v1, v0

    goto/16 :goto_2

    .line 22
    :cond_b
    iget-object v0, p0, LF/y$j;->e:LF/y;

    iget-object v2, p0, LF/y$j;->j:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    iget-boolean v3, p0, LF/y$j;->k:Z

    iget-boolean v4, p0, LF/y$j;->l:Z

    invoke-static {v0}, LF/y;->X1(LF/y;)LF/B;

    move-result-object v5

    .line 23
    invoke-virtual {v0}, LF/y;->x2()Z

    move-result v0

    if-nez v0, :cond_c

    invoke-static {}, LF/y;->V1()LF/y$d;

    move-result-object v0

    invoke-virtual {v0}, LF/y$d;->a()LF2/n;

    move-result-object v0

    const-string v2, "Cannot choose \'global firewall strategy\' since global rule is disabled"

    invoke-interface {v0, v2}, LF2/n;->debug(Ljava/lang/String;)V

    goto/16 :goto_2

    :cond_c
    if-eqz v3, :cond_f

    .line 24
    invoke-virtual {v5}, LF/B;->e()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_d

    .line 25
    new-instance v0, LF/h;

    invoke-direct {v0, v2}, LF/h;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_1

    :cond_d
    if-nez v0, :cond_e

    .line 26
    new-instance v0, LF/r;

    invoke-direct {v0, v2}, LF/r;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_1

    :cond_e
    new-instance v0, Lm6/l;

    invoke-direct {v0}, Lm6/l;-><init>()V

    throw v0

    .line 27
    :cond_f
    sget-object v0, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->Cellular:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    sget-object v3, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->Any:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    filled-new-array {v0, v3}, [Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    move-result-object v0

    invoke-static {v2, v0}, LA2/k;->a(Ljava/lang/Enum;[Ljava/lang/Enum;)Z

    move-result v0

    if-eqz v0, :cond_13

    .line 28
    invoke-virtual {v5}, LF/B;->a()Z

    move-result v0

    if-nez v0, :cond_10

    new-instance v0, LF/p;

    invoke-direct {v0, v2}, LF/p;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_1

    .line 29
    :cond_10
    invoke-virtual {v5}, LF/B;->b()Z

    move-result v0

    if-nez v0, :cond_11

    if-eqz v4, :cond_11

    new-instance v0, LF/q;

    invoke-direct {v0, v2}, LF/q;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_1

    :cond_11
    if-eqz v4, :cond_12

    .line 30
    new-instance v0, LF/g;

    invoke-direct {v0, v2}, LF/g;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_1

    .line 31
    :cond_12
    new-instance v0, LF/f;

    invoke-direct {v0, v2}, LF/f;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto :goto_1

    .line 32
    :cond_13
    sget-object v0, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->WiFi:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    filled-new-array {v0, v3}, [Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    move-result-object v0

    invoke-static {v2, v0}, LA2/k;->a(Ljava/lang/Enum;[Ljava/lang/Enum;)Z

    move-result v0

    if-eqz v0, :cond_17

    .line 33
    invoke-virtual {v5}, LF/B;->c()Z

    move-result v0

    if-nez v0, :cond_14

    new-instance v0, LF/s;

    invoke-direct {v0, v2}, LF/s;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_1

    .line 34
    :cond_14
    invoke-virtual {v5}, LF/B;->d()Z

    move-result v0

    if-nez v0, :cond_15

    if-eqz v4, :cond_15

    new-instance v0, LF/t;

    invoke-direct {v0, v2}, LF/t;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_1

    :cond_15
    if-eqz v4, :cond_16

    .line 35
    new-instance v0, LF/j;

    invoke-direct {v0, v2}, LF/j;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_1

    .line 36
    :cond_16
    new-instance v0, LF/i;

    invoke-direct {v0, v2}, LF/i;-><init>(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V

    goto/16 :goto_1

    .line 37
    :cond_17
    :goto_2
    iget-object v0, p0, LF/y$j;->j:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    invoke-static {v1, v0}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    move-result-object v0

    return-object v0
.end method
