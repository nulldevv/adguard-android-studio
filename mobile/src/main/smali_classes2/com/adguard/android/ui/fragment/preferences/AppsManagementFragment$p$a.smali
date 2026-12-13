.class public final Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$p$a;
.super Lkotlin/jvm/internal/r;
.source "AppsManagementFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$p;->a(LN4/J;)V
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
            "LI2/k$e;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/k$e;",
            ">;",
            "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$p$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$p$a;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$p$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;)V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "$this$entities"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$p$a;->e:LC5/b;

    invoke-virtual {v2}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LI2/k$e;

    if-nez v2, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-virtual {v2}, LI2/k$e;->a()Ljava/util/List;

    move-result-object v3

    .line 4
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$p$a;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 5
    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v3, v6}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 6
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 7
    check-cast v7, LI2/k$c;

    .line 8
    invoke-static {v4, v7}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->J(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;LI2/k$c;)Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$b;

    move-result-object v7

    .line 9
    invoke-interface {v5, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 10
    :cond_1
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$p$a$a;

    invoke-direct {v3}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$p$a$a;-><init>()V

    invoke-static {v5, v3}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v3

    .line 11
    invoke-interface {v1, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 12
    invoke-virtual {v2}, LI2/k$e;->b()Ljava/util/List;

    move-result-object v2

    .line 13
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$p$a;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 14
    new-instance v4, Ljava/util/ArrayList;

    invoke-static {v2, v6}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 15
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    .line 16
    check-cast v5, LI2/k$d;

    .line 17
    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;

    .line 18
    invoke-virtual {v5}, LI2/k$d;->b()Lh/d$d;

    move-result-object v7

    invoke-virtual {v7}, Lh/d$d;->a()Ljava/lang/String;

    move-result-object v9

    .line 19
    invoke-virtual {v5}, LI2/k$d;->b()Lh/d$d;

    move-result-object v7

    invoke-virtual {v7}, Lh/d$d;->b()Ljava/lang/String;

    move-result-object v10

    .line 20
    invoke-virtual {v5}, LI2/k$d;->b()Lh/d$d;

    move-result-object v7

    invoke-virtual {v7}, Lh/d$d;->c()I

    move-result v11

    .line 21
    new-instance v12, LC5/a;

    invoke-virtual {v5}, LI2/k$d;->c()Z

    move-result v7

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    invoke-direct {v12, v7}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 22
    invoke-virtual {v5}, LI2/k$d;->f()LX4/a;

    move-result-object v13

    .line 23
    invoke-virtual {v5}, LI2/k$d;->h()Z

    move-result v14

    .line 24
    invoke-virtual {v5}, LI2/k$d;->a()Z

    move-result v15

    .line 25
    invoke-virtual {v5}, LI2/k$d;->e()Z

    move-result v16

    .line 26
    invoke-virtual {v5}, LI2/k$d;->g()Z

    move-result v17

    .line 27
    invoke-virtual {v5}, LI2/k$d;->d()Z

    move-result v18

    .line 28
    invoke-virtual {v5}, LI2/k$d;->h()Z

    move-result v5

    if-nez v5, :cond_2

    sget v5, Le/l;->jj:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    :goto_2
    move-object/from16 v19, v5

    goto :goto_3

    :cond_2
    const/4 v5, 0x0

    goto :goto_2

    :goto_3
    move-object v7, v6

    move-object v8, v3

    .line 29
    invoke-direct/range {v7 .. v19}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/lang/String;Ljava/lang/String;ILC5/a;LX4/a;ZZZZZLjava/lang/Integer;)V

    .line 30
    invoke-interface {v4, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 31
    :cond_3
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$p$a$b;

    invoke-direct {v2}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$p$a$b;-><init>()V

    invoke-static {v4, v2}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v2

    .line 32
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-void
.end method
