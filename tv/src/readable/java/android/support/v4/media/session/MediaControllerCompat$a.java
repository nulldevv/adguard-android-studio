package android.support.v4.media.session;

import android.media.session.MediaController.Callback;
import android.os.Bundle;
import android.os.IBinder.DeathRecipient;
import android.support.v4.media.MediaMetadataCompat;
import java.util.List;

/** MediaControllerCompat.java */
public abstract class MediaControllerCompat$a implements DeathRecipient {
    public final Callback a = new android.support.v4.media.session.MediaControllerCompat$a$a(this);
    public a b;

    public void a(MediaControllerCompat$c value) {
    }

    public void b(Bundle bundle) {
    }

    public void binderDied() {
        this.i(8, null, null);
    }

    public void c(MediaMetadataCompat mediaMetadataCompat) {
    }

    public void d(PlaybackStateCompat playbackStateCompat) {
    }

    public void e(List list) {
    }

    public void f(CharSequence charSequence) {
    }

    public void g() {
    }

    public void h(String text, Bundle bundle) {
    }

    public void i(int number, Object value, Bundle bundle) {
    }
}
