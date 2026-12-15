package lowered.z7;

/** SyntheticJavaPartsProvider.kt (z7.a) */
public final class a {
    /** Ljava/util/List; */
    public Object b;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "inner";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z7.a) self).b = arg1;
        return;
    }

    /** a(Ld7/g;LR6/e;LU6/C;)LU6/C; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "propertyDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = ((api.z7.a) self).b;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.z7.SyntheticJavaPartsProvider$f.class);
                    arg3 = ((api.z7.SyntheticJavaPartsProvider$f) o1).a(arg1, arg2, arg3);
                    block = 1; continue;
                case 3:
                    return arg3;
            }
        }
    }

    /** b(Ld7/g;LR6/e;)Ljava/util/List; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.z7.a) self).b;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.z7.SyntheticJavaPartsProvider$f.class);
                    o2 = ((api.z7.SyntheticJavaPartsProvider$f) o2).b(arg1, arg2);
                    api.n6.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** c(Ld7/g;LR6/e;Lq7/f;Ljava/util/Collection;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    o0 = ((api.z7.a) self).b;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.z7.SyntheticJavaPartsProvider$f.class);
                    ((api.z7.SyntheticJavaPartsProvider$f) o1).c(arg1, arg2, arg3, arg4);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** d(Ld7/g;LR6/e;)Ljava/util/List; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.z7.a) self).b;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.z7.SyntheticJavaPartsProvider$f.class);
                    o2 = ((api.z7.SyntheticJavaPartsProvider$f) o2).d(arg1, arg2);
                    api.n6.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** e(Ld7/g;LR6/e;Lq7/f;Ljava/util/Collection;)V */
    public static void e(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    o0 = ((api.z7.a) self).b;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.z7.SyntheticJavaPartsProvider$f.class);
                    ((api.z7.SyntheticJavaPartsProvider$f) o1).e(arg1, arg2, arg3, arg4);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** f(Ld7/g;LR6/e;Ljava/util/List;)V */
    public static void f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = ((api.z7.a) self).b;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.z7.SyntheticJavaPartsProvider$f.class);
                    ((api.z7.SyntheticJavaPartsProvider$f) o1).f(arg1, arg2, arg3);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** g(Ld7/g;LR6/e;Lq7/f;Ljava/util/List;)V */
    public static void g(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    o0 = ((api.z7.a) self).b;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.z7.SyntheticJavaPartsProvider$f.class);
                    ((api.z7.SyntheticJavaPartsProvider$f) o1).g(arg1, arg2, arg3, arg4);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** h(Ld7/g;LR6/e;)Ljava/util/List; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.z7.a) self).b;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.z7.SyntheticJavaPartsProvider$f.class);
                    o2 = ((api.z7.SyntheticJavaPartsProvider$f) o2).h(arg1, arg2);
                    api.n6.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }
}
