package lowered.B7;

/** MemberScopeImpl.kt (B7.i) */
public final class MemberScopeImpl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = api.n6.q.m();
        return arg1;
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.B7.MemberScope$d.v;
                    o1 = api.S7.e.a();
                    o0 = ((api.B7.MemberScopeImpl) self).g(o0, o1);
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    i3 = (o2 instanceof api.R6.SimpleFunctionDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.R6.SimpleFunctionDescriptor.class);
                    o2 = ((api.R6.Named) o2).getName();
                    o3 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }

    /** c(Lq7/f;LZ6/b;)Ljava/util/Collection; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = api.n6.q.m();
        return arg1;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.B7.MemberScope$d.w;
                    o1 = api.S7.e.a();
                    o0 = ((api.B7.MemberScopeImpl) self).g(o0, o1);
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    i3 = (o2 instanceof api.R6.SimpleFunctionDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.R6.SimpleFunctionDescriptor.class);
                    o2 = ((api.R6.Named) o2).getName();
                    o3 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }

    /** e(Lq7/f;LZ6/b;)LR6/h; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "location";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** f()Ljava/util/Set; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** g(LB7/d;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "kindFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "nameFilter";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = api.n6.q.m();
        return arg1;
    }
}
