package lowered.G5;

/** NetworkObserver.kt (G5.b$b) */
public final class NetworkObserver$b {
    /** Landroid/os/Handler; */
    public Object mainThreadHandler;
    /** LG5/b; */
    public Object b;

    /** <init>(LG5/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.G5.NetworkObserver$b) self).b = arg1;
        ((api.android.net.ConnectivityManager$NetworkCallback) self).$init();
        arg1 = api.android.os.Handler.$allocate();
        o0 = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) arg1).$init(o0);
        ((api.G5.NetworkObserver$b) self).mainThreadHandler = arg1;
        return;
    }

    /** a(LG5/b;)V */
    public static void a(Object arg1) throws Throwable {
        api.G5.NetworkObserver$b.d(arg1);
        return;
    }

    /** b(LG5/b;)V */
    public static void b(Object arg1) throws Throwable {
        api.G5.NetworkObserver$b.c(arg1);
        return;
    }

    /** c(LG5/b;)V */
    public static void c(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.G5.b) arg1).c();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.G5.NetworkObserver$a.class);
                    ((api.G5.NetworkObserver$a) o0).a();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** d(LG5/b;)V */
    public static void d(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.G5.b) arg1).c();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.G5.NetworkObserver$a.class);
                    ((api.G5.NetworkObserver$a) o0).b();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onAvailable(Landroid/net/Network;)V */
    public static void onAvailable(Object self, Object network) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "network";
        api.kotlin.jvm.internal.Intrinsics.f(network, o0);
        network = ((api.G5.NetworkObserver$b) self).mainThreadHandler;
        o0 = ((api.G5.NetworkObserver$b) self).b;
        o1 = api.G5.c.$allocate();
        ((api.G5.c) o1).$init(o0);
        ((api.android.os.Handler) network).post(o1);
        return;
    }

    /** onLost(Landroid/net/Network;)V */
    public static void onLost(Object self, Object network) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "network";
        api.kotlin.jvm.internal.Intrinsics.f(network, o0);
        network = ((api.G5.NetworkObserver$b) self).mainThreadHandler;
        o0 = ((api.G5.NetworkObserver$b) self).b;
        o1 = api.G5.d.$allocate();
        ((api.G5.d) o1).$init(o0);
        ((api.android.os.Handler) network).post(o1);
        return;
    }
}
