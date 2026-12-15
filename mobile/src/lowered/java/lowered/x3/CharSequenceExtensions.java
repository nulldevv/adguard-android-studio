package lowered.x3;

/** CharSequenceExtensions.kt (x3.e) */
public final class CharSequenceExtensions {

    /** a(Ljava/lang/CharSequence;II)J */
    public static long a(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o7 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 < 0) { block = 27; continue; }
                case 1:
                    if (arg3 < arg2) { block = 26; continue; }
                case 2:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg3 > i0) { block = 25; continue; }
                case 3:
                    l0 = 0L;
                case 4:
                    if (arg2 >= arg3) { block = 24; continue; }
                case 5:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i3 = 128;
                    l4 = 1L;
                    if (i2 >= i3) { block = 8; continue; }
                case 6:
                    l0 = l0 + l4;
                case 7:
                    arg2 = arg2 + 1;
                    block = 4; continue;
                case 8:
                    i3 = 2048;
                    if (i2 >= i3) { block = 11; continue; }
                case 9:
                    i2 = 2;
                case 10:
                    l2 = (long) i2;
                    l0 = l0 + l2;
                    block = 7; continue;
                case 11:
                    i3 = 55296;
                    if (i2 < i3) { block = 23; continue; }
                case 12:
                    i3 = 57343;
                    if (i2 <= i3) { block = 14; continue; }
                case 13:
                    block = 23; continue;
                case 14:
                    i6 = arg2 + 1;
                    if (i6 >= arg3) { block = 16; continue; }
                case 15:
                    i7 = ((api.java.lang.CharSequence) arg1).charAt(i6);
                    block = 17; continue;
                case 16:
                    i7 = 0;
                    o7 = null;
                case 17:
                    i8 = 56319;
                    if (i2 > i8) { block = 22; continue; }
                case 18:
                    i2 = 56320;
                    if (i7 < i2) { block = 22; continue; }
                case 19:
                    if (i7 <= i3) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i2 = 4;
                    l2 = (long) i2;
                    l0 = l0 + l2;
                    arg2 = arg2 + 2;
                    block = 4; continue;
                case 22:
                    l0 = l0 + l4;
                    arg2 = i6;
                    block = 4; continue;
                case 23:
                    i2 = 3;
                    block = 10; continue;
                case 24:
                    return l0;
                case 25:
                    iA0 = ((api.java.lang.CharSequence) arg1).length();
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "endIndex > string.length: ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    ((api.java.lang.StringBuilder) oA1).append(arg3);
                    oA2 = " > ";
                    ((api.java.lang.StringBuilder) oA1).append(oA2);
                    ((api.java.lang.StringBuilder) oA1).append(iA0);
                    arg1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 26:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "endIndex < beginIndex: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    oA2 = " < ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 27:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    oA2 = "beginIndex < 0: ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** b(Ljava/lang/CharSequence;IIILjava/lang/Object;)J */
    public static long b(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA1 = null;
        int iA4 = 0;
        long lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.java.lang.CharSequence) arg1).length();
                case 4:
                    lA0 = api.x3.CharSequenceExtensions.a(arg1, arg2, arg3);
                    return lA0;
            }
        }
    }

    /** c(Ljava/lang/CharSequence;)Ljava/util/List; */
    public static Object c(Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    o2 = "\n\r";
                    i3 = 0;
                    o3 = null;
                    arg1 = api.x3.CharSequenceExtensions.e(arg1, o2, i3, i0, o1);
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    arg1 = api.x3.StringListExtensions.a(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                case 5:
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/CharSequence;Ljava/lang/String;Z)Ljava/util/List; */
    public static Object d(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "separatorChars";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.java.lang.String) arg2).toCharArray();
                    o2 = "toCharArray(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    o4 = api.java.util.Arrays.copyOf$7(o1, i2);
                    i7 = 6;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = arg1;
                    o1 = api.N8.o.C0(o3, o4, i5, i6, i7, o8);
                    i2 = ((api.java.util.List) o1).isEmpty();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    iA0 = api.N8.o.k1(arg1);
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    iA0 = api.N8.o.O(arg2, iA0, i4, i2, o3);
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    iA0 = api.f7.q.o(o1);
                    o1 = ((api.java.util.List) o1).subList(i4, iA0);
                case 6:
                    arg1 = ((api.java.util.List) o1).iterator();
                case 7:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 26; continue; }
                case 8:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    i1 = ((api.java.lang.CharSequence) arg2).length();
                    i2 = 1;
                    i1 = i1 - i2;
                    i3 = i4;
                    i5 = i3;
                case 9:
                    if (i3 > i1) { block = 23; continue; }
                case 10:
                    if (i5 != 0) { block = 12; continue; }
                case 11:
                    i6 = i3;
                    block = 13; continue;
                case 12:
                    i6 = i1;
                case 13:
                    i6 = ((api.java.lang.CharSequence) arg2).charAt(i6);
                    i7 = 32;
                    i6 = api.kotlin.jvm.internal.Intrinsics.i(i6, i7);
                    if (i6 > 0) { block = 15; continue; }
                case 14:
                    i6 = i2;
                    block = 16; continue;
                case 15:
                    i6 = i4;
                case 16:
                    if (i5 != 0) { block = 20; continue; }
                case 17:
                    if (i6 != 0) { block = 19; continue; }
                case 18:
                    i5 = i2;
                    block = 9; continue;
                case 19:
                    i3 = i3 + 1;
                    block = 9; continue;
                case 20:
                    if (i6 != 0) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i1 = i1 + -1;
                    block = 9; continue;
                case 23:
                    i1 = i1 + 1;
                    arg2 = ((api.java.lang.CharSequence) arg2).subSequence(i3, i1);
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    if (arg3 == 0) { block = 25; continue; }
                case 24:
                    i1 = ((api.java.lang.CharSequence) arg2).length();
                    if (i1 <= 0) { block = 7; continue; }
                case 25:
                    ((api.java.util.ArrayList) o0).add(arg2);
                    block = 7; continue;
                case 26:
                    return o0;
            }
        }
    }

    /** e(Ljava/lang/CharSequence;Ljava/lang/String;ZILjava/lang/Object;)Ljava/util/List; */
    public static Object e(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 1;
                case 2:
                    arg1 = api.x3.CharSequenceExtensions.d(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o2 = arg2;
                    i1 = api.N8.o.c0(o1, o2, i3, i4, i5, o6);
                    i2 = -1;
                    if (i1 == i2) { block = 6; continue; }
                case 4:
                    i3 = ((api.java.lang.String) arg2).length();
                    i6 = i1 + i3;
                    i8 = 4;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = arg1;
                    o5 = arg3;
                    iA2 = api.N8.o.c0(o4, o5, i6, i7, i8, o9);
                    if (iA2 == i2) { block = 6; continue; }
                case 5:
                    iA1 = ((api.java.lang.String) arg2).length();
                    i1 = i1 + iA1;
                    arg1 = ((api.java.lang.CharSequence) arg1).subSequence(i1, iA2);
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
                case 6:
                    return o0;
            }
        }
    }
}
