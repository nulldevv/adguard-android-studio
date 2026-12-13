.class public final Lcom/adguard/android/ui/activity/YoutubeActivity;
.super Lg3/d;
.source "YoutubeActivity.kt"

# interfaces
.implements Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\u0010\u0010\u0004JE\u0010\u001b\u001a\u00020\n2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0014\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJG\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\n0\u001d2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\"\u0010\u0004JA\u0010&\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\u0008\u0010%\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008&\u0010\u001cR\u001b\u0010,\u001a\u00020\'8TX\u0094\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00086\u0010)\u001a\u0004\u00087\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008;\u0010)\u001a\u0004\u0008<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008@\u0010)\u001a\u0004\u0008A\u0010BR\u001b\u0010G\u001a\u00020D8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010)\u001a\u0004\u0008E\u0010FR\u001b\u0010K\u001a\u00020H8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008*\u0010)\u001a\u0004\u0008I\u0010J\u00a8\u0006L"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/YoutubeActivity;",
        "Lg3/d;",
        "Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;",
        "<init>",
        "()V",
        "Lz/e;",
        "h0",
        "()Lz/e;",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Le7/E;",
        "onCreate",
        "(Landroid/os/Bundle;)V",
        "onDestroy",
        "U",
        "a0",
        "M",
        "",
        "videoTitle",
        "channel",
        "Landroid/graphics/Bitmap;",
        "thumbnail",
        "",
        "playing",
        "",
        "currentTime",
        "duration",
        "b0",
        "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;ZFF)V",
        "Lkotlin/Function2;",
        "LJ4/a;",
        "Landroid/content/Context;",
        "m0",
        "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Z)Lkotlin/jvm/functions/Function2;",
        "n0",
        "title",
        "artist",
        "albumArt",
        "o0",
        "Lg3/d$d;",
        "G",
        "Le7/g;",
        "N",
        "()Lg3/d$d;",
        "configuration",
        "LS4/e;",
        "H",
        "LS4/e;",
        "currentNotificationId",
        "Landroid/support/v4/media/session/MediaSessionCompat;",
        "I",
        "Landroid/support/v4/media/session/MediaSessionCompat;",
        "mediaSession",
        "Lm3/e;",
        "J",
        "g0",
        "()Lm3/e;",
        "bus",
        "LG0/c;",
        "K",
        "k0",
        "()LG0/c;",
        "notificationManager",
        "Lx/a;",
        "L",
        "i0",
        "()Lx/a;",
        "distributionManager",
        "LF5/f;",
        "j0",
        "()LF5/f;",
        "localization",
        "LI2/f0;",
        "l0",
        "()LI2/f0;",
        "vm",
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
.field public final G:Le7/g;

.field public H:LS4/e;

.field public I:Landroid/support/v4/media/session/MediaSessionCompat;

.field public final J:Le7/g;

.field public final K:Le7/g;

.field public final L:Le7/g;

.field public final M:Le7/g;

.field public final N:Le7/g;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, Lg3/d;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/activity/YoutubeActivity$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/activity/YoutubeActivity$a;-><init>(Lcom/adguard/android/ui/activity/YoutubeActivity;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->G:Le7/g;

    .line 14
    .line 15
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 16
    .line 17
    new-instance v0, Lcom/adguard/android/ui/activity/YoutubeActivity$d;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/YoutubeActivity$d;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->J:Le7/g;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/android/ui/activity/YoutubeActivity$e;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/YoutubeActivity$e;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->K:Le7/g;

    .line 39
    .line 40
    new-instance v0, Lcom/adguard/android/ui/activity/YoutubeActivity$f;

    .line 41
    .line 42
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/YoutubeActivity$f;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->L:Le7/g;

    .line 50
    .line 51
    new-instance v0, Lcom/adguard/android/ui/activity/YoutubeActivity$g;

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/YoutubeActivity$g;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->M:Le7/g;

    .line 61
    .line 62
    new-instance v0, Lcom/adguard/android/ui/activity/YoutubeActivity$h;

    .line 63
    .line 64
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/YoutubeActivity$h;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance v2, Landroidx/lifecycle/ViewModelLazy;

    .line 68
    .line 69
    const-class v3, LI2/f0;

    .line 70
    .line 71
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    new-instance v4, Lcom/adguard/android/ui/activity/YoutubeActivity$i;

    .line 76
    .line 77
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/activity/YoutubeActivity$i;-><init>(Landroidx/activity/ComponentActivity;)V

    .line 78
    .line 79
    .line 80
    new-instance v5, Lcom/adguard/android/ui/activity/YoutubeActivity$j;

    .line 81
    .line 82
    invoke-direct {v5, v1, p0}, Lcom/adguard/android/ui/activity/YoutubeActivity$j;-><init>(Lt7/a;Landroidx/activity/ComponentActivity;)V

    .line 83
    .line 84
    .line 85
    invoke-direct {v2, v3, v4, v0, v5}, Landroidx/lifecycle/ViewModelLazy;-><init>(Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)V

    .line 86
    .line 87
    .line 88
    iput-object v2, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->N:Le7/g;

    .line 89
    .line 90
    return-void
.end method

.method public static final synthetic d0(Lcom/adguard/android/ui/activity/YoutubeActivity;)LF5/f;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->j0()LF5/f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e0(Lcom/adguard/android/ui/activity/YoutubeActivity;)Landroid/support/v4/media/session/MediaSessionCompat;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->I:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f0(Lcom/adguard/android/ui/activity/YoutubeActivity;F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lg3/d;->Y(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final g0()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->J:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/e;

    .line 8
    .line 9
    return-object v0
.end method

.method private final k0()LG0/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->K:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG0/c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public M()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->H:LS4/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->k0()LG0/c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, v0}, LS4/b;->k(LS4/e;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->H:LS4/e;

    .line 14
    .line 15
    return-void
.end method

.method public N()Lg3/d$d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->G:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lg3/d$d;

    .line 8
    .line 9
    return-object v0
.end method

.method public U()V
    .locals 10

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->i0()Lx/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lx/a;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v1, Lg5/k;->a:Lg5/k;

    .line 12
    .line 13
    new-instance v4, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v0, "open disabled youtube player dialog"

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-virtual {v4, v0, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 22
    .line 23
    .line 24
    sget-object v0, Le7/E;->a:Le7/E;

    .line 25
    .line 26
    const/16 v8, 0x38

    .line 27
    .line 28
    const/4 v9, 0x0

    .line 29
    const-class v3, Lcom/adguard/android/ui/activity/MainActivity;

    .line 30
    .line 31
    const/4 v5, 0x0

    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    move-object v2, p0

    .line 35
    invoke-static/range {v1 .. v9}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    invoke-virtual {p0}, Lg3/d;->P()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    sget-object v0, Lz/e;->YoutubePlayerScreen:Lz/e;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    sget-object v0, Lz/e;->YoutubePlayerFailedScreen:Lz/e;

    .line 52
    .line 53
    :goto_0
    invoke-direct {p0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->g0()Lm3/e;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {p0, p0, v1, v0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->b(Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lg3/d;->P()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->l0()LI2/f0;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p0, v1, v0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->i(LM5/a;LJ3/k;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    invoke-super {p0}, Lg3/d;->U()V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public a0()V
    .locals 2

    .line 1
    invoke-super {p0}, Lg3/d;->a0()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lz/e;->YoutubePlayerFailedScreen:Lz/e;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->g0()Lm3/e;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {p0, p0, v1, v0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->b(Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->l0()LI2/f0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0, v1, v0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->i(LM5/a;LJ3/k;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public b(Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->d(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public b0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;ZFF)V
    .locals 8

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual/range {p0 .. p6}, Lcom/adguard/android/ui/activity/YoutubeActivity;->o0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;ZFF)V

    .line 7
    .line 8
    .line 9
    iget-object v7, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->H:LS4/e;

    .line 10
    .line 11
    if-eqz v7, :cond_1

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->k0()LG0/c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, LG0/a;->Media:LG0/a;

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/activity/YoutubeActivity;->m0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Z)Lkotlin/jvm/functions/Function2;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const/16 v5, 0x8

    .line 24
    .line 25
    const/4 v6, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    move-object v2, v7

    .line 28
    invoke-static/range {v0 .. v6}, LS4/f$a;->c(LS4/f;LS4/c;LS4/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-direct {p0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->k0()LG0/c;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sget-object v1, LG0/a;->Media:LG0/a;

    .line 37
    .line 38
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/activity/YoutubeActivity;->m0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Z)Lkotlin/jvm/functions/Function2;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const/4 v3, 0x4

    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v5, 0x0

    .line 45
    move-object p1, v0

    .line 46
    move-object p2, v1

    .line 47
    move-object p3, v2

    .line 48
    move-object p4, v5

    .line 49
    move p5, v3

    .line 50
    move-object p6, v4

    .line 51
    invoke-static/range {p1 .. p6}, LS4/f$a;->b(LS4/f;LS4/c;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LS4/e;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    :goto_0
    iput-object v7, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->H:LS4/e;

    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    :goto_1
    invoke-static {}, Lg3/d;->O()LC3/a;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-string v1, "Some meta info is null, not showing notification"

    .line 63
    .line 64
    invoke-virtual {v0, v1}, LC3/a;->warn(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->h0()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h0()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->OtherActivityScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public i(LM5/a;LJ3/k;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->b(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final i0()Lx/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->L:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lx/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final j0()LF5/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->M:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LF5/f;

    .line 8
    .line 9
    return-object v0
.end method

.method public final l0()LI2/f0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->N:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/f0;

    .line 8
    .line 9
    return-object v0
.end method

.method public final m0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Z)Lkotlin/jvm/functions/Function2;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Landroid/graphics/Bitmap;",
            "Z)",
            "Lkotlin/jvm/functions/Function2<",
            "LJ4/a;",
            "Landroid/content/Context;",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    sget p4, Le/e;->u3:I

    .line 4
    .line 5
    :goto_0
    move v5, p4

    .line 6
    goto :goto_1

    .line 7
    :cond_0
    sget p4, Le/e;->v3:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :goto_1
    new-instance p4, Lcom/adguard/android/ui/activity/YoutubeActivity$b;

    .line 11
    .line 12
    move-object v0, p4

    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    move-object v3, p0

    .line 16
    move-object v4, p3

    .line 17
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/activity/YoutubeActivity$b;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/activity/YoutubeActivity;Landroid/graphics/Bitmap;I)V

    .line 18
    .line 19
    .line 20
    return-object p4
.end method

.method public final n0()V
    .locals 2

    .line 1
    new-instance v0, Landroid/support/v4/media/session/MediaSessionCompat;

    .line 2
    .line 3
    const-string v1, "AdGuardYouTubePlayer"

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/support/v4/media/session/MediaSessionCompat;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Landroid/support/v4/media/session/MediaSessionCompat;->g(Z)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/adguard/android/ui/activity/YoutubeActivity$c;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/activity/YoutubeActivity$c;-><init>(Lcom/adguard/android/ui/activity/YoutubeActivity;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/support/v4/media/session/MediaSessionCompat;->h(Landroid/support/v4/media/session/MediaSessionCompat$b;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->I:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 21
    .line 22
    return-void
.end method

.method public final o0(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;ZFF)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->I:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Landroid/support/v4/media/MediaMetadataCompat$b;

    .line 7
    .line 8
    invoke-direct {v1}, Landroid/support/v4/media/MediaMetadataCompat$b;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "android.media.metadata.TITLE"

    .line 12
    .line 13
    invoke-virtual {v1, v2, p1}, Landroid/support/v4/media/MediaMetadataCompat$b;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/support/v4/media/MediaMetadataCompat$b;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v1, "android.media.metadata.ARTIST"

    .line 18
    .line 19
    invoke-virtual {p1, v1, p2}, Landroid/support/v4/media/MediaMetadataCompat$b;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/support/v4/media/MediaMetadataCompat$b;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string p2, "android.media.metadata.ALBUM_ART"

    .line 24
    .line 25
    invoke-virtual {p1, p2, p3}, Landroid/support/v4/media/MediaMetadataCompat$b;->b(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/support/v4/media/MediaMetadataCompat$b;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const/16 p2, 0x3e8

    .line 30
    .line 31
    int-to-float p2, p2

    .line 32
    mul-float/2addr p6, p2

    .line 33
    float-to-long v1, p6

    .line 34
    const-string p3, "android.media.metadata.DURATION"

    .line 35
    .line 36
    invoke-virtual {p1, p3, v1, v2}, Landroid/support/v4/media/MediaMetadataCompat$b;->c(Ljava/lang/String;J)Landroid/support/v4/media/MediaMetadataCompat$b;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Landroid/support/v4/media/MediaMetadataCompat$b;->a()Landroid/support/v4/media/MediaMetadataCompat;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v0, p1}, Landroid/support/v4/media/session/MediaSessionCompat;->j(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 45
    .line 46
    .line 47
    new-instance p1, Landroid/support/v4/media/session/PlaybackStateCompat$b;

    .line 48
    .line 49
    invoke-direct {p1}, Landroid/support/v4/media/session/PlaybackStateCompat$b;-><init>()V

    .line 50
    .line 51
    .line 52
    if-eqz p4, :cond_1

    .line 53
    .line 54
    const/4 p3, 0x3

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    const/4 p3, 0x2

    .line 57
    :goto_0
    mul-float/2addr p5, p2

    .line 58
    float-to-long p4, p5

    .line 59
    const/high16 p2, 0x3f800000    # 1.0f

    .line 60
    .line 61
    invoke-virtual {p1, p3, p4, p5, p2}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->d(IJF)Landroid/support/v4/media/session/PlaybackStateCompat$b;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const-wide/16 p2, 0x307

    .line 66
    .line 67
    invoke-virtual {p1, p2, p3}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->c(J)Landroid/support/v4/media/session/PlaybackStateCompat$b;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    new-instance p2, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction$b;

    .line 72
    .line 73
    sget p3, Le/l;->GF:I

    .line 74
    .line 75
    invoke-virtual {p0, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    sget p4, Le/e;->t3:I

    .line 80
    .line 81
    const-string p5, "com.adguard.youtube.STOP_PLAYBACK"

    .line 82
    .line 83
    invoke-direct {p2, p5, p3, p4}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction$b;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction$b;->a()Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-virtual {p1, p2}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->a(Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;)Landroid/support/v4/media/session/PlaybackStateCompat$b;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p1}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->b()Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {v0, p1}, Landroid/support/v4/media/session/MediaSessionCompat;->k(Landroid/support/v4/media/session/PlaybackStateCompat;)V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lg3/d;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/YoutubeActivity;->n0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Lg3/d;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->I:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/support/v4/media/session/MediaSessionCompat;->f()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity;->I:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 13
    .line 14
    return-void
.end method
