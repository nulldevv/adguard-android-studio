.class public final Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;
.super LR1/e;
.source "HttpsSaveCAFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J-\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u0003J)\u0010!\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0008\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008#\u0010\u0003J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020(H\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008,\u0010-R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008/\u00100\u001a\u0004\u00081\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00085\u00100\u001a\u0004\u00086\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R$\u0010B\u001a\u0012\u0012\u0004\u0012\u00020>0=j\u0008\u0012\u0004\u0012\u00020>`?8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010A\u00a8\u0006E"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;",
        "LR1/e;",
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
        "Lz/e;",
        "K",
        "()Lz/e;",
        "",
        "requestCode",
        "",
        "",
        "permissions",
        "",
        "grantResults",
        "onRequestPermissionsResult",
        "(I[Ljava/lang/String;[I)V",
        "onDestroyView",
        "resultCode",
        "Landroid/content/Intent;",
        "data",
        "onActivityResult",
        "(IILandroid/content/Intent;)V",
        "M",
        "LJ/i$c$b;",
        "event",
        "N",
        "(LJ/i$c$b;)V",
        "LJ/i$c$a;",
        "O",
        "(LJ/i$c$a;)V",
        "sourceView",
        "S",
        "(Landroid/view/View;)V",
        "Lm3/e;",
        "o",
        "Le7/g;",
        "A",
        "()Lm3/e;",
        "bus",
        "LI2/J;",
        "p",
        "L",
        "()LI2/J;",
        "vm",
        "LJ/q;",
        "q",
        "LJ/q;",
        "certType",
        "Ljava/util/ArrayList;",
        "Lp3/a;",
        "Lkotlin/collections/ArrayList;",
        "r",
        "Ljava/util/ArrayList;",
        "subscriptions",
        "s",
        "a",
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
.field public static final s:Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$a;


# instance fields
.field public final o:Le7/g;

.field public final p:Le7/g;

.field public q:LJ/q;

.field public final r:Ljava/util/ArrayList;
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
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->s:Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LR1/e;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$h;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$h;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->o:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$i;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$i;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$j;

    .line 24
    .line 25
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$j;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 26
    .line 27
    .line 28
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 29
    .line 30
    new-instance v4, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$k;

    .line 31
    .line 32
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$k;-><init>(Lt7/a;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const-class v3, LI2/J;

    .line 40
    .line 41
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    new-instance v4, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$l;

    .line 46
    .line 47
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$l;-><init>(Le7/g;)V

    .line 48
    .line 49
    .line 50
    new-instance v5, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$m;

    .line 51
    .line 52
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$m;-><init>(Lt7/a;Le7/g;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->p:Le7/g;

    .line 60
    .line 61
    sget-object v0, LJ/q;->Personal:LJ/q;

    .line 62
    .line 63
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->q:LJ/q;

    .line 64
    .line 65
    new-instance v0, Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->r:Ljava/util/ArrayList;

    .line 71
    .line 72
    return-void
.end method

.method private final A()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->o:Le7/g;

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

.method public static synthetic C(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->P(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D(Landroid/view/View;Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->R(Landroid/view/View;Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->Q(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;)LJ/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->q:LJ/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;)LI2/J;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->L()LI2/J;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->M()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;LJ/i$c$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->N(LJ/i$c$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;LJ/i$c$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->O(LJ/i$c$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final P(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->M()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final Q(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->S(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static final R(Landroid/view/View;Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroid/view/View;)V
    .locals 7

    .line 1
    const-string p2, "$view"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "this$0"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string p0, "getContext(...)"

    .line 18
    .line 19
    invoke-static {v1, p0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->L()LI2/J;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, LI2/J;->e()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const/16 v5, 0xc

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-static/range {v0 .. v6}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public K()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->AdGuardCertificateScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final L()LI2/J;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->p:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/J;

    .line 8
    .line 9
    return-object v0
.end method

.method public final M()V
    .locals 10

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->L()LI2/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lz/d;->SaveCertificateClick:Lz/d;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->K()Lz/e;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, v2}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lk3/a;->a:Lk3/a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lk3/a;->g()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    invoke-virtual {p0, v0}, LR1/e;->B(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    sget-object v1, Lg5/k;->a:Lg5/k;

    .line 33
    .line 34
    const/16 v8, 0x3c

    .line 35
    .line 36
    const/4 v9, 0x0

    .line 37
    const-class v3, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    const/4 v5, 0x0

    .line 41
    const/4 v6, 0x0

    .line 42
    const/4 v7, 0x0

    .line 43
    invoke-static/range {v1 .. v9}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void

    .line 47
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v1, 0x0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    const-string v2, "cert_type"

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    move-object v0, v1

    .line 62
    :goto_0
    instance-of v2, v0, LJ/q;

    .line 63
    .line 64
    if-eqz v2, :cond_3

    .line 65
    .line 66
    move-object v1, v0

    .line 67
    check-cast v1, LJ/q;

    .line 68
    .line 69
    :cond_3
    if-nez v1, :cond_4

    .line 70
    .line 71
    sget-object v1, LJ/q;->Personal:LJ/q;

    .line 72
    .line 73
    :cond_4
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->q:LJ/q;

    .line 74
    .line 75
    sget-object v0, Lg5/b;->a:Lg5/b;

    .line 76
    .line 77
    new-instance v1, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$b;

    .line 78
    .line 79
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$b;-><init>(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;)V

    .line 80
    .line 81
    .line 82
    const-string v2, "application/x-x509-ca-cert"

    .line 83
    .line 84
    const/16 v3, 0x2a

    .line 85
    .line 86
    invoke-virtual {v0, p0, v3, v1, v2}, Lg5/b;->j(Landroidx/fragment/app/Fragment;ILt7/a;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public final N(LJ/i$c$b;)V
    .locals 4

    .line 1
    sget v0, Le/f;->T:I

    .line 2
    .line 3
    new-instance v1, Landroid/os/Bundle;

    .line 4
    .line 5
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "cert_type"

    .line 9
    .line 10
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->q:LJ/q;

    .line 11
    .line 12
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 13
    .line 14
    .line 15
    const-string v2, "cert_file_name"

    .line 16
    .line 17
    invoke-virtual {p1}, LJ/i$c$b;->a()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->K()Lz/e;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {v1, p1}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 29
    .line 30
    .line 31
    sget-object p1, Le7/E;->a:Le7/E;

    .line 32
    .line 33
    invoke-virtual {p0, v0, v1}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->A()Lm3/e;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const-class v0, LJ/i$c$b;

    .line 41
    .line 42
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {p1, v0}, Lm3/e;->d(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final O(LJ/i$c$a;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, La5/h;

    .line 8
    .line 9
    invoke-direct {v1, v0}, La5/h;-><init>(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    sget v0, Le/l;->Kc:I

    .line 13
    .line 14
    invoke-virtual {v1, v0}, La5/b;->r(I)La5/b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, La5/h;

    .line 19
    .line 20
    sget v1, Le/l;->Lc:I

    .line 21
    .line 22
    new-instance v2, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$c;

    .line 23
    .line 24
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$c;-><init>(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, La5/e;->D(ILkotlin/jvm/functions/Function1;)La5/e;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, La5/h;

    .line 32
    .line 33
    invoke-virtual {v0}, La5/b;->y()V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->A()Lm3/e;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {v0, p1}, Lm3/e;->d(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final S(Landroid/view/View;)V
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
    new-instance v4, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$g;

    .line 9
    .line 10
    invoke-direct {v4, p0, v0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$g;-><init>(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;Landroidx/fragment/app/FragmentActivity;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Ignore HTTPS filtering dialog"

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

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->K()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/Fragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x2a

    .line 5
    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    const/4 p1, -0x1

    .line 9
    if-ne p2, p1, :cond_0

    .line 10
    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->L()LI2/J;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->q:LJ/q;

    .line 24
    .line 25
    invoke-virtual {p2, p1, p3}, LI2/J;->c(Landroid/net/Uri;LJ/q;)V

    .line 26
    .line 27
    .line 28
    :cond_0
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
    sget p3, Le/g;->c2:I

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
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->A()Lm3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->r:Ljava/util/ArrayList;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-static {v0, v1, v4, v2, v3}, Lm3/e$a;->c(Lm3/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 6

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
    new-instance v2, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$d;

    .line 12
    .line 13
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$d;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    sget v3, Le/l;->Kc:I

    .line 17
    .line 18
    sget-object v5, Lg5/b$a;->WRITE:Lg5/b$a;

    .line 19
    .line 20
    move-object v0, p0

    .line 21
    move-object v1, p3

    .line 22
    move v4, p1

    .line 23
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->g(Landroidx/fragment/app/Fragment;[ILt7/a;IILg5/b$a;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 6

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, LR1/e;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    invoke-static {p2}, Lcom/adguard/mobile/multikit/common/ui/extension/k;->a(Landroidx/navigation/NavController;)Landroidx/navigation/NavGraph;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p2}, Landroidx/navigation/NavGraph;->getStartDestinationId()I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    sget v0, Le/f;->T5:I

    .line 26
    .line 27
    if-ne p2, v0, :cond_0

    .line 28
    .line 29
    sget p2, Le/f;->n1:I

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    const/16 v0, 0x8

    .line 36
    .line 37
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 38
    .line 39
    .line 40
    :cond_0
    sget p2, Le/f;->W6:I

    .line 41
    .line 42
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    check-cast p2, Landroid/widget/Button;

    .line 47
    .line 48
    sget-object v0, Lk3/a;->a:Lk3/a;

    .line 49
    .line 50
    invoke-virtual {v0}, Lk3/a;->g()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    sget v0, Le/l;->Ic:I

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    sget v0, Le/l;->Jc:I

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    :goto_0
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    new-instance v0, LR1/f;

    .line 73
    .line 74
    invoke-direct {v0, p0}, LR1/f;-><init>(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 78
    .line 79
    .line 80
    sget p2, Le/f;->S6:I

    .line 81
    .line 82
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;

    .line 87
    .line 88
    new-instance v0, LR1/g;

    .line 89
    .line 90
    invoke-direct {v0, p0}, LR1/g;-><init>(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 94
    .line 95
    .line 96
    sget p2, Le/f;->E3:I

    .line 97
    .line 98
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    check-cast p2, Landroid/widget/ImageView;

    .line 103
    .line 104
    new-instance v0, LR1/h;

    .line 105
    .line 106
    invoke-direct {v0, p1, p0}, LR1/h;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 110
    .line 111
    .line 112
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->r:Ljava/util/ArrayList;

    .line 113
    .line 114
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->A()Lm3/e;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    new-instance v5, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$e;

    .line 119
    .line 120
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$e;-><init>(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    const-class p2, LJ/i$c$b;

    .line 124
    .line 125
    invoke-static {p2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    const/4 v2, 0x1

    .line 130
    const/4 v3, 0x1

    .line 131
    const/4 v4, 0x1

    .line 132
    invoke-interface/range {v0 .. v5}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->r:Ljava/util/ArrayList;

    .line 140
    .line 141
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->A()Lm3/e;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    new-instance v5, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$f;

    .line 146
    .line 147
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment$f;-><init>(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    const-class p2, LJ/i$c$a;

    .line 151
    .line 152
    invoke-static {p2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-interface/range {v0 .. v5}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 157
    .line 158
    .line 159
    move-result-object p2

    .line 160
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;->L()LI2/J;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    const/4 p2, 0x1

    .line 168
    const/4 v0, 0x0

    .line 169
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    return-void
.end method
