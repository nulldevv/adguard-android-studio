.class public final Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;
.super LP1/j;
.source "BrowsingSecurityFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001:\u0001MB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J-\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u0008J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u0003J\u0013\u0010\u001f\u001a\u00020\u0006*\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010\u0008J+\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 *\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0002\u00a2\u0006\u0004\u0008#\u0010$J+\u0010%\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 *\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0002\u00a2\u0006\u0004\u0008%\u0010$J+\u0010&\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 *\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0002\u00a2\u0006\u0004\u0008&\u0010$R\u001b\u0010,\u001a\u00020\'8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008.\u0010)\u001a\u0004\u0008/\u00100R$\u00105\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"\u0018\u0001028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008J\u0010K\u00a8\u0006N"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "Landroid/view/View;",
        "view",
        "Le7/E;",
        "S",
        "(Landroid/view/View;)V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "Lz/e;",
        "N",
        "()Lz/e;",
        "onResume",
        "onDestroyView",
        "LX4/a;",
        "colorStrategy",
        "T",
        "(LX4/a;)V",
        "U",
        "Q",
        "V",
        "R",
        "LJ5/b;",
        "",
        "Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;",
        "M",
        "(LJ5/b;)LJ5/b;",
        "K",
        "L",
        "LI2/o;",
        "m",
        "Le7/g;",
        "P",
        "()LI2/o;",
        "vm",
        "LD1/h;",
        "n",
        "O",
        "()LD1/h;",
        "links",
        "LJ5/a;",
        "o",
        "LJ5/a;",
        "stateBox",
        "Landroid/widget/ImageView;",
        "p",
        "Landroid/widget/ImageView;",
        "browsingSecurityIcon",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;",
        "q",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;",
        "mainSwitch",
        "Landroid/widget/TextView;",
        "r",
        "Landroid/widget/TextView;",
        "contentMessageTextView",
        "s",
        "Landroid/view/View;",
        "settingsWrapper",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "t",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "preloader",
        "LA2/b;",
        "u",
        "LA2/b;",
        "transitiveWarningHandler",
        "a",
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
.field public final m:Le7/g;

.field public final n:Le7/g;

.field public o:LJ5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ5/a<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;",
            ">;"
        }
    .end annotation
.end field

.field public p:Landroid/widget/ImageView;

.field public q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

.field public r:Landroid/widget/TextView;

.field public s:Landroid/view/View;

.field public t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public u:LA2/b;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$l;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$l;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$m;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$m;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$n;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$n;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LI2/o;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$o;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$o;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$p;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$p;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->m:Le7/g;

    .line 47
    .line 48
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 49
    .line 50
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$k;

    .line 51
    .line 52
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$k;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->n:Le7/g;

    .line 60
    .line 61
    return-void
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->s:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)LJ5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->o:LJ5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)LA2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->u:LA2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)LI2/o;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->P()LI2/o;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;LX4/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->T(LX4/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->U(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->V()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final O()LD1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LD1/h;

    .line 8
    .line 9
    return-object v0
.end method

.method private final S(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->P()LI2/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LQ2/b;->c()Lg5/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "getViewLifecycleOwner(...)"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$e;

    .line 19
    .line 20
    invoke-direct {v2, p0, p1}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$e;-><init>(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    new-instance p1, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$f;

    .line 24
    .line 25
    invoke-direct {p1, v2}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$f;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final K(LJ5/b;)LJ5/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ5/b<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;",
            ">;)",
            "LJ5/b<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;->FullFunctionalityAvailable:Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$b;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final L(LJ5/b;)LJ5/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ5/b<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;",
            ">;)",
            "LJ5/b<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;->FullFunctionalityUnavailable:Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$c;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$c;-><init>(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final M(LJ5/b;)LJ5/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ5/b<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;",
            ">;)",
            "LJ5/b<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;->Waiting:Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$d;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$d;-><init>(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public N()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->BrowserSecurityScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final P()LI2/o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/o;

    .line 8
    .line 9
    return-object v0
.end method

.method public final Q()V
    .locals 2

    .line 1
    new-instance v0, LJ5/b;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, LJ5/b;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->M(LJ5/b;)LJ5/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->K(LJ5/b;)LJ5/b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->L(LJ5/b;)LJ5/b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;->Waiting:Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$a;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, LJ5/b;->c(Lu3/c;)LJ5/a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->o:LJ5/a;

    .line 30
    .line 31
    return-void
.end method

.method public final R(Landroid/view/View;)V
    .locals 5

    .line 1
    sget v0, Le/f;->B1:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->p:Landroid/widget/ImageView;

    .line 10
    .line 11
    sget v0, Le/f;->A6:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 20
    .line 21
    sget v0, Le/f;->K8:I

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->s:Landroid/view/View;

    .line 28
    .line 29
    sget v0, Le/f;->u7:I

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 36
    .line 37
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 38
    .line 39
    sget v0, Le/f;->v2:I

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Landroid/widget/TextView;

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const-string v2, "getContext(...)"

    .line 55
    .line 56
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sget v2, Le/l;->Bt:I

    .line 60
    .line 61
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->O()LD1/h;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    const-string v4, "browsing_security_screen"

    .line 66
    .line 67
    invoke-interface {v3, v4}, LD1/h;->v(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    if-nez v2, :cond_0

    .line 76
    .line 77
    move-object v1, v0

    .line 78
    goto :goto_0

    .line 79
    :cond_0
    const/4 v4, 0x1

    .line 80
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v1, v2, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    const/16 v2, 0x3f

    .line 89
    .line 90
    invoke-static {v1, v2}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    :goto_0
    if-eqz v1, :cond_1

    .line 95
    .line 96
    invoke-static {v1}, Lcom/adguard/android/extension/CharSequenceExtensionsKt;->a(Ljava/lang/CharSequence;)Landroid/text/SpannableString;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    :cond_1
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    sget-object v0, Lj5/a;->a:Lj5/a;

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    move-object p1, v0

    .line 110
    :goto_1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->r:Landroid/widget/TextView;

    .line 111
    .line 112
    return-void
.end method

.method public final T(LX4/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->p:Landroid/widget/ImageView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0, p1}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final U(Landroid/view/View;)V
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->u:LA2/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$g;

    .line 7
    .line 8
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$g;-><init>(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LA2/a;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget v2, Le/l;->Ct:I

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget v3, Le/l;->Dt:I

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$h;

    .line 34
    .line 35
    invoke-direct {v6, p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$h;-><init>(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)V

    .line 36
    .line 37
    .line 38
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$i;

    .line 39
    .line 40
    invoke-direct {v8, p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$i;-><init>(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)V

    .line 41
    .line 42
    .line 43
    const/16 v12, 0x3a0

    .line 44
    .line 45
    const/4 v13, 0x0

    .line 46
    const/4 v7, 0x0

    .line 47
    const/4 v9, 0x0

    .line 48
    const/4 v10, 0x0

    .line 49
    const/4 v11, 0x0

    .line 50
    move-object v1, v0

    .line 51
    move-object v4, v5

    .line 52
    invoke-direct/range {v1 .. v13}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    new-instance v1, LA2/b;

    .line 60
    .line 61
    invoke-direct {v1, p1, v0}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 62
    .line 63
    .line 64
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->u:LA2/b;

    .line 65
    .line 66
    return-void
.end method

.method public final V()V
    .locals 7

    .line 1
    sget-object v0, Lh5/a;->a:Lh5/a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->t:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    new-array v2, v2, [Landroid/view/View;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object v1, v2, v3

    .line 10
    .line 11
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->s:Landroid/view/View;

    .line 12
    .line 13
    filled-new-array {v1}, [Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$j;

    .line 18
    .line 19
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment$j;-><init>(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;)V

    .line 20
    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    const/4 v6, 0x1

    .line 24
    move-object v1, v2

    .line 25
    move v2, v4

    .line 26
    move v4, v6

    .line 27
    invoke-virtual/range {v0 .. v5}, Lh5/a;->o([Landroid/view/View;Z[Landroid/view/View;ZLt7/a;)Landroid/animation/Animator;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->N()Lz/e;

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
    sget p3, Le/g;->t0:I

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->u:LA2/b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LA2/b;->b()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->u:LA2/b;

    .line 13
    .line 14
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->P()LI2/o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LQ2/b;->d()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->R(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->Q()V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->S(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;->P()LI2/o;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const/4 p2, 0x0

    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-static {p0, p1, p2, v0, p2}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
