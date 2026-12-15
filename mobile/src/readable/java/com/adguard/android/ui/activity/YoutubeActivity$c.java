package com.adguard.android.ui.activity;

import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat$b;
import kotlin.jvm.internal.p;

/** YoutubeActivity.kt */
@kotlin.Metadata(
    d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016\u00a2\u0006\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010"},
    d2 = {"com/adguard/android/ui/activity/YoutubeActivity$c", "Landroid/support/v4/media/session/MediaSessionCompat$b;", "Le7/E;", "i", "()V", "h", "", "pos", "s", "(J)V", "", "action", "Landroid/os/Bundle;", "extras", "e", "(Ljava/lang/String;Landroid/os/Bundle;)V", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class YoutubeActivity$c extends MediaSessionCompat$b {
    public final YoutubeActivity f;

    public YoutubeActivity$c(YoutubeActivity youtubeActivity) {
        this.f = youtubeActivity;
    }

    public void e(String action, Bundle extras) {
        p.g(action, "action");
        if (p.b(action, "com.adguard.youtube.STOP_PLAYBACK")) {
            this.f.finishAndRemoveTask();
        }
    }

    public void h() {
        this.f.c0();
    }

    public void i() {
        this.f.c0();
    }

    public void s(long pos) {
        YoutubeActivity.f0(this.f, (float)pos / 1000.0F);
    }
}
