.class public final Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$i$b;
.super Lkotlin/jvm/internal/r;
.source "RegionalListsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$i;->a(LN4/J;)V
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
.field public final synthetic e:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LI2/X$a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/X$a;",
            ">;",
            "Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$i$b;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$i$b;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$i$b;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 12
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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$i$b;->e:LC5/b;

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/X$a;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$i$b;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;

    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->F(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)LA2/b;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, LA2/b;->c()Z

    .line 4
    :cond_1
    invoke-virtual {v0}, LI2/X$a;->d()Ljava/util/List;

    move-result-object v1

    .line 5
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$i$b;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;

    .line 6
    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v1, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 8
    check-cast v4, LI2/X$b;

    .line 9
    new-instance v11, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$b;

    .line 10
    invoke-virtual {v4}, LI2/X$b;->c()Ljava/lang/String;

    move-result-object v6

    .line 11
    invoke-virtual {v0}, LI2/X$a;->b()LX4/a;

    move-result-object v7

    .line 12
    invoke-virtual {v4}, LI2/X$b;->b()Ljava/util/List;

    move-result-object v8

    .line 13
    invoke-virtual {v4}, LI2/X$b;->a()LC5/a;

    move-result-object v9

    .line 14
    new-instance v10, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$i$b$a;

    invoke-direct {v10, v2, v4}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$i$b$a;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;LI2/X$b;)V

    move-object v5, v11

    .line 15
    invoke-direct/range {v5 .. v10}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$b;-><init>(Ljava/lang/String;LX4/a;Ljava/util/List;LC5/a;Lkotlin/jvm/functions/Function1;)V

    .line 16
    invoke-interface {v3, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 17
    :cond_2
    invoke-interface {p1, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-void
.end method
