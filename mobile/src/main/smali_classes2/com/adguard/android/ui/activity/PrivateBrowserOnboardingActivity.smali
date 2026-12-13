.class public final Lcom/adguard/android/ui/activity/PrivateBrowserOnboardingActivity;
.super LZ4/l;
.source "PrivateBrowserOnboardingActivity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/PrivateBrowserOnboardingActivity;",
        "LZ4/l;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Le7/E;",
        "r",
        "(Landroid/os/Bundle;)V",
        "",
        "navGraphId",
        "Q",
        "(I)V",
        "base_mobileRelease"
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
    .locals 4

    .line 1
    sget v0, Le/i;->f:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-direct {p0, v0, v3, v1, v2}, LZ4/l;-><init>(IIILkotlin/jvm/internal/h;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public Q(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LZ4/l;->K()Landroidx/navigation/NavController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getNavInflater()Landroidx/navigation/NavInflater;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1, p1}, Landroidx/navigation/NavInflater;->inflate(I)Landroidx/navigation/NavGraph;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget v1, Le/f;->h5:I

    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroidx/navigation/NavGraph;->setStartDestination(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Landroidx/navigation/NavController;->setGraph(Landroidx/navigation/NavGraph;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public r(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, LT4/d;->r(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget p1, Le/g;->O4:I

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LT4/d;->setContentView(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
