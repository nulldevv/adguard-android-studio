package lowered.android.support.v4.media;

/** MediaBrowserCompat.java (android.support.v4.media.MediaBrowserCompat$f) */
public final class MediaBrowserCompat$f {
    /** Landroid/content/Context; */
    public Object a;
    /** Landroid/media/browse/MediaBrowser; */
    public Object b;
    /** Landroid/os/Bundle; */
    public Object c;
    /** Landroid/support/v4/media/MediaBrowserCompat$a; */
    public Object d;
    /** Landroidx/collection/ArrayMap; */
    public Object e;
    public int f;
    /** Landroid/support/v4/media/MediaBrowserCompat$k; */
    public Object g;
    /** Landroid/os/Messenger; */
    public Object h;
    /** Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public Object i;
    /** Landroid/os/Bundle; */
    public Object j;

    /** <init>(Landroid/content/Context;Landroid/content/ComponentName;Landroid/support/v4/media/MediaBrowserCompat$b;Landroid/os/Bundle;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.android.support.v4.media.MediaBrowserCompat$a.$allocate();
                    ((api.android.support.v4.media.MediaBrowserCompat$a) o0).$init(self);
                    ((api.android.support.v4.media.MediaBrowserCompat$f) self).d = o0;
                    o0 = api.androidx.collection.ArrayMap.$allocate();
                    ((api.androidx.collection.ArrayMap) o0).$init();
                    ((api.android.support.v4.media.MediaBrowserCompat$f) self).e = o0;
                    ((api.android.support.v4.media.MediaBrowserCompat$f) self).a = arg1;
                    o0 = api.android.os.Bundle.$allocate();
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    ((api.android.os.Bundle) o0).$init(arg4);
                    block = 3; continue;
                case 2:
                    ((api.android.os.Bundle) o0).$init();
                case 3:
                    ((api.android.support.v4.media.MediaBrowserCompat$f) self).c = o0;
                    arg4 = "extra_client_version";
                    i1 = 1;
                    ((api.android.os.BaseBundle) o0).putInt(arg4, i1);
                    arg4 = "extra_calling_pid";
                    i1 = api.android.os.Process.myPid();
                    ((api.android.os.BaseBundle) o0).putInt(arg4, i1);
                    ((api.android.support.v4.media.MediaBrowserCompat$b) arg3).setInternalConnectionCallback(self);
                    arg4 = api.android.media.browse.MediaBrowser.$allocate();
                    arg3 = ((api.android.support.v4.media.MediaBrowserCompat$b) arg3).mConnectionCallbackFwk;
                    ((api.android.media.browse.MediaBrowser) arg4).$init(arg1, arg2, arg3, o0);
                    ((api.android.support.v4.media.MediaBrowserCompat$f) self).b = arg4;
                    return;
            }
        }
    }

    /** a()Landroid/support/v4/media/session/MediaSessionCompat$Token; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).b;
                    o0 = ((api.android.media.browse.MediaBrowser) o0).getSessionToken();
                    o0 = api.android.support.v4.media.session.MediaSessionCompat$Token.a(o0);
                    ((api.android.support.v4.media.MediaBrowserCompat$f) self).i = o0;
                case 2:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).i;
                    return o0;
            }
        }
    }

    /** b(Landroid/os/Messenger;Ljava/lang/String;Landroid/support/v4/media/session/MediaSessionCompat$Token;Landroid/os/Bundle;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        return;
    }

    /** c(Landroid/os/Messenger;Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;Landroid/os/Bundle;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).h;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).e;
                    arg1 = ((api.androidx.collection.SimpleArrayMap) arg1).get(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.support.v4.media.MediaBrowserCompat$l.class);
                    if (arg1 != null) { block = 6; continue; }
                case 3:
                    iA1 = api.android.support.v4.media.MediaBrowserCompat.b;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg3 = "onLoadChildren for id that isn\'t subscribed id=";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = "MediaBrowserCompat";
                    api.android.util.Log.d(arg2, arg1);
                case 5:
                    return;
                case 6:
                    arg1 = ((api.android.support.v4.media.MediaBrowserCompat$l) arg1).a(arg4);
                    if (arg1 == null) { block = 14; continue; }
                case 7:
                    i0 = 0;
                    o0 = null;
                    if (arg4 != null) { block = 11; continue; }
                case 8:
                    if (arg3 != null) { block = 10; continue; }
                case 9:
                    ((api.android.support.v4.media.MediaBrowserCompat$m) arg1).c(arg2);
                    block = 14; continue;
                case 10:
                    ((api.android.support.v4.media.MediaBrowserCompat$f) self).j = arg5;
                    ((api.android.support.v4.media.MediaBrowserCompat$m) arg1).a(arg2, arg3);
                    ((api.android.support.v4.media.MediaBrowserCompat$f) self).j = o0;
                    block = 14; continue;
                case 11:
                    if (arg3 != null) { block = 13; continue; }
                case 12:
                    ((api.android.support.v4.media.MediaBrowserCompat$m) arg1).d(arg2, arg4);
                    block = 14; continue;
                case 13:
                    ((api.android.support.v4.media.MediaBrowserCompat$f) self).j = arg5;
                    ((api.android.support.v4.media.MediaBrowserCompat$m) arg1).b(arg2, arg3, arg4);
                    ((api.android.support.v4.media.MediaBrowserCompat$f) self).j = o0;
                case 14:
                    return;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.support.v4.media.MediaBrowserCompat$f) self).g = o0;
        ((api.android.support.v4.media.MediaBrowserCompat$f) self).h = o0;
        ((api.android.support.v4.media.MediaBrowserCompat$f) self).i = o0;
        o1 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).d;
        ((api.android.support.v4.media.MediaBrowserCompat$a) o1).a(o0);
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).g;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).h;
                    if (o1 == null) { block = 5; continue; }
                case 2:
                    try {
                        ((api.android.support.v4.media.MediaBrowserCompat$k) o0).c(o1);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = "MediaBrowserCompat";
                    o1 = "Remote error unregistering client messenger.";
                    api.android.util.Log.i(o0, o1);
                case 5:
                    o0 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).b;
                    ((api.android.media.browse.MediaBrowser) o0).disconnect();
                    return;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).b;
        ((api.android.media.browse.MediaBrowser) o0).connect();
        return;
    }

    /** g(Landroid/os/Messenger;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        return;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "MediaBrowserCompat";
                case 1:
                    try {
                        o1 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).b;
                        o1 = ((api.android.media.browse.MediaBrowser) o1).getExtras();
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = "extra_service_version";
                    i3 = 0;
                    o3 = null;
                    i2 = ((api.android.os.BaseBundle) o1).getInt(o2, i3);
                    ((api.android.support.v4.media.MediaBrowserCompat$f) self).f = i2;
                    o2 = "extra_messenger";
                    o2 = api.androidx.core.app.BundleCompat.getBinder(o1, o2);
                    if (o2 == null) { block = 9; continue; }
                case 5:
                    o3 = api.android.support.v4.media.MediaBrowserCompat$k.$allocate();
                    o4 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).c;
                    ((api.android.support.v4.media.MediaBrowserCompat$k) o3).$init(o2, o4);
                    ((api.android.support.v4.media.MediaBrowserCompat$f) self).g = o3;
                    o2 = api.android.os.Messenger.$allocate();
                    o3 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).d;
                    ((api.android.os.Messenger) o2).$init(o3);
                    ((api.android.support.v4.media.MediaBrowserCompat$f) self).h = o2;
                    o3 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).d;
                    ((api.android.support.v4.media.MediaBrowserCompat$a) o3).a(o2);
                case 6:
                    try {
                        o2 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).g;
                        o3 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).a;
                        o4 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).h;
                        ((api.android.support.v4.media.MediaBrowserCompat$k) o2).a(o3, o4);
                    } catch (caught.api.android.os.RemoteException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = "Remote error registering client messenger.";
                    api.android.util.Log.i(o0, o2);
                case 9:
                    o0 = "extra_session_binder";
                    o0 = api.androidx.core.app.BundleCompat.getBinder(o1, o0);
                    o0 = api.android.support.v4.media.session.IMediaSession$a.n0(o0);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o1 = ((api.android.support.v4.media.MediaBrowserCompat$f) self).b;
                    o1 = ((api.android.media.browse.MediaBrowser) o1).getSessionToken();
                    o0 = api.android.support.v4.media.session.MediaSessionCompat$Token.b(o1, o0);
                    ((api.android.support.v4.media.MediaBrowserCompat$f) self).i = o0;
                case 11:
                    return;
                case 12:
                    o1 = caughtError;
                    o2 = "Unexpected IllegalStateException";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o0, o2, o1);
                    return;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        return;
    }
}
