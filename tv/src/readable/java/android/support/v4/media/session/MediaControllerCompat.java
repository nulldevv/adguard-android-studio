package android.support.v4.media.session;

import android.content.Context;
import android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.view.KeyEvent;
import java.util.concurrent.ConcurrentHashMap;

public final class MediaControllerCompat {
    public final MediaControllerCompat$b a;
    public final MediaSessionCompat$Token b;
    public final ConcurrentHashMap c = new ConcurrentHashMap();

    public MediaControllerCompat(Context context, MediaSessionCompat$Token token) {
        if (token != null) {
            this.b = token;
            this.a = new MediaControllerCompat$MediaControllerImplApi21(context, token);
        } else {
            throw new IllegalArgumentException("sessionToken must not be null");
        }
    }

    public boolean a(KeyEvent keyEvent) {
        if (keyEvent != null) {
            return this.a.a(keyEvent);
        } else {
            throw new IllegalArgumentException("KeyEvent may not be null");
        }
    }
}
