package lowered.android.support.v4.media;

/** MediaBrowserCompat.java (android.support.v4.media.MediaBrowserCompat$k) */
public final class MediaBrowserCompat$k {
    /** Landroid/os/Messenger; */
    public Object a;
    /** Landroid/os/Bundle; */
    public Object b;

    /** <init>(Landroid/os/IBinder;Landroid/os/Bundle;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.os.Messenger.$allocate();
        ((api.android.os.Messenger) o0).$init$2(arg1);
        ((api.android.support.v4.media.MediaBrowserCompat$k) self).a = o0;
        ((api.android.support.v4.media.MediaBrowserCompat$k) self).b = arg2;
        return;
    }

    /** a(Landroid/content/Context;Landroid/os/Messenger;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "data_package_name";
        arg1 = ((api.android.content.Context) arg1).getPackageName();
        ((api.android.os.BaseBundle) o0).putString(o1, arg1);
        arg1 = "data_calling_pid";
        i1 = api.android.os.Process.myPid();
        ((api.android.os.BaseBundle) o0).putInt(arg1, i1);
        arg1 = "data_root_hints";
        o1 = ((api.android.support.v4.media.MediaBrowserCompat$k) self).b;
        ((api.android.os.Bundle) o0).putBundle(arg1, o1);
        iA1 = 6;
        ((api.android.support.v4.media.MediaBrowserCompat$k) self).b(iA1, o0, arg2);
        return;
    }

    /** b(ILandroid/os/Bundle;Landroid/os/Messenger;)V */
    public static void b(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.android.os.Message.obtain();
        ((api.android.os.Message) o0).what = arg1;
        arg1 = 1;
        ((api.android.os.Message) o0).arg1 = arg1;
        ((api.android.os.Message) o0).setData(arg2);
        ((api.android.os.Message) o0).replyTo = arg3;
        oA1 = ((api.android.support.v4.media.MediaBrowserCompat$k) self).a;
        ((api.android.os.Messenger) oA1).send(o0);
        return;
    }

    /** c(Landroid/os/Messenger;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 7;
        i1 = 0;
        o1 = null;
        ((api.android.support.v4.media.MediaBrowserCompat$k) self).b(i0, o1, arg1);
        return;
    }
}
