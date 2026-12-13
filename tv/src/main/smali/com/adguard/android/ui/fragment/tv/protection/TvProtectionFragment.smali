.class public final Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;
.super LG1/J;
.source "TvProtectionFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u00122\u00020\u0001:\u0001(B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0003J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R$\u0010\'\u001a\u0012\u0012\u0004\u0012\u00020#0\"j\u0008\u0012\u0004\u0012\u00020#`$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&\u00a8\u0006)"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;",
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
        "onDestroyView",
        "m",
        "()Landroid/view/View;",
        "LF1/a;",
        "dnsServerData",
        "p",
        "(LF1/a;)V",
        "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;",
        "j",
        "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;",
        "tabNavigation",
        "Lp2/e;",
        "k",
        "Lm6/g;",
        "o",
        "()Lp2/e;",
        "bus",
        "Ljava/util/ArrayList;",
        "Ls2/a;",
        "Lkotlin/collections/ArrayList;",
        "l",
        "Ljava/util/ArrayList;",
        "subscriptions",
        "a",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final m:Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment$a;


# instance fields
.field public j:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

.field public final k:Lm6/g;

.field public final l:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ls2/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;->m:Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LG1/J;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment$c;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment$c;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;->k:Lm6/g;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;->l:Ljava/util/ArrayList;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic n(Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;LF1/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;->p(LF1/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final o()Lp2/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;->k:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lp2/e;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public m()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;->j:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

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
    sget p3, Le/f;->d0:I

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
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;->o()Lp2/e;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;->l:Ljava/util/ArrayList;

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-static {v0, v1, v4, v2, v3}, Lp2/e$a;->b(Lp2/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 7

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
    sget p2, Le/e;->f1:I

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const/4 v0, 0x3

    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    invoke-static {p0, v1, v2, v0, v2}, Lcom/adguard/mobile/multikit/common/ui/extension/f;->c(Landroidx/fragment/app/Fragment;ZLB6/a;ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    invoke-static {p2}, LT3/g;->a(Landroid/view/View;)Landroidx/navigation/NavController;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    if-nez p2, :cond_1

    .line 30
    .line 31
    invoke-static {p0, v1, v2, v0, v2}, Lcom/adguard/mobile/multikit/common/ui/extension/f;->c(Landroidx/fragment/app/Fragment;ZLB6/a;ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;->l:Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;->o()Lp2/e;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    new-instance v6, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment$b;

    .line 42
    .line 43
    invoke-direct {v6, p0}, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment$b;-><init>(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    const-class v2, LF1/a;

    .line 47
    .line 48
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    const/4 v3, 0x1

    .line 53
    const/4 v4, 0x1

    .line 54
    const/4 v5, 0x1

    .line 55
    invoke-interface/range {v1 .. v6}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    sget v0, Le/e;->C1:I

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 69
    .line 70
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;->j:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 71
    .line 72
    sget p1, Le/g;->C:I

    .line 73
    .line 74
    invoke-virtual {p2, p1}, Landroidx/navigation/NavController;->setGraph(I)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;->j:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 78
    .line 79
    if-eqz p1, :cond_2

    .line 80
    .line 81
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->x(Landroidx/navigation/NavController;)V

    .line 82
    .line 83
    .line 84
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-eqz p1, :cond_3

    .line 89
    .line 90
    const-string/jumbo p2, "tv-add-dns-server"

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    const/4 p2, 0x1

    .line 98
    if-ne p1, p2, :cond_3

    .line 99
    .line 100
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;->j:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 101
    .line 102
    if-eqz p1, :cond_3

    .line 103
    .line 104
    sget p2, Le/e;->O1:I

    .line 105
    .line 106
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->A(I)V

    .line 107
    .line 108
    .line 109
    :cond_3
    return-void
.end method

.method public final p(LF1/a;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;->j:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sget v0, Le/e;->O1:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->A(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
