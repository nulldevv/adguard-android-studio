.class public final Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$e;
.super Lkotlin/jvm/internal/r;
.source "TvHomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LF0/b;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LF0/b;",
        "it",
        "Lm6/E;",
        "a",
        "(LF0/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LF0/b;)V
    .locals 9

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LF0/b;->a()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    instance-of v0, p1, LF0/b$a;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-nez p1, :cond_1

    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    sget-object v0, Lc4/f;->a:Lc4/f;

    .line 27
    .line 28
    const/16 v7, 0x3c

    .line 29
    .line 30
    const/4 v8, 0x0

    .line 31
    const-class v2, Lcom/adguard/android/ui/activity/tv/TvAuthActivity;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x0

    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    move-object v1, p1

    .line 38
    invoke-static/range {v0 .. v8}, Lc4/f;->i(Lc4/f;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    instance-of v0, p1, LF0/b$d;

    .line 46
    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;

    .line 50
    .line 51
    sget-object v0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;->Trial:Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;

    .line 52
    .line 53
    invoke-static {p1, v0}, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;->q(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    instance-of v0, p1, LF0/b$b;

    .line 58
    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;

    .line 62
    .line 63
    sget-object v0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;->License:Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;

    .line 64
    .line 65
    invoke-static {p1, v0}, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;->q(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    instance-of p1, p1, LF0/b$c;

    .line 70
    .line 71
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF0/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$e;->a(LF0/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
