.class public final Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$f$a;
.super Lkotlin/jvm/internal/r;
.source "TvAppsManagementFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$f;->a(LL3/k;)V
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
        "LL3/p<",
        "*>;>;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "LL3/p;",
        "Lm6/E;",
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
.field public final synthetic e:Ly4/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly4/b<",
            "Lb2/e$d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;


# direct methods
.method public constructor <init>(Ly4/b;Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/b<",
            "Lb2/e$d;",
            ">;",
            "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$f$a;->e:Ly4/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$f$a;->i:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$f$a;->invoke(Ljava/util/List;)V

    sget-object p1, Lm6/E;->a:Lm6/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;)V"
        }
    .end annotation

    const-string v0, "$this$entities"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$f$a;->e:Ly4/b;

    invoke-virtual {v0}, Ly4/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb2/e$d;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    new-instance v1, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$c;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$f$a;->i:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;

    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$c;-><init>(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    invoke-virtual {v0}, Lb2/e$d;->a()Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$f$a;->i:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;

    .line 5
    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v1, v4}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 6
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    .line 7
    check-cast v5, Lb2/e$b;

    .line 8
    new-instance v6, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;

    new-instance v7, Ly4/a;

    invoke-virtual {v5}, Lb2/e$b;->b()Z

    move-result v8

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    invoke-direct {v7, v8}, Ly4/a;-><init>(Ljava/lang/Object;)V

    invoke-direct {v6, v2, v5, v7}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;-><init>(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Lb2/e$b;Ly4/a;)V

    .line 9
    invoke-interface {v3, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 10
    :cond_1
    invoke-interface {p1, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 11
    invoke-virtual {v0}, Lb2/e$d;->b()Ljava/util/List;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$f$a;->i:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;

    .line 12
    new-instance v2, Ljava/util/ArrayList;

    invoke-static {v0, v4}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 14
    check-cast v3, Lb2/e$c;

    .line 15
    new-instance v4, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$a;

    new-instance v5, Ly4/a;

    invoke-virtual {v3}, Lb2/e$c;->b()Z

    move-result v6

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-direct {v5, v6}, Ly4/a;-><init>(Ljava/lang/Object;)V

    invoke-direct {v4, v1, v3, v5}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$a;-><init>(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Lb2/e$c;Ly4/a;)V

    .line 16
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 17
    :cond_2
    invoke-interface {p1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-void
.end method
