.class public final Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;
.super LZ4/m;
.source "ProtectionFragment.kt"

# interfaces
.implements LB2/a;
.implements Lu2/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;,
        Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002bcB\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\n*\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\n*\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0012J+\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015*\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J+\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015*\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J3\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015*\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u001b\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\n*\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u0012J\u001b\u0010 \u001a\u00020\n*\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008 \u0010!J-\u0010(\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\"2\u0008\u0010%\u001a\u0004\u0018\u00010$2\u0008\u0010\'\u001a\u0004\u0018\u00010&H\u0016\u00a2\u0006\u0004\u0008(\u0010)J!\u0010*\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\r2\u0008\u0010\'\u001a\u0004\u0018\u00010&H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016\u00a2\u0006\u0004\u0008-\u0010.J\u000f\u0010/\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008/\u0010\u0005R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00087\u00102\u001a\u0004\u00088\u00109R$\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010;8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008C\u0010AR\u0018\u0010G\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008H\u0010AR\u0018\u0010K\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008J\u0010AR\u0018\u0010M\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010AR\u0018\u0010O\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008N\u0010FR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR\u0018\u0010Y\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008X\u0010VR\u0018\u0010[\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Z\u0010FR\u0018\u0010]\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\\\u0010FR\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008_\u0010`\u00a8\u0006d"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;",
        "LZ4/m;",
        "LB2/a;",
        "Lu2/f;",
        "<init>",
        "()V",
        "",
        "usageAccessGiven",
        "",
        "privacyUrl",
        "Le7/E;",
        "X",
        "(ZLjava/lang/String;)V",
        "Landroid/view/View;",
        "sourceView",
        "Y",
        "(Ljava/lang/String;Landroid/view/View;)V",
        "Z",
        "(Landroid/view/View;)V",
        "U",
        "V",
        "LJ5/b;",
        "",
        "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;",
        "Q",
        "(LJ5/b;)LJ5/b;",
        "O",
        "view",
        "P",
        "(LJ5/b;Landroid/view/View;)LJ5/b;",
        "W",
        "show",
        "a0",
        "(Landroid/view/View;Z)V",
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
        "R",
        "()Lz/e;",
        "onResume",
        "LI2/U;",
        "k",
        "Le7/g;",
        "T",
        "()LI2/U;",
        "vm",
        "Lp0/a;",
        "l",
        "S",
        "()Lp0/a;",
        "localizationManager",
        "LJ5/a;",
        "m",
        "LJ5/a;",
        "stateBox",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;",
        "n",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;",
        "adBlocking",
        "o",
        "browsingSecurity",
        "p",
        "Landroid/view/View;",
        "browsingSecurityDivider",
        "q",
        "dnsModule",
        "r",
        "firewallModule",
        "s",
        "stealthMode",
        "t",
        "settingsWrapper",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "u",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "preloader",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "v",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "adguardVpnIntegrationView",
        "w",
        "aboutYoutubePlayer",
        "x",
        "adguardVpnIntegrationViewDivider",
        "y",
        "protectionLevelBadge",
        "Landroid/widget/TextView;",
        "z",
        "Landroid/widget/TextView;",
        "protectionLevelBadgeSubtitle",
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
.field public final k:Le7/g;

.field public final l:Le7/g;

.field public m:LJ5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ5/a<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;",
            ">;"
        }
    .end annotation
.end field

.field public n:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

.field public o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

.field public p:Landroid/view/View;

.field public q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

.field public r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

.field public s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

.field public t:Landroid/view/View;

.field public u:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

.field public w:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

.field public x:Landroid/view/View;

.field public y:Landroid/view/View;

.field public z:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LZ4/m;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$u;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$u;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$v;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$v;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$w;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$w;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LI2/U;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$x;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$x;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$y;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$y;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->k:Le7/g;

    .line 47
    .line 48
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 49
    .line 50
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$t;

    .line 51
    .line 52
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$t;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->l:Le7/g;

    .line 60
    .line 61
    return-void
.end method

.method public static final synthetic A(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->p:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lp0/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->S()Lp0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->t:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)LJ5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->m:LJ5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)LI2/U;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->T()LI2/U;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->w:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;ZLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->X(ZLjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->Y(Ljava/lang/String;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->Z(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->a0(Landroid/view/View;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final O(LJ5/b;)LJ5/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ5/b<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;",
            ">;)",
            "LJ5/b<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;->FullFunctionalityAvailable:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$c;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$c;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method private final Q(LJ5/b;)LJ5/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ5/b<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;",
            ">;)",
            "LJ5/b<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;->Waiting:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$e;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$e;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method private final S()Lp0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->l:Le7/g;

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

.method private final W(Landroid/view/View;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->T()LI2/U;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI2/U;->t()Lg5/l;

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
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$i;

    .line 19
    .line 20
    invoke-direct {v3, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$i;-><init>(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$o;

    .line 24
    .line 25
    invoke-direct {v4, v3}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$o;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1, v4}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->T()LI2/U;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, LI2/U;->p()Lg5/l;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;

    .line 47
    .line 48
    invoke-direct {v2, p0, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$j;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V

    .line 49
    .line 50
    .line 51
    new-instance p1, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$o;

    .line 52
    .line 53
    invoke-direct {p1, v2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$o;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method private final Y(Ljava/lang/String;Landroid/view/View;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$r;

    .line 9
    .line 10
    invoke-direct {v4, p0, p2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$r;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$s;

    .line 14
    .line 15
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$s;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 16
    .line 17
    .line 18
    const/16 v7, 0x20

    .line 19
    .line 20
    const/4 v8, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    move-object v0, p0

    .line 23
    move-object v2, p2

    .line 24
    move-object v3, p1

    .line 25
    invoke-static/range {v0 .. v8}, LB2/b;->d(LB2/a;Landroid/app/Activity;Landroid/view/View;Ljava/lang/String;Lt7/a;Lt7/a;Lt7/a;ILjava/lang/Object;)Ly4/d;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private final Z(Landroid/view/View;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/16 v7, 0x3c

    .line 9
    .line 10
    const/4 v8, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v2, p1

    .line 17
    invoke-static/range {v0 .. v8}, LB2/b;->b(LB2/a;Landroid/app/Activity;Landroid/view/View;IIILt7/a;ILjava/lang/Object;)Ly4/d;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static final synthetic x(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->w:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic y(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic z(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->x:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final P(LJ5/b;Landroid/view/View;)LJ5/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ5/b<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;",
            ">;",
            "Landroid/view/View;",
            ")",
            "LJ5/b<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;->FullFunctionalityUnavailable:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;

    .line 4
    .line 5
    invoke-direct {v1, p2, p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$d;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public R()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->ProtectionScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final T()LI2/U;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->k:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/U;

    .line 8
    .line 9
    return-object v0
.end method

.method public final U(Landroid/view/View;)V
    .locals 11

    .line 1
    sget v2, Le/f;->a3:I

    .line 2
    .line 3
    sget v3, Le/f;->r0:I

    .line 4
    .line 5
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$f;

    .line 6
    .line 7
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$f;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 8
    .line 9
    .line 10
    const/4 v6, 0x4

    .line 11
    const/4 v7, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    move-object v0, p0

    .line 14
    move-object v1, p1

    .line 15
    invoke-static/range {v0 .. v7}, LZ4/k;->m(LZ4/k;Landroid/view/View;IILt7/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->T()LI2/U;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, LI2/U;->q()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$g;

    .line 30
    .line 31
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$g;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->u(ZLkotlin/jvm/functions/Function1;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 38
    .line 39
    sget v5, Le/f;->Q3:I

    .line 40
    .line 41
    sget v6, Le/f;->q0:I

    .line 42
    .line 43
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$h;

    .line 44
    .line 45
    invoke-direct {v8, p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$h;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 46
    .line 47
    .line 48
    const/4 v9, 0x4

    .line 49
    const/4 v10, 0x0

    .line 50
    move-object v3, p0

    .line 51
    move-object v4, p1

    .line 52
    invoke-static/range {v3 .. v10}, LZ4/k;->m(LZ4/k;Landroid/view/View;IILt7/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 57
    .line 58
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 59
    .line 60
    sget v0, Le/f;->y8:I

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    const-string v0, "findViewById(...)"

    .line 67
    .line 68
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    new-array v0, v0, [Landroid/view/View;

    .line 73
    .line 74
    const/4 v1, 0x0

    .line 75
    const/4 v2, 0x2

    .line 76
    invoke-static {p1, v0, v1, v2, v1}, LW4/o;->h(Landroid/view/View;[Landroid/view/View;Landroid/view/View;ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final V(Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance v0, LJ5/b;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, LJ5/b;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->Q(LJ5/b;)LJ5/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0, v0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->O(LJ5/b;)LJ5/b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->P(LJ5/b;Landroid/view/View;)LJ5/b;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;->Waiting:Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, LJ5/b;->c(Lu3/c;)LJ5/a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->m:LJ5/a;

    .line 30
    .line 31
    return-void
.end method

.method public final X(ZLjava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->setMiddleNote(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->T()LI2/U;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p2}, LI2/U;->r()Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$p;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$p;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->u(ZLkotlin/jvm/functions/Function1;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    sget v0, Le/l;->qv:I

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->setMiddleNote(I)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$q;

    .line 38
    .line 39
    invoke-direct {v0, p1, p0, p2}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$q;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const/4 p2, 0x0

    .line 43
    invoke-virtual {p1, p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->u(ZLkotlin/jvm/functions/Function1;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    :goto_0
    return-void
.end method

.method public final a0(Landroid/view/View;Z)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p2, :cond_3

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const-string v2, "getContext(...)"

    .line 10
    .line 11
    invoke-static {p2, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget v3, Le/b;->E:I

    .line 15
    .line 16
    invoke-static {p2, v3}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    invoke-static {p2, v1}, Ly3/c;->c(IZ)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    new-instance v1, Lj5/b;

    .line 25
    .line 26
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$z;

    .line 27
    .line 28
    invoke-direct {v3, p0, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$z;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    const-string v4, "showPromoActivity"

    .line 32
    .line 33
    invoke-static {v4, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    filled-new-array {v3}, [Le7/n;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-direct {v1, p1, v3}, Lj5/b;-><init>(Landroid/view/View;[Le7/n;)V

    .line 42
    .line 43
    .line 44
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->z:Landroid/widget/TextView;

    .line 45
    .line 46
    if-nez v3, :cond_0

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sget v2, Le/l;->pv:I

    .line 57
    .line 58
    filled-new-array {p2, v4}, [Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    if-nez v2, :cond_1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    const/4 v0, 0x2

    .line 66
    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {p1, v2, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const/16 p2, 0x3f

    .line 75
    .line 76
    invoke-static {p1, p2}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    :goto_0
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 81
    .line 82
    .line 83
    :goto_1
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->z:Landroid/widget/TextView;

    .line 84
    .line 85
    if-nez p1, :cond_2

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_2
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 89
    .line 90
    .line 91
    :goto_2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->y:Landroid/view/View;

    .line 92
    .line 93
    if-eqz p1, :cond_4

    .line 94
    .line 95
    invoke-static {p1}, LW4/r;->c(Landroid/view/View;)V

    .line 96
    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_3
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->y:Landroid/view/View;

    .line 100
    .line 101
    if-eqz p1, :cond_4

    .line 102
    .line 103
    const/4 p2, 0x1

    .line 104
    invoke-static {p1, v1, p2, v0}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_4
    :goto_3
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->R()Lz/e;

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
    sget p3, Le/g;->X1:I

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

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->T()LI2/U;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->R()Lz/e;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, LI2/U;->v(Lz/e;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->T()LI2/U;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, LI2/U;->q()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->setCheckedQuietly(Z)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 10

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
    sget v3, Le/f;->F0:I

    .line 10
    .line 11
    sget v4, Le/f;->m0:I

    .line 12
    .line 13
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$k;

    .line 14
    .line 15
    invoke-direct {v6, p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$k;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 16
    .line 17
    .line 18
    const/4 v7, 0x4

    .line 19
    const/4 v8, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    move-object v1, p0

    .line 22
    move-object v2, p1

    .line 23
    invoke-static/range {v1 .. v8}, LZ4/k;->m(LZ4/k;Landroid/view/View;IILt7/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->T()LI2/U;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, LI2/U;->m()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$l;

    .line 38
    .line 39
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$l;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->u(ZLkotlin/jvm/functions/Function1;)V

    .line 43
    .line 44
    .line 45
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->n:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 46
    .line 47
    sget v4, Le/f;->z1:I

    .line 48
    .line 49
    sget v5, Le/f;->p0:I

    .line 50
    .line 51
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$m;

    .line 52
    .line 53
    invoke-direct {v7, p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$m;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 54
    .line 55
    .line 56
    const/4 v8, 0x4

    .line 57
    const/4 v9, 0x0

    .line 58
    const/4 v6, 0x0

    .line 59
    move-object v2, p0

    .line 60
    move-object v3, p1

    .line 61
    invoke-static/range {v2 .. v9}, LZ4/k;->m(LZ4/k;Landroid/view/View;IILt7/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 66
    .line 67
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 68
    .line 69
    sget p2, Le/f;->A1:I

    .line 70
    .line 71
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->p:Landroid/view/View;

    .line 76
    .line 77
    sget v2, Le/f;->C9:I

    .line 78
    .line 79
    sget v3, Le/f;->t0:I

    .line 80
    .line 81
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$n;

    .line 82
    .line 83
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$n;-><init>(Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V

    .line 84
    .line 85
    .line 86
    const/4 v6, 0x4

    .line 87
    const/4 v7, 0x0

    .line 88
    const/4 v4, 0x0

    .line 89
    move-object v0, p0

    .line 90
    move-object v1, p1

    .line 91
    invoke-static/range {v0 .. v7}, LZ4/k;->m(LZ4/k;Landroid/view/View;IILt7/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 96
    .line 97
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 98
    .line 99
    sget p2, Le/f;->E7:I

    .line 100
    .line 101
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->t:Landroid/view/View;

    .line 106
    .line 107
    sget p2, Le/f;->M0:I

    .line 108
    .line 109
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 114
    .line 115
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 116
    .line 117
    sget p2, Le/f;->N0:I

    .line 118
    .line 119
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->x:Landroid/view/View;

    .line 124
    .line 125
    sget p2, Le/f;->u7:I

    .line 126
    .line 127
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 132
    .line 133
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 134
    .line 135
    sget p2, Le/f;->C7:I

    .line 136
    .line 137
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->y:Landroid/view/View;

    .line 142
    .line 143
    sget p2, Le/f;->D7:I

    .line 144
    .line 145
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    check-cast p2, Landroid/widget/TextView;

    .line 150
    .line 151
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->z:Landroid/widget/TextView;

    .line 152
    .line 153
    sget p2, Le/f;->m2:I

    .line 154
    .line 155
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 160
    .line 161
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 162
    .line 163
    sget v1, Le/f;->l2:I

    .line 164
    .line 165
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-static {v1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    sget v2, Le/f;->z9:I

    .line 182
    .line 183
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-static {v0, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {p2, v1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->U(Landroid/view/View;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->V(Landroid/view/View;)V

    .line 206
    .line 207
    .line 208
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->W(Landroid/view/View;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;->T()LI2/U;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    const/4 p2, 0x0

    .line 216
    const/4 v0, 0x1

    .line 217
    invoke-static {p0, p1, p2, v0, p2}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    return-void
.end method
