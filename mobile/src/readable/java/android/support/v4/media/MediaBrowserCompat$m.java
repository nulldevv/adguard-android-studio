package android.support.v4.media;

import android.media.browse.MediaBrowser.SubscriptionCallback;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.ref.WeakReference;
import java.util.List;

/** MediaBrowserCompat.java */
public abstract class MediaBrowserCompat$m {
    public final SubscriptionCallback a;
    public final IBinder b = new Binder();
    public WeakReference c;

    public MediaBrowserCompat$m() {
        this.a = new MediaBrowserCompat$m$b(this);
    }

    public void a(String text, List list) {
    }

    public void b(String text, List list, Bundle bundle) {
    }

    public void c(String text) {
    }

    public void d(String text, Bundle bundle) {
    }
}
