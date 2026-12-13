.class public final Ls2/c;
.super LZ4/k;
.source "BackgroundWorkStoryFragment.kt"

# interfaces
.implements Ls2/t;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J+\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0004R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\"\u0010\u001e\u001a\u0010\u0012\u000c\u0012\n \u001b*\u0004\u0018\u00010\u001a0\u001a0\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u001a\u0010$\u001a\u00020\u001f8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#\u00a8\u0006%"
    }
    d2 = {
        "Ls2/c;",
        "LZ4/k;",
        "Ls2/t;",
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
        "LI2/n;",
        "j",
        "Le7/g;",
        "A",
        "()LI2/n;",
        "vm",
        "Landroidx/activity/result/ActivityResultLauncher;",
        "Landroid/content/Intent;",
        "kotlin.jvm.PlatformType",
        "k",
        "Landroidx/activity/result/ActivityResultLauncher;",
        "batterySettingsLauncher",
        "Lz/e;",
        "l",
        "Lz/e;",
        "z",
        "()Lz/e;",
        "page",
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
.field public final j:Le7/g;

.field public final k:Landroidx/activity/result/ActivityResultLauncher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/ActivityResultLauncher<",
            "Landroid/content/Intent;",
            ">;"
        }
    .end annotation
.end field

.field public final l:Lz/e;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LZ4/k;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ls2/c$d;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ls2/c$d;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Ls2/c$e;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Ls2/c$e;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Ls2/c$f;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Ls2/c$f;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LI2/n;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Ls2/c$g;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Ls2/c$g;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Ls2/c$h;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Ls2/c$h;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Ls2/c;->j:Le7/g;

    .line 47
    .line 48
    new-instance v0, Landroidx/activity/result/contract/ActivityResultContracts$StartActivityForResult;

    .line 49
    .line 50
    invoke-direct {v0}, Landroidx/activity/result/contract/ActivityResultContracts$StartActivityForResult;-><init>()V

    .line 51
    .line 52
    .line 53
    new-instance v1, Ls2/a;

    .line 54
    .line 55
    invoke-direct {v1, p0}, Ls2/a;-><init>(Ls2/c;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0, v1}, Landroidx/fragment/app/Fragment;->registerForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-string v1, "registerForActivityResult(...)"

    .line 63
    .line 64
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iput-object v0, p0, Ls2/c;->k:Landroidx/activity/result/ActivityResultLauncher;

    .line 68
    .line 69
    sget-object v0, Lz/e;->StayAlwaysProtectedStory:Lz/e;

    .line 70
    .line 71
    iput-object v0, p0, Ls2/c;->l:Lz/e;

    .line 72
    .line 73
    return-void
.end method

.method public static final B(Ls2/c;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lk3/b;->Companion:Lk3/b$a;

    .line 7
    .line 8
    invoke-virtual {p1}, Lk3/b$a;->c()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    sget p1, Le/f;->B0:I

    .line 15
    .line 16
    new-instance v0, Landroid/os/Bundle;

    .line 17
    .line 18
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Ls2/c;->c()LJ3/k;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v0, v1}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, p1, v0}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 40
    .line 41
    iget-object p0, p0, Ls2/c;->k:Landroidx/activity/result/ActivityResultLauncher;

    .line 42
    .line 43
    sget-object v1, Ls2/c$b;->e:Ls2/c$b;

    .line 44
    .line 45
    invoke-virtual {v0, p1, p0, v1}, Lg5/k;->k(Landroidx/activity/ComponentActivity;Landroidx/activity/result/ActivityResultLauncher;Lt7/a;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic w(Ls2/c;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ls2/c;->B(Ls2/c;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x(Ls2/c;Landroidx/activity/result/ActivityResult;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ls2/c;->y(Ls2/c;Landroidx/activity/result/ActivityResult;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final y(Ls2/c;Landroidx/activity/result/ActivityResult;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ls2/c;->A()LI2/n;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, LI2/n;->f()Lm3/H;

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final A()LI2/n;
    .locals 1

    .line 1
    iget-object v0, p0, Ls2/c;->j:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/n;

    .line 8
    .line 9
    return-object v0
.end method

.method public b(Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Ls2/t$a;->c(Ls2/t;Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public c()LJ3/k;
    .locals 1

    .line 1
    invoke-static {p0}, Ls2/t$a;->a(Ls2/t;)LJ3/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic d()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls2/c;->z()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public i(LM5/a;LJ3/k;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Ls2/t$a;->b(Ls2/t;LM5/a;LJ3/k;)V

    .line 2
    .line 3
    .line 4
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
    sget p3, Le/g;->q0:I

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
    const-string p2, "inflate(...)"

    .line 14
    .line 15
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p1
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ls2/c;->A()LI2/n;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LI2/n;->g()Lm3/H;

    .line 9
    .line 10
    .line 11
    return-void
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
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/Fragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Ls2/c;->A()LI2/n;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p2}, LI2/n;->e()Lg5/l;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "getViewLifecycleOwner(...)"

    .line 22
    .line 23
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance v1, Ls2/c$a;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Ls2/c$a;-><init>(Ls2/c;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Ls2/c$c;

    .line 32
    .line 33
    invoke-direct {v2, v1}, Ls2/c$c;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2, v0, v2}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 37
    .line 38
    .line 39
    sget p2, Le/f;->e9:I

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Landroid/widget/Button;

    .line 46
    .line 47
    new-instance p2, Ls2/b;

    .line 48
    .line 49
    invoke-direct {p2, p0}, Ls2/b;-><init>(Ls2/c;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public z()Lz/e;
    .locals 1

    .line 1
    iget-object v0, p0, Ls2/c;->l:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method
