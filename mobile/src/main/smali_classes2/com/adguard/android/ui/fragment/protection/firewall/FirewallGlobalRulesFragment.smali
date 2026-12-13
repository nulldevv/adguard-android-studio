.class public final Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;
.super LP1/j;
.source "FirewallGlobalRulesFragment.kt"

# interfaces
.implements LB2/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u0017J-\u0010\"\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0008\u0010!\u001a\u0004\u0018\u00010 H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J!\u0010%\u001a\u00020\u00082\u0006\u0010$\u001a\u00020\r2\u0008\u0010!\u001a\u0004\u0018\u00010 H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010(\u001a\u00020\'H\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010*\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008+\u0010\u0004J?\u00103\u001a\u00020\u00082\u0006\u0010,\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020-2\u0006\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020-H\u0002\u00a2\u0006\u0004\u00083\u00104J\u0017\u00107\u001a\u00020\u00082\u0006\u00106\u001a\u000205H\u0002\u00a2\u0006\u0004\u00087\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010>R\u001b\u0010E\u001a\u00020@8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008A\u0010B\u001a\u0004\u0008C\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008G\u0010H\u00a8\u0006J"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;",
        "LP1/j;",
        "LB2/a;",
        "<init>",
        "()V",
        "LC5/b;",
        "LI2/C$b;",
        "configurationHolder",
        "Le7/E;",
        "Q",
        "(LC5/b;)V",
        "",
        "privacyUrl",
        "Landroid/view/View;",
        "sourceView",
        "S",
        "(Ljava/lang/String;Landroid/view/View;)V",
        "T",
        "(Landroid/view/View;)V",
        "Li2/j;",
        "firewallIconsState",
        "",
        "L",
        "(Li2/j;)I",
        "I",
        "M",
        "J",
        "K",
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
        "N",
        "()Lz/e;",
        "onPause",
        "onResume",
        "configuration",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;",
        "wifiAccessView",
        "wifiAccessWhenDevicesScreenTurnedOffView",
        "cellularAccessView",
        "cellularAccessWhenDevicesScreenTurnedOffView",
        "roamingStateView",
        "R",
        "(LI2/C$b;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V",
        "",
        "state",
        "P",
        "(Z)V",
        "m",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;",
        "globalRuleSwitch",
        "Landroid/widget/ImageView;",
        "n",
        "Landroid/widget/ImageView;",
        "titleIconImageView",
        "LI2/C;",
        "o",
        "Le7/g;",
        "O",
        "()LI2/C;",
        "vm",
        "LA2/b;",
        "p",
        "LA2/b;",
        "transitiveWarningHandler",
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
.field public m:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

.field public n:Landroid/widget/ImageView;

.field public final o:Le7/g;

.field public p:LA2/b;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$p;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$p;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$q;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$r;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$r;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, LI2/C;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$s;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$s;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$t;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$t;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->o:Le7/g;

    .line 47
    .line 48
    return-void
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)LI2/C;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->O()LI2/C;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;LC5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->Q(LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;LI2/C$b;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->R(LI2/C$b;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->S(Ljava/lang/String;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->T(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final I(Li2/j;)I
    .locals 1
    .annotation build Landroidx/annotation/DrawableRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$a;->a:[I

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
    if-eq p1, v0, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    sget p1, Le/e;->F0:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Le7/l;

    .line 25
    .line 26
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    sget p1, Le/e;->H0:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    sget p1, Le/e;->E0:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    sget p1, Le/e;->G0:I

    .line 37
    .line 38
    :goto_0
    return p1
.end method

.method private final J(Li2/j;)I
    .locals 1
    .annotation build Landroidx/annotation/DrawableRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$a;->a:[I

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
    if-eq p1, v0, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    sget p1, Le/e;->B0:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Le7/l;

    .line 25
    .line 26
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    sget p1, Le/e;->D0:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    sget p1, Le/e;->A0:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    sget p1, Le/e;->C0:I

    .line 37
    .line 38
    :goto_0
    return p1
.end method

.method private final K(Li2/j;)I
    .locals 1
    .annotation build Landroidx/annotation/DrawableRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$a;->a:[I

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
    if-eq p1, v0, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    sget p1, Le/e;->u2:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Le7/l;

    .line 25
    .line 26
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    sget p1, Le/e;->w2:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    sget p1, Le/e;->t2:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    sget p1, Le/e;->v2:I

    .line 37
    .line 38
    :goto_0
    return p1
.end method

.method private final L(Li2/j;)I
    .locals 1
    .annotation build Landroidx/annotation/DrawableRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$a;->a:[I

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
    if-eq p1, v0, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    sget p1, Le/e;->o3:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Le7/l;

    .line 25
    .line 26
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    sget p1, Le/e;->q3:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    sget p1, Le/e;->n3:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    sget p1, Le/e;->p3:I

    .line 37
    .line 38
    :goto_0
    return p1
.end method

.method private final M(Li2/j;)I
    .locals 1
    .annotation build Landroidx/annotation/DrawableRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$a;->a:[I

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
    if-eq p1, v0, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    sget p1, Le/e;->k3:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Le7/l;

    .line 25
    .line 26
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    sget p1, Le/e;->m3:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    sget p1, Le/e;->j3:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    sget p1, Le/e;->l3:I

    .line 37
    .line 38
    :goto_0
    return p1
.end method

.method private final Q(LC5/b;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/C$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->p:LA2/b;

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
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$d;

    .line 16
    .line 17
    move-object/from16 v3, p1

    .line 18
    .line 19
    invoke-direct {v2, v3}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$d;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    new-instance v16, LA2/a;

    .line 23
    .line 24
    sget v3, Le/l;->W9:I

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    new-array v5, v4, [Ljava/lang/Object;

    .line 28
    .line 29
    const/16 v17, 0x0

    .line 30
    .line 31
    if-nez v3, :cond_2

    .line 32
    .line 33
    move-object/from16 v4, v17

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-static {v5, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v1, v3, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const/16 v4, 0x3f

    .line 45
    .line 46
    invoke-static {v3, v4}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    move-object v4, v3

    .line 51
    :goto_0
    sget v3, Le/l;->V9:I

    .line 52
    .line 53
    invoke-virtual {v1, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$e;

    .line 58
    .line 59
    invoke-direct {v6, v2, v0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$e;-><init>(LA7/f;Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)V

    .line 60
    .line 61
    .line 62
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$f;

    .line 63
    .line 64
    invoke-direct {v7, v0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$f;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)V

    .line 65
    .line 66
    .line 67
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$g;

    .line 68
    .line 69
    invoke-direct {v8, v2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$g;-><init>(LA7/f;)V

    .line 70
    .line 71
    .line 72
    const/16 v14, 0x2e0

    .line 73
    .line 74
    const/4 v15, 0x0

    .line 75
    const/4 v9, 0x0

    .line 76
    const/4 v10, 0x0

    .line 77
    const/4 v11, 0x0

    .line 78
    const/4 v12, 0x1

    .line 79
    const/4 v13, 0x0

    .line 80
    move-object/from16 v3, v16

    .line 81
    .line 82
    invoke-direct/range {v3 .. v15}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 83
    .line 84
    .line 85
    invoke-static/range {v16 .. v16}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getParentFragment()Landroidx/fragment/app/Fragment;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    if-eqz v2, :cond_3

    .line 94
    .line 95
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    if-eqz v2, :cond_3

    .line 100
    .line 101
    new-instance v3, LA2/b;

    .line 102
    .line 103
    invoke-direct {v3, v2, v1}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_3
    move-object/from16 v3, v17

    .line 108
    .line 109
    :goto_1
    iput-object v3, v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->p:LA2/b;

    .line 110
    .line 111
    return-void
.end method

.method private final S(Ljava/lang/String;Landroid/view/View;)V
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
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$n;

    .line 9
    .line 10
    invoke-direct {v4, p0, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$n;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$o;

    .line 14
    .line 15
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$o;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)V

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

.method private final T(Landroid/view/View;)V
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


# virtual methods
.method public N()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->GlobalFirewallRulesScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final O()LI2/C;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->o:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/C;

    .line 8
    .line 9
    return-object v0
.end method

.method public final P(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->n:Landroid/widget/ImageView;

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    sget v0, Le/e;->q1:I

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->n:Landroid/widget/ImageView;

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    sget v0, Le/e;->r1:I

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    return-void
.end method

.method public final R(LI2/C$b;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, LI2/C$b;->f()Z

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$h;

    .line 13
    .line 14
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$h;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v4, v5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, LI2/C$b;->c()LX4/a;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-static {v0, v4}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 25
    .line 26
    .line 27
    sget v4, Le/e;->p1:I

    .line 28
    .line 29
    invoke-static {v0, v4, v3, v2, v1}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, LI2/C$b;->c()LX4/a;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v0, v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setStartIconTintByColorStrategy(LX4/a;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-virtual {p1}, LI2/C$b;->f()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p1}, LI2/C$b;->d()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    const/4 v0, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    move v0, v3

    .line 54
    :goto_0
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->P(Z)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, LI2/C$b;->c()LX4/a;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {p2, v0}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, LI2/C$b;->o()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$i;

    .line 69
    .line 70
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$i;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v0, v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, LI2/C$b;->j()Li2/j;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-direct {p0, v0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->L(Li2/j;)I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    invoke-static {p2, v0, v3, v2, v1}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, LI2/C$b;->c()LX4/a;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-static {p3, p2}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1}, LI2/C$b;->p()Z

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$j;

    .line 99
    .line 100
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$j;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p3, p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, LI2/C$b;->k()Li2/j;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-direct {p0, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->M(Li2/j;)I

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    invoke-static {p3, p2, v3, v2, v1}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1}, LI2/C$b;->c()LX4/a;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-static {p4, p2}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1}, LI2/C$b;->a()Z

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    new-instance p3, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$k;

    .line 129
    .line 130
    invoke-direct {p3, p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$k;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p4, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1}, LI2/C$b;->g()Li2/j;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    invoke-direct {p0, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->I(Li2/j;)I

    .line 141
    .line 142
    .line 143
    move-result p2

    .line 144
    invoke-static {p4, p2, v3, v2, v1}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p1}, LI2/C$b;->c()LX4/a;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    invoke-static {p5, p2}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1}, LI2/C$b;->b()Z

    .line 155
    .line 156
    .line 157
    move-result p2

    .line 158
    new-instance p3, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$l;

    .line 159
    .line 160
    invoke-direct {p3, p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$l;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p5, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1}, LI2/C$b;->h()Li2/j;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    invoke-direct {p0, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->J(Li2/j;)I

    .line 171
    .line 172
    .line 173
    move-result p2

    .line 174
    invoke-static {p5, p2, v3, v2, v1}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1}, LI2/C$b;->c()LX4/a;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    invoke-static {p6, p2}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p1}, LI2/C$b;->m()Z

    .line 185
    .line 186
    .line 187
    move-result p2

    .line 188
    new-instance p3, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$m;

    .line 189
    .line 190
    invoke-direct {p3, p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$m;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p6, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p1}, LI2/C$b;->i()Li2/j;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->K(Li2/j;)I

    .line 201
    .line 202
    .line 203
    move-result p1

    .line 204
    invoke-static {p6, p1, v3, v2, v1}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->p:LA2/b;

    .line 208
    .line 209
    if-eqz p1, :cond_2

    .line 210
    .line 211
    invoke-virtual {p1}, LA2/b;->c()Z

    .line 212
    .line 213
    .line 214
    :cond_2
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->N()Lz/e;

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
    sget p3, Le/g;->Q0:I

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

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->p:LA2/b;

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
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->O()LI2/C;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LI2/C;->g()V

    .line 9
    .line 10
    .line 11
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
    invoke-super {p0, p1, p2}, LP1/j;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    sget p2, Le/f;->V5:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Landroid/widget/ImageView;

    .line 16
    .line 17
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->n:Landroid/widget/ImageView;

    .line 18
    .line 19
    sget p2, Le/f;->G5:I

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-virtual {p2, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setEnabled(Z)V

    .line 29
    .line 30
    .line 31
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 32
    .line 33
    sget p2, Le/f;->W9:I

    .line 34
    .line 35
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    move-object v3, p2

    .line 40
    check-cast v3, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 41
    .line 42
    invoke-virtual {v3, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setEnabled(Z)V

    .line 43
    .line 44
    .line 45
    const-string v1, "apply(...)"

    .line 46
    .line 47
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    sget p2, Le/f;->Y9:I

    .line 51
    .line 52
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    move-object v4, p2

    .line 57
    check-cast v4, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 58
    .line 59
    invoke-virtual {v4, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setEnabled(Z)V

    .line 60
    .line 61
    .line 62
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    sget p2, Le/f;->N1:I

    .line 66
    .line 67
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    move-object v5, p2

    .line 72
    check-cast v5, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 73
    .line 74
    invoke-virtual {v5, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setEnabled(Z)V

    .line 75
    .line 76
    .line 77
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    sget p2, Le/f;->P1:I

    .line 81
    .line 82
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    move-object v6, p2

    .line 87
    check-cast v6, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 88
    .line 89
    invoke-virtual {v6, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setEnabled(Z)V

    .line 90
    .line 91
    .line 92
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sget p2, Le/f;->p8:I

    .line 96
    .line 97
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    move-object v7, p2

    .line 102
    check-cast v7, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 103
    .line 104
    invoke-virtual {v7, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setEnabled(Z)V

    .line 105
    .line 106
    .line 107
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    sget p2, Le/f;->X9:I

    .line 111
    .line 112
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    const-string v0, "findViewById(...)"

    .line 117
    .line 118
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    sget v1, Le/f;->Z9:I

    .line 122
    .line 123
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    sget v2, Le/f;->O1:I

    .line 131
    .line 132
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    sget v8, Le/f;->Q1:I

    .line 140
    .line 141
    invoke-virtual {p1, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 142
    .line 143
    .line 144
    move-result-object v8

    .line 145
    invoke-static {v8, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    filled-new-array {p2, v1, v2, v8}, [Landroid/view/View;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    sget p2, Le/f;->x7:I

    .line 153
    .line 154
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    move-object v8, p1

    .line 162
    check-cast v8, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 163
    .line 164
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->O()LI2/C;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {p1}, LI2/C;->f()Landroidx/lifecycle/MutableLiveData;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$b;

    .line 177
    .line 178
    move-object v1, v0

    .line 179
    move-object v2, p0

    .line 180
    invoke-direct/range {v1 .. v9}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;[Landroid/view/View;)V

    .line 181
    .line 182
    .line 183
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$c;

    .line 184
    .line 185
    invoke-direct {v1, v0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment$c;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/LiveData;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->O()LI2/C;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    invoke-virtual {p1}, LI2/C;->g()V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;->O()LI2/C;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    const/4 p2, 0x0

    .line 203
    const/4 v0, 0x1

    .line 204
    invoke-static {p0, p1, p2, v0, p2}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    return-void
.end method
