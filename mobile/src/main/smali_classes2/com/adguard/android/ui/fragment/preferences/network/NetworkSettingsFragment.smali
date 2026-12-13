.class public final Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;
.super LP1/j;
.source "NetworkSettingsFragment.kt"

# interfaces
.implements Lb2/s;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J-\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0004J)\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"R\u0018\u0010\'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008%\u0010&\u00a8\u0006("
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;",
        "LP1/j;",
        "Lb2/s;",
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
        "onDestroyView",
        "",
        "requestCode",
        "resultCode",
        "Landroid/content/Intent;",
        "data",
        "onActivityResult",
        "(IILandroid/content/Intent;)V",
        "Lo2/u;",
        "m",
        "Lo2/u;",
        "catalogHost",
        "LS2/e;",
        "n",
        "Le7/g;",
        "F",
        "()LS2/e;",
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
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$a;

    .line 7
    .line 8
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$a;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    const/4 v5, 0x6

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v0, v7

    .line 16
    move-object v1, p0

    .line 17
    invoke-direct/range {v0 .. v6}, Lo2/u;-><init>(LZ4/k;Lp2/c;LJ3/k;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/h;)V

    .line 18
    .line 19
    .line 20
    iput-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;->m:Lo2/u;

    .line 21
    .line 22
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$d;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$d;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$e;

    .line 29
    .line 30
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$e;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 31
    .line 32
    .line 33
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 34
    .line 35
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$f;

    .line 36
    .line 37
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$f;-><init>(Lt7/a;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const-class v3, LS2/e;

    .line 45
    .line 46
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$g;

    .line 51
    .line 52
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$g;-><init>(Le7/g;)V

    .line 53
    .line 54
    .line 55
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$h;

    .line 56
    .line 57
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$h;-><init>(Lt7/a;Le7/g;)V

    .line 58
    .line 59
    .line 60
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;->n:Le7/g;

    .line 65
    .line 66
    return-void
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;)Lo2/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;->m:Lo2/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final F()LS2/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LS2/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/Fragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1, p2}, Lb2/v;->a(Landroidx/fragment/app/Fragment;II)Z

    .line 5
    .line 6
    .line 7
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
    sget p3, Le/g;->I1:I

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;->o:LN4/Q;

    .line 6
    .line 7
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 4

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
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 22
    .line 23
    sget v1, Le/f;->l2:I

    .line 24
    .line 25
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sget v2, Le/f;->V5:I

    .line 42
    .line 43
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    sget v3, Le/f;->z9:I

    .line 48
    .line 49
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    filled-new-array {v2, v3}, [Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-static {v0, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {p2, v1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 70
    .line 71
    .line 72
    sget v0, Le/f;->u7:I

    .line 73
    .line 74
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 79
    .line 80
    sget v1, Le/f;->U7:I

    .line 81
    .line 82
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;->F()LS2/e;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v1}, LI2/p;->c()Lg5/l;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    const-string v3, "getViewLifecycleOwner(...)"

    .line 101
    .line 102
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;

    .line 106
    .line 107
    invoke-direct {v3, p0, p1, v0, p2}, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 108
    .line 109
    .line 110
    new-instance p1, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$c;

    .line 111
    .line 112
    invoke-direct {p1, v3}, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment$c;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1, v2, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/NetworkSettingsFragment;->F()LS2/e;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p1}, LI2/p;->f()V

    .line 123
    .line 124
    .line 125
    return-void
.end method
