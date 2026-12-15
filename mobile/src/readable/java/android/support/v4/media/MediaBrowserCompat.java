package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.util.Log;

public final class MediaBrowserCompat {
    public static final boolean b = Log.isLoggable("MediaBrowserCompat", 3);
    public final MediaBrowserCompat$e a;

    public MediaBrowserCompat(Context context, ComponentName componentName, MediaBrowserCompat$b value, Bundle bundle) {
        this.a = new MediaBrowserCompat$h(context, componentName, value, bundle);
    }

    public void a() {
        Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
        this.a.f();
    }

    public void b() {
        this.a.e();
    }

    public MediaSessionCompat$Token c() {
        return this.a.a();
    }
}
