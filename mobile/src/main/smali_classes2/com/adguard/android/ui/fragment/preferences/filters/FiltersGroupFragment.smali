.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;
.super LZ4/k;
.source "FiltersGroupFragment.kt"

# interfaces
.implements Lu2/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$a;,
        Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$b;,
        Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$c;,
        Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$d;,
        Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ca\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u0000 f2\u00020\u00012\u00020\u0002:\u0005ghijkB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u0011H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016JU\u0010\u001f\u001a\u00020\u00072\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\u00172\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00070\u00192\n\u0008\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0019\u0010#\u001a\u0004\u0018\u00010\n2\u0006\u0010\"\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008#\u0010$J-\u0010+\u001a\u0004\u0018\u00010\u001d2\u0006\u0010&\u001a\u00020%2\u0008\u0010(\u001a\u0004\u0018\u00010\'2\u0008\u0010*\u001a\u0004\u0018\u00010)H\u0016\u00a2\u0006\u0004\u0008+\u0010,J!\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u001d2\u0008\u0010*\u001a\u0004\u0018\u00010)H\u0016\u00a2\u0006\u0004\u0008.\u0010/J\u000f\u00100\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u00080\u0010\u0004J\u000f\u00101\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u00081\u0010\u0004J\u000f\u00102\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u00082\u0010\u0004R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00084\u00105\u001a\u0004\u00086\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008:\u00105\u001a\u0004\u0008;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008?\u00105\u001a\u0004\u0008@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008D\u00105\u001a\u0004\u0008E\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008I\u00105\u001a\u0004\u0008J\u0010KR\u001b\u0010Q\u001a\u00020M8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008N\u00105\u001a\u0004\u0008O\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008V\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Z\u0010[R$\u0010b\u001a\u0012\u0012\u0004\u0012\u00020^0]j\u0008\u0012\u0004\u0012\u00020^`_8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008`\u0010aR\u001a\u0010e\u001a\u00020\u001a*\u0004\u0018\u00010Y8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008c\u0010d\u00a8\u0006l"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;",
        "LZ4/k;",
        "Lu2/f;",
        "<init>",
        "()V",
        "LX1/a;",
        "addCustomFilterEvent",
        "Le7/E;",
        "T",
        "(LX1/a;)V",
        "",
        "url",
        "LD/a;",
        "U",
        "(Ljava/lang/String;)LD/a;",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "LC5/b;",
        "LI2/z$a;",
        "configurationHolder",
        "LN4/Q;",
        "V",
        "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;",
        "Lkotlin/Function1;",
        "getFilterInfo",
        "Lkotlin/Function2;",
        "",
        "addFilter",
        "defaultUrl",
        "Landroid/view/View;",
        "sourceView",
        "W",
        "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Landroid/view/View;)V",
        "Lp1/a;",
        "filter",
        "M",
        "(Lp1/a;)Ljava/lang/String;",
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
        "onResume",
        "onPause",
        "onDestroyView",
        "Lm3/e;",
        "j",
        "Le7/g;",
        "L",
        "()Lm3/e;",
        "bus",
        "Lm3/N;",
        "k",
        "R",
        "()Lm3/N;",
        "threading",
        "LI2/z;",
        "l",
        "S",
        "()LI2/z;",
        "vm",
        "LD1/h;",
        "m",
        "N",
        "()LD1/h;",
        "links",
        "Lp0/a;",
        "n",
        "P",
        "()Lp0/a;",
        "localizationManager",
        "LF5/f;",
        "o",
        "O",
        "()LF5/f;",
        "localization",
        "LA2/b;",
        "p",
        "LA2/b;",
        "transitiveWarningHandler",
        "q",
        "LN4/Q;",
        "recyclerAssistant",
        "Lcom/adguard/android/model/filter/FilterGroup;",
        "r",
        "Lcom/adguard/android/model/filter/FilterGroup;",
        "filterGroup",
        "Ljava/util/ArrayList;",
        "Lp3/a;",
        "Lkotlin/collections/ArrayList;",
        "s",
        "Ljava/util/ArrayList;",
        "subscriptions",
        "Q",
        "(Lcom/adguard/android/model/filter/FilterGroup;)Z",
        "premium",
        "t",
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
.field public static final t:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$b;

.field public static final u:LC3/a;


# instance fields
.field public final j:Le7/g;

.field public final k:Le7/g;

.field public final l:Le7/g;

.field public final m:Le7/g;

.field public final n:Le7/g;

.field public final o:Le7/g;

.field public p:LA2/b;

.field public q:LN4/Q;

.field public r:Lcom/adguard/android/model/filter/FilterGroup;

.field public final s:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lp3/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->t:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$b;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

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
    sput-object v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->u:LC3/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LZ4/k;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$o;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$o;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->j:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$p;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$p;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->k:Le7/g;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$t;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$t;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$u;

    .line 35
    .line 36
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$u;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 37
    .line 38
    .line 39
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 40
    .line 41
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$v;

    .line 42
    .line 43
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$v;-><init>(Lt7/a;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const-class v3, LI2/z;

    .line 51
    .line 52
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$w;

    .line 57
    .line 58
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$w;-><init>(Le7/g;)V

    .line 59
    .line 60
    .line 61
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$x;

    .line 62
    .line 63
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$x;-><init>(Lt7/a;Le7/g;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->l:Le7/g;

    .line 71
    .line 72
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$q;

    .line 73
    .line 74
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$q;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->m:Le7/g;

    .line 82
    .line 83
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$r;

    .line 84
    .line 85
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$r;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->n:Le7/g;

    .line 93
    .line 94
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$s;

    .line 95
    .line 96
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$s;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->o:Le7/g;

    .line 104
    .line 105
    new-instance v0, Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 108
    .line 109
    .line 110
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->s:Ljava/util/ArrayList;

    .line 111
    .line 112
    return-void
.end method

.method public static final synthetic A(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lcom/adguard/android/model/filter/FilterGroup;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->Q(Lcom/adguard/android/model/filter/FilterGroup;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->q:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)Lm3/N;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->R()Lm3/N;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)LA2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->p:LA2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)LI2/z;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->S()LI2/z;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;LX1/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->T(LX1/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Ljava/lang/String;)LD/a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->U(Ljava/lang/String;)LD/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->q:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;LA2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->p:LA2/b;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->V(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final L()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->j:Le7/g;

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

.method private final N()LD1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->m:Le7/g;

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

.method private final O()LF5/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->o:Le7/g;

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

.method private final P()Lp0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lp0/a;

    .line 8
    .line 9
    return-object v0
.end method

.method private final Q(Lcom/adguard/android/model/filter/FilterGroup;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/model/filter/FilterGroup;->Custom:Lcom/adguard/android/model/filter/FilterGroup;

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lcom/adguard/android/model/filter/FilterGroup;->Privacy:Lcom/adguard/android/model/filter/FilterGroup;

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 13
    :goto_1
    return p1
.end method

.method private final R()Lm3/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->k:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/N;

    .line 8
    .line 9
    return-object v0
.end method

.method private final V(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "LC5/b<",
            "LI2/z$a;",
            ">;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m;

    .line 2
    .line 3
    invoke-direct {v0, p2, p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$m;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 4
    .line 5
    .line 6
    const/4 p2, 0x2

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {p1, v1, v0, p2, v1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public static synthetic X(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Landroid/view/View;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->W(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final synthetic w(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)Lcom/adguard/android/model/filter/FilterGroup;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->r:Lcom/adguard/android/model/filter/FilterGroup;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic x(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lp1/a;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->M(Lp1/a;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic y(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)LD1/h;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->N()LD1/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic z(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)Lp0/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->P()Lp0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final M(Lp1/a;)Ljava/lang/String;
    .locals 9

    .line 1
    invoke-virtual {p1}, Lp1/a;->m()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lx3/v;->e(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/String;

    .line 10
    .line 11
    const-string v1, ""

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget v3, Le/l;->D8:I

    .line 16
    .line 17
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    const/4 v6, 0x4

    .line 22
    const/4 v7, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    move-object v2, p0

    .line 25
    invoke-static/range {v2 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object v0, v1

    .line 33
    :goto_0
    invoke-virtual {p1}, Lp1/a;->g()Ljava/util/Date;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    if-eqz v3, :cond_1

    .line 38
    .line 39
    sget-object v2, La3/c;->a:La3/c;

    .line 40
    .line 41
    sget-object v4, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->u:LC3/a;

    .line 42
    .line 43
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->O()LF5/f;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    const/4 v7, 0x4

    .line 48
    const/4 v8, 0x0

    .line 49
    const/4 v6, 0x0

    .line 50
    invoke-static/range {v2 .. v8}, La3/c;->c(La3/c;Ljava/util/Date;LC3/n;LF5/f;La3/b;ILjava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    sget v3, Le/l;->C8:I

    .line 57
    .line 58
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    const/4 v6, 0x4

    .line 63
    const/4 v7, 0x0

    .line 64
    const/4 v5, 0x0

    .line 65
    move-object v2, p0

    .line 66
    invoke-static/range {v2 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-eqz p1, :cond_1

    .line 71
    .line 72
    move-object v1, p1

    .line 73
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-static {p1}, Lx3/v;->e(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Ljava/lang/String;

    .line 93
    .line 94
    return-object p1
.end method

.method public final S()LI2/z;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->l:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/z;

    .line 8
    .line 9
    return-object v0
.end method

.method public final T(LX1/a;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$f;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$f;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$g;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$g;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LX1/a;->a()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {p0, v0, v1, p1, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->W(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->L()Lm3/e;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-class v0, LX1/a;

    .line 24
    .line 25
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {p1, v0}, Lm3/e;->d(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final U(Ljava/lang/String;)LD/a;
    .locals 12

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->L()Lm3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->R()Lm3/N;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Lm3/N;->getBackground()Lm3/P;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-class v2, LD/b;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const/4 v3, 0x1

    .line 20
    new-array v4, v3, [Lkotlin/reflect/KClass;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    aput-object v2, v4, v3

    .line 24
    .line 25
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$k;

    .line 26
    .line 27
    invoke-direct {v9, p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$k;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/16 v10, 0xf0

    .line 31
    .line 32
    const/4 v11, 0x0

    .line 33
    const-wide/32 v2, 0x186a0

    .line 34
    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v7, 0x0

    .line 39
    const/4 v8, 0x0

    .line 40
    invoke-static/range {v0 .. v11}, Lm3/h;->b(Lm3/e;Lm3/P;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;ILjava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, LD/b;

    .line 45
    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    invoke-virtual {p1}, LD/b;->a()LD/a;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/4 p1, 0x0

    .line 54
    :goto_0
    return-object p1
.end method

.method public final W(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Landroid/view/View;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "LD/a;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "LD/a;",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;",
            "Ljava/lang/String;",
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
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$n;

    .line 9
    .line 10
    invoke-direct {v4, p0, p3, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$n;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Add a new custom filter"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p4

    .line 19
    invoke-static/range {v0 .. v6}, LC4/i;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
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
    sget p3, Le/g;->N0:I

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->q:LN4/Q;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->p:LA2/b;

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
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onPause()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->L()Lm3/e;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->s:Ljava/util/ArrayList;

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-static {v0, v1, v4, v2, v3}, Lm3/e$a;->c(Lm3/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onResume()V
    .locals 7

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->r:Lcom/adguard/android/model/filter/FilterGroup;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->S()LI2/z;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, v0}, LI2/z;->n(Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->h(Landroidx/fragment/app/Fragment;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->s:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->L()Lm3/e;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$h;

    .line 26
    .line 27
    invoke-direct {v6, p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$h;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    const-class v2, LX1/a;

    .line 31
    .line 32
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const/4 v3, 0x1

    .line 37
    const/4 v4, 0x1

    .line 38
    const/4 v5, 0x1

    .line 39
    invoke-interface/range {v1 .. v6}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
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
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/Fragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    sget-object p2, Lcom/adguard/android/model/filter/FilterGroup;->Companion:Lcom/adguard/android/model/filter/FilterGroup$Companion;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const-string v1, "filter_group"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/high16 v0, -0x80000000

    .line 25
    .line 26
    :goto_0
    const/4 v1, 0x2

    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-static {p2, v0, v2, v1, v2}, Lx5/e$a;->ofOrNull$default(Lx5/e$a;ILjava/lang/String;ILjava/lang/Object;)Lx5/e;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Lcom/adguard/android/model/filter/FilterGroup;

    .line 33
    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->r:Lcom/adguard/android/model/filter/FilterGroup;

    .line 37
    .line 38
    sget v0, Le/f;->K4:I

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->S()LI2/z;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, LI2/z;->j()Lg5/l;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    const-string v3, "getViewLifecycleOwner(...)"

    .line 59
    .line 60
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;

    .line 64
    .line 65
    invoke-direct {v3, p0, p1, v0, p2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 66
    .line 67
    .line 68
    new-instance p1, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$l;

    .line 69
    .line 70
    invoke-direct {p1, v3}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$l;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v2, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->S()LI2/z;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, LI2/z;->k()Landroidx/lifecycle/MutableLiveData;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j;

    .line 89
    .line 90
    invoke-direct {v2, p0, v0, p2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$j;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 91
    .line 92
    .line 93
    new-instance p2, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$l;

    .line 94
    .line 95
    invoke-direct {p2, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$l;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v1, p2}, Landroidx/lifecycle/LiveData;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_1
    const/4 p1, 0x0

    .line 103
    const/4 p2, 0x3

    .line 104
    invoke-static {p0, p1, v2, p2, v2}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    return-void
.end method
