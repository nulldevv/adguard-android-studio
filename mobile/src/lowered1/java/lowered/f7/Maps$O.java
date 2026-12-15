package lowered.f7;

/** Maps.kt (f7.O) */
public final class Maps$O {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.f7.MapsJVM) self).$init();
        return;
    }

    /** h()Ljava/util/Map; */
    public static Object h() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.f7.Maps$D.e;
        o1 = "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** i(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = api.f7.MapWithDefault$M.a(arg1, arg2);
        return arg1;
    }

    /** j([Le7/n;)Ljava/util/HashMap; */
    public static Object j(Object pairs) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "pairs";
        api.kotlin.jvm.internal.Intrinsics.g(pairs, o0);
        o0 = api.java.util.HashMap.$allocate();
        i1 = java.lang.reflect.Array.getLength(pairs);
        i1 = api.f7.L.d(i1);
        ((api.java.util.HashMap) o0).$init(i1);
        api.f7.Maps$O.r(o0, pairs);
        return o0;
    }

    /** k([Le7/n;)Ljava/util/Map; */
    public static Object k(Object pairs) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "pairs";
                    api.kotlin.jvm.internal.Intrinsics.g(pairs, o0);
                    i0 = java.lang.reflect.Array.getLength(pairs);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    i1 = java.lang.reflect.Array.getLength(pairs);
                    i1 = api.f7.L.d(i1);
                    ((api.java.util.LinkedHashMap) o0).$init(i1);
                    pairs = api.f7.Maps$O.v(pairs, o0);
                    block = 3; continue;
                case 2:
                    pairs = api.f7.L.h();
                case 3:
                    return pairs;
            }
        }
    }

    /** l([Le7/n;)Ljava/util/Map; */
    public static Object l(Object pairs) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "pairs";
        api.kotlin.jvm.internal.Intrinsics.g(pairs, o0);
        o0 = api.java.util.LinkedHashMap.$allocate();
        i1 = java.lang.reflect.Array.getLength(pairs);
        i1 = api.f7.L.d(i1);
        ((api.java.util.LinkedHashMap) o0).$init(i1);
        api.f7.Maps$O.r(o0, pairs);
        return o0;
    }

    /** m(Ljava/util/Map;)Ljava/util/Map; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.java.util.Map) arg1).size();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = api.f7.MapsJVM.f(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.L.h();
                case 5:
                    return arg1;
            }
        }
    }

    /** n(Ljava/util/Map;Le7/n;)Ljava/util/Map; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "pair";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.java.util.Map) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.L.e(arg2);
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init(arg1);
                    arg1 = ((api.e7.Tuples$n) arg2).c();
                    arg2 = ((api.e7.Tuples$n) arg2).d();
                    ((api.java.util.AbstractMap) o0).put(arg1, arg2);
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** o(Ljava/util/Map;Ljava/lang/Iterable;)Ljava/util/Map; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "pairs";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.java.util.Map) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.L.s(arg2);
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init(arg1);
                    api.f7.Maps$O.q(o0, arg2);
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** p(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map; */
    public static Object p(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "map";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init(arg1);
        ((api.java.util.AbstractMap) o0).putAll(arg2);
        return o0;
    }

    /** q(Ljava/util/Map;Ljava/lang/Iterable;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "pairs";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.e7.Tuples$n.class);
                    o1 = ((api.e7.Tuples$n) o0).a();
                    o0 = ((api.e7.Tuples$n) o0).b();
                    ((api.java.util.Map) arg1).put(o1, o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** r(Ljava/util/Map;[Le7/n;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "pairs";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                    o3 = ((api.e7.Tuples$n) o2).a();
                    o2 = ((api.e7.Tuples$n) o2).b();
                    ((api.java.util.Map) arg1).put(o3, o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** s(Ljava/lang/Iterable;)Ljava/util/Map; */
    public static Object s(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o0).size();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    i2 = 1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i0 = ((api.java.util.Collection) o0).size();
                    i0 = api.f7.L.d(i0);
                    ((api.java.util.LinkedHashMap) o1).$init(i0);
                    arg1 = api.f7.Maps$O.t(arg1, o1);
                    block = 10; continue;
                case 4:
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.e7.Tuples$n.class);
                    block = 8; continue;
                case 7:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    arg1 = ((api.java.util.Iterator) arg1).next();
                    block = 6; continue;
                case 8:
                    arg1 = api.f7.L.e(arg1);
                    block = 10; continue;
                case 9:
                    arg1 = api.f7.L.h();
                case 10:
                    return arg1;
                case 11:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    arg1 = api.f7.Maps$O.t(arg1, o0);
                    arg1 = api.f7.Maps$O.m(arg1);
                    return arg1;
            }
        }
    }

    /** t(Ljava/lang/Iterable;Ljava/util/Map;)Ljava/util/Map; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "destination";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        api.f7.Maps$O.q(arg2, arg1);
        return arg2;
    }

    /** u(Ljava/util/Map;)Ljava/util/Map; */
    public static Object u(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.java.util.Map) arg1).size();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg1 = api.f7.L.w(arg1);
                    block = 5; continue;
                case 3:
                    arg1 = api.f7.MapsJVM.f(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.f7.L.h();
                case 5:
                    return arg1;
            }
        }
    }

    /** v([Le7/n;Ljava/util/Map;)Ljava/util/Map; */
    public static Object v(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "destination";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        api.f7.Maps$O.r(arg2, arg1);
        return arg2;
    }

    /** w(Ljava/util/Map;)Ljava/util/Map; */
    public static Object w(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init(arg1);
        return o0;
    }
}
