package lowered.F3;

/** AndroidInternetChecker.kt (F3.b) */
public final class AndroidInternetChecker {
    /** LF3/b$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** Landroid/net/ConnectivityManager; */
    public Object connectivityManager;
    public long timeout;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.F3.AndroidInternetChecker$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.F3.AndroidInternetChecker$a) o0).$init(o1);
        api.F3.AndroidInternetChecker.c = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.F3.AndroidInternetChecker.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.F3.AndroidInternetChecker.d = o0;
        return;
    }

    /** <init>(Landroid/net/ConnectivityManager;J)V */
    public static void initialize(Object self, Object connectivityManager, long timeout) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.F3.AndroidInternetChecker) self).connectivityManager = connectivityManager;
        ((api.F3.AndroidInternetChecker) self).timeout = timeout;
        return;
    }

    /** <init>(Landroid/net/ConnectivityManager;JILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, long arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 4000L;
                case 2:
                    ((api.F3.AndroidInternetChecker) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** b(LF3/b;Landroid/net/Network;Ljava/util/concurrent/atomic/AtomicBoolean;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.F3.AndroidInternetChecker.c(arg1, arg2, arg3);
        return;
    }

    /** c(LF3/b;Landroid/net/Network;Ljava/util/concurrent/atomic/AtomicBoolean;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$androidNetwork";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$result";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                case 1:
                    try {
                        arg1 = ((api.F3.AndroidInternetChecker) arg1).connectivityManager;
                        i0 = 0;
                        o0 = null;
                        if (arg1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.android.net.ConnectivityManager) arg1).getNetworkCapabilities(arg2);
                        if (arg1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        iA0 = api.x3.NetworkCapabilitiesExtensions.a(arg1);
                        iA1 = 1;
                        if (iA0 != iA1) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i0 = iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.concurrent.atomic.AtomicBoolean) arg3).set(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    return;
            }
        }
    }

    /** a(Ljava/lang/Object;)Z */
    public static int a(Object self, Object network) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "network";
                    api.kotlin.jvm.internal.Intrinsics.g(network, o0);
                    network = bridge.Runtime.cast(network, api.android.net.Network.class);
                    o0 = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) o0).$init(i1);
                    o1 = api.java.lang.Thread.$allocate();
                    o2 = api.java.lang.Thread.currentThread();
                    o2 = ((api.java.lang.Thread) o2).getThreadGroup();
                    o3 = api.F3.a.$allocate();
                    ((api.F3.a) o3).$init(self, network, o0);
                    ((api.java.lang.Thread) o1).$init(o2, o3);
                    ((api.java.lang.Thread) o1).start();
                    l2 = ((api.F3.AndroidInternetChecker) self).timeout;
                    api.x3.ThreadExtensions.b(o1, l2);
                    api.x3.ThreadExtensions.a(o1);
                    iA1 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
                    o0 = api.F3.AndroidInternetChecker.d;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    o1 = "available";
                    block = 3; continue;
                case 2:
                    o1 = "not available";
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Internet is ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    return iA1;
            }
        }
    }
}
