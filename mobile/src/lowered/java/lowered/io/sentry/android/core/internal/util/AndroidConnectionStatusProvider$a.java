package lowered.io.sentry.android.core.internal.util;

/** AndroidConnectionStatusProvider.java (io.sentry.android.core.internal.util.a$a) */
public final class AndroidConnectionStatusProvider$a {
    /** Lio/sentry/L$b; */
    public Object a;
    /** Lio/sentry/android/core/internal/util/a; */
    public Object b;

    /** <init>(Lio/sentry/android/core/internal/util/a;Lio/sentry/L$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider$a) self).b = arg1;
        ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider$a) self).a = arg2;
        ((api.android.net.ConnectivityManager$NetworkCallback) self).$init();
        return;
    }

    /** onAvailable(Landroid/net/Network;)V */
    public static void onAvailable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider$a) self).a;
        o0 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider$a) self).b;
        o0 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) o0).b();
        ((api.io.sentry.IConnectionStatusProvider$b) arg1).n(o0);
        return;
    }

    /** onLosing(Landroid/net/Network;I)V */
    public static void onLosing(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        arg1 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider$a) self).a;
        oA2 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider$a) self).b;
        oA2 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) oA2).b();
        ((api.io.sentry.IConnectionStatusProvider$b) arg1).n(oA2);
        return;
    }

    /** onLost(Landroid/net/Network;)V */
    public static void onLost(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider$a) self).a;
        o0 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider$a) self).b;
        o0 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) o0).b();
        ((api.io.sentry.IConnectionStatusProvider$b) arg1).n(o0);
        return;
    }

    /** onUnavailable()V */
    public static void onUnavailable(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider$a) self).a;
        o1 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider$a) self).b;
        o1 = ((api.io.sentry.android.core.internal.util.AndroidConnectionStatusProvider) o1).b();
        ((api.io.sentry.IConnectionStatusProvider$b) o0).n(o1);
        return;
    }
}
