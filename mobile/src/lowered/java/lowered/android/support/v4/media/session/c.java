package lowered.android.support.v4.media.session;

/** android.support.v4.media.session.c */
public final class c {

    /** a(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Landroid/media/session/MediaSession; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.android.media.session.MediaSession.$allocate();
        ((api.android.media.session.MediaSession) o0).$init(arg1, arg2, arg3);
        return o0;
    }
}
