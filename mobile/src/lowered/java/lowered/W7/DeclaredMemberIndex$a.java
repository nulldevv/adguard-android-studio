package lowered.W7;

/** DeclaredMemberIndex.kt (W7.a) */
public final class DeclaredMemberIndex$a {
    /** LZ7/g; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;
    /** Lkotlin/jvm/functions/Function1; */
    public Object c;
    /** Ljava/util/Map; */
    public Object d;
    /** Ljava/util/Map; */
    public Object e;
    /** Ljava/util/Map; */
    public Object f;

    /** <init>(LZ7/g;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "jClass";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "memberFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.W7.DeclaredMemberIndex$a) self).a = arg1;
                    ((api.W7.DeclaredMemberIndex$a) self).b = arg2;
                    arg2 = api.W7.DeclaredMemberIndex$a$a$a.$allocate();
                    ((api.W7.DeclaredMemberIndex$a$a$a) arg2).$init(self);
                    ((api.W7.DeclaredMemberIndex$a) self).c = arg2;
                    arg1 = ((api.Z7.g) arg1).M();
                    arg1 = api.f7.q.Z(arg1);
                    arg1 = api.M8.k.o(arg1, arg2);
                    arg2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg2).$init();
                    arg1 = ((api.M8.Sequence) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.Z7.r.class);
                    o1 = ((api.Z7.t) o1).getName();
                    o2 = ((api.java.util.Map) arg2).get(o1);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    ((api.java.util.Map) arg2).put(o1, o2);
                case 4:
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    ((api.java.util.List) o2).add(o0);
                    block = 1; continue;
                case 5:
                    ((api.W7.DeclaredMemberIndex$a) self).d = arg2;
                    arg1 = ((api.W7.DeclaredMemberIndex$a) self).a;
                    arg1 = ((api.Z7.g) arg1).b();
                    arg1 = api.f7.q.Z(arg1);
                    arg2 = ((api.W7.DeclaredMemberIndex$a) self).b;
                    arg1 = api.M8.k.o(arg1, arg2);
                    arg2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg2).$init();
                    arg1 = ((api.M8.Sequence) arg1).iterator();
                case 6:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.Z7.n.class);
                    o1 = ((api.Z7.t) o1).getName();
                    ((api.java.util.Map) arg2).put(o1, o0);
                    block = 6; continue;
                case 8:
                    ((api.W7.DeclaredMemberIndex$a) self).e = arg2;
                    arg1 = ((api.W7.DeclaredMemberIndex$a) self).a;
                    arg1 = ((api.Z7.g) arg1).n();
                    arg2 = ((api.W7.DeclaredMemberIndex$a) self).b;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 == 0) { block = 9; continue; }
                case 11:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 9; continue;
                case 12:
                    iA1 = 10;
                    iA1 = api.f7.q.x(o0, iA1);
                    iA1 = api.f7.L.d(iA1);
                    iA2 = 16;
                    iA1 = api.z7.l.c(iA1, iA2);
                    arg2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg2).$init(iA1);
                    arg1 = ((api.java.lang.Iterable) o0).iterator();
                case 13:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.Z7.w.class);
                    o1 = ((api.Z7.t) o1).getName();
                    ((api.java.util.Map) arg2).put(o1, o0);
                    block = 13; continue;
                case 15:
                    ((api.W7.DeclaredMemberIndex$a) self).f = arg2;
                    return;
            }
        }
    }

    /** g(LW7/a;)Lkotlin/jvm/functions/Function1; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.W7.DeclaredMemberIndex$a) arg1).b;
        return arg1;
    }

    /** a()Ljava/util/Set; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W7.DeclaredMemberIndex$a) self).a;
                    o0 = ((api.Z7.g) o0).M();
                    o0 = api.f7.q.Z(o0);
                    o1 = ((api.W7.DeclaredMemberIndex$a) self).c;
                    o0 = api.M8.k.o(o0, o1);
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.M8.Sequence) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.Z7.r.class);
                    o2 = ((api.Z7.t) o2).getName();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** b(Li8/f;)LZ7/n; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.W7.DeclaredMemberIndex$a) self).e;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.Z7.n.class);
        return arg1;
    }

    /** c(Li8/f;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.W7.DeclaredMemberIndex$a) self).d;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = api.f7.q.m();
                case 3:
                    return arg1;
            }
        }
    }

    /** d(Li8/f;)LZ7/w; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.W7.DeclaredMemberIndex$a) self).f;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.Z7.w.class);
        return arg1;
    }

    /** e()Ljava/util/Set; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.DeclaredMemberIndex$a) self).f;
        o0 = ((api.java.util.Map) o0).keySet();
        return o0;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W7.DeclaredMemberIndex$a) self).a;
                    o0 = ((api.Z7.g) o0).b();
                    o0 = api.f7.q.Z(o0);
                    o1 = ((api.W7.DeclaredMemberIndex$a) self).b;
                    o0 = api.M8.k.o(o0, o1);
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.M8.Sequence) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.Z7.n.class);
                    o2 = ((api.Z7.t) o2).getName();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }
}
