.class public final Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;
.super LG3/b;
.source "TvUpdatesFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$a;,
        Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \u00132\u00020\u0001:\u000289B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0003J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001bJ9\u0010\"\u001a\u00020\u000e2\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001d2\u0006\u0010\u001f\u001a\u00020\n2\u0010\u0008\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010 H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0013\u0010%\u001a\u00020$*\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u0013\u0010\'\u001a\u00020\u000e*\u00020\nH\u0002\u00a2\u0006\u0004\u0008\'\u0010\u0016J\u0013\u0010(\u001a\u00020\u000e*\u00020\nH\u0002\u00a2\u0006\u0004\u0008(\u0010\u0016R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-R$\u00103\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020$\u0018\u00010/8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u00106\u00a8\u0006:"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;",
        "LG3/b;",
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
        "Lm6/E;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "onResume",
        "onDestroyView",
        "m",
        "()Landroid/view/View;",
        "F",
        "(Landroid/view/View;)V",
        "Lb2/t$e;",
        "configuration",
        "",
        "D",
        "(Lb2/t$e;)Z",
        "E",
        "",
        "from",
        "to",
        "Lkotlin/Function0;",
        "onContainerReady",
        "y",
        "([Landroid/view/View;Landroid/view/View;LB6/a;)V",
        "Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;",
        "G",
        "(Lb2/t$e;)Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;",
        "B",
        "A",
        "Lb2/t;",
        "j",
        "Lm6/g;",
        "C",
        "()Lb2/t;",
        "vm",
        "LF4/a;",
        "",
        "k",
        "LF4/a;",
        "updateStateBox",
        "Landroid/animation/Animator;",
        "l",
        "Landroid/animation/Animator;",
        "currentAnimator",
        "a",
        "b",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final m:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$a;

.field public static final n:LF2/a;


# instance fields
.field public final j:Lm6/g;

.field public k:LF4/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF4/a<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;",
            ">;"
        }
    .end annotation
.end field

.field public l:Landroid/animation/Animator;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->m:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$a;

    .line 8
    .line 9
    new-instance v0, LF2/a;

    .line 10
    .line 11
    sget-object v1, LF2/q;->a:LF2/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LF2/a;-><init>(LF2/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->n:LF2/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LG3/b;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$p;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$p;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$q;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Lm6/k;->NONE:Lm6/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$r;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$r;-><init>(LB6/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Lm6/h;->b(Lm6/k;LB6/a;)Lm6/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v3, Lb2/t;

    .line 27
    .line 28
    invoke-static {v3}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$s;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$s;-><init>(Lm6/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$t;

    .line 38
    .line 39
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$t;-><init>(LB6/a;Lm6/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;LB6/a;LB6/a;LB6/a;)Lm6/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->j:Lm6/g;

    .line 47
    .line 48
    return-void
.end method

.method public static final synthetic r(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;[Landroid/view/View;Landroid/view/View;LB6/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->y([Landroid/view/View;Landroid/view/View;LB6/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic s(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->A(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic t(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LG3/b;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic u(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->B(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic v(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;)LF4/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->k:LF4/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic w(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;)Lb2/t;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->C()Lb2/t;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic x(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Lb2/t$e;)Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->G(Lb2/t$e;)Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic z(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;[Landroid/view/View;Landroid/view/View;LB6/a;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->y([Landroid/view/View;Landroid/view/View;LB6/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final A(Landroid/view/View;)V
    .locals 2

    .line 1
    instance-of v0, p1, Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroid/view/ViewGroup;

    .line 7
    .line 8
    const/high16 v1, 0x60000

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/view/View;->setClickable(Z)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final B(Landroid/view/View;)V
    .locals 2

    .line 1
    instance-of v0, p1, Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroid/view/ViewGroup;

    .line 7
    .line 8
    const/high16 v1, 0x40000

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/view/View;->setClickable(Z)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final C()Lb2/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->j:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lb2/t;

    .line 8
    .line 9
    return-object v0
.end method

.method public final D(Lb2/t$e;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Lb2/t$e;->c()Lb2/t$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lb2/t$c$a;->a:Lb2/t$c$a;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1}, Lb2/t$e;->b()Lb2/t$b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lb2/t$b$b;->a:Lb2/t$b$b;

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, Lb2/t$e;->d()Lb2/t$d;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    sget-object v0, Lb2/t$d$a;->a:Lb2/t$d$a;

    .line 30
    .line 31
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 41
    :goto_1
    return p1
.end method

.method public final E(Lb2/t$e;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lb2/t$e;->a()Lb2/t$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of p1, p1, Lb2/t$a$d;

    .line 6
    .line 7
    xor-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    return p1
.end method

.method public final F(Landroid/view/View;)V
    .locals 21

    .line 1
    move-object/from16 v10, p1

    .line 2
    .line 3
    sget v0, Le/e;->M0:I

    .line 4
    .line 5
    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    move-object v11, v0

    .line 10
    check-cast v11, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 11
    .line 12
    sget v0, Le/e;->H0:I

    .line 13
    .line 14
    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    move-object v12, v0

    .line 19
    check-cast v12, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 20
    .line 21
    sget v0, Le/e;->y0:I

    .line 22
    .line 23
    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    move-object v13, v0

    .line 28
    check-cast v13, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 29
    .line 30
    sget v0, Le/e;->O0:I

    .line 31
    .line 32
    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    move-object v8, v0

    .line 37
    check-cast v8, Landroid/widget/TextView;

    .line 38
    .line 39
    sget v0, Le/e;->N0:I

    .line 40
    .line 41
    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    move-object v9, v0

    .line 46
    check-cast v9, Landroid/widget/TextView;

    .line 47
    .line 48
    sget v0, Le/e;->J0:I

    .line 49
    .line 50
    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    move-object v14, v0

    .line 55
    check-cast v14, Landroid/widget/TextView;

    .line 56
    .line 57
    sget v0, Le/e;->I0:I

    .line 58
    .line 59
    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    move-object v15, v0

    .line 64
    check-cast v15, Landroid/widget/TextView;

    .line 65
    .line 66
    sget v0, Le/e;->d:I

    .line 67
    .line 68
    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    move-object/from16 v16, v0

    .line 73
    .line 74
    check-cast v16, Landroid/widget/Button;

    .line 75
    .line 76
    sget v0, Le/e;->v1:I

    .line 77
    .line 78
    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    move-object/from16 v17, v0

    .line 83
    .line 84
    check-cast v17, Landroid/widget/Button;

    .line 85
    .line 86
    sget v0, Le/e;->x0:I

    .line 87
    .line 88
    invoke-virtual {v10, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    move-object/from16 v18, v0

    .line 93
    .line 94
    check-cast v18, Landroid/widget/Button;

    .line 95
    .line 96
    new-instance v7, LF4/b;

    .line 97
    .line 98
    new-instance v0, Ljava/lang/Object;

    .line 99
    .line 100
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 101
    .line 102
    .line 103
    invoke-direct {v7, v0}, LF4/b;-><init>(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    sget-object v6, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->Updating:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 107
    .line 108
    new-instance v5, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;

    .line 109
    .line 110
    move-object v0, v5

    .line 111
    move-object/from16 v1, p0

    .line 112
    .line 113
    move-object v2, v12

    .line 114
    move-object v3, v13

    .line 115
    move-object v4, v11

    .line 116
    move-object v10, v5

    .line 117
    move-object v5, v8

    .line 118
    move-object/from16 v19, v15

    .line 119
    .line 120
    move-object v15, v6

    .line 121
    move-object/from16 v6, p1

    .line 122
    .line 123
    move-object/from16 v20, v14

    .line 124
    .line 125
    move-object v14, v7

    .line 126
    move-object v7, v9

    .line 127
    invoke-direct/range {v0 .. v7}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$g;-><init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/view/View;Landroid/widget/TextView;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v14, v15, v10}, LF4/b;->a(Lx2/c;Lkotlin/jvm/functions/Function1;)LF4/b;

    .line 131
    .line 132
    .line 133
    move-result-object v10

    .line 134
    sget-object v14, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->Downloading:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 135
    .line 136
    new-instance v15, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$h;

    .line 137
    .line 138
    move-object v0, v15

    .line 139
    invoke-direct/range {v0 .. v7}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$h;-><init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/view/View;Landroid/widget/TextView;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v10, v14, v15}, LF4/b;->a(Lx2/c;Lkotlin/jvm/functions/Function1;)LF4/b;

    .line 143
    .line 144
    .line 145
    move-result-object v10

    .line 146
    sget-object v14, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->FilterErrorAppUpdateNotAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 147
    .line 148
    new-instance v15, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$i;

    .line 149
    .line 150
    move-object v0, v15

    .line 151
    move-object v2, v11

    .line 152
    move-object v4, v12

    .line 153
    move-object/from16 v5, v20

    .line 154
    .line 155
    move-object/from16 v7, v19

    .line 156
    .line 157
    move-object/from16 v8, v16

    .line 158
    .line 159
    move-object/from16 v9, v17

    .line 160
    .line 161
    invoke-direct/range {v0 .. v9}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$i;-><init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/Button;Landroid/widget/Button;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v10, v14, v15}, LF4/b;->a(Lx2/c;Lkotlin/jvm/functions/Function1;)LF4/b;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    sget-object v14, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->FilterErrorAppUpdateAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 169
    .line 170
    new-instance v15, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$j;

    .line 171
    .line 172
    move-object v0, v15

    .line 173
    invoke-direct/range {v0 .. v9}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$j;-><init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/Button;Landroid/widget/Button;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v10, v14, v15}, LF4/b;->a(Lx2/c;Lkotlin/jvm/functions/Function1;)LF4/b;

    .line 177
    .line 178
    .line 179
    move-result-object v10

    .line 180
    sget-object v14, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->AppUpdateAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 181
    .line 182
    new-instance v15, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$k;

    .line 183
    .line 184
    move-object v0, v15

    .line 185
    invoke-direct/range {v0 .. v9}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$k;-><init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/Button;Landroid/widget/Button;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v10, v14, v15}, LF4/b;->a(Lx2/c;Lkotlin/jvm/functions/Function1;)LF4/b;

    .line 189
    .line 190
    .line 191
    move-result-object v10

    .line 192
    sget-object v14, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->AppUpdateDownloaded:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 193
    .line 194
    new-instance v15, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$l;

    .line 195
    .line 196
    move-object v0, v15

    .line 197
    invoke-direct/range {v0 .. v9}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$l;-><init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/Button;Landroid/widget/Button;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v10, v14, v15}, LF4/b;->a(Lx2/c;Lkotlin/jvm/functions/Function1;)LF4/b;

    .line 201
    .line 202
    .line 203
    move-result-object v10

    .line 204
    sget-object v14, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->AppUpdateDownloadError:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 205
    .line 206
    new-instance v15, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$m;

    .line 207
    .line 208
    move-object v0, v15

    .line 209
    invoke-direct/range {v0 .. v9}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$m;-><init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/Button;Landroid/widget/Button;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v10, v14, v15}, LF4/b;->a(Lx2/c;Lkotlin/jvm/functions/Function1;)LF4/b;

    .line 213
    .line 214
    .line 215
    move-result-object v10

    .line 216
    sget-object v14, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->SomeUpdatesNotInstalled:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 217
    .line 218
    new-instance v15, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$n;

    .line 219
    .line 220
    move-object v0, v15

    .line 221
    invoke-direct/range {v0 .. v9}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$n;-><init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/TextView;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/Button;Landroid/widget/Button;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v10, v14, v15}, LF4/b;->a(Lx2/c;Lkotlin/jvm/functions/Function1;)LF4/b;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    sget-object v7, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->Done:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 229
    .line 230
    new-instance v8, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$o;

    .line 231
    .line 232
    move-object v1, v8

    .line 233
    move-object/from16 v2, p0

    .line 234
    .line 235
    move-object v3, v11

    .line 236
    move-object v5, v13

    .line 237
    move-object/from16 v6, v18

    .line 238
    .line 239
    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$o;-><init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/Button;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v0, v7, v8}, LF4/b;->a(Lx2/c;Lkotlin/jvm/functions/Function1;)LF4/b;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-virtual {v0}, LF4/b;->b()LF4/a;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    move-object/from16 v1, p0

    .line 251
    .line 252
    iput-object v0, v1, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->k:LF4/a;

    .line 253
    .line 254
    return-void
.end method

.method public final G(Lb2/t$e;)Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;
    .locals 3

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->n:LF2/a;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Received configuration = "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, LF2/a;->debug(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->D(Lb2/t$e;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->E(Lb2/t$e;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    sget-object p1, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->FilterErrorAppUpdateNotAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    if-eqz v0, :cond_1

    .line 39
    .line 40
    if-nez v1, :cond_1

    .line 41
    .line 42
    sget-object p1, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->FilterErrorAppUpdateAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    if-nez v0, :cond_2

    .line 46
    .line 47
    invoke-virtual {p1}, Lb2/t$e;->a()Lb2/t$a;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    instance-of v1, v1, Lb2/t$a$d;

    .line 52
    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    sget-object p1, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->AppUpdateAvailable:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    if-nez v0, :cond_3

    .line 59
    .line 60
    invoke-virtual {p1}, Lb2/t$e;->a()Lb2/t$a;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    instance-of v1, v1, Lb2/t$a$b;

    .line 65
    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    sget-object p1, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->SomeUpdatesNotInstalled:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    if-nez v0, :cond_4

    .line 72
    .line 73
    invoke-virtual {p1}, Lb2/t$e;->a()Lb2/t$a;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    instance-of p1, p1, Lb2/t$a$a;

    .line 78
    .line 79
    if-eqz p1, :cond_4

    .line 80
    .line 81
    sget-object p1, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->Done:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    sget-object p1, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->Done:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 85
    .line 86
    :goto_0
    return-object p1
.end method

.method public m()Landroid/view/View;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Le/f;->x:I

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->l:Landroid/animation/Animator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->l:Landroid/animation/Animator;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->k:LF4/a;

    .line 12
    .line 13
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->k:LF4/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    sget-object v1, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->Updating:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, LF4/a;->a(Lx2/c;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->C()Lb2/t;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lb2/t;->j()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/Fragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->F(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->C()Lb2/t;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lb2/t;->h()Lc4/h;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const-string v0, "getViewLifecycleOwner(...)"

    .line 26
    .line 27
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$d;

    .line 31
    .line 32
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$d;-><init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;)V

    .line 33
    .line 34
    .line 35
    new-instance v2, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$f;

    .line 36
    .line 37
    invoke-direct {v2, v1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$f;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, p2, v2}, Lc4/h;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->C()Lb2/t;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Lb2/t;->g()Lc4/h;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$e;

    .line 59
    .line 60
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$e;-><init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;)V

    .line 61
    .line 62
    .line 63
    new-instance v1, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$f;

    .line 64
    .line 65
    invoke-direct {v1, v0}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$f;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, p2, v1}, Lc4/h;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final y([Landroid/view/View;Landroid/view/View;LB6/a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Landroid/view/View;",
            "Landroid/view/View;",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->l:Landroid/animation/Animator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/Animator;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v1, Ld4/a;->a:Ld4/a;

    .line 9
    .line 10
    filled-new-array {p2}, [Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    new-instance v6, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$c;

    .line 15
    .line 16
    invoke-direct {v6, p1, p0, p2, p3}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$c;-><init>([Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;LB6/a;)V

    .line 17
    .line 18
    .line 19
    const/16 v7, 0xa

    .line 20
    .line 21
    const/4 v8, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    move-object v2, p1

    .line 25
    invoke-static/range {v1 .. v8}, Ld4/a;->p(Ld4/a;[Landroid/view/View;Z[Landroid/view/View;ZLB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->l:Landroid/animation/Animator;

    .line 30
    .line 31
    return-void
.end method
