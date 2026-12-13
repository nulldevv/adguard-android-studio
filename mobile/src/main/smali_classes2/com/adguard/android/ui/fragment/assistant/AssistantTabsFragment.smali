.class public final Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;
.super LZ4/m;
.source "AssistantTabsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$a;,
        Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;,
        Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$b;,
        Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001:\u0003\u001f !B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u00a8\u0006\""
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;",
        "LZ4/m;",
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
        "Lcom/google/android/material/tabs/TabLayoutMediator$TabConfigurationStrategy;",
        "B",
        "()Lcom/google/android/material/tabs/TabLayoutMediator$TabConfigurationStrategy;",
        "",
        "position",
        "Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;",
        "D",
        "(I)Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;",
        "Lcom/google/android/material/tabs/TabLayout;",
        "tabLayout",
        "",
        "screenPercentage",
        "A",
        "(Lcom/google/android/material/tabs/TabLayout;D)I",
        "a",
        "Mode",
        "b",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ4/m;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final C(Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;Lcom/google/android/material/tabs/TabLayout$Tab;I)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "tab"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;->D(I)Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p2, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$c;->a:[I

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    aget p0, p2, p0

    .line 22
    .line 23
    const/4 p2, 0x1

    .line 24
    if-eq p0, p2, :cond_1

    .line 25
    .line 26
    const/4 p2, 0x2

    .line 27
    if-ne p0, p2, :cond_0

    .line 28
    .line 29
    sget p0, Le/l;->g3:I

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p0, Le7/l;

    .line 33
    .line 34
    invoke-direct {p0}, Le7/l;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_1
    sget p0, Le/l;->f3:I

    .line 39
    .line 40
    :goto_0
    invoke-virtual {p1, p0}, Lcom/google/android/material/tabs/TabLayout$Tab;->setText(I)Lcom/google/android/material/tabs/TabLayout$Tab;

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public static synthetic x(Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;Lcom/google/android/material/tabs/TabLayout$Tab;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;->C(Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;Lcom/google/android/material/tabs/TabLayout$Tab;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic y(Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;Lcom/google/android/material/tabs/TabLayout;D)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;->A(Lcom/google/android/material/tabs/TabLayout;D)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic z(Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;I)Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;->D(I)Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final A(Lcom/google/android/material/tabs/TabLayout;D)I
    .locals 2

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocalVisibleRect(Landroid/graphics/Rect;)Z

    .line 7
    .line 8
    .line 9
    iget p1, v0, Landroid/graphics/Rect;->bottom:I

    .line 10
    .line 11
    new-instance v0, Landroid/util/DisplayMetrics;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/util/DisplayMetrics;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->requireActivity()Landroidx/fragment/app/FragmentActivity;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1, v0}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 29
    .line 30
    .line 31
    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 32
    .line 33
    int-to-double v0, v0

    .line 34
    mul-double/2addr v0, p2

    .line 35
    double-to-int p2, v0

    .line 36
    sub-int/2addr p2, p1

    .line 37
    return p2
.end method

.method public final B()Lcom/google/android/material/tabs/TabLayoutMediator$TabConfigurationStrategy;
    .locals 1

    .line 1
    new-instance v0, LQ1/j;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LQ1/j;-><init>(Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final D(I)Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "The position "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, " is unknown, let\'s use the default assistant mode tab"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;->Companion:Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode$Companion;

    .line 24
    .line 25
    invoke-virtual {v1, p1, v0}, Lx5/e$a;->ofOrNull(ILjava/lang/String;)Lx5/e;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;

    .line 30
    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    sget-object p1, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$a;->a:Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$a;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$a;->a()Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    :cond_0
    return-object p1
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
    sget p3, Le/g;->n0:I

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
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, LZ4/m;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    sget p2, Le/f;->p9:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lcom/google/android/material/tabs/TabLayout;

    .line 16
    .line 17
    sget v0, Le/f;->T9:I

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroidx/viewpager2/widget/ViewPager2;

    .line 24
    .line 25
    new-instance v1, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$d;

    .line 26
    .line 27
    invoke-direct {v1, p0, p2}, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;Lcom/google/android/material/tabs/TabLayout;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1, v1}, LW4/f;->b(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    const-string v1, "navigate strategy"

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const/4 p1, 0x0

    .line 47
    :goto_0
    new-instance v1, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$b;

    .line 48
    .line 49
    new-instance v2, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$e;

    .line 50
    .line 51
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$e;-><init>(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-direct {v1, p1, p0, v2}, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$b;-><init>(Ljava/io/Serializable;Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function1;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v1}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 58
    .line 59
    .line 60
    sget-object p1, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;->App:Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;->getPosition()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    const/4 v1, 0x0

    .line 67
    invoke-virtual {v0, p1, v1}, Landroidx/viewpager2/widget/ViewPager2;->setCurrentItem(IZ)V

    .line 68
    .line 69
    .line 70
    new-instance p1, Lcom/google/android/material/tabs/TabLayoutMediator;

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;->B()Lcom/google/android/material/tabs/TabLayoutMediator$TabConfigurationStrategy;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-direct {p1, p2, v0, v1}, Lcom/google/android/material/tabs/TabLayoutMediator;-><init>(Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager2/widget/ViewPager2;Lcom/google/android/material/tabs/TabLayoutMediator$TabConfigurationStrategy;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayoutMediator;->attach()V

    .line 80
    .line 81
    .line 82
    return-void
.end method
