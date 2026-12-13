.class public final Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;
.super LP1/j;
.source "PermissionsForAutoUpdateFragment.kt"

# interfaces
.implements Lb2/m0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;,
        Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;,
        Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002CDB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J-\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0004J!\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000b2\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0004J\'\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001f\u0010!\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u001f\u0010#\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008#\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008+\u0010&\u001a\u0004\u0008,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00080\u0010&\u001a\u0004\u00081\u00102R$\u00109\u001a\u0010\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000206\u0018\u0001048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0018\u0010\u0008\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008A\u0010@\u00a8\u0006E"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;",
        "LP1/j;",
        "Lb2/m0;",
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
        "Le7/E;",
        "onDestroyView",
        "view",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "onResume",
        "Lz/e;",
        "I",
        "()Lz/e;",
        "N",
        "Q",
        "",
        "layout",
        "Landroid/app/Activity;",
        "activity",
        "Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;",
        "permission",
        "L",
        "(ILandroid/app/Activity;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;)Landroid/view/View;",
        "O",
        "(Landroid/app/Activity;Landroid/view/View;)V",
        "P",
        "LD1/h;",
        "m",
        "Le7/g;",
        "J",
        "()LD1/h;",
        "links",
        "Lm3/e;",
        "n",
        "A",
        "()Lm3/e;",
        "bus",
        "LI2/O;",
        "o",
        "K",
        "()LI2/O;",
        "vm",
        "LJ5/a;",
        "",
        "Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;",
        "p",
        "LJ5/a;",
        "permissionStateBox",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "q",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "preloader",
        "Landroid/widget/LinearLayout;",
        "r",
        "Landroid/widget/LinearLayout;",
        "s",
        "containerSuccess",
        "a",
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


# instance fields
.field public final m:Le7/g;

.field public final n:Le7/g;

.field public final o:Le7/g;

.field public p:LJ5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ5/a<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;",
            ">;"
        }
    .end annotation
.end field

.field public q:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public r:Landroid/widget/LinearLayout;

.field public s:Landroid/widget/LinearLayout;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$m;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$m;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->m:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$n;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$n;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->n:Le7/g;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$o;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$o;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance v2, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$p;

    .line 35
    .line 36
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$p;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 37
    .line 38
    .line 39
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 40
    .line 41
    new-instance v4, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$q;

    .line 42
    .line 43
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$q;-><init>(Lt7/a;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const-class v3, LI2/O;

    .line 51
    .line 52
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    new-instance v4, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$r;

    .line 57
    .line 58
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$r;-><init>(Le7/g;)V

    .line 59
    .line 60
    .line 61
    new-instance v5, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$s;

    .line 62
    .line 63
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$s;-><init>(Lt7/a;Le7/g;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->o:Le7/g;

    .line 71
    .line 72
    return-void
.end method

.method private final A()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public static synthetic B(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroid/app/Activity;Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->M(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroid/app/Activity;Landroid/view/View;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)Landroid/widget/LinearLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->s:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)LD1/h;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->J()LD1/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)LJ5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->p:LJ5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)LI2/O;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->K()LI2/O;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;ILandroid/app/Activity;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->L(ILandroid/app/Activity;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final J()LD1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->m:Le7/g;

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

.method public static final M(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroid/app/Activity;Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p4, "$permission"

    .line 2
    .line 3
    invoke-static {p0, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p4, "this$0"

    .line 7
    .line 8
    invoke-static {p1, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p4, "$activity"

    .line 12
    .line 13
    invoke-static {p2, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p4, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$c;->a:[I

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    aget p0, p4, p0

    .line 23
    .line 24
    const/4 p4, 0x1

    .line 25
    if-eq p0, p4, :cond_1

    .line 26
    .line 27
    const/4 p4, 0x2

    .line 28
    if-eq p0, p4, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-static {p3}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p2, p3}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->P(Landroid/app/Activity;Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-static {p3}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p2, p3}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->O(Landroid/app/Activity;Landroid/view/View;)V

    .line 42
    .line 43
    .line 44
    :goto_0
    return-void
.end method


# virtual methods
.method public I()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->AutomaticFiltersUpdate:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final K()LI2/O;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->o:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/O;

    .line 8
    .line 9
    return-object v0
.end method

.method public final L(ILandroid/app/Activity;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;)Landroid/view/View;
    .locals 3

    .line 1
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->r:Landroid/widget/LinearLayout;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, p1, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    sget v0, Le/f;->k6:I

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Landroid/widget/TextView;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p3}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;->getTitle()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 27
    .line 28
    .line 29
    :cond_0
    sget v0, Le/f;->j6:I

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroid/widget/TextView;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p3}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;->getSummary()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 44
    .line 45
    .line 46
    :cond_1
    sget v0, Le/f;->i6:I

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Landroid/widget/Button;

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    new-instance v1, Ln2/a;

    .line 57
    .line 58
    invoke-direct {v1, p3, p0, p2, p1}, Ln2/a;-><init>(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$a;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroid/app/Activity;Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-object p1
.end method

.method public final N()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->K()LI2/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI2/O;->h()Lg5/l;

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
    new-instance v2, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$d;

    .line 19
    .line 20
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$d;-><init>(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)V

    .line 21
    .line 22
    .line 23
    new-instance v3, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$g;

    .line 24
    .line 25
    invoke-direct {v3, v2}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$g;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1, v3}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final O(Landroid/app/Activity;Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->K()LI2/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI2/O;->i()V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lg5/k;->a:Lg5/k;

    .line 9
    .line 10
    new-instance v3, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$e;

    .line 11
    .line 12
    invoke-direct {v3, p0, p2}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$e;-><init>(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    const/4 v5, 0x4

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    move-object v2, p1

    .line 19
    invoke-static/range {v1 .. v6}, Lg5/k;->i(Lg5/k;Landroid/content/Context;Lt7/a;Lt7/a;ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final P(Landroid/app/Activity;Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->K()LI2/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lz/d;->AllowRunInBackgroundClick:Lz/d;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->I()Lz/e;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, v2}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->K()LI2/O;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, Lz/e;->RunInBackground:Lz/e;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->I()Lz/e;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v0, v1, v2}, LM5/a;->b(LJ3/k;LJ3/k;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->K()LI2/O;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, LI2/O;->i()V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->A()Lm3/e;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, LI2/O$a;

    .line 39
    .line 40
    sget-object v2, Lz/d;->AllowRunBatteryClick:Lz/d;

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->I()Lz/e;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-direct {v1, v2, v3}, LI2/O$a;-><init>(Lz/d;Lz/e;)V

    .line 47
    .line 48
    .line 49
    const-class v2, LI2/O$a;

    .line 50
    .line 51
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 59
    .line 60
    new-instance v1, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f;

    .line 61
    .line 62
    invoke-direct {v1, p0, p2, p1}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$f;-><init>(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroid/view/View;Landroid/app/Activity;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, p1, v1}, Lg5/k;->j(Landroid/content/Context;Lt7/a;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final Q()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->r:Landroid/widget/LinearLayout;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    new-instance v2, LJ5/b;

    .line 14
    .line 15
    new-instance v3, Ljava/lang/Object;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-direct {v2, v3}, LJ5/b;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    sget-object v3, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;->AllDisabled:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;

    .line 24
    .line 25
    new-instance v4, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;

    .line 26
    .line 27
    invoke-direct {v4, v1, p0, v0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$h;-><init>(Landroid/widget/LinearLayout;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroidx/fragment/app/FragmentActivity;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v3, v4}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    sget-object v3, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;->AlarmDisabled:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;

    .line 35
    .line 36
    new-instance v4, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$i;

    .line 37
    .line 38
    invoke-direct {v4, v1, p0, v0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$i;-><init>(Landroid/widget/LinearLayout;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroidx/fragment/app/FragmentActivity;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v3, v4}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    sget-object v3, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;->BatteryDisabled:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;

    .line 46
    .line 47
    new-instance v4, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$j;

    .line 48
    .line 49
    invoke-direct {v4, v1, p0, v0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$j;-><init>(Landroid/widget/LinearLayout;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;Landroidx/fragment/app/FragmentActivity;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, v3, v4}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sget-object v2, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;->AllEnabled:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;

    .line 57
    .line 58
    new-instance v3, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$k;

    .line 59
    .line 60
    invoke-direct {v3, v1, p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$k;-><init>(Landroid/widget/LinearLayout;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v2, v3}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sget-object v2, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;->InProgress:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;

    .line 68
    .line 69
    new-instance v3, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$l;

    .line 70
    .line 71
    invoke-direct {v3, v1, p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$l;-><init>(Landroid/widget/LinearLayout;Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v2, v3}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0, v2}, LJ5/b;->c(Lu3/c;)LJ5/a;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->p:LJ5/a;

    .line 83
    .line 84
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->I()Lz/e;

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
    sget p3, Le/g;->o1:I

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
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->K()LI2/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI2/O;->h()Lg5/l;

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
    invoke-virtual {v0, v1}, Landroidx/lifecycle/LiveData;->removeObservers(Landroidx/lifecycle/LifecycleOwner;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->r:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->K()LI2/O;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LI2/O;->i()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->K()LI2/O;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-wide/16 v1, 0x3e8

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, LI2/O;->e(J)Lm3/H;

    .line 18
    .line 19
    .line 20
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
    sget p2, Le/f;->u7:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 16
    .line 17
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 18
    .line 19
    sget p2, Le/f;->s2:I

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Landroid/widget/LinearLayout;

    .line 26
    .line 27
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->r:Landroid/widget/LinearLayout;

    .line 28
    .line 29
    sget p2, Le/f;->t2:I

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Landroid/widget/LinearLayout;

    .line 36
    .line 37
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->s:Landroid/widget/LinearLayout;

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->Q()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->N()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->K()LI2/O;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const/4 p2, 0x0

    .line 50
    const/4 v0, 0x1

    .line 51
    invoke-static {p0, p1, p2, v0, p2}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method
