.class public final Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h$a;
.super Lkotlin/jvm/internal/r;
.source "TvDialogDnsServersListFragment.kt"

# interfaces
.implements LB6/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Ly4/a;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/o<",
        "LL3/v$a;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;",
        "LL3/n$b;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "LL3/v$a;",
        "LL3/v;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;",
        "view",
        "LL3/n$b;",
        "LL3/n;",
        "<anonymous parameter 1>",
        "Lm6/E;",
        "b",
        "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;LL3/n$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ly4/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly4/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Z

.field public final synthetic j:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;


# direct methods
.method public constructor <init>(Ly4/a;ZLcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/a<",
            "Ljava/lang/Boolean;",
            ">;Z",
            "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h$a;->e:Ly4/a;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h$a;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h$a;->j:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Landroid/view/View;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h$a;->c(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Landroid/view/View;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Landroid/view/View;Z)V
    .locals 0

    .line 1
    const-string/jumbo p1, "this$0"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method


# virtual methods
.method public final b(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;LL3/n$b;)V
    .locals 2

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo p1, "view"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string p1, "<anonymous parameter 1>"

    .line 13
    .line 14
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget p1, Le/j;->l3:I

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;->setMiddleTitle(I)V

    .line 20
    .line 21
    .line 22
    sget p1, Le/j;->k3:I

    .line 23
    .line 24
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;->setMiddleSummary(I)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h$a;->e:Ly4/a;

    .line 28
    .line 29
    invoke-virtual {p1}, Ly4/a;->a()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    new-instance p3, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h$a$a;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h$a;->j:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 42
    .line 43
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h$a;->e:Ly4/a;

    .line 44
    .line 45
    invoke-direct {p3, v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h$a$a;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Ly4/a;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2, p1, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;->m(ZLkotlin/jvm/functions/Function1;)V

    .line 49
    .line 50
    .line 51
    sget p1, Le/j;->l3:I

    .line 52
    .line 53
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;->setCompoundButtonTalkback(I)V

    .line 54
    .line 55
    .line 56
    iget-boolean p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h$a;->i:Z

    .line 57
    .line 58
    if-eqz p1, :cond_0

    .line 59
    .line 60
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h$a;->j:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 61
    .line 62
    new-instance p3, LG1/w;

    .line 63
    .line 64
    invoke-direct {p3, p1}, LG1/w;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 68
    .line 69
    .line 70
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL3/v$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;

    .line 4
    .line 5
    check-cast p3, LL3/n$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h$a;->b(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;LL3/n$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 11
    .line 12
    return-object p1
.end method
