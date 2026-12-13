.class public final Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;
.super LZ4/m;
.source "StatisticsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$b;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$d;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$e;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$f;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$g;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$h;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$i;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$k;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$l;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$m;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$n;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$o;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$p;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$q;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$r;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;,
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ea\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0015\u0018\u00002\u00020\u0001:\u0014nopqrstuvwRZ_dhkxyz{B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\u0008\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f2\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u000c2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\'\u0010\u001c\u001a\u00020\u000c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u000c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u001f\u0010\"\u001a\u00020\u000c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\"\u0010!J\u0017\u0010#\u001a\u00020\u000c2\u0006\u0010\u0015\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008#\u0010\u000eJ_\u00103\u001a\u00020\u000c*\u00020$2\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020&\u0012\u0008\u0012\u00060\'R\u00020\u00000%2\u000c\u0010+\u001a\u0008\u0012\u0004\u0012\u00020*0)2\u000c\u0010,\u001a\u0008\u0012\u0004\u0012\u00020&0\u00042\n\u0010/\u001a\u00060-R\u00020.2\n\u00102\u001a\u000600R\u000201H\u0002\u00a2\u0006\u0004\u00083\u00104J_\u00107\u001a\u00020\u000c*\u0002052\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u000206\u0012\u0008\u0012\u00060\'R\u00020\u00000%2\u000c\u0010+\u001a\u0008\u0012\u0004\u0012\u00020*0)2\u000c\u0010,\u001a\u0008\u0012\u0004\u0012\u0002060\u00042\n\u0010/\u001a\u00060-R\u00020.2\n\u00102\u001a\u000600R\u000201H\u0002\u00a2\u0006\u0004\u00087\u00108J%\u0010<\u001a\u00020\u000c*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030:092\u0006\u0010;\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008<\u0010=J%\u0010>\u001a\u00020\u000c*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030:092\u0006\u0010;\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008>\u0010=J%\u0010?\u001a\u00020\u000c*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030:092\u0006\u0010;\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008?\u0010=J%\u0010@\u001a\u00020\u000c*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030:092\u0006\u0010;\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008@\u0010=J-\u0010G\u001a\u0004\u0018\u00010\n2\u0006\u0010B\u001a\u00020A2\u0008\u0010D\u001a\u0004\u0018\u00010C2\u0008\u0010F\u001a\u0004\u0018\u00010EH\u0016\u00a2\u0006\u0004\u0008G\u0010HJ!\u0010J\u001a\u00020\u000c2\u0006\u0010I\u001a\u00020\n2\u0008\u0010F\u001a\u0004\u0018\u00010EH\u0016\u00a2\u0006\u0004\u0008J\u0010KJ\u000f\u0010M\u001a\u00020LH\u0016\u00a2\u0006\u0004\u0008M\u0010NJ\u000f\u0010O\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008O\u0010\u0003J\u000f\u0010P\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008P\u0010\u0003R\u001b\u0010V\u001a\u00020Q8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008R\u0010S\u001a\u0004\u0008T\u0010UR\'\u0010]\u001a\u000e\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020Y0W8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008Z\u0010S\u001a\u0004\u0008[\u0010\\R\u001b\u0010b\u001a\u00020^8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008_\u0010S\u001a\u0004\u0008`\u0010aR\u0016\u0010f\u001a\u00020c8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR\u0016\u0010j\u001a\u00020g8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008h\u0010iR\u0018\u0010m\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008k\u0010l\u00a8\u0006|"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;",
        "LZ4/m;",
        "<init>",
        "()V",
        "LC5/b;",
        "LV2/m$j;",
        "configurationHolder",
        "LN4/Q;",
        "e0",
        "(LC5/b;)LN4/Q;",
        "Landroid/view/View;",
        "option",
        "Le7/E;",
        "h0",
        "(Landroid/view/View;)V",
        "Landroid/widget/ImageView;",
        "datePeriodOption",
        "f0",
        "(Landroid/widget/ImageView;LC5/b;)V",
        "Lcom/adguard/android/storage/DatePeriod;",
        "selectedDatePeriod",
        "sourceView",
        "m0",
        "(Lcom/adguard/android/storage/DatePeriod;Landroid/view/View;)V",
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;",
        "entityType",
        "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;",
        "selectedNetworkType",
        "n0",
        "(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Landroid/view/View;)V",
        "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;",
        "selectedStatisticsSortedBy",
        "k0",
        "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Landroid/view/View;)V",
        "l0",
        "j0",
        "Lcom/adguard/android/ui/view/ConstructTTTS;",
        "",
        "LF2/g;",
        "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$e;",
        "itemsWithChartConfiguration",
        "LC5/a;",
        "",
        "openedHolder",
        "selectedHolder",
        "LN4/P$b;",
        "LN4/P;",
        "adapterAssistant",
        "LN4/e0$a;",
        "LN4/e0;",
        "viewHolderAssistant",
        "d0",
        "(Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V",
        "Lcom/adguard/android/ui/view/ConstructTTS;",
        "LF2/f;",
        "c0",
        "(Lcom/adguard/android/ui/view/ConstructTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V",
        "",
        "LN4/S;",
        "configuration",
        "X",
        "(Ljava/util/List;LV2/m$j;)V",
        "U",
        "W",
        "V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "view",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "Lz/e;",
        "Y",
        "()Lz/e;",
        "onResume",
        "onDestroyView",
        "LV2/m;",
        "k",
        "Le7/g;",
        "b0",
        "()LV2/m;",
        "vm",
        "Lx5/n;",
        "",
        "LE5/b;",
        "l",
        "Z",
        "()Lx5/n;",
        "iconCache",
        "LF5/f;",
        "m",
        "a0",
        "()LF5/f;",
        "localization",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "n",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recycler",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "o",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "progress",
        "p",
        "LN4/Q;",
        "recyclerAssistant",
        "a",
        "b",
        "c",
        "d",
        "e",
        "f",
        "g",
        "h",
        "i",
        "j",
        "q",
        "r",
        "s",
        "t",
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
.field public final k:Le7/g;

.field public final l:Le7/g;

.field public final m:Le7/g;

.field public n:Landroidx/recyclerview/widget/RecyclerView;

.field public o:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public p:LN4/Q;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LZ4/m;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$H;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$H;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$I;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$I;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$J;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$J;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LV2/m;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$K;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$K;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$L;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$L;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->k:Le7/g;

    .line 47
    .line 48
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 49
    .line 50
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$F;

    .line 51
    .line 52
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$F;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->l:Le7/g;

    .line 60
    .line 61
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$G;

    .line 62
    .line 63
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$G;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->m:Le7/g;

    .line 71
    .line 72
    return-void
.end method

.method public static final synthetic A(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Ljava/util/List;LV2/m$j;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->V(Ljava/util/List;LV2/m$j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Ljava/util/List;LV2/m$j;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->W(Ljava/util/List;LV2/m$j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Ljava/util/List;LV2/m$j;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->X(Ljava/util/List;LV2/m$j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)Lx5/n;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->Z()Lx5/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)LF5/f;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->a0()LF5/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->p:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)LV2/m;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->b0()LV2/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/view/ConstructTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->c0(Lcom/adguard/android/ui/view/ConstructTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->d0(Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->p:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LC5/b;)LN4/Q;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->e0(LC5/b;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Landroid/widget/ImageView;LC5/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->f0(Landroid/widget/ImageView;LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic P(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->h0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Q(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->j0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic R(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->k0(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic S(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->l0(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic T(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->n0(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final Z()Lx5/n;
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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->l:Le7/g;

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

.method private final a0()LF5/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LF5/f;

    .line 8
    .line 9
    return-object v0
.end method

.method private final d0(Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/view/ConstructTTTS;",
            "Ljava/util/Map<",
            "LF2/g;",
            "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$e;",
            ">;",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "LC5/b<",
            "LF2/g;",
            ">;",
            "LN4/P$b;",
            "LN4/e0$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p4}, LC5/b;->a()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LF2/g;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/adguard/android/ui/view/ConstructTTTS;->setItemSelectedQuietly(LF2/g;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$w;

    .line 11
    .line 12
    move-object v1, v0

    .line 13
    move-object v2, p4

    .line 14
    move-object v3, p3

    .line 15
    move-object v4, p5

    .line 16
    move-object v5, p6

    .line 17
    move-object v6, p2

    .line 18
    move-object v7, p0

    .line 19
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$w;-><init>(LC5/b;LC5/a;LN4/P$b;LN4/e0$a;Ljava/util/Map;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lcom/adguard/android/ui/view/ConstructTTTS;->setOnItemSelectedListener(Lkotlin/jvm/functions/Function1;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private final e0(LC5/b;)LN4/Q;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LV2/m$j;",
            ">;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const-string v0, "recycler"

    .line 7
    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    move-object v0, v1

    .line 12
    :cond_0
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$y;

    .line 13
    .line 14
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$y;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-static {v0, v1, v2, p1, v1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public static final g0(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$j;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$configuration"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LV2/m$j;->m()Lcom/adguard/android/storage/DatePeriod;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->m0(Lcom/adguard/android/storage/DatePeriod;Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static final i0(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "$popup"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LL4/b;->show()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic x(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$j;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->g0(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$j;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->i0(LL4/b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic z(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Ljava/util/List;LV2/m$j;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->U(Ljava/util/List;LV2/m$j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final U(Ljava/util/List;LV2/m$j;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;",
            "LV2/m$j;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$q;

    .line 2
    .line 3
    invoke-virtual {p2}, LV2/m$j;->s()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, p0, v1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$q;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2}, LV2/m$j;->b()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/util/List;

    .line 22
    .line 23
    const/16 v1, 0xa

    .line 24
    .line 25
    if-eqz v0, :cond_3

    .line 26
    .line 27
    new-instance v2, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-static {v0, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_2

    .line 45
    .line 46
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    check-cast v3, LW2/b;

    .line 51
    .line 52
    invoke-virtual {p2}, LV2/m$j;->a()Ljava/util/Map;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v3}, LW2/b;->d()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    check-cast v4, Ljava/util/List;

    .line 65
    .line 66
    if-eqz v4, :cond_0

    .line 67
    .line 68
    new-instance v5, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-static {v4, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_1

    .line 86
    .line 87
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    check-cast v6, LW2/e;

    .line 92
    .line 93
    new-instance v7, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$l;

    .line 94
    .line 95
    invoke-direct {v7, p0, v6}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$l;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LW2/e;)V

    .line 96
    .line 97
    .line 98
    invoke-interface {v5, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_0
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    :cond_1
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;

    .line 107
    .line 108
    new-instance v6, LC5/a;

    .line 109
    .line 110
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-direct {v6, v7}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-direct {v4, p0, v3, v5, v6}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LW2/b;Ljava/util/List;LC5/a;)V

    .line 116
    .line 117
    .line 118
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_2
    invoke-interface {p1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2}, LV2/m$j;->q()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_4

    .line 130
    .line 131
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$o;

    .line 132
    .line 133
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$o;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 134
    .line 135
    .line 136
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_3
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$b;

    .line 141
    .line 142
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 143
    .line 144
    .line 145
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    :cond_4
    :goto_2
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$r;

    .line 149
    .line 150
    invoke-virtual {p2}, LV2/m$j;->t()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-direct {v0, p0, v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$r;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    .line 155
    .line 156
    .line 157
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    invoke-virtual {p2}, LV2/m$j;->l()Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-static {v0}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    check-cast v0, Ljava/util/List;

    .line 169
    .line 170
    if-eqz v0, :cond_6

    .line 171
    .line 172
    new-instance v2, Ljava/util/ArrayList;

    .line 173
    .line 174
    invoke-static {v0, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 179
    .line 180
    .line 181
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    if-eqz v1, :cond_5

    .line 190
    .line 191
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    check-cast v1, LW2/e;

    .line 196
    .line 197
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$g;

    .line 198
    .line 199
    invoke-direct {v3, p0, v1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LW2/e;)V

    .line 200
    .line 201
    .line 202
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_5
    invoke-interface {p1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 207
    .line 208
    .line 209
    invoke-virtual {p2}, LV2/m$j;->r()Z

    .line 210
    .line 211
    .line 212
    move-result p2

    .line 213
    if-eqz p2, :cond_7

    .line 214
    .line 215
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$p;

    .line 216
    .line 217
    invoke-direct {p2, p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$p;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 218
    .line 219
    .line 220
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    goto :goto_4

    .line 224
    :cond_6
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$h;

    .line 225
    .line 226
    invoke-direct {p2, p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$h;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 227
    .line 228
    .line 229
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    :cond_7
    :goto_4
    return-void
.end method

.method public final V(Ljava/util/List;LV2/m$j;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;",
            "LV2/m$j;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c;

    .line 10
    .line 11
    invoke-virtual {p2}, LV2/m$j;->c()D

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    invoke-direct {v0, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;D)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final W(Ljava/util/List;LV2/m$j;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;",
            "LV2/m$j;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->Dns:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 4
    .line 5
    invoke-virtual {p2}, LV2/m$j;->o()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-direct {v0, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j;

    .line 16
    .line 17
    invoke-virtual {p2}, LV2/m$j;->f()LV2/m$d;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual {p2}, LV2/m$j;->g()LV2/m$e;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    invoke-virtual {p2}, LV2/m$j;->m()Lcom/adguard/android/storage/DatePeriod;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    new-instance v8, LC5/a;

    .line 30
    .line 31
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-direct {v8, v1}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    new-instance v9, LC5/b;

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    const/4 v10, 0x1

    .line 40
    invoke-direct {v9, v2, v10, v2}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 41
    .line 42
    .line 43
    move-object v3, v0

    .line 44
    move-object v4, p0

    .line 45
    invoke-direct/range {v3 .. v9}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$j;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$d;LV2/m$e;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$k;

    .line 52
    .line 53
    invoke-virtual {p2}, LV2/m$j;->h()LV2/m$f;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual {p2}, LV2/m$j;->i()LV2/m$g;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {p2}, LV2/m$j;->m()Lcom/adguard/android/storage/DatePeriod;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    new-instance v8, LC5/a;

    .line 66
    .line 67
    invoke-direct {v8, v1}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    new-instance v9, LC5/b;

    .line 71
    .line 72
    invoke-direct {v9, v2, v10, v2}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 73
    .line 74
    .line 75
    move-object v3, v0

    .line 76
    invoke-direct/range {v3 .. v9}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$k;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$f;LV2/m$g;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public final X(Ljava/util/List;LV2/m$j;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;",
            "LV2/m$j;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;

    .line 2
    .line 3
    sget-object v1, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->Requests:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 4
    .line 5
    invoke-virtual {p2}, LV2/m$j;->p()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-direct {v0, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    new-instance v7, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$n;

    .line 16
    .line 17
    invoke-virtual {p2}, LV2/m$j;->j()LV2/m$h;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p2}, LV2/m$j;->k()LV2/m$i;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {p2}, LV2/m$j;->m()Lcom/adguard/android/storage/DatePeriod;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    new-instance v5, LC5/a;

    .line 30
    .line 31
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-direct {v5, v8}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    new-instance v6, LC5/b;

    .line 37
    .line 38
    const/4 v9, 0x0

    .line 39
    const/4 v10, 0x1

    .line 40
    invoke-direct {v6, v9, v10, v9}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 41
    .line 42
    .line 43
    move-object v0, v7

    .line 44
    move-object v1, p0

    .line 45
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$n;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$h;LV2/m$i;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$m;

    .line 52
    .line 53
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$m;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;

    .line 60
    .line 61
    sget-object v1, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;->DataUsage:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 62
    .line 63
    invoke-virtual {p2}, LV2/m$j;->n()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-direct {v0, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$s;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 68
    .line 69
    .line 70
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    new-instance v7, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$i;

    .line 74
    .line 75
    invoke-virtual {p2}, LV2/m$j;->d()LV2/m$b;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {p2}, LV2/m$j;->e()LV2/m$c;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-virtual {p2}, LV2/m$j;->m()Lcom/adguard/android/storage/DatePeriod;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    new-instance v5, LC5/a;

    .line 88
    .line 89
    invoke-direct {v5, v8}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    new-instance v6, LC5/b;

    .line 93
    .line 94
    invoke-direct {v6, v9, v10, v9}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 95
    .line 96
    .line 97
    move-object v0, v7

    .line 98
    move-object v1, p0

    .line 99
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$i;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$b;LV2/m$c;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V

    .line 100
    .line 101
    .line 102
    invoke-interface {p1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public Y()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->StatisticsScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b0()LV2/m;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->k:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LV2/m;

    .line 8
    .line 9
    return-object v0
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->Y()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final c0(Lcom/adguard/android/ui/view/ConstructTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/view/ConstructTTS;",
            "Ljava/util/Map<",
            "LF2/f;",
            "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$e;",
            ">;",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "LC5/b<",
            "LF2/f;",
            ">;",
            "LN4/P$b;",
            "LN4/e0$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p4}, LC5/b;->a()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LF2/f;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/adguard/android/ui/view/ConstructTTS;->setItemSelectedQuietly(LF2/f;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$x;

    .line 11
    .line 12
    move-object v1, v0

    .line 13
    move-object v2, p4

    .line 14
    move-object v3, p3

    .line 15
    move-object v4, p5

    .line 16
    move-object v5, p6

    .line 17
    move-object v6, p2

    .line 18
    move-object v7, p0

    .line 19
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$x;-><init>(LC5/b;LC5/a;LN4/P$b;LN4/e0$a;Ljava/util/Map;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lcom/adguard/android/ui/view/ConstructTTS;->setOnItemSelectedListener(Lkotlin/jvm/functions/Function1;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final f0(Landroid/widget/ImageView;LC5/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/ImageView;",
            "LC5/b<",
            "LV2/m$j;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LC5/b;->a()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    check-cast p2, LV2/m$j;

    .line 6
    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p2}, LV2/m$j;->m()Lcom/adguard/android/storage/DatePeriod;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lm2/a;->a(Lcom/adguard/android/storage/DatePeriod;)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Ll2/v0;

    .line 22
    .line 23
    invoke-direct {v0, p0, p2}, Ll2/v0;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LV2/m$j;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final h0(Landroid/view/View;)V
    .locals 2

    .line 1
    sget v0, Le/h;->u:I

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$z;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$z;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0, v1}, LL4/f;->a(Landroid/view/View;ILkotlin/jvm/functions/Function1;)LL4/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ll2/w0;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Ll2/w0;-><init>(LL4/b;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final j0(Landroid/view/View;)V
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
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$A;

    .line 9
    .line 10
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$A;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Clear all statistics"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p1

    .line 19
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final k0(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Landroid/view/View;)V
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
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$B;

    .line 9
    .line 10
    invoke-direct {v4, p1, p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$B;-><init>(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Select the app statistic for applications on the main statistics screen"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p2

    .line 19
    invoke-static/range {v0 .. v6}, LC4/l;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final l0(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Landroid/view/View;)V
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
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$C;

    .line 9
    .line 10
    invoke-direct {v4, p1, p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$C;-><init>(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Select the app statistic for companies on the main statistics screen"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p2

    .line 19
    invoke-static/range {v0 .. v6}, LC4/l;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final m0(Lcom/adguard/android/storage/DatePeriod;Landroid/view/View;)V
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
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$D;

    .line 9
    .line 10
    invoke-direct {v4, p1, p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$D;-><init>(Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Select the date period on the Statistics fragment"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p2

    .line 19
    invoke-static/range {v0 .. v6}, LC4/l;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final n0(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Landroid/view/View;)V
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
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, "Select the network type for the entity type \'"

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v2, "\'"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E;

    .line 31
    .line 32
    invoke-direct {v4, p2, p1, p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E;-><init>(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V

    .line 33
    .line 34
    .line 35
    const/4 v5, 0x4

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v2, 0x0

    .line 38
    move-object v3, p3

    .line 39
    invoke-static/range {v0 .. v6}, LC4/l;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 40
    .line 41
    .line 42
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
    sget p3, Le/g;->e2:I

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->p:LN4/Q;

    .line 6
    .line 7
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->b0()LV2/m;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LV2/m;->u()V

    .line 9
    .line 10
    .line 11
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
    invoke-super {p0, p1, p2}, LZ4/m;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    sget p2, Le/f;->U7:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    const-string v0, "findViewById(...)"

    .line 16
    .line 17
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 21
    .line 22
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->n:Landroidx/recyclerview/widget/RecyclerView;

    .line 23
    .line 24
    sget p2, Le/f;->x7:I

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 34
    .line 35
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 36
    .line 37
    sget p2, Le/f;->i7:I

    .line 38
    .line 39
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    check-cast p2, Landroid/widget/ImageView;

    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    invoke-virtual {p2, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 47
    .line 48
    .line 49
    sget v1, Le/f;->J2:I

    .line 50
    .line 51
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Landroid/widget/ImageView;

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 58
    .line 59
    .line 60
    sget v0, Le/f;->m2:I

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->b0()LV2/m;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0}, LV2/m;->l()Lg5/l;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    const-string v3, "getViewLifecycleOwner(...)"

    .line 81
    .line 82
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;

    .line 86
    .line 87
    invoke-direct {v3, p0, v1, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;-><init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/widget/ImageView;)V

    .line 88
    .line 89
    .line 90
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$v;

    .line 91
    .line 92
    invoke-direct {p2, v3}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$v;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v2, p2}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 96
    .line 97
    .line 98
    sget-object p2, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 99
    .line 100
    sget v0, Le/f;->l2:I

    .line 101
    .line 102
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-static {p2, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    sget v1, Le/f;->V5:I

    .line 119
    .line 120
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    sget v2, Le/f;->z9:I

    .line 125
    .line 126
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    filled-new-array {v1, v2}, [Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-static {p2, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    invoke-static {p2}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    invoke-virtual {p1, v0, p2}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->b0()LV2/m;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    const/4 p2, 0x0

    .line 154
    const/4 v0, 0x1

    .line 155
    invoke-static {p0, p1, p2, v0, p2}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    return-void
.end method
