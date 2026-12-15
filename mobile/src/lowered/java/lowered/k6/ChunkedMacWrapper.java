package lowered.k6;

/** ChunkedMacWrapper.java (k6.h) */
public final class ChunkedMacWrapper {
    /** Lk6/h; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.k6.ChunkedMacWrapper.$allocate();
        ((api.k6.ChunkedMacWrapper) o0).$init();
        api.k6.ChunkedMacWrapper.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** d()V */
    public static void d() throws Throwable {
        Object o0 = null;
        o0 = api.k6.ChunkedMacWrapper.a;
        api.b6.Registry.n(o0);
        return;
    }

    /** a()Ljava/lang/Class; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.k6.ChunkedMac.class;
        return o0;
    }

    /** b(Lb6/v;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = ((api.k6.ChunkedMacWrapper) self).e(arg1);
        return arg1;
    }

    /** c()Ljava/lang/Class; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.k6.ChunkedMac.class;
        return o0;
    }

    /** e(Lb6/v;)Lk6/g; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.b6.PrimitiveSet) arg1).e();
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    o0 = ((api.b6.PrimitiveSet) arg1).c();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    o1 = ((api.java.util.List) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.b6.PrimitiveSet$c.class);
                    o2 = ((api.b6.PrimitiveSet$c) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.k6.ChunkedMac.class);
                    block = 5; continue;
                case 7:
                    o0 = api.k6.ChunkedMacWrapper$b.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.k6.ChunkedMacWrapper$b) o0).$init(arg1, o1);
                    return o0;
                case 8:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "no primary in primitive set";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "primitive set must be non-null";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
