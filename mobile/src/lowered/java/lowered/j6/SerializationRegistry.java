package lowered.j6;

/** SerializationRegistry.java (j6.r) */
public final class SerializationRegistry {
    /** Ljava/util/Map; */
    public Object a;
    /** Ljava/util/Map; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;
    /** Ljava/util/Map; */
    public Object d;

    /** <init>(Lj6/r$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        o1 = api.j6.SerializationRegistry$b.b(arg1);
        ((api.java.util.HashMap) o0).$init(o1);
        ((api.j6.SerializationRegistry) self).a = o0;
        o0 = api.java.util.HashMap.$allocate();
        o1 = api.j6.SerializationRegistry$b.c(arg1);
        ((api.java.util.HashMap) o0).$init(o1);
        ((api.j6.SerializationRegistry) self).b = o0;
        o0 = api.java.util.HashMap.$allocate();
        o1 = api.j6.SerializationRegistry$b.d(arg1);
        ((api.java.util.HashMap) o0).$init(o1);
        ((api.j6.SerializationRegistry) self).c = o0;
        o0 = api.java.util.HashMap.$allocate();
        arg1 = api.j6.SerializationRegistry$b.a(arg1);
        ((api.java.util.HashMap) o0).$init(arg1);
        ((api.j6.SerializationRegistry) self).d = o0;
        return;
    }

    /** <init>(Lj6/r$b;Lj6/r$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.j6.SerializationRegistry) self).$init(arg1);
        return;
    }

    /** a(Lj6/r;)Ljava/util/Map; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.j6.SerializationRegistry) arg1).a;
        return arg1;
    }

    /** b(Lj6/r;)Ljava/util/Map; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.j6.SerializationRegistry) arg1).b;
        return arg1;
    }

    /** c(Lj6/r;)Ljava/util/Map; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.j6.SerializationRegistry) arg1).c;
        return arg1;
    }

    /** d(Lj6/r;)Ljava/util/Map; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.j6.SerializationRegistry) arg1).d;
        return arg1;
    }

    /** e(Lj6/q;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        o0 = api.j6.SerializationRegistry$c.$allocate();
        o1 = ((api.java.lang.Object) arg1).$getClass();
        arg1 = ((api.j6.Serialization) arg1).a();
        i2 = 0;
        o2 = null;
        ((api.j6.SerializationRegistry$c) o0).$init(o1, arg1, o2);
        arg1 = ((api.j6.SerializationRegistry) self).b;
        iA1 = ((api.java.util.Map) arg1).containsKey(o0);
        return iA1;
    }

    /** f(Lj6/q;Lb6/y;)Lb6/g; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j6.SerializationRegistry$c.$allocate();
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    o2 = ((api.j6.Serialization) arg1).a();
                    i3 = 0;
                    o3 = null;
                    ((api.j6.SerializationRegistry$c) o0).$init(o1, o2, o3);
                    o1 = ((api.j6.SerializationRegistry) self).b;
                    i1 = ((api.java.util.Map) o1).containsKey(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.j6.SerializationRegistry) self).b;
                    o0 = ((api.java.util.Map) o1).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.j6.KeyParser.class);
                    arg1 = ((api.j6.KeyParser) o0).d(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "No Key Parser for requested key type ";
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
}
