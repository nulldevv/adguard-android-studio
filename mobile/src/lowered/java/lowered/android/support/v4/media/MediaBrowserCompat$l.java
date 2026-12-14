package lowered.android.support.v4.media;

/** android.support.v4.media.MediaBrowserCompat$l */
public final class MediaBrowserCompat$l {
    /** Ljava/util/List; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.android.support.v4.media.MediaBrowserCompat$l) self).a = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.android.support.v4.media.MediaBrowserCompat$l) self).b = o0;
        return;
    }

    /** a(Landroid/os/Bundle;)Landroid/support/v4/media/MediaBrowserCompat$m; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.android.support.v4.media.MediaBrowserCompat$l) self).b;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.android.support.v4.media.MediaBrowserCompat$l) self).b;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.android.os.Bundle.class);
                    i1 = api.androidx.media.MediaBrowserCompatUtils.areSameOptions(o1, arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.android.support.v4.media.MediaBrowserCompat$l) self).a;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.support.v4.media.MediaBrowserCompat$m.class);
                    return arg1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.MediaBrowserCompat$l) self).a;
        return o0;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.MediaBrowserCompat$l) self).b;
        return o0;
    }
}
