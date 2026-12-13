.class public final Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;
.super LG1/J;
.source "TvAppsManagementFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$a;,
        Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;,
        Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0018\u00002\u00020\u0001:\u0003,-.B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J%\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00132\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0015H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001fR\'\u0010\'\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008$\u0010\u001d\u001a\u0004\u0008%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010+\u00a8\u0006/"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;",
        "LG1/J;",
        "<init>",
        "()V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Landroid/view/View;",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "view",
        "Lm6/E;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "m",
        "()Landroid/view/View;",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "Ly4/b;",
        "Lb2/e$d;",
        "configurationHolder",
        "LL3/o;",
        "v",
        "(Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o;",
        "Lb2/e;",
        "j",
        "Lm6/g;",
        "u",
        "()Lb2/e;",
        "vm",
        "Lt4/n;",
        "",
        "LA4/b;",
        "k",
        "t",
        "()Lt4/n;",
        "iconCache",
        "l",
        "LL3/o;",
        "recyclerAssistant",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "a",
        "b",
        "c",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final j:Lm6/g;

.field public final k:Lm6/g;

.field public l:LL3/o;

.field public m:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LG1/J;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$h;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$h;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$i;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$i;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Lm6/k;->NONE:Lm6/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$j;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$j;-><init>(LB6/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Lm6/h;->b(Lm6/k;LB6/a;)Lm6/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, Lb2/e;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$k;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$k;-><init>(Lm6/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$l;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$l;-><init>(LB6/a;Lm6/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;LB6/a;LB6/a;LB6/a;)Lm6/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->j:Lm6/g;

    .line 47
    .line 48
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 49
    .line 50
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$g;

    .line 51
    .line 52
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$g;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->k:Lm6/g;

    .line 60
    .line 61
    return-void
.end method

.method public static final synthetic n(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)Lt4/n;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->t()Lt4/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)LL3/o;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->l:LL3/o;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic p(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->m:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic q(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)Lb2/e;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->u()Lb2/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic r(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;LL3/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->l:LL3/o;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic s(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->v(Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public m()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->m:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object v0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Le/f;->K:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/Fragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    sget p2, Le/e;->m1:I

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 17
    .line 18
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->m:Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    .line 20
    sget v0, Le/e;->e1:I

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->u()Lb2/e;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lb2/e;->f()Lc4/h;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v2, "getViewLifecycleOwner(...)"

    .line 41
    .line 42
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    new-instance v2, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d;

    .line 46
    .line 47
    invoke-direct {v2, p0, p1, p2}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$d;-><init>(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 48
    .line 49
    .line 50
    new-instance p1, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$e;

    .line 51
    .line 52
    invoke-direct {p1, v2}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$e;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1, p1}, Lc4/h;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 56
    .line 57
    .line 58
    if-eqz p2, :cond_0

    .line 59
    .line 60
    new-instance p1, LU1/b;

    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    const/4 v1, 0x0

    .line 64
    const/4 v2, 0x0

    .line 65
    invoke-direct {p1, v2, v0, v1}, LU1/b;-><init>(IILkotlin/jvm/internal/h;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;)V

    .line 69
    .line 70
    .line 71
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->u()Lb2/e;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Lb2/e;->i()V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final t()Lt4/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lt4/n<",
            "Ljava/lang/String;",
            "LA4/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->k:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lt4/n;

    .line 8
    .line 9
    return-object v0
.end method

.method public final u()Lb2/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;->j:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lb2/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public final v(Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "Ly4/b<",
            "Lb2/e$d;",
            ">;)",
            "LL3/o;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$f;

    .line 2
    .line 3
    invoke-direct {v0, p2, p0}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$f;-><init>(Ly4/b;Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)V

    .line 4
    .line 5
    .line 6
    const/4 p2, 0x2

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {p1, v1, v0, p2, v1}, LL3/l;->b(Landroidx/recyclerview/widget/RecyclerView;LL3/q;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LL3/o;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
