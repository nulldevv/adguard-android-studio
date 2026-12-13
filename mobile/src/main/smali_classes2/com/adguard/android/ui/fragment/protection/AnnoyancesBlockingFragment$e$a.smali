.class public final Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$e$a;
.super Lkotlin/jvm/internal/r;
.source "AnnoyancesBlockingFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$e;->a(LI2/h$b;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

.field public final synthetic i:LI2/h$b;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;LI2/h$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$e$a;->e:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$e$a;->i:LI2/h$b;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$e$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$e$a;->e:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;->E(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;)LI2/h;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$e$a;->i:LI2/h$b;

    invoke-virtual {v1}, LI2/h$b;->a()Ljava/util/List;

    move-result-object v1

    .line 3
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 5
    check-cast v3, Lp1/d;

    .line 6
    invoke-virtual {v3}, Lp1/d;->b()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 7
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0, v2}, LI2/h;->j(Ljava/util/List;)V

    .line 9
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$e$a;->e:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;->E(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;)LI2/h;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$e$a;->i:LI2/h$b;

    invoke-virtual {v1}, LI2/h$b;->a()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, LI2/h;->n(Ljava/util/List;)V

    .line 10
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$e$a;->i:LI2/h$b;

    .line 11
    instance-of v1, v0, LI2/h$b$a;

    if-eqz v1, :cond_1

    .line 12
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment$e$a;->e:Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;->E(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;)LI2/h;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LI2/h;->k(Z)V

    goto :goto_1

    .line 13
    :cond_1
    instance-of v0, v0, LI2/h$b$b;

    :goto_1
    return-void
.end method
