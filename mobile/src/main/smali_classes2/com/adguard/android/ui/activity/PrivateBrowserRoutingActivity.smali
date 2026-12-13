.class public final Lcom/adguard/android/ui/activity/PrivateBrowserRoutingActivity;
.super LN1/t;
.source "PrivateBrowserRoutingActivity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007H\u0014\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\u0003R\u001a\u0010\u0012\u001a\u00020\r8\u0014X\u0094D\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\r8\u0014X\u0094D\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u000f\u001a\u0004\u0008\u0014\u0010\u0011R\u001a\u0010\u001b\u001a\u00020\u00168\u0014X\u0094\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/PrivateBrowserRoutingActivity;",
        "LN1/t;",
        "<init>",
        "()V",
        "",
        "P",
        "()Ljava/lang/String;",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Le7/E;",
        "r",
        "(Landroid/os/Bundle;)V",
        "N",
        "",
        "v",
        "Z",
        "J",
        "()Z",
        "needInstallSplash",
        "w",
        "D",
        "shouldConfigureEdgeToEdge",
        "LC2/g;",
        "x",
        "LC2/g;",
        "O",
        "()LC2/g;",
        "symbioticConfiguration",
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
.field public final v:Z

.field public final w:Z

.field public final x:LC2/g;


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 1
    const-string v0, "private-browser-routing-activity"

    .line 2
    .line 3
    invoke-direct {p0, v0}, LN1/t;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC2/g;

    .line 7
    .line 8
    const/4 v5, 0x6

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    move-object v1, v0

    .line 14
    invoke-direct/range {v1 .. v6}, LC2/g;-><init>(ZZZILkotlin/jvm/internal/h;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/adguard/android/ui/activity/PrivateBrowserRoutingActivity;->x:LC2/g;

    .line 18
    .line 19
    return-void
.end method

.method private final P()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    :cond_0
    sget-object v0, LH5/c;->a:LH5/c;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-string v2, "android.intent.extra.TEXT"

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, LH5/c;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :cond_1
    return-object v0
.end method


# virtual methods
.method public D()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/activity/PrivateBrowserRoutingActivity;->w:Z

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic G()LT4/f;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/PrivateBrowserRoutingActivity;->O()LC2/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public J()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/activity/PrivateBrowserRoutingActivity;->v:Z

    .line 2
    .line 3
    return v0
.end method

.method public N()V
    .locals 9

    .line 1
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 2
    .line 3
    new-instance v3, Landroid/os/Bundle;

    .line 4
    .line 5
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "browser_url"

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/adguard/android/ui/activity/PrivateBrowserRoutingActivity;->P()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v3, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-object v1, Le7/E;->a:Le7/E;

    .line 18
    .line 19
    const/16 v7, 0x38

    .line 20
    .line 21
    const/4 v8, 0x0

    .line 22
    const-class v2, Lcom/adguard/android/ui/activity/PrivateBrowserActivity;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v6, 0x0

    .line 27
    move-object v1, p0

    .line 28
    invoke-static/range {v0 .. v8}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public O()LC2/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/PrivateBrowserRoutingActivity;->x:LC2/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public r(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    sget-object v0, LW3/f;->a:LW3/f;

    .line 2
    .line 3
    invoke-static {p0}, LG2/c;->a(Landroid/content/Context;)LW3/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, LW3/f;->g(LW3/e;)Lm3/s;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/PrivateBrowserRoutingActivity;->N()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-super {p0, p1}, Ls4/a;->r(Landroid/os/Bundle;)V

    .line 18
    .line 19
    .line 20
    sget p1, Le/f;->y6:I

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    sget v0, Le/k;->o:I

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;->setAnimation(I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/airbnb/lottie/LottieAnimationView;->u()V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method
