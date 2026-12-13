.class public final Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;
.super Lkotlin/jvm/internal/r;
.source "TvDialogDnsServersListFragment.kt"

# interfaces
.implements LB6/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;LL2/a;Ly4/a;Z)V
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
.field public final synthetic e:LL2/a;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

.field public final synthetic j:Ly4/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly4/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(LL2/a;Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Ly4/a;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL2/a;",
            "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;",
            "Ly4/a<",
            "Ljava/lang/Boolean;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->e:LL2/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->j:Ly4/a;

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->k:Z

    .line 8
    .line 9
    const/4 p1, 0x3

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;LL3/v$a;Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->c(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;LL3/v$a;Landroid/view/View;ILandroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;LL3/v$a;Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const-string/jumbo p2, "this$0"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string p2, "$this_null"

    .line 8
    .line 9
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/16 p2, 0x14

    .line 13
    .line 14
    if-ne p3, p2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p4}, Landroid/view/KeyEvent;->getAction()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-nez p2, :cond_0

    .line 21
    .line 22
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    invoke-virtual {p1}, LL3/v$a;->a()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    add-int/lit8 p1, p1, 0x1

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->scrollToPosition(I)V

    .line 41
    .line 42
    .line 43
    :cond_0
    const/4 p0, 0x0

    .line 44
    return p0
.end method


# virtual methods
.method public final b(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;LL3/n$b;)V
    .locals 4

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "view"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "<anonymous parameter 1>"

    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->e:LL2/a;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)LB4/f;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p3, v0}, LL2/a;->e(LB4/f;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-virtual {p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;->setMiddleTitle(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->e:LL2/a;

    .line 33
    .line 34
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)LB4/f;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p3, v0}, LL2/a;->d(LB4/f;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p3

    .line 44
    invoke-virtual {p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;->setMiddleSummary(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->j:Ly4/a;

    .line 48
    .line 49
    invoke-virtual {p3}, Ly4/a;->a()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    check-cast p3, Ljava/lang/Boolean;

    .line 54
    .line 55
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 56
    .line 57
    .line 58
    move-result p3

    .line 59
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a$a;

    .line 60
    .line 61
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 62
    .line 63
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->e:LL2/a;

    .line 64
    .line 65
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->j:Ly4/a;

    .line 66
    .line 67
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a$a;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;LL2/a;Ly4/a;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2, p3, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;->m(ZLkotlin/jvm/functions/Function1;)V

    .line 71
    .line 72
    .line 73
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->e:LL2/a;

    .line 74
    .line 75
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 76
    .line 77
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)LB4/f;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {p3, v0}, LL2/a;->e(LB4/f;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    invoke-virtual {p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;->setCompoundButtonTalkback(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget-boolean p3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->k:Z

    .line 89
    .line 90
    if-eqz p3, :cond_0

    .line 91
    .line 92
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->i:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 93
    .line 94
    new-instance v0, LG1/u;

    .line 95
    .line 96
    invoke-direct {v0, p3, p1}, LG1/u;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;LL3/v$a;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_0
    const/4 p1, 0x0

    .line 104
    invoke-virtual {p2, p1}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 105
    .line 106
    .line 107
    :goto_0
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
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c$a;->b(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;LL3/n$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 11
    .line 12
    return-object p1
.end method
