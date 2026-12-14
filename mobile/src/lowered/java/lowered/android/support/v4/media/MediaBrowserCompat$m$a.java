package lowered.android.support.v4.media;

/** android.support.v4.media.MediaBrowserCompat$m$a */
public final class MediaBrowserCompat$m$a {
    /** Landroid/support/v4/media/MediaBrowserCompat$m; */
    public Object a;

    /** <init>(Landroid/support/v4/media/MediaBrowserCompat$m;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.support.v4.media.MediaBrowserCompat$m$a) self).a = arg1;
        ((api.android.media.browse.MediaBrowser$SubscriptionCallback) self).$init();
        return;
    }

    /** a(Ljava/util/List;Landroid/os/Bundle;)Ljava/util/List; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = "android.media.browse.extra.PAGE";
                    i1 = -1;
                    i0 = ((api.android.os.BaseBundle) arg2).getInt(o0, i1);
                    o2 = "android.media.browse.extra.PAGE_SIZE";
                    iA2 = ((api.android.os.BaseBundle) arg2).getInt(o2, i1);
                    if (i0 != i1) { block = 5; continue; }
                case 3:
                    if (iA2 != i1) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    i1 = iA2 * i0;
                    i2 = i1 + iA2;
                    if (i0 < 0) { block = 12; continue; }
                case 6:
                    i0 = 1;
                    if (iA2 < i0) { block = 12; continue; }
                case 7:
                    iA2 = ((api.java.util.List) arg1).size();
                    if (i1 < iA2) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    iA2 = ((api.java.util.List) arg1).size();
                    if (i2 <= iA2) { block = 11; continue; }
                case 10:
                    i2 = ((api.java.util.List) arg1).size();
                case 11:
                    arg1 = ((api.java.util.List) arg1).subList(i1, i2);
                    return arg1;
                case 12:
                    arg1 = api.java.util.Collections.emptyList();
                    return arg1;
            }
        }
    }

    /** onChildrenLoaded(Ljava/lang/String;Ljava/util/List;)V */
    public static void onChildrenLoaded(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$m$a) self).a;
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$m) o0).c;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.support.v4.media.MediaBrowserCompat$l.class);
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$m$a) self).a;
                    arg2 = api.android.support.v4.media.MediaBrowserCompat$MediaItem.b(arg2);
                    ((api.android.support.v4.media.MediaBrowserCompat$m) o0).a(arg1, arg2);
                    block = 11; continue;
                case 5:
                    arg2 = api.android.support.v4.media.MediaBrowserCompat$MediaItem.b(arg2);
                    o1 = ((api.android.support.v4.media.MediaBrowserCompat$l) o0).b();
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$l) o0).c();
                    i2 = 0;
                    o2 = null;
                case 6:
                    i3 = ((api.java.util.List) o1).size();
                    if (i2 >= i3) { block = 11; continue; }
                case 7:
                    o3 = ((api.java.util.List) o0).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    o3 = ((api.android.support.v4.media.MediaBrowserCompat$m$a) self).a;
                    ((api.android.support.v4.media.MediaBrowserCompat$m) o3).a(arg1, arg2);
                    block = 10; continue;
                case 9:
                    o4 = ((api.android.support.v4.media.MediaBrowserCompat$m$a) self).a;
                    o5 = ((api.android.support.v4.media.MediaBrowserCompat$m$a) self).a(arg2, o3);
                    ((api.android.support.v4.media.MediaBrowserCompat$m) o4).b(arg1, o5, o3);
                case 10:
                    i2 = i2 + 1;
                    block = 6; continue;
                case 11:
                    return;
            }
        }
    }

    /** onError(Ljava/lang/String;)V */
    public static void onError(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.MediaBrowserCompat$m$a) self).a;
        ((api.android.support.v4.media.MediaBrowserCompat$m) o0).c(arg1);
        return;
    }
}
