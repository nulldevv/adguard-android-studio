package lowered.android.support.v4.media;

/** MediaBrowserCompat.java (android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver) */
public final class MediaBrowserCompat$CustomActionResultReceiver {
    public String k;
    /** Landroid/os/Bundle; */
    public Object l;
    /** Landroid/support/v4/media/MediaBrowserCompat$c; */
    public Object m;

    /** a(ILandroid/os/Bundle;)V */
    public static void a(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver) self).m;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.android.support.v4.media.session.MediaSessionCompat.a(arg2);
                    i0 = -1;
                    if (arg1 == i0) { block = 8; continue; }
                case 3:
                    if (arg1 == 0) { block = 7; continue; }
                case 4:
                    i0 = 1;
                    if (arg1 == i0) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unknown result code: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = " (extras=";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver) self).l;
                    ((api.java.lang.StringBuilder) o0).append$2(oA1);
                    oA1 = ", resultData=";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    oA1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg2 = "MediaBrowserCompat";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(arg2, oA1);
                    block = 9; continue;
                case 6:
                    oA1 = ((api.android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver) self).m;
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver) self).k;
                    o1 = ((api.android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver) self).l;
                    ((api.android.support.v4.media.MediaBrowserCompat$c) oA1).b(o0, o1, arg2);
                    block = 9; continue;
                case 7:
                    oA1 = ((api.android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver) self).m;
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver) self).k;
                    o1 = ((api.android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver) self).l;
                    ((api.android.support.v4.media.MediaBrowserCompat$c) oA1).c(o0, o1, arg2);
                    block = 9; continue;
                case 8:
                    oA1 = ((api.android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver) self).m;
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver) self).k;
                    o1 = ((api.android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver) self).l;
                    ((api.android.support.v4.media.MediaBrowserCompat$c) oA1).a(o0, o1, arg2);
                case 9:
                    return;
            }
        }
    }
}
