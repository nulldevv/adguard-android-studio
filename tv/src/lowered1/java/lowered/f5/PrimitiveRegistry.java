package lowered.f5;

/** PrimitiveRegistry.java (f5.n) */
public final class PrimitiveRegistry {
    /** Ljava/util/Map; */
    public Object a;
    /** Ljava/util/Map; */
    public Object b;

    /** <init>(Lf5/n$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        o1 = api.f5.PrimitiveRegistry$b.a(arg1);
        ((api.java.util.HashMap) o0).$init(o1);
        ((api.f5.PrimitiveRegistry) self).a = o0;
        o0 = api.java.util.HashMap.$allocate();
        arg1 = api.f5.PrimitiveRegistry$b.b(arg1);
        ((api.java.util.HashMap) o0).$init(arg1);
        ((api.f5.PrimitiveRegistry) self).b = o0;
        return;
    }

    /** <init>(Lf5/n$b;Lf5/n$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.f5.PrimitiveRegistry) self).$init(arg1);
        return;
    }

    /** a(Lf5/n;)Ljava/util/Map; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.f5.PrimitiveRegistry) arg1).a;
        return arg1;
    }

    /** b(Lf5/n;)Ljava/util/Map; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.f5.PrimitiveRegistry) arg1).b;
        return arg1;
    }

    /** c(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f5.PrimitiveRegistry) self).b;
                    i0 = ((api.java.util.Map) o0).containsKey(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.f5.PrimitiveRegistry) self).b;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.X4.PrimitiveWrapper.class);
                    arg1 = ((api.X4.PrimitiveWrapper) arg1).a();
                    return arg1;
                case 2:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No input primitive class for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " available";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.GeneralSecurityException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** d(LX4/g;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f5.PrimitiveRegistry$c.$allocate();
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    i2 = 0;
                    o2 = null;
                    ((api.f5.PrimitiveRegistry$c) o0).$init(o1, arg2, o2);
                    arg2 = ((api.f5.PrimitiveRegistry) self).a;
                    iA2 = ((api.java.util.Map) arg2).containsKey(o0);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.f5.PrimitiveRegistry) self).a;
                    arg2 = ((api.java.util.Map) arg2).get(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.f5.PrimitiveConstructor.class);
                    arg1 = ((api.f5.PrimitiveConstructor) arg2).a(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "No PrimitiveConstructor for ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    o0 = " available";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(LX4/v;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f5.PrimitiveRegistry) self).b;
                    i0 = ((api.java.util.Map) o0).containsKey(arg2);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.f5.PrimitiveRegistry) self).b;
                    arg2 = ((api.java.util.Map) o0).get(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.X4.PrimitiveWrapper.class);
                    o0 = ((api.X4.PrimitiveSet) arg1).g();
                    o1 = ((api.X4.PrimitiveWrapper) arg2).a();
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.X4.PrimitiveWrapper) arg2).a();
                    o1 = ((api.X4.PrimitiveSet) arg1).g();
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.X4.PrimitiveWrapper) arg2).b(arg1);
                    return arg1;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "Input primitive type of the wrapper doesn\'t match the type of primitives in the provided PrimitiveSet";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No wrapper found for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
