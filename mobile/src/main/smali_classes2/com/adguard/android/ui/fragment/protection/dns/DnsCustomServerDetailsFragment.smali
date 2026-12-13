.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;
.super LP1/j;
.source "DnsCustomServerDetailsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00aa\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 h2\u00020\u0001:\u0001iB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0003J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J1\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001cH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008$\u0010\u0003J\u001f\u0010&\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 2\u0006\u0010%\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u0019\u0010+\u001a\u0004\u0018\u00010 2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008+\u0010,J!\u0010/\u001a\u00020\u000e*\u00020\n2\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\u00140-H\u0002\u00a2\u0006\u0004\u0008/\u00100J\u0015\u00102\u001a\u0004\u0018\u00010\u001a*\u000201H\u0002\u00a2\u0006\u0004\u00082\u00103J\u001b\u00104\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001c*\u000201H\u0002\u00a2\u0006\u0004\u00084\u00105J#\u00108\u001a\u0004\u0018\u000107*\u0008\u0012\u0004\u0012\u00020\u001a0\u001c2\u0006\u00106\u001a\u000201H\u0002\u00a2\u0006\u0004\u00088\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008C\u0010DR\u0018\u0010H\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0018\u0010J\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008I\u0010GR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008O\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Q\u0010MR\u0018\u0010T\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010DR\u001b\u0010Z\u001a\u00020U8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008V\u0010W\u001a\u0004\u0008X\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\\\u0010W\u001a\u0004\u0008]\u0010^R\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008a\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008e\u0010f\u00a8\u0006j"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;",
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
        "onResume",
        "onPause",
        "onDestroyView",
        "LL2/b$b;",
        "configuration",
        "R",
        "(LL2/b$b;)V",
        "",
        "serverId",
        "",
        "serverName",
        "",
        "upstreams",
        "S",
        "(ILjava/lang/String;Ljava/util/List;)V",
        "LI3/b;",
        "server",
        "V",
        "(LI3/b;)V",
        "O",
        "sourceView",
        "Y",
        "(LI3/b;Landroid/view/View;)V",
        "id",
        "P",
        "(I)V",
        "I",
        "(I)LI3/b;",
        "LC5/b;",
        "configurationHolder",
        "Q",
        "(Landroid/view/View;LC5/b;)V",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "L",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Ljava/lang/String;",
        "M",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Ljava/util/List;",
        "input",
        "LI3/c;",
        "J",
        "(Ljava/util/List;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)LI3/c;",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "m",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "preloader",
        "Landroidx/constraintlayout/widget/ConstraintLayout;",
        "n",
        "Landroidx/constraintlayout/widget/ConstraintLayout;",
        "screenContent",
        "Landroid/widget/TextView;",
        "o",
        "Landroid/widget/TextView;",
        "title",
        "p",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "editTextNameInput",
        "q",
        "editTextUpstreamsInput",
        "Landroid/widget/Button;",
        "r",
        "Landroid/widget/Button;",
        "saveButton",
        "s",
        "cancelButton",
        "t",
        "removeButton",
        "u",
        "knownDnsProviders",
        "LL2/b;",
        "v",
        "Le7/g;",
        "N",
        "()LL2/b;",
        "vm",
        "LD1/h;",
        "w",
        "K",
        "()LD1/h;",
        "links",
        "LA2/b;",
        "x",
        "LA2/b;",
        "transitiveWarningHandler",
        "Lg5/q;",
        "y",
        "Lg5/q;",
        "softInputModeAssistant",
        "z",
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
.field public static final z:Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$a;


# instance fields
.field public m:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public n:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public o:Landroid/widget/TextView;

.field public p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public r:Landroid/widget/Button;

.field public s:Landroid/widget/Button;

.field public t:Landroid/widget/Button;

.field public u:Landroid/widget/TextView;

.field public final v:Le7/g;

.field public final w:Le7/g;

.field public x:LA2/b;

.field public final y:Lg5/q;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->z:Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$a;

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
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$u;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$u;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$v;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$v;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$w;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$w;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LL2/b;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$x;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$x;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$y;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$y;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->v:Le7/g;

    .line 47
    .line 48
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 49
    .line 50
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$t;

    .line 51
    .line 52
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$t;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->w:Le7/g;

    .line 60
    .line 61
    new-instance v0, Lg5/q;

    .line 62
    .line 63
    invoke-direct {v0, p0}, Lg5/q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->y:Lg5/q;

    .line 67
    .line 68
    return-void
.end method

.method public static synthetic B(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;LI3/b;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->W(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;LI3/b;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;ILandroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->T(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;ILandroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;LI3/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->X(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;LI3/b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->U(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;)LL2/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->N()LL2/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->P(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;Landroid/view/View;LC5/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->Q(Landroid/view/View;LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final K()LD1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->w:Le7/g;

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

.method public static final T(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;ILandroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string p4, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p4, "$screenContent"

    .line 7
    .line 8
    invoke-static {p2, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p4, "$preloader"

    .line 12
    .line 13
    invoke-static {p3, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->I(I)LI3/b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    sget-object p4, Lh5/a;->a:Lh5/a;

    .line 24
    .line 25
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$q;

    .line 26
    .line 27
    invoke-direct {v0, p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$q;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;LI3/b;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p4, p2, p3, v0}, Lh5/a;->m(Landroid/view/View;Landroid/view/View;Lt7/a;)Landroid/animation/Animator;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public static final U(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->h(Landroidx/fragment/app/Fragment;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final W(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;LI3/b;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string p4, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p4, "$server"

    .line 7
    .line 8
    invoke-static {p1, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p4, "$screenContent"

    .line 12
    .line 13
    invoke-static {p2, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p4, "$preloader"

    .line 17
    .line 18
    invoke-static {p3, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, LI3/b;->a()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->I(I)LI3/b;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-nez p1, :cond_0

    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    sget-object p4, Lh5/a;->a:Lh5/a;

    .line 33
    .line 34
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$r;

    .line 35
    .line 36
    invoke-direct {v0, p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$r;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;LI3/b;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p4, p2, p3, v0}, Lh5/a;->m(Landroid/view/View;Landroid/view/View;Lt7/a;)Landroid/animation/Animator;

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public static final X(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;LI3/b;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$server"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->Y(LI3/b;Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final I(I)LI3/b;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->L(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 14
    .line 15
    if-eqz v2, :cond_3

    .line 16
    .line 17
    invoke-virtual {p0, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->M(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 25
    .line 26
    if-eqz v3, :cond_3

    .line 27
    .line 28
    invoke-virtual {p0, v2, v3}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->J(Ljava/util/List;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)LI3/c;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    if-nez v3, :cond_2

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    new-instance v1, LI3/b;

    .line 36
    .line 37
    invoke-direct {v1, v2, v0, p1, v3}, LI3/b;-><init>(Ljava/util/List;Ljava/lang/String;ILI3/c;)V

    .line 38
    .line 39
    .line 40
    :cond_3
    :goto_0
    return-object v1
.end method

.method public final J(Ljava/util/List;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)LI3/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ")",
            "LI3/c;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lg/g;->a(Ljava/util/List;)LI3/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    sget p1, Le/l;->Nu:I

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-virtual {p2, p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    :cond_0
    return-object p1
.end method

.method public final L(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$b;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$b;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->u(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-static {v0}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    sget v0, Le/l;->Mu:I

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-virtual {p1, v0, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 23
    .line 24
    .line 25
    move-object v0, v1

    .line 26
    :cond_0
    move-object v1, v0

    .line 27
    :cond_1
    return-object v1
.end method

.method public final M(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x2

    .line 10
    const-string v4, "\n"

    .line 11
    .line 12
    invoke-static {v0, v4, v2, v3, v1}, Lx3/e;->e(Ljava/lang/CharSequence;Ljava/lang/String;ZILjava/lang/Object;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    new-instance v2, Ljava/util/ArrayList;

    .line 19
    .line 20
    const/16 v3, 0xa

    .line 21
    .line 22
    invoke-static {v0, v3}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Ljava/lang/String;

    .line 44
    .line 45
    const-string v4, "://"

    .line 46
    .line 47
    invoke-static {v3, v4}, Lx3/v;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-static {v2}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Ljava/util/List;

    .line 60
    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    move-object v1, v0

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    sget v0, Le/l;->Mu:I

    .line 66
    .line 67
    const/4 v2, 0x1

    .line 68
    invoke-virtual {p1, v0, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 69
    .line 70
    .line 71
    :goto_1
    return-object v1
.end method

.method public final N()LL2/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->v:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LL2/b;

    .line 8
    .line 9
    return-object v0
.end method

.method public final O()V
    .locals 6

    .line 1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    if-nez v1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->n:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 7
    .line 8
    if-nez v2, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    sget v3, Le/l;->Lu:I

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    invoke-virtual {v0, v3, v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 19
    .line 20
    .line 21
    :cond_2
    sget-object v0, Lh5/a;->a:Lh5/a;

    .line 22
    .line 23
    const/4 v4, 0x4

    .line 24
    const/4 v5, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-static/range {v0 .. v5}, Lh5/a;->p(Lh5/a;Landroid/view/View;Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final P(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->N()LL2/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LL2/b;->j(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->h(Landroidx/fragment/app/Fragment;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final Q(Landroid/view/View;LC5/b;)V
    .locals 44
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LC5/b<",
            "LL2/b$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->x:LA2/b;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    const-string v5, "server_id"

    .line 19
    .line 20
    invoke-virtual {v3, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v3, 0x0

    .line 30
    :goto_0
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    if-eqz v5, :cond_2

    .line 35
    .line 36
    const-string v6, "server_name"

    .line 37
    .line 38
    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    const/4 v5, 0x0

    .line 44
    :goto_1
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    if-eqz v6, :cond_3

    .line 49
    .line 50
    const-string v7, "server_upstream"

    .line 51
    .line 52
    invoke-virtual {v6, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    goto :goto_2

    .line 57
    :cond_3
    const/4 v6, 0x0

    .line 58
    :goto_2
    new-instance v15, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$e;

    .line 59
    .line 60
    invoke-direct {v15, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;)V

    .line 61
    .line 62
    .line 63
    new-instance v14, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$f;

    .line 64
    .line 65
    invoke-direct {v14, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$f;-><init>(Landroid/view/View;)V

    .line 66
    .line 67
    .line 68
    new-instance v29, LA2/a;

    .line 69
    .line 70
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    const-string v13, "getContext(...)"

    .line 75
    .line 76
    invoke-static {v7, v13}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    sget v8, Le/l;->t5:I

    .line 80
    .line 81
    const/4 v12, 0x0

    .line 82
    new-array v9, v12, [Ljava/lang/Object;

    .line 83
    .line 84
    const/16 v11, 0x3f

    .line 85
    .line 86
    if-nez v8, :cond_4

    .line 87
    .line 88
    const/16 v17, 0x0

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_4
    invoke-static {v9, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v9

    .line 95
    invoke-virtual {v7, v8, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    invoke-static {v7, v11}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    move-object/from16 v17, v7

    .line 104
    .line 105
    :goto_3
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    sget v8, Le/l;->q5:I

    .line 110
    .line 111
    invoke-virtual {v7, v8}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 112
    .line 113
    .line 114
    move-result-object v18

    .line 115
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$h;

    .line 116
    .line 117
    invoke-direct {v7, v0, v3, v5, v6}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$h;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$i;

    .line 121
    .line 122
    invoke-direct {v8, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$i;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;)V

    .line 123
    .line 124
    .line 125
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$j;

    .line 126
    .line 127
    invoke-direct {v9, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$j;-><init>(LC5/b;)V

    .line 128
    .line 129
    .line 130
    const/16 v27, 0x3e0

    .line 131
    .line 132
    const/16 v28, 0x0

    .line 133
    .line 134
    const/16 v22, 0x0

    .line 135
    .line 136
    const/16 v23, 0x0

    .line 137
    .line 138
    const/16 v24, 0x0

    .line 139
    .line 140
    const/16 v25, 0x0

    .line 141
    .line 142
    const/16 v26, 0x0

    .line 143
    .line 144
    move-object/from16 v16, v29

    .line 145
    .line 146
    move-object/from16 v19, v7

    .line 147
    .line 148
    move-object/from16 v20, v8

    .line 149
    .line 150
    move-object/from16 v21, v9

    .line 151
    .line 152
    invoke-direct/range {v16 .. v28}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 153
    .line 154
    .line 155
    new-instance v43, LA2/a;

    .line 156
    .line 157
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    invoke-static {v7, v13}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    sget v8, Le/l;->j5:I

    .line 165
    .line 166
    new-array v9, v12, [Ljava/lang/Object;

    .line 167
    .line 168
    if-nez v8, :cond_5

    .line 169
    .line 170
    const/16 v31, 0x0

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_5
    invoke-static {v9, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    invoke-virtual {v7, v8, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    invoke-static {v7, v11}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    move-object/from16 v31, v7

    .line 186
    .line 187
    :goto_4
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 188
    .line 189
    .line 190
    move-result-object v7

    .line 191
    sget v8, Le/l;->q5:I

    .line 192
    .line 193
    invoke-virtual {v7, v8}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 194
    .line 195
    .line 196
    move-result-object v32

    .line 197
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$k;

    .line 198
    .line 199
    invoke-direct {v7, v0, v3, v5, v6}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$k;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    new-instance v3, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$l;

    .line 203
    .line 204
    invoke-direct {v3, v0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$l;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;)V

    .line 205
    .line 206
    .line 207
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$m;

    .line 208
    .line 209
    invoke-direct {v5, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$m;-><init>(LC5/b;)V

    .line 210
    .line 211
    .line 212
    const/16 v41, 0x3e0

    .line 213
    .line 214
    const/16 v42, 0x0

    .line 215
    .line 216
    const/16 v36, 0x0

    .line 217
    .line 218
    const/16 v37, 0x0

    .line 219
    .line 220
    const/16 v38, 0x0

    .line 221
    .line 222
    const/16 v39, 0x0

    .line 223
    .line 224
    const/16 v40, 0x0

    .line 225
    .line 226
    move-object/from16 v30, v43

    .line 227
    .line 228
    move-object/from16 v33, v7

    .line 229
    .line 230
    move-object/from16 v34, v3

    .line 231
    .line 232
    move-object/from16 v35, v5

    .line 233
    .line 234
    invoke-direct/range {v30 .. v42}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 235
    .line 236
    .line 237
    new-instance v3, LA2/a;

    .line 238
    .line 239
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 240
    .line 241
    .line 242
    move-result-object v5

    .line 243
    invoke-static {v5, v13}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    sget v6, Le/l;->u5:I

    .line 247
    .line 248
    new-array v7, v12, [Ljava/lang/Object;

    .line 249
    .line 250
    if-nez v6, :cond_6

    .line 251
    .line 252
    const/4 v8, 0x0

    .line 253
    goto :goto_5

    .line 254
    :cond_6
    invoke-static {v7, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    invoke-virtual {v5, v6, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    invoke-static {v5, v11}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    move-object v8, v5

    .line 267
    :goto_5
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 268
    .line 269
    .line 270
    move-result-object v5

    .line 271
    sget v6, Le/l;->r5:I

    .line 272
    .line 273
    invoke-virtual {v5, v6}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 274
    .line 275
    .line 276
    move-result-object v9

    .line 277
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$n;

    .line 278
    .line 279
    invoke-direct {v5, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$n;-><init>(LC5/b;)V

    .line 280
    .line 281
    .line 282
    const/16 v18, 0x3e0

    .line 283
    .line 284
    const/16 v19, 0x0

    .line 285
    .line 286
    const/4 v6, 0x0

    .line 287
    const/16 v16, 0x0

    .line 288
    .line 289
    const/16 v17, 0x0

    .line 290
    .line 291
    const/16 v20, 0x0

    .line 292
    .line 293
    const/16 v21, 0x0

    .line 294
    .line 295
    move-object v7, v3

    .line 296
    move-object v10, v15

    .line 297
    move v4, v11

    .line 298
    move-object v11, v15

    .line 299
    move v4, v12

    .line 300
    move-object v12, v5

    .line 301
    move-object v5, v13

    .line 302
    move-object v13, v6

    .line 303
    move-object v6, v14

    .line 304
    move-object/from16 v14, v16

    .line 305
    .line 306
    move-object/from16 v22, v15

    .line 307
    .line 308
    move/from16 v15, v17

    .line 309
    .line 310
    move/from16 v16, v20

    .line 311
    .line 312
    move/from16 v17, v21

    .line 313
    .line 314
    invoke-direct/range {v7 .. v19}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 315
    .line 316
    .line 317
    new-instance v32, LA2/a;

    .line 318
    .line 319
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 320
    .line 321
    .line 322
    move-result-object v7

    .line 323
    invoke-static {v7, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    sget v8, Le/l;->k5:I

    .line 327
    .line 328
    new-array v9, v4, [Ljava/lang/Object;

    .line 329
    .line 330
    if-nez v8, :cond_7

    .line 331
    .line 332
    const/4 v8, 0x0

    .line 333
    goto :goto_6

    .line 334
    :cond_7
    invoke-static {v9, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v9

    .line 338
    invoke-virtual {v7, v8, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v7

    .line 342
    const/16 v8, 0x3f

    .line 343
    .line 344
    invoke-static {v7, v8}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 345
    .line 346
    .line 347
    move-result-object v7

    .line 348
    move-object v8, v7

    .line 349
    :goto_6
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 350
    .line 351
    .line 352
    move-result-object v7

    .line 353
    sget v9, Le/l;->r5:I

    .line 354
    .line 355
    invoke-virtual {v7, v9}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 356
    .line 357
    .line 358
    move-result-object v9

    .line 359
    new-instance v12, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$o;

    .line 360
    .line 361
    invoke-direct {v12, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$o;-><init>(LC5/b;)V

    .line 362
    .line 363
    .line 364
    const/16 v18, 0x3e0

    .line 365
    .line 366
    const/16 v19, 0x0

    .line 367
    .line 368
    const/4 v13, 0x0

    .line 369
    const/4 v14, 0x0

    .line 370
    const/4 v15, 0x0

    .line 371
    const/16 v16, 0x0

    .line 372
    .line 373
    const/16 v17, 0x0

    .line 374
    .line 375
    move-object/from16 v7, v32

    .line 376
    .line 377
    move-object/from16 v10, v22

    .line 378
    .line 379
    move-object/from16 v11, v22

    .line 380
    .line 381
    invoke-direct/range {v7 .. v19}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 382
    .line 383
    .line 384
    new-instance v11, LA2/a;

    .line 385
    .line 386
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 387
    .line 388
    .line 389
    move-result-object v7

    .line 390
    invoke-static {v7, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    sget v8, Le/l;->v5:I

    .line 394
    .line 395
    new-array v9, v4, [Ljava/lang/Object;

    .line 396
    .line 397
    if-nez v8, :cond_8

    .line 398
    .line 399
    const/16 v17, 0x0

    .line 400
    .line 401
    goto :goto_7

    .line 402
    :cond_8
    invoke-static {v9, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v9

    .line 406
    invoke-virtual {v7, v8, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v7

    .line 410
    const/16 v8, 0x3f

    .line 411
    .line 412
    invoke-static {v7, v8}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 413
    .line 414
    .line 415
    move-result-object v7

    .line 416
    move-object/from16 v17, v7

    .line 417
    .line 418
    :goto_7
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 419
    .line 420
    .line 421
    move-result-object v7

    .line 422
    sget v8, Le/l;->s5:I

    .line 423
    .line 424
    invoke-virtual {v7, v8}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 425
    .line 426
    .line 427
    move-result-object v18

    .line 428
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$p;

    .line 429
    .line 430
    invoke-direct {v7, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$p;-><init>(LC5/b;)V

    .line 431
    .line 432
    .line 433
    const/16 v27, 0x3e0

    .line 434
    .line 435
    const/16 v28, 0x0

    .line 436
    .line 437
    const/16 v22, 0x0

    .line 438
    .line 439
    const/16 v23, 0x0

    .line 440
    .line 441
    const/16 v24, 0x0

    .line 442
    .line 443
    const/16 v25, 0x0

    .line 444
    .line 445
    const/16 v26, 0x0

    .line 446
    .line 447
    move-object/from16 v16, v11

    .line 448
    .line 449
    move-object/from16 v19, v6

    .line 450
    .line 451
    move-object/from16 v20, v6

    .line 452
    .line 453
    move-object/from16 v21, v7

    .line 454
    .line 455
    invoke-direct/range {v16 .. v28}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 456
    .line 457
    .line 458
    new-instance v12, LA2/a;

    .line 459
    .line 460
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 461
    .line 462
    .line 463
    move-result-object v7

    .line 464
    invoke-static {v7, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    sget v5, Le/l;->l5:I

    .line 468
    .line 469
    new-array v8, v4, [Ljava/lang/Object;

    .line 470
    .line 471
    if-nez v5, :cond_9

    .line 472
    .line 473
    const/16 v17, 0x0

    .line 474
    .line 475
    goto :goto_8

    .line 476
    :cond_9
    invoke-static {v8, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v4

    .line 480
    invoke-virtual {v7, v5, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v4

    .line 484
    const/16 v5, 0x3f

    .line 485
    .line 486
    invoke-static {v4, v5}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 487
    .line 488
    .line 489
    move-result-object v4

    .line 490
    move-object/from16 v17, v4

    .line 491
    .line 492
    :goto_8
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 493
    .line 494
    .line 495
    move-result-object v4

    .line 496
    sget v5, Le/l;->s5:I

    .line 497
    .line 498
    invoke-virtual {v4, v5}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 499
    .line 500
    .line 501
    move-result-object v18

    .line 502
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$g;

    .line 503
    .line 504
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$g;-><init>(LC5/b;)V

    .line 505
    .line 506
    .line 507
    const/16 v27, 0x3e0

    .line 508
    .line 509
    const/16 v28, 0x0

    .line 510
    .line 511
    const/16 v22, 0x0

    .line 512
    .line 513
    const/16 v23, 0x0

    .line 514
    .line 515
    const/16 v24, 0x0

    .line 516
    .line 517
    const/16 v25, 0x0

    .line 518
    .line 519
    const/16 v26, 0x0

    .line 520
    .line 521
    move-object/from16 v16, v12

    .line 522
    .line 523
    move-object/from16 v19, v6

    .line 524
    .line 525
    move-object/from16 v20, v6

    .line 526
    .line 527
    move-object/from16 v21, v4

    .line 528
    .line 529
    invoke-direct/range {v16 .. v28}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 530
    .line 531
    .line 532
    move-object/from16 v7, v29

    .line 533
    .line 534
    move-object/from16 v8, v43

    .line 535
    .line 536
    move-object v9, v3

    .line 537
    move-object/from16 v10, v32

    .line 538
    .line 539
    filled-new-array/range {v7 .. v12}, [LA2/a;

    .line 540
    .line 541
    .line 542
    move-result-object v2

    .line 543
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 544
    .line 545
    .line 546
    move-result-object v2

    .line 547
    new-instance v3, LA2/b;

    .line 548
    .line 549
    invoke-direct {v3, v1, v2}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 550
    .line 551
    .line 552
    iput-object v3, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->x:LA2/b;

    .line 553
    .line 554
    return-void
.end method

.method public final R(LL2/b$b;)V
    .locals 2

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->x:LA2/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, LA2/b;->c()Z

    .line 11
    .line 12
    .line 13
    :cond_0
    instance-of v0, p1, LL2/b$b$a;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    check-cast p1, LL2/b$b$a;

    .line 18
    .line 19
    invoke-virtual {p1}, LL2/b$b$a;->d()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-virtual {p1}, LL2/b$b$a;->e()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {p1}, LL2/b$b$a;->f()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0, v0, v1, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->S(ILjava/lang/String;Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    instance-of v0, p1, LL2/b$b$b;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    check-cast p1, LL2/b$b$b;

    .line 40
    .line 41
    invoke-virtual {p1}, LL2/b$b$b;->d()LI3/b;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->V(LI3/b;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    instance-of v0, p1, LL2/b$b$c;

    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->O()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    instance-of p1, p1, LL2/b$b$d;

    .line 58
    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->h(Landroidx/fragment/app/Fragment;)V

    .line 62
    .line 63
    .line 64
    :cond_4
    :goto_0
    return-void
.end method

.method public final S(ILjava/lang/String;Ljava/util/List;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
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
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 13
    .line 14
    if-nez v4, :cond_1

    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->n:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 18
    .line 19
    if-nez v5, :cond_2

    .line 20
    .line 21
    return-void

    .line 22
    :cond_2
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->o:Landroid/widget/TextView;

    .line 23
    .line 24
    if-eqz v3, :cond_3

    .line 25
    .line 26
    sget v6, Le/l;->o5:I

    .line 27
    .line 28
    invoke-virtual {v3, v6}, Landroid/widget/TextView;->setText(I)V

    .line 29
    .line 30
    .line 31
    :cond_3
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->u:Landroid/widget/TextView;

    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    if-eqz v3, :cond_6

    .line 35
    .line 36
    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    sget v7, Le/l;->m5:I

    .line 40
    .line 41
    invoke-direct/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->K()LD1/h;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    invoke-interface {v8}, LD1/h;->E()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    const/4 v9, 0x0

    .line 54
    if-nez v7, :cond_4

    .line 55
    .line 56
    move-object v2, v9

    .line 57
    goto :goto_0

    .line 58
    :cond_4
    const/4 v10, 0x1

    .line 59
    invoke-static {v8, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    invoke-virtual {v2, v7, v8}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    const/16 v7, 0x3f

    .line 68
    .line 69
    invoke-static {v2, v7}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    :goto_0
    if-eqz v2, :cond_5

    .line 74
    .line 75
    invoke-static {v2}, Lcom/adguard/android/extension/CharSequenceExtensionsKt;->a(Ljava/lang/CharSequence;)Landroid/text/SpannableString;

    .line 76
    .line 77
    .line 78
    move-result-object v9

    .line 79
    :cond_5
    invoke-virtual {v3, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 87
    .line 88
    .line 89
    :cond_6
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->r:Landroid/widget/Button;

    .line 90
    .line 91
    if-eqz v2, :cond_7

    .line 92
    .line 93
    sget v3, Le/l;->n5:I

    .line 94
    .line 95
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 96
    .line 97
    .line 98
    new-instance v3, Lh2/g;

    .line 99
    .line 100
    move/from16 v7, p1

    .line 101
    .line 102
    invoke-direct {v3, v0, v7, v5, v4}, Lh2/g;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;ILandroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 106
    .line 107
    .line 108
    :cond_7
    if-eqz v1, :cond_8

    .line 109
    .line 110
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 111
    .line 112
    if-eqz v2, :cond_8

    .line 113
    .line 114
    invoke-virtual {v2, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 115
    .line 116
    .line 117
    :cond_8
    if-eqz p3, :cond_9

    .line 118
    .line 119
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 120
    .line 121
    if-eqz v1, :cond_9

    .line 122
    .line 123
    const/16 v14, 0x3e

    .line 124
    .line 125
    const/4 v15, 0x0

    .line 126
    const-string v8, "\n"

    .line 127
    .line 128
    const/4 v9, 0x0

    .line 129
    const/4 v10, 0x0

    .line 130
    const/4 v11, 0x0

    .line 131
    const/4 v12, 0x0

    .line 132
    const/4 v13, 0x0

    .line 133
    move-object/from16 v7, p3

    .line 134
    .line 135
    invoke-static/range {v7 .. v15}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 140
    .line 141
    .line 142
    :cond_9
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->s:Landroid/widget/Button;

    .line 143
    .line 144
    if-eqz v1, :cond_a

    .line 145
    .line 146
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 147
    .line 148
    .line 149
    new-instance v2, Lh2/h;

    .line 150
    .line 151
    invoke-direct {v2, v0}, Lh2/h;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 155
    .line 156
    .line 157
    :cond_a
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->t:Landroid/widget/Button;

    .line 158
    .line 159
    if-eqz v1, :cond_b

    .line 160
    .line 161
    const/4 v2, 0x4

    .line 162
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v1, v6}, Landroid/view/View;->setEnabled(Z)V

    .line 166
    .line 167
    .line 168
    :cond_b
    sget-object v3, Lh5/a;->a:Lh5/a;

    .line 169
    .line 170
    const/4 v7, 0x4

    .line 171
    const/4 v8, 0x0

    .line 172
    const/4 v6, 0x0

    .line 173
    invoke-static/range {v3 .. v8}, Lh5/a;->p(Lh5/a;Landroid/view/View;Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 174
    .line 175
    .line 176
    return-void
.end method

.method public final V(LI3/b;)V
    .locals 13

    .line 1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    if-nez v1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->n:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 7
    .line 8
    if-nez v2, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->o:Landroid/widget/TextView;

    .line 12
    .line 13
    if-nez v0, :cond_2

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_2
    invoke-virtual {p1}, LI3/b;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->u:Landroid/widget/TextView;

    .line 24
    .line 25
    if-nez v0, :cond_3

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_3
    const/16 v3, 0x8

    .line 29
    .line 30
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    :goto_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 34
    .line 35
    if-eqz v0, :cond_5

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-eqz v3, :cond_4

    .line 42
    .line 43
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_5

    .line 48
    .line 49
    :cond_4
    invoke-virtual {p1}, LI3/b;->b()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v0, v3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    :cond_5
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 57
    .line 58
    if-eqz v0, :cond_9

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    if-eqz v3, :cond_6

    .line 65
    .line 66
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-nez v3, :cond_9

    .line 71
    .line 72
    :cond_6
    invoke-virtual {p1}, LI3/b;->d()Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    if-eqz v4, :cond_7

    .line 77
    .line 78
    const/16 v11, 0x3e

    .line 79
    .line 80
    const/4 v12, 0x0

    .line 81
    const-string v5, "\n"

    .line 82
    .line 83
    const/4 v6, 0x0

    .line 84
    const/4 v7, 0x0

    .line 85
    const/4 v8, 0x0

    .line 86
    const/4 v9, 0x0

    .line 87
    const/4 v10, 0x0

    .line 88
    invoke-static/range {v4 .. v12}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    if-nez v3, :cond_8

    .line 93
    .line 94
    :cond_7
    const-string v3, ""

    .line 95
    .line 96
    :cond_8
    invoke-virtual {v0, v3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 97
    .line 98
    .line 99
    :cond_9
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->r:Landroid/widget/Button;

    .line 100
    .line 101
    if-eqz v0, :cond_a

    .line 102
    .line 103
    sget v3, Le/l;->p5:I

    .line 104
    .line 105
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(I)V

    .line 106
    .line 107
    .line 108
    new-instance v3, Lh2/i;

    .line 109
    .line 110
    invoke-direct {v3, p0, p1, v2, v1}, Lh2/i;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;LI3/b;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 114
    .line 115
    .line 116
    :cond_a
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->s:Landroid/widget/Button;

    .line 117
    .line 118
    const/4 v3, 0x0

    .line 119
    if-eqz v0, :cond_b

    .line 120
    .line 121
    const/4 v4, 0x4

    .line 122
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v3}, Landroid/view/View;->setEnabled(Z)V

    .line 126
    .line 127
    .line 128
    :cond_b
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->t:Landroid/widget/Button;

    .line 129
    .line 130
    if-eqz v0, :cond_c

    .line 131
    .line 132
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 133
    .line 134
    .line 135
    new-instance v3, Lh2/j;

    .line 136
    .line 137
    invoke-direct {v3, p0, p1}, Lh2/j;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;LI3/b;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 141
    .line 142
    .line 143
    :cond_c
    sget-object v0, Lh5/a;->a:Lh5/a;

    .line 144
    .line 145
    const/4 v4, 0x4

    .line 146
    const/4 v5, 0x0

    .line 147
    const/4 v3, 0x0

    .line 148
    invoke-static/range {v0 .. v5}, Lh5/a;->p(Lh5/a;Landroid/view/View;Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 149
    .line 150
    .line 151
    return-void
.end method

.method public final Y(LI3/b;Landroid/view/View;)V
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
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$s;

    .line 9
    .line 10
    invoke-direct {v4, p1, p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$s;-><init>(LI3/b;Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Remove Dns server"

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
    sget p3, Le/g;->y0:I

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->x:LA2/b;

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->x:LA2/b;

    .line 13
    .line 14
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->y:Lg5/q;

    .line 5
    .line 6
    invoke-virtual {v0}, Lg5/q;->p()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResume()V
    .locals 4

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
    const-string v2, "server_id"

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v0, v1

    .line 23
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    const-string v3, "server_name"

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move-object v2, v1

    .line 37
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    const-string v1, "server_upstream"

    .line 44
    .line 45
    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    :cond_2
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->N()LL2/b;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v3, v0, v2, v1}, LL2/b;->g(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->y:Lg5/q;

    .line 57
    .line 58
    invoke-virtual {v0}, Lg5/q;->k()V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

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
    iget-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->y:Lg5/q;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-static {p2, v0, v1, v0}, Lg5/q;->r(Lg5/q;Landroid/view/View;ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    sget p2, Le/f;->u7:I

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 23
    .line 24
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 25
    .line 26
    sget p2, Le/f;->w8:I

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 33
    .line 34
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->n:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 35
    .line 36
    sget p2, Le/f;->z9:I

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    check-cast p2, Landroid/widget/TextView;

    .line 43
    .line 44
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->o:Landroid/widget/TextView;

    .line 45
    .line 46
    sget p2, Le/f;->I8:I

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 53
    .line 54
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 55
    .line 56
    sget p2, Le/f;->J8:I

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 63
    .line 64
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 65
    .line 66
    sget p2, Le/f;->Q9:I

    .line 67
    .line 68
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    check-cast p2, Landroid/widget/Button;

    .line 73
    .line 74
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->r:Landroid/widget/Button;

    .line 75
    .line 76
    sget p2, Le/f;->K1:I

    .line 77
    .line 78
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    check-cast p2, Landroid/widget/Button;

    .line 83
    .line 84
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->s:Landroid/widget/Button;

    .line 85
    .line 86
    sget p2, Le/f;->d8:I

    .line 87
    .line 88
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    check-cast p2, Landroid/widget/Button;

    .line 93
    .line 94
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->t:Landroid/widget/Button;

    .line 95
    .line 96
    sget p2, Le/f;->m6:I

    .line 97
    .line 98
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    check-cast p2, Landroid/widget/TextView;

    .line 103
    .line 104
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->u:Landroid/widget/TextView;

    .line 105
    .line 106
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;->N()LL2/b;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-virtual {p2}, LL2/b;->e()Lg5/l;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    const-string v1, "getViewLifecycleOwner(...)"

    .line 119
    .line 120
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$c;

    .line 124
    .line 125
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment;Landroid/view/View;)V

    .line 126
    .line 127
    .line 128
    new-instance p1, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$d;

    .line 129
    .line 130
    invoke-direct {p1, v1}, Lcom/adguard/android/ui/fragment/protection/dns/DnsCustomServerDetailsFragment$d;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p2, v0, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 134
    .line 135
    .line 136
    return-void
.end method
