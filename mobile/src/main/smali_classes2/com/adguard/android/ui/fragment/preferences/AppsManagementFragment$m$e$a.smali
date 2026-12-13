.class public final Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a;
.super Lkotlin/jvm/internal/r;
.source "AppsManagementFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e;->a(Ly4/p;LD4/j;Ljava/util/List;I)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

.field public final synthetic i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lh/d$d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:LD4/j;

.field public final synthetic k:Ly4/p;

.field public final synthetic l:I


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/util/List;LD4/j;Ly4/p;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;",
            "Ljava/util/List<",
            "Lh/d$d;",
            ">;",
            "LD4/j;",
            "Ly4/p;",
            "I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a;->e:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a;->i:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a;->j:LD4/j;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a;->k:Ly4/p;

    .line 8
    .line 9
    iput p5, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a;->l:I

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a;->e:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->S(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)LI2/k;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a;->i:Ljava/util/List;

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
    check-cast v3, Lh/d$d;

    .line 6
    invoke-virtual {v3}, Lh/d$d;->c()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 7
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, v2, v1}, LI2/k;->r(Ljava/util/List;Z)V

    .line 9
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a;->j:LD4/j;

    invoke-interface {v0}, LD4/j;->stop()V

    .line 10
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a;->k:Ly4/p;

    invoke-interface {v0}, Ly4/d;->dismiss()V

    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a;->e:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    invoke-static {}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->M()LC3/n;

    move-result-object v1

    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a$a;

    iget v3, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a;->l:I

    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$e$a$a;-><init>(I)V

    invoke-static {v0, v1, v2}, Lv3/s;->a(Landroidx/fragment/app/Fragment;LC3/n;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
