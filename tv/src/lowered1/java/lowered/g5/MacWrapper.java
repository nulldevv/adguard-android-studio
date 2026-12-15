package lowered.g5;

/** MacWrapper.java (g5.r) */
public final class MacWrapper {
    /** Ljava/util/logging/Logger; */
    public static Object a;
    /** [B */
    public static byte[] b;
    /** Lg5/r; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.g5.MacWrapper.class;
        o0 = ((api.java.lang.Class) o0).getName();
        o0 = api.java.util.logging.Logger.getLogger(o0);
        api.g5.MacWrapper.a = o0;
        i0 = 1;
        o0 = new byte[i0];
        i1 = 0;
        o1 = null;
        ((byte[]) o0)[i1] = (byte) i1;
        api.g5.MacWrapper.b = o0;
        o0 = api.g5.MacWrapper.$allocate();
        ((api.g5.MacWrapper) o0).$init();
        api.g5.MacWrapper.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** d()[B */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.g5.MacWrapper.b;
        return o0;
    }

    /** e()Ljava/util/logging/Logger; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.g5.MacWrapper.a;
        return o0;
    }

    /** f()V */
    public static void f() throws Throwable {
        Object o0 = null;
        o0 = api.g5.MacWrapper.c;
        api.X4.Registry.n(o0);
        return;
    }

    /** a()Ljava/lang/Class; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.X4.Mac.class;
        return o0;
    }

    /** b(LX4/v;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = ((api.g5.MacWrapper) self).h(arg1);
        return arg1;
    }

    /** c()Ljava/lang/Class; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.X4.Mac.class;
        return o0;
    }

    /** g(LX4/v;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.X4.PrimitiveSet) arg1).c();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 1; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.X4.PrimitiveSet$c.class);
                    o2 = ((api.X4.PrimitiveSet$c) o1).c();
                    i2 = (o2 instanceof api.g5.MacKey ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    o2 = ((api.X4.PrimitiveSet$c) o1).c();
                    o2 = bridge.Runtime.cast(o2, api.g5.MacKey.class);
                    o1 = ((api.X4.PrimitiveSet$c) o1).b();
                    o1 = api.n5.Bytes.a(o1);
                    o3 = ((api.g5.MacKey) o2).a();
                    i3 = ((api.n5.Bytes) o1).$equals(o3);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    block = 3; continue;
                case 7:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = "Mac Key with parameters ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o3 = ((api.g5.MacKey) o2).b();
                    ((api.java.lang.StringBuilder) o0).append$2(o3);
                    o3 = " has wrong output prefix (";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o2 = ((api.g5.MacKey) o2).a();
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    o2 = ") instead of (";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 8:
                    return;
            }
        }
    }

    /** h(LX4/v;)LX4/t; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.g5.MacWrapper) self).g(arg1);
        o0 = api.g5.MacWrapper$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g5.MacWrapper$b) o0).$init(arg1, o1);
        return o0;
    }
}
