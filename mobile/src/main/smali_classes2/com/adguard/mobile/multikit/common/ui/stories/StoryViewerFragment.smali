.class public final Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;
.super LZ4/k;
.source "StoryViewerFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0016\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u001bH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u000e2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u001bH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008 \u0010\u0003J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008&\u0010\'\u001a\u0004\u0008(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u0018\u0010:\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u00107R\u0014\u0010>\u001a\u00020;8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008<\u0010=\u00a8\u0006A"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;",
        "LZ4/k;",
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
        "Le7/E;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "onResume",
        "onPause",
        "onDestroyView",
        "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;",
        "pager",
        "com/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b",
        "C",
        "(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;",
        "",
        "index",
        "Landroid/widget/FrameLayout;",
        "I",
        "(ILandroid/widget/FrameLayout;)V",
        "H",
        "(Landroid/widget/FrameLayout;)V",
        "G",
        "Lc5/p;",
        "position",
        "J",
        "(Lc5/p;)V",
        "Lc5/s;",
        "j",
        "Le7/g;",
        "E",
        "()Lc5/s;",
        "vm",
        "k",
        "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;",
        "pagerContainer",
        "Landroid/view/Window;",
        "l",
        "Landroid/view/Window;",
        "hostWindow",
        "m",
        "Ljava/lang/Integer;",
        "hostLayoutFlags",
        "",
        "n",
        "Ljava/lang/Boolean;",
        "hostLightStatusBars",
        "o",
        "hostLightNavigationBars",
        "Lc5/h;",
        "D",
        "()Lc5/h;",
        "player",
        "p",
        "a",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final p:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$a;


# instance fields
.field public final j:Le7/g;

.field public k:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

.field public l:Landroid/view/Window;

.field public m:Ljava/lang/Integer;

.field public n:Ljava/lang/Boolean;

.field public o:Ljava/lang/Boolean;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->p:Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LZ4/k;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lv3/r;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lv3/r;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lv3/n;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lv3/n;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lv3/o;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lv3/o;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, Lc5/s;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lv3/p;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lv3/p;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lv3/q;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lv3/q;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->j:Le7/g;

    .line 47
    .line 48
    return-void
.end method

.method public static final synthetic A(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;ILandroid/widget/FrameLayout;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->I(ILandroid/widget/FrameLayout;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic B(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lc5/p;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->J(Lc5/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final F(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Lkotlin/jvm/internal/D;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->k:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 2
    .line 3
    if-ne v0, p1, :cond_1

    .line 4
    .line 5
    iget-boolean p1, p2, Lkotlin/jvm/internal/D;->e:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p2, Lkotlin/jvm/internal/D;->e:Z

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    const/4 p2, 0x2

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    :goto_0
    return-void
.end method

.method public static final synthetic w(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->k:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic x(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Lkotlin/jvm/internal/D;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->F(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Lkotlin/jvm/internal/D;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic y(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->G()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic z(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Landroid/widget/FrameLayout;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->H(Landroid/widget/FrameLayout;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final C(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final D()Lc5/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->E()Lc5/s;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lc5/s;->b()Lc5/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final E()Lc5/s;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->j:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lc5/s;

    .line 8
    .line 9
    return-object v0
.end method

.method public final G()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->k:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->getCurrentPageContainer()Landroid/widget/FrameLayout;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, v1

    .line 12
    :goto_0
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->H(Landroid/widget/FrameLayout;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->k:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->getAdjacentPageContainer()Landroid/widget/FrameLayout;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    :cond_1
    invoke-virtual {p0, v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->H(Landroid/widget/FrameLayout;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final H(Landroid/widget/FrameLayout;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1}, Landroidx/fragment/app/FragmentManager;->findFragmentById(I)Landroidx/fragment/app/Fragment;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->beginTransaction()Landroidx/fragment/app/FragmentTransaction;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Landroidx/fragment/app/FragmentTransaction;->remove(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/FragmentTransaction;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentTransaction;->commitNowAllowingStateLoss()V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public final I(ILandroid/widget/FrameLayout;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lc5/h;->g()Landroidx/lifecycle/LiveData;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/lifecycle/LiveData;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Le5/e;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Le5/e;->a()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-ltz p1, :cond_0

    .line 28
    .line 29
    if-ge p1, v0, :cond_0

    .line 30
    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Landroidx/fragment/app/FragmentManager;->beginTransaction()Landroidx/fragment/app/FragmentTransaction;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/stories/b;->p:Lcom/adguard/mobile/multikit/common/ui/stories/b$a;

    .line 46
    .line 47
    invoke-virtual {v1, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/b$a;->a(I)Landroid/os/Bundle;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const-class v1, Lcom/adguard/mobile/multikit/common/ui/stories/b;

    .line 52
    .line 53
    invoke-virtual {v0, p2, v1, p1}, Landroidx/fragment/app/FragmentTransaction;->replace(ILjava/lang/Class;Landroid/os/Bundle;)Landroidx/fragment/app/FragmentTransaction;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentTransaction;->commitNowAllowingStateLoss()V

    .line 58
    .line 59
    .line 60
    :cond_0
    return-void
.end method

.method public final J(Lc5/p;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->k:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lc5/p;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->setHasPrev(Z)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->k:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Lc5/p;->a()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->setHasNext(Z)V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Li3/g;->A:I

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

.method public onDestroyView()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lc5/l;->Lifecycle:Lc5/l;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lc5/h;->l(Lc5/l;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->k:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->k:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->y()V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Lc5/h;->e()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v2, Lc5/l;->PagerDrag:Lc5/l;

    .line 32
    .line 33
    invoke-interface {v0, v2}, Lc5/h;->j(Lc5/l;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v2, Lc5/l;->UserLongPress:Lc5/l;

    .line 41
    .line 42
    invoke-interface {v0, v2}, Lc5/h;->j(Lc5/l;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->l:Landroid/view/Window;

    .line 46
    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 50
    .line 51
    const/16 v3, 0x1e

    .line 52
    .line 53
    if-lt v2, v3, :cond_1

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->E()Lc5/s;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v2}, Lc5/s;->a()Le5/d;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v2}, Le5/d;->a()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-static {v0, v2}, Landroidx/core/view/WindowCompat;->setDecorFitsSystemWindows(Landroid/view/Window;Z)V

    .line 68
    .line 69
    .line 70
    :cond_1
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->m:Ljava/lang/Integer;

    .line 71
    .line 72
    if-eqz v2, :cond_2

    .line 73
    .line 74
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-virtual {v4}, Landroid/view/View;->getSystemUiVisibility()I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    and-int/lit16 v4, v4, -0x701

    .line 91
    .line 92
    or-int/2addr v2, v4

    .line 93
    invoke-virtual {v3, v2}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 94
    .line 95
    .line 96
    :cond_2
    new-instance v2, Landroidx/core/view/WindowInsetsControllerCompat;

    .line 97
    .line 98
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-direct {v2, v0, v3}, Landroidx/core/view/WindowInsetsControllerCompat;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->n:Ljava/lang/Boolean;

    .line 106
    .line 107
    if-eqz v0, :cond_3

    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    invoke-virtual {v2, v0}, Landroidx/core/view/WindowInsetsControllerCompat;->setAppearanceLightStatusBars(Z)V

    .line 114
    .line 115
    .line 116
    :cond_3
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->o:Ljava/lang/Boolean;

    .line 117
    .line 118
    if-eqz v0, :cond_4

    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    invoke-virtual {v2, v0}, Landroidx/core/view/WindowInsetsControllerCompat;->setAppearanceLightNavigationBars(Z)V

    .line 125
    .line 126
    .line 127
    :cond_4
    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->l:Landroid/view/Window;

    .line 128
    .line 129
    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->m:Ljava/lang/Integer;

    .line 130
    .line 131
    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->n:Ljava/lang/Boolean;

    .line 132
    .line 133
    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->o:Ljava/lang/Boolean;

    .line 134
    .line 135
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 136
    .line 137
    .line 138
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lc5/l;->Lifecycle:Lc5/l;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lc5/h;->l(Lc5/l;)V

    .line 8
    .line 9
    .line 10
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, Lc5/l;->Lifecycle:Lc5/l;

    .line 9
    .line 10
    invoke-interface {v0, v1}, Lc5/h;->j(Lc5/l;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 5

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/Fragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    sget-object v0, Lc5/l;->Lifecycle:Lc5/l;

    .line 14
    .line 15
    invoke-interface {p2, v0}, Lc5/h;->l(Lc5/l;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-interface {p2}, Lc5/h;->e()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    sget-object v0, Lc5/l;->PagerDrag:Lc5/l;

    .line 30
    .line 31
    invoke-interface {p2, v0}, Lc5/h;->j(Lc5/l;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    sget-object v0, Lc5/l;->UserLongPress:Lc5/l;

    .line 39
    .line 40
    invoke-interface {p2, v0}, Lc5/h;->j(Lc5/l;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    if-eqz p2, :cond_1

    .line 48
    .line 49
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    if-eqz p2, :cond_1

    .line 54
    .line 55
    iput-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->l:Landroid/view/Window;

    .line 56
    .line 57
    new-instance v0, Landroidx/core/view/WindowInsetsControllerCompat;

    .line 58
    .line 59
    invoke-virtual {p2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-direct {v0, p2, v1}, Landroidx/core/view/WindowInsetsControllerCompat;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0}, Landroidx/core/view/WindowInsetsControllerCompat;->isAppearanceLightStatusBars()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->n:Ljava/lang/Boolean;

    .line 75
    .line 76
    invoke-virtual {v0}, Landroidx/core/view/WindowInsetsControllerCompat;->isAppearanceLightNavigationBars()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->o:Ljava/lang/Boolean;

    .line 85
    .line 86
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 87
    .line 88
    const/16 v2, 0x1e

    .line 89
    .line 90
    if-ge v1, v2, :cond_0

    .line 91
    .line 92
    invoke-virtual {p2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v1}, Landroid/view/View;->getSystemUiVisibility()I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    and-int/lit16 v1, v1, 0x700

    .line 101
    .line 102
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->m:Ljava/lang/Integer;

    .line 107
    .line 108
    :cond_0
    const/4 v1, 0x0

    .line 109
    invoke-static {p2, v1}, Landroidx/core/view/WindowCompat;->setDecorFitsSystemWindows(Landroid/view/Window;Z)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v1}, Landroidx/core/view/WindowInsetsControllerCompat;->setAppearanceLightStatusBars(Z)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v1}, Landroidx/core/view/WindowInsetsControllerCompat;->setAppearanceLightNavigationBars(Z)V

    .line 116
    .line 117
    .line 118
    :cond_1
    sget p2, Li3/f;->X:I

    .line 119
    .line 120
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 125
    .line 126
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->k:Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;

    .line 127
    .line 128
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->C(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;->setListener(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;)V

    .line 136
    .line 137
    .line 138
    new-instance p2, Lkotlin/jvm/internal/D;

    .line 139
    .line 140
    invoke-direct {p2}, Lkotlin/jvm/internal/D;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-interface {v0}, Lc5/h;->d()Lg5/l;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    const-string v2, "getViewLifecycleOwner(...)"

    .line 156
    .line 157
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    new-instance v3, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$c;

    .line 161
    .line 162
    invoke-direct {v3, p0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$c;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Lkotlin/jvm/internal/D;)V

    .line 163
    .line 164
    .line 165
    new-instance v4, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$g;

    .line 166
    .line 167
    invoke-direct {v4, v3}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$g;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, v1, v4}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-interface {v0}, Lc5/h;->b()Lg5/l;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    new-instance v2, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$d;

    .line 189
    .line 190
    invoke-direct {v2, p0, p1}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$d;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V

    .line 191
    .line 192
    .line 193
    new-instance v3, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$g;

    .line 194
    .line 195
    invoke-direct {v3, v2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$g;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v0, v1, v3}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-interface {v0}, Lc5/h;->g()Landroidx/lifecycle/LiveData;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    new-instance v2, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;

    .line 214
    .line 215
    invoke-direct {v2, p0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$e;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Lkotlin/jvm/internal/D;)V

    .line 216
    .line 217
    .line 218
    new-instance v3, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$g;

    .line 219
    .line 220
    invoke-direct {v3, v2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$g;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0, v1, v3}, Landroidx/lifecycle/LiveData;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    invoke-interface {v0}, Lc5/h;->a()Landroidx/lifecycle/LiveData;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    new-instance v2, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$f;

    .line 239
    .line 240
    invoke-direct {v2, p0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$f;-><init>(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Lkotlin/jvm/internal/D;)V

    .line 241
    .line 242
    .line 243
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$g;

    .line 244
    .line 245
    invoke-direct {p1, v2}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$g;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v0, v1, p1}, Landroidx/lifecycle/LiveData;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;->D()Lc5/h;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 256
    .line 257
    .line 258
    move-result-object p2

    .line 259
    invoke-interface {p1, p2}, Lc5/h;->h(Landroid/os/Bundle;)V

    .line 260
    .line 261
    .line 262
    return-void
.end method
