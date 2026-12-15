package lowered.f8;

/** BinaryVersion.kt (f8.a) */
public final class BinaryVersion {
    /** Lf8/a$a; */
    public static Object f;
    /** [I */
    public int[] a;
    public int b;
    public int c;
    public int d;
    /** Ljava/util/List; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.f8.BinaryVersion$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f8.BinaryVersion$a) o0).$init(o1);
        api.f8.BinaryVersion.f = o0;
        return;
    }

    /** <init>([I)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "numbers";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.f8.BinaryVersion) self).a = arg1;
                    i0 = 0;
                    o0 = null;
                    o0 = api.f7.i.N(arg1, i0);
                    i1 = -1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    ((api.f8.BinaryVersion) self).b = i0;
                    i0 = 1;
                    o0 = api.f7.i.N(arg1, i0);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    ((api.f8.BinaryVersion) self).c = i0;
                    i0 = 2;
                    o0 = api.f7.i.N(arg1, i0);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i1 = ((api.java.lang.Integer) o0).intValue();
                case 8:
                    ((api.f8.BinaryVersion) self).d = i1;
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 3;
                    if (i0 <= i1) { block = 12; continue; }
                case 9:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 1024;
                    if (i0 > i2) { block = 11; continue; }
                case 10:
                    o0 = api.f7.i.e(arg1);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = ((api.java.util.List) o0).subList(i1, iA1);
                    arg1 = api.f7.q.Z0(arg1);
                    block = 13; continue;
                case 11:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "BinaryVersion with length more than 1024 are not supported. Provided length ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    iA1 = 46;
                    ((api.java.lang.StringBuilder) o1).append$3(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 12:
                    arg1 = api.f7.q.m();
                case 13:
                    ((api.f8.BinaryVersion) self).e = arg1;
                    return;
            }
        }
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.f8.BinaryVersion) self).b;
        return i0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.f8.BinaryVersion) self).c;
        return i0;
    }

    /** c(III)Z */
    public static int c(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.f8.BinaryVersion) self).b;
                    i1 = 1;
                    if (i0 <= arg1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = 0;
                    o2 = null;
                    if (i0 >= arg1) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = ((api.f8.BinaryVersion) self).c;
                    if (arg1 <= arg2) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    if (arg1 >= arg2) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    arg1 = ((api.f8.BinaryVersion) self).d;
                    if (arg1 < arg3) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = i2;
                case 11:
                    return i1;
            }
        }
    }

    /** d(Lf8/a;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = "version";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = ((api.f8.BinaryVersion) arg1).b;
        i1 = ((api.f8.BinaryVersion) arg1).c;
        iA1 = ((api.f8.BinaryVersion) arg1).d;
        iA1 = ((api.f8.BinaryVersion) self).c(i0, i1, iA1);
        return iA1;
    }

    /** e(III)Z */
    public static int e(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.f8.BinaryVersion) self).b;
                    i1 = 1;
                    if (i0 >= arg1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = 0;
                    o2 = null;
                    if (i0 <= arg1) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = ((api.f8.BinaryVersion) self).c;
                    if (arg1 >= arg2) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    if (arg1 <= arg2) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    arg1 = ((api.f8.BinaryVersion) self).d;
                    if (arg1 > arg3) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = i2;
                case 11:
                    return i1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    i0 = ((api.f8.BinaryVersion) self).b;
                    arg1 = bridge.Runtime.cast(arg1, api.f8.BinaryVersion.class);
                    i1 = ((api.f8.BinaryVersion) arg1).b;
                    if (i0 != i1) { block = 7; continue; }
                case 3:
                    i0 = ((api.f8.BinaryVersion) self).c;
                    i1 = ((api.f8.BinaryVersion) arg1).c;
                    if (i0 != i1) { block = 7; continue; }
                case 4:
                    i0 = ((api.f8.BinaryVersion) self).d;
                    i1 = ((api.f8.BinaryVersion) arg1).d;
                    if (i0 != i1) { block = 7; continue; }
                case 5:
                    o0 = ((api.f8.BinaryVersion) self).e;
                    arg1 = ((api.f8.BinaryVersion) arg1).e;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    return iA1;
            }
        }
    }

    /** f(Lf8/a;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ourVersion";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.f8.BinaryVersion) self).b;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.f8.BinaryVersion) arg1).b;
                    if (i0 != 0) { block = 7; continue; }
                case 2:
                    i0 = ((api.f8.BinaryVersion) self).c;
                    iA1 = ((api.f8.BinaryVersion) arg1).c;
                    if (i0 != iA1) { block = 7; continue; }
                case 3:
                    i1 = i2;
                    block = 7; continue;
                case 4:
                    i3 = ((api.f8.BinaryVersion) arg1).b;
                    if (i0 != i3) { block = 7; continue; }
                case 5:
                    i0 = ((api.f8.BinaryVersion) self).c;
                    iA1 = ((api.f8.BinaryVersion) arg1).c;
                    if (i0 > iA1) { block = 7; continue; }
                case 6:
                    block = 3; continue;
                case 7:
                    return i1;
            }
        }
    }

    /** g()[I */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f8.BinaryVersion) self).a;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.f8.BinaryVersion) self).b;
        i1 = i0 * 31;
        i2 = ((api.f8.BinaryVersion) self).c;
        i1 = i1 + i2;
        i0 = i0 + i1;
        i1 = i0 * 31;
        i2 = ((api.f8.BinaryVersion) self).d;
        i1 = i1 + i2;
        i0 = i0 + i1;
        i1 = i0 * 31;
        o2 = ((api.f8.BinaryVersion) self).e;
        i2 = ((api.java.lang.Object) o2).$hashCode();
        i1 = i1 + i2;
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f8.BinaryVersion) self).g();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 4; continue; }
                case 2:
                    i4 = ((int[]) o0)[i3];
                    i5 = -1;
                    if (i4 == i5) { block = 4; continue; }
                case 3:
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.ArrayList) o1).add(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 4:
                    i0 = ((api.java.util.List) o1).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = "unknown";
                    block = 7; continue;
                case 6:
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = ".";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o0 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                case 7:
                    return o0;
            }
        }
    }
}
