package lowered.P3;

/** Http.kt (P3.l$a) */
public final class Http$a {
    /** LP3/l$a; */
    public static Object a;
    /** LC3/n; */
    public static Object LOG;
    /** Ljava/util/ArrayList; */
    public static Object dataUsageListeners;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.P3.Http$a.$allocate();
        ((api.P3.Http$a) o0).$init();
        api.P3.Http$a.a = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.P3.Http$l.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.P3.Http$a.LOG = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        api.P3.Http$a.dataUsageListeners = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LP3/l$b;)V */
    public static void a(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        o0 = api.P3.Http$a.dataUsageListeners;
        ((api.java.util.ArrayList) o0).add(listener);
        return;
    }

    /** b()LC3/n; */
    public static Object getLOG(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.P3.Http$a.LOG;
        return o0;
    }

    /** c(Ljava/net/URL;Lz3/a;J)V */
    public static void c(Object self, Object url, Object inputStream, long postDataLength) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    o0 = "inputStream";
                    api.kotlin.jvm.internal.Intrinsics.g(inputStream, o0);
                case 1:
                    try {
                        o0 = api.P3.Http$a.dataUsageListeners;
                        i1 = ((api.java.util.ArrayList) o0).isEmpty();
                        if (i1 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        return;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        i1 = 400;
                        l1 = (long) i1;
                        postDataLength = postDataLength + l1;
                        o1 = ((api.java.net.URL) url).getProtocol();
                        o2 = "getProtocol(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                        o2 = "https";
                        i3 = 2;
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        i1 = api.N8.o.K(o1, o2, i5, i3, o4);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        l1 = 4000L;
                        postDataLength = postDataLength + l1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        l1 = ((api.z3.CountingInputStream) inputStream).getCount();
                        postDataLength = postDataLength + l1;
                        inputStream = ((api.java.util.ArrayList) o0).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        i0 = ((api.java.util.Iterator) inputStream).hasNext();
                        if (i0 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.java.util.Iterator) inputStream).next();
                        o0 = bridge.Runtime.cast(o0, api.P3.Http$b.class);
                        ((api.P3.Http$b) o0).a(url, postDataLength);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 6; continue;
                case 9:
                    url = caughtError;
                    inputStream = api.P3.Http$a.LOG;
                    oA3 = "Cannot report data usage\n";
                    ((api.C3.Logger) inputStream).warn(oA3, url);
                case 10:
                    return;
            }
        }
    }
}
