package lowered.android.support.v4.media.session;

/** IMediaControllerCallback.java (android.support.v4.media.session.a$a$a) */
public final class IMediaControllerCallback$a$a {
    /** Landroid/os/IBinder; */
    public Object c;

    /** <init>(Landroid/os/IBinder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.android.support.v4.media.session.IMediaControllerCallback$a$a) self).c = arg1;
        return;
    }

    /** asBinder()Landroid/os/IBinder; */
    public static Object asBinder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.session.IMediaControllerCallback$a$a) self).c;
        return o0;
    }
}
