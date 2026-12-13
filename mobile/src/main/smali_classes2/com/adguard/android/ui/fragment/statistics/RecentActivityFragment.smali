.class public final Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;
.super LP1/j;
.source "RecentActivityFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$a;,
        Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b;,
        Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00bf\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007*\u0001f\u0018\u0000 r2\u00020\u0001:\u0003stuB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0014J%\u0010\u001b\u001a\u00020\u001a2\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\'\u0010#\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0019\u0010)\u001a\u0004\u0018\u00010\u00062\u0006\u0010(\u001a\u00020%H\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u0011\u0010.\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0004\u0008.\u0010\u0010J\u001b\u00101\u001a\u00020\u0006*\u00020/2\u0006\u00100\u001a\u00020%H\u0002\u00a2\u0006\u0004\u00081\u00102J-\u00109\u001a\u0004\u0018\u00010\u000b2\u0006\u00104\u001a\u0002032\u0008\u00106\u001a\u0004\u0018\u0001052\u0008\u00108\u001a\u0004\u0018\u000107H\u0016\u00a2\u0006\u0004\u00089\u0010:J!\u0010;\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u000b2\u0008\u00108\u001a\u0004\u0018\u000107H\u0016\u00a2\u0006\u0004\u0008;\u0010<J\u000f\u0010=\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008=\u0010\u0003J\u000f\u0010>\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008>\u0010\u0003J\u000f\u0010?\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008?\u0010\u0003J\u000f\u0010@\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010B\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008B\u0010\u0003J\u000f\u0010C\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008C\u0010\u0003R\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008E\u0010F\u001a\u0004\u0008G\u0010HR\'\u0010O\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020K0J8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008L\u0010F\u001a\u0004\u0008M\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008V\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Y\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\\\u0010ZR\u0018\u0010`\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008^\u0010_R\u001c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008a\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008@\u0010dR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008g\u0010hR\"\u0010n\u001a\u0010\u0012\u000c\u0012\n k*\u0004\u0018\u00010%0%0j8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008l\u0010mR\u0014\u0010q\u001a\u00020o8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010p\u00a8\u0006v"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "Landroid/widget/ImageView;",
        "option",
        "Le7/E;",
        "h0",
        "(Landroid/widget/ImageView;)V",
        "Landroid/app/Activity;",
        "activity",
        "Landroid/view/View;",
        "sourceView",
        "l0",
        "(Landroid/app/Activity;Landroid/view/View;)V",
        "m0",
        "()Le7/E;",
        "LV2/l$g;",
        "configuration",
        "d0",
        "(LV2/l$g;)V",
        "c0",
        "LC5/c;",
        "configurationHolder",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "LN4/Q;",
        "j0",
        "(LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;",
        "view",
        "LV2/l$j;",
        "viewState",
        "",
        "highContrastTheme",
        "k0",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LV2/l$j;Z)V",
        "",
        "b0",
        "()Ljava/lang/String;",
        "searchValue",
        "e0",
        "(Ljava/lang/String;)Le7/E;",
        "Landroid/os/Parcelable;",
        "a0",
        "()Landroid/os/Parcelable;",
        "f0",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "text",
        "g0",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/lang/String;)V",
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
        "onStart",
        "onResume",
        "onDestroyView",
        "v",
        "()Z",
        "y",
        "onPause",
        "LV2/l;",
        "m",
        "Le7/g;",
        "Y",
        "()LV2/l;",
        "vm",
        "Lx5/n;",
        "LE5/b;",
        "n",
        "X",
        "()Lx5/n;",
        "iconCache",
        "o",
        "LN4/Q;",
        "recyclerAssistant",
        "p",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "q",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "progress",
        "r",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "search",
        "s",
        "collapsedSearchView",
        "t",
        "Landroid/widget/ImageView;",
        "filterButton",
        "u",
        "LC5/c;",
        "Lb5/b;",
        "Lb5/b;",
        "exportProgress",
        "com/adguard/android/ui/fragment/statistics/RecentActivityFragment$h",
        "w",
        "Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$h;",
        "searchListener",
        "Landroidx/activity/result/ActivityResultLauncher;",
        "kotlin.jvm.PlatformType",
        "x",
        "Landroidx/activity/result/ActivityResultLauncher;",
        "createDocumentLauncher",
        "Lg5/q;",
        "Lg5/q;",
        "softInputModeAssistant",
        "z",
        "a",
        "b",
        "c",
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
.field public static final A:Ljava/text/SimpleDateFormat;

.field public static final z:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$a;


# instance fields
.field public final m:Le7/g;

.field public final n:Le7/g;

.field public o:LN4/Q;

.field public p:Landroidx/recyclerview/widget/RecyclerView;

.field public q:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public t:Landroid/widget/ImageView;

.field public u:LC5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/c<",
            "LV2/l$g;",
            ">;"
        }
    .end annotation
.end field

.field public v:Lb5/b;

.field public final w:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$h;

.field public final x:Landroidx/activity/result/ActivityResultLauncher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/ActivityResultLauncher<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final y:Lg5/q;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->z:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$a;

    .line 8
    .line 9
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 10
    .line 11
    const-string v1, "HH:mm:ss"

    .line 12
    .line 13
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 14
    .line 15
    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->A:Ljava/text/SimpleDateFormat;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$m;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$m;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$n;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$n;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$o;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$o;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LV2/l;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$p;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$p;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$q;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$q;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->m:Le7/g;

    .line 47
    .line 48
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 49
    .line 50
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$l;

    .line 51
    .line 52
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$l;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->n:Le7/g;

    .line 60
    .line 61
    new-instance v0, LC5/c;

    .line 62
    .line 63
    const/4 v2, 0x1

    .line 64
    invoke-direct {v0, v1, v2, v1}, LC5/c;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 65
    .line 66
    .line 67
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->u:LC5/c;

    .line 68
    .line 69
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$h;

    .line 70
    .line 71
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$h;-><init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)V

    .line 72
    .line 73
    .line 74
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->w:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$h;

    .line 75
    .line 76
    new-instance v0, Landroidx/activity/result/contract/ActivityResultContracts$CreateDocument;

    .line 77
    .line 78
    sget-object v1, LB5/b;->Application_Zip:LB5/b;

    .line 79
    .line 80
    invoke-virtual {v1}, LB5/b;->getMime()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-direct {v0, v1}, Landroidx/activity/result/contract/ActivityResultContracts$CreateDocument;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    new-instance v1, Ll2/Y;

    .line 88
    .line 89
    invoke-direct {v1, p0}, Ll2/Y;-><init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v0, v1}, Landroidx/fragment/app/Fragment;->registerForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    const-string v1, "registerForActivityResult(...)"

    .line 97
    .line 98
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->x:Landroidx/activity/result/ActivityResultLauncher;

    .line 102
    .line 103
    new-instance v0, Lg5/q;

    .line 104
    .line 105
    invoke-direct {v0, p0}, Lg5/q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 106
    .line 107
    .line 108
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->y:Lg5/q;

    .line 109
    .line 110
    return-void
.end method

.method public static synthetic B(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->i0(LL4/b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->Z(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/net/Uri;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->W(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/net/Uri;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)LC5/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->u:LC5/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Lx5/n;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->X()Lx5/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->p:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic K()Ljava/text/SimpleDateFormat;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->A:Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)LV2/l;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->Y()LV2/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->b0()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LV2/l$g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->c0(LV2/l$g;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic P(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LV2/l$g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->d0(LV2/l$g;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Q(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Ljava/lang/String;)Le7/E;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->e0(Ljava/lang/String;)Le7/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic R(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic S(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->j0(LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic T(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LV2/l$j;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->k0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LV2/l$j;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic U(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/app/Activity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->l0(Landroid/app/Activity;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic V(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Le7/E;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->m0()Le7/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final W(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/net/Uri;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->Y()LV2/l;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0, p1}, LV2/l;->T(Landroid/net/Uri;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method private final X()Lx5/n;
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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->n:Le7/g;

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

.method public static final Z(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p1, Le/f;->v0:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x2

    .line 10
    invoke-static {p0, p1, v0, v1, v0}, LZ4/k;->p(LZ4/k;ILandroid/os/Bundle;ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private final h0(Landroid/widget/ImageView;)V
    .locals 2

    .line 1
    sget v0, Le/h;->q:I

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$i;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$i;-><init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/widget/ImageView;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0, v1}, LL4/f;->a(Landroid/view/View;ILkotlin/jvm/functions/Function1;)LL4/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ll2/a0;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Ll2/a0;-><init>(LL4/b;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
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


# virtual methods
.method public final Y()LV2/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LV2/l;

    .line 8
    .line 9
    return-object v0
.end method

.method public final a0()Landroid/os/Parcelable;
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getPreviousBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const-string v1, "recent_list_state"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroidx/lifecycle/SavedStateHandle;->remove(Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/os/Parcelable;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    return-object v0
.end method

.method public final b0()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getPreviousBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const-string v1, "search query"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroidx/lifecycle/SavedStateHandle;->remove(Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/String;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    return-object v0
.end method

.method public final c0(LV2/l$g;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, LV2/l$g;->d()LV2/l$h;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p1, LV2/l$h$c;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->v:Lb5/b;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    move-object v2, p1

    .line 15
    check-cast v2, LV2/l$h$c;

    .line 16
    .line 17
    invoke-virtual {v2}, LV2/l$h$c;->a()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v0, v2}, Lb5/b;->f(I)V

    .line 22
    .line 23
    .line 24
    sget-object v0, Le7/E;->a:Le7/E;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v0, v1

    .line 28
    :goto_0
    if-nez v0, :cond_b

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance v2, La5/i;

    .line 41
    .line 42
    invoke-direct {v2, v0}, La5/i;-><init>(Landroid/view/View;)V

    .line 43
    .line 44
    .line 45
    sget v0, Le/l;->xv:I

    .line 46
    .line 47
    invoke-virtual {v2, v0}, La5/b;->r(I)La5/b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, La5/i;

    .line 52
    .line 53
    invoke-virtual {v0}, La5/b;->j()Lb5/c;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Lb5/b;

    .line 58
    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    check-cast p1, LV2/l$h$c;

    .line 62
    .line 63
    invoke-virtual {p1}, LV2/l$h$c;->a()I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    invoke-virtual {v0, p1}, Lb5/b;->e(I)V

    .line 68
    .line 69
    .line 70
    move-object v1, v0

    .line 71
    :cond_2
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->v:Lb5/b;

    .line 72
    .line 73
    goto/16 :goto_1

    .line 74
    .line 75
    :cond_3
    instance-of v0, p1, LV2/l$h$d;

    .line 76
    .line 77
    if-eqz v0, :cond_6

    .line 78
    .line 79
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->v:Lb5/b;

    .line 80
    .line 81
    if-eqz v0, :cond_4

    .line 82
    .line 83
    invoke-virtual {v0}, Lb5/c;->a()V

    .line 84
    .line 85
    .line 86
    :cond_4
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->v:Lb5/b;

    .line 87
    .line 88
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    if-eqz v0, :cond_5

    .line 93
    .line 94
    new-instance v1, La5/h;

    .line 95
    .line 96
    invoke-direct {v1, v0}, La5/h;-><init>(Landroid/view/View;)V

    .line 97
    .line 98
    .line 99
    sget v2, Le/l;->yv:I

    .line 100
    .line 101
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$f;

    .line 102
    .line 103
    invoke-direct {v3, p1, p0, v0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$f;-><init>(LV2/l$h;Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/view/View;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, v2, v3}, La5/e;->D(ILkotlin/jvm/functions/Function1;)La5/e;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, La5/h;

    .line 111
    .line 112
    sget v3, Le/l;->Av:I

    .line 113
    .line 114
    move-object v2, p1

    .line 115
    check-cast v2, LV2/l$h$d;

    .line 116
    .line 117
    invoke-virtual {v2}, LV2/l$h$d;->a()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    const/4 v6, 0x4

    .line 126
    const/4 v7, 0x0

    .line 127
    const/4 v5, 0x0

    .line 128
    move-object v2, p0

    .line 129
    invoke-static/range {v2 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$g;

    .line 134
    .line 135
    invoke-direct {v3, p1, p0, v0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$g;-><init>(LV2/l$h;Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Landroid/view/View;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1, v2, v3}, La5/b;->u(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)La5/b;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    check-cast p1, La5/h;

    .line 143
    .line 144
    const/16 v0, 0x1388

    .line 145
    .line 146
    invoke-virtual {p1, v0}, La5/b;->k(I)La5/b;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    check-cast p1, La5/h;

    .line 151
    .line 152
    invoke-virtual {p1}, La5/b;->y()V

    .line 153
    .line 154
    .line 155
    :cond_5
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->Y()LV2/l;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {p1}, LV2/l;->N()V

    .line 160
    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_6
    sget-object v0, LV2/l$h$a;->a:LV2/l$h$a;

    .line 164
    .line 165
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-eqz v0, :cond_9

    .line 170
    .line 171
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->v:Lb5/b;

    .line 172
    .line 173
    if-eqz p1, :cond_7

    .line 174
    .line 175
    invoke-virtual {p1}, Lb5/c;->a()V

    .line 176
    .line 177
    .line 178
    :cond_7
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->v:Lb5/b;

    .line 179
    .line 180
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    if-eqz p1, :cond_8

    .line 185
    .line 186
    new-instance v0, La5/h;

    .line 187
    .line 188
    invoke-direct {v0, p1}, La5/h;-><init>(Landroid/view/View;)V

    .line 189
    .line 190
    .line 191
    sget p1, Le/l;->wv:I

    .line 192
    .line 193
    invoke-virtual {v0, p1}, La5/b;->r(I)La5/b;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    check-cast p1, La5/h;

    .line 198
    .line 199
    invoke-virtual {p1}, La5/b;->y()V

    .line 200
    .line 201
    .line 202
    :cond_8
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->Y()LV2/l;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-virtual {p1}, LV2/l;->N()V

    .line 207
    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_9
    sget-object v0, LV2/l$h$b;->a:LV2/l$h$b;

    .line 211
    .line 212
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    if-eqz p1, :cond_b

    .line 217
    .line 218
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->v:Lb5/b;

    .line 219
    .line 220
    if-eqz p1, :cond_a

    .line 221
    .line 222
    invoke-virtual {p1}, Lb5/c;->a()V

    .line 223
    .line 224
    .line 225
    :cond_a
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->v:Lb5/b;

    .line 226
    .line 227
    :cond_b
    :goto_1
    return-void
.end method

.method public final d0(LV2/l$g;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->t:Landroid/widget/ImageView;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, LV2/l$g;->e()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    sget p1, Le/e;->v1:I

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget p1, Le/e;->u1:I

    .line 15
    .line 16
    :goto_0
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public final e0(Ljava/lang/String;)Le7/E;
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getPreviousBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const-string v1, "search query"

    .line 20
    .line 21
    invoke-virtual {v0, v1, p1}, Landroidx/lifecycle/SavedStateHandle;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    sget-object p1, Le7/E;->a:Le7/E;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    :goto_0
    return-object p1
.end method

.method public final f0()Le7/E;
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getPreviousBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    sget v2, Le/f;->m2:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 32
    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->o()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v1, 0x0

    .line 41
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const-string v2, "is_collapsing_view_collapsed"

    .line 46
    .line 47
    invoke-virtual {v0, v2, v1}, Landroidx/lifecycle/SavedStateHandle;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    sget-object v0, Le7/E;->a:Le7/E;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/4 v0, 0x0

    .line 54
    :goto_1
    return-object v0
.end method

.method public final g0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->w:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$h;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->w(Landroid/text/TextWatcher;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->w:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$h;

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->k(Landroid/text/TextWatcher;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final j0(LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/c<",
            "LV2/l$g;",
            ">;",
            "Landroidx/recyclerview/widget/RecyclerView;",
            ")",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$j;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$j;-><init>(LC5/c;Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)V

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

.method public final k0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LV2/l$j;Z)V
    .locals 0

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-object p3, LV2/l$j;->Default:LV2/l$j;

    .line 5
    .line 6
    if-eq p2, p3, :cond_1

    .line 7
    .line 8
    sget p2, Le/b;->B:I

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->setMiddleTitleColorByAttr(I)V

    .line 11
    .line 12
    .line 13
    sget p2, Le/b;->B:I

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->setMiddleSummaryColorByAttr(I)V

    .line 16
    .line 17
    .line 18
    sget p2, Le/b;->B:I

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->setEndTitleColorByAttr(I)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    sget p2, Le/b;->r:I

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->setMiddleTitleColorByAttr(I)V

    .line 27
    .line 28
    .line 29
    sget p2, Le/b;->t:I

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->setMiddleSummaryColorByAttr(I)V

    .line 32
    .line 33
    .line 34
    sget p2, Le/b;->t:I

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;->setEndTitleColorByAttr(I)V

    .line 37
    .line 38
    .line 39
    :goto_0
    return-void
.end method

.method public final l0(Landroid/app/Activity;Landroid/view/View;)V
    .locals 7

    .line 1
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$k;

    .line 2
    .line 3
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$k;-><init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)V

    .line 4
    .line 5
    .line 6
    const/4 v5, 0x4

    .line 7
    const/4 v6, 0x0

    .line 8
    const-string v1, "RecentActivity Clear all dialog"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v0, p1

    .line 12
    move-object v3, p2

    .line 13
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final m0()Le7/E;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->x:Landroidx/activity/result/ActivityResultLauncher;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->Y()LV2/l;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, LV2/l;->W()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Landroidx/activity/result/ActivityResultLauncher;->launch(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Le7/E;->a:Le7/E;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    new-instance v1, La5/h;

    .line 24
    .line 25
    invoke-direct {v1, v0}, La5/h;-><init>(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    sget v0, Le/l;->wv:I

    .line 29
    .line 30
    invoke-virtual {v1, v0}, La5/b;->r(I)La5/b;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, La5/h;

    .line 35
    .line 36
    invoke-virtual {v0}, La5/b;->y()V

    .line 37
    .line 38
    .line 39
    sget-object v0, Le7/E;->a:Le7/E;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v0, 0x0

    .line 43
    :goto_0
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
    sget p3, Le/g;->a2:I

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->v:Lb5/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lb5/c;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->v:Lb5/b;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->o:LN4/Q;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->t:Landroid/widget/ImageView;

    .line 14
    .line 15
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->f0()Le7/E;

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->Y()LV2/l;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v1, 0x0

    .line 30
    :goto_0
    invoke-virtual {v0, v1}, LV2/l;->l0(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onStart()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "search query"

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getPreviousBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroidx/lifecycle/SavedStateHandle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Ljava/lang/String;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    invoke-virtual {v2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    move-object v0, v2

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    if-nez v0, :cond_3

    .line 56
    .line 57
    return-void

    .line 58
    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 59
    .line 60
    if-eqz v1, :cond_4

    .line 61
    .line 62
    invoke-virtual {p0, v1, v0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->g0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_4
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 66
    .line 67
    if-eqz v1, :cond_5

    .line 68
    .line 69
    invoke-virtual {p0, v1, v0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->g0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    :cond_5
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 9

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
    iget-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->y:Lg5/q;

    .line 10
    .line 11
    sget v0, Le/f;->U7:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "findViewById(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 23
    .line 24
    invoke-virtual {p2, v0}, Lg5/q;->A(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    const/4 v0, 0x0

    .line 32
    const-string v1, "search query"

    .line 33
    .line 34
    if-eqz p2, :cond_0

    .line 35
    .line 36
    invoke-virtual {p2}, Landroidx/navigation/NavController;->getPreviousBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    if-eqz p2, :cond_0

    .line 41
    .line 42
    invoke-virtual {p2}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    if-eqz p2, :cond_0

    .line 47
    .line 48
    invoke-virtual {p2, v1}, Landroidx/lifecycle/SavedStateHandle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    check-cast p2, Ljava/lang/String;

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move-object p2, v0

    .line 56
    :goto_0
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    if-eqz v2, :cond_1

    .line 61
    .line 62
    invoke-virtual {v2}, Landroidx/navigation/NavController;->getPreviousBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    if-eqz v2, :cond_1

    .line 67
    .line 68
    invoke-virtual {v2}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    if-eqz v2, :cond_1

    .line 73
    .line 74
    const-string v3, "recent_list_state"

    .line 75
    .line 76
    invoke-virtual {v2, v3}, Landroidx/lifecycle/SavedStateHandle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Landroid/os/Parcelable;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    move-object v2, v0

    .line 84
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    if-eqz v3, :cond_2

    .line 89
    .line 90
    const-string v4, "search query company"

    .line 91
    .line 92
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    if-eqz v3, :cond_2

    .line 97
    .line 98
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    if-eqz v4, :cond_2

    .line 103
    .line 104
    new-instance v5, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 107
    .line 108
    .line 109
    const-string v6, "company:"

    .line 110
    .line 111
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v4, v1, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    if-eqz v3, :cond_4

    .line 129
    .line 130
    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    if-eqz v3, :cond_4

    .line 135
    .line 136
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    if-eqz p2, :cond_3

    .line 141
    .line 142
    invoke-virtual {p2, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    :cond_3
    move-object p2, v3

    .line 146
    :cond_4
    sget v1, Le/f;->U7:I

    .line 147
    .line 148
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    .line 153
    .line 154
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->p:Landroidx/recyclerview/widget/RecyclerView;

    .line 155
    .line 156
    sget v1, Le/f;->x7:I

    .line 157
    .line 158
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 163
    .line 164
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 165
    .line 166
    sget v1, Le/f;->z8:I

    .line 167
    .line 168
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 173
    .line 174
    const/4 v3, 0x0

    .line 175
    invoke-virtual {v1, v3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEnabled(Z)V

    .line 176
    .line 177
    .line 178
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 179
    .line 180
    sget v1, Le/f;->m2:I

    .line 181
    .line 182
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    move-object v4, v1

    .line 187
    check-cast v4, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 188
    .line 189
    sget v1, Le/f;->k2:I

    .line 190
    .line 191
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 196
    .line 197
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 198
    .line 199
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->p:Landroidx/recyclerview/widget/RecyclerView;

    .line 200
    .line 201
    if-eqz v1, :cond_5

    .line 202
    .line 203
    new-instance v3, LN4/N;

    .line 204
    .line 205
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    const-string v6, "getContext(...)"

    .line 210
    .line 211
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    sget v7, Le/b;->z:I

    .line 215
    .line 216
    invoke-static {v5, v7}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 217
    .line 218
    .line 219
    move-result v5

    .line 220
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 221
    .line 222
    .line 223
    move-result-object v7

    .line 224
    invoke-static {v7, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    sget v6, Le/b;->A:I

    .line 228
    .line 229
    invoke-static {v7, v6}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 230
    .line 231
    .line 232
    move-result v6

    .line 233
    new-instance v7, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$d;

    .line 234
    .line 235
    invoke-direct {v7, v4}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$d;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 236
    .line 237
    .line 238
    invoke-direct {v3, v1, v5, v6, v7}, LN4/N;-><init>(Landroidx/recyclerview/widget/RecyclerView;IILt7/a;)V

    .line 239
    .line 240
    .line 241
    :cond_5
    sget v1, Le/f;->J3:I

    .line 242
    .line 243
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    check-cast v1, Landroid/widget/ImageView;

    .line 248
    .line 249
    if-eqz v1, :cond_6

    .line 250
    .line 251
    new-instance v0, Ll2/Z;

    .line 252
    .line 253
    invoke-direct {v0, p0}, Ll2/Z;-><init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 257
    .line 258
    .line 259
    move-object v0, v1

    .line 260
    :cond_6
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->t:Landroid/widget/ImageView;

    .line 261
    .line 262
    sget v0, Le/f;->i7:I

    .line 263
    .line 264
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    check-cast p1, Landroid/widget/ImageView;

    .line 269
    .line 270
    if-eqz p1, :cond_7

    .line 271
    .line 272
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->h0(Landroid/widget/ImageView;)V

    .line 273
    .line 274
    .line 275
    :cond_7
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 276
    .line 277
    if-eqz p1, :cond_8

    .line 278
    .line 279
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->w:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$h;

    .line 280
    .line 281
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->k(Landroid/text/TextWatcher;)V

    .line 282
    .line 283
    .line 284
    :cond_8
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->Y()LV2/l;

    .line 285
    .line 286
    .line 287
    move-result-object p1

    .line 288
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    const-string v1, "getViewLifecycleOwner(...)"

    .line 293
    .line 294
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/extension/j;->a(Landroidx/lifecycle/LifecycleOwner;)LB3/b;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;

    .line 302
    .line 303
    invoke-direct {v1, p0, p2, v2, v4}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;-><init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Ljava/lang/String;Landroid/os/Parcelable;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {p1, v0, v1}, LM5/b;->i(LB3/b;Lkotlin/jvm/functions/Function1;)V

    .line 307
    .line 308
    .line 309
    sget-object v3, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;

    .line 310
    .line 311
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 312
    .line 313
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 314
    .line 315
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 316
    .line 317
    sget v0, Le/f;->v9:I

    .line 318
    .line 319
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    sget v1, Le/f;->V5:I

    .line 324
    .line 325
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    sget v2, Le/f;->j9:I

    .line 330
    .line 331
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 332
    .line 333
    .line 334
    move-result-object v2

    .line 335
    sget v7, Le/f;->z8:I

    .line 336
    .line 337
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 338
    .line 339
    .line 340
    move-result-object v7

    .line 341
    filled-new-array {v0, v1, v2, v7}, [Ljava/lang/Integer;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    invoke-static {p1, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 354
    .line 355
    .line 356
    move-result-object v7

    .line 357
    sget v0, Le/f;->k2:I

    .line 358
    .line 359
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    sget v1, Le/f;->l2:I

    .line 364
    .line 365
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    filled-new-array {v0, v1}, [Ljava/lang/Integer;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    invoke-static {p1, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 378
    .line 379
    .line 380
    move-result-object p1

    .line 381
    invoke-static {p1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 382
    .line 383
    .line 384
    move-result-object v8

    .line 385
    invoke-virtual/range {v3 .. v8}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/util/Map;Ljava/util/Map;)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->Y()LV2/l;

    .line 389
    .line 390
    .line 391
    move-result-object p1

    .line 392
    invoke-virtual {p1, p2}, LV2/l;->l0(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    return-void
.end method

.method public v()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->b0()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->a0()Landroid/os/Parcelable;

    .line 5
    .line 6
    .line 7
    invoke-super {p0}, LZ4/k;->v()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public y()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->b0()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->a0()Landroid/os/Parcelable;

    .line 5
    .line 6
    .line 7
    invoke-super {p0}, Lcom/adguard/android/ui/fragment/a;->y()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
