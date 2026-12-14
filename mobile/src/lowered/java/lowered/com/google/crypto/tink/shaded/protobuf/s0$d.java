package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.s0$d */
public final class s0$d {

    /** <init>(Lsun/misc/Unsafe;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).$init(arg1);
        return;
    }

    /** c(Ljava/lang/Object;J)Z */
    public static int c(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        iA1 = ((api.sun.misc.Unsafe) o0).getBoolean(arg1, arg2);
        return iA1;
    }

    /** d(Ljava/lang/Object;J)B */
    public static int d(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        iA1 = ((api.sun.misc.Unsafe) o0).getByte(arg1, arg2);
        return iA1;
    }

    /** e(Ljava/lang/Object;J)D */
    public static double e(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        long lA1 = 0L;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        lA1 = Double.doubleToRawLongBits(((api.sun.misc.Unsafe) o0).getDouble(arg1, arg2));
        return Double.longBitsToDouble(lA1);
    }

    /** f(Ljava/lang/Object;J)F */
    public static float f(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        iA1 = Float.floatToRawIntBits(((api.sun.misc.Unsafe) o0).getFloat(arg1, arg2));
        return Float.intBitsToFloat(iA1);
    }

    /** k(Ljava/lang/Object;JZ)V */
    public static void k(Object self, Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        ((api.sun.misc.Unsafe) o0).putBoolean(arg1, arg2, arg3);
        return;
    }

    /** l(Ljava/lang/Object;JB)V */
    public static void l(Object self, Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        ((api.sun.misc.Unsafe) o0).putByte(arg1, arg2, arg3);
        return;
    }

    /** m(Ljava/lang/Object;JD)V */
    public static void m(Object self, Object arg1, long arg2, double arg3) throws Throwable {
        long bits3 = Double.doubleToRawLongBits(arg3);
        Object o0 = null, o1 = null;
        long l2 = 0L, l4 = 0L;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        o1 = arg1;
        l2 = arg2;
        l4 = bits3;
        ((api.sun.misc.Unsafe) o0).putDouble(o1, l2, Double.longBitsToDouble(l4));
        return;
    }

    /** n(Ljava/lang/Object;JF)V */
    public static void n(Object self, Object arg1, long arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
        ((api.sun.misc.Unsafe) o0).putFloat(arg1, arg2, Float.intBitsToFloat(bits3));
        return;
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Object.class;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).$parent$r();
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    try {
                        o1 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
                        o1 = ((api.java.lang.Object) o1).$getClass();
                        o3 = "getByte";
                        o4 = api.java.lang.Long.TYPE;
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o4};
                        ((api.java.lang.Class) o1).getMethod(o3, o5);
                        o3 = "putByte";
                        o5 = api.java.lang.Byte.TYPE;
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o4, (api.java.lang.Class) o5};
                        ((api.java.lang.Class) o1).getMethod(o3, o5);
                        o3 = "getBoolean";
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o4};
                        ((api.java.lang.Class) o1).getMethod(o3, o5);
                        o3 = "putBoolean";
                        o5 = api.java.lang.Boolean.TYPE;
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o4, (api.java.lang.Class) o5};
                        ((api.java.lang.Class) o1).getMethod(o3, o5);
                        o3 = "getFloat";
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o4};
                        ((api.java.lang.Class) o1).getMethod(o3, o5);
                        o3 = "putFloat";
                        o5 = api.java.lang.Float.TYPE;
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o4, (api.java.lang.Class) o5};
                        ((api.java.lang.Class) o1).getMethod(o3, o5);
                        o3 = "getDouble";
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o4};
                        ((api.java.lang.Class) o1).getMethod(o3, o5);
                        o3 = "putDouble";
                        o5 = api.java.lang.Double.TYPE;
                        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o4, (api.java.lang.Class) o5};
                        ((api.java.lang.Class) o1).getMethod(o3, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    o0 = caughtError;
                    api.com.google.crypto.tink.shaded.protobuf.s0.a(o0);
                    return i2;
            }
        }
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Object.class;
                    o1 = "copyMemory";
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).$parent$s();
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    return i3;
                case 2:
                    try {
                        o2 = ((api.com.google.crypto.tink.shaded.protobuf.s0$e) self).a;
                        o2 = ((api.java.lang.Object) o2).$getClass();
                        o4 = "getByte";
                        o5 = api.java.lang.Long.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o5};
                        ((api.java.lang.Class) o2).getMethod(o4, o6);
                        o4 = "putByte";
                        o6 = api.java.lang.Byte.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o5, (api.java.lang.Class) o6};
                        ((api.java.lang.Class) o2).getMethod(o4, o6);
                        o4 = "getInt";
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o5};
                        ((api.java.lang.Class) o2).getMethod(o4, o6);
                        o4 = "putInt";
                        o6 = api.java.lang.Integer.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o5, (api.java.lang.Class) o6};
                        ((api.java.lang.Class) o2).getMethod(o4, o6);
                        o4 = "getLong";
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o5};
                        ((api.java.lang.Class) o2).getMethod(o4, o6);
                        o4 = "putLong";
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o5, (api.java.lang.Class) o5};
                        ((api.java.lang.Class) o2).getMethod(o4, o6);
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o5, (api.java.lang.Class) o5, (api.java.lang.Class) o5};
                        ((api.java.lang.Class) o2).getMethod(o1, o4);
                        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o5, (api.java.lang.Class) o0, (api.java.lang.Class) o5, (api.java.lang.Class) o5};
                        ((api.java.lang.Class) o2).getMethod(o1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    o0 = caughtError;
                    api.com.google.crypto.tink.shaded.protobuf.s0.a(o0);
                    return i3;
            }
        }
    }
}
