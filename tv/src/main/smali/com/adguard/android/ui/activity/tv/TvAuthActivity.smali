.class public final Lcom/adguard/android/ui/activity/tv/TvAuthActivity;
.super LQ3/g;
.source "TvAuthActivity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\t\u0010\u0003\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/tv/TvAuthActivity;",
        "LQ3/g;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Lm6/E;",
        "k",
        "(Landroid/os/Bundle;)V",
        "A",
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
    .locals 1

    .line 1
    sget v0, Le/e;->K1:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, LQ3/g;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public A()V
    .locals 9

    .line 1
    sget-object v0, Lc4/f;->a:Lc4/f;

    .line 2
    .line 3
    const/16 v7, 0x3c

    .line 4
    .line 5
    const/4 v8, 0x0

    .line 6
    const-class v2, Lcom/adguard/android/ui/activity/tv/TvOnboardingActivity;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    move-object v1, p0

    .line 13
    invoke-static/range {v0 .. v8}, Lc4/f;->i(Lc4/f;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public k(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, LQ3/d;->k(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget p1, Le/f;->f:I

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LQ3/d;->setContentView(I)V

    .line 7
    .line 8
    .line 9
    sget p1, Le/e;->K1:I

    .line 10
    .line 11
    invoke-static {p0, p1}, Landroidx/navigation/ActivityKt;->findNavController(Landroid/app/Activity;I)Landroidx/navigation/NavController;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget v0, Le/g;->a:I

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroidx/navigation/NavController;->setGraph(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
