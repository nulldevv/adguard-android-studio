.class public final Lcom/adguard/android/ui/fragment/HomeFragment;
.super LZ4/m;
.source "HomeFragment.kt"

# interfaces
.implements LB2/a;
.implements Lu2/f;
.implements Lb2/s;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/HomeFragment$a;,
        Lcom/adguard/android/ui/fragment/HomeFragment$b;,
        Lcom/adguard/android/ui/fragment/HomeFragment$c;,
        Lcom/adguard/android/ui/fragment/HomeFragment$d;,
        Lcom/adguard/android/ui/fragment/HomeFragment$e;,
        Lcom/adguard/android/ui/fragment/HomeFragment$f;,
        Lcom/adguard/android/ui/fragment/HomeFragment$g;,
        Lcom/adguard/android/ui/fragment/HomeFragment$h;,
        Lcom/adguard/android/ui/fragment/HomeFragment$i;,
        Lcom/adguard/android/ui/fragment/HomeFragment$j;,
        Lcom/adguard/android/ui/fragment/HomeFragment$k;,
        Lcom/adguard/android/ui/fragment/HomeFragment$l;,
        Lcom/adguard/android/ui/fragment/HomeFragment$m;,
        Lcom/adguard/android/ui/fragment/HomeFragment$n;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c8\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000e\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0017\u00a9\u0001\u00aa\u0001\u00ab\u0001\u00ac\u0001\u00ad\u0001\u00ae\u0001\u00af\u0001\u00b0\u0001\u00b1\u0001\u00b2\u0001hnsB\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008%\u0010\u001fJ\u0017\u0010&\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008&\u0010\u001fJ\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\'H\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008+\u0010\u0006J\u0019\u0010.\u001a\u00020\u00072\u0008\u0010-\u001a\u0004\u0018\u00010,H\u0002\u00a2\u0006\u0004\u0008.\u0010/J\u0017\u00101\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u000200H\u0002\u00a2\u0006\u0004\u00081\u00102J3\u0010:\u001a\u0002092\u0006\u00104\u001a\u0002032\u0006\u0010$\u001a\u00020\u001c2\u0012\u00108\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u0002070605H\u0002\u00a2\u0006\u0004\u0008:\u0010;J\u0015\u0010>\u001a\u0004\u0018\u00010=*\u00020<H\u0002\u00a2\u0006\u0004\u0008>\u0010?J\u0015\u0010@\u001a\u0004\u0018\u00010=*\u000207H\u0002\u00a2\u0006\u0004\u0008@\u0010AJ\u0015\u0010C\u001a\u0004\u0018\u00010B*\u000207H\u0002\u00a2\u0006\u0004\u0008C\u0010DJ\'\u0010J\u001a\u00020G2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020GH\u0002\u00a2\u0006\u0004\u0008J\u0010KJ\u0017\u0010M\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008M\u0010\u001fJ\u000f\u0010N\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008N\u0010\u0006J\u0019\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010P\u001a\u00020OH\u0002\u00a2\u0006\u0004\u0008R\u0010SJ-\u0010X\u001a\u0004\u0018\u00010\u001c2\u0006\u0010U\u001a\u00020T2\u0008\u0010W\u001a\u0004\u0018\u00010V2\u0008\u0010-\u001a\u0004\u0018\u00010,H\u0016\u00a2\u0006\u0004\u0008X\u0010YJ!\u0010Z\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001c2\u0008\u0010-\u001a\u0004\u0018\u00010,H\u0016\u00a2\u0006\u0004\u0008Z\u0010[J\u000f\u0010]\u001a\u00020\\H\u0016\u00a2\u0006\u0004\u0008]\u0010^J\u000f\u0010_\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008_\u0010\u0006J\u000f\u0010`\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008`\u0010\u0006J)\u0010e\u001a\u00020\u00072\u0006\u0010a\u001a\u00020G2\u0006\u0010b\u001a\u00020G2\u0008\u0010d\u001a\u0004\u0018\u00010cH\u0016\u00a2\u0006\u0004\u0008e\u0010fR\u001b\u0010l\u001a\u00020g8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008h\u0010i\u001a\u0004\u0008j\u0010kR\u001b\u0010q\u001a\u00020m8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008n\u0010i\u001a\u0004\u0008o\u0010pR\u001b\u0010v\u001a\u00020r8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008s\u0010i\u001a\u0004\u0008t\u0010uR\u001b\u0010{\u001a\u00020w8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008x\u0010i\u001a\u0004\u0008y\u0010zR\u001c\u0010\u0080\u0001\u001a\u00020|8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008}\u0010i\u001a\u0004\u0008~\u0010\u007fR \u0010\u0085\u0001\u001a\u00030\u0081\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\u0008\u0082\u0001\u0010i\u001a\u0006\u0008\u0083\u0001\u0010\u0084\u0001R \u0010\u008a\u0001\u001a\u00030\u0086\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\u0008\u0087\u0001\u0010i\u001a\u0006\u0008\u0088\u0001\u0010\u0089\u0001R \u0010\u008f\u0001\u001a\u00030\u008b\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\u0008\u008c\u0001\u0010i\u001a\u0006\u0008\u008d\u0001\u0010\u008e\u0001R \u0010\u0093\u0001\u001a\t\u0018\u00010\u0090\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0091\u0001\u0010\u0092\u0001R \u0010\u0097\u0001\u001a\t\u0018\u00010\u0094\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0095\u0001\u0010\u0096\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0099\u0001\u0010\u009a\u0001R\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009c\u0001\u0010\u009a\u0001R\u001a\u0010\u009f\u0001\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008j\u0010\u009e\u0001R\u001c\u0010\u00a3\u0001\u001a\u0005\u0018\u00010\u00a0\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a1\u0001\u0010\u00a2\u0001R#\u0010\u00a8\u0001\u001a\u000c\u0012\u0005\u0012\u00030\u00a5\u0001\u0018\u00010\u00a4\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a6\u0001\u0010\u00a7\u0001\u00a8\u0006\u00b3\u0001"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/HomeFragment;",
        "LZ4/m;",
        "LB2/a;",
        "Lu2/f;",
        "Lb2/s;",
        "<init>",
        "()V",
        "Le7/E;",
        "o0",
        "Lcom/adguard/android/ui/fragment/HomeFragment$j;",
        "expiredStrategy",
        "m0",
        "(Lcom/adguard/android/ui/fragment/HomeFragment$j;)V",
        "LI2/G$i$a$c;",
        "config",
        "A0",
        "(LI2/G$i$a$c;)V",
        "LI2/G$i;",
        "",
        "t0",
        "(LI2/G$i;)Ljava/lang/Object;",
        "LI2/G$k;",
        "configuration",
        "q0",
        "(LI2/G$k;)V",
        "LI2/G$i$c;",
        "C0",
        "(LI2/G$i$c;)V",
        "Landroid/view/View;",
        "sourceView",
        "z0",
        "(Landroid/view/View;)V",
        "y0",
        "LI2/G$i$b;",
        "B0",
        "(LI2/G$i$b;)V",
        "view",
        "s0",
        "n0",
        "Li/c;",
        "updateInfo",
        "x0",
        "(Li/c;)V",
        "r0",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "l0",
        "(Landroid/os/Bundle;)V",
        "LI2/G$i$d;",
        "D0",
        "(LI2/G$i$d;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "LC5/a;",
        "",
        "LI2/G$g;",
        "configsHolder",
        "LN4/Q;",
        "v0",
        "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;LC5/a;)LN4/Q;",
        "Lcom/adguard/android/model/Card;",
        "Ls2/n;",
        "G0",
        "(Lcom/adguard/android/model/Card;)Ls2/n;",
        "F0",
        "(LI2/G$g;)Ls2/n;",
        "Ls2/r;",
        "E0",
        "(LI2/G$g;)Ls2/r;",
        "Landroid/app/Activity;",
        "activity",
        "",
        "cardCount",
        "recyclerWidth",
        "b0",
        "(Landroid/app/Activity;II)I",
        "rootView",
        "w0",
        "u0",
        "Lz1/i;",
        "channel",
        "Lcom/adguard/android/ui/fragment/HomeFragment$e;",
        "c0",
        "(Lz1/i;)Lcom/adguard/android/ui/fragment/HomeFragment$e;",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "Lz/e;",
        "f0",
        "()Lz/e;",
        "onResume",
        "onDestroyView",
        "requestCode",
        "resultCode",
        "Landroid/content/Intent;",
        "data",
        "onActivityResult",
        "(IILandroid/content/Intent;)V",
        "Lm3/e;",
        "k",
        "Le7/g;",
        "w",
        "()Lm3/e;",
        "bus",
        "LI2/G;",
        "l",
        "k0",
        "()LI2/G;",
        "vm",
        "LD1/a;",
        "m",
        "e0",
        "()LD1/a;",
        "configurations",
        "LD1/h;",
        "n",
        "g0",
        "()LD1/h;",
        "links",
        "La1/a;",
        "o",
        "j0",
        "()La1/a;",
        "settingsManager",
        "LY2/c;",
        "p",
        "d0",
        "()LY2/c;",
        "appStoreDetector",
        "Lp0/a;",
        "q",
        "i0",
        "()Lp0/a;",
        "localizationManager",
        "LF5/f;",
        "r",
        "h0",
        "()LF5/f;",
        "localization",
        "Lcom/adguard/android/ui/fragment/HomeFragment$h;",
        "s",
        "Lcom/adguard/android/ui/fragment/HomeFragment$h;",
        "protectionConfigIconsWrapper",
        "Lcom/adguard/android/ui/fragment/HomeFragment$i;",
        "t",
        "Lcom/adguard/android/ui/fragment/HomeFragment$i;",
        "protectionsStatusViewsWrapper",
        "Landroid/widget/ImageView;",
        "u",
        "Landroid/widget/ImageView;",
        "update",
        "v",
        "developerTools",
        "LN4/Q;",
        "assistant",
        "Lx5/t;",
        "x",
        "Lx5/t;",
        "taskAutomaticQueue",
        "Landroidx/activity/result/ActivityResultLauncher;",
        "",
        "y",
        "Landroidx/activity/result/ActivityResultLauncher;",
        "notificationPermissionLauncher",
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

.field public final n:Le7/g;

.field public final o:Le7/g;

.field public final p:Le7/g;

.field public final q:Le7/g;

.field public final r:Le7/g;

.field public s:Lcom/adguard/android/ui/fragment/HomeFragment$h;

.field public t:Lcom/adguard/android/ui/fragment/HomeFragment$i;

.field public u:Landroid/widget/ImageView;

.field public v:Landroid/widget/ImageView;

.field public w:LN4/Q;

.field public x:Lx5/t;

.field public y:Landroidx/activity/result/ActivityResultLauncher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/ActivityResultLauncher<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LZ4/m;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$J;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$J;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->k:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$Q;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$Q;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Lcom/adguard/android/ui/fragment/HomeFragment$R;

    .line 24
    .line 25
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/HomeFragment$R;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 26
    .line 27
    .line 28
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 29
    .line 30
    new-instance v4, Lcom/adguard/android/ui/fragment/HomeFragment$S;

    .line 31
    .line 32
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/HomeFragment$S;-><init>(Lt7/a;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const-class v3, LI2/G;

    .line 40
    .line 41
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    new-instance v4, Lcom/adguard/android/ui/fragment/HomeFragment$T;

    .line 46
    .line 47
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/HomeFragment$T;-><init>(Le7/g;)V

    .line 48
    .line 49
    .line 50
    new-instance v5, Lcom/adguard/android/ui/fragment/HomeFragment$U;

    .line 51
    .line 52
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/HomeFragment$U;-><init>(Lt7/a;Le7/g;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->l:Le7/g;

    .line 60
    .line 61
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$K;

    .line 62
    .line 63
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$K;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->m:Le7/g;

    .line 71
    .line 72
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$L;

    .line 73
    .line 74
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$L;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->n:Le7/g;

    .line 82
    .line 83
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$M;

    .line 84
    .line 85
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$M;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->o:Le7/g;

    .line 93
    .line 94
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$N;

    .line 95
    .line 96
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$N;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->p:Le7/g;

    .line 104
    .line 105
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$O;

    .line 106
    .line 107
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$O;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->q:Le7/g;

    .line 115
    .line 116
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$P;

    .line 117
    .line 118
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$P;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->r:Le7/g;

    .line 126
    .line 127
    return-void
.end method

.method public static final synthetic A(Lcom/adguard/android/ui/fragment/HomeFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->w:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/HomeFragment;)LD1/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->e0()LD1/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/HomeFragment;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->v:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/HomeFragment;)LD1/h;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->g0()LD1/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/HomeFragment;)LF5/f;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->h0()LF5/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/HomeFragment;)Lp0/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->i0()Lp0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/HomeFragment;)Lcom/adguard/android/ui/fragment/HomeFragment$h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->s:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/HomeFragment;)Lcom/adguard/android/ui/fragment/HomeFragment$i;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->t:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/HomeFragment;)Lx5/t;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->x:Lx5/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/HomeFragment;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->u:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/HomeFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/HomeFragment;[IILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LZ4/k;->s([IILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/HomeFragment;Lcom/adguard/android/ui/fragment/HomeFragment$j;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->m0(Lcom/adguard/android/ui/fragment/HomeFragment$j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/HomeFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->o0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic P(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$k;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->q0(LI2/G$k;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Q(Lcom/adguard/android/ui/fragment/HomeFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->r0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic R(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->s0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic S(Lcom/adguard/android/ui/fragment/HomeFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->w:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic T(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->t0(LI2/G$i;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic U(Lcom/adguard/android/ui/fragment/HomeFragment;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;LC5/a;)LN4/Q;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/HomeFragment;->v0(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;LC5/a;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic V(Lcom/adguard/android/ui/fragment/HomeFragment;Li/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->x0(Li/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic W(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->y0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic X(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->z0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Y(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$g;)Ls2/r;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->E0(LI2/G$g;)Ls2/r;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic Z(Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$g;)Ls2/n;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->F0(LI2/G$g;)Ls2/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic a0(Lcom/adguard/android/ui/fragment/HomeFragment;Lcom/adguard/android/model/Card;)Ls2/n;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->G0(Lcom/adguard/android/model/Card;)Ls2/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final e0()LD1/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->m:Le7/g;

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

.method private final g0()LD1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->n:Le7/g;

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

.method private final h0()LF5/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->r:Le7/g;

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

.method private final i0()Lp0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->q:Le7/g;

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

.method private final j0()La1/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->o:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, La1/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final p0(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$view"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    const-string p2, "android.permission.POST_NOTIFICATIONS"

    .line 18
    .line 19
    invoke-virtual {p0, p2}, Landroidx/fragment/app/Fragment;->shouldShowRequestPermissionRationale(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->n0(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method private final w()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->k:Le7/g;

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

.method public static synthetic x(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/HomeFragment;->p0(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;Ljava/lang/Boolean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic y(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/app/Activity;II)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/HomeFragment;->b0(Landroid/app/Activity;II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic z(Lcom/adguard/android/ui/fragment/HomeFragment;)LY2/c;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->d0()LY2/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final z0(Landroid/view/View;)V
    .locals 3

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
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->x:Lx5/t;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    new-instance v2, Lcom/adguard/android/ui/fragment/HomeFragment$E;

    .line 14
    .line 15
    invoke-direct {v2, v0, p1, p0}, Lcom/adguard/android/ui/fragment/HomeFragment$E;-><init>(Landroidx/fragment/app/FragmentActivity;Landroid/view/View;Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lx5/t;->c(Lkotlin/jvm/functions/Function1;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final A0(LI2/G$i$a$c;)V
    .locals 3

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
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->x:Lx5/t;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    new-instance v2, Lcom/adguard/android/ui/fragment/HomeFragment$F;

    .line 14
    .line 15
    invoke-direct {v2, v0, p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$F;-><init>(Landroidx/fragment/app/FragmentActivity;Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$a$c;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lx5/t;->c(Lkotlin/jvm/functions/Function1;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final B0(LI2/G$i$b;)V
    .locals 3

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
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->x:Lx5/t;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    new-instance v2, Lcom/adguard/android/ui/fragment/HomeFragment$G;

    .line 14
    .line 15
    invoke-direct {v2, v0, p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$G;-><init>(Landroidx/fragment/app/FragmentActivity;Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$b;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lx5/t;->c(Lkotlin/jvm/functions/Function1;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final C0(LI2/G$i$c;)V
    .locals 3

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
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->x:Lx5/t;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    new-instance v2, Lcom/adguard/android/ui/fragment/HomeFragment$H;

    .line 14
    .line 15
    invoke-direct {v2, v0, p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$H;-><init>(Landroidx/fragment/app/FragmentActivity;Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$c;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lx5/t;->c(Lkotlin/jvm/functions/Function1;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final D0(LI2/G$i$d;)V
    .locals 3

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
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->x:Lx5/t;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    new-instance v2, Lcom/adguard/android/ui/fragment/HomeFragment$I;

    .line 14
    .line 15
    invoke-direct {v2, v0, p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$I;-><init>(Landroidx/fragment/app/FragmentActivity;Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i$d;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lx5/t;->c(Lkotlin/jvm/functions/Function1;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final E0(LI2/G$g;)Ls2/r;
    .locals 3

    .line 1
    instance-of v0, p1, LI2/G$g$f$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ls2/r$a;

    .line 6
    .line 7
    check-cast p1, LI2/G$g$f$a;

    .line 8
    .line 9
    invoke-virtual {p1}, LI2/G$g$f;->c()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    invoke-direct {v0, v1, v2}, Ls2/r$a;-><init>(J)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    instance-of v0, p1, LI2/G$g$f$c;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    new-instance v0, Ls2/r$d;

    .line 22
    .line 23
    check-cast p1, LI2/G$g$f$c;

    .line 24
    .line 25
    invoke-virtual {p1}, LI2/G$g$f;->c()J

    .line 26
    .line 27
    .line 28
    move-result-wide v1

    .line 29
    invoke-direct {v0, v1, v2}, Ls2/r$d;-><init>(J)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    instance-of v0, p1, LI2/G$g$f$b;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    new-instance v0, Ls2/r$c;

    .line 38
    .line 39
    check-cast p1, LI2/G$g$f$b;

    .line 40
    .line 41
    invoke-virtual {p1}, LI2/G$g$f;->c()J

    .line 42
    .line 43
    .line 44
    move-result-wide v1

    .line 45
    invoke-direct {v0, v1, v2}, Ls2/r$c;-><init>(J)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    instance-of v0, p1, LI2/G$g$g;

    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    new-instance v0, Ls2/r$e;

    .line 54
    .line 55
    check-cast p1, LI2/G$g$g;

    .line 56
    .line 57
    invoke-virtual {p1}, LI2/G$g$g;->c()Ls2/x;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-direct {v0, p1}, Ls2/r$e;-><init>(Ls2/x;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    const/4 v0, 0x0

    .line 66
    :goto_0
    return-object v0
.end method

.method public final F0(LI2/G$g;)Ls2/n;
    .locals 0

    .line 1
    invoke-virtual {p1}, LI2/G$g;->a()Lcom/adguard/android/model/Card;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->G0(Lcom/adguard/android/model/Card;)Ls2/n;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return-object p1
.end method

.method public final G0(Lcom/adguard/android/model/Card;)Ls2/n;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/HomeFragment$n;->a:[I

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
    const/4 p1, 0x0

    .line 13
    goto :goto_0

    .line 14
    :pswitch_0
    sget-object p1, Ls2/n;->StatisticsSavedData:Ls2/n;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :pswitch_1
    sget-object p1, Ls2/n;->StatisticsTrackersBlocked:Ls2/n;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :pswitch_2
    sget-object p1, Ls2/n;->StatisticsAdsBlocked:Ls2/n;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :pswitch_3
    sget-object p1, Ls2/n;->WatchVideosAdFree:Ls2/n;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :pswitch_4
    sget-object p1, Ls2/n;->MorePrivacyTools:Ls2/n;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :pswitch_5
    sget-object p1, Ls2/n;->UnlockAdvancedFeatures:Ls2/n;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :pswitch_6
    sget-object p1, Ls2/n;->BackgroundWork:Ls2/n;

    .line 33
    .line 34
    :goto_0
    return-object p1

    .line 35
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

.method public final b0(Landroid/app/Activity;II)I
    .locals 5

    .line 1
    sget v0, Le/b;->n:I

    .line 2
    .line 3
    invoke-static {p1, v0}, Ly3/f;->d(Landroid/content/Context;I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sget v1, Le/b;->m:I

    .line 8
    .line 9
    invoke-static {p1, v1}, Ly3/f;->d(Landroid/content/Context;I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    add-int/lit8 v1, p2, 0x1

    .line 14
    .line 15
    mul-int/2addr v1, v0

    .line 16
    sub-int v1, p3, v1

    .line 17
    .line 18
    div-int/2addr v1, p2

    .line 19
    const/4 v2, 0x0

    .line 20
    move v3, p3

    .line 21
    :goto_0
    if-ge v2, p2, :cond_0

    .line 22
    .line 23
    add-int v4, p1, v0

    .line 24
    .line 25
    sub-int/2addr v3, v4

    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    add-int/2addr v3, v0

    .line 30
    if-lez v3, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    mul-int/lit8 p1, v0, 0x3

    .line 34
    .line 35
    sub-int/2addr p3, p1

    .line 36
    div-int/lit8 p3, p3, 0x2

    .line 37
    .line 38
    sub-int v1, p3, v0

    .line 39
    .line 40
    :goto_1
    return v1
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->f0()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final c0(Lz1/i;)Lcom/adguard/android/ui/fragment/HomeFragment$e;
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->j0()La1/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, La1/a;->e()Lcom/adguard/android/storage/Theme;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/adguard/android/storage/Theme;->SystemDynamic:Lcom/adguard/android/storage/Theme;

    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    const/4 v3, 0x3

    .line 13
    const/4 v4, 0x2

    .line 14
    const/4 v5, 0x1

    .line 15
    if-ne v0, v1, :cond_3

    .line 16
    .line 17
    sget-object v0, Lcom/adguard/android/ui/fragment/HomeFragment$n;->b:[I

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    aget p1, v0, p1

    .line 24
    .line 25
    if-eq p1, v5, :cond_2

    .line 26
    .line 27
    if-eq p1, v4, :cond_1

    .line 28
    .line 29
    if-eq p1, v3, :cond_1

    .line 30
    .line 31
    if-ne p1, v2, :cond_0

    .line 32
    .line 33
    new-instance p1, Lcom/adguard/android/ui/fragment/HomeFragment$e$b;

    .line 34
    .line 35
    sget v0, Le/e;->x:I

    .line 36
    .line 37
    sget v1, Le/e;->y:I

    .line 38
    .line 39
    invoke-direct {p1, v0, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$e$b;-><init>(II)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    new-instance p1, Le7/l;

    .line 44
    .line 45
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 46
    .line 47
    .line 48
    throw p1

    .line 49
    :cond_1
    new-instance p1, Lcom/adguard/android/ui/fragment/HomeFragment$e$b;

    .line 50
    .line 51
    sget v0, Le/e;->s:I

    .line 52
    .line 53
    sget v1, Le/e;->t:I

    .line 54
    .line 55
    invoke-direct {p1, v0, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$e$b;-><init>(II)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    new-instance p1, Lcom/adguard/android/ui/fragment/HomeFragment$e$b;

    .line 60
    .line 61
    sget v0, Le/e;->u:I

    .line 62
    .line 63
    sget v1, Le/e;->v:I

    .line 64
    .line 65
    invoke-direct {p1, v0, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$e$b;-><init>(II)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    sget-object v0, Lcom/adguard/android/ui/fragment/HomeFragment$n;->b:[I

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    aget p1, v0, p1

    .line 76
    .line 77
    if-eq p1, v5, :cond_6

    .line 78
    .line 79
    if-eq p1, v4, :cond_5

    .line 80
    .line 81
    if-eq p1, v3, :cond_5

    .line 82
    .line 83
    if-ne p1, v2, :cond_4

    .line 84
    .line 85
    new-instance p1, Lcom/adguard/android/ui/fragment/HomeFragment$e$a;

    .line 86
    .line 87
    sget v0, Le/e;->w:I

    .line 88
    .line 89
    invoke-direct {p1, v0}, Lcom/adguard/android/ui/fragment/HomeFragment$e$a;-><init>(I)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    new-instance p1, Le7/l;

    .line 94
    .line 95
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 96
    .line 97
    .line 98
    throw p1

    .line 99
    :cond_5
    new-instance p1, Lcom/adguard/android/ui/fragment/HomeFragment$e$a;

    .line 100
    .line 101
    sget v0, Le/e;->r:I

    .line 102
    .line 103
    invoke-direct {p1, v0}, Lcom/adguard/android/ui/fragment/HomeFragment$e$a;-><init>(I)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_6
    new-instance p1, Lcom/adguard/android/ui/fragment/HomeFragment$e$a;

    .line 108
    .line 109
    sget v0, Le/e;->q:I

    .line 110
    .line 111
    invoke-direct {p1, v0}, Lcom/adguard/android/ui/fragment/HomeFragment$e$a;-><init>(I)V

    .line 112
    .line 113
    .line 114
    :goto_0
    return-object p1
.end method

.method public final d0()LY2/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->p:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LY2/c;

    .line 8
    .line 9
    return-object v0
.end method

.method public f0()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->HomeScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k0()LI2/G;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->l:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/G;

    .line 8
    .line 9
    return-object v0
.end method

.method public final l0(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 p1, 0x0

    .line 16
    :goto_0
    if-nez p1, :cond_2

    .line 17
    .line 18
    return-void

    .line 19
    :cond_2
    const/4 v0, 0x0

    .line 20
    const-string v1, "start_protection"

    .line 21
    .line 22
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, LI2/G;->L0()V

    .line 33
    .line 34
    .line 35
    :cond_3
    invoke-virtual {p1, v1}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final m0(Lcom/adguard/android/ui/fragment/HomeFragment$j;)V
    .locals 10

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/HomeFragment$j$a;->a:Lcom/adguard/android/ui/fragment/HomeFragment$j$a;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p1, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$b;->License:Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$b;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, Lcom/adguard/android/ui/fragment/HomeFragment$j$b;->a:Lcom/adguard/android/ui/fragment/HomeFragment$j$b;

    .line 13
    .line 14
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_3

    .line 19
    .line 20
    sget-object p1, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$b;->Trial:Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$b;

    .line 21
    .line 22
    :goto_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, LI2/G;->W()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->o0()V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 v1, 0x1

    .line 37
    if-ne v0, v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, LI2/G;->P()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    sget-object v1, Lg5/k;->a:Lg5/k;

    .line 50
    .line 51
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    new-instance v4, Landroid/os/Bundle;

    .line 56
    .line 57
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v0, "expired_type_key"

    .line 61
    .line 62
    invoke-virtual {v4, v0, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->f0()Lz/e;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-static {v4, p1}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 70
    .line 71
    .line 72
    sget-object p1, Le7/E;->a:Le7/E;

    .line 73
    .line 74
    const/16 v8, 0x38

    .line 75
    .line 76
    const/4 v9, 0x0

    .line 77
    const-class v3, Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;

    .line 78
    .line 79
    const/4 v5, 0x0

    .line 80
    const/4 v6, 0x0

    .line 81
    const/4 v7, 0x0

    .line 82
    invoke-static/range {v1 .. v9}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    :goto_1
    return-void

    .line 86
    :cond_3
    new-instance p1, Le7/l;

    .line 87
    .line 88
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 89
    .line 90
    .line 91
    throw p1
.end method

.method public final n0(Landroid/view/View;)V
    .locals 4

    .line 1
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "getContext(...)"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    new-array v2, v2, [Le7/n;

    .line 14
    .line 15
    new-instance v3, Lcom/adguard/android/ui/fragment/HomeFragment$o;

    .line 16
    .line 17
    invoke-direct {v3, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$o;-><init>(Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1, v2, v3}, Lg5/k;->o(Landroid/content/Context;[Le7/n;Lt7/a;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final o0()V
    .locals 9

    .line 1
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v3, Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "promo_shown"

    .line 13
    .line 14
    const/4 v4, 0x1

    .line 15
    invoke-virtual {v3, v2, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->f0()Lz/e;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-static {v3, v2}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    sget-object v2, Le7/E;->a:Le7/E;

    .line 26
    .line 27
    const/16 v7, 0x38

    .line 28
    .line 29
    const/4 v8, 0x0

    .line 30
    const-class v2, Lcom/adguard/android/ui/activity/PromoActivity;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x0

    .line 35
    invoke-static/range {v0 .. v8}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/Fragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/16 p3, 0x7b

    .line 5
    .line 6
    if-eq p1, p3, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 p1, -0x1

    .line 10
    const/4 p3, 0x1

    .line 11
    if-eq p2, p1, :cond_2

    .line 12
    .line 13
    if-eqz p2, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-wide/16 v0, 0x0

    .line 21
    .line 22
    const/4 p2, 0x0

    .line 23
    invoke-static {p1, v0, v1, p3, p2}, LI2/G;->p0(LI2/G;JILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->w()Lm3/e;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    sget-object p2, LJ/d;->a:LJ/d;

    .line 32
    .line 33
    const-class v0, LJ/d;

    .line 34
    .line 35
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {p1, v0, p2}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1, p3}, LI2/G;->q0(Z)V

    .line 47
    .line 48
    .line 49
    :goto_0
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
    sget p3, Le/g;->V0:I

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
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->w:LN4/Q;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->y:Landroidx/activity/result/ActivityResultLauncher;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->x:Lx5/t;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, Lx5/t;->d()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->x:Lx5/t;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->t:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->w()V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LI2/G;->r0()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, LI2/G;->t0()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, LI2/G;->v0()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, LI2/G;->s0()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, LI2/G;->m0()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->f0()Lz/e;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, LI2/G;->u0(Lz/e;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->r0()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, LI2/G;->a0()LI2/G$j;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, LI2/G$j;->l()V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 11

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
    new-instance v0, Landroidx/activity/result/contract/ActivityResultContracts$RequestPermission;

    .line 10
    .line 11
    invoke-direct {v0}, Landroidx/activity/result/contract/ActivityResultContracts$RequestPermission;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v1, LP1/l;

    .line 15
    .line 16
    invoke-direct {v1, p0, p1}, LP1/l;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0, v1}, Landroidx/fragment/app/Fragment;->registerForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->y:Landroidx/activity/result/ActivityResultLauncher;

    .line 24
    .line 25
    sget v0, Le/f;->x7:I

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "findViewById(...)"

    .line 32
    .line 33
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 37
    .line 38
    sget v2, Le/f;->U7:I

    .line 39
    .line 40
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->w0(Landroid/view/View;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->u0()V

    .line 53
    .line 54
    .line 55
    new-instance v1, Lcom/adguard/android/ui/fragment/HomeFragment$i;

    .line 56
    .line 57
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V

    .line 58
    .line 59
    .line 60
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->t:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    .line 61
    .line 62
    new-instance v1, Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 63
    .line 64
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$h;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V

    .line 65
    .line 66
    .line 67
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->s:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 68
    .line 69
    sget v5, Le/f;->L9:I

    .line 70
    .line 71
    sget v6, Le/f;->P:I

    .line 72
    .line 73
    new-instance v8, Lcom/adguard/android/ui/fragment/HomeFragment$p;

    .line 74
    .line 75
    invoke-direct {v8, p0}, Lcom/adguard/android/ui/fragment/HomeFragment$p;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 76
    .line 77
    .line 78
    const/4 v9, 0x4

    .line 79
    const/4 v10, 0x0

    .line 80
    const/4 v7, 0x0

    .line 81
    move-object v3, p0

    .line 82
    move-object v4, p1

    .line 83
    invoke-static/range {v3 .. v10}, LZ4/k;->m(LZ4/k;Landroid/view/View;IILt7/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Landroid/widget/ImageView;

    .line 88
    .line 89
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->u:Landroid/widget/ImageView;

    .line 90
    .line 91
    sget v5, Le/f;->R2:I

    .line 92
    .line 93
    sget v6, Le/f;->t4:I

    .line 94
    .line 95
    const/16 v9, 0xc

    .line 96
    .line 97
    const/4 v8, 0x0

    .line 98
    invoke-static/range {v3 .. v10}, LZ4/k;->m(LZ4/k;Landroid/view/View;IILt7/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    check-cast v1, Landroid/widget/ImageView;

    .line 103
    .line 104
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->v:Landroid/widget/ImageView;

    .line 105
    .line 106
    const/4 v3, 0x0

    .line 107
    if-nez v1, :cond_0

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_0
    invoke-virtual {v1, v3}, Landroid/view/View;->setEnabled(Z)V

    .line 111
    .line 112
    .line 113
    :goto_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v1}, LI2/G;->T()Lg5/l;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    const-string v5, "getViewLifecycleOwner(...)"

    .line 126
    .line 127
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    new-instance v6, Lcom/adguard/android/ui/fragment/HomeFragment$q;

    .line 131
    .line 132
    invoke-direct {v6, p0}, Lcom/adguard/android/ui/fragment/HomeFragment$q;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 133
    .line 134
    .line 135
    new-instance v7, Lcom/adguard/android/ui/fragment/b$b;

    .line 136
    .line 137
    invoke-direct {v7, v6}, Lcom/adguard/android/ui/fragment/b$b;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, v4, v7}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v1}, LI2/G;->M()Lg5/l;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    new-instance v6, Lcom/adguard/android/ui/fragment/HomeFragment$r;

    .line 159
    .line 160
    invoke-direct {v6, p0, v2, p1, v0}, Lcom/adguard/android/ui/fragment/HomeFragment$r;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 161
    .line 162
    .line 163
    new-instance v0, Lcom/adguard/android/ui/fragment/b$b;

    .line 164
    .line 165
    invoke-direct {v0, v6}, Lcom/adguard/android/ui/fragment/b$b;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v1, v4, v0}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {v0}, LI2/G;->Z()Lg5/l;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-static {v1, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    new-instance v2, Lcom/adguard/android/ui/fragment/HomeFragment$s;

    .line 187
    .line 188
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/HomeFragment$s;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 189
    .line 190
    .line 191
    new-instance v4, Lcom/adguard/android/ui/fragment/b$b;

    .line 192
    .line 193
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/b$b;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v0, v1, v4}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 197
    .line 198
    .line 199
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->t:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    .line 200
    .line 201
    if-eqz v0, :cond_1

    .line 202
    .line 203
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-virtual {v1}, LI2/G;->I()LC5/a;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-virtual {v0, p1, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->p(Landroid/view/View;LC5/a;)V

    .line 212
    .line 213
    .line 214
    :cond_1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    invoke-virtual {v0}, LI2/G;->X()Lg5/l;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-static {v1, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    new-instance v2, Lcom/adguard/android/ui/fragment/HomeFragment$t;

    .line 230
    .line 231
    invoke-direct {v2, p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$t;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V

    .line 232
    .line 233
    .line 234
    new-instance p1, Lcom/adguard/android/ui/fragment/b$b;

    .line 235
    .line 236
    invoke-direct {p1, v2}, Lcom/adguard/android/ui/fragment/b$b;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v0, v1, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    invoke-virtual {p1}, LI2/G;->R()Lg5/l;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-static {v0, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    new-instance v1, Lcom/adguard/android/ui/fragment/HomeFragment$u;

    .line 258
    .line 259
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/HomeFragment$u;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 260
    .line 261
    .line 262
    new-instance v2, Lcom/adguard/android/ui/fragment/b$b;

    .line 263
    .line 264
    invoke-direct {v2, v1}, Lcom/adguard/android/ui/fragment/b$b;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {p1, v0, v2}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 268
    .line 269
    .line 270
    new-instance p1, Lx5/t;

    .line 271
    .line 272
    invoke-direct {p1}, Lx5/t;-><init>()V

    .line 273
    .line 274
    .line 275
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->x:Lx5/t;

    .line 276
    .line 277
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 278
    .line 279
    .line 280
    move-result-object p1

    .line 281
    invoke-virtual {p1}, LI2/G;->a0()LI2/G$j;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    invoke-virtual {p1}, LI2/G$j;->h()Lg5/l;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    invoke-static {v0, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    new-instance v1, Lcom/adguard/android/ui/fragment/HomeFragment$v;

    .line 297
    .line 298
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/HomeFragment$v;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 299
    .line 300
    .line 301
    new-instance v2, Lcom/adguard/android/ui/fragment/b$b;

    .line 302
    .line 303
    invoke-direct {v2, v1}, Lcom/adguard/android/ui/fragment/b$b;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {p1, v0, v2}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 310
    .line 311
    .line 312
    move-result-object p1

    .line 313
    invoke-virtual {p1}, LI2/G;->L()Lg5/l;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    invoke-static {v0, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    new-instance v1, Lcom/adguard/android/ui/fragment/HomeFragment$w;

    .line 325
    .line 326
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/HomeFragment$w;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 327
    .line 328
    .line 329
    new-instance v2, Lcom/adguard/android/ui/fragment/b$b;

    .line 330
    .line 331
    invoke-direct {v2, v1}, Lcom/adguard/android/ui/fragment/b$b;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {p1, v0, v2}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 338
    .line 339
    .line 340
    move-result-object p1

    .line 341
    invoke-virtual {p1, v3}, LI2/G;->q0(Z)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/HomeFragment;->l0(Landroid/os/Bundle;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    const/4 p2, 0x1

    .line 352
    const/4 v0, 0x0

    .line 353
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    return-void
.end method

.method public final q0(LI2/G$k;)V
    .locals 2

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
    invoke-virtual {p1}, LI2/G$k;->a()LJ/l;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, LJ/l;->e()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p1}, LI2/G$k;->b()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    new-instance v0, La5/h;

    .line 32
    .line 33
    invoke-direct {v0, p1}, La5/h;-><init>(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    sget p1, Le/l;->Tc:I

    .line 37
    .line 38
    invoke-virtual {v0, p1}, La5/b;->r(I)La5/b;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, La5/h;

    .line 43
    .line 44
    sget v0, Le/l;->Qc:I

    .line 45
    .line 46
    new-instance v1, Lcom/adguard/android/ui/fragment/HomeFragment$x;

    .line 47
    .line 48
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/HomeFragment$x;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0, v1}, La5/e;->D(ILkotlin/jvm/functions/Function1;)La5/e;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, La5/h;

    .line 56
    .line 57
    invoke-virtual {p1}, La5/b;->y()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_2
    invoke-virtual {p1}, LI2/G$k;->b()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_3

    .line 66
    .line 67
    return-void

    .line 68
    :cond_3
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->x:Lx5/t;

    .line 69
    .line 70
    if-nez p1, :cond_4

    .line 71
    .line 72
    return-void

    .line 73
    :cond_4
    new-instance v1, Lcom/adguard/android/ui/fragment/HomeFragment$y;

    .line 74
    .line 75
    invoke-direct {v1, p0, v0}, Lcom/adguard/android/ui/fragment/HomeFragment$y;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;Landroidx/fragment/app/FragmentActivity;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v1}, Lx5/t;->c(Lkotlin/jvm/functions/Function1;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public final r0()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-wide/16 v1, 0x5dc

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, LI2/G;->o0(J)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final s0(Landroid/view/View;)V
    .locals 1

    .line 1
    sget-object v0, Lk3/a;->a:Lk3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk3/a;->i()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->y:Landroidx/activity/result/ActivityResultLauncher;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    const-string v0, "android.permission.POST_NOTIFICATIONS"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroidx/activity/result/ActivityResultLauncher;->launch(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->n0(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    return-void
.end method

.method public final t0(LI2/G$i;)Ljava/lang/Object;
    .locals 3

    .line 1
    instance-of v0, p1, LI2/G$i$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LI2/G$i$d;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->D0(LI2/G$i$d;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    instance-of v0, p1, LI2/G$i$c;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast p1, LI2/G$i$c;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->C0(LI2/G$i$c;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    instance-of v0, p1, LI2/G$i$b;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    check-cast p1, LI2/G$i$b;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->B0(LI2/G$i$b;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    instance-of v0, p1, LI2/G$i$a$c;

    .line 32
    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    check-cast p1, LI2/G$i$a$c;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment;->A0(LI2/G$i$a$c;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    instance-of v0, p1, LI2/G$i$a$a;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    if-eqz v0, :cond_6

    .line 45
    .line 46
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_4

    .line 51
    .line 52
    return-object v1

    .line 53
    :cond_4
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->x:Lx5/t;

    .line 54
    .line 55
    if-nez v2, :cond_5

    .line 56
    .line 57
    return-object v1

    .line 58
    :cond_5
    new-instance v1, Lcom/adguard/android/ui/fragment/HomeFragment$z;

    .line 59
    .line 60
    invoke-direct {v1, v0, p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$z;-><init>(Landroidx/fragment/app/FragmentActivity;Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v1}, Lx5/t;->c(Lkotlin/jvm/functions/Function1;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_6
    instance-of v0, p1, LI2/G$i$a$b;

    .line 68
    .line 69
    if-eqz v0, :cond_9

    .line 70
    .line 71
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-nez v0, :cond_7

    .line 76
    .line 77
    return-object v1

    .line 78
    :cond_7
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->x:Lx5/t;

    .line 79
    .line 80
    if-nez v2, :cond_8

    .line 81
    .line 82
    return-object v1

    .line 83
    :cond_8
    new-instance v1, Lcom/adguard/android/ui/fragment/HomeFragment$A;

    .line 84
    .line 85
    invoke-direct {v1, v0, p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$A;-><init>(Landroidx/fragment/app/FragmentActivity;Lcom/adguard/android/ui/fragment/HomeFragment;LI2/G$i;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, v1}, Lx5/t;->c(Lkotlin/jvm/functions/Function1;)V

    .line 89
    .line 90
    .line 91
    :goto_0
    sget-object p1, Le7/E;->a:Le7/E;

    .line 92
    .line 93
    return-object p1

    .line 94
    :cond_9
    new-instance p1, Le7/l;

    .line 95
    .line 96
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 97
    .line 98
    .line 99
    throw p1
.end method

.method public final u0()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->e0()LD1/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LD1/a;->m()Lz1/i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/fragment/HomeFragment;->c0(Lz1/i;)Lcom/adguard/android/ui/fragment/HomeFragment$e;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    sget v2, Le/f;->w6:I

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Landroid/widget/ImageView;

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-interface {v0}, Lcom/adguard/android/ui/fragment/HomeFragment$e;->a()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public final v0(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;LC5/a;)LN4/Q;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "Landroid/view/View;",
            "LC5/a<",
            "Ljava/util/List<",
            "LI2/G$g;",
            ">;>;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    sget v0, Le/f;->U7:I

    .line 2
    .line 3
    sget-object v1, LN4/T;->HORIZONTAL:LN4/T;

    .line 4
    .line 5
    new-instance v2, Lcom/adguard/android/ui/fragment/HomeFragment$B;

    .line 6
    .line 7
    invoke-direct {v2, p0, p3, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$B;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;LC5/a;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p2, v0, v1, v2}, LN4/K;->a(Landroid/view/View;ILN4/T;Lkotlin/jvm/functions/Function1;)LN4/Q;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final w0(Landroid/view/View;)V
    .locals 4

    .line 1
    sget v0, Le/f;->f9:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget v1, Le/f;->X5:I

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Landroid/widget/ImageView;

    .line 14
    .line 15
    sget v2, Le/e;->Z0:I

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 18
    .line 19
    .line 20
    sget v1, Le/f;->B6:I

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Landroid/widget/TextView;

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    sget v3, Le/l;->xz:I

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    sget v1, Le/f;->m9:I

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/TextView;

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    sget v1, Le/l;->cc:I

    .line 54
    .line 55
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final x0(Li/c;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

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
    invoke-virtual {p1}, Li/c;->d()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Li/c;->c()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    sget p1, Le/l;->Hc:I

    .line 22
    .line 23
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {p0, p1, v1}, Landroidx/fragment/app/Fragment;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-string v1, "getString(...)"

    .line 32
    .line 33
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance v1, La5/h;

    .line 37
    .line 38
    invoke-direct {v1, v0}, La5/h;-><init>(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, p1}, La5/b;->v(Ljava/lang/String;)La5/b;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, La5/h;

    .line 46
    .line 47
    const/4 v0, -0x2

    .line 48
    invoke-virtual {p1, v0}, La5/b;->k(I)La5/b;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, La5/h;

    .line 53
    .line 54
    sget v0, Le/l;->Gc:I

    .line 55
    .line 56
    new-instance v1, Lcom/adguard/android/ui/fragment/HomeFragment$C;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/HomeFragment$C;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v0, v1}, La5/e;->D(ILkotlin/jvm/functions/Function1;)La5/e;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, La5/h;

    .line 66
    .line 67
    invoke-virtual {p1}, La5/b;->y()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->k0()LI2/G;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, LI2/G;->H()V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final y0(Landroid/view/View;)V
    .locals 3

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
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment;->x:Lx5/t;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    new-instance v2, Lcom/adguard/android/ui/fragment/HomeFragment$D;

    .line 14
    .line 15
    invoke-direct {v2, v0, p1, p0}, Lcom/adguard/android/ui/fragment/HomeFragment$D;-><init>(Landroidx/fragment/app/FragmentActivity;Landroid/view/View;Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lx5/t;->c(Lkotlin/jvm/functions/Function1;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
