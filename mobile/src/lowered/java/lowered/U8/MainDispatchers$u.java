package lowered.U8;

/** MainDispatchers.kt (U8.u) */
public final class MainDispatchers$u {
    /** LU8/u; */
    public static Object a;
    /** LP8/x0; */
    public static Object dispatcher;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.U8.MainDispatchers$u.$allocate();
        ((api.U8.MainDispatchers$u) o0).$init();
        api.U8.MainDispatchers$u.a = o0;
        o1 = "kotlinx.coroutines.fast.service.loader";
        i2 = 1;
        api.U8.G.f(o1, i2);
        o0 = ((api.U8.MainDispatchers$u) o0).a();
        api.U8.MainDispatchers$u.dispatcher = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()LP8/x0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.MainDispatcherFactory.class;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.java.lang.Class) o0).getClassLoader();
                        o0 = api.java.util.ServiceLoader.load(o0, o2);
                        o0 = ((api.java.util.ServiceLoader) o0).iterator();
                        o0 = api.M8.k.c(o0);
                        o0 = api.M8.k.F(o0);
                        o2 = ((api.java.lang.Iterable) o0).iterator();
                        i3 = ((api.java.util.Iterator) o2).hasNext();
                        if (i3 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    try {
                        o3 = o1;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.Iterator) o2).next();
                        i4 = ((api.java.util.Iterator) o2).hasNext();
                        if (i4 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 4:
                    try {
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 5:
                    try {
                        o4 = o3;
                        o4 = bridge.Runtime.cast(o4, api.U8.MainDispatcherFactory.class);
                        i4 = ((api.U8.MainDispatcherFactory) o4).c();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    try {
                        o5 = ((api.java.util.Iterator) o2).next();
                        o6 = o5;
                        o6 = bridge.Runtime.cast(o6, api.U8.MainDispatcherFactory.class);
                        i6 = ((api.U8.MainDispatcherFactory) o6).c();
                        if (i4 >= i6) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        o3 = o5;
                        i4 = i6;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        i5 = ((api.java.util.Iterator) o2).hasNext();
                        if (i5 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        o3 = bridge.Runtime.cast(o3, api.U8.MainDispatcherFactory.class);
                        if (o3 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        o0 = api.U8.MainDispatchers$v.e(o3, o0);
                        if (o0 != null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        i0 = 3;
                        o0 = api.U8.MainDispatchers$v.b(o1, o1, i0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    block = 16; continue;
                case 15:
                    i2 = 2;
                    o0 = api.U8.MainDispatchers$v.b(o0, o1, i2, o1);
                case 16:
                    return o0;
            }
        }
    }
}
