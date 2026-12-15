package lowered.X4;

/** PrimitiveSet.java (X4.v) */
public final class PrimitiveSet {
    /** Ljava/util/concurrent/ConcurrentMap; */
    public Object a;
    /** LX4/v$c; */
    public Object b;
    /** Ljava/lang/Class; */
    public Object c;
    /** Li5/a; */
    public Object d;
    public boolean e;

    /** <init>(Ljava/util/concurrent/ConcurrentMap;LX4/v$c;Li5/a;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.X4.PrimitiveSet) self).a = arg1;
        ((api.X4.PrimitiveSet) self).b = arg2;
        ((api.X4.PrimitiveSet) self).c = arg4;
        ((api.X4.PrimitiveSet) self).d = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.X4.PrimitiveSet) self).e = iA1;
        return;
    }

    /** <init>(Ljava/util/concurrent/ConcurrentMap;LX4/v$c;Li5/a;Ljava/lang/Class;LX4/v$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.X4.PrimitiveSet) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** a(Ljava/lang/Object;Ljava/lang/Object;Lk5/I$c;Ljava/util/concurrent/ConcurrentMap;)LX4/v$c; */
    public static Object a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.X4.PrimitiveSet.b(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** b(Ljava/lang/Object;Ljava/lang/Object;Lk5/I$c;Ljava/util/concurrent/ConcurrentMap;)LX4/v$c; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null;
        int i1 = 0, i4 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg4;
                    i1 = ((api.k5.Keyset$c) arg3).b0();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o2 = ((api.k5.Keyset$c) arg3).c0();
                    o3 = api.k5.OutputPrefixType.RAW;
                    i4 = 0;
                    o4 = null;
                    if (o2 != o3) { block = 2; continue; }
                case 1:
                    o1 = o4;
                case 2:
                    o2 = api.f5.MutableSerializationRegistry.a();
                    o3 = ((api.k5.Keyset$c) arg3).a0();
                    o3 = ((api.k5.KeyData) o3).b0();
                    o5 = ((api.k5.Keyset$c) arg3).a0();
                    o5 = ((api.k5.KeyData) o5).c0();
                    o6 = ((api.k5.Keyset$c) arg3).a0();
                    o6 = ((api.k5.KeyData) o6).a0();
                    o7 = ((api.k5.Keyset$c) arg3).c0();
                    o1 = api.f5.ProtoKeySerialization.b(o3, o5, o6, o7, o1);
                    o3 = api.X4.InsecureSecretKeyAccess.a();
                    o13 = ((api.f5.MutableSerializationRegistry) o2).d(o1, o3);
                    o1 = api.X4.PrimitiveSet$c.$allocate();
                    o8 = api.X4.CryptoFormat.a(arg3);
                    o9 = ((api.k5.Keyset$c) arg3).d0();
                    o10 = ((api.k5.Keyset$c) arg3).c0();
                    i11 = ((api.k5.Keyset$c) arg3).b0();
                    o2 = ((api.k5.Keyset$c) arg3).a0();
                    o12 = ((api.k5.KeyData) o2).b0();
                    o5 = o1;
                    o6 = arg1;
                    o7 = arg2;
                    ((api.X4.PrimitiveSet$c) o5).$init(o6, o7, o8, o9, o10, i11, o12, o13);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    ((api.java.util.List) o2).add(o1);
                    o3 = api.X4.PrimitiveSet$d.$allocate();
                    o5 = ((api.X4.PrimitiveSet$c) o1).b();
                    ((api.X4.PrimitiveSet$d) o3).$init(o5, o4);
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    o2 = ((api.java.util.Map) o0).put(o3, o2);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    ((api.java.util.List) o4).addAll(o2);
                    ((api.java.util.List) o4).add(o1);
                    o2 = api.java.util.Collections.unmodifiableList(o4);
                    ((api.java.util.Map) o0).put(o3, o2);
                case 4:
                    return o1;
            }
        }
    }

    /** j(Ljava/lang/Class;)LX4/v$b; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.X4.PrimitiveSet$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.X4.PrimitiveSet$b) o0).$init(arg1, o1);
        return o0;
    }

    /** c()Ljava/util/Collection; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X4.PrimitiveSet) self).a;
        o0 = ((api.java.util.Map) o0).values();
        return o0;
    }

    /** d()Li5/a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X4.PrimitiveSet) self).d;
        return o0;
    }

    /** e()LX4/v$c; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X4.PrimitiveSet) self).b;
        return o0;
    }

    /** f([B)Ljava/util/List; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X4.PrimitiveSet) self).a;
                    o1 = api.X4.PrimitiveSet$d.$allocate();
                    i2 = 0;
                    o2 = null;
                    ((api.X4.PrimitiveSet$d) o1).$init(arg1, o2);
                    arg1 = ((api.java.util.Map) o0).get(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = api.java.util.Collections.emptyList();
                case 3:
                    return arg1;
            }
        }
    }

    /** g()Ljava/lang/Class; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X4.PrimitiveSet) self).c;
        return o0;
    }

    /** h()Ljava/util/List; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.X4.CryptoFormat.a;
        o0 = ((api.X4.PrimitiveSet) self).f(o0);
        return o0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.X4.PrimitiveSet) self).d;
        o0 = ((api.i5.MonitoringAnnotations) o0).b();
        i0 = ((api.java.util.Map) o0).isEmpty();
        i0 = i0 ^ 1;
        return i0;
    }
}
