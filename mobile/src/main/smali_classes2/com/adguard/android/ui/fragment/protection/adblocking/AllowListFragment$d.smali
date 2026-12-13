.class public final Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;
.super Lkotlin/jvm/internal/r;
.source "AllowListFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->N(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Ly4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d$a;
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
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Ly4/b;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Lkotlin/jvm/functions/Function1;Ly4/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;",
            "Ly4/b;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->j:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->k:Ly4/b;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, ""

    .line 3
    :cond_0
    new-instance v1, Ljava/lang/ref/WeakReference;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    invoke-direct {v1, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 4
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    invoke-static {v2}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->H(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)LI2/g;

    move-result-object v2

    invoke-virtual {v2, v0}, LI2/g;->h(Ljava/lang/String;)Lm3/s;

    move-result-object v2

    .line 5
    invoke-virtual {v2}, Lm3/s;->c()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LI2/g$a;

    sget-object v3, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d$a;->a:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v3, v2

    const/4 v3, 0x1

    if-eq v2, v3, :cond_4

    const/4 v0, 0x2

    if-eq v2, v0, :cond_3

    const/4 v0, 0x3

    if-eq v2, v0, :cond_2

    const/4 v0, 0x4

    if-eq v2, v0, :cond_1

    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    sget v2, Le/l;->m1:I

    invoke-virtual {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->W(Ljava/lang/ref/WeakReference;II)V

    goto :goto_0

    .line 7
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    sget v2, Le/l;->n1:I

    invoke-virtual {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->W(Ljava/lang/ref/WeakReference;II)V

    goto :goto_0

    .line 8
    :cond_2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    sget v2, Le/l;->o1:I

    invoke-virtual {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->W(Ljava/lang/ref/WeakReference;II)V

    goto :goto_0

    .line 9
    :cond_3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    sget v2, Le/l;->m1:I

    invoke-virtual {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->W(Ljava/lang/ref/WeakReference;II)V

    goto :goto_0

    .line 10
    :cond_4
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->j:Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->i:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->F(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)LN4/Q;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, LN4/Q;->a()V

    .line 12
    :cond_5
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$d;->k:Ly4/b;

    invoke-interface {v0}, Ly4/d;->dismiss()V

    :goto_0
    return-void
.end method
