package lowered.P4;

/** P4.d */
public final class d {
    /** [F */
    public float[] a;
    /** [I */
    public int[] b;

    /** <init>([F[I)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.P4.d) self).a = arg1;
        ((api.P4.d) self).b = arg2;
        return;
    }

    /** a()[I */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P4.d) self).b;
        return o0;
    }

    /** b()[F */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P4.d) self).a;
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.P4.d) self).b;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** d(LP4/d;LP4/d;F)V */
    public static void d(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P4.d) arg1).b;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o1 = ((api.P4.d) arg2).b;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 != i1) { block = 5; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = ((api.P4.d) arg1).b;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.P4.d) self).a;
                    o2 = ((api.P4.d) arg1).a;
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i0]);
                    o3 = ((api.P4.d) arg2).a;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i0]);
                    i2 = Float.floatToRawIntBits(api.U4.g.i(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(bits3)));
                    ((float[]) o1)[i0] = Float.intBitsToFloat(i2);
                    o1 = ((api.P4.d) self).b;
                    o2 = ((api.P4.d) arg1).b;
                    i2 = ((int[]) o2)[i0];
                    o3 = ((api.P4.d) arg2).b;
                    i3 = ((int[]) o3)[i0];
                    i2 = api.U4.b.c(Float.intBitsToFloat(bits3), i2, i3);
                    ((int[]) o1)[i0] = i2;
                    i0 = i0 + 1;
                    block = 2; continue;
                case 4:
                    return;
                case 5:
                    oA3 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot interpolate between gradients. Lengths vary (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.P4.d) arg1).b;
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    arg1 = " vs ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.P4.d) arg2).b;
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA3).$init(arg1);
                    throw (Throwable) oA3;
            }
        }
    }
}
