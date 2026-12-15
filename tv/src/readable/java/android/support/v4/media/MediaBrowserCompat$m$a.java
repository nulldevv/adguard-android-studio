package android.support.v4.media;

import android.media.browse.MediaBrowser.SubscriptionCallback;
import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaBrowserCompat$l;
import android.support.v4.media.MediaBrowserCompat$m;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/** MediaBrowserCompat.java */
public class MediaBrowserCompat$m$a extends SubscriptionCallback {
    public final MediaBrowserCompat$m a;

    public MediaBrowserCompat$m$a(MediaBrowserCompat$m value) {
        this.a = value;
    }

    public List a(List list, Bundle bundle) {
        if (list == null) {
            return null;
        } else {
            int number = bundle.getInt("android.media.browse.extra.PAGE", -1);
            int number2 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
            if (number == -1 && number2 == -1) {
                return list;
            } else {
                int number3 = number2 * number;
                int number4 = number3 + number2;
                if (number >= 0 && number2 >= 1 && number3 < list.size()) {
                    number = number4;
                    if (number4 > list.size()) {
                        number = list.size();
                    }

                    return list.subList(number3, number);
                } else {
                    return Collections.emptyList();
                }
            }
        }
    }

    public void onChildrenLoaded(String text, List list) {
        WeakReference weakReference = this.a.c;
        MediaBrowserCompat$l value;
        if (weakReference == null) {
            value = null;
        } else {
            value = (MediaBrowserCompat$l)weakReference.get();
        }

        if (value == null) {
            this.a.a(text, MediaBrowserCompat$MediaItem.b(list));
        } else {
            List list2 = MediaBrowserCompat$MediaItem.b(list);
            list = value.b();
            List list3 = value.c();

            for (int index = 0; index < list.size(); index++) {
                Bundle bundle = (Bundle)list3.get(index);
                if (bundle == null) {
                    this.a.a(text, list2);
                } else {
                    this.a.b(text, this.a(list2, bundle), bundle);
                }
            }
        }
    }

    public void onError(String text) {
        this.a.c(text);
    }
}
