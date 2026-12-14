package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.Utils */
public final class Utils {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** clamp(I)I */
    public static int clamp(int arg1) throws Throwable {
        int i0 = 0;
        i0 = arg1 >> 31;
        i0 = ~i0;
        arg1 = arg1 & i0;
        arg1 = arg1 + -255;
        i0 = arg1 >> 31;
        arg1 = arg1 & i0;
        arg1 = arg1 + 255;
        return arg1;
    }

    /** log(Ljava/lang/String;)V */
    public static void log(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.Throwable.$allocate();
        ((api.java.lang.Throwable) o0).$init();
        o0 = ((api.java.lang.Throwable) o0).getStackTrace();
        i1 = 1;
        o0 = ((Object[]) o0)[i1];
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = ".(";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.java.lang.StackTraceElement) o0).getFileName();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ":";
        ((api.java.lang.StringBuilder) o1).append(o2);
        i2 = ((api.java.lang.StackTraceElement) o0).getLineNumber();
        ((api.java.lang.StringBuilder) o1).append(i2);
        o2 = ") ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o0 = ((api.java.lang.StackTraceElement) o0).getMethodName();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = api.java.lang.System.out;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = " ";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.java.io.PrintStream) o1).println(arg1);
        return;
    }

    /** log(Ljava/lang/String;Ljava/lang/String;)V */
    public static void log$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.System.out;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = " : ";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        ((api.java.lang.StringBuilder) o1).append(arg2);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.io.PrintStream) o0).println(arg1);
        return;
    }

    /** logStack(Ljava/lang/String;I)V */
    public static void logStack(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Throwable.$allocate();
                    ((api.java.lang.Throwable) o0).$init();
                    o0 = ((api.java.lang.Throwable) o0).getStackTrace();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 1;
                    i1 = i1 - i2;
                    arg2 = api.java.lang.Math.min(arg2, i1);
                    o1 = " ";
                    o3 = o1;
                case 1:
                    if (i2 > arg2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = ".(";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ((Object[]) o0)[i2];
                    o5 = ((api.java.lang.StackTraceElement) o5).getFileName();
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ":";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ((Object[]) o0)[i2];
                    i5 = ((api.java.lang.StackTraceElement) o5).getLineNumber();
                    ((api.java.lang.StringBuilder) o4).append(i5);
                    o5 = ") ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ((Object[]) o0)[i2];
                    o5 = ((api.java.lang.StackTraceElement) o5).getMethodName();
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    o5 = api.java.lang.System.out;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(arg1);
                    ((api.java.lang.StringBuilder) o6).append(o3);
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append(o3);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.java.io.PrintStream) o5).println(o4);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** loge(Ljava/lang/String;Ljava/lang/String;)V */
    public static void loge(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.System.err;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = " : ";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        ((api.java.lang.StringBuilder) o1).append(arg2);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.io.PrintStream) o0).println(arg1);
        return;
    }

    /** rgbaTocColor(FFFF)I */
    public static int rgbaTocColor(float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int i0 = 0;
        i0 = 0x437f0000;
        bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(i0));
        bits0 = (int) Float.intBitsToFloat(bits0);
        bits0 = api.androidx.constraintlayout.core.motion.utils.Utils.clamp(bits0);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
        bits1 = (int) Float.intBitsToFloat(bits1);
        bits1 = api.androidx.constraintlayout.core.motion.utils.Utils.clamp(bits1);
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
        bits2 = (int) Float.intBitsToFloat(bits2);
        bits2 = api.androidx.constraintlayout.core.motion.utils.Utils.clamp(bits2);
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i0));
        bits3 = (int) Float.intBitsToFloat(bits3);
        bits3 = api.androidx.constraintlayout.core.motion.utils.Utils.clamp(bits3);
        bits3 = bits3 << 24;
        bits0 = bits0 << 16;
        bits0 = bits0 | bits3;
        bits1 = bits1 << 8;
        bits0 = bits0 | bits1;
        bits0 = bits0 | bits2;
        return bits0;
    }

    /** socketSend(Ljava/lang/String;)V */
    public static void socketSend(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.net.Socket.$allocate();
                        o1 = "127.0.0.1";
                        i2 = 5327;
                        ((api.java.net.Socket) o0).$init(o1, i2);
                        o0 = ((api.java.net.Socket) o0).getOutputStream();
                        arg1 = ((api.java.lang.String) arg1).getBytes();
                        ((api.java.io.OutputStream) o0).write(arg1);
                        ((api.java.io.OutputStream) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                case 3:
                    return;
            }
        }
    }

    /** getInterpolatedColor([F)I */
    public static int getInterpolatedColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l5 = 0L;
        i0 = 0;
        o0 = null;
        i0 = Float.floatToRawIntBits(((float[]) arg1)[i0]);
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        l2 = 4601859982876761367L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2)));
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        i1 = 0x437f0000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
        i0 = (int) Float.intBitsToFloat(i0);
        i0 = api.androidx.constraintlayout.core.motion.utils.Utils.clamp(i0);
        i4 = 1;
        i4 = Float.floatToRawIntBits(((float[]) arg1)[i4]);
        l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
        l4 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l4), Double.longBitsToDouble(l2)));
        i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i1));
        i4 = (int) Float.intBitsToFloat(i4);
        i4 = api.androidx.constraintlayout.core.motion.utils.Utils.clamp(i4);
        i5 = 2;
        i5 = Float.floatToRawIntBits(((float[]) arg1)[i5]);
        l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
        l2 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l5), Double.longBitsToDouble(l2)));
        i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i1));
        i2 = (int) Float.intBitsToFloat(i2);
        i2 = api.androidx.constraintlayout.core.motion.utils.Utils.clamp(i2);
        i3 = 3;
        iA1 = Float.floatToRawIntBits(((float[]) arg1)[i3]);
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i1));
        iA1 = (int) Float.intBitsToFloat(iA1);
        iA1 = api.androidx.constraintlayout.core.motion.utils.Utils.clamp(iA1);
        iA1 = iA1 << 24;
        i0 = i0 << 16;
        iA1 = iA1 | i0;
        i0 = i4 << 8;
        iA1 = iA1 | i0;
        iA1 = iA1 | i2;
        return iA1;
    }
}
