.class public final Lcom/adguard/android/ui/activity/YoutubeActivity$c;
.super Landroid/support/v4/media/session/MediaSessionCompat$b;
.source "YoutubeActivity.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/YoutubeActivity;->n0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0004J\u0017\u0010\u0008\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ!\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "com/adguard/android/ui/activity/YoutubeActivity$c",
        "Landroid/support/v4/media/session/MediaSessionCompat$b;",
        "Le7/E;",
        "i",
        "()V",
        "h",
        "",
        "pos",
        "s",
        "(J)V",
        "",
        "action",
        "Landroid/os/Bundle;",
        "extras",
        "e",
        "(Ljava/lang/String;Landroid/os/Bundle;)V",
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
.field public final synthetic f:Lcom/adguard/android/ui/activity/YoutubeActivity;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/activity/YoutubeActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$c;->f:Lcom/adguard/android/ui/activity/YoutubeActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/support/v4/media/session/MediaSessionCompat$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public e(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    const-string p2, "action"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "com.adguard.youtube.STOP_PLAYBACK"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$c;->f:Lcom/adguard/android/ui/activity/YoutubeActivity;

    .line 15
    .line 16
    invoke-virtual {p1}, Lg3/d;->finishAndRemoveTask()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public h()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$c;->f:Lcom/adguard/android/ui/activity/YoutubeActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lg3/d;->c0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public i()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$c;->f:Lcom/adguard/android/ui/activity/YoutubeActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lg3/d;->c0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public s(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/YoutubeActivity$c;->f:Lcom/adguard/android/ui/activity/YoutubeActivity;

    .line 2
    .line 3
    long-to-float p1, p1

    .line 4
    const/high16 p2, 0x447a0000    # 1000.0f

    .line 5
    .line 6
    div-float/2addr p1, p2

    .line 7
    invoke-static {v0, p1}, Lcom/adguard/android/ui/activity/YoutubeActivity;->f0(Lcom/adguard/android/ui/activity/YoutubeActivity;F)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
