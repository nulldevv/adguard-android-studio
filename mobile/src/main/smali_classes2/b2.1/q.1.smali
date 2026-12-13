.class public final Lb2/q;
.super Ljava/lang/Object;
.source "HttpsCertificateActivation.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Landroidx/fragment/app/Fragment;",
        "Le7/E;",
        "a",
        "(Landroidx/fragment/app/Fragment;)V",
        "base_mobileRelease"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(Landroidx/fragment/app/Fragment;)V
    .locals 16

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    move-object/from16 v2, p0

    .line 4
    .line 5
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lk3/a;->a:Lk3/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Lk3/a;->g()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    sget-object v1, Lcom/adguard/android/ui/activity/HttpsCaActivationActivity;->x:Lcom/adguard/android/ui/activity/HttpsCaActivationActivity$a;

    .line 17
    .line 18
    const/4 v5, 0x6

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    move-object/from16 v2, p0

    .line 23
    .line 24
    invoke-static/range {v1 .. v6}, Lcom/adguard/android/ui/activity/HttpsCaActivationActivity$a;->d(Lcom/adguard/android/ui/activity/HttpsCaActivationActivity$a;Landroidx/fragment/app/Fragment;ZLJ/q;ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 29
    .line 30
    .line 31
    move-result-object v8

    .line 32
    if-nez v8, :cond_1

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    :try_start_0
    sget-object v7, Lg5/k;->a:Lg5/k;

    .line 36
    .line 37
    const-class v9, Lcom/adguard/android/ui/activity/HttpsCaInstallationActivity;

    .line 38
    .line 39
    const/16 v14, 0x3c

    .line 40
    .line 41
    const/4 v15, 0x0

    .line 42
    const/4 v10, 0x0

    .line 43
    const/4 v11, 0x0

    .line 44
    const/4 v12, 0x0

    .line 45
    const/4 v13, 0x0

    .line 46
    invoke-static/range {v7 .. v15}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    new-instance v1, La5/h;

    .line 57
    .line 58
    invoke-direct {v1, v0}, La5/h;-><init>(Landroid/view/View;)V

    .line 59
    .line 60
    .line 61
    sget v0, Le/l;->zk:I

    .line 62
    .line 63
    invoke-virtual {v1, v0}, La5/b;->r(I)La5/b;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, La5/h;

    .line 68
    .line 69
    invoke-virtual {v0}, La5/b;->y()V

    .line 70
    .line 71
    .line 72
    :cond_2
    :goto_0
    return-void
.end method
