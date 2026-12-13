.class public final Lcom/adguard/android/ui/activity/tv/TvMainActivity;
.super LW3/f;
.source "TvMainActivity.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/activity/tv/TvMainActivity$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0018\u0000 B2\u00020\u0001:\u0001CB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\u000b\u001a\u00020\u00062\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0014\u0010\u0003J3\u0010\u0019\u001a&\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00170\u0016\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00180\u0016\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00180\u00160\u0015H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008 \u0010\u0003J\u000f\u0010!\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008!\u0010\u0003J%\u0010$\u001a\u00020\u00062\u0008\u0008\u0001\u0010\"\u001a\u00020\r2\n\u0008\u0002\u0010#\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u001f\u0010(\u001a\u00020\u00112\u0006\u0010\'\u001a\u00020&2\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008*\u0010\u000cJ\u000f\u0010+\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008,\u0010\u0003R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008:\u0010;\u001a\u0004\u0008<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u0010@\u00a8\u0006D"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/tv/TvMainActivity;",
        "LW3/f;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Lm6/E;",
        "k",
        "(Landroid/os/Bundle;)V",
        "Landroid/content/Intent;",
        "intent",
        "l",
        "(Landroid/content/Intent;)V",
        "",
        "keyCode",
        "Landroid/view/KeyEvent;",
        "event",
        "",
        "onKeyDown",
        "(ILandroid/view/KeyEvent;)Z",
        "E",
        "Lm6/s;",
        "",
        "Ls4/e;",
        "Ls4/f;",
        "P",
        "()Lm6/s;",
        "Y",
        "Landroid/view/View;",
        "rootView",
        "Z",
        "(Landroid/view/View;)V",
        "X",
        "O",
        "navigateId",
        "bundle",
        "T",
        "(ILandroid/os/Bundle;)V",
        "",
        "extra",
        "S",
        "(Ljava/lang/String;Landroid/content/Intent;)Z",
        "R",
        "W",
        "V",
        "Landroidx/drawerlayout/widget/DrawerLayout;",
        "v",
        "Landroidx/drawerlayout/widget/DrawerLayout;",
        "navDrawer",
        "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;",
        "w",
        "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;",
        "navigationView",
        "Landroidx/constraintlayout/widget/ConstraintLayout;",
        "x",
        "Landroidx/constraintlayout/widget/ConstraintLayout;",
        "mainSideBar",
        "LU0/a;",
        "y",
        "Lm6/g;",
        "Q",
        "()LU0/a;",
        "settingsManager",
        "z",
        "Landroid/view/View;",
        "lastFocusedView",
        "A",
        "a",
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
.field public static final A:Lcom/adguard/android/ui/activity/tv/TvMainActivity$a;

.field public static final B:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public v:Landroidx/drawerlayout/widget/DrawerLayout;

.field public w:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;

.field public x:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final y:Lm6/g;

.field public z:Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/android/ui/activity/tv/TvMainActivity$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/tv/TvMainActivity$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->A:Lcom/adguard/android/ui/activity/tv/TvMainActivity$a;

    .line 8
    .line 9
    sget v0, Le/e;->T1:I

    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget v1, Le/e;->S1:I

    .line 16
    .line 17
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget v2, Le/e;->W1:I

    .line 22
    .line 23
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    sget v3, Le/e;->V1:I

    .line 28
    .line 29
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Ln6/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->B:Ljava/util/Set;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    sget v0, Le/g;->z:I

    .line 2
    .line 3
    sget v1, Le/e;->X0:I

    .line 4
    .line 5
    invoke-direct {p0, v0, v1}, LW3/f;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 9
    .line 10
    new-instance v0, Lcom/adguard/android/ui/activity/tv/TvMainActivity$i;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/tv/TvMainActivity$i;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->y:Lm6/g;

    .line 21
    .line 22
    return-void
.end method

.method public static synthetic J(Lcom/adguard/android/ui/activity/tv/TvMainActivity;Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->a0(Lcom/adguard/android/ui/activity/tv/TvMainActivity;Landroid/view/View;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic K(Lcom/adguard/android/ui/activity/tv/TvMainActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->L(Lcom/adguard/android/ui/activity/tv/TvMainActivity;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final L(Lcom/adguard/android/ui/activity/tv/TvMainActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string/jumbo p1, "this$0"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->X()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/activity/tv/TvMainActivity;)Landroidx/constraintlayout/widget/ConstraintLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->x:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/activity/tv/TvMainActivity;)Landroidx/navigation/NavController;
    .locals 0

    .line 1
    invoke-virtual {p0}, LW3/f;->D()Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final Q()LU0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->y:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LU0/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public static synthetic U(Lcom/adguard/android/ui/activity/tv/TvMainActivity;ILandroid/os/Bundle;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->T(ILandroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final a0(Lcom/adguard/android/ui/activity/tv/TvMainActivity;Landroid/view/View;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "this$0"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    sget v0, Le/e;->u1:I

    .line 16
    .line 17
    if-ne p2, v0, :cond_0

    .line 18
    .line 19
    iput-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->z:Landroid/view/View;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->X()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method


# virtual methods
.method public E()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->v:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const v2, 0x800003

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v2}, Landroidx/drawerlayout/widget/DrawerLayout;->isDrawerVisible(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-ne v0, v2, :cond_0

    .line 15
    .line 16
    move v1, v2

    .line 17
    :cond_0
    invoke-virtual {p0}, LW3/f;->D()Landroidx/navigation/NavController;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Landroidx/navigation/NavDestination;->getId()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v0, 0x0

    .line 39
    :goto_0
    if-eqz v1, :cond_3

    .line 40
    .line 41
    sget v2, Le/e;->T1:I

    .line 42
    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-ne v3, v2, :cond_3

    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    :goto_1
    if-eqz v1, :cond_4

    .line 57
    .line 58
    iget-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->w:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;

    .line 59
    .line 60
    if-eqz v0, :cond_7

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->P()V

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    sget-object v1, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->B:Ljava/util/Set;

    .line 67
    .line 68
    invoke-static {v1, v0}, Ln6/q;->b0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_6

    .line 73
    .line 74
    invoke-virtual {p0}, LW3/f;->A()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_5

    .line 79
    .line 80
    return-void

    .line 81
    :cond_5
    invoke-virtual {p0}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iput-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->z:Landroid/view/View;

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->X()V

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_6
    invoke-super {p0}, LW3/f;->E()V

    .line 92
    .line 93
    .line 94
    :cond_7
    :goto_2
    return-void
.end method

.method public final O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->v:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const v1, 0x800003

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->closeDrawer(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->z:Landroid/view/View;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 16
    .line 17
    .line 18
    :cond_1
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->z:Landroid/view/View;

    .line 20
    .line 21
    return-void
.end method

.method public final P()Lm6/s;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm6/s<",
            "Ljava/util/List<",
            "Ls4/e;",
            ">;",
            "Ljava/util/List<",
            "Ls4/f;",
            ">;",
            "Ljava/util/List<",
            "Ls4/f;",
            ">;>;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v7, Ls4/e;

    .line 4
    .line 5
    sget v2, Le/j;->c:I

    .line 6
    .line 7
    sget v1, Le/j;->y2:I

    .line 8
    .line 9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-direct/range {p0 .. p0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->Q()LU0/a;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, LU0/a;->M()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 24
    .line 25
    invoke-virtual {v1, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string/jumbo v4, "toLowerCase(...)"

    .line 30
    .line 31
    .line 32
    invoke-static {v1, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    move-object v4, v1

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    const/4 v1, 0x0

    .line 38
    goto :goto_0

    .line 39
    :goto_1
    sget v5, Le/d;->a:I

    .line 40
    .line 41
    sget-object v6, Lcom/adguard/android/ui/activity/tv/TvMainActivity$g;->e:Lcom/adguard/android/ui/activity/tv/TvMainActivity$g;

    .line 42
    .line 43
    move-object v1, v7

    .line 44
    invoke-direct/range {v1 .. v6}, Ls4/e;-><init>(ILjava/lang/Integer;Ljava/lang/String;ILB6/a;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v7}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    new-instance v8, Ls4/f;

    .line 52
    .line 53
    sget v3, Le/j;->z2:I

    .line 54
    .line 55
    sget v5, Le/d;->v:I

    .line 56
    .line 57
    sget v2, Le/e;->T1:I

    .line 58
    .line 59
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    new-instance v7, Lcom/adguard/android/ui/activity/tv/TvMainActivity$c;

    .line 64
    .line 65
    invoke-direct {v7, v0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity$c;-><init>(Lcom/adguard/android/ui/activity/tv/TvMainActivity;)V

    .line 66
    .line 67
    .line 68
    const/4 v4, 0x0

    .line 69
    move-object v2, v8

    .line 70
    invoke-direct/range {v2 .. v7}, Ls4/f;-><init>(ILjava/lang/Integer;ILjava/lang/Integer;Lkotlin/jvm/functions/Function1;)V

    .line 71
    .line 72
    .line 73
    new-instance v2, Ls4/f;

    .line 74
    .line 75
    sget v10, Le/j;->G2:I

    .line 76
    .line 77
    sget v12, Le/d;->w:I

    .line 78
    .line 79
    sget v3, Le/e;->V1:I

    .line 80
    .line 81
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object v13

    .line 85
    new-instance v14, Lcom/adguard/android/ui/activity/tv/TvMainActivity$d;

    .line 86
    .line 87
    invoke-direct {v14, v0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity$d;-><init>(Lcom/adguard/android/ui/activity/tv/TvMainActivity;)V

    .line 88
    .line 89
    .line 90
    const/4 v11, 0x0

    .line 91
    move-object v9, v2

    .line 92
    invoke-direct/range {v9 .. v14}, Ls4/f;-><init>(ILjava/lang/Integer;ILjava/lang/Integer;Lkotlin/jvm/functions/Function1;)V

    .line 93
    .line 94
    .line 95
    new-instance v3, Ls4/f;

    .line 96
    .line 97
    sget v16, Le/j;->c2:I

    .line 98
    .line 99
    sget v18, Le/d;->u:I

    .line 100
    .line 101
    sget v4, Le/e;->S1:I

    .line 102
    .line 103
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v19

    .line 107
    new-instance v4, Lcom/adguard/android/ui/activity/tv/TvMainActivity$e;

    .line 108
    .line 109
    invoke-direct {v4, v0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity$e;-><init>(Lcom/adguard/android/ui/activity/tv/TvMainActivity;)V

    .line 110
    .line 111
    .line 112
    const/16 v17, 0x0

    .line 113
    .line 114
    move-object v15, v3

    .line 115
    move-object/from16 v20, v4

    .line 116
    .line 117
    invoke-direct/range {v15 .. v20}, Ls4/f;-><init>(ILjava/lang/Integer;ILjava/lang/Integer;Lkotlin/jvm/functions/Function1;)V

    .line 118
    .line 119
    .line 120
    new-instance v4, Ls4/f;

    .line 121
    .line 122
    sget v10, Le/j;->r4:I

    .line 123
    .line 124
    sget v12, Le/d;->y:I

    .line 125
    .line 126
    new-instance v14, Lcom/adguard/android/ui/activity/tv/TvMainActivity$f;

    .line 127
    .line 128
    invoke-direct {v14, v0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity$f;-><init>(Lcom/adguard/android/ui/activity/tv/TvMainActivity;)V

    .line 129
    .line 130
    .line 131
    const/4 v13, 0x0

    .line 132
    move-object v9, v4

    .line 133
    invoke-direct/range {v9 .. v14}, Ls4/f;-><init>(ILjava/lang/Integer;ILjava/lang/Integer;Lkotlin/jvm/functions/Function1;)V

    .line 134
    .line 135
    .line 136
    filled-new-array {v8, v2, v3, v4}, [Ls4/f;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-static {v2}, Ln6/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    new-instance v9, Ls4/f;

    .line 145
    .line 146
    sget v4, Le/j;->q4:I

    .line 147
    .line 148
    sget v6, Le/d;->x:I

    .line 149
    .line 150
    sget v3, Le/e;->W1:I

    .line 151
    .line 152
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    new-instance v8, Lcom/adguard/android/ui/activity/tv/TvMainActivity$b;

    .line 157
    .line 158
    invoke-direct {v8, v0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity$b;-><init>(Lcom/adguard/android/ui/activity/tv/TvMainActivity;)V

    .line 159
    .line 160
    .line 161
    const/4 v5, 0x0

    .line 162
    move-object v3, v9

    .line 163
    invoke-direct/range {v3 .. v8}, Ls4/f;-><init>(ILjava/lang/Integer;ILjava/lang/Integer;Lkotlin/jvm/functions/Function1;)V

    .line 164
    .line 165
    .line 166
    invoke-static {v9}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    new-instance v4, Lm6/s;

    .line 171
    .line 172
    invoke-direct {v4, v1, v2, v3}, Lm6/s;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    return-object v4
.end method

.method public final R(Landroid/content/Intent;)V
    .locals 1

    .line 1
    const-string v0, "navigate to tv dns servers"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->S(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->W()V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v0, "navigate to tv about license"

    .line 14
    .line 15
    invoke-virtual {p0, v0, p1}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->S(Ljava/lang/String;Landroid/content/Intent;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->V()V

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_0
    return-void
.end method

.method public final S(Ljava/lang/String;Landroid/content/Intent;)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    invoke-virtual {p2, p1}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return v0
.end method

.method public final T(ILandroid/os/Bundle;)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/IdRes;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, LW3/f;->D()Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getCurrentDestination()Landroidx/navigation/NavDestination;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/navigation/NavDestination;->getId()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-ne v0, p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, LW3/f;->D()Landroidx/navigation/NavController;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0, p1, p2}, Landroidx/navigation/NavController;->navigate(ILandroid/os/Bundle;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method public final V()V
    .locals 3

    .line 1
    sget v0, Le/e;->U1:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-static {p0, v0, v1, v2, v1}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->U(Lcom/adguard/android/ui/activity/tv/TvMainActivity;ILandroid/os/Bundle;ILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final W()V
    .locals 4

    .line 1
    sget v0, Le/e;->V1:I

    .line 2
    .line 3
    new-instance v1, Landroid/os/Bundle;

    .line 4
    .line 5
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string/jumbo v2, "tv-add-dns-server"

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Lm6/E;->a:Lm6/E;

    .line 16
    .line 17
    invoke-virtual {p0, v0, v1}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->T(ILandroid/os/Bundle;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final X()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->v:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const v1, 0x800003

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->openDrawer(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->w:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->O()V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final Y()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->v:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lcom/adguard/android/ui/activity/tv/TvMainActivity$h;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity$h;-><init>(Lcom/adguard/android/ui/activity/tv/TvMainActivity;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroidx/drawerlayout/widget/DrawerLayout;->addDrawerListener(Landroidx/drawerlayout/widget/DrawerLayout$DrawerListener;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final Z(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LE1/e;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LE1/e;-><init>(Lcom/adguard/android/ui/activity/tv/TvMainActivity;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/ViewTreeObserver;->addOnGlobalFocusChangeListener(Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public k(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, LQ3/d;->k(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget p1, Le/f;->c:I

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LQ3/d;->setContentView(I)V

    .line 7
    .line 8
    .line 9
    sget p1, Le/e;->Z0:I

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;

    .line 16
    .line 17
    iput-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->w:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;

    .line 18
    .line 19
    sget p1, Le/e;->q0:I

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Landroidx/drawerlayout/widget/DrawerLayout;

    .line 26
    .line 27
    iput-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->v:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 28
    .line 29
    sget p1, Le/e;->u1:I

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 36
    .line 37
    iput-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->x:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->P()Lm6/s;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Lm6/s;->a()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Ljava/util/List;

    .line 48
    .line 49
    invoke-virtual {p1}, Lm6/s;->b()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Ljava/util/List;

    .line 54
    .line 55
    invoke-virtual {p1}, Lm6/s;->c()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Ljava/util/List;

    .line 60
    .line 61
    iget-object v2, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->v:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 62
    .line 63
    if-eqz v2, :cond_0

    .line 64
    .line 65
    sget v3, Le/b;->k:I

    .line 66
    .line 67
    invoke-static {p0, v3}, LB2/c;->a(Landroid/content/Context;I)I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    invoke-virtual {v2, v3}, Landroidx/drawerlayout/widget/DrawerLayout;->setScrimColor(I)V

    .line 72
    .line 73
    .line 74
    :cond_0
    invoke-virtual {p0}, LW3/f;->D()Landroidx/navigation/NavController;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    if-eqz v2, :cond_1

    .line 79
    .line 80
    iget-object v3, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->w:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;

    .line 81
    .line 82
    if-eqz v3, :cond_1

    .line 83
    .line 84
    invoke-virtual {v3, v2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->setupWithNavController(Landroidx/navigation/NavController;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    iget-object v2, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->w:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;

    .line 88
    .line 89
    if-eqz v2, :cond_2

    .line 90
    .line 91
    iget-object v3, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->v:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 92
    .line 93
    invoke-virtual {v2, v0, v1, p1, v3}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->Q(Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/drawerlayout/widget/DrawerLayout;)V

    .line 94
    .line 95
    .line 96
    :cond_2
    iget-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->x:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 97
    .line 98
    if-eqz p1, :cond_3

    .line 99
    .line 100
    new-instance v0, LE1/d;

    .line 101
    .line 102
    invoke-direct {v0, p0}, LE1/d;-><init>(Lcom/adguard/android/ui/activity/tv/TvMainActivity;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 106
    .line 107
    .line 108
    :cond_3
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->Y()V

    .line 109
    .line 110
    .line 111
    const p1, 0x1020002

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const-string v0, "findViewById(...)"

    .line 119
    .line 120
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->Z(Landroid/view/View;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    if-eqz p1, :cond_4

    .line 131
    .line 132
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->R(Landroid/content/Intent;)V

    .line 133
    .line 134
    .line 135
    :cond_4
    return-void
.end method

.method public l(Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, LW3/f;->l(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->R(Landroid/content/Intent;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    invoke-super {p0, p1, p2}, Landroidx/appcompat/app/AppCompatActivity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->v:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const v2, 0x800003

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v2}, Landroidx/drawerlayout/widget/DrawerLayout;->isDrawerVisible(I)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    return v1

    .line 24
    :cond_1
    const/16 v0, 0x16

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    if-ne p1, v0, :cond_4

    .line 28
    .line 29
    iget-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->x:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 30
    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/view/View;->isFocusable()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-nez p1, :cond_3

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->O()V

    .line 40
    .line 41
    .line 42
    :cond_2
    move v1, v2

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->O()V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_4
    iget-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->w:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;

    .line 49
    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    iget-object v1, p0, Lcom/adguard/android/ui/activity/tv/TvMainActivity;->v:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 53
    .line 54
    invoke-virtual {v0, p1, p2, v1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;->N(ILandroid/view/KeyEvent;Landroidx/drawerlayout/widget/DrawerLayout;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    :goto_0
    return v1
.end method
