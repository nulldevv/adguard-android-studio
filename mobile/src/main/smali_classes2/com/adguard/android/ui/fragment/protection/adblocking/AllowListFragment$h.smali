.class public final Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h;
.super Lkotlin/jvm/internal/r;
.source "AllowListFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;->S(Landroid/widget/ImageView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LL4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LL4/e;",
        "Le7/E;",
        "a",
        "(LL4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

.field public final synthetic i:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h;->i:Landroid/widget/ImageView;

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
.method public final a(LL4/e;)V
    .locals 5

    .line 1
    const-string v0, "$this$popup"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    sget v1, Le/f;->o3:I

    .line 16
    .line 17
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$a;

    .line 18
    .line 19
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h;->i:Landroid/widget/ImageView;

    .line 20
    .line 21
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 22
    .line 23
    invoke-direct {v2, v0, v3, v4}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$a;-><init>(Landroidx/fragment/app/FragmentActivity;Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v1, v2}, LL4/e;->c(ILkotlin/jvm/functions/Function1;)V

    .line 27
    .line 28
    .line 29
    sget v1, Le/f;->T2:I

    .line 30
    .line 31
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$b;

    .line 32
    .line 33
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h;->i:Landroid/widget/ImageView;

    .line 34
    .line 35
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 36
    .line 37
    invoke-direct {v2, v0, v3, v4}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$b;-><init>(Landroidx/fragment/app/FragmentActivity;Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v1, v2}, LL4/e;->c(ILkotlin/jvm/functions/Function1;)V

    .line 41
    .line 42
    .line 43
    sget v1, Le/f;->d2:I

    .line 44
    .line 45
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$c;

    .line 46
    .line 47
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h;->i:Landroid/widget/ImageView;

    .line 48
    .line 49
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h;->e:Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;

    .line 50
    .line 51
    invoke-direct {v2, v3, v0, v4}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h$c;-><init>(Landroid/widget/ImageView;Landroidx/fragment/app/FragmentActivity;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v1, v2}, LL4/e;->c(ILkotlin/jvm/functions/Function1;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$h;->a(LL4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
