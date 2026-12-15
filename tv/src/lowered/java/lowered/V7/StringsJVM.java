package lowered.V7;

/** StringsJVM.kt (V7.x) */
public final class StringsJVM {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.V7.StringNumberConversions) self).$init();
        return;
    }

    /** A(Ljava/lang/CharSequence;I)Ljava/lang/String; */
    public static Object A(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg2 < 0) { block = 15; continue; }
                case 1:
                    o0 = "";
                    if (arg2 == 0) { block = 14; continue; }
                case 2:
                    i1 = 1;
                    if (arg2 == i1) { block = 13; continue; }
                case 3:
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    if (i2 == 0) { block = 14; continue; }
                case 4:
                    if (i2 == i1) { block = 9; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    i2 = i2 * arg2;
                    ((api.java.lang.StringBuilder) o0).$init(i2);
                    o2 = api.H6.PrimitiveRanges$h.$allocate();
                    ((api.H6.PrimitiveRanges$h) o2).$init(i1, arg2);
                    oA1 = ((api.H6.Progressions$f) o2).e();
                case 6:
                    i1 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    ((api.n6.PrimitiveIterators$I) oA1).nextInt();
                    ((api.java.lang.StringBuilder) o0).append$3(arg1);
                    block = 6; continue;
                case 8:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    block = 14; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                    iA0 = ((api.java.lang.CharSequence) arg1).charAt(i0);
                    o1 = new char[arg2];
                case 10:
                    if (i0 >= arg2) { block = 12; continue; }
                case 11:
                    ((char[]) o1)[i0] = (char) iA0;
                    i0 = i0 + 1;
                    block = 10; continue;
                case 12:
                    o0 = api.java.lang.String.$allocate();
                    ((api.java.lang.String) o0).$init(o1);
                    block = 14; continue;
                case 13:
                    o0 = ((api.java.lang.Object) arg1).$toString();
                case 14:
                    return o0;
                case 15:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Count \'n\' must be non-negative, but was ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = 46;
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** B(Ljava/lang/String;CCZ)Ljava/lang/String; */
    public static Object B(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg4 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.String) arg1).replace(arg2, arg3);
                    oA1 = "replace(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, oA1);
                    return arg1;
                case 2:
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init(i0);
                    i0 = 0;
                    o0 = null;
                case 3:
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 >= i2) { block = 7; continue; }
                case 4:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i0);
                    i3 = api.V7.Char.d(i2, arg2, arg4);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    i2 = arg3;
                case 6:
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    oA1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, oA1);
                    return arg1;
            }
        }
    }

    /** C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String; */
    public static Object C(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "oldValue";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "newValue";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i0 = 0;
                    o0 = null;
                    i1 = api.V7.Strings$y.Y(arg1, arg2, i0, arg4);
                    if (i1 >= 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i2 = ((api.java.lang.String) arg2).length();
                    i3 = 1;
                    i3 = api.H6.l.c(i2, i3);
                    i4 = ((api.java.lang.String) arg1).length();
                    i4 = i4 - i2;
                    i5 = ((api.java.lang.String) arg3).length();
                    i4 = i4 + i5;
                    if (i4 < 0) { block = 7; continue; }
                case 3:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init(i4);
                case 4:
                    ((api.java.lang.StringBuilder) o5).append$2(arg1, i0, i1);
                    ((api.java.lang.StringBuilder) o5).append(arg3);
                    i0 = i1 + i2;
                    i4 = ((api.java.lang.String) arg1).length();
                    if (i1 >= i4) { block = 6; continue; }
                case 5:
                    i1 = i1 + i3;
                    i1 = api.V7.Strings$y.Y(arg1, arg2, i1, arg4);
                    if (i1 > 0) { block = 4; continue; }
                case 6:
                    iA1 = ((api.java.lang.String) arg1).length();
                    ((api.java.lang.StringBuilder) o5).append$2(arg1, i0, iA1);
                    arg1 = ((api.java.lang.StringBuilder) o5).$toString();
                    arg2 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    return arg1;
                case 7:
                    arg1 = api.java.lang.OutOfMemoryError.$allocate();
                    ((api.java.lang.OutOfMemoryError) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** D(Ljava/lang/String;CCZILjava/lang/Object;)Ljava/lang/String; */
    public static Object D(Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 0;
                    oA3 = null;
                case 2:
                    arg1 = api.V7.StringsJVM.B(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String; */
    public static Object E(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 0;
                    oA3 = null;
                case 2:
                    arg1 = api.V7.o.C(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** F(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String; */
    public static Object F(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "oldValue";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "newValue";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    o1 = arg1;
                    o2 = arg2;
                    i4 = arg4;
                    arg4 = api.V7.o.c0(o1, o2, i3, i4, i5, o6);
                    if (arg4 >= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = ((api.java.lang.String) arg2).length();
                    iA1 = iA1 + arg4;
                    arg1 = api.V7.Strings$y.x0(arg1, arg4, iA1, arg3);
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                case 3:
                    return arg1;
            }
        }
    }

    /** G(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String; */
    public static Object G(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 0;
                    oA3 = null;
                case 2:
                    arg1 = api.V7.StringsJVM.F(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** H(Ljava/lang/String;Ljava/lang/String;IZ)Z */
    public static int H(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "prefix";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    if (arg4 != 0) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.lang.String) arg1).startsWith(arg2, arg3);
                    return iA0;
                case 2:
                    i4 = ((api.java.lang.String) arg2).length();
                    i3 = 0;
                    o3 = null;
                    o0 = arg1;
                    i1 = arg3;
                    o2 = arg2;
                    i5 = arg4;
                    iA0 = api.V7.StringsJVM.z(o0, i1, o2, i3, i4, i5);
                    return iA0;
            }
        }
    }

    /** I(Ljava/lang/String;Ljava/lang/String;Z)Z */
    public static int I(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "prefix";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.lang.String) arg1).startsWith(arg2);
                    return iA0;
                case 2:
                    i4 = ((api.java.lang.String) arg2).length();
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = arg1;
                    o2 = arg2;
                    i5 = arg3;
                    iA0 = api.V7.StringsJVM.z(o0, i1, o2, i3, i4, i5);
                    return iA0;
            }
        }
    }

    /** J(Ljava/lang/String;Ljava/lang/String;IZILjava/lang/Object;)Z */
    public static int J(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 0;
                    oA3 = null;
                case 2:
                    iA0 = api.V7.StringsJVM.H(arg1, arg2, arg3, arg4);
                    return iA0;
            }
        }
    }

    /** K(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z */
    public static int K(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    iA0 = api.V7.o.I(arg1, arg2, arg3);
                    return iA0;
            }
        }
    }

    /** q([C)Ljava/lang/String; */
    public static Object q(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.lang.String.$allocate();
        ((api.java.lang.String) o0).$init(arg1);
        return o0;
    }

    /** r([B)Ljava/lang/String; */
    public static Object r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.lang.String.$allocate();
        o1 = api.V7.Charsets.b;
        ((api.java.lang.String) o0).$init(arg1, o1);
        return o0;
    }

    /** s([BIIZ)Ljava/lang/String; */
    public static Object s(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null, oA3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.n6.AbstractList.e;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.n6.AbstractList$a) o0).a(arg2, arg3, i1);
                    if (arg4 != 0) { block = 2; continue; }
                case 1:
                    oA3 = api.java.lang.String.$allocate();
                    arg3 = arg3 - arg2;
                    o0 = api.V7.Charsets.b;
                    ((api.java.lang.String) oA3).$init(arg1, arg2, arg3, o0);
                    return oA3;
                case 2:
                    oA3 = api.V7.Charsets.b;
                    oA3 = ((api.java.nio.charset.Charset) oA3).newDecoder();
                    o0 = api.java.nio.charset.CodingErrorAction.REPORT;
                    oA3 = ((api.java.nio.charset.CharsetDecoder) oA3).onMalformedInput(o0);
                    oA3 = ((api.java.nio.charset.CharsetDecoder) oA3).onUnmappableCharacter(o0);
                    arg3 = arg3 - arg2;
                    arg1 = api.java.nio.ByteBuffer.wrap(arg1, arg2, arg3);
                    arg1 = ((api.java.nio.charset.CharsetDecoder) oA3).decode(arg1);
                    arg1 = ((api.java.nio.CharBuffer) arg1).$toString();
                    oA1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, oA1);
                    return arg1;
            }
        }
    }

    /** t([BIIZILjava/lang/Object;)Ljava/lang/String; */
    public static Object t(Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = i0;
                case 2:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    arg3 = java.lang.reflect.Array.getLength(arg1);
                case 4:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = i0;
                case 6:
                    arg1 = api.V7.StringsJVM.s(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** u(Ljava/lang/String;)[B */
    public static Object u(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.V7.Charsets.b;
        arg1 = ((api.java.lang.String) arg1).getBytes(o0);
        o0 = "getBytes(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        return arg1;
    }

    /** v(Ljava/lang/String;Ljava/lang/String;Z)Z */
    public static int v(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "suffix";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.lang.String) arg1).endsWith(arg2);
                    return iA0;
                case 2:
                    arg3 = ((api.java.lang.String) arg1).length();
                    i0 = ((api.java.lang.String) arg2).length();
                    i2 = arg3 - i0;
                    i5 = ((api.java.lang.String) arg2).length();
                    i6 = 1;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o3 = arg2;
                    iA0 = api.V7.StringsJVM.z(o1, i2, o3, i4, i5, i6);
                    return iA0;
            }
        }
    }

    /** w(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z */
    public static int w(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    iA0 = api.V7.o.v(arg1, arg2, arg3);
                    return iA0;
            }
        }
    }

    /** x(Ljava/lang/String;Ljava/lang/String;Z)Z */
    public static int x(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 5; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
                case 5:
                    if (arg3 != 0) { block = 7; continue; }
                case 6:
                    iA0 = ((api.java.lang.String) arg1).$equals(arg2);
                    block = 8; continue;
                case 7:
                    iA0 = ((api.java.lang.String) arg1).equalsIgnoreCase(arg2);
                case 8:
                    return iA0;
            }
        }
    }

    /** y(Ljava/lang/CharSequence;)Z */
    public static int y(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = api.V7.o.V(arg1);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.n6.PrimitiveIterators$I.class);
                    i1 = ((api.n6.PrimitiveIterators$I) o1).nextInt();
                    i1 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i1 = api.V7.a.c(i1);
                    if (i1 != 0) { block = 5; continue; }
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    block = 9; continue;
                case 8:
                    iA0 = 1;
                case 9:
                    return iA0;
            }
        }
    }

    /** z(Ljava/lang/String;ILjava/lang/String;IIZ)Z */
    public static int z(Object arg1, int arg2, Object arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    if (arg6 != 0) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.lang.String) arg1).regionMatches(arg2, arg3, arg4, arg5);
                    block = 3; continue;
                case 2:
                    o0 = arg1;
                    i1 = arg6;
                    i2 = arg2;
                    o3 = arg3;
                    i4 = arg4;
                    i5 = arg5;
                    iA0 = ((api.java.lang.String) o0).regionMatches(i1, i2, o3, i4, i5);
                case 3:
                    return iA0;
            }
        }
    }
}
