package lowered.j6;

/** KeyTypeManager.java (j6.d) */
public abstract class KeyTypeManager {
    /** Ljava/lang/Class; */
    public Object a;
    /** Ljava/util/Map; */
    public Object b;
    /** Ljava/lang/Class; */
    public Object c;

    /** d()Ljava/lang/String; */
    public abstract String d();

    /** f()Lj6/d$a; */
    public abstract Object f();

    /** g()Lo6/E$c; */
    public abstract Object g();

    /** h(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S; */
    public abstract Object h(Object arg1);

    /** j(Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public abstract void j(Object arg1);

    /** <init>(Ljava/lang/Class;[Lj6/m;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.j6.KeyTypeManager) self).a = arg1;
                    arg1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) arg1).$init();
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg2)[i2];
                    o4 = ((api.j6.PrimitiveFactory) o3).b();
                    i4 = ((api.java.util.Map) arg1).containsKey(o4);
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    o4 = ((api.j6.PrimitiveFactory) o3).b();
                    ((api.java.util.Map) arg1).put(o4, o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "KeyTypeManager constructed with duplicate factories for primitive ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.j6.PrimitiveFactory) o3).b();
                    o0 = ((api.java.lang.Class) o0).getCanonicalName();
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    arg2 = ((Object[]) arg2)[i1];
                    arg2 = ((api.j6.PrimitiveFactory) arg2).b();
                    ((api.j6.KeyTypeManager) self).c = arg2;
                    block = 8; continue;
                case 7:
                    arg2 = api.java.lang.Void.class;
                    ((api.j6.KeyTypeManager) self).c = arg2;
                case 8:
                    arg1 = api.java.util.Collections.unmodifiableMap(arg1);
                    ((api.j6.KeyTypeManager) self).b = arg1;
                    return;
            }
        }
    }

    /** a()Lg6/b$b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g6.TinkFipsUtil$b.ALGORITHM_NOT_FIPS;
        return o0;
    }

    /** b()Ljava/lang/Class; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j6.KeyTypeManager) self).c;
        return o0;
    }

    /** c()Ljava/lang/Class; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j6.KeyTypeManager) self).a;
        return o0;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j6.KeyTypeManager) self).b;
                    o0 = ((api.java.util.Map) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.j6.PrimitiveFactory.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.j6.PrimitiveFactory) o0).a(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Requested primitive class ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.java.lang.Class) arg2).getCanonicalName();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = " not supported.";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i()Ljava/util/Set; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j6.KeyTypeManager) self).b;
        o0 = ((api.java.util.Map) o0).keySet();
        return o0;
    }
}
