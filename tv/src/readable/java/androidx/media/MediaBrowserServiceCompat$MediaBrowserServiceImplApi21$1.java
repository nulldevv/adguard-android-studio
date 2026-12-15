package androidx.media;

import android.os.Bundle;
import android.support.v4.media.session.b;
import android.support.v4.media.session.MediaSessionCompat$Token;
import androidx.core.app.BundleCompat;
import androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21;
import java.util.Iterator;

/** MediaBrowserServiceCompat.java */
class MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1 implements Runnable {
    final MediaBrowserServiceCompat$MediaBrowserServiceImplApi21 this$1;
    final MediaSessionCompat$Token val$token;

    public MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1(MediaBrowserServiceCompat$MediaBrowserServiceImplApi21 this$1, MediaSessionCompat$Token val$token) {
        this.this$1 = this$1;
        this.val$token = val$token;
    }

    public void run() {
        if (!this.this$1.mRootExtrasList.isEmpty()) {
            b value = this.val$token.c();
            if (value != null) {
                Iterator iterator = this.this$1.mRootExtrasList.iterator();

                while (iterator.hasNext()) {
                    BundleCompat.putBinder((Bundle)iterator.next(), "extra_session_binder", value.asBinder());
                }
            }

            this.this$1.mRootExtrasList.clear();
        }

        this.this$1.mServiceFwk.setSessionToken((android.media.session.MediaSession.Token)this.val$token.e());
    }
}
