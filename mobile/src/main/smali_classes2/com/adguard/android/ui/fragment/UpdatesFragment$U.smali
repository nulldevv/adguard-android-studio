.class public final Lcom/adguard/android/ui/fragment/UpdatesFragment$U;
.super Lkotlin/jvm/internal/r;
.source "UpdatesFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/UpdatesFragment;->E0(Landroid/view/View;LC5/b;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/UpdatesFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$U;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$U;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$U;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->U(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LI2/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$U;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    invoke-static {v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->U(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LI2/d0;

    move-result-object v1

    invoke-virtual {v1}, LI2/d0;->A()Ljava/util/Set;

    move-result-object v1

    const-string v2, "snack about updating filters"

    invoke-static {v1, v2}, Lf7/V;->m(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    invoke-virtual {v0, v1}, LI2/d0;->S(Ljava/util/Set;)V

    return-void
.end method
