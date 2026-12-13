.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;
.super LP1/j;
.source "UserRulesFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a;,
        Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$b;,
        Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$c;,
        Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;,
        Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00fe\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u0000 \u0097\u00012\u00020\u0001:\u0008\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00082\u0006\u0010\u0011\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0003J3\u0010\u0019\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u000b2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ3\u0010\u001d\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00162\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ[\u0010%\u001a\u00020\u00082\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u00162\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010 \u001a\u00020\u00162\u0008\u0008\u0001\u0010\"\u001a\u00020!2\u0008\u0008\u0001\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020\u00162\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008%\u0010&J5\u0010,\u001a\u00020\u00082\u0008\u0010(\u001a\u0004\u0018\u00010\'2\u0006\u0010*\u001a\u00020)2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u0017\u00100\u001a\u00020\u00082\u0006\u0010/\u001a\u00020.H\u0002\u00a2\u0006\u0004\u00080\u00101J\u000f\u00102\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u00082\u0010\u0003J\'\u00107\u001a\u00020\u00082\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u0010/\u001a\u00020.H\u0002\u00a2\u0006\u0004\u00087\u00108J\'\u00109\u001a\u00020\u00082\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u0010/\u001a\u00020.H\u0002\u00a2\u0006\u0004\u00089\u00108J\u0019\u0010;\u001a\u00020\u00082\u0008\u0008\u0001\u0010:\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008;\u0010<J+\u0010@\u001a\u00020\u0008*\u0008\u0012\u0004\u0012\u00020>0=2\u0006\u00104\u001a\u0002032\u0008\u0008\u0001\u0010?\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008@\u0010AJ!\u0010D\u001a\u00020\u0008*\u00020\u000b2\u000c\u0010C\u001a\u0008\u0012\u0004\u0012\u00020\u00060BH\u0002\u00a2\u0006\u0004\u0008D\u0010EJ\'\u0010H\u001a\u0008\u0012\u0004\u0012\u00020G0F*\u00020\u000b2\u000c\u0010C\u001a\u0008\u0012\u0004\u0012\u00020\u00060BH\u0002\u00a2\u0006\u0004\u0008H\u0010IJ!\u0010K\u001a\u00020J*\u00020\u000b2\u000c\u0010C\u001a\u0008\u0012\u0004\u0012\u00020\u00060BH\u0002\u00a2\u0006\u0004\u0008K\u0010LJ\u0013\u0010M\u001a\u00020!*\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008M\u0010NJ\u0013\u0010O\u001a\u00020!*\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008O\u0010NJ\u0013\u0010P\u001a\u00020!*\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008P\u0010NJ\u0013\u0010Q\u001a\u00020!*\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008Q\u0010NJ\u0013\u0010R\u001a\u00020!*\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008R\u0010NJ\u0013\u0010S\u001a\u00020!*\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008S\u0010NJ\u001b\u0010U\u001a\u00020\u0008*\u00020T2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008U\u0010VJ\u001b\u0010X\u001a\u00020\u0008*\u00020W2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008X\u0010YJ\u001b\u0010[\u001a\u00020\u0008*\u00020Z2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008[\u0010\\J-\u0010c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010^\u001a\u00020]2\u0008\u0010`\u001a\u0004\u0018\u00010_2\u0008\u0010b\u001a\u0004\u0018\u00010aH\u0016\u00a2\u0006\u0004\u0008c\u0010dJ!\u0010e\u001a\u00020\u00082\u0006\u0010\u0011\u001a\u00020\u000b2\u0008\u0010b\u001a\u0004\u0018\u00010aH\u0016\u00a2\u0006\u0004\u0008e\u0010fJ\u000f\u0010h\u001a\u00020gH\u0016\u00a2\u0006\u0004\u0008h\u0010iJ\u000f\u0010j\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008j\u0010\u0003J\u000f\u0010k\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008k\u0010\u0003J)\u0010p\u001a\u00020\u00082\u0006\u0010l\u001a\u00020!2\u0006\u0010m\u001a\u00020!2\u0008\u0010o\u001a\u0004\u0018\u00010nH\u0016\u00a2\u0006\u0004\u0008p\u0010qJ/\u0010v\u001a\u00020\u00082\u0006\u0010l\u001a\u00020!2\u000e\u0010s\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00160r2\u0006\u0010u\u001a\u00020tH\u0016\u00a2\u0006\u0004\u0008v\u0010wJ\u000f\u0010y\u001a\u00020xH\u0016\u00a2\u0006\u0004\u0008y\u0010zR\u001c\u0010\u0080\u0001\u001a\u00020{8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008|\u0010}\u001a\u0004\u0008~\u0010\u007fR \u0010\u0085\u0001\u001a\u00030\u0081\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\u0008\u0082\u0001\u0010}\u001a\u0006\u0008\u0083\u0001\u0010\u0084\u0001R\u001b\u0010\u0088\u0001\u001a\u0004\u0018\u00010\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0086\u0001\u0010\u0087\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008e\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0090\u0001\u0010\u0091\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0094\u0001\u0010\u0095\u0001\u00a8\u0006\u009c\u0001"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "Landroid/widget/ImageView;",
        "option",
        "LX2/c$d;",
        "configuration",
        "Le7/E;",
        "x0",
        "(Landroid/widget/ImageView;LX2/c$d;)V",
        "Landroid/view/View;",
        "sourceView",
        "H0",
        "(LX2/c$d;Landroid/view/View;)V",
        "F0",
        "E0",
        "view",
        "K0",
        "(Landroid/view/View;)V",
        "L0",
        "Lkotlin/Function1;",
        "",
        "LX2/c$c;",
        "addRule",
        "D0",
        "(LX2/c$d;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V",
        "rule",
        "editRule",
        "G0",
        "(LX2/c$d;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V",
        "lambda",
        "name",
        "",
        "titleId",
        "buttonId",
        "redirectToKbLink",
        "N0",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;IILjava/lang/String;Landroid/view/View;)V",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "input",
        "Ly4/b;",
        "dialog",
        "addOrEditResult",
        "j0",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ly4/b;Lkotlin/jvm/functions/Function1;)V",
        "LX2/a;",
        "userRuleType",
        "O0",
        "(LX2/a;)V",
        "P0",
        "Landroid/app/Activity;",
        "activity",
        "Landroid/net/Uri;",
        "uri",
        "J0",
        "(Landroid/app/Activity;Landroid/net/Uri;LX2/a;)V",
        "I0",
        "dialogMessage",
        "M0",
        "(I)V",
        "LC4/e;",
        "Ly4/p;",
        "messageText",
        "v0",
        "(LC4/e;Landroid/app/Activity;I)V",
        "LC5/b;",
        "configurationHolder",
        "C0",
        "(Landroid/view/View;LC5/b;)V",
        "",
        "LA2/a;",
        "n0",
        "(Landroid/view/View;LC5/b;)Ljava/util/List;",
        "LN4/Q;",
        "z0",
        "(Landroid/view/View;LC5/b;)LN4/Q;",
        "l0",
        "(LX2/c$d;)I",
        "s0",
        "q0",
        "o0",
        "k0",
        "p0",
        "LN4/d0;",
        "A0",
        "(LN4/d0;LX2/c$d;)V",
        "LN4/c0;",
        "u0",
        "(LN4/c0;LX2/c$d;)V",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;",
        "B0",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LX2/c$d;)V",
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
        "m0",
        "()Lz/e;",
        "onResume",
        "onDestroyView",
        "requestCode",
        "resultCode",
        "Landroid/content/Intent;",
        "data",
        "onActivityResult",
        "(IILandroid/content/Intent;)V",
        "",
        "permissions",
        "",
        "grantResults",
        "onRequestPermissionsResult",
        "(I[Ljava/lang/String;[I)V",
        "",
        "v",
        "()Z",
        "Lm3/N;",
        "m",
        "Le7/g;",
        "r0",
        "()Lm3/N;",
        "threading",
        "LX2/c;",
        "n",
        "t0",
        "()LX2/c;",
        "vm",
        "o",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "searchView",
        "p",
        "Landroid/widget/ImageView;",
        "headerIcon",
        "q",
        "LN4/Q;",
        "recyclerAssistant",
        "LA2/b;",
        "r",
        "LA2/b;",
        "transitiveWarningHandler",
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
.field public static final t:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$b;

.field public static final u:LC3/a;


# instance fields
.field public final m:Le7/g;

.field public final n:Le7/g;

.field public o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public p:Landroid/widget/ImageView;

.field public q:LN4/Q;

.field public r:LA2/b;

.field public final s:Lg5/q;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->t:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$b;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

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
    sput-object v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->u:LC3/a;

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
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$M;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$M;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->m:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$N;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$N;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$O;

    .line 24
    .line 25
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$O;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 26
    .line 27
    .line 28
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 29
    .line 30
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$P;

    .line 31
    .line 32
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$P;-><init>(Lt7/a;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const-class v3, LX2/c;

    .line 40
    .line 41
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$Q;

    .line 46
    .line 47
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$Q;-><init>(Le7/g;)V

    .line 48
    .line 49
    .line 50
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$R;

    .line 51
    .line 52
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$R;-><init>(Lt7/a;Le7/g;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->n:Le7/g;

    .line 60
    .line 61
    new-instance v0, Lg5/q;

    .line 62
    .line 63
    invoke-direct {v0, p0}, Lg5/q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->s:Lg5/q;

    .line 67
    .line 68
    return-void
.end method

.method public static synthetic B(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->y0(LL4/b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C(Landroid/app/Activity;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;Ly4/p;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->w0(Landroid/app/Activity;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;Ly4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final C0(Landroid/view/View;LC5/b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LC5/b<",
            "LX2/c$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LC5/b;->a()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LX2/c$d;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    instance-of v1, v0, LX2/c$d$b;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    instance-of v0, v0, LX2/c$d$a;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->n0(Landroid/view/View;LC5/b;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    :goto_0
    new-instance v0, LA2/b;

    .line 28
    .line 29
    invoke-direct {v0, p1, p2}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->r:LA2/b;

    .line 33
    .line 34
    invoke-virtual {v0}, LA2/b;->c()Z

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    new-instance p1, Le7/l;

    .line 39
    .line 40
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 41
    .line 42
    .line 43
    throw p1
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ly4/b;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->j0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ly4/b;Lkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->l0(LX2/c$d;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->p:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->p0(LX2/c$d;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic H()LC3/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->u:LC3/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->q:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->q0(LX2/c$d;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)Lm3/N;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->r0()Lm3/N;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->s0(LX2/c$d;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LX2/c;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->t0()LX2/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic P(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;[IILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LZ4/k;->s([IILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Q(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->p:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic R(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->q:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic S(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LN4/c0;LX2/c$d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->u0(LN4/c0;LX2/c$d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic T(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LC4/e;Landroid/app/Activity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->v0(LC4/e;Landroid/app/Activity;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic U(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/widget/ImageView;LX2/c$d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->x0(Landroid/widget/ImageView;LX2/c$d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic V(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;LC5/b;)LN4/Q;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->z0(Landroid/view/View;LC5/b;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic W(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LN4/d0;LX2/c$d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->A0(LN4/d0;LX2/c$d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic X(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LX2/c$d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->B0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LX2/c$d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Y(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;LC5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->C0(Landroid/view/View;LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic Z(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->D0(LX2/c$d;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic a0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->E0(LX2/c$d;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->F0(LX2/c$d;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic c0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->G0(LX2/c$d;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic d0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->H0(LX2/c$d;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic e0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->K0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic f0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->L0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic g0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->M0(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic h0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->O0(LX2/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic i0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->P0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final r0()Lm3/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->m:Le7/g;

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

.method public static final w0(Landroid/app/Activity;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;Ly4/p;)V
    .locals 2

    .line 1
    const-string v0, "$activity"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "this$0"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "view"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "<anonymous parameter 1>"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    instance-of p3, p2, Landroid/widget/TextView;

    .line 22
    .line 23
    if-eqz p3, :cond_0

    .line 24
    .line 25
    move-object p3, p2

    .line 26
    check-cast p3, Landroid/widget/TextView;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p3, 0x0

    .line 30
    :goto_0
    if-nez p3, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    new-instance v0, Lj5/b;

    .line 34
    .line 35
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$z;

    .line 36
    .line 37
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$z;-><init>(Landroid/app/Activity;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 38
    .line 39
    .line 40
    const-string p0, "showSupportScreen"

    .line 41
    .line 42
    invoke-static {p0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    filled-new-array {p0}, [Le7/n;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-direct {v0, p2, p0}, Lj5/b;-><init>(Landroid/view/View;[Le7/n;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 54
    .line 55
    .line 56
    :goto_1
    return-void
.end method

.method public static final y0(LL4/b;Landroid/view/View;)V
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

.method private final z0(Landroid/view/View;LC5/b;)LN4/Q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LC5/b<",
            "LX2/c$d;",
            ">;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    sget v0, Le/f;->U7:I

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
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 13
    .line 14
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B;

    .line 15
    .line 16
    invoke-direct {v1, p2, p1, p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B;-><init>(LC5/b;Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    const/4 p2, 0x0

    .line 21
    invoke-static {v0, p2, v1, p1, p2}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method


# virtual methods
.method public final A0(LN4/d0;LX2/c$d;)V
    .locals 2

    .line 1
    new-instance v0, Lkotlin/jvm/internal/E;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/E;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    iput v1, v0, Lkotlin/jvm/internal/E;->e:I

    .line 8
    .line 9
    sget-object v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$C;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$C;

    .line 10
    .line 11
    invoke-virtual {p1, v1}, LN4/a0;->i(Lkotlin/jvm/functions/Function1;)V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$D;

    .line 15
    .line 16
    invoke-direct {v1, v0, p2, p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$D;-><init>(Lkotlin/jvm/internal/E;LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v1}, LN4/a0;->a(Lkotlin/jvm/functions/Function1;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$E;

    .line 23
    .line 24
    invoke-direct {v1, p2, p0, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$E;-><init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lkotlin/jvm/internal/E;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v1}, LN4/a0;->j(Lkotlin/jvm/functions/Function1;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, LN4/a0;->f()Li5/d;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    sget p2, Le/l;->uF:I

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Li5/d;->h(I)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final B0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LX2/c$d;)V
    .locals 2

    .line 1
    instance-of v0, p2, LX2/c$d$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2}, LX2/c$d;->b()LX4/a;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    sget v0, Le/e;->l1:I

    .line 10
    .line 11
    sget v1, Le/e;->m1:I

    .line 12
    .line 13
    invoke-static {p1, p2, v0, v1}, LX4/b;->i(Lp5/a;LX4/a;II)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final D0(LX2/c$d;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX2/c$d;",
            "Landroid/view/View;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "+",
            "LX2/c$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->k0(LX2/c$d;)I

    .line 2
    .line 3
    .line 4
    move-result v4

    .line 5
    sget v5, Le/l;->M0:I

    .line 6
    .line 7
    invoke-virtual {p1}, LX2/c$d;->e()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v6

    .line 11
    const/4 v1, 0x0

    .line 12
    const-string v3, "Add rule"

    .line 13
    .line 14
    move-object v0, p0

    .line 15
    move-object v2, p3

    .line 16
    move-object v7, p2

    .line 17
    invoke-virtual/range {v0 .. v7}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->N0(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;IILjava/lang/String;Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final E0(LX2/c$d;Landroid/view/View;)V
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
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$F;

    .line 9
    .line 10
    invoke-direct {v4, p1, p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$F;-><init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Clear UserRules dialog"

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

.method public final F0(LX2/c$d;Landroid/view/View;)V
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
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$G;

    .line 9
    .line 10
    invoke-direct {v4, p1, p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$G;-><init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Disable UserRules dialog"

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

.method public final G0(LX2/c$d;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX2/c$d;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "+",
            "LX2/c$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->o0(LX2/c$d;)I

    .line 2
    .line 3
    .line 4
    move-result v4

    .line 5
    sget v5, Le/l;->N0:I

    .line 6
    .line 7
    invoke-virtual {p1}, LX2/c$d;->e()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v6

    .line 11
    const/4 v7, 0x0

    .line 12
    const-string v3, "Edit rule"

    .line 13
    .line 14
    move-object v0, p0

    .line 15
    move-object v1, p2

    .line 16
    move-object v2, p3

    .line 17
    invoke-virtual/range {v0 .. v7}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->N0(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;IILjava/lang/String;Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final H0(LX2/c$d;Landroid/view/View;)V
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
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$H;

    .line 9
    .line 10
    invoke-direct {v4, p1, p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$H;-><init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Enable UserRules dialog"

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

.method public final I0(Landroid/app/Activity;Landroid/net/Uri;LX2/a;)V
    .locals 7

    .line 1
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I;

    .line 2
    .line 3
    invoke-direct {v4, p0, p3, p2, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    const/4 v5, 0x4

    .line 7
    const/4 v6, 0x0

    .line 8
    const-string v1, "Export dialogs"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    move-object v0, p1

    .line 13
    invoke-static/range {v0 .. v6}, LC4/i;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final J0(Landroid/app/Activity;Landroid/net/Uri;LX2/a;)V
    .locals 7

    .line 1
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J;

    .line 2
    .line 3
    invoke-direct {v4, p0, p3, p2, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    const/4 v5, 0x4

    .line 7
    const/4 v6, 0x0

    .line 8
    const-string v1, "Import dialogs"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    move-object v0, p1

    .line 13
    invoke-static/range {v0 .. v6}, LC4/i;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final K0(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance v0, La5/h;

    .line 2
    .line 3
    invoke-direct {v0, p1}, La5/h;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    sget p1, Le/l;->sF:I

    .line 7
    .line 8
    invoke-virtual {v0, p1}, La5/b;->r(I)La5/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, La5/h;

    .line 13
    .line 14
    const/4 v0, -0x1

    .line 15
    invoke-virtual {p1, v0}, La5/b;->k(I)La5/b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, La5/h;

    .line 20
    .line 21
    invoke-virtual {p1}, La5/b;->y()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final L0()V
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
    new-instance v1, La5/h;

    .line 9
    .line 10
    invoke-direct {v1, v0}, La5/h;-><init>(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    sget v0, Le/l;->tF:I

    .line 14
    .line 15
    invoke-virtual {v1, v0}, La5/b;->r(I)La5/b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, La5/h;

    .line 20
    .line 21
    const/4 v1, -0x1

    .line 22
    invoke-virtual {v0, v1}, La5/b;->k(I)La5/b;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, La5/h;

    .line 27
    .line 28
    invoke-virtual {v0}, La5/b;->y()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final M0(I)V
    .locals 7
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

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
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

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
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K;

    .line 16
    .line 17
    invoke-direct {v4, p1, v0, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K;-><init>(ILandroidx/fragment/app/FragmentActivity;Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    const/4 v5, 0x4

    .line 21
    const/4 v6, 0x0

    .line 22
    const-string v1, "Storage permission denined forever"

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final N0(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;IILjava/lang/String;Landroid/view/View;)V
    .locals 9
    .param p4    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "+",
            "LX2/c$c;",
            ">;",
            "Ljava/lang/String;",
            "II",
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
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;

    .line 9
    .line 10
    move-object v1, v8

    .line 11
    move v2, p4

    .line 12
    move-object v3, p6

    .line 13
    move-object v4, p1

    .line 14
    move-object v5, p0

    .line 15
    move-object v6, p2

    .line 16
    move v7, p5

    .line 17
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$L;-><init>(ILjava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lkotlin/jvm/functions/Function1;I)V

    .line 18
    .line 19
    .line 20
    const/4 v5, 0x4

    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v2, 0x0

    .line 23
    move-object v1, p3

    .line 24
    move-object/from16 v3, p7

    .line 25
    .line 26
    move-object v4, v8

    .line 27
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final O0(LX2/a;)V
    .locals 7

    .line 1
    sget-object v0, Lg5/b;->a:Lg5/b;

    .line 2
    .line 3
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$S;

    .line 4
    .line 5
    invoke-direct {v3, p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$S;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;)V

    .line 6
    .line 7
    .line 8
    const/16 v5, 0x8

    .line 9
    .line 10
    const/4 v6, 0x0

    .line 11
    const/16 v2, 0x3e9

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p0

    .line 15
    invoke-static/range {v0 .. v6}, Lg5/b;->k(Lg5/b;Landroidx/fragment/app/Fragment;ILt7/a;Ljava/lang/String;ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final P0()V
    .locals 6

    .line 1
    sget-object v0, Lg5/b;->a:Lg5/b;

    .line 2
    .line 3
    const/4 v4, 0x4

    .line 4
    const/4 v5, 0x0

    .line 5
    const/16 v2, 0x3e8

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    move-object v1, p0

    .line 9
    invoke-static/range {v0 .. v5}, Lg5/b;->i(Lg5/b;Landroidx/fragment/app/Fragment;ILjava/lang/String;ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->m0()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final j0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ly4/b;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            "Ly4/b;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "+",
            "LX2/c$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, ""

    .line 10
    .line 11
    :cond_0
    invoke-interface {p3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    check-cast p3, LX2/c$c;

    .line 16
    .line 17
    instance-of v0, p3, LX2/c$c$b;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-interface {p2}, Ly4/d;->dismiss()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    instance-of p2, p3, LX2/c$c$a;

    .line 26
    .line 27
    if-eqz p2, :cond_5

    .line 28
    .line 29
    check-cast p3, LX2/c$c$a;

    .line 30
    .line 31
    invoke-virtual {p3}, LX2/c$c$a;->a()LX2/c$c$a$a;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    sget-object p3, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$e;->a:[I

    .line 36
    .line 37
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    aget p2, p3, p2

    .line 42
    .line 43
    const/4 p3, 0x1

    .line 44
    if-eq p2, p3, :cond_4

    .line 45
    .line 46
    const/4 v0, 0x2

    .line 47
    if-eq p2, v0, :cond_3

    .line 48
    .line 49
    const/4 v0, 0x3

    .line 50
    if-eq p2, v0, :cond_2

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    sget p2, Le/l;->R0:I

    .line 54
    .line 55
    invoke-virtual {p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    sget p2, Le/l;->P0:I

    .line 60
    .line 61
    invoke-virtual {p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_4
    sget p2, Le/l;->O0:I

    .line 66
    .line 67
    invoke-virtual {p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 68
    .line 69
    .line 70
    :cond_5
    :goto_0
    return-void
.end method

.method public final k0(LX2/c$d;)I
    .locals 1

    .line 1
    instance-of v0, p1, LX2/c$d$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget p1, Le/l;->S0:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    instance-of p1, p1, LX2/c$d$a;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    sget p1, Le/l;->y0:I

    .line 13
    .line 14
    :goto_0
    return p1

    .line 15
    :cond_1
    new-instance p1, Le7/l;

    .line 16
    .line 17
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public final l0(LX2/c$d;)I
    .locals 1

    .line 1
    instance-of v0, p1, LX2/c$d$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget p1, Le/l;->UE:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    instance-of p1, p1, LX2/c$d$a;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    sget p1, Le/l;->z5:I

    .line 13
    .line 14
    :goto_0
    return p1

    .line 15
    :cond_1
    new-instance p1, Le7/l;

    .line 16
    .line 17
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public m0()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->UserRulesScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n0(Landroid/view/View;LC5/b;)Ljava/util/List;
    .locals 47
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LC5/b<",
            "LX2/c$d;",
            ">;)",
            "Ljava/util/List<",
            "LA2/a;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$q;

    .line 6
    .line 7
    invoke-direct {v6, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$q;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 8
    .line 9
    .line 10
    new-instance v15, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$r;

    .line 11
    .line 12
    move-object/from16 v14, p1

    .line 13
    .line 14
    invoke-direct {v15, v14}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$r;-><init>(Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    new-instance v13, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$p;

    .line 18
    .line 19
    invoke-direct {v13, v0, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$p;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LC5/b;)V

    .line 20
    .line 21
    .line 22
    new-instance v12, LA2/a;

    .line 23
    .line 24
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const-string v11, "getContext(...)"

    .line 29
    .line 30
    invoke-static {v2, v11}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget v3, Le/l;->yF:I

    .line 34
    .line 35
    const/4 v10, 0x0

    .line 36
    new-array v4, v10, [Ljava/lang/Object;

    .line 37
    .line 38
    const/16 v9, 0x3f

    .line 39
    .line 40
    const/16 v29, 0x0

    .line 41
    .line 42
    if-nez v3, :cond_0

    .line 43
    .line 44
    move-object/from16 v17, v29

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-static {v4, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v2, v3, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-static {v2, v9}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    move-object/from16 v17, v2

    .line 60
    .line 61
    :goto_0
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    sget v3, Le/l;->xF:I

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 68
    .line 69
    .line 70
    move-result-object v18

    .line 71
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$g;

    .line 72
    .line 73
    invoke-direct {v2, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$g;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 74
    .line 75
    .line 76
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$h;

    .line 77
    .line 78
    invoke-direct {v3, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$h;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 79
    .line 80
    .line 81
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$i;

    .line 82
    .line 83
    invoke-direct {v4, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$i;-><init>(LC5/b;)V

    .line 84
    .line 85
    .line 86
    const/16 v27, 0x3e0

    .line 87
    .line 88
    const/16 v28, 0x0

    .line 89
    .line 90
    const/16 v22, 0x0

    .line 91
    .line 92
    const/16 v23, 0x0

    .line 93
    .line 94
    const/16 v24, 0x0

    .line 95
    .line 96
    const/16 v25, 0x0

    .line 97
    .line 98
    const/16 v26, 0x0

    .line 99
    .line 100
    move-object/from16 v16, v12

    .line 101
    .line 102
    move-object/from16 v19, v2

    .line 103
    .line 104
    move-object/from16 v20, v3

    .line 105
    .line 106
    move-object/from16 v21, v4

    .line 107
    .line 108
    invoke-direct/range {v16 .. v28}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 109
    .line 110
    .line 111
    new-instance v8, LA2/a;

    .line 112
    .line 113
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-static {v2, v11}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    sget v3, Le/l;->zF:I

    .line 121
    .line 122
    new-array v4, v10, [Ljava/lang/Object;

    .line 123
    .line 124
    if-nez v3, :cond_1

    .line 125
    .line 126
    move-object/from16 v31, v29

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_1
    invoke-static {v4, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    invoke-virtual {v2, v3, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-static {v2, v9}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    move-object/from16 v31, v2

    .line 142
    .line 143
    :goto_1
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    sget v3, Le/l;->xF:I

    .line 148
    .line 149
    invoke-virtual {v2, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 150
    .line 151
    .line 152
    move-result-object v32

    .line 153
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$j;

    .line 154
    .line 155
    invoke-direct {v2, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$j;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 156
    .line 157
    .line 158
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$k;

    .line 159
    .line 160
    invoke-direct {v3, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$k;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 161
    .line 162
    .line 163
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$l;

    .line 164
    .line 165
    invoke-direct {v4, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$l;-><init>(LC5/b;)V

    .line 166
    .line 167
    .line 168
    const/16 v41, 0x3e0

    .line 169
    .line 170
    const/16 v42, 0x0

    .line 171
    .line 172
    const/16 v36, 0x0

    .line 173
    .line 174
    const/16 v37, 0x0

    .line 175
    .line 176
    const/16 v38, 0x0

    .line 177
    .line 178
    const/16 v39, 0x0

    .line 179
    .line 180
    const/16 v40, 0x0

    .line 181
    .line 182
    move-object/from16 v30, v8

    .line 183
    .line 184
    move-object/from16 v33, v2

    .line 185
    .line 186
    move-object/from16 v34, v3

    .line 187
    .line 188
    move-object/from16 v35, v4

    .line 189
    .line 190
    invoke-direct/range {v30 .. v42}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 191
    .line 192
    .line 193
    new-instance v7, LA2/a;

    .line 194
    .line 195
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-static {v2, v11}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    sget v3, Le/l;->E5:I

    .line 203
    .line 204
    new-array v4, v10, [Ljava/lang/Object;

    .line 205
    .line 206
    if-nez v3, :cond_2

    .line 207
    .line 208
    move-object/from16 v3, v29

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_2
    invoke-static {v4, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    invoke-virtual {v2, v3, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-static {v2, v9}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    move-object v3, v2

    .line 224
    :goto_2
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    sget v4, Le/l;->C5:I

    .line 229
    .line 230
    invoke-virtual {v2, v4}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 231
    .line 232
    .line 233
    move-result-object v4

    .line 234
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$m;

    .line 235
    .line 236
    invoke-direct {v5, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$m;-><init>(LC5/b;)V

    .line 237
    .line 238
    .line 239
    const/16 v16, 0x3e0

    .line 240
    .line 241
    const/16 v17, 0x0

    .line 242
    .line 243
    const/16 v18, 0x0

    .line 244
    .line 245
    const/16 v19, 0x0

    .line 246
    .line 247
    const/16 v20, 0x0

    .line 248
    .line 249
    const/16 v21, 0x0

    .line 250
    .line 251
    const/16 v22, 0x0

    .line 252
    .line 253
    move-object v2, v7

    .line 254
    move-object/from16 v23, v5

    .line 255
    .line 256
    move-object v5, v6

    .line 257
    move-object/from16 v43, v7

    .line 258
    .line 259
    move-object/from16 v7, v23

    .line 260
    .line 261
    move-object/from16 v44, v8

    .line 262
    .line 263
    move-object/from16 v8, v18

    .line 264
    .line 265
    move-object/from16 v9, v19

    .line 266
    .line 267
    move/from16 v10, v20

    .line 268
    .line 269
    move-object/from16 v45, v11

    .line 270
    .line 271
    move/from16 v11, v21

    .line 272
    .line 273
    move-object/from16 v46, v12

    .line 274
    .line 275
    move/from16 v12, v22

    .line 276
    .line 277
    move-object/from16 v20, v13

    .line 278
    .line 279
    move/from16 v13, v16

    .line 280
    .line 281
    move-object/from16 v14, v17

    .line 282
    .line 283
    invoke-direct/range {v2 .. v14}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 284
    .line 285
    .line 286
    new-instance v2, LA2/a;

    .line 287
    .line 288
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    move-object/from16 v4, v45

    .line 293
    .line 294
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    sget v5, Le/l;->F5:I

    .line 298
    .line 299
    const/4 v6, 0x0

    .line 300
    new-array v7, v6, [Ljava/lang/Object;

    .line 301
    .line 302
    if-nez v5, :cond_3

    .line 303
    .line 304
    move-object/from16 v8, v29

    .line 305
    .line 306
    const/16 v5, 0x3f

    .line 307
    .line 308
    goto :goto_3

    .line 309
    :cond_3
    invoke-static {v7, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v7

    .line 313
    invoke-virtual {v3, v5, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    const/16 v5, 0x3f

    .line 318
    .line 319
    invoke-static {v3, v5}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 320
    .line 321
    .line 322
    move-result-object v3

    .line 323
    move-object v8, v3

    .line 324
    :goto_3
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 325
    .line 326
    .line 327
    move-result-object v3

    .line 328
    sget v7, Le/l;->D5:I

    .line 329
    .line 330
    invoke-virtual {v3, v7}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 331
    .line 332
    .line 333
    move-result-object v9

    .line 334
    new-instance v12, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$n;

    .line 335
    .line 336
    invoke-direct {v12, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$n;-><init>(LC5/b;)V

    .line 337
    .line 338
    .line 339
    const/16 v18, 0x3e0

    .line 340
    .line 341
    const/16 v19, 0x0

    .line 342
    .line 343
    const/4 v13, 0x0

    .line 344
    const/4 v14, 0x0

    .line 345
    const/4 v3, 0x0

    .line 346
    const/16 v16, 0x0

    .line 347
    .line 348
    const/16 v17, 0x0

    .line 349
    .line 350
    move-object v7, v2

    .line 351
    move-object v10, v15

    .line 352
    move-object v11, v15

    .line 353
    move v15, v3

    .line 354
    invoke-direct/range {v7 .. v19}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 355
    .line 356
    .line 357
    new-instance v3, LA2/a;

    .line 358
    .line 359
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 360
    .line 361
    .line 362
    move-result-object v7

    .line 363
    invoke-static {v7, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    sget v4, Le/l;->dv:I

    .line 367
    .line 368
    new-array v8, v6, [Ljava/lang/Object;

    .line 369
    .line 370
    if-nez v4, :cond_4

    .line 371
    .line 372
    move-object/from16 v17, v29

    .line 373
    .line 374
    goto :goto_4

    .line 375
    :cond_4
    invoke-static {v8, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v6

    .line 379
    invoke-virtual {v7, v4, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v4

    .line 383
    invoke-static {v4, v5}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 384
    .line 385
    .line 386
    move-result-object v4

    .line 387
    move-object/from16 v17, v4

    .line 388
    .line 389
    :goto_4
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 390
    .line 391
    .line 392
    move-result-object v4

    .line 393
    sget v5, Le/l;->av:I

    .line 394
    .line 395
    invoke-virtual {v4, v5}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 396
    .line 397
    .line 398
    move-result-object v18

    .line 399
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$o;

    .line 400
    .line 401
    invoke-direct {v4, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$o;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 402
    .line 403
    .line 404
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$f;

    .line 405
    .line 406
    invoke-direct {v5, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$f;-><init>(LC5/b;)V

    .line 407
    .line 408
    .line 409
    const/16 v27, 0x3e0

    .line 410
    .line 411
    const/16 v28, 0x0

    .line 412
    .line 413
    const/16 v22, 0x0

    .line 414
    .line 415
    const/16 v23, 0x0

    .line 416
    .line 417
    const/16 v24, 0x0

    .line 418
    .line 419
    const/16 v25, 0x0

    .line 420
    .line 421
    const/16 v26, 0x0

    .line 422
    .line 423
    move-object/from16 v16, v3

    .line 424
    .line 425
    move-object/from16 v19, v4

    .line 426
    .line 427
    move-object/from16 v21, v5

    .line 428
    .line 429
    invoke-direct/range {v16 .. v28}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 430
    .line 431
    .line 432
    move-object/from16 v5, v43

    .line 433
    .line 434
    move-object/from16 v4, v44

    .line 435
    .line 436
    move-object/from16 v1, v46

    .line 437
    .line 438
    filled-new-array {v1, v4, v5, v2, v3}, [LA2/a;

    .line 439
    .line 440
    .line 441
    move-result-object v1

    .line 442
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 443
    .line 444
    .line 445
    move-result-object v1

    .line 446
    return-object v1
.end method

.method public final o0(LX2/c$d;)I
    .locals 1

    .line 1
    instance-of v0, p1, LX2/c$d$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget p1, Le/l;->T0:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    instance-of p1, p1, LX2/c$d$a;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    sget p1, Le/l;->z0:I

    .line 13
    .line 14
    :goto_0
    return p1

    .line 15
    :cond_1
    new-instance p1, Le7/l;

    .line 16
    .line 17
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/Fragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    if-eqz p3, :cond_8

    .line 5
    .line 6
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    if-nez p3, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    const-string v3, "user_filter_mode"

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    move-object v1, v2

    .line 35
    :goto_0
    instance-of v3, v1, LX2/a;

    .line 36
    .line 37
    if-eqz v3, :cond_3

    .line 38
    .line 39
    move-object v2, v1

    .line 40
    check-cast v2, LX2/a;

    .line 41
    .line 42
    :cond_3
    if-nez v2, :cond_4

    .line 43
    .line 44
    return-void

    .line 45
    :cond_4
    const/4 v1, -0x1

    .line 46
    if-eq p2, v1, :cond_5

    .line 47
    .line 48
    return-void

    .line 49
    :cond_5
    const/16 p2, 0x3e8

    .line 50
    .line 51
    if-eq p1, p2, :cond_7

    .line 52
    .line 53
    const/16 p2, 0x3e9

    .line 54
    .line 55
    if-eq p1, p2, :cond_6

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_6
    invoke-virtual {p0, v0, p3, v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->I0(Landroid/app/Activity;Landroid/net/Uri;LX2/a;)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_7
    invoke-virtual {p0, v0, p3, v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->J0(Landroid/app/Activity;Landroid/net/Uri;LX2/a;)V

    .line 63
    .line 64
    .line 65
    :cond_8
    :goto_1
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
    sget p3, Le/g;->q2:I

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->r:LA2/b;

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->r:LA2/b;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->q:LN4/Q;

    .line 15
    .line 16
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 4

    .line 1
    const-string v0, "permissions"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "grantResults"

    .line 7
    .line 8
    invoke-static {p3, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const/4 v2, 0x0

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    const-string v3, "user_filter_mode"

    .line 33
    .line 34
    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    move-object v1, v2

    .line 40
    :goto_0
    instance-of v3, v1, LX2/a;

    .line 41
    .line 42
    if-eqz v3, :cond_3

    .line 43
    .line 44
    move-object v2, v1

    .line 45
    check-cast v2, LX2/a;

    .line 46
    .line 47
    :cond_3
    if-nez v2, :cond_4

    .line 48
    .line 49
    return-void

    .line 50
    :cond_4
    const/4 v1, 0x1

    .line 51
    if-eq p1, v1, :cond_6

    .line 52
    .line 53
    const/4 v1, 0x2

    .line 54
    if-eq p1, v1, :cond_5

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_5
    new-instance p1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$s;

    .line 58
    .line 59
    invoke-direct {p1, p0, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$s;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;)V

    .line 60
    .line 61
    .line 62
    const-string v0, "android.permission.READ_EXTERNAL_STORAGE"

    .line 63
    .line 64
    invoke-static {p2, v0, p3, p1}, Lcom/adguard/mobile/multikit/common/ui/extension/a;->b(Landroid/app/Activity;Ljava/lang/String;[ILkotlin/jvm/functions/Function1;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_6
    new-instance p1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$t;

    .line 69
    .line 70
    invoke-direct {p1, p0, v2, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$t;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/view/View;)V

    .line 71
    .line 72
    .line 73
    const-string v0, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 74
    .line 75
    invoke-static {p2, v0, p3, p1}, Lcom/adguard/mobile/multikit/common/ui/extension/a;->b(Landroid/app/Activity;Ljava/lang/String;[ILkotlin/jvm/functions/Function1;)V

    .line 76
    .line 77
    .line 78
    :goto_1
    return-void
.end method

.method public onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-string v2, "user_filter_mode"

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v0, v1

    .line 19
    :goto_0
    instance-of v2, v0, LX2/a;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    check-cast v0, LX2/a;

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move-object v0, v1

    .line 27
    :goto_1
    if-nez v0, :cond_2

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    const/4 v2, 0x3

    .line 31
    invoke-static {p0, v0, v1, v2, v1}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->t0()LX2/c;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1, v0}, LX2/c;->O(LX2/a;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 8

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
    iget-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->s:Lg5/q;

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
    sget p2, Le/f;->z8:I

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 34
    .line 35
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 36
    .line 37
    sget p2, Le/f;->k2:I

    .line 38
    .line 39
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    move-object v5, p2

    .line 44
    check-cast v5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 45
    .line 46
    sget p2, Le/f;->m2:I

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    move-object v4, p2

    .line 53
    check-cast v4, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 54
    .line 55
    sget p2, Le/f;->U7:I

    .line 56
    .line 57
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    move-object v3, p2

    .line 62
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView;

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->t0()LX2/c;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p2}, LX2/c;->K()Lg5/l;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    const-string v0, "getViewLifecycleOwner(...)"

    .line 77
    .line 78
    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;

    .line 82
    .line 83
    move-object v0, v7

    .line 84
    move-object v1, p0

    .line 85
    move-object v2, p1

    .line 86
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V

    .line 87
    .line 88
    .line 89
    new-instance p1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$v;

    .line 90
    .line 91
    invoke-direct {p1, v7}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$v;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2, v6, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->t0()LX2/c;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    const/4 p2, 0x0

    .line 102
    const/4 v0, 0x1

    .line 103
    invoke-static {p0, p1, p2, v0, p2}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    return-void
.end method

.method public final p0(LX2/c$d;)I
    .locals 1

    .line 1
    instance-of v0, p1, LX2/c$d$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget p1, Le/g;->H3:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    instance-of p1, p1, LX2/c$d$a;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    sget p1, Le/g;->i3:I

    .line 13
    .line 14
    :goto_0
    return p1

    .line 15
    :cond_1
    new-instance p1, Le7/l;

    .line 16
    .line 17
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public final q0(LX2/c$d;)I
    .locals 1

    .line 1
    instance-of v0, p1, LX2/c$d$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget p1, Le/l;->vF:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    instance-of p1, p1, LX2/c$d$a;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    sget p1, Le/l;->A5:I

    .line 13
    .line 14
    :goto_0
    return p1

    .line 15
    :cond_1
    new-instance p1, Le7/l;

    .line 16
    .line 17
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public final s0(LX2/c$d;)I
    .locals 1

    .line 1
    instance-of v0, p1, LX2/c$d$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget p1, Le/l;->wF:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    instance-of p1, p1, LX2/c$d$a;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    sget p1, Le/l;->B5:I

    .line 13
    .line 14
    :goto_0
    return p1

    .line 15
    :cond_1
    new-instance p1, Le7/l;

    .line 16
    .line 17
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public final t0()LX2/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LX2/c;

    .line 8
    .line 9
    return-object v0
.end method

.method public final u0(LN4/c0;LX2/c$d;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$w;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, LN4/a0;->a(Lkotlin/jvm/functions/Function1;)V

    .line 7
    .line 8
    .line 9
    sget-object p2, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$x;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$x;

    .line 10
    .line 11
    invoke-virtual {p1, p2}, LN4/a0;->i(Lkotlin/jvm/functions/Function1;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public v()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->t()Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-super {p0}, LZ4/k;->v()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    :goto_0
    return v0
.end method

.method public final v0(LC4/e;Landroid/app/Activity;I)V
    .locals 2
    .param p3    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC4/e<",
            "Ly4/p;",
            ">;",
            "Landroid/app/Activity;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LC4/e;->d()Li5/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$y;

    .line 6
    .line 7
    invoke-direct {v1, p3}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$y;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Li5/d;->j(Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    const/4 p3, 0x1

    .line 14
    invoke-virtual {p1, p3}, LC4/e;->h(Z)V

    .line 15
    .line 16
    .line 17
    new-instance p3, Ld2/v;

    .line 18
    .line 19
    invoke-direct {p3, p2, p0}, Ld2/v;-><init>(Landroid/app/Activity;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p3}, LC4/e;->f(LD4/i;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final x0(Landroid/widget/ImageView;LX2/c$d;)V
    .locals 2

    .line 1
    sget v0, Le/h;->x:I

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;

    .line 4
    .line 5
    invoke-direct {v1, p2, p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A;-><init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/widget/ImageView;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0, v1}, LL4/f;->a(Landroid/view/View;ILkotlin/jvm/functions/Function1;)LL4/b;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    new-instance v0, Ld2/w;

    .line 13
    .line 14
    invoke-direct {v0, p2}, Ld2/w;-><init>(LL4/b;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
