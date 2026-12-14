package lowered.W5;

/** W5.B */
public final class B {
    /** LW5/B; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.W5.B.$allocate();
        ((api.W5.B) o0).$init();
        api.W5.B.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LX5/c;F)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        arg1 = ((api.W5.B) self).b(arg1, Float.intBitsToFloat(bits2));
        return arg1;
    }

    /** b(LX5/c;F)Landroid/graphics/PointF; */
    public static Object b(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA2 = null;
        int i1 = 0, i2 = 0;
        long l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X5.c) arg1).K();
                    o1 = api.X5.c$b.BEGIN_ARRAY;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = api.W5.s.e(arg1, Float.intBitsToFloat(bits2));
                    return arg1;
                case 2:
                    o1 = api.X5.c$b.BEGIN_OBJECT;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    arg1 = api.W5.s.e(arg1, Float.intBitsToFloat(bits2));
                    return arg1;
                case 4:
                    o1 = api.X5.c$b.NUMBER;
                    if (o0 != o1) { block = 9; continue; }
                case 5:
                    o0 = api.android.graphics.PointF.$allocate();
                    l1 = Double.doubleToRawLongBits(((api.X5.c) arg1).O());
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits2));
                    l2 = Double.doubleToRawLongBits(((api.X5.c) arg1).O());
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(bits2));
                    ((api.android.graphics.PointF) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                case 6:
                    bits2 = ((api.X5.c) arg1).p();
                    if (bits2 == 0) { block = 8; continue; }
                case 7:
                    ((api.X5.c) arg1).x();
                    block = 6; continue;
                case 8:
                    return o0;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o1 = "Cannot convert json to point. Next token is ";
                    ((api.java.lang.StringBuilder) oA2).append(o1);
                    ((api.java.lang.StringBuilder) oA2).append$2(o0);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }
}
