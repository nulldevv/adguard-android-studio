package lowered.f5;

/** PrimitiveRegistry.java (f5.n$b) */
public final class PrimitiveRegistry$b {
    /** Ljava/util/Map; */
    public Object a;
    /** Ljava/util/Map; */
    public Object b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.f5.PrimitiveRegistry$b) self).a = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.f5.PrimitiveRegistry$b) self).b = o0;
        return;
    }

    /** <init>(Lf5/n;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        o1 = api.f5.PrimitiveRegistry.a(arg1);
        ((api.java.util.HashMap) o0).$init(o1);
        ((api.f5.PrimitiveRegistry$b) self).a = o0;
        o0 = api.java.util.HashMap.$allocate();
        arg1 = api.f5.PrimitiveRegistry.b(arg1);
        ((api.java.util.HashMap) o0).$init(arg1);
        ((api.f5.PrimitiveRegistry$b) self).b = o0;
        return;
    }

    /** a(Lf5/n$b;)Ljava/util/Map; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.f5.PrimitiveRegistry$b) arg1).a;
        return arg1;
    }

    /** b(Lf5/n$b;)Ljava/util/Map; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.f5.PrimitiveRegistry$b) arg1).b;
        return arg1;
    }

    /** c()Lf5/n; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.f5.PrimitiveRegistry.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f5.PrimitiveRegistry) o0).$init(self, o1);
        return o0;
    }

    /** d(Lf5/l;)Lf5/n$b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    o0 = api.f5.PrimitiveRegistry$c.$allocate();
                    o1 = ((api.f5.PrimitiveConstructor) arg1).c();
                    o2 = ((api.f5.PrimitiveConstructor) arg1).d();
                    i3 = 0;
                    o3 = null;
                    ((api.f5.PrimitiveRegistry$c) o0).$init(o1, o2, o3);
                    o1 = ((api.f5.PrimitiveRegistry$b) self).a;
                    i1 = ((api.java.util.Map) o1).containsKey(o0);
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.f5.PrimitiveRegistry$b) self).a;
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.f5.PrimitiveConstructor.class);
                    i2 = ((api.java.lang.Object) o1).$equals(arg1);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.java.lang.Object) arg1).$equals(o1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    o1 = ((api.f5.PrimitiveRegistry$b) self).a;
                    ((api.java.util.Map) o1).put(o0, arg1);
                case 7:
                    return self;
                case 8:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "primitive constructor must be non-null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(LX4/w;)Lf5/n$b; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    o0 = ((api.X4.PrimitiveWrapper) arg1).c();
                    o1 = ((api.f5.PrimitiveRegistry$b) self).b;
                    i1 = ((api.java.util.Map) o1).containsKey(o0);
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.f5.PrimitiveRegistry$b) self).b;
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.X4.PrimitiveWrapper.class);
                    i2 = ((api.java.lang.Object) o1).$equals(arg1);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.java.lang.Object) arg1).$equals(o1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    o1 = ((api.f5.PrimitiveRegistry$b) self).b;
                    ((api.java.util.Map) o1).put(o0, arg1);
                case 7:
                    return self;
                case 8:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "wrapper must be non-null";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
