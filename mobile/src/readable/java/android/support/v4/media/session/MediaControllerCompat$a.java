package android.support.v4.media.session;

import android.media.session.MediaController;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat$a$a;
import android.support.v4.media.session.MediaControllerCompat$c;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import java.util.List;

/** MediaControllerCompat.java */
public abstract class MediaControllerCompat$a implements IBinder.DeathRecipient {
    public final MediaController.Callback a = new MediaControllerCompat$a$a(this);
    public a b;

    public void a(MediaControllerCompat$c mediaControllerCompat$c) {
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

    public void h(String string, Bundle bundle) {
    }

    public void i(int n2, Object object, Bundle bundle) {
    }
}
