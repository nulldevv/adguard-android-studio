package lowered.V7;

/** Strings.kt (V7.y) */
public final class Strings$y {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.V7.StringsJVM) self).$init();
        return;
    }

    /** A0(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List; */
    public static Object A0(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "delimiters";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = ((Object[]) arg2)[i0];
                    i1 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.V7.Strings$y.B0(arg1, o0, arg3, arg4);
                    return arg1;
                case 4:
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    o0 = arg1;
                    o1 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    arg2 = api.V7.Strings$y.q0(o0, o1, i2, i3, i4, i5, o6);
                    arg2 = api.U7.k.k(arg2);
                    oA2 = api.java.util.ArrayList.$allocate();
                    arg4 = 10;
                    arg4 = api.n6.q.x(arg2, arg4);
                    ((api.java.util.ArrayList) oA2).$init(arg4);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 5:
                    arg4 = ((api.java.util.Iterator) arg2).hasNext();
                    if (arg4 == 0) { block = 7; continue; }
                case 6:
                    oA3 = ((api.java.util.Iterator) arg2).next();
                    oA3 = bridge.Runtime.cast(oA3, api.H6.PrimitiveRanges$h.class);
                    oA3 = api.V7.Strings$y.M0(arg1, oA3);
                    ((api.java.util.Collection) oA2).add(oA3);
                    block = 5; continue;
                case 7:
                    return oA2;
            }
        }
    }

    /** B0(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List; */
    public static Object B0(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.V7.Strings$y.y0(arg4);
                    i0 = 0;
                    o0 = null;
                    i1 = api.V7.Strings$y.Y(arg1, arg2, i0, arg3);
                    i2 = -1;
                    if (i1 == i2) { block = 13; continue; }
                case 1:
                    i3 = 1;
                    if (arg4 != i3) { block = 3; continue; }
                case 2:
                    block = 13; continue;
                case 3:
                    if (arg4 <= 0) { block = 5; continue; }
                case 4:
                    i4 = i3;
                    block = 6; continue;
                case 5:
                    i4 = i0;
                case 6:
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i6 = api.H6.l.e(arg4, i6);
                case 8:
                    ((api.java.util.ArrayList) o5).$init(i6);
                case 9:
                    o0 = ((api.java.lang.CharSequence) arg1).subSequence(i0, i1);
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.util.ArrayList) o5).add(o0);
                    i0 = ((api.java.lang.String) arg2).length();
                    i0 = i0 + i1;
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    i1 = ((api.java.util.ArrayList) o5).size();
                    i6 = arg4 + -1;
                    if (i1 == i6) { block = 12; continue; }
                case 11:
                    i1 = api.V7.Strings$y.Y(arg1, arg2, i0, arg3);
                    if (i1 != i2) { block = 9; continue; }
                case 12:
                    iA1 = ((api.java.lang.CharSequence) arg1).length();
                    arg1 = ((api.java.lang.CharSequence) arg1).subSequence(i0, iA1);
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.util.ArrayList) o5).add(arg1);
                    return o5;
                case 13:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    arg1 = api.n6.q.e(arg1);
                    return arg1;
            }
        }
    }

    /** C0(Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List; */
    public static Object C0(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = i0;
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = i0;
                case 4:
                    arg1 = api.V7.Strings$y.z0(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** D0(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List; */
    public static Object D0(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = i0;
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = i0;
                case 4:
                    arg1 = api.V7.Strings$y.A0(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** E0(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)LU7/h; */
    public static Object E0(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, oA2 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "delimiters";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i6 = 2;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        o1 = arg1;
        o2 = arg2;
        i4 = arg3;
        i5 = arg4;
        arg2 = api.V7.Strings$y.q0(o1, o2, i3, i4, i5, i6, o7);
        oA2 = api.V7.Strings$c.$allocate();
        ((api.V7.Strings$c) oA2).$init(arg1);
        arg1 = api.U7.k.y(arg2, oA2);
        return arg1;
    }

    /** F0(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)LU7/h; */
    public static Object F0(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = i0;
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = i0;
                case 4:
                    arg1 = api.V7.Strings$y.E0(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** G0(Ljava/lang/CharSequence;CZ)Z */
    public static int G0(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    iA0 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    iA0 = api.V7.Char.d(iA0, arg2, arg3);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    i1 = 1;
                case 3:
                    return i1;
            }
        }
    }

    /** H0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IZ)Z */
    public static int H0(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "prefix";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    if (arg4 != 0) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    i3 = arg3;
                    iA0 = api.V7.o.J(o1, o2, i3, i4, i5, o6);
                    return iA0;
                case 4:
                    i4 = ((api.java.lang.CharSequence) arg2).length();
                    i3 = 0;
                    o3 = null;
                    o0 = arg1;
                    i1 = arg3;
                    o2 = arg2;
                    i5 = arg4;
                    iA0 = api.V7.Strings$y.r0(o0, i1, o2, i3, i4, i5);
                    return iA0;
            }
        }
    }

    /** I0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z */
    public static int I0(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "prefix";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    if (arg3 != 0) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    arg3 = 2;
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    iA0 = api.V7.o.K(arg1, arg2, i1, arg3, o0);
                    return iA0;
                case 4:
                    i4 = ((api.java.lang.CharSequence) arg2).length();
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = arg1;
                    o2 = arg2;
                    i5 = arg3;
                    iA0 = api.V7.Strings$y.r0(o0, i1, o2, i3, i4, i5);
                    return iA0;
            }
        }
    }

    /** J0(Ljava/lang/CharSequence;CZILjava/lang/Object;)Z */
    public static int J0(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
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
                    iA0 = api.V7.Strings$y.G0(arg1, arg2, arg3);
                    return iA0;
            }
        }
    }

    /** K0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IZILjava/lang/Object;)Z */
    public static int K0(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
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
                    iA0 = api.V7.Strings$y.H0(arg1, arg2, arg3, arg4);
                    return iA0;
            }
        }
    }

    /** L(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lm6/n; */
    public static Object L(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        arg1 = api.V7.Strings$y.U(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** L0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z */
    public static int L0(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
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
                    iA0 = api.V7.Strings$y.I0(arg1, arg2, arg3);
                    return iA0;
            }
        }
    }

    /** M(Ljava/lang/CharSequence;CZ)Z */
    public static int M(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    o1 = arg1;
                    i2 = arg2;
                    i4 = arg3;
                    iA0 = api.V7.o.b0(o1, i2, i3, i4, i5, o6);
                    if (iA0 < 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** M0(Ljava/lang/CharSequence;LH6/h;)Ljava/lang/String; */
    public static Object M0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "range";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = ((api.H6.PrimitiveRanges$h) arg2).getStart();
        i0 = ((api.java.lang.Integer) o0).intValue();
        arg2 = ((api.H6.PrimitiveRanges$h) arg2).getEndInclusive();
        iA1 = ((api.java.lang.Integer) arg2).intValue();
        iA1 = iA1 + 1;
        arg1 = ((api.java.lang.CharSequence) arg1).subSequence(i0, iA1);
        arg1 = ((api.java.lang.Object) arg1).$toString();
        return arg1;
    }

    /** N(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z */
    public static int N(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o4 = arg2;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    i7 = 2;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    o3 = arg1;
                    i6 = arg3;
                    iA0 = api.V7.o.c0(o3, o4, i5, i6, i7, o8);
                    if (iA0 < 0) { block = 5; continue; }
                case 2:
                    i1 = i2;
                    block = 5; continue;
                case 3:
                    i6 = ((api.java.lang.CharSequence) arg1).length();
                    i9 = 16;
                    i10 = 0;
                    o10 = null;
                    i5 = 0;
                    o5 = null;
                    i8 = 0;
                    o8 = null;
                    o3 = arg1;
                    o4 = arg2;
                    i7 = arg3;
                    iA0 = api.V7.Strings$y.a0(o3, o4, i5, i6, i7, i8, i9, o10);
                    if (iA0 < 0) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** N0(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String; */
    public static Object N0(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "missingDelimiterValue";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    i2 = arg2;
                    arg2 = api.V7.o.b0(o1, i2, i3, i4, i5, o6);
                    i0 = -1;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = arg2 + 1;
                    iA2 = ((api.java.lang.String) arg1).length();
                    arg3 = ((api.java.lang.String) arg1).substring(arg2, iA2);
                    arg1 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, arg1);
                case 3:
                    return arg3;
            }
        }
    }

    /** O(Ljava/lang/CharSequence;CZILjava/lang/Object;)Z */
    public static int O(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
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
                    iA0 = api.V7.Strings$y.M(arg1, arg2, arg3);
                    return iA0;
            }
        }
    }

    /** O0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object O0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "delimiter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "missingDelimiterValue";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o2 = arg2;
                    i0 = api.V7.o.c0(o1, o2, i3, i4, i5, o6);
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = ((api.java.lang.String) arg2).length();
                    i0 = i0 + iA1;
                    iA1 = ((api.java.lang.String) arg1).length();
                    arg3 = ((api.java.lang.String) arg1).substring(i0, iA1);
                    arg1 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, arg1);
                case 3:
                    return arg3;
            }
        }
    }

    /** P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z */
    public static int P(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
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
                    iA0 = api.V7.o.N(arg1, arg2, arg3);
                    return iA0;
            }
        }
    }

    /** P0(Ljava/lang/String;CLjava/lang/String;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object P0(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg1;
                case 2:
                    arg1 = api.V7.o.N0(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** Q(Ljava/lang/CharSequence;CZ)Z */
    public static int Q(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    i0 = api.V7.o.W(arg1);
                    iA0 = ((api.java.lang.CharSequence) arg1).charAt(i0);
                    iA0 = api.V7.Char.d(iA0, arg2, arg3);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** Q0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object Q0(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg1;
                case 2:
                    arg1 = api.V7.o.O0(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** R(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z */
    public static int R(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "suffix";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    if (arg3 != 0) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    arg3 = 2;
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    iA0 = api.V7.o.w(arg1, arg2, i1, arg3, o0);
                    return iA0;
                case 4:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = ((api.java.lang.CharSequence) arg2).length();
                    i3 = i0 - i1;
                    i5 = 0;
                    o5 = null;
                    i6 = ((api.java.lang.CharSequence) arg2).length();
                    o2 = arg1;
                    o4 = arg2;
                    i7 = arg3;
                    iA0 = api.V7.Strings$y.r0(o2, i3, o4, i5, i6, i7);
                    return iA0;
            }
        }
    }

    /** R0(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String; */
    public static Object R0(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "missingDelimiterValue";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    i2 = arg2;
                    arg2 = api.V7.o.g0(o1, i2, i3, i4, i5, o6);
                    i0 = -1;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = arg2 + 1;
                    iA2 = ((api.java.lang.String) arg1).length();
                    arg3 = ((api.java.lang.String) arg1).substring(arg2, iA2);
                    arg1 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, arg1);
                case 3:
                    return arg3;
            }
        }
    }

    /** S(Ljava/lang/CharSequence;CZILjava/lang/Object;)Z */
    public static int S(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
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
                    iA0 = api.V7.Strings$y.Q(arg1, arg2, arg3);
                    return iA0;
            }
        }
    }

    /** S0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object S0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "delimiter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "missingDelimiterValue";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o2 = arg2;
                    i0 = api.V7.o.h0(o1, o2, i3, i4, i5, o6);
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = ((api.java.lang.String) arg2).length();
                    i0 = i0 + iA1;
                    iA1 = ((api.java.lang.String) arg1).length();
                    arg3 = ((api.java.lang.String) arg1).substring(i0, iA1);
                    arg1 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, arg1);
                case 3:
                    return arg3;
            }
        }
    }

    /** T(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z */
    public static int T(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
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
                    iA0 = api.V7.Strings$y.R(arg1, arg2, arg3);
                    return iA0;
            }
        }
    }

    /** T0(Ljava/lang/String;CLjava/lang/String;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object T0(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg1;
                case 2:
                    arg1 = api.V7.o.R0(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** U(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lm6/n; */
    public static Object U(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null, o9 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg4 != 0) { block = 9; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) arg2).size();
                    i2 = 1;
                    if (i1 != i2) { block = 9; continue; }
                case 2:
                    arg2 = api.n6.q.L0(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = arg3;
                    if (arg5 != 0) { block = 4; continue; }
                case 3:
                    iA0 = api.V7.o.c0(o1, o2, i3, i4, i5, o6);
                    block = 5; continue;
                case 4:
                    iA0 = api.V7.o.h0(o1, o2, i3, i4, i5, o6);
                case 5:
                    if (iA0 >= 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    o0 = api.m6.Tuples$t.a(arg1, arg2);
                case 8:
                    return o0;
                case 9:
                    i1 = 0;
                    o1 = null;
                    if (arg5 != 0) { block = 11; continue; }
                case 10:
                    oA4 = api.H6.PrimitiveRanges$h.$allocate();
                    arg3 = api.H6.l.c(arg3, i1);
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    ((api.H6.PrimitiveRanges$h) oA4).$init(arg3, i1);
                    block = 12; continue;
                case 11:
                    arg5 = api.V7.o.W(arg1);
                    arg3 = api.H6.l.e(arg3, arg5);
                    oA4 = api.H6.l.m(arg3, i1);
                case 12:
                    arg3 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (arg3 == 0) { block = 26; continue; }
                case 13:
                    arg3 = ((api.H6.Progressions$f) oA4).getFirst();
                    i1 = ((api.H6.Progressions$f) oA4).getLast();
                    arg5 = ((api.H6.Progressions$f) oA4).getStep();
                    if (arg5 <= 0) { block = 15; continue; }
                case 14:
                    if (arg3 <= i1) { block = 17; continue; }
                case 15:
                    if (arg5 >= 0) { block = 39; continue; }
                case 16:
                    if (i1 > arg3) { block = 39; continue; }
                case 17:
                    o8 = ((api.java.lang.Iterable) arg2).iterator();
                case 18:
                    i2 = ((api.java.util.Iterator) o8).hasNext();
                    if (i2 == 0) { block = 21; continue; }
                case 19:
                    o9 = ((api.java.util.Iterator) o8).next();
                    o2 = o9;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o4 = arg1;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    i6 = ((api.java.lang.String) o2).length();
                    i3 = 0;
                    o3 = null;
                    i5 = arg3;
                    i7 = arg4;
                    i2 = api.V7.StringsJVM.z(o2, i3, o4, i5, i6, i7);
                    if (i2 == 0) { block = 18; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    o9 = o0;
                case 22:
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    if (o9 == null) { block = 24; continue; }
                case 23:
                    arg1 = api.java.lang.Integer.valueOf(arg3);
                    arg1 = api.m6.Tuples$t.a(arg1, o9);
                    return arg1;
                case 24:
                    if (arg3 == i1) { block = 39; continue; }
                case 25:
                    arg3 = arg3 + arg5;
                    block = 17; continue;
                case 26:
                    arg3 = ((api.H6.Progressions$f) oA4).getFirst();
                    i1 = ((api.H6.Progressions$f) oA4).getLast();
                    arg5 = ((api.H6.Progressions$f) oA4).getStep();
                    if (arg5 <= 0) { block = 28; continue; }
                case 27:
                    if (arg3 <= i1) { block = 30; continue; }
                case 28:
                    if (arg5 >= 0) { block = 39; continue; }
                case 29:
                    if (i1 > arg3) { block = 39; continue; }
                case 30:
                    o8 = ((api.java.lang.Iterable) arg2).iterator();
                case 31:
                    i2 = ((api.java.util.Iterator) o8).hasNext();
                    if (i2 == 0) { block = 34; continue; }
                case 32:
                    o9 = ((api.java.util.Iterator) o8).next();
                    o2 = o9;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 0;
                    o3 = null;
                    i6 = ((api.java.lang.String) o2).length();
                    o4 = arg1;
                    i5 = arg3;
                    i7 = arg4;
                    i2 = api.V7.Strings$y.r0(o2, i3, o4, i5, i6, i7);
                    if (i2 == 0) { block = 31; continue; }
                case 33:
                    block = 35; continue;
                case 34:
                    o9 = o0;
                case 35:
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    if (o9 == null) { block = 37; continue; }
                case 36:
                    arg1 = api.java.lang.Integer.valueOf(arg3);
                    arg1 = api.m6.Tuples$t.a(arg1, o9);
                    return arg1;
                case 37:
                    if (arg3 == i1) { block = 39; continue; }
                case 38:
                    arg3 = arg3 + arg5;
                    block = 30; continue;
                case 39:
                    return o0;
            }
        }
    }

    /** U0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object U0(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg1;
                case 2:
                    arg1 = api.V7.Strings$y.S0(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** V(Ljava/lang/CharSequence;)LH6/h; */
    public static Object getIndices(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.H6.PrimitiveRanges$h.$allocate();
        iA0 = ((api.java.lang.CharSequence) arg1).length();
        iA0 = iA0 + -1;
        i1 = 0;
        o1 = null;
        ((api.H6.PrimitiveRanges$h) o0).$init(i1, iA0);
        return o0;
    }

    /** V0(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String; */
    public static Object V0(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "missingDelimiterValue";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    i2 = arg2;
                    arg2 = api.V7.o.b0(o1, i2, i3, i4, i5, o6);
                    i0 = -1;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg3 = null;
                    arg3 = ((api.java.lang.String) arg1).substring(iA2, arg2);
                    arg1 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, arg1);
                case 3:
                    return arg3;
            }
        }
    }

    /** W(Ljava/lang/CharSequence;)I */
    public static int getLastIndex(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        iA0 = ((api.java.lang.CharSequence) arg1).length();
        iA0 = iA0 + -1;
        return iA0;
    }

    /** W0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object W0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "delimiter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "missingDelimiterValue";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o2 = arg2;
                    iA1 = api.V7.o.c0(o1, o2, i3, i4, i5, o6);
                    i0 = -1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg3 = null;
                    arg3 = ((api.java.lang.String) arg1).substring(iA2, iA1);
                    arg1 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, arg1);
                case 3:
                    return arg3;
            }
        }
    }

    /** X(Ljava/lang/CharSequence;CIZ)I */
    public static int X(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg4 != 0) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    iA0 = ((api.java.lang.String) arg1).indexOf(arg2, arg3);
                    block = 5; continue;
                case 4:
                    i0 = 1;
                    o0 = new char[i0];
                    i1 = 0;
                    o1 = null;
                    ((char[]) o0)[i1] = (char) arg2;
                    iA0 = api.V7.Strings$y.d0(arg1, o0, arg3, arg4);
                case 5:
                    return iA0;
            }
        }
    }

    /** X0(Ljava/lang/String;CLjava/lang/String;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object X0(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg1;
                case 2:
                    arg1 = api.V7.o.V0(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** Y(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I */
    public static int Y(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "string";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    if (arg4 != 0) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    iA0 = ((api.java.lang.String) arg1).indexOf(arg2, arg3);
                    block = 5; continue;
                case 4:
                    i3 = ((api.java.lang.CharSequence) arg1).length();
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = arg1;
                    o1 = arg2;
                    i2 = arg3;
                    i4 = arg4;
                    iA0 = api.V7.Strings$y.a0(o0, o1, i2, i3, i4, i5, i6, o7);
                case 5:
                    return iA0;
            }
        }
    }

    /** Y0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object Y0(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg1;
                case 2:
                    arg1 = api.V7.Strings$y.W0(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** Z(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I */
    public static int Z(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg6 != 0) { block = 2; continue; }
                case 1:
                    oA5 = api.H6.PrimitiveRanges$h.$allocate();
                    arg3 = api.H6.l.c(arg3, i0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    arg4 = api.H6.l.e(arg4, i0);
                    ((api.H6.PrimitiveRanges$h) oA5).$init(arg3, arg4);
                    block = 3; continue;
                case 2:
                    arg6 = api.V7.o.W(arg1);
                    arg3 = api.H6.l.e(arg3, arg6);
                    arg4 = api.H6.l.c(arg4, i0);
                    oA5 = api.H6.l.m(arg3, arg4);
                case 3:
                    arg3 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (arg3 == 0) { block = 13; continue; }
                case 4:
                    arg3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (arg3 == 0) { block = 13; continue; }
                case 5:
                    arg3 = ((api.H6.Progressions$f) oA5).getFirst();
                    arg4 = ((api.H6.Progressions$f) oA5).getLast();
                    arg6 = ((api.H6.Progressions$f) oA5).getStep();
                    if (arg6 <= 0) { block = 7; continue; }
                case 6:
                    if (arg3 <= arg4) { block = 9; continue; }
                case 7:
                    if (arg6 >= 0) { block = 21; continue; }
                case 8:
                    if (arg4 > arg3) { block = 21; continue; }
                case 9:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i4 = ((api.java.lang.CharSequence) arg2).length();
                    i1 = 0;
                    o1 = null;
                    i3 = arg3;
                    i5 = arg5;
                    i0 = api.V7.StringsJVM.z(o0, i1, o2, i3, i4, i5);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    return arg3;
                case 11:
                    if (arg3 == arg4) { block = 21; continue; }
                case 12:
                    arg3 = arg3 + arg6;
                    block = 9; continue;
                case 13:
                    arg3 = ((api.H6.Progressions$f) oA5).getFirst();
                    arg4 = ((api.H6.Progressions$f) oA5).getLast();
                    arg6 = ((api.H6.Progressions$f) oA5).getStep();
                    if (arg6 <= 0) { block = 15; continue; }
                case 14:
                    if (arg3 <= arg4) { block = 17; continue; }
                case 15:
                    if (arg6 >= 0) { block = 21; continue; }
                case 16:
                    if (arg4 > arg3) { block = 21; continue; }
                case 17:
                    i4 = ((api.java.lang.CharSequence) arg2).length();
                    i1 = 0;
                    o1 = null;
                    o0 = arg2;
                    o2 = arg1;
                    i3 = arg3;
                    i5 = arg5;
                    i0 = api.V7.Strings$y.r0(o0, i1, o2, i3, i4, i5);
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    return arg3;
                case 19:
                    if (arg3 == arg4) { block = 21; continue; }
                case 20:
                    arg3 = arg3 + arg6;
                    block = 17; continue;
                case 21:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** Z0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object Z0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "delimiter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "missingDelimiterValue";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o2 = arg2;
                    iA1 = api.V7.o.h0(o1, o2, i3, i4, i5, o6);
                    i0 = -1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg3 = null;
                    arg3 = ((api.java.lang.String) arg1).substring(iA2, iA1);
                    arg1 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, arg1);
                case 3:
                    return arg3;
            }
        }
    }

    /** a0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZILjava/lang/Object;)I */
    public static int a0(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, oA5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg7 = arg7 & 16;
                    if (arg7 == 0) { block = 2; continue; }
                case 1:
                    arg6 = 0;
                    oA5 = null;
                case 2:
                    i5 = arg6;
                    o0 = arg1;
                    o1 = arg2;
                    i2 = arg3;
                    i3 = arg4;
                    i4 = arg5;
                    iA0 = api.V7.Strings$y.Z(o0, o1, i2, i3, i4, i5);
                    return iA0;
            }
        }
    }

    /** a1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object a1(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg1;
                case 2:
                    arg1 = api.V7.o.Z0(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** b0(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I */
    public static int b0(Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = i0;
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = i0;
                case 4:
                    iA0 = api.V7.Strings$y.X(arg1, arg2, arg3, arg4);
                    return iA0;
            }
        }
    }

    /** b1(Ljava/lang/String;)Ljava/lang/Boolean; */
    public static Object b1(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "true";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Boolean.TRUE;
                    block = 5; continue;
                case 2:
                    o0 = "false";
                    iA0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.Boolean.FALSE;
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** c0(Ljava/lang/CharSequence;Ljava/lang/String;IZILjava/lang/Object;)I */
    public static int c0(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = i0;
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = i0;
                case 4:
                    iA0 = api.V7.Strings$y.Y(arg1, arg2, arg3, arg4);
                    return iA0;
            }
        }
    }

    /** c1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object c1(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 1;
                    i0 = i0 - i1;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 > i0) { block = 12; continue; }
                case 2:
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    i4 = i2;
                    block = 5; continue;
                case 4:
                    i4 = i0;
                case 5:
                    i4 = ((api.java.lang.CharSequence) arg1).charAt(i4);
                    i4 = api.V7.a.c(i4);
                    if (i3 != 0) { block = 9; continue; }
                case 6:
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    i3 = i1;
                    block = 1; continue;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    if (i4 != 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 12:
                    i0 = i0 + i1;
                    arg1 = ((api.java.lang.CharSequence) arg1).subSequence(i2, i0);
                    return arg1;
            }
        }
    }

    /** d0(Ljava/lang/CharSequence;[CIZ)I */
    public static int d0(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "chars";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    if (arg4 != 0) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.n6.i.g0(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    iA0 = ((api.java.lang.String) arg1).indexOf(iA1, arg3);
                    return iA0;
                case 4:
                    o0 = api.H6.PrimitiveRanges$h.$allocate();
                    i1 = 0;
                    o1 = null;
                    arg3 = api.H6.l.c(arg3, i1);
                    i2 = api.V7.o.W(arg1);
                    ((api.H6.PrimitiveRanges$h) o0).$init(arg3, i2);
                    oA2 = ((api.H6.Progressions$f) o0).e();
                case 5:
                    i0 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i0 == 0) { block = 11; continue; }
                case 6:
                    i0 = ((api.n6.PrimitiveIterators$I) oA2).nextInt();
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i0);
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    i4 = i1;
                case 7:
                    if (i4 >= i3) { block = 5; continue; }
                case 8:
                    i5 = ((char[]) arg2)[i4];
                    i5 = api.V7.Char.d(i5, i2, arg4);
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    return i0;
                case 10:
                    i4 = i4 + 1;
                    block = 7; continue;
                case 11:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** d1(Ljava/lang/String;[C)Ljava/lang/String; */
    public static Object d1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "chars";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 1;
                    i0 = i0 - i1;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 > i0) { block = 12; continue; }
                case 2:
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    i4 = i2;
                    block = 5; continue;
                case 4:
                    i4 = i0;
                case 5:
                    i4 = ((api.java.lang.CharSequence) arg1).charAt(i4);
                    i4 = api.n6.i.A(arg2, i4);
                    if (i3 != 0) { block = 9; continue; }
                case 6:
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    i3 = i1;
                    block = 1; continue;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    if (i4 != 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 12:
                    i0 = i0 + i1;
                    arg1 = ((api.java.lang.CharSequence) arg1).subSequence(i2, i0);
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** e0(Ljava/lang/CharSequence;CIZ)I */
    public static int e0(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg4 != 0) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    iA0 = ((api.java.lang.String) arg1).lastIndexOf(arg2, arg3);
                    block = 5; continue;
                case 4:
                    i0 = 1;
                    o0 = new char[i0];
                    i1 = 0;
                    o1 = null;
                    ((char[]) o0)[i1] = (char) arg2;
                    iA0 = api.V7.Strings$y.i0(arg1, o0, arg3, arg4);
                case 5:
                    return iA0;
            }
        }
    }

    /** e1(Ljava/lang/String;[C)Ljava/lang/String; */
    public static Object e1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "chars";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i0 = i0 + -1;
                    if (i0 < 0) { block = 6; continue; }
                case 1:
                    i1 = i0 + -1;
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i0);
                    i2 = api.n6.i.A(arg2, i2);
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    i0 = i0 + 1;
                    iA1 = 0;
                    arg2 = null;
                    arg1 = ((api.java.lang.CharSequence) arg1).subSequence(iA1, i0);
                    block = 7; continue;
                case 3:
                    if (i1 >= 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = i1;
                    block = 1; continue;
                case 6:
                    arg1 = "";
                case 7:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** f0(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I */
    public static int f0(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "string";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    if (arg4 != 0) { block = 4; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    iA0 = ((api.java.lang.String) arg1).lastIndexOf(arg2, arg3);
                    block = 5; continue;
                case 4:
                    i3 = 0;
                    o3 = null;
                    i5 = 1;
                    o0 = arg1;
                    o1 = arg2;
                    i2 = arg3;
                    i4 = arg4;
                    iA0 = api.V7.Strings$y.Z(o0, o1, i2, i3, i4, i5);
                case 5:
                    return iA0;
            }
        }
    }

    /** f1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object f1(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i2 = api.V7.a.c(i2);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    arg1 = ((api.java.lang.CharSequence) arg1).subSequence(i1, i0);
                    block = 6; continue;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = "";
                case 6:
                    return arg1;
            }
        }
    }

    /** g0(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I */
    public static int g0(Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int iA0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.V7.o.W(arg1);
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = 0;
                    oA3 = null;
                case 4:
                    iA0 = api.V7.Strings$y.e0(arg1, arg2, arg3, arg4);
                    return iA0;
            }
        }
    }

    /** g1(Ljava/lang/String;[C)Ljava/lang/String; */
    public static Object g1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "chars";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i2 = api.n6.i.A(arg2, i2);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.CharSequence) arg1).length();
                    arg1 = ((api.java.lang.CharSequence) arg1).subSequence(i1, iA1);
                    block = 6; continue;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = "";
                case 6:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** h0(Ljava/lang/CharSequence;Ljava/lang/String;IZILjava/lang/Object;)I */
    public static int h0(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int iA0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.V7.o.W(arg1);
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = 0;
                    oA3 = null;
                case 4:
                    iA0 = api.V7.Strings$y.f0(arg1, arg2, arg3, arg4);
                    return iA0;
            }
        }
    }

    /** i0(Ljava/lang/CharSequence;[CIZ)I */
    public static int i0(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "chars";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    if (arg4 != 0) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.n6.i.g0(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    iA0 = ((api.java.lang.String) arg1).lastIndexOf(iA1, arg3);
                    return iA0;
                case 4:
                    i0 = api.V7.o.W(arg1);
                    arg3 = api.H6.l.e(arg3, i0);
                case 5:
                    i0 = -1;
                    if (i0 >= arg3) { block = 12; continue; }
                case 6:
                    i0 = ((api.java.lang.CharSequence) arg1).charAt(arg3);
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i2 = 0;
                    o2 = null;
                case 7:
                    if (i2 >= i1) { block = 11; continue; }
                case 8:
                    i3 = ((char[]) arg2)[i2];
                    i3 = api.V7.Char.d(i3, i0, arg4);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    return arg3;
                case 10:
                    i2 = i2 + 1;
                    block = 7; continue;
                case 11:
                    arg3 = arg3 + -1;
                    block = 5; continue;
                case 12:
                    return i0;
            }
        }
    }

    /** j0(Ljava/lang/CharSequence;)LU7/h; */
    public static Object j0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "\n";
        o1 = "\r";
        o2 = "\r\n";
        o4 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
        i7 = 6;
        i8 = 0;
        o8 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o3 = arg1;
        arg1 = api.V7.Strings$y.F0(o3, o4, i5, i6, i7, o8);
        return arg1;
    }

    /** k0(Ljava/lang/CharSequence;)Ljava/util/List; */
    public static Object k0(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.V7.Strings$y.j0(arg1);
        arg1 = api.U7.k.E(arg1);
        return arg1;
    }

    /** l0(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence; */
    public static Object l0(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg2 < 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 > i0) { block = 3; continue; }
                case 2:
                    arg2 = 0;
                    oA1 = null;
                    arg3 = ((api.java.lang.CharSequence) arg1).length();
                    arg1 = ((api.java.lang.CharSequence) arg1).subSequence(arg2, arg3);
                    return arg1;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init(arg2);
                    o1 = api.H6.PrimitiveRanges$h.$allocate();
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    arg2 = arg2 - i2;
                    i2 = 1;
                    ((api.H6.PrimitiveRanges$h) o1).$init(i2, arg2);
                    oA1 = ((api.H6.Progressions$f) o1).e();
                case 4:
                    i1 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    ((api.n6.PrimitiveIterators$I) oA1).nextInt();
                    ((api.java.lang.StringBuilder) o0).append$2(arg3);
                    block = 4; continue;
                case 6:
                    ((api.java.lang.StringBuilder) o0).append$3(arg1);
                    return o0;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "Desired length ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg2);
                    oA1 = " is less than zero.";
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** m0(Ljava/lang/String;IC)Ljava/lang/String; */
    public static Object m0(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.V7.Strings$y.l0(arg1, arg2, arg3);
        arg1 = ((api.java.lang.Object) arg1).$toString();
        return arg1;
    }

    /** n0(Ljava/lang/CharSequence;[CIZI)LU7/h; */
    public static Object n0(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null;
        api.V7.Strings$y.y0(arg5);
        o0 = api.V7.Strings$e.$allocate();
        o1 = api.V7.Strings$a$y$a.$allocate();
        ((api.V7.Strings$a$y$a) o1).$init(arg2, arg4);
        ((api.V7.Strings$e) o0).$init(arg1, arg3, arg5, o1);
        return o0;
    }

    /** o0(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)LU7/h; */
    public static Object o0(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null;
        api.V7.Strings$y.y0(arg5);
        arg2 = api.n6.i.f(arg2);
        o0 = api.V7.Strings$e.$allocate();
        o1 = api.V7.Strings$b.$allocate();
        ((api.V7.Strings$b) o1).$init(arg2, arg4);
        ((api.V7.Strings$e) o0).$init(arg1, arg3, arg5, o1);
        return o0;
    }

    /** p0(Ljava/lang/CharSequence;[CIZIILjava/lang/Object;)LU7/h; */
    public static Object p0(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg3 = i0;
                case 2:
                    iA6 = arg6 & 4;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg4 = i0;
                case 4:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 6; continue; }
                case 5:
                    arg5 = i0;
                case 6:
                    arg1 = api.V7.Strings$y.n0(arg1, arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** q0(Ljava/lang/CharSequence;[Ljava/lang/String;IZIILjava/lang/Object;)LU7/h; */
    public static Object q0(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg3 = i0;
                case 2:
                    iA6 = arg6 & 4;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg4 = i0;
                case 4:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 6; continue; }
                case 5:
                    arg5 = i0;
                case 6:
                    arg1 = api.V7.Strings$y.o0(arg1, arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** r0(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z */
    public static int r0(Object arg1, int arg2, Object arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg4 < 0) { block = 11; continue; }
                case 1:
                    if (arg2 < 0) { block = 11; continue; }
                case 2:
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = i1 - arg5;
                    if (arg2 > i1) { block = 11; continue; }
                case 3:
                    i1 = ((api.java.lang.CharSequence) arg3).length();
                    i1 = i1 - arg5;
                    if (arg4 <= i1) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    i1 = i0;
                case 6:
                    if (i1 >= arg5) { block = 10; continue; }
                case 7:
                    i2 = arg2 + i1;
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i2);
                    i3 = arg4 + i1;
                    i3 = ((api.java.lang.CharSequence) arg3).charAt(i3);
                    i2 = api.V7.Char.d(i2, i3, arg6);
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    return i0;
                case 9:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 10:
                    iA0 = 1;
                    return iA0;
                case 11:
                    return i0;
            }
        }
    }

    /** s0(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String; */
    public static Object s0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "prefix";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i0 = api.V7.Strings$y.L0(arg1, arg2, i2, i0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.CharSequence) arg2).length();
                    arg1 = ((api.java.lang.String) arg1).substring(iA1);
                    arg2 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                case 2:
                    return arg1;
            }
        }
    }

    /** t0(Ljava/lang/CharSequence;II)Ljava/lang/CharSequence; */
    public static Object t0(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg3 < arg2) { block = 4; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    if (arg3 != arg2) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.lang.CharSequence) arg1).length();
                    arg1 = ((api.java.lang.CharSequence) arg1).subSequence(i0, arg2);
                    return arg1;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    i3 = arg3 - arg2;
                    i2 = i2 - i3;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1, i0, arg2);
                    oA1 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, oA1);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1, arg3, i0);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, oA1);
                    return o1;
                case 4:
                    arg1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "End index (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    oA2 = ") is less than start index (";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA1 = ").";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** u0(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String; */
    public static Object u0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "suffix";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i0 = api.V7.Strings$y.T(arg1, arg2, i2, i0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    iA1 = ((api.java.lang.CharSequence) arg2).length();
                    i0 = i0 - iA1;
                    arg1 = ((api.java.lang.String) arg1).substring(i2, i0);
                    arg2 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                case 2:
                    return arg1;
            }
        }
    }

    /** v0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object v0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "delimiter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "replacement";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "missingDelimiterValue";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o2 = arg2;
                    iA1 = api.V7.o.c0(o1, o2, i3, i4, i5, o6);
                    i0 = -1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA3 = 0;
                    arg4 = null;
                    arg1 = api.V7.Strings$y.x0(arg1, iA3, iA1, arg3);
                    arg4 = ((api.java.lang.Object) arg1).$toString();
                case 3:
                    return arg4;
            }
        }
    }

    /** w0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object w0(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = arg1;
                case 2:
                    arg1 = api.V7.Strings$y.v0(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** x0(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object x0(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "replacement";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    if (arg3 < arg2) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 0;
                    o1 = null;
                    ((api.java.lang.StringBuilder) o0).append$2(arg1, i1, arg2);
                    oA1 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, oA1);
                    ((api.java.lang.StringBuilder) o0).append$3(arg4);
                    iA3 = ((api.java.lang.CharSequence) arg1).length();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1, arg3, iA3);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, oA1);
                    return o0;
                case 2:
                    arg1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    o0 = "End index (";
                    ((api.java.lang.StringBuilder) arg4).append(o0);
                    ((api.java.lang.StringBuilder) arg4).append(arg3);
                    oA2 = ") is less than start index (";
                    ((api.java.lang.StringBuilder) arg4).append(oA2);
                    ((api.java.lang.StringBuilder) arg4).append(arg2);
                    oA1 = ").";
                    ((api.java.lang.StringBuilder) arg4).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) arg4).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** y0(I)V */
    public static void y0(int limit) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (limit < 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Limit must be non-negative, but was ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(limit);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA0 = ((api.java.lang.Object) oA0).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** z0(Ljava/lang/CharSequence;[CZI)Ljava/util/List; */
    public static Object z0(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "delimiters";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    iA1 = ((char[]) arg2)[i0];
                    arg2 = api.java.lang.String.valueOf(iA1);
                    arg1 = api.V7.Strings$y.B0(arg1, arg2, arg3, arg4);
                    return arg1;
                case 2:
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    o0 = arg1;
                    o1 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    arg2 = api.V7.Strings$y.p0(o0, o1, i2, i3, i4, i5, o6);
                    arg2 = api.U7.k.k(arg2);
                    oA2 = api.java.util.ArrayList.$allocate();
                    arg4 = 10;
                    arg4 = api.n6.q.x(arg2, arg4);
                    ((api.java.util.ArrayList) oA2).$init(arg4);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 3:
                    arg4 = ((api.java.util.Iterator) arg2).hasNext();
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    oA3 = ((api.java.util.Iterator) arg2).next();
                    oA3 = bridge.Runtime.cast(oA3, api.H6.PrimitiveRanges$h.class);
                    oA3 = api.V7.Strings$y.M0(arg1, oA3);
                    ((api.java.util.Collection) oA2).add(oA3);
                    block = 3; continue;
                case 5:
                    return oA2;
            }
        }
    }
}
