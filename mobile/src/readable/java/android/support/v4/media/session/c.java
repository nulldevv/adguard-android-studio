package android.support.v4.media.session;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;

/** R8$$SyntheticClass */
public final class c {
    private c() {}

    public static MediaSession a(Context context, String text, Bundle bundle) {
        return new MediaSession(context, text, bundle);
    }
}
