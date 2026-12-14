package lowered.S4;

/** S4.G */
public final class G {
    /** LS4/G; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.S4.G.$allocate();
        ((api.S4.G) o0).$init();
        api.S4.G.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LT4/c;F)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        arg1 = ((api.S4.G) self).b(arg1, Float.intBitsToFloat(bits2));
        return arg1;
    }

    /** b(LT4/c;F)LV4/d; */
    public static Object b(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T4.c) arg1).J();
                    o1 = api.T4.c$b.BEGIN_ARRAY;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    ((api.T4.c) arg1).i();
                case 5:
                    l1 = Double.doubleToRawLongBits(((api.T4.c) arg1).O());
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    l2 = Double.doubleToRawLongBits(((api.T4.c) arg1).O());
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                case 6:
                    i3 = ((api.T4.c) arg1).o();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    ((api.T4.c) arg1).w();
                    block = 6; continue;
                case 8:
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    ((api.T4.c) arg1).m();
                case 10:
                    arg1 = api.V4.d.$allocate();
                    i0 = 0x42c80000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits2));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(bits2));
                    ((api.V4.d) arg1).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    return arg1;
            }
        }
    }
}
