.class public final Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;
.super LP1/j;
.source "FilterRequestsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$a;,
        Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$b;,
        Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001:\u0002LMB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u0018*\u00020\u001bH\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0013\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u0013\u0010#\u001a\u00020\u001f*\u00020\"H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010%\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008%\u0010\u0003J\u000f\u0010&\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008&\u0010\u0003R\u001b\u0010,\u001a\u00020\'8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008*\u0010+R\'\u00103\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00080\u0010)\u001a\u0004\u00081\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0018\u00109\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u00108R\"\u0010>\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000e0;0:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R(\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u000e0?0:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008A\u0010=R(\u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u000e0?0:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008C\u0010=R\"\u0010F\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000e0;0:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010=R2\u0010K\u001a \u0012\u0004\u0012\u00020H\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u000e0?0:0G8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008I\u0010J\u00a8\u0006N"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;",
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
        "onDestroyView",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "LN4/Q;",
        "X",
        "(Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;",
        "LG/g;",
        "",
        "T",
        "(LG/g;)I",
        "LG/f;",
        "S",
        "(LG/f;)I",
        "LV2/i;",
        "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;",
        "a0",
        "(LV2/i;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;",
        "LV2/o;",
        "b0",
        "(LV2/o;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;",
        "Y",
        "Z",
        "LV2/k;",
        "m",
        "Le7/g;",
        "U",
        "()LV2/k;",
        "vm",
        "Lx5/n;",
        "",
        "LE5/b;",
        "n",
        "R",
        "()Lx5/n;",
        "iconCache",
        "o",
        "LN4/Q;",
        "recyclerAssistant",
        "p",
        "Landroid/view/View;",
        "resetButton",
        "LC5/b;",
        "Lkotlin/Function0;",
        "q",
        "LC5/b;",
        "connectionGroupStateHolder",
        "Lkotlin/Function1;",
        "",
        "r",
        "firewallSubItemCheckedHolder",
        "s",
        "connectionSubItemCheckedHolder",
        "t",
        "webRequestGroupStateHolder",
        "",
        "Ld3/a;",
        "u",
        "Ljava/util/Map;",
        "resourceTypeCheckedHolders",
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

.field public o:LN4/Q;

.field public p:Landroid/view/View;

.field public q:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "Lt7/a<",
            "Le7/E;",
            ">;>;"
        }
    .end annotation
.end field

.field public r:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;>;"
        }
    .end annotation
.end field

.field public s:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;>;"
        }
    .end annotation
.end field

.field public t:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "Lt7/a<",
            "Le7/E;",
            ">;>;"
        }
    .end annotation
.end field

.field public final u:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ld3/a;",
            "LC5/b<",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$i;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$i;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$j;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$j;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$k;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$k;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LV2/k;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$l;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$l;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$m;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$m;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->m:Le7/g;

    .line 47
    .line 48
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 49
    .line 50
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$h;

    .line 51
    .line 52
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$h;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->n:Le7/g;

    .line 60
    .line 61
    new-instance v0, LC5/b;

    .line 62
    .line 63
    const/4 v2, 0x1

    .line 64
    invoke-direct {v0, v1, v2, v1}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 65
    .line 66
    .line 67
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->q:LC5/b;

    .line 68
    .line 69
    new-instance v0, LC5/b;

    .line 70
    .line 71
    invoke-direct {v0, v1, v2, v1}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 72
    .line 73
    .line 74
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->r:LC5/b;

    .line 75
    .line 76
    new-instance v0, LC5/b;

    .line 77
    .line 78
    invoke-direct {v0, v1, v2, v1}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 79
    .line 80
    .line 81
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->s:LC5/b;

    .line 82
    .line 83
    new-instance v0, LC5/b;

    .line 84
    .line 85
    invoke-direct {v0, v1, v2, v1}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 86
    .line 87
    .line 88
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->t:LC5/b;

    .line 89
    .line 90
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 91
    .line 92
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 93
    .line 94
    .line 95
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->u:Ljava/util/Map;

    .line 96
    .line 97
    return-void
.end method

.method public static synthetic B(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->V(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->W(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Landroid/view/View;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LC5/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->q:LC5/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LC5/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->s:LC5/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LC5/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->r:LC5/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)Lx5/n;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->R()Lx5/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->u:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/f;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->S(LG/f;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LG/g;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->T(LG/g;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LV2/k;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->U()LV2/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LC5/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->t:LC5/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->Y()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->Z()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic P(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LV2/i;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->a0(LV2/i;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic Q(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LV2/o;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->b0(LV2/o;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final R()Lx5/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lx5/n<",
            "Ljava/lang/String;",
            "LE5/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lx5/n;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final V(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->U()LV2/k;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, LV2/k;->b()V

    .line 11
    .line 12
    .line 13
    invoke-static {p0}, Landroidx/navigation/fragment/FragmentKt;->findNavController(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Landroidx/navigation/NavController;->popBackStack()Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static final W(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Landroid/view/View;Landroid/view/View;)V
    .locals 8

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->U()LV2/k;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2}, LV2/k;->q()V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->o:LN4/Q;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, LN4/Q;->a()V

    .line 18
    .line 19
    .line 20
    :cond_0
    sget-object v0, Lh5/a;->a:Lh5/a;

    .line 21
    .line 22
    filled-new-array {p1}, [Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v5, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$d;

    .line 27
    .line 28
    invoke-direct {v5, p1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$d;-><init>(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    const/4 v6, 0x4

    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v2, 0x1

    .line 34
    const-wide/16 v3, 0x0

    .line 35
    .line 36
    invoke-static/range {v0 .. v7}, Lh5/a;->l(Lh5/a;[Landroid/view/View;ZJLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 37
    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final S(LG/f;)I
    .locals 1
    .annotation build Landroidx/annotation/StringRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$c;->b:[I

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
    sget p1, Le/l;->P7:I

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
    sget p1, Le/l;->O7:I

    .line 25
    .line 26
    :goto_0
    return p1
.end method

.method public final T(LG/g;)I
    .locals 1
    .annotation build Landroidx/annotation/StringRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$c;->a:[I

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
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance p1, Le7/l;

    .line 13
    .line 14
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :pswitch_0
    sget p1, Le/l;->U7:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :pswitch_1
    sget p1, Le/l;->S7:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :pswitch_2
    sget p1, Le/l;->X7:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :pswitch_3
    sget p1, Le/l;->V7:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :pswitch_4
    sget p1, Le/l;->T7:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :pswitch_5
    sget p1, Le/l;->R7:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :pswitch_6
    sget p1, Le/l;->W7:I

    .line 37
    .line 38
    :goto_0
    return p1

    .line 39
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final U()LV2/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LV2/k;

    .line 8
    .line 9
    return-object v0
.end method

.method public final X(Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {p1, v2, v0, v1, v2}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->o:LN4/Q;

    .line 13
    .line 14
    return-object p1
.end method

.method public final Y()V
    .locals 7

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->U()LV2/k;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, LV2/k;->k()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$f;

    .line 17
    .line 18
    invoke-direct {v4, v1, p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$f;-><init>(Ljava/util/List;Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V

    .line 19
    .line 20
    .line 21
    const/4 v5, 0x4

    .line 22
    const/4 v6, 0x0

    .line 23
    const-string v1, "Add app to RecentActivity filter"

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final Z()V
    .locals 7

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->U()LV2/k;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, LV2/k;->c()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$g;

    .line 17
    .line 18
    invoke-direct {v4, v1, p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$g;-><init>(Ljava/util/List;Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V

    .line 19
    .line 20
    .line 21
    const/4 v5, 0x4

    .line 22
    const/4 v6, 0x0

    .line 23
    const-string v1, "Add company to RecentActivity filter"

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final a0(LV2/i;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;
    .locals 1

    .line 1
    invoke-virtual {p1}, LV2/i;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, LV2/i;->a()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;->Checked:Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1}, LV2/i;->b()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, LV2/i;->a()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;->Unchecked:Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;->Indeterminate:Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 32
    .line 33
    :goto_0
    return-object p1
.end method

.method public final b0(LV2/o;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$c;->c:[I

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
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;->Indeterminate:Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Le7/l;

    .line 22
    .line 23
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;->Unchecked:Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;->Checked:Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 31
    .line 32
    :goto_0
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
    sget p3, Le/g;->K0:I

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
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->o:LN4/Q;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->p:Landroid/view/View;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->q:LC5/b;

    .line 7
    .line 8
    invoke-virtual {v0}, LC5/b;->d()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->r:LC5/b;

    .line 12
    .line 13
    invoke-virtual {v0}, LC5/b;->d()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->s:LC5/b;

    .line 17
    .line 18
    invoke-virtual {v0}, LC5/b;->d()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->t:LC5/b;

    .line 22
    .line 23
    invoke-virtual {v0}, LC5/b;->d()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->u:Ljava/util/Map;

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 29
    .line 30
    .line 31
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 32
    .line 33
    .line 34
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
    sget p2, Le/f;->f8:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    sget v0, Le/f;->U7:I

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->X(Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;

    .line 26
    .line 27
    .line 28
    sget v1, Le/f;->I1:I

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    filled-new-array {v1}, [Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const/4 v2, 0x2

    .line 42
    const/4 v3, 0x0

    .line 43
    invoke-static {v0, v1, v3, v2, v3}, LW4/o;->f(Landroid/view/View;[Landroid/view/View;Landroid/view/View;ILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    sget v0, Le/f;->m2:I

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 53
    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 57
    .line 58
    sget v2, Le/f;->l2:I

    .line 59
    .line 60
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-static {v1, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-static {v2}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    sget v3, Le/f;->z9:I

    .line 77
    .line 78
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-static {v3}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-static {v1, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-static {v1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v0, v2, v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 95
    .line 96
    .line 97
    :cond_1
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->p:Landroid/view/View;

    .line 98
    .line 99
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->U()LV2/k;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v0}, LV2/k;->p()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_2

    .line 108
    .line 109
    const/4 v0, 0x0

    .line 110
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_2
    const/16 v0, 0x8

    .line 115
    .line 116
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 117
    .line 118
    .line 119
    :goto_0
    sget v0, Le/f;->i1:I

    .line 120
    .line 121
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    if-eqz p1, :cond_3

    .line 126
    .line 127
    new-instance v0, Ll2/N;

    .line 128
    .line 129
    invoke-direct {v0, p0}, Ll2/N;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 133
    .line 134
    .line 135
    :cond_3
    if-eqz p2, :cond_4

    .line 136
    .line 137
    new-instance p1, Ll2/O;

    .line 138
    .line 139
    invoke-direct {p1, p0, p2}, Ll2/O;-><init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Landroid/view/View;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p2, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 143
    .line 144
    .line 145
    :cond_4
    return-void
.end method
