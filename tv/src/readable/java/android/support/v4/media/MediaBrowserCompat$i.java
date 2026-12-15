package android.support.v4.media;

import android.os.Bundle;
import android.os.Messenger;
import android.support.v4.media.session.MediaSessionCompat$Token;
import java.util.List;

/** MediaBrowserCompat.java */
public interface MediaBrowserCompat$i {
    void b(Messenger messenger, String text, MediaSessionCompat$Token token, Bundle bundle);

    void c(Messenger messenger, String text, List list, Bundle bundle, Bundle bundle2);

    void g(Messenger messenger);
}
