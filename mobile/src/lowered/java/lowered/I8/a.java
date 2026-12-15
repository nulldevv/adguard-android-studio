package lowered.I8;

/** capitalizeDecapitalize.kt (I8.a) */
public final class a {

    /** a(Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.java.lang.String) arg1).charAt(i0);
                    i1 = 97;
                    if (i1 > i0) { block = 5; continue; }
                case 3:
                    i1 = 123;
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    i0 = api.java.lang.Character.toUpperCase(i0);
                    i1 = 1;
                    arg1 = ((api.java.lang.String) arg1).substring(i1);
                    o1 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 5:
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.java.lang.String) arg1).charAt(i0);
                    i1 = 65;
                    if (i1 > i0) { block = 5; continue; }
                case 3:
                    i1 = 91;
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    i0 = api.java.lang.Character.toLowerCase(i0);
                    i1 = 1;
                    arg1 = ((api.java.lang.String) arg1).substring(i1);
                    o1 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 5:
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/String;Z)Ljava/lang/String; */
    public static Object c(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = api.I8.a.d(arg1, i0, arg2);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    i1 = ((api.java.lang.String) arg1).length();
                    o2 = "substring(...)";
                    i3 = 1;
                    if (i1 == i3) { block = 15; continue; }
                case 5:
                    i1 = api.I8.a.d(arg1, i3, arg2);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    block = 15; continue;
                case 7:
                    o1 = api.N8.o.V(arg1);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 8:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 11; continue; }
                case 9:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    i5 = api.I8.a.d(arg1, i5, arg2);
                    i5 = i5 ^ i3;
                    if (i5 == 0) { block = 8; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i4 = 0;
                    o4 = null;
                case 12:
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Integer.class);
                    if (o4 == null) { block = 14; continue; }
                case 13:
                    i1 = ((api.java.lang.Integer) o4).intValue();
                    i1 = i1 - i3;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o0 = ((api.java.lang.String) arg1).substring(i0, i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    oA1 = api.I8.a.e(o0, arg2);
                    ((api.java.lang.StringBuilder) o3).append(oA1);
                    arg1 = ((api.java.lang.String) arg1).substring(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    return arg1;
                case 14:
                    arg1 = api.I8.a.e(arg1, arg2);
                    return arg1;
                case 15:
                    if (arg2 == 0) { block = 17; continue; }
                case 16:
                    arg1 = api.I8.a.b(arg1);
                    block = 19; continue;
                case 17:
                    arg2 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 <= 0) { block = 19; continue; }
                case 18:
                    arg2 = ((api.java.lang.String) arg1).charAt(i0);
                    arg2 = api.java.lang.Character.toLowerCase(arg2);
                    arg1 = ((api.java.lang.String) arg1).substring(i3);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append$3(arg2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 19:
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/String;IZ)Z */
    public static int d(Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = ((api.java.lang.String) arg1).charAt(arg2);
                    if (arg3 == 0) { block = 4; continue; }
                case 1:
                    arg2 = 65;
                    arg3 = 0;
                    oA2 = null;
                    if (arg2 > iA0) { block = 5; continue; }
                case 2:
                    arg2 = 91;
                    if (iA0 >= arg2) { block = 5; continue; }
                case 3:
                    arg3 = 1;
                    block = 5; continue;
                case 4:
                    arg3 = api.java.lang.Character.isUpperCase(iA0);
                case 5:
                    return arg3;
            }
        }
    }

    /** e(Ljava/lang/String;Z)Ljava/lang/String; */
    public static Object e(Object arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.I8.a.f(arg1);
                    block = 3; continue;
                case 2:
                    oA1 = api.java.util.Locale.ROOT;
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(oA1);
                    oA1 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, oA1);
                case 3:
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.java.lang.String) arg1).length();
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = ((api.java.lang.String) arg1).length();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 6; continue; }
                case 2:
                    i3 = ((api.java.lang.String) arg1).charAt(i2);
                    i4 = 65;
                    if (i4 > i3) { block = 5; continue; }
                case 3:
                    i4 = 91;
                    if (i3 >= i4) { block = 5; continue; }
                case 4:
                    i3 = api.java.lang.Character.toLowerCase(i3);
                case 5:
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    return arg1;
            }
        }
    }
}
