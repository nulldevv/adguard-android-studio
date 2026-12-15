package lowered.android.support.v4.media;

/** MediaBrowserCompat.java (android.support.v4.media.MediaBrowserCompat$SearchResultReceiver) */
public final class MediaBrowserCompat$SearchResultReceiver {
    public String k;
    /** Landroid/os/Bundle; */
    public Object l;
    /** Landroid/support/v4/media/MediaBrowserCompat$j; */
    public Object m;

    /** a(ILandroid/os/Bundle;)V */
    public static void a(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.android.support.v4.media.session.MediaSessionCompat.l(arg2);
                case 2:
                    if (arg1 != 0) { block = 13; continue; }
                case 3:
                    if (arg2 == null) { block = 13; continue; }
                case 4:
                    oA1 = "search_results";
                    i0 = ((api.android.os.BaseBundle) arg2).containsKey(oA1);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    block = 13; continue;
                case 6:
                    oA1 = ((api.android.os.Bundle) arg2).getParcelableArray(oA1);
                    if (oA1 == null) { block = 11; continue; }
                case 7:
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                    i0 = java.lang.reflect.Array.getLength(oA1);
                    i1 = 0;
                    o1 = null;
                case 8:
                    if (i1 >= i0) { block = 10; continue; }
                case 9:
                    o2 = ((Object[]) oA1)[i1];
                    o2 = bridge.Runtime.cast(o2, api.android.support.v4.media.MediaBrowserCompat$MediaItem.class);
                    ((api.java.util.List) arg2).add(o2);
                    i1 = i1 + 1;
                    block = 8; continue;
                case 10:
                    oA1 = ((api.android.support.v4.media.MediaBrowserCompat$SearchResultReceiver) self).m;
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$SearchResultReceiver) self).k;
                    o1 = ((api.android.support.v4.media.MediaBrowserCompat$SearchResultReceiver) self).l;
                    ((api.android.support.v4.media.MediaBrowserCompat$j) oA1).b(o0, o1, arg2);
                    block = 12; continue;
                case 11:
                    oA1 = ((api.android.support.v4.media.MediaBrowserCompat$SearchResultReceiver) self).m;
                    arg2 = ((api.android.support.v4.media.MediaBrowserCompat$SearchResultReceiver) self).k;
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$SearchResultReceiver) self).l;
                    ((api.android.support.v4.media.MediaBrowserCompat$j) oA1).a(arg2, o0);
                case 12:
                    return;
                case 13:
                    oA1 = ((api.android.support.v4.media.MediaBrowserCompat$SearchResultReceiver) self).m;
                    arg2 = ((api.android.support.v4.media.MediaBrowserCompat$SearchResultReceiver) self).k;
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$SearchResultReceiver) self).l;
                    ((api.android.support.v4.media.MediaBrowserCompat$j) oA1).a(arg2, o0);
                    return;
            }
        }
    }
}
