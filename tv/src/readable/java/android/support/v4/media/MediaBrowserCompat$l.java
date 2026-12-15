package android.support.v4.media;

import android.os.Bundle;
import androidx.media.MediaBrowserCompatUtils;
import java.util.ArrayList;
import java.util.List;

/** MediaBrowserCompat.java */
public class MediaBrowserCompat$l {
    public final List a = new ArrayList();
    public final List b = new ArrayList();

    public MediaBrowserCompat$m a(Bundle bundle) {
        for (int index = 0; index < this.b.size(); index++) {
            if (MediaBrowserCompatUtils.areSameOptions((Bundle)this.b.get(index), bundle)) {
                return (MediaBrowserCompat$m)this.a.get(index);
            }
        }

        return null;
    }

    public List b() {
        return this.a;
    }

    public List c() {
        return this.b;
    }
}
