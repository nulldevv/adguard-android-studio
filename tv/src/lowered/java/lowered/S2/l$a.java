package lowered.S2;

/** S2.l$a */
public final class l$a {
    /** LS2/l$a; */
    public static Object a;
    /** LF2/n; */
    public static Object b;
    /** Ljava/util/ArrayList; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.S2.l$a.$allocate();
        ((api.S2.l$a) o0).$init();
        api.S2.l$a.a = o0;
        o0 = api.F2.q.a;
        o1 = api.S2.l.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.S2.l$a.b = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        api.S2.l$a.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LS2/l$b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.S2.l$a.c;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** b()LF2/n; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.S2.l$a.b;
        return o0;
    }

    /** c(Ljava/net/URL;LC2/a;J)V */
    public static void c(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "inputStream";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                case 1:
                    try {
                        o0 = api.S2.l$a.c;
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
                        arg3 = arg3 + l1;
                        o1 = ((api.java.net.URL) arg1).getProtocol();
                        o2 = "getProtocol(...)";
                        api.kotlin.jvm.internal.p.e(o1, o2);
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
                        arg3 = arg3 + l1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        l1 = ((api.C2.a) arg2).o();
                        arg3 = arg3 + l1;
                        arg2 = ((api.java.util.ArrayList) o0).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        i0 = ((api.java.util.Iterator) arg2).hasNext();
                        if (i0 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.java.util.Iterator) arg2).next();
                        o0 = bridge.Runtime.cast(o0, api.S2.l$b.class);
                        ((api.S2.l$b) o0).a(arg1, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 6; continue;
                case 9:
                    arg1 = caughtError;
                    arg2 = api.S2.l$a.b;
                    oA3 = "Cannot report data usage\n";
                    ((api.F2.n) arg2).warn(oA3, arg1);
                case 10:
                    return;
            }
        }
    }
}
