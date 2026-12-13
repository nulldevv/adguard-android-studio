.class public final Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$d;
.super Lkotlin/jvm/internal/r;
.source "TvDialogAllowlistRemoveItemFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;->z(Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LL3/k;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LL3/k;",
        "Lm6/E;",
        "a",
        "(LL3/k;)V"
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
            "Lb2/k$a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;


# direct methods
.method public constructor <init>(Ly4/b;Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/b<",
            "Lb2/k$a;",
            ">;",
            "Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$d;->e:Ly4/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$d;->i:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;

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
.method public final a(LL3/k;)V
    .locals 3

    .line 1
    const-string v0, "$this$linearRecycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$d$a;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$d;->e:Ly4/b;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$d;->i:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$d$a;-><init>(Ly4/b;Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, LL3/a;->n(Lkotlin/jvm/functions/Function1;)V

    .line 16
    .line 17
    .line 18
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$d$b;->e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$d$b;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, LL3/a;->m(Lkotlin/jvm/functions/Function1;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL3/k;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$d;->a(LL3/k;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
