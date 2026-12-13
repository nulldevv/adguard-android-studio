.class public final Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment;
.super LW3/e;
.source "TvBrowsingSecurityFragment.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment;",
        "LW3/e;",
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
        "LX1/a;",
        "j",
        "Lm6/g;",
        "n",
        "()LX1/a;",
        "vm",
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


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LW3/e;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment$b;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment$b;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment$c;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment$c;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Lm6/k;->NONE:Lm6/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment$d;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment$d;-><init>(LB6/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Lm6/h;->b(Lm6/k;LB6/a;)Lm6/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LX1/a;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment$e;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment$e;-><init>(Lm6/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment$f;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment$f;-><init>(LB6/a;Lm6/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;LB6/a;LB6/a;LB6/a;)Lm6/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment;->j:Lm6/g;

    .line 47
    .line 48
    return-void
.end method

.method public static final synthetic m(Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment;)LX1/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment;->n()LX1/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final n()LX1/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment;->j:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LX1/a;

    .line 8
    .line 9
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
    sget p3, Le/f;->M:I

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
    .locals 1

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
    sget p2, Le/e;->M:I

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment;->n()LX1/a;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p2}, LX1/a;->a()Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment$a;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment$a;-><init>(Lcom/adguard/android/ui/fragment/tv/protection/TvBrowsingSecurityFragment;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;->k(ZLkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
