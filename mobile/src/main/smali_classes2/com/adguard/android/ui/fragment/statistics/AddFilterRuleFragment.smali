.class public final Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;
.super LZ4/m;
.source "AddFilterRuleFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$a;,
        Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b;,
        Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$c;,
        Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$d;,
        Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t*\u0001@\u0018\u0000 H2\u00020\u0001:\u0004IJKLB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\u000c2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00122\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u0003J\u001b\u0010 \u001a\u00020\u001f*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u0013\u0010$\u001a\u00020#*\u00020\"H\u0003\u00a2\u0006\u0004\u0008$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u001c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008A\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010F\u00a8\u0006M"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;",
        "LZ4/m;",
        "<init>",
        "()V",
        "LC5/c;",
        "LI2/f$a;",
        "configurationHolder",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "LN4/Q;",
        "Q",
        "(LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;",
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
        "LT2/i;",
        "Landroid/content/Context;",
        "context",
        "",
        "M",
        "(LT2/i;Landroid/content/Context;)Ljava/lang/String;",
        "LT2/k;",
        "",
        "L",
        "(LT2/k;)I",
        "LI2/f;",
        "k",
        "Le7/g;",
        "N",
        "()LI2/f;",
        "vm",
        "l",
        "LN4/Q;",
        "recyclerAssistant",
        "Landroid/widget/Button;",
        "m",
        "Landroid/widget/Button;",
        "button",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "n",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "editorView",
        "Landroid/widget/TextView;",
        "o",
        "Landroid/widget/TextView;",
        "headerTitle",
        "p",
        "Landroid/view/View;",
        "scrollContainer",
        "q",
        "LC5/c;",
        "com/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f",
        "r",
        "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f;",
        "editorListener",
        "Lg5/q;",
        "s",
        "Lg5/q;",
        "softInputModeAssistant",
        "t",
        "a",
        "b",
        "c",
        "d",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final t:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$a;


# instance fields
.field public final k:Le7/g;

.field public l:LN4/Q;

.field public m:Landroid/widget/Button;

.field public n:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public o:Landroid/widget/TextView;

.field public p:Landroid/view/View;

.field public q:LC5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/c<",
            "LI2/f$a;",
            ">;"
        }
    .end annotation
.end field

.field public final r:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f;

.field public final s:Lg5/q;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->t:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LZ4/m;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$i;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$i;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$j;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$j;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$k;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$k;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LI2/f;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$l;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$l;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$m;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$m;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->k:Le7/g;

    .line 47
    .line 48
    new-instance v0, LC5/c;

    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    invoke-direct {v0, v1, v2, v1}, LC5/c;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->q:LC5/c;

    .line 55
    .line 56
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f;

    .line 57
    .line 58
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f;-><init>(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->r:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f;

    .line 62
    .line 63
    new-instance v0, Lg5/q;

    .line 64
    .line 65
    invoke-direct {v0, p0}, Lg5/q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 66
    .line 67
    .line 68
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->s:Lg5/q;

    .line 69
    .line 70
    return-void
.end method

.method public static final synthetic A(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Landroid/widget/Button;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->m:Landroid/widget/Button;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)LC5/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->q:LC5/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LT2/i;Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->M(LT2/i;Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->r:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->n:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->o:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->l:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->p:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)LI2/f;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->N()LI2/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->l:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->Q(LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final O(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->h(Landroidx/fragment/app/Fragment;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final P(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->q:LC5/c;

    .line 7
    .line 8
    invoke-virtual {p1}, LC5/c;->a()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, LI2/f$a;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, LI2/f$a;->g()LT2/k;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getPreviousBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    const-string v1, "filter_rule_added"

    .line 43
    .line 44
    invoke-virtual {v0, v1, p1}, Landroidx/lifecycle/SavedStateHandle;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->N()LI2/f;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, LI2/f;->B()V

    .line 52
    .line 53
    .line 54
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->h(Landroidx/fragment/app/Fragment;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method private final Q(LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/c<",
            "LI2/f$a;",
            ">;",
            "Landroidx/recyclerview/widget/RecyclerView;",
            ")",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$h;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$h;-><init>(LC5/c;Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x2

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {p2, v1, v0, p1, v1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public static synthetic x(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->P(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->O(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic z(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LT2/k;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->L(LT2/k;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public final L(LT2/k;)I
    .locals 1
    .annotation build Landroidx/annotation/StringRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$e;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    sget p1, Le/l;->x0:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Le7/l;

    .line 19
    .line 20
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    sget p1, Le/l;->L0:I

    .line 25
    .line 26
    :goto_0
    return p1
.end method

.method public final M(LT2/i;Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .line 1
    instance-of v0, p1, LT2/i$a;

    .line 2
    .line 3
    const-string v1, "getString(...)"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget p1, Le/l;->F0:I

    .line 8
    .line 9
    invoke-virtual {p2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    instance-of v0, p1, LT2/i$b;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    sget v0, Le/l;->G0:I

    .line 22
    .line 23
    check-cast p1, LT2/i$b;

    .line 24
    .line 25
    invoke-virtual {p1}, LT2/i$b;->c()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p2, v0, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    instance-of v0, p1, LT2/i$c;

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    sget p1, Le/l;->H0:I

    .line 46
    .line 47
    invoke-virtual {p2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    instance-of v0, p1, LT2/i$d;

    .line 56
    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    sget p1, Le/l;->I0:I

    .line 60
    .line 61
    invoke-virtual {p2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    instance-of p1, p1, LT2/i$e;

    .line 70
    .line 71
    if-eqz p1, :cond_4

    .line 72
    .line 73
    sget p1, Le/l;->J0:I

    .line 74
    .line 75
    invoke-virtual {p2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :goto_0
    return-object p1

    .line 83
    :cond_4
    new-instance p1, Le7/l;

    .line 84
    .line 85
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 86
    .line 87
    .line 88
    throw p1
.end method

.method public final N()LI2/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->k:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/f;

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
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Le/g;->L0:I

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->n:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->r:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->w(Landroid/text/TextWatcher;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->n:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->o:Landroid/widget/TextView;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->p:Landroid/view/View;

    .line 16
    .line 17
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->s:Lg5/q;

    .line 5
    .line 6
    invoke-virtual {v0}, Lg5/q;->p()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->s:Lg5/q;

    .line 5
    .line 6
    invoke-virtual {v0}, Lg5/q;->k()V

    .line 7
    .line 8
    .line 9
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
    invoke-super {p0, p1, p2}, LZ4/m;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->s:Lg5/q;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {p2, v1, v0, v1}, Lg5/q;->r(Lg5/q;Landroid/view/View;ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    sget p2, Le/f;->n1:I

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    new-instance v0, Ll2/a;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Ll2/a;-><init>(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    sget p2, Le/f;->z9:I

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Landroid/widget/TextView;

    .line 39
    .line 40
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->o:Landroid/widget/TextView;

    .line 41
    .line 42
    sget p2, Le/f;->l3:I

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 49
    .line 50
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->n:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 51
    .line 52
    if-eqz p2, :cond_1

    .line 53
    .line 54
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->r:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$f;

    .line 55
    .line 56
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->k(Landroid/text/TextWatcher;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    sget p2, Le/f;->x8:I

    .line 60
    .line 61
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->p:Landroid/view/View;

    .line 66
    .line 67
    sget p2, Le/f;->U7:I

    .line 68
    .line 69
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 74
    .line 75
    invoke-static {p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    const/4 v0, 0x0

    .line 79
    new-array v0, v0, [Landroid/view/View;

    .line 80
    .line 81
    const/4 v2, 0x2

    .line 82
    invoke-static {p2, v0, v1, v2, v1}, LW4/o;->f(Landroid/view/View;[Landroid/view/View;Landroid/view/View;ILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    sget v0, Le/f;->u7:I

    .line 86
    .line 87
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 92
    .line 93
    sget v1, Le/f;->L0:I

    .line 94
    .line 95
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Landroid/widget/Button;

    .line 100
    .line 101
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->m:Landroid/widget/Button;

    .line 102
    .line 103
    if-eqz p1, :cond_2

    .line 104
    .line 105
    new-instance v1, Ll2/b;

    .line 106
    .line 107
    invoke-direct {v1, p0}, Ll2/b;-><init>(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 111
    .line 112
    .line 113
    :cond_2
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->N()LI2/f;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    const-string v2, "getViewLifecycleOwner(...)"

    .line 122
    .line 123
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-static {v1}, Lcom/adguard/mobile/multikit/common/ui/extension/j;->a(Landroidx/lifecycle/LifecycleOwner;)LB3/b;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;

    .line 131
    .line 132
    invoke-direct {v2, p0, p2, v0}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, v1, v2}, LM5/b;->i(LB3/b;Lkotlin/jvm/functions/Function1;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->N()LI2/f;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {p1}, LI2/f;->C()V

    .line 143
    .line 144
    .line 145
    return-void
.end method
