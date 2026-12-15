package lowered.o6;

/** ListBuilder.kt (o6.c) */
public final class ListBuilder$c {

    /** a([Ljava/lang/Object;IILjava/util/List;)Z */
    public static int a(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = api.o6.ListBuilder$c.h(arg1, arg2, arg3, arg4);
        return iA0;
    }

    /** b([Ljava/lang/Object;II)I */
    public static int b(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.o6.ListBuilder$c.i(arg1, arg2, arg3);
        return iA0;
    }

    /** c([Ljava/lang/Object;IILjava/util/Collection;)Ljava/lang/String; */
    public static Object c(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        arg1 = api.o6.ListBuilder$c.j(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** d(I)[Ljava/lang/Object; */
    public static Object d(int size) throws Throwable {
        Object o0 = null, oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (size < 0) { block = 2; continue; }
                case 1:
                    oA0 = new api.java.lang.Object[size];
                    return oA0;
                case 2:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "capacity must be non-negative.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** e([Ljava/lang/Object;I)[Ljava/lang/Object; */
    public static Object e(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.java.util.Arrays.copyOf$2(arg1, arg2);
        oA1 = "copyOf(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, oA1);
        return arg1;
    }

    /** f([Ljava/lang/Object;I)V */
    public static void f(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 0;
        o0 = null;
        ((Object[]) arg1)[arg2] = o0;
        return;
    }

    /** g([Ljava/lang/Object;II)V */
    public static void g(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                case 1:
                    if (arg2 >= arg3) { block = 3; continue; }
                case 2:
                    api.o6.ListBuilder$c.f(arg1, arg2);
                    arg2 = arg2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** h([Ljava/lang/Object;IILjava/util/List;)Z */
    public static int h(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg4).size();
                    i1 = 0;
                    o1 = null;
                    if (arg3 == i0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = i1;
                case 3:
                    if (i0 >= arg3) { block = 7; continue; }
                case 4:
                    i2 = arg2 + i0;
                    o2 = ((Object[]) arg1)[i2];
                    o3 = ((api.java.util.List) arg4).get(i0);
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** i([Ljava/lang/Object;II)I */
    public static int i(Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= arg3) { block = 6; continue; }
                case 2:
                    i3 = arg2 + i2;
                    o3 = ((Object[]) arg1)[i3];
                    i0 = i0 * 31;
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    i3 = ((api.java.lang.Object) o3).$hashCode();
                    block = 5; continue;
                case 4:
                    i3 = i1;
                case 5:
                    i0 = i0 + i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return i0;
            }
        }
    }

    /** j([Ljava/lang/Object;IILjava/util/Collection;)Ljava/lang/String; */
    public static Object j(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = arg3 * 3;
                    i1 = i1 + 2;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    o1 = "[";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= arg3) { block = 8; continue; }
                case 2:
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 4:
                    i2 = arg2 + i1;
                    o2 = ((Object[]) arg1)[i2];
                    if (o2 != arg4) { block = 6; continue; }
                case 5:
                    o2 = "(this Collection)";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 7; continue;
                case 6:
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, oA1);
                    return arg1;
            }
        }
    }
}
