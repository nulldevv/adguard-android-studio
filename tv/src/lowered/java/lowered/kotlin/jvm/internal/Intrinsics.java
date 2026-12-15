package lowered.kotlin.jvm.internal;

/** Intrinsics.java (kotlin.jvm.internal.p) */
public final class Intrinsics {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int a(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 5; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = ((api.java.lang.Object) arg1).$equals(arg2);
                case 5:
                    return iA0;
            }
        }
    }

    /** b(Ljava/lang/Object;Ljava/lang/String;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = " must not be null";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    arg1 = api.kotlin.jvm.internal.Intrinsics.m(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.IllegalStateException.class);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ljava/lang/Object;)V */
    public static void c(Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.p();
                case 2:
                    return;
            }
        }
    }

    /** d(Ljava/lang/Object;Ljava/lang/String;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.q(arg2);
                case 2:
                    return;
            }
        }
    }

    /** e(Ljava/lang/Object;Ljava/lang/String;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = " must not be null";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.NullPointerException) arg1).$init(arg2);
                    arg1 = api.kotlin.jvm.internal.Intrinsics.m(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.NullPointerException.class);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Ljava/lang/Object;Ljava/lang/String;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.s(arg2);
                case 2:
                    return;
            }
        }
    }

    /** g(Ljava/lang/Object;Ljava/lang/String;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.r(arg2);
                case 2:
                    return;
            }
        }
    }

    /** h(II)I */
    public static int h(int arg1, int arg2) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= arg2) { block = 2; continue; }
                case 1:
                    arg1 = -1;
                    block = 5; continue;
                case 2:
                    if (arg1 != arg2) { block = 4; continue; }
                case 3:
                    arg1 = 0;
                    oA0 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }

    /** i(JJ)I */
    public static int i(long arg1, long arg2) throws Throwable {
        Object oA0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = Long.compare(arg1, arg2);
                    if (iA0 >= 0) { block = 2; continue; }
                case 1:
                    iA0 = -1;
                    block = 5; continue;
                case 2:
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    iA0 = 0;
                    oA0 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** j(Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Thread.currentThread();
                    o0 = ((api.java.lang.Thread) o0).getStackTrace();
                    o1 = api.kotlin.jvm.internal.Intrinsics.class;
                    o1 = ((api.java.lang.Class) o1).getName();
                    i2 = 0;
                    o2 = null;
                case 1:
                    o3 = ((Object[]) o0)[i2];
                    o3 = ((api.java.lang.StackTraceElement) o3).getClassName();
                    i3 = ((api.java.lang.String) o3).$equals(o1);
                    if (i3 != 0) { block = 3; continue; }
                case 2:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    o3 = ((api.java.lang.StackTraceElement) o3).getClassName();
                    i3 = ((api.java.lang.String) o3).$equals(o1);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    o0 = ((Object[]) o0)[i2];
                    o1 = ((api.java.lang.StackTraceElement) o0).getClassName();
                    o0 = ((api.java.lang.StackTraceElement) o0).getMethodName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Parameter specified as non-null is null: method ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ".";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ", parameter ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    return arg1;
            }
        }
    }

    /** k()V */
    public static void k() throws Throwable {
        api.kotlin.jvm.internal.Intrinsics.t();
        return;
    }

    /** l(ILjava/lang/String;)V */
    public static void l(int arg1, Object arg2) throws Throwable {
        api.kotlin.jvm.internal.Intrinsics.t();
        return;
    }

    /** m(Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.Intrinsics.class;
        o0 = ((api.java.lang.Class) o0).getName();
        arg1 = api.kotlin.jvm.internal.Intrinsics.n(arg1, o0);
        return arg1;
    }

    /** n(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/lang/Throwable; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Throwable) arg1).getStackTrace();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i1) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o4 = ((api.java.lang.StackTraceElement) o4).getClassName();
                    i4 = ((api.java.lang.String) arg2).$equals(o4);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    i2 = i3;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    i2 = i2 + 1;
                    arg2 = api.java.util.Arrays.copyOfRange$4(o0, i2, i1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.StackTraceElement[].class);
                    ((api.java.lang.Throwable) arg1).setStackTrace(arg2);
                    return arg1;
            }
        }
    }

    /** o(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        ((api.java.lang.StringBuilder) o0).append$2(arg2);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** p()V */
    public static void p() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.NullPointerException.$allocate();
        ((api.java.lang.NullPointerException) o0).$init();
        o0 = api.kotlin.jvm.internal.Intrinsics.m(o0);
        o0 = bridge.Runtime.cast(o0, api.java.lang.NullPointerException.class);
        throw (Throwable) o0;
    }

    /** q(Ljava/lang/String;)V */
    public static void q(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.NullPointerException.$allocate();
        ((api.java.lang.NullPointerException) o0).$init(arg1);
        arg1 = api.kotlin.jvm.internal.Intrinsics.m(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.NullPointerException.class);
        throw (Throwable) arg1;
    }

    /** r(Ljava/lang/String;)V */
    public static void r(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.IllegalArgumentException.$allocate();
        arg1 = api.kotlin.jvm.internal.Intrinsics.j(arg1);
        ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
        arg1 = api.kotlin.jvm.internal.Intrinsics.m(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.IllegalArgumentException.class);
        throw (Throwable) arg1;
    }

    /** s(Ljava/lang/String;)V */
    public static void s(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.NullPointerException.$allocate();
        arg1 = api.kotlin.jvm.internal.Intrinsics.j(arg1);
        ((api.java.lang.NullPointerException) o0).$init(arg1);
        arg1 = api.kotlin.jvm.internal.Intrinsics.m(o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.NullPointerException.class);
        throw (Throwable) arg1;
    }

    /** t()V */
    public static void t() throws Throwable {
        Object o0 = null;
        o0 = "This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.";
        api.kotlin.jvm.internal.Intrinsics.u(o0);
        return;
    }

    /** u(Ljava/lang/String;)V */
    public static void u(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** v(Ljava/lang/String;)V */
    public static void v(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.m6.UninitializedPropertyAccessException.$allocate();
        ((api.m6.UninitializedPropertyAccessException) o0).$init(arg1);
        arg1 = api.kotlin.jvm.internal.Intrinsics.m(o0);
        arg1 = bridge.Runtime.cast(arg1, api.m6.UninitializedPropertyAccessException.class);
        throw (Throwable) arg1;
    }

    /** w(Ljava/lang/String;)V */
    public static void w(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "lateinit property ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = " has not been initialized";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        api.kotlin.jvm.internal.Intrinsics.v(arg1);
        return;
    }
}
