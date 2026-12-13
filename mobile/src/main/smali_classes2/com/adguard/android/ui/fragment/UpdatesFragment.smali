.class public final Lcom/adguard/android/ui/fragment/UpdatesFragment;
.super LP1/j;
.source "UpdatesFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/UpdatesFragment$a;,
        Lcom/adguard/android/ui/fragment/UpdatesFragment$b;,
        Lcom/adguard/android/ui/fragment/UpdatesFragment$c;,
        Lcom/adguard/android/ui/fragment/UpdatesFragment$d;,
        Lcom/adguard/android/ui/fragment/UpdatesFragment$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00d6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u0000 \u008e\u00012\u00020\u0001:\u0008\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J%\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0008J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0008J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0008J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0008J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0008J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u0008J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0008J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010\u0003J\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J;\u0010,\u001a\u00020\'2\u0008\u0008\u0001\u0010%\u001a\u00020$2\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\'0&2\u0008\u0008\u0002\u0010*\u001a\u00020)2\u0008\u0008\u0003\u0010+\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u001f\u00101\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u00081\u00102J\u001f\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u00020$2\u0006\u0010\t\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u00084\u00105J-\u0010;\u001a\u0004\u0018\u00010\u00042\u0006\u00107\u001a\u0002062\u0008\u00108\u001a\u0004\u0018\u00010\u00112\u0008\u0010:\u001a\u0004\u0018\u000109H\u0016\u00a2\u0006\u0004\u0008;\u0010<J!\u0010=\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0008\u0010:\u001a\u0004\u0018\u000109H\u0016\u00a2\u0006\u0004\u0008=\u0010>J\u000f\u0010@\u001a\u00020?H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010B\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008B\u0010\u0003J\u000f\u0010C\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008C\u0010\u0003R\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008E\u0010F\u001a\u0004\u0008G\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008K\u0010F\u001a\u0004\u0008L\u0010MR\u001b\u0010S\u001a\u00020O8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008P\u0010F\u001a\u0004\u0008Q\u0010RR\u001b\u0010X\u001a\u00020T8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008U\u0010F\u001a\u0004\u0008V\u0010WR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008Z\u0010[R\u0016\u0010^\u001a\u00020Y8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008]\u0010[R\u0016\u0010b\u001a\u00020_8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008`\u0010aR\u0016\u0010d\u001a\u00020_8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008c\u0010aR\u0016\u0010f\u001a\u00020_8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008e\u0010aR\u0016\u0010h\u001a\u00020_8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008g\u0010aR\u0016\u0010j\u001a\u00020_8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008i\u0010aR$\u0010p\u001a\u0010\u0012\u0004\u0012\u00020l\u0012\u0004\u0012\u00020m\u0018\u00010k8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008n\u0010oR$\u0010s\u001a\u0010\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020q\u0018\u00010k8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008r\u0010oR$\u0010v\u001a\u0010\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020t\u0018\u00010k8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008u\u0010oR$\u0010x\u001a\u0010\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020q\u0018\u00010k8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008w\u0010oR$\u0010z\u001a\u0010\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020q\u0018\u00010k8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008y\u0010oR\u0016\u0010}\u001a\u00020)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008{\u0010|R\u0016\u0010\u007f\u001a\u00020)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008~\u0010|R\u0018\u0010\u0081\u0001\u001a\u00020)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0080\u0001\u0010|R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0083\u0001\u0010\u0084\u0001R\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0087\u0001\u0010\u0088\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008b\u0001\u0010\u008c\u0001\u00a8\u0006\u0093\u0001"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/UpdatesFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "Landroid/view/View;",
        "option",
        "Le7/E;",
        "B0",
        "(Landroid/view/View;)V",
        "view",
        "LC5/b;",
        "LI2/d0$h;",
        "configuration",
        "E0",
        "(Landroid/view/View;LC5/b;)V",
        "p0",
        "v0",
        "Landroid/view/ViewGroup;",
        "rootView",
        "g0",
        "(Landroid/view/ViewGroup;)V",
        "A0",
        "D0",
        "y0",
        "z0",
        "w0",
        "F0",
        "q0",
        "t0",
        "u0",
        "r0",
        "s0",
        "Li/a$b$a;",
        "cause",
        "H0",
        "(Landroid/view/View;Li/a$b$a;)V",
        "",
        "plural",
        "",
        "",
        "updatedEntities",
        "",
        "expandedMessage",
        "zeroSizeStringRes",
        "k0",
        "(ILjava/util/List;ZI)Ljava/lang/String;",
        "Li/c;",
        "updateResponse",
        "sourceView",
        "G0",
        "(Li/c;Landroid/view/View;)V",
        "initialPercent",
        "o0",
        "(ILandroid/view/View;)V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "Lz/e;",
        "j0",
        "()Lz/e;",
        "onDestroyView",
        "onResume",
        "LD1/a;",
        "m",
        "Le7/g;",
        "i0",
        "()LD1/a;",
        "configurations",
        "LI2/d0;",
        "n",
        "n0",
        "()LI2/d0;",
        "vm",
        "LD1/h;",
        "o",
        "m0",
        "()LD1/h;",
        "links",
        "Li/d;",
        "p",
        "h0",
        "()Li/d;",
        "applicationUpdateManager",
        "Landroid/widget/Button;",
        "q",
        "Landroid/widget/Button;",
        "updateAppButton",
        "r",
        "checkUpdatesButton",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "s",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "updateApplicationView",
        "t",
        "updateFiltersView",
        "u",
        "updateSafebrowsingView",
        "v",
        "updateDnsFiltersView",
        "w",
        "updateExtensionsView",
        "LJ5/a;",
        "",
        "Lcom/adguard/android/ui/fragment/UpdatesFragment$a;",
        "x",
        "LJ5/a;",
        "applicationStateBox",
        "Lcom/adguard/android/ui/fragment/UpdatesFragment$d;",
        "y",
        "filtersStateBox",
        "Lcom/adguard/android/ui/fragment/UpdatesFragment$c;",
        "z",
        "safebrowsingStateBox",
        "A",
        "dnsFiltersStateBox",
        "B",
        "extensionsStateBox",
        "C",
        "Z",
        "updateFiltersViewExpanded",
        "D",
        "updateDnsFiltersViewExpanded",
        "E",
        "updateExtensionsViewExpanded",
        "Lz2/b;",
        "F",
        "Lz2/b;",
        "serialSnackHandler",
        "Lb5/b;",
        "G",
        "Lb5/b;",
        "progressSnackWrapper",
        "Lb5/a;",
        "H",
        "Lb5/a;",
        "snackWrapper",
        "I",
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
.field public static final I:Lcom/adguard/android/ui/fragment/UpdatesFragment$b;


# instance fields
.field public A:LJ5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ5/a<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
            "Lcom/adguard/android/ui/fragment/UpdatesFragment$d;",
            ">;"
        }
    .end annotation
.end field

.field public B:LJ5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ5/a<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
            "Lcom/adguard/android/ui/fragment/UpdatesFragment$d;",
            ">;"
        }
    .end annotation
.end field

.field public C:Z

.field public D:Z

.field public E:Z

.field public F:Lz2/b;

.field public G:Lb5/b;

.field public H:Lb5/a;

.field public final m:Le7/g;

.field public final n:Le7/g;

.field public final o:Le7/g;

.field public final p:Le7/g;

.field public q:Landroid/widget/Button;

.field public r:Landroid/widget/Button;

.field public s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

.field public t:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

.field public u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

.field public v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

.field public w:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

.field public x:LJ5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ5/a<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/UpdatesFragment$a;",
            ">;"
        }
    .end annotation
.end field

.field public y:LJ5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ5/a<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
            "Lcom/adguard/android/ui/fragment/UpdatesFragment$d;",
            ">;"
        }
    .end annotation
.end field

.field public z:LJ5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ5/a<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
            "Lcom/adguard/android/ui/fragment/UpdatesFragment$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->I:Lcom/adguard/android/ui/fragment/UpdatesFragment$b;

    .line 8
    .line 9
    return-void
.end method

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
    new-instance v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$a0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$a0;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->m:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$d0;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$d0;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$e0;

    .line 24
    .line 25
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$e0;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 26
    .line 27
    .line 28
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 29
    .line 30
    new-instance v4, Lcom/adguard/android/ui/fragment/UpdatesFragment$f0;

    .line 31
    .line 32
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/UpdatesFragment$f0;-><init>(Lt7/a;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const-class v3, LI2/d0;

    .line 40
    .line 41
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    new-instance v4, Lcom/adguard/android/ui/fragment/UpdatesFragment$g0;

    .line 46
    .line 47
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/UpdatesFragment$g0;-><init>(Le7/g;)V

    .line 48
    .line 49
    .line 50
    new-instance v5, Lcom/adguard/android/ui/fragment/UpdatesFragment$h0;

    .line 51
    .line 52
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/UpdatesFragment$h0;-><init>(Lt7/a;Le7/g;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n:Le7/g;

    .line 60
    .line 61
    new-instance v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$b0;

    .line 62
    .line 63
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$b0;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->o:Le7/g;

    .line 71
    .line 72
    new-instance v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$c0;

    .line 73
    .line 74
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$c0;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->p:Le7/g;

    .line 82
    .line 83
    return-void
.end method

.method public static synthetic B(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->C0(LL4/b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->x0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final C0(LL4/b;Landroid/view/View;)V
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

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/ViewGroup;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->g0(Landroid/view/ViewGroup;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->x:LJ5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Landroid/widget/Button;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->r:Landroid/widget/Button;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->A:LJ5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/UpdatesFragment;ILjava/util/List;ZI)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->k0(ILjava/util/List;ZI)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->B:LJ5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->y:LJ5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LD1/h;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->m0()LD1/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lb5/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->G:Lb5/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->z:LJ5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lb5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->H:Lb5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Landroid/widget/Button;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->q:Landroid/widget/Button;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic P(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic Q(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->D:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic R(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->E:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic S(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->C:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic T(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic U(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LI2/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic V(Lcom/adguard/android/ui/fragment/UpdatesFragment;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->o0(ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic W(Lcom/adguard/android/ui/fragment/UpdatesFragment;[IILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LZ4/k;->s([IILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic X(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->p0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Y(Lcom/adguard/android/ui/fragment/UpdatesFragment;Lb5/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->G:Lb5/b;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic Z(Lcom/adguard/android/ui/fragment/UpdatesFragment;Lb5/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->H:Lb5/a;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic a0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;LC5/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->E0(Landroid/view/View;LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->D:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic c0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->E:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic d0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->C:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic e0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Li/c;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->G0(Li/c;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic f0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;Li/a$b$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->H0(Landroid/view/View;Li/a$b$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l0(Lcom/adguard/android/ui/fragment/UpdatesFragment;ILjava/util/List;ZIILjava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    and-int/lit8 p6, p5, 0x4

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_0

    .line 5
    .line 6
    move p3, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x8

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    move p4, v0

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->k0(ILjava/util/List;ZI)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private final m0()LD1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->o:Le7/g;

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

.method public static final x0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, Lz/d;->CheckForUpdatesClick:Lz/d;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->j0()Lz/e;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p1, v0, v1}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, LI2/d0;->K()V

    .line 24
    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final A0(Landroid/view/View;)V
    .locals 3

    .line 1
    sget v0, Le/f;->P3:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "findViewById(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->t:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 15
    .line 16
    new-instance v1, LJ5/b;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    const-string v0, "updateFiltersView"

    .line 21
    .line 22
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    :cond_0
    invoke-direct {v1, v0}, LJ5/b;-><init>(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->Latest:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 30
    .line 31
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$C;

    .line 32
    .line 33
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$C;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v0, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->InProgress:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 41
    .line 42
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$D;

    .line 43
    .line 44
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$D;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->Updated:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 52
    .line 53
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$E;

    .line 54
    .line 55
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$E;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->Error:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 63
    .line 64
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$F;

    .line 65
    .line 66
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$F;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->NotAvailable:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 74
    .line 75
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$G;

    .line 76
    .line 77
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$G;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, LJ5/b;->b()LJ5/a;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->y:LJ5/a;

    .line 89
    .line 90
    return-void
.end method

.method public final B0(Landroid/view/View;)V
    .locals 2

    .line 1
    sget v0, Le/h;->w:I

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$H;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$H;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0, v1}, LL4/f;->a(Landroid/view/View;ILkotlin/jvm/functions/Function1;)LL4/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, LP1/I0;

    .line 13
    .line 14
    invoke-direct {v1, v0}, LP1/I0;-><init>(LL4/b;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final D0(Landroid/view/View;)V
    .locals 3

    .line 1
    sget v0, Le/f;->s8:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "findViewById(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 15
    .line 16
    new-instance v1, LJ5/b;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    const-string v0, "updateSafebrowsingView"

    .line 21
    .line 22
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    :cond_0
    invoke-direct {v1, v0}, LJ5/b;-><init>(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$c;->Latest:Lcom/adguard/android/ui/fragment/UpdatesFragment$c;

    .line 30
    .line 31
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$I;

    .line 32
    .line 33
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$I;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v0, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$c;->InProgress:Lcom/adguard/android/ui/fragment/UpdatesFragment$c;

    .line 41
    .line 42
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$J;

    .line 43
    .line 44
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$J;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$c;->Updated:Lcom/adguard/android/ui/fragment/UpdatesFragment$c;

    .line 52
    .line 53
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$K;

    .line 54
    .line 55
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$K;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$c;->Error:Lcom/adguard/android/ui/fragment/UpdatesFragment$c;

    .line 63
    .line 64
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$L;

    .line 65
    .line 66
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$L;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$c;->NotAvailable:Lcom/adguard/android/ui/fragment/UpdatesFragment$c;

    .line 74
    .line 75
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$M;

    .line 76
    .line 77
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$M;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$c;->Hidden:Lcom/adguard/android/ui/fragment/UpdatesFragment$c;

    .line 85
    .line 86
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$N;

    .line 87
    .line 88
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$N;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, LJ5/b;->b()LJ5/a;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->z:LJ5/a;

    .line 100
    .line 101
    return-void
.end method

.method public final E0(Landroid/view/View;LC5/b;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LC5/b<",
            "LI2/d0$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    sget v3, Le/l;->AE:I

    .line 10
    .line 11
    invoke-virtual {v2, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget v3, Le/l;->zE:I

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    new-instance v8, Lcom/adguard/android/ui/fragment/UpdatesFragment$P;

    .line 26
    .line 27
    invoke-direct {v8, v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$P;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    new-instance v7, Lcom/adguard/android/ui/fragment/UpdatesFragment$Q;

    .line 31
    .line 32
    invoke-direct {v7, v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$Q;-><init>(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    new-instance v2, Lz2/a;

    .line 36
    .line 37
    sget-object v9, Lcom/adguard/android/ui/fragment/UpdatesFragment$R;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment$R;

    .line 38
    .line 39
    new-instance v10, Lcom/adguard/android/ui/fragment/UpdatesFragment$S;

    .line 40
    .line 41
    invoke-direct {v10, v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$S;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 42
    .line 43
    .line 44
    new-instance v12, Lcom/adguard/android/ui/fragment/UpdatesFragment$T;

    .line 45
    .line 46
    invoke-direct {v12, v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$T;-><init>(LC5/b;)V

    .line 47
    .line 48
    .line 49
    const/16 v13, 0x40

    .line 50
    .line 51
    const/4 v14, 0x0

    .line 52
    const/4 v11, 0x0

    .line 53
    move-object v4, v2

    .line 54
    invoke-direct/range {v4 .. v14}, Lz2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;ILkotlin/jvm/internal/h;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    sget v4, Le/l;->CE:I

    .line 62
    .line 63
    invoke-virtual {v3, v4}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    sget v4, Le/l;->BE:I

    .line 72
    .line 73
    invoke-virtual {v3, v4}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    new-instance v3, Lz2/a;

    .line 78
    .line 79
    new-instance v8, Lcom/adguard/android/ui/fragment/UpdatesFragment$U;

    .line 80
    .line 81
    invoke-direct {v8, v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$U;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 82
    .line 83
    .line 84
    sget-object v9, Lcom/adguard/android/ui/fragment/UpdatesFragment$V;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment$V;

    .line 85
    .line 86
    sget-object v10, Lcom/adguard/android/ui/fragment/UpdatesFragment$W;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment$W;

    .line 87
    .line 88
    sget-object v11, Lcom/adguard/android/ui/fragment/UpdatesFragment$X;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment$X;

    .line 89
    .line 90
    new-instance v13, Lcom/adguard/android/ui/fragment/UpdatesFragment$O;

    .line 91
    .line 92
    invoke-direct {v13, v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$O;-><init>(LC5/b;)V

    .line 93
    .line 94
    .line 95
    const/16 v14, 0x40

    .line 96
    .line 97
    const/4 v15, 0x0

    .line 98
    const/4 v12, 0x0

    .line 99
    move-object v5, v3

    .line 100
    invoke-direct/range {v5 .. v15}, Lz2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;ILkotlin/jvm/internal/h;)V

    .line 101
    .line 102
    .line 103
    filled-new-array {v2, v3}, [Lz2/a;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->F:Lz2/b;

    .line 112
    .line 113
    if-nez v2, :cond_0

    .line 114
    .line 115
    new-instance v2, Lz2/b;

    .line 116
    .line 117
    move-object/from16 v3, p1

    .line 118
    .line 119
    invoke-direct {v2, v3, v1}, Lz2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 120
    .line 121
    .line 122
    iput-object v2, v0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->F:Lz2/b;

    .line 123
    .line 124
    :cond_0
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->F:Lz2/b;

    .line 125
    .line 126
    if-eqz v1, :cond_1

    .line 127
    .line 128
    invoke-virtual {v1}, Lz2/b;->d()Z

    .line 129
    .line 130
    .line 131
    :cond_1
    return-void
.end method

.method public final F0(Landroid/view/View;)V
    .locals 3

    .line 1
    sget v0, Le/f;->M9:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "findViewById(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Landroid/widget/Button;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->q:Landroid/widget/Button;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, LI2/d0;->n()Lg5/l;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "getViewLifecycleOwner(...)"

    .line 29
    .line 30
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;

    .line 34
    .line 35
    invoke-direct {v2, p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$Y;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    new-instance p1, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;

    .line 39
    .line 40
    invoke-direct {p1, v2}, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final G0(Li/c;Landroid/view/View;)V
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
    invoke-virtual {p1}, Li/c;->a()Ljava/lang/String;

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
    invoke-virtual {p1}, Li/c;->d()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-nez p1, :cond_2

    .line 20
    .line 21
    return-void

    .line 22
    :cond_2
    new-instance v4, Lcom/adguard/android/ui/fragment/UpdatesFragment$Z;

    .line 23
    .line 24
    invoke-direct {v4, p1, v0, v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$Z;-><init>(Ljava/lang/String;Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 v5, 0x4

    .line 28
    const/4 v6, 0x0

    .line 29
    const-string v1, "Release notes"

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    move-object v3, p2

    .line 33
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final H0(Landroid/view/View;Li/a$b$a;)V
    .locals 6

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$e;->a:[I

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
    if-ne p2, v0, :cond_0

    .line 11
    .line 12
    sget p2, Le/l;->ZD:I

    .line 13
    .line 14
    :goto_0
    move v1, p2

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    sget p2, Le/l;->aE:I

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :goto_1
    const/4 p2, 0x0

    .line 20
    new-array v2, p2, [Ljava/lang/Object;

    .line 21
    .line 22
    const/4 v4, 0x4

    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    move-object v0, p0

    .line 26
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->H:Lb5/a;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0}, Lb5/c;->a()V

    .line 35
    .line 36
    .line 37
    :cond_1
    new-instance v0, La5/h;

    .line 38
    .line 39
    invoke-direct {v0, p1}, La5/h;-><init>(Landroid/view/View;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p2}, La5/b;->v(Ljava/lang/String;)La5/b;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, La5/h;

    .line 47
    .line 48
    invoke-virtual {p1}, La5/b;->j()Lb5/c;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lb5/a;

    .line 53
    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    invoke-virtual {p1}, Lb5/c;->d()V

    .line 57
    .line 58
    .line 59
    :cond_2
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->H:Lb5/a;

    .line 60
    .line 61
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->j0()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final g0(Landroid/view/ViewGroup;)V
    .locals 3

    .line 1
    new-instance v0, Landroidx/transition/AutoTransition;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/transition/AutoTransition;-><init>()V

    .line 4
    .line 5
    .line 6
    sget v1, Le/f;->M9:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-virtual {v0, v1, v2}, Landroidx/transition/TransitionSet;->excludeTarget(IZ)Landroidx/transition/Transition;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget v1, Le/f;->a2:I

    .line 14
    .line 15
    invoke-virtual {v0, v1, v2}, Landroidx/transition/Transition;->excludeTarget(IZ)Landroidx/transition/Transition;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "excludeTarget(...)"

    .line 20
    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p1, v0}, Landroidx/transition/TransitionManager;->beginDelayedTransition(Landroid/view/ViewGroup;Landroidx/transition/Transition;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final h0()Li/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->p:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Li/d;

    .line 8
    .line 9
    return-object v0
.end method

.method public final i0()LD1/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LD1/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public j0()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->UpdatesScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k0(ILjava/util/List;ZI)Ljava/lang/String;
    .locals 10
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;ZI)",
            "Ljava/lang/String;"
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
    const-string p1, ""

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    if-eqz p4, :cond_1

    .line 11
    .line 12
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string p2, "getString(...)"

    .line 23
    .line 24
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-object p1

    .line 28
    :cond_1
    if-nez p3, :cond_2

    .line 29
    .line 30
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {v0, p1, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/16 v8, 0x3c

    .line 51
    .line 52
    const/4 v9, 0x0

    .line 53
    const-string v2, "\n"

    .line 54
    .line 55
    const-string v3, "\n"

    .line 56
    .line 57
    const/4 v4, 0x0

    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v6, 0x0

    .line 60
    const/4 v7, 0x0

    .line 61
    move-object v1, p2

    .line 62
    invoke-static/range {v1 .. v9}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {v0, p1, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    return-object p1
.end method

.method public final n0()LI2/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/d0;

    .line 8
    .line 9
    return-object v0
.end method

.method public final o0(ILandroid/view/View;)V
    .locals 2

    .line 1
    new-instance v0, La5/i;

    .line 2
    .line 3
    invoke-direct {v0, p2}, La5/i;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    sget p2, Le/l;->YD:I

    .line 7
    .line 8
    invoke-virtual {v0, p2}, La5/b;->r(I)La5/b;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    check-cast p2, La5/i;

    .line 13
    .line 14
    new-instance v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$f;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$f;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {p2, v1, v0}, La5/g;->B(ZLt7/a;)La5/g;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    check-cast p2, La5/i;

    .line 25
    .line 26
    invoke-virtual {p2}, La5/b;->j()Lb5/c;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    check-cast p2, Lb5/b;

    .line 31
    .line 32
    if-eqz p2, :cond_0

    .line 33
    .line 34
    invoke-virtual {p2, p1}, Lb5/b;->e(I)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p2, 0x0

    .line 39
    :goto_0
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->G:Lb5/b;

    .line 40
    .line 41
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
    sget p3, Le/g;->p2:I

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
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->H:Lb5/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lb5/c;->a()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->H:Lb5/a;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->G:Lb5/b;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1}, Lb5/c;->a()V

    .line 19
    .line 20
    .line 21
    :cond_1
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->G:Lb5/b;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->F:Lz2/b;

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {v1}, Lz2/b;->b()V

    .line 28
    .line 29
    .line 30
    :cond_2
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->F:Lz2/b;

    .line 31
    .line 32
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, LI2/d0;->R(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, LI2/d0;->H()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->h0()Li/d;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Li/d;->Ab()V

    .line 24
    .line 25
    .line 26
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
    invoke-super {p0, p1, p2}, LP1/j;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    sget p2, Le/f;->i7:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->B0(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->w0(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->F0(Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->v0(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->q0()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->A0(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->t0()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->D0(Landroid/view/View;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->u0()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->y0(Landroid/view/View;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->r0()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->z0(Landroid/view/View;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->s0()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p2}, LI2/d0;->C()Lg5/l;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const-string v1, "getViewLifecycleOwner(...)"

    .line 70
    .line 71
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$l;

    .line 75
    .line 76
    invoke-direct {v2, p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$l;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;)V

    .line 77
    .line 78
    .line 79
    new-instance p1, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;

    .line 80
    .line 81
    invoke-direct {p1, v2}, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2, v0, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1}, LI2/d0;->q()Lg5/l;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    new-instance v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$m;

    .line 103
    .line 104
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$m;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 105
    .line 106
    .line 107
    new-instance v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;

    .line 108
    .line 109
    invoke-direct {v1, v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1, p2, v1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p1}, LI2/d0;->K()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {p1}, LI2/d0;->H()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    const/4 p2, 0x0

    .line 134
    const/4 v0, 0x1

    .line 135
    invoke-static {p0, p1, p2, v0, p2}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    return-void
.end method

.method public final p0()V
    .locals 3

    .line 1
    sget v0, Le/f;->D0:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-static {p0, v0, v1, v2, v1}, LZ4/k;->p(LZ4/k;ILandroid/os/Bundle;ILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final q0()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI2/d0;->o()Lg5/l;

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
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$g;

    .line 19
    .line 20
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$g;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 21
    .line 22
    .line 23
    new-instance v3, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;

    .line 24
    .line 25
    invoke-direct {v3, v2}, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1, v3}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final r0()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI2/d0;->t()Lg5/l;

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
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$h;

    .line 19
    .line 20
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$h;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 21
    .line 22
    .line 23
    new-instance v3, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;

    .line 24
    .line 25
    invoke-direct {v3, v2}, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1, v3}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final s0()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI2/d0;->u()Lg5/l;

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
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$i;

    .line 19
    .line 20
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$i;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 21
    .line 22
    .line 23
    new-instance v3, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;

    .line 24
    .line 25
    invoke-direct {v3, v2}, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1, v3}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final t0()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI2/d0;->x()Lg5/l;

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
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$j;

    .line 19
    .line 20
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$j;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 21
    .line 22
    .line 23
    new-instance v3, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;

    .line 24
    .line 25
    invoke-direct {v3, v2}, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1, v3}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final u0()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->n0()LI2/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI2/d0;->B()Lg5/l;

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
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$k;

    .line 19
    .line 20
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$k;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 21
    .line 22
    .line 23
    new-instance v3, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;

    .line 24
    .line 25
    invoke-direct {v3, v2}, Lcom/adguard/android/ui/fragment/UpdatesFragment$n;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1, v3}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final v0(Landroid/view/View;)V
    .locals 7

    .line 1
    sget v0, Le/f;->f1:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "findViewById(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    const-string v0, "updateApplicationView"

    .line 19
    .line 20
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    :cond_0
    sget v2, Le/l;->jE:I

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->i0()LD1/a;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v1}, LD1/a;->c()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    const/4 v5, 0x4

    .line 39
    const/4 v6, 0x0

    .line 40
    const/4 v4, 0x0

    .line 41
    move-object v1, p0

    .line 42
    invoke-static/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v0, LJ5/b;

    .line 50
    .line 51
    new-instance v1, Ljava/lang/Object;

    .line 52
    .line 53
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-direct {v0, v1}, LJ5/b;-><init>(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$a;->Latest:Lcom/adguard/android/ui/fragment/UpdatesFragment$a;

    .line 60
    .line 61
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$o;

    .line 62
    .line 63
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$o;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$a;->Checking:Lcom/adguard/android/ui/fragment/UpdatesFragment$a;

    .line 71
    .line 72
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$p;

    .line 73
    .line 74
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$p;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$a;->UpdateAvailable:Lcom/adguard/android/ui/fragment/UpdatesFragment$a;

    .line 82
    .line 83
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;

    .line 84
    .line 85
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$q;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$a;->Error:Lcom/adguard/android/ui/fragment/UpdatesFragment$a;

    .line 93
    .line 94
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;

    .line 95
    .line 96
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$r;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1}, LJ5/b;->b()LJ5/a;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->x:LJ5/a;

    .line 108
    .line 109
    return-void
.end method

.method public final w0(Landroid/view/View;)V
    .locals 2

    .line 1
    sget v0, Le/f;->a2:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Landroid/widget/Button;

    .line 9
    .line 10
    new-instance v1, LP1/J0;

    .line 11
    .line 12
    invoke-direct {v1, p0}, LP1/J0;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 16
    .line 17
    .line 18
    const-string v1, "apply(...)"

    .line 19
    .line 20
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->r:Landroid/widget/Button;

    .line 24
    .line 25
    return-void
.end method

.method public final y0(Landroid/view/View;)V
    .locals 3

    .line 1
    sget v0, Le/f;->d3:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "findViewById(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 15
    .line 16
    new-instance v1, LJ5/b;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    const-string v0, "updateDnsFiltersView"

    .line 21
    .line 22
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    :cond_0
    invoke-direct {v1, v0}, LJ5/b;-><init>(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->Latest:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 30
    .line 31
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$s;

    .line 32
    .line 33
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$s;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v0, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->InProgress:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 41
    .line 42
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$t;

    .line 43
    .line 44
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$t;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->Updated:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 52
    .line 53
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$u;

    .line 54
    .line 55
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$u;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->Error:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 63
    .line 64
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$v;

    .line 65
    .line 66
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$v;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->NotAvailable:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 74
    .line 75
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$w;

    .line 76
    .line 77
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$w;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, LJ5/b;->b()LJ5/a;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->A:LJ5/a;

    .line 89
    .line 90
    return-void
.end method

.method public final z0(Landroid/view/View;)V
    .locals 3

    .line 1
    sget v0, Le/f;->D3:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "findViewById(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->w:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 15
    .line 16
    new-instance v1, LJ5/b;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    const-string v0, "updateExtensionsView"

    .line 21
    .line 22
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    :cond_0
    invoke-direct {v1, v0}, LJ5/b;-><init>(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->Latest:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 30
    .line 31
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$x;

    .line 32
    .line 33
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$x;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v0, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->InProgress:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 41
    .line 42
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$y;

    .line 43
    .line 44
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$y;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->Updated:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 52
    .line 53
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$z;

    .line 54
    .line 55
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$z;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->Error:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 63
    .line 64
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$A;

    .line 65
    .line 66
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$A;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget-object v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->NotAvailable:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 74
    .line 75
    new-instance v2, Lcom/adguard/android/ui/fragment/UpdatesFragment$B;

    .line 76
    .line 77
    invoke-direct {v2, p1, p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$B;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, LJ5/b;->b()LJ5/a;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment;->B:LJ5/a;

    .line 89
    .line 90
    return-void
.end method
