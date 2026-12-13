.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;
.super LP1/j;
.source "HttpsExclusionsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$a;,
        Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$b;,
        Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;,
        Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$d;,
        Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;,
        Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$f;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u0000 d2\u00020\u0001:\u0005efghiB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ%\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014JM\u0010\u001b\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00080\u00192\u0006\u0010\u0012\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJY\u0010#\u001a\u00020\u00082\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00080\u00192\u0008\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008#\u0010$Jo\u0010*\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u001e\u0010(\u001a\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00080\'2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00080\u0015H\u0002\u00a2\u0006\u0004\u0008*\u0010+J3\u00100\u001a\u00060/R\u00020\u00002\u0006\u0010,\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u00080\u00101J/\u00106\u001a\u0002052\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u00103\u001a\u0002022\u0008\u00104\u001a\u0004\u0018\u00010\u001dH\u0002\u00a2\u0006\u0004\u00086\u00107J\u0017\u00108\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u00088\u00109J\u001b\u0010;\u001a\u00020\u0008*\u00020:2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008;\u0010<J\u0013\u0010=\u001a\u00020\u0006*\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008=\u0010>J!\u0010@\u001a\u00020\u0008*\u00020?2\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\rH\u0002\u00a2\u0006\u0004\u0008@\u0010AJ-\u0010H\u001a\u0004\u0018\u00010\u000b2\u0006\u0010C\u001a\u00020B2\u0008\u0010E\u001a\u0004\u0018\u00010D2\u0008\u0010G\u001a\u0004\u0018\u00010FH\u0016\u00a2\u0006\u0004\u0008H\u0010IJ!\u0010J\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0008\u0010G\u001a\u0004\u0018\u00010FH\u0016\u00a2\u0006\u0004\u0008J\u0010KJ\u000f\u0010L\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008L\u0010\u0003J\u000f\u0010M\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008M\u0010\u0003R\u001b\u0010S\u001a\u00020N8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008O\u0010P\u001a\u0004\u0008Q\u0010RR\u0018\u0010V\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR\u0018\u00104\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Z\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008a\u0010b\u00a8\u0006j"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "Landroid/widget/ImageView;",
        "option",
        "Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "mode",
        "Le7/E;",
        "Z",
        "(Landroid/widget/ImageView;Lcom/adguard/android/management/https/HttpsFilteringMode;)V",
        "Landroid/view/View;",
        "view",
        "LC5/b;",
        "LS2/a$a;",
        "configurationHolder",
        "e0",
        "(Landroid/view/View;LC5/b;)V",
        "sourceView",
        "h0",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;Landroid/view/View;)V",
        "Lkotlin/Function1;",
        "",
        "",
        "isRuleExists",
        "Lkotlin/Function2;",
        "addRule",
        "f0",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroid/view/View;)V",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "input",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;",
        "includeSubdomains",
        "Ly4/b;",
        "dialog",
        "X",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;Ly4/b;)V",
        "rule",
        "allSubdomains",
        "Lkotlin/Function3;",
        "editRule",
        "removeRule",
        "g0",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lt7/o;Lkotlin/jvm/functions/Function1;)V",
        "configuration",
        "enabled",
        "includedSubdomains",
        "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;",
        "W",
        "(LS2/a$a;Ljava/lang/String;ZZ)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "searchView",
        "LN4/Q;",
        "b0",
        "(LC5/b;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)LN4/Q;",
        "V",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V",
        "Landroid/widget/TextView;",
        "c0",
        "(Landroid/widget/TextView;Lcom/adguard/android/management/https/HttpsFilteringMode;)V",
        "i0",
        "(Z)Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "LN4/b0;",
        "d0",
        "(LN4/b0;LC5/b;)V",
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
        "onResume",
        "onDestroyView",
        "LS2/a;",
        "m",
        "Le7/g;",
        "Y",
        "()LS2/a;",
        "vm",
        "n",
        "LN4/Q;",
        "recyclerAssistant",
        "o",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "LA2/b;",
        "p",
        "LA2/b;",
        "transitiveWarningHandler",
        "q",
        "Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "httpsFilteringMode",
        "Lg5/q;",
        "r",
        "Lg5/q;",
        "softInputModeAssistant",
        "s",
        "a",
        "b",
        "c",
        "d",
        "e",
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
.field public static final s:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$b;

.field public static final t:LC3/a;


# instance fields
.field public final m:Le7/g;

.field public n:LN4/Q;

.field public o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public p:LA2/b;

.field public q:Lcom/adguard/android/management/https/HttpsFilteringMode;

.field public final r:Lg5/q;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->s:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$b;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->t:LC3/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$t;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$t;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$u;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$u;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$v;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$v;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LS2/a;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$w;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$w;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$x;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$x;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->m:Le7/g;

    .line 47
    .line 48
    new-instance v0, Lg5/q;

    .line 49
    .line 50
    invoke-direct {v0, p0}, Lg5/q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->r:Lg5/q;

    .line 54
    .line 55
    return-void
.end method

.method public static synthetic B(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->a0(LL4/b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/management/https/HttpsFilteringMode;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->V(Lcom/adguard/android/management/https/HttpsFilteringMode;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LS2/a$a;Ljava/lang/String;ZZ)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->W(LS2/a$a;Ljava/lang/String;ZZ)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;Ly4/b;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->X(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)Lcom/adguard/android/management/https/HttpsFilteringMode;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->q:Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G()LC3/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->t:LC3/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->n:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)LA2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->p:LA2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)LS2/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->Y()LS2/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/management/https/HttpsFilteringMode;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->q:Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->n:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Landroid/widget/ImageView;Lcom/adguard/android/management/https/HttpsFilteringMode;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->Z(Landroid/widget/ImageView;Lcom/adguard/android/management/https/HttpsFilteringMode;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LC5/b;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)LN4/Q;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->b0(LC5/b;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic P(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Landroid/widget/TextView;Lcom/adguard/android/management/https/HttpsFilteringMode;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->c0(Landroid/widget/TextView;Lcom/adguard/android/management/https/HttpsFilteringMode;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Q(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LN4/b0;LC5/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->d0(LN4/b0;LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic R(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Landroid/view/View;LC5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->e0(Landroid/view/View;LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic S(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->f0(Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic T(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lt7/o;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->g0(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lt7/o;Lkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic U(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/management/https/HttpsFilteringMode;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->h0(Lcom/adguard/android/management/https/HttpsFilteringMode;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final a0(LL4/b;Landroid/view/View;)V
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

.method private final e0(Landroid/view/View;LC5/b;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LC5/b<",
            "LS2/a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->p:LA2/b;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    invoke-virtual/range {p2 .. p2}, LC5/b;->a()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, LS2/a$a;

    .line 20
    .line 21
    if-nez v2, :cond_2

    .line 22
    .line 23
    return-void

    .line 24
    :cond_2
    sget v3, Le/l;->qe:I

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    new-array v5, v4, [Ljava/lang/Object;

    .line 28
    .line 29
    if-nez v3, :cond_3

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    :goto_0
    move-object v5, v3

    .line 33
    goto :goto_1

    .line 34
    :cond_3
    invoke-static {v5, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v1, v3, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    const/16 v4, 0x3f

    .line 43
    .line 44
    invoke-static {v3, v4}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    goto :goto_0

    .line 49
    :goto_1
    if-nez v5, :cond_4

    .line 50
    .line 51
    return-void

    .line 52
    :cond_4
    new-instance v3, LA2/a;

    .line 53
    .line 54
    sget v4, Le/l;->pe:I

    .line 55
    .line 56
    invoke-virtual {v1, v4}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    new-instance v7, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$n;

    .line 61
    .line 62
    invoke-direct {v7, v0, v2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$n;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LS2/a$a;)V

    .line 63
    .line 64
    .line 65
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$o;

    .line 66
    .line 67
    invoke-direct {v8, v0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$o;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)V

    .line 68
    .line 69
    .line 70
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$p;

    .line 71
    .line 72
    move-object/from16 v1, p2

    .line 73
    .line 74
    invoke-direct {v9, v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$p;-><init>(LC5/b;)V

    .line 75
    .line 76
    .line 77
    const/16 v15, 0x2e0

    .line 78
    .line 79
    const/16 v16, 0x0

    .line 80
    .line 81
    const/4 v10, 0x0

    .line 82
    const/4 v11, 0x0

    .line 83
    const/4 v12, 0x0

    .line 84
    const/4 v13, 0x1

    .line 85
    const/4 v14, 0x0

    .line 86
    move-object v4, v3

    .line 87
    invoke-direct/range {v4 .. v16}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 88
    .line 89
    .line 90
    invoke-static {v3}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    new-instance v2, LA2/b;

    .line 95
    .line 96
    move-object/from16 v3, p1

    .line 97
    .line 98
    invoke-direct {v2, v3, v1}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 99
    .line 100
    .line 101
    iput-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->p:LA2/b;

    .line 102
    .line 103
    return-void
.end method


# virtual methods
.method public final V(Lcom/adguard/android/management/https/HttpsFilteringMode;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$f;->a:[I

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
    sget-object p1, Lcom/adguard/android/management/https/HttpsFilteringMode;->AllExceptDomainsFromList:Lcom/adguard/android/management/https/HttpsFilteringMode;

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
    sget-object p1, Lcom/adguard/android/management/https/HttpsFilteringMode;->OnlyDomainsFromList:Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 25
    .line 26
    :goto_0
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->q:Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 27
    .line 28
    return-void
.end method

.method public final W(LS2/a$a;Ljava/lang/String;ZZ)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;
    .locals 15

    .line 1
    new-instance v6, LC5/b;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-direct {v6, v0, v1, v0}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 6
    .line 7
    .line 8
    new-instance v14, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;

    .line 9
    .line 10
    new-instance v2, LC5/a;

    .line 11
    .line 12
    invoke-static/range {p4 .. p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-direct {v2, v0}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual/range {p1 .. p1}, LS2/a$a;->a()LX4/a;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    move-object v0, v14

    .line 24
    move-object v1, p0

    .line 25
    move-object/from16 v3, p2

    .line 26
    .line 27
    move-object v4, v6

    .line 28
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LC5/a;Ljava/lang/String;LC5/b;LX4/a;)V

    .line 29
    .line 30
    .line 31
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;

    .line 32
    .line 33
    new-instance v10, LC5/a;

    .line 34
    .line 35
    invoke-static/range {p3 .. p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-direct {v10, v1}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    new-instance v12, LC5/a;

    .line 43
    .line 44
    invoke-static/range {p4 .. p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-direct {v12, v1}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance v13, LC5/a;

    .line 52
    .line 53
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 54
    .line 55
    invoke-direct {v13, v1}, LC5/a;-><init>(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    move-object v7, v0

    .line 59
    move-object v8, p0

    .line 60
    move-object/from16 v9, p1

    .line 61
    .line 62
    move-object/from16 v11, p2

    .line 63
    .line 64
    invoke-direct/range {v7 .. v14}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LS2/a$a;LC5/a;Ljava/lang/String;LC5/a;LC5/a;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v6, v0}, LC5/b;->e(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    return-object v0
.end method

.method public final X(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;Ly4/b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;",
            "Ly4/b;",
            ")V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "toLowerCase(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    :cond_0
    const-string v0, ""

    .line 23
    .line 24
    :cond_1
    invoke-static {v0}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x1

    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    sget p2, Le/l;->Zd:I

    .line 34
    .line 35
    invoke-virtual {p1, p2, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void

    .line 39
    :cond_3
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    check-cast p2, Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    if-eqz p2, :cond_5

    .line 50
    .line 51
    if-eqz p1, :cond_4

    .line 52
    .line 53
    sget p2, Le/l;->Yd:I

    .line 54
    .line 55
    invoke-virtual {p1, p2, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 56
    .line 57
    .line 58
    :cond_4
    return-void

    .line 59
    :cond_5
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->Y()LS2/a;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p2, v0}, LS2/a;->d(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-nez p2, :cond_7

    .line 68
    .line 69
    if-eqz p1, :cond_6

    .line 70
    .line 71
    sget p2, Le/l;->ae:I

    .line 72
    .line 73
    invoke-virtual {p1, p2, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 74
    .line 75
    .line 76
    :cond_6
    return-void

    .line 77
    :cond_7
    if-eqz p4, :cond_8

    .line 78
    .line 79
    invoke-virtual {p4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;->isChecked()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    goto :goto_0

    .line 84
    :cond_8
    const/4 p1, 0x0

    .line 85
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-interface {p3, v0, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    invoke-interface {p5}, Ly4/d;->dismiss()V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public final Y()LS2/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LS2/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final Z(Landroid/widget/ImageView;Lcom/adguard/android/management/https/HttpsFilteringMode;)V
    .locals 2

    .line 1
    sget v0, Le/h;->j:I

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$j;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0, p2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$j;-><init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/management/https/HttpsFilteringMode;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0, v1}, LL4/f;->a(Landroid/view/View;ILkotlin/jvm/functions/Function1;)LL4/b;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    new-instance v0, LZ1/a;

    .line 13
    .line 14
    invoke-direct {v0, p2}, LZ1/a;-><init>(LL4/b;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final b0(LC5/b;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)LN4/Q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LS2/a$a;",
            ">;",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ")",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$k;

    .line 2
    .line 3
    invoke-direct {v0, p3, p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$k;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LC5/b;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x2

    .line 7
    const/4 p3, 0x0

    .line 8
    invoke-static {p2, p3, v0, p1, p3}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final c0(Landroid/widget/TextView;Lcom/adguard/android/management/https/HttpsFilteringMode;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$f;->a:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    aget p2, v0, p2

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p2, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p2, v0, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    const-string v0, "getContext(...)"

    .line 21
    .line 22
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget v0, Le/l;->oe:I

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    new-array v2, v1, [Ljava/lang/Object;

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p2, v0, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    const/16 v0, 0x3f

    .line 43
    .line 44
    invoke-static {p2, v0}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    :goto_0
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    sget v0, Le/l;->ne:I

    .line 57
    .line 58
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    :goto_1
    return-void
.end method

.method public final d0(LN4/b0;LC5/b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN4/b0;",
            "LC5/b<",
            "LS2/a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, LN4/Z;->Right:LN4/Z;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$l;

    .line 4
    .line 5
    invoke-direct {v1, p2, p0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$l;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, LN4/b0;->a(LN4/Z;Lkotlin/jvm/functions/Function1;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LN4/Z;->Left:LN4/Z;

    .line 12
    .line 13
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m;

    .line 14
    .line 15
    invoke-direct {v1, p2, p0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$m;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0, v1}, LN4/b0;->c(LN4/Z;Lkotlin/jvm/functions/Function1;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final f0(Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroid/view/View;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/management/https/HttpsFilteringMode;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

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
    const-string v2, "Add a new Https exclusion, https mode: "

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
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$q;

    .line 26
    .line 27
    invoke-direct {v4, p1, p0, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$q;-><init>(Lcom/adguard/android/management/https/HttpsFilteringMode;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V

    .line 28
    .line 29
    .line 30
    const/4 v5, 0x4

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v2, 0x0

    .line 33
    move-object v3, p4

    .line 34
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final g0(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lt7/o;Lkotlin/jvm/functions/Function1;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/management/https/HttpsFilteringMode;",
            "Ljava/lang/String;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lt7/o<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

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
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;

    .line 9
    .line 10
    move-object v1, v9

    .line 11
    move-object v2, p1

    .line 12
    move-object v3, p2

    .line 13
    move v4, p3

    .line 14
    move-object v5, p4

    .line 15
    move-object v6, p0

    .line 16
    move-object v7, p5

    .line 17
    move-object/from16 v8, p6

    .line 18
    .line 19
    invoke-direct/range {v1 .. v8}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r;-><init>(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lt7/o;Lkotlin/jvm/functions/Function1;)V

    .line 20
    .line 21
    .line 22
    const/4 v5, 0x4

    .line 23
    const/4 v6, 0x0

    .line 24
    const-string v1, "Edit Https exclusion dialog"

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    move-object v4, v9

    .line 29
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final h0(Lcom/adguard/android/management/https/HttpsFilteringMode;Landroid/view/View;)V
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
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$s;

    .line 9
    .line 10
    invoke-direct {v4, p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$s;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/management/https/HttpsFilteringMode;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "HTTPS Exclusions reset to defaults dialog"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p2

    .line 19
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final i0(Z)Lcom/adguard/android/management/https/HttpsFilteringMode;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/adguard/android/management/https/HttpsFilteringMode;->AllExceptDomainsFromList:Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object p1, Lcom/adguard/android/management/https/HttpsFilteringMode;->OnlyDomainsFromList:Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 7
    .line 8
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
    sget p3, Le/g;->y1:I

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->p:LA2/b;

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->p:LA2/b;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->n:LN4/Q;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 17
    .line 18
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->q:Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->Y()LS2/a;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, v0}, LS2/a;->l(Lcom/adguard/android/management/https/HttpsFilteringMode;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 16

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    const-string v0, "view"

    .line 6
    .line 7
    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-super/range {p0 .. p2}, LP1/j;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, v9, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->r:Lg5/q;

    .line 14
    .line 15
    sget v1, Le/f;->U7:I

    .line 16
    .line 17
    invoke-virtual {v5, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "findViewById(...)"

    .line 22
    .line 23
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lg5/q;->A(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const/4 v1, 0x0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    const-string v2, "show_allowlist"

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move-object v0, v1

    .line 48
    :goto_0
    if-eqz v0, :cond_1

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-virtual {v9, v0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->i0(Z)Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    :cond_1
    iput-object v1, v9, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->q:Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 60
    .line 61
    sget v0, Le/f;->U7:I

    .line 62
    .line 63
    invoke-virtual {v5, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    move-object v6, v0

    .line 68
    check-cast v6, Landroidx/recyclerview/widget/RecyclerView;

    .line 69
    .line 70
    sget v0, Le/f;->u7:I

    .line 71
    .line 72
    invoke-virtual {v5, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    move-object v7, v0

    .line 77
    check-cast v7, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 78
    .line 79
    sget v0, Le/f;->m2:I

    .line 80
    .line 81
    invoke-virtual {v5, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    move-object v8, v0

    .line 86
    check-cast v8, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 87
    .line 88
    sget v0, Le/f;->x2:I

    .line 89
    .line 90
    invoke-virtual {v8, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    move-object v2, v0

    .line 95
    check-cast v2, Landroid/widget/ImageView;

    .line 96
    .line 97
    sget v0, Le/f;->m9:I

    .line 98
    .line 99
    invoke-virtual {v8, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    move-object v3, v0

    .line 104
    check-cast v3, Landroid/widget/TextView;

    .line 105
    .line 106
    sget v0, Le/f;->W1:I

    .line 107
    .line 108
    invoke-virtual {v8, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    move-object v4, v0

    .line 113
    check-cast v4, Landroid/widget/TextView;

    .line 114
    .line 115
    sget v0, Le/f;->z8:I

    .line 116
    .line 117
    invoke-virtual {v8, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 122
    .line 123
    iput-object v0, v9, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 124
    .line 125
    sget v0, Le/f;->k2:I

    .line 126
    .line 127
    invoke-virtual {v8, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    move-object v13, v0

    .line 132
    check-cast v13, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 133
    .line 134
    sget-object v10, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;

    .line 135
    .line 136
    iget-object v12, v9, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 137
    .line 138
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 139
    .line 140
    sget v1, Le/f;->z9:I

    .line 141
    .line 142
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    sget v11, Le/f;->m9:I

    .line 147
    .line 148
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v11

    .line 152
    sget v14, Le/f;->W1:I

    .line 153
    .line 154
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object v14

    .line 158
    sget v15, Le/f;->z8:I

    .line 159
    .line 160
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v15

    .line 164
    filled-new-array {v1, v11, v14, v15}, [Ljava/lang/Integer;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-static {v1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 177
    .line 178
    .line 179
    move-result-object v14

    .line 180
    sget v1, Le/f;->l2:I

    .line 181
    .line 182
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    sget v11, Le/f;->k2:I

    .line 187
    .line 188
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object v11

    .line 192
    filled-new-array {v1, v11}, [Ljava/lang/Integer;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 205
    .line 206
    .line 207
    move-result-object v15

    .line 208
    move-object v11, v8

    .line 209
    invoke-virtual/range {v10 .. v15}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/util/Map;Ljava/util/Map;)V

    .line 210
    .line 211
    .line 212
    new-instance v0, LN4/N;

    .line 213
    .line 214
    invoke-static {v6}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    const-string v10, "getContext(...)"

    .line 222
    .line 223
    invoke-static {v1, v10}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    sget v11, Le/b;->z:I

    .line 227
    .line 228
    invoke-static {v1, v11}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 233
    .line 234
    .line 235
    move-result-object v11

    .line 236
    invoke-static {v11, v10}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    sget v10, Le/b;->A:I

    .line 240
    .line 241
    invoke-static {v11, v10}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 242
    .line 243
    .line 244
    move-result v10

    .line 245
    new-instance v11, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$g;

    .line 246
    .line 247
    invoke-direct {v11, v8}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$g;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 248
    .line 249
    .line 250
    invoke-direct {v0, v6, v1, v10, v11}, LN4/N;-><init>(Landroidx/recyclerview/widget/RecyclerView;IILt7/a;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;->Y()LS2/a;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    invoke-virtual {v0}, LS2/a;->g()Lg5/l;

    .line 258
    .line 259
    .line 260
    move-result-object v10

    .line 261
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 262
    .line 263
    .line 264
    move-result-object v11

    .line 265
    const-string v0, "getViewLifecycleOwner(...)"

    .line 266
    .line 267
    invoke-static {v11, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    new-instance v12, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$h;

    .line 271
    .line 272
    move-object v0, v12

    .line 273
    move-object/from16 v1, p0

    .line 274
    .line 275
    move-object/from16 v5, p1

    .line 276
    .line 277
    invoke-direct/range {v0 .. v8}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$h;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 278
    .line 279
    .line 280
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$i;

    .line 281
    .line 282
    invoke-direct {v0, v12}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$i;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v10, v11, v0}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 286
    .line 287
    .line 288
    return-void
.end method
