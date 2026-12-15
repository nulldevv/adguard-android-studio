package lowered.android.support.v4.media;

/** MediaBrowserCompat.java (android.support.v4.media.MediaBrowserCompat$ItemReceiver) */
public final class MediaBrowserCompat$ItemReceiver {
    public String k;
    /** Landroid/support/v4/media/MediaBrowserCompat$d; */
    public Object l;

    /** a(ILandroid/os/Bundle;)V */
    public static void a(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.android.support.v4.media.session.MediaSessionCompat.l(arg2);
                case 2:
                    if (arg1 != 0) { block = 12; continue; }
                case 3:
                    if (arg2 == null) { block = 12; continue; }
                case 4:
                    oA1 = "media_item";
                    i0 = ((api.android.os.BaseBundle) arg2).containsKey(oA1);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    block = 12; continue;
                case 6:
                    oA1 = ((api.android.os.Bundle) arg2).getParcelable(oA1);
                    if (oA1 == null) { block = 10; continue; }
                case 7:
                    iA2 = (oA1 instanceof api.android.support.v4.media.MediaBrowserCompat$MediaItem ? 1 : 0);
                    if (iA2 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    oA1 = ((api.android.support.v4.media.MediaBrowserCompat$ItemReceiver) self).l;
                    arg2 = ((api.android.support.v4.media.MediaBrowserCompat$ItemReceiver) self).k;
                    ((api.android.support.v4.media.MediaBrowserCompat$d) oA1).a(arg2);
                    block = 11; continue;
                case 10:
                    arg2 = ((api.android.support.v4.media.MediaBrowserCompat$ItemReceiver) self).l;
                    oA1 = bridge.Runtime.cast(oA1, api.android.support.v4.media.MediaBrowserCompat$MediaItem.class);
                    ((api.android.support.v4.media.MediaBrowserCompat$d) arg2).b(oA1);
                case 11:
                    return;
                case 12:
                    oA1 = ((api.android.support.v4.media.MediaBrowserCompat$ItemReceiver) self).l;
                    arg2 = ((api.android.support.v4.media.MediaBrowserCompat$ItemReceiver) self).k;
                    ((api.android.support.v4.media.MediaBrowserCompat$d) oA1).a(arg2);
                    return;
            }
        }
    }
}
