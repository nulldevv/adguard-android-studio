.class public final Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;
.super LP1/j;
.source "FilteringSettingsFragment.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0003R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008 \u0010!\u00a8\u0006#"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;",
        "LP1/j;",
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
        "Lz/e;",
        "F",
        "()Lz/e;",
        "onDestroyView",
        "Lo2/u;",
        "m",
        "Lo2/u;",
        "catalogHost",
        "LI2/y;",
        "n",
        "Le7/g;",
        "G",
        "()LI2/y;",
        "vm",
        "LN4/Q;",
        "o",
        "LN4/Q;",
        "recyclerAssistant",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final m:Lo2/u;

.field public final n:Le7/g;

.field public o:LN4/Q;


# direct methods
.method public constructor <init>()V
    .locals 8

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v7, Lo2/u;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;->F()Lz/e;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$a;

    .line 11
    .line 12
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$a;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    const/4 v5, 0x2

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v0, v7

    .line 19
    move-object v1, p0

    .line 20
    invoke-direct/range {v0 .. v6}, Lo2/u;-><init>(LZ4/k;Lp2/c;LJ3/k;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/h;)V

    .line 21
    .line 22
    .line 23
    iput-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;->m:Lo2/u;

    .line 24
    .line 25
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$d;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$d;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$e;

    .line 32
    .line 33
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$e;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 34
    .line 35
    .line 36
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 37
    .line 38
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$f;

    .line 39
    .line 40
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$f;-><init>(Lt7/a;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const-class v3, LI2/y;

    .line 48
    .line 49
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$g;

    .line 54
    .line 55
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$g;-><init>(Le7/g;)V

    .line 56
    .line 57
    .line 58
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$h;

    .line 59
    .line 60
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$h;-><init>(Lt7/a;Le7/g;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;->n:Le7/g;

    .line 68
    .line 69
    return-void
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;)Lo2/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;->m:Lo2/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public F()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->FilteringScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final G()LI2/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/y;

    .line 8
    .line 9
    return-object v0
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;->F()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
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
    sget p3, Le/g;->x1:I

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
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;->o:LN4/Q;

    .line 6
    .line 7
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
    invoke-super {p0, p1, p2}, LP1/j;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    sget p2, Le/f;->m2:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-virtual {p2, v0}, Lcom/google/android/material/appbar/AppBarLayout;->setExpanded(Z)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 22
    .line 23
    sget v2, Le/f;->l2:I

    .line 24
    .line 25
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-static {v1, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-static {v2}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    sget v3, Le/f;->V5:I

    .line 42
    .line 43
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    sget v4, Le/f;->z9:I

    .line 48
    .line 49
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    filled-new-array {v3, v4}, [Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-static {v3}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-static {v1, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {v1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {p2, v2, v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 70
    .line 71
    .line 72
    sget v1, Le/f;->u7:I

    .line 73
    .line 74
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 79
    .line 80
    sget v2, Le/f;->U7:I

    .line 81
    .line 82
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;->G()LI2/y;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v2}, LI2/p;->c()Lg5/l;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    const-string v4, "getViewLifecycleOwner(...)"

    .line 101
    .line 102
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$b;

    .line 106
    .line 107
    invoke-direct {v4, p0, p1, v1, p2}, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 108
    .line 109
    .line 110
    new-instance p1, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$c;

    .line 111
    .line 112
    invoke-direct {p1, v4}, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment$c;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2, v3, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;->G()LI2/y;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    const/4 p2, 0x0

    .line 123
    invoke-static {p0, p1, p2, v0, p2}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/FilteringSettingsFragment;->G()LI2/y;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, LI2/p;->f()V

    .line 131
    .line 132
    .line 133
    return-void
.end method
