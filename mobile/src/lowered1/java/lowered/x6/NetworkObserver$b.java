package lowered.x6;

/** NetworkObserver.kt (x6.b$b) */
public final class NetworkObserver$b {
    /** Landroid/os/Handler; */
    public Object mainThreadHandler;
    /** Lx6/b; */
    public Object b;

    /** <init>(Lx6/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.x6.NetworkObserver$b) self).b = arg1;
        ((api.android.net.ConnectivityManager$NetworkCallback) self).$init();
        arg1 = api.android.os.Handler.$allocate();
        o0 = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) arg1).$init(o0);
        ((api.x6.NetworkObserver$b) self).mainThreadHandler = arg1;
        return;
    }

    /** a(Lx6/b;)V */
    public static void a(Object arg1) throws Throwable {
        api.x6.NetworkObserver$b.d(arg1);
        return;
    }

    /** b(Lx6/b;)V */
    public static void b(Object arg1) throws Throwable {
        api.x6.NetworkObserver$b.c(arg1);
        return;
    }

    /** c(Lx6/b;)V */
    public static void c(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.x6.b) arg1).c();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.x6.NetworkObserver$a.class);
                    ((api.x6.NetworkObserver$a) o0).a();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** d(Lx6/b;)V */
    public static void d(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.x6.b) arg1).c();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.x6.NetworkObserver$a.class);
                    ((api.x6.NetworkObserver$a) o0).b();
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
        api.kotlin.jvm.internal.Intrinsics.g(network, o0);
        network = ((api.x6.NetworkObserver$b) self).mainThreadHandler;
        o0 = ((api.x6.NetworkObserver$b) self).b;
        o1 = api.x6.c.$allocate();
        ((api.x6.c) o1).$init(o0);
        ((api.android.os.Handler) network).post(o1);
        return;
    }

    /** onLost(Landroid/net/Network;)V */
    public static void onLost(Object self, Object network) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "network";
        api.kotlin.jvm.internal.Intrinsics.g(network, o0);
        network = ((api.x6.NetworkObserver$b) self).mainThreadHandler;
        o0 = ((api.x6.NetworkObserver$b) self).b;
        o1 = api.x6.d.$allocate();
        ((api.x6.d) o1).$init(o0);
        ((api.android.os.Handler) network).post(o1);
        return;
    }
}
