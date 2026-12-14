package lowered.W5;

/** W5.G */
public final class G {
    /** LW5/G; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.W5.G.$allocate();
        ((api.W5.G) o0).$init();
        api.W5.G.a = o0;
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
        arg1 = ((api.W5.G) self).b(arg1, Float.intBitsToFloat(bits2));
        return arg1;
    }

    /** b(LX5/c;F)LZ5/d; */
    public static Object b(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X5.c) arg1).K();
                    o1 = api.X5.c$b.BEGIN_ARRAY;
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
                    ((api.X5.c) arg1).i();
                case 5:
                    l1 = Double.doubleToRawLongBits(((api.X5.c) arg1).O());
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    l2 = Double.doubleToRawLongBits(((api.X5.c) arg1).O());
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                case 6:
                    i3 = ((api.X5.c) arg1).p();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    ((api.X5.c) arg1).x();
                    block = 6; continue;
                case 8:
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    ((api.X5.c) arg1).n();
                case 10:
                    arg1 = api.Z5.d.$allocate();
                    i0 = 0x42c80000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits2));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(bits2));
                    ((api.Z5.d) arg1).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    return arg1;
            }
        }
    }
}
