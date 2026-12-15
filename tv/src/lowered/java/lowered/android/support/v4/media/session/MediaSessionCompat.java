package lowered.android.support.v4.media.session;

/** MediaSessionCompat.java (android.support.v4.media.session.MediaSessionCompat) */
public final class MediaSessionCompat {
    /** Landroid/support/v4/media/session/MediaControllerCompat; */
    public Object a;

    /** a(Landroid/os/Bundle;)V */
    public static void a(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.android.support.v4.media.session.MediaSessionCompat.class;
                    o0 = ((api.java.lang.Class) o0).getClassLoader();
                    ((api.android.os.Bundle) arg1).setClassLoader(o0);
                case 2:
                    return;
            }
        }
    }

    /** c(Landroid/os/Bundle;)Landroid/os/Bundle; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    api.android.support.v4.media.session.MediaSessionCompat.a(arg1);
                case 3:
                    try {
                        ((api.android.os.BaseBundle) arg1).isEmpty();
                    } catch (caught.api.android.os.BadParcelableException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    arg1 = "MediaSessionCompat";
                    o1 = "Could not unparcel the data.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, o1);
                    return o0;
            }
        }
    }

    /** b()Landroid/support/v4/media/session/MediaControllerCompat; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.MediaSessionCompat) self).a;
        return o0;
    }
}
