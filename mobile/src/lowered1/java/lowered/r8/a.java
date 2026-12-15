package lowered.r8;

/** SyntheticJavaPartsProvider.kt (r8.a) */
public final class a {
    /** Ljava/util/List; */
    public Object b;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "inner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.r8.a) self).b = arg1;
        return;
    }

    /** a(LV7/g;LJ7/e;)Ljava/util/List; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.r8.a) self).b;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.r8.SyntheticJavaPartsProvider$f.class);
                    o2 = ((api.r8.SyntheticJavaPartsProvider$f) o2).a(arg1, arg2);
                    api.f7.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** b(LV7/g;LJ7/e;LM7/C;)LM7/C; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "propertyDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = ((api.r8.a) self).b;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.r8.SyntheticJavaPartsProvider$f.class);
                    arg3 = ((api.r8.SyntheticJavaPartsProvider$f) o1).b(arg1, arg2, arg3);
                    block = 1; continue;
                case 3:
                    return arg3;
            }
        }
    }

    /** c(LV7/g;LJ7/e;Li8/f;Ljava/util/Collection;)V */
    public static void c(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = ((api.r8.a) self).b;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.r8.SyntheticJavaPartsProvider$f.class);
                    ((api.r8.SyntheticJavaPartsProvider$f) o1).c(arg1, arg2, arg3, arg4);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** d(LV7/g;LJ7/e;)Ljava/util/List; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.r8.a) self).b;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.r8.SyntheticJavaPartsProvider$f.class);
                    o2 = ((api.r8.SyntheticJavaPartsProvider$f) o2).d(arg1, arg2);
                    api.f7.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** e(LV7/g;LJ7/e;Li8/f;Ljava/util/List;)V */
    public static void e(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = ((api.r8.a) self).b;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.r8.SyntheticJavaPartsProvider$f.class);
                    ((api.r8.SyntheticJavaPartsProvider$f) o1).e(arg1, arg2, arg3, arg4);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** f(LV7/g;LJ7/e;)Ljava/util/List; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.r8.a) self).b;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.r8.SyntheticJavaPartsProvider$f.class);
                    o2 = ((api.r8.SyntheticJavaPartsProvider$f) o2).f(arg1, arg2);
                    api.f7.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** g(LV7/g;LJ7/e;Li8/f;Ljava/util/Collection;)V */
    public static void g(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = ((api.r8.a) self).b;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.r8.SyntheticJavaPartsProvider$f.class);
                    ((api.r8.SyntheticJavaPartsProvider$f) o1).g(arg1, arg2, arg3, arg4);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** h(LV7/g;LJ7/e;Ljava/util/List;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$context_receiver_0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "thisDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "result";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = ((api.r8.a) self).b;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.r8.SyntheticJavaPartsProvider$f.class);
                    ((api.r8.SyntheticJavaPartsProvider$f) o1).h(arg1, arg2, arg3);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
