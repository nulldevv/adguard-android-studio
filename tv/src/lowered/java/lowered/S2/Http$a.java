package lowered.S2;

/** Http.kt (S2.l$a) */
public final class Http$a {
    /** LS2/l$a; */
    public static Object a;
    /** LF2/n; */
    public static Object LOG;
    /** Ljava/util/ArrayList; */
    public static Object dataUsageListeners;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.S2.Http$a.$allocate();
        ((api.S2.Http$a) o0).$init();
        api.S2.Http$a.a = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.S2.Http$l.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.S2.Http$a.LOG = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        api.S2.Http$a.dataUsageListeners = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LS2/l$b;)V */
    public static void a(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
        o0 = api.S2.Http$a.dataUsageListeners;
        ((api.java.util.ArrayList) o0).add(listener);
        return;
    }

    /** b()LF2/n; */
    public static Object getLOG(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.S2.Http$a.LOG;
        return o0;
    }

    /** c(Ljava/net/URL;LC2/a;J)V */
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
                    api.kotlin.jvm.internal.Intrinsics.f(url, o0);
                    o0 = "inputStream";
                    api.kotlin.jvm.internal.Intrinsics.f(inputStream, o0);
                case 1:
                    try {
                        o0 = api.S2.Http$a.dataUsageListeners;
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
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                        o2 = "https";
                        i3 = 2;
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        i1 = api.V7.o.K(o1, o2, i5, i3, o4);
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
                        l1 = ((api.C2.CountingInputStream) inputStream).getCount();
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
                        o0 = bridge.Runtime.cast(o0, api.S2.Http$b.class);
                        ((api.S2.Http$b) o0).a(url, postDataLength);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 6; continue;
                case 9:
                    url = caughtError;
                    inputStream = api.S2.Http$a.LOG;
                    oA3 = "Cannot report data usage\n";
                    ((api.F2.Logger) inputStream).warn(oA3, url);
                case 10:
                    return;
            }
        }
    }
}
