.class public final Lcom/adguard/android/ui/activity/tv/TvExperimentActivity;
.super LQ3/d;
.source "TvExperimentActivity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0003\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/tv/TvExperimentActivity;",
        "LQ3/d;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Lm6/E;",
        "k",
        "(Landroid/os/Bundle;)V",
        "C",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LQ3/d;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic A(Lcom/adguard/android/ui/activity/tv/TvExperimentActivity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/adguard/android/ui/activity/tv/TvExperimentActivity;->B(Lcom/adguard/android/ui/activity/tv/TvExperimentActivity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final B(Lcom/adguard/android/ui/activity/tv/TvExperimentActivity;)V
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
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvExperimentActivity;->C()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final C()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    const-string v0, "<get-lifecycle>(...)"

    .line 6
    .line 7
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget v3, Le/g;->C:I

    .line 11
    .line 12
    sget v4, Le/e;->N1:I

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v6, 0x0

    .line 16
    const-string/jumbo v0, "test"

    .line 17
    .line 18
    .line 19
    move-object v1, p0

    .line 20
    invoke-static/range {v0 .. v6}, LG3/d;->c(Ljava/lang/String;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;IILandroid/os/Bundle;Landroid/view/View;)LG3/c;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public k(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, LQ3/d;->k(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget p1, Le/f;->d0:I

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LQ3/d;->setContentView(I)V

    .line 7
    .line 8
    .line 9
    sget p1, Le/e;->C1:I

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 16
    .line 17
    sget v0, Le/e;->X0:I

    .line 18
    .line 19
    invoke-static {p0, v0}, Landroidx/navigation/ActivityKt;->findNavController(Landroid/app/Activity;I)Landroidx/navigation/NavController;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget v1, Le/g;->C:I

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroidx/navigation/NavController;->setGraph(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->x(Landroidx/navigation/NavController;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 32
    .line 33
    .line 34
    new-instance p1, Landroid/os/Handler;

    .line 35
    .line 36
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 41
    .line 42
    .line 43
    new-instance v0, LE1/a;

    .line 44
    .line 45
    invoke-direct {v0, p0}, LE1/a;-><init>(Lcom/adguard/android/ui/activity/tv/TvExperimentActivity;)V

    .line 46
    .line 47
    .line 48
    const-wide/16 v1, 0xbb8

    .line 49
    .line 50
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 51
    .line 52
    .line 53
    return-void
.end method
