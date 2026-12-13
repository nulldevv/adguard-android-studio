.class public final Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;
.super LV1/e;
.source "PaywallAllFeaturesFragment.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\u000b\u001a\u00020\u00062\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u0008J\u000f\u0010\u0010\u001a\u00020\u000fH\u0014\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J/\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001f\u00a8\u0006!"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;",
        "LV1/e;",
        "<init>",
        "()V",
        "Landroid/view/View;",
        "view",
        "Le7/E;",
        "M",
        "(Landroid/view/View;)V",
        "LI2/T$c;",
        "promotion",
        "B",
        "(LI2/T$c;)V",
        "onDestroyView",
        "L",
        "",
        "w",
        "()I",
        "Landroid/widget/Button;",
        "positiveButton",
        "neutralButton",
        "alreadyPurchasedButton",
        "preloader",
        "A",
        "(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V",
        "Landroid/widget/ScrollView;",
        "p",
        "Landroid/widget/ScrollView;",
        "scrollView",
        "Lx2/b;",
        "q",
        "Lx2/b;",
        "promotionBanner",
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
.field public p:Landroid/widget/ScrollView;

.field public q:Lx2/b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    sget v0, Le/g;->n1:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, LV1/e;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic Q(Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;->R(Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final R(Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LV1/e;->x()LI2/T;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, Lz/d;->CloseSellingScreen:Lz/d;

    .line 11
    .line 12
    invoke-virtual {p0}, LV1/e;->u()Lz/e;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p1, v0, v1}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method


# virtual methods
.method public A(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V
    .locals 7

    .line 1
    const-string v0, "positiveButton"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "neutralButton"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "alreadyPurchasedButton"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "preloader"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lh5/a;->a:Lh5/a;

    .line 22
    .line 23
    filled-new-array {p4}, [Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const/4 p4, 0x3

    .line 28
    new-array v4, p4, [Landroid/view/View;

    .line 29
    .line 30
    const/4 p4, 0x0

    .line 31
    aput-object p1, v4, p4

    .line 32
    .line 33
    const/4 p4, 0x1

    .line 34
    aput-object p2, v4, p4

    .line 35
    .line 36
    const/4 p4, 0x2

    .line 37
    aput-object p3, v4, p4

    .line 38
    .line 39
    new-instance v6, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$a;

    .line 40
    .line 41
    invoke-direct {v6, p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$a;-><init>(Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;)V

    .line 42
    .line 43
    .line 44
    const/4 v3, 0x1

    .line 45
    const/4 v5, 0x1

    .line 46
    invoke-virtual/range {v1 .. v6}, Lh5/a;->o([Landroid/view/View;Z[Landroid/view/View;ZLt7/a;)Landroid/animation/Animator;

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public B(LI2/T$c;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;->q:Lx2/b;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, LI2/T$c;->d()LR0/a;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, LI2/T$c;->c()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    move-object v1, v2

    .line 21
    :cond_0
    invoke-virtual {v0, v1}, Lx2/b;->c(LR0/a;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public L(Landroid/view/View;)V
    .locals 4

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/f;->t7:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/Button;

    .line 13
    .line 14
    sget v1, Le/f;->T6:I

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroid/widget/Button;

    .line 21
    .line 22
    sget v2, Le/f;->R0:I

    .line 23
    .line 24
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Landroid/widget/Button;

    .line 29
    .line 30
    sget v3, Le/f;->x7:I

    .line 31
    .line 32
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-static {v2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0, v1, v2, p1}, LV1/e;->G(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public M(Landroid/view/View;)V
    .locals 4

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/f;->y8:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/ScrollView;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;->p:Landroid/widget/ScrollView;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    new-array v1, v1, [Landroid/view/View;

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-static {v0, v1, v3, v2, v3}, LW4/o;->f(Landroid/view/View;[Landroid/view/View;Landroid/view/View;ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    new-instance v0, Lx2/b;

    .line 27
    .line 28
    sget v1, Le/f;->z7:I

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const-string v2, "findViewById(...)"

    .line 35
    .line 36
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    new-instance v2, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$b;

    .line 40
    .line 41
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment$b;-><init>(Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;)V

    .line 42
    .line 43
    .line 44
    invoke-direct {v0, v1, v2}, Lx2/b;-><init>(Landroid/view/View;Lt7/a;)V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;->q:Lx2/b;

    .line 48
    .line 49
    sget v0, Le/f;->i2:I

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Landroid/widget/ImageView;

    .line 56
    .line 57
    new-instance v0, LV1/f;

    .line 58
    .line 59
    invoke-direct {v0, p0}, LV1/f;-><init>(Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;->q:Lx2/b;

    .line 3
    .line 4
    invoke-super {p0}, LV1/e;->onDestroyView()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public w()I
    .locals 1

    .line 1
    sget v0, Le/l;->At:I

    .line 2
    .line 3
    return v0
.end method
