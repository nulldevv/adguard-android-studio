package lowered.S4;

/** S4.g */
public final class g {
    /** LS4/g; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.S4.g.$allocate();
        ((api.S4.g) o0).$init();
        api.S4.g.a = o0;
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
        arg1 = ((api.S4.g) self).b(arg1, Float.intBitsToFloat(bits2));
        return arg1;
    }

    /** b(LT4/c;F)Ljava/lang/Integer; */
    public static Object b(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o6 = null, o7 = null, oA2 = null;
        int i0 = 0, i1 = 0, i8 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.T4.c) arg1).J();
                    o0 = api.T4.c$b.BEGIN_ARRAY;
                    if (oA2 != o0) { block = 2; continue; }
                case 1:
                    bits2 = 1;
                    block = 3; continue;
                case 2:
                    bits2 = 0;
                    oA2 = null;
                case 3:
                    if (bits2 == 0) { block = 5; continue; }
                case 4:
                    ((api.T4.c) arg1).i();
                case 5:
                    l0 = Double.doubleToRawLongBits(((api.T4.c) arg1).O());
                    l2 = Double.doubleToRawLongBits(((api.T4.c) arg1).O());
                    l4 = Double.doubleToRawLongBits(((api.T4.c) arg1).O());
                    o6 = ((api.T4.c) arg1).J();
                    o7 = api.T4.c$b.NUMBER;
                    l8 = 4607182418800017408L;
                    if (o6 != o7) { block = 7; continue; }
                case 6:
                    l6 = Double.doubleToRawLongBits(((api.T4.c) arg1).O());
                    block = 8; continue;
                case 7:
                    l6 = l8;
                case 8:
                    if (bits2 == 0) { block = 10; continue; }
                case 9:
                    ((api.T4.c) arg1).m();
                case 10:
                    iA1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(l8));
                    if (iA1 > 0) { block = 15; continue; }
                case 11:
                    iA1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l2), Double.longBitsToDouble(l8));
                    if (iA1 > 0) { block = 15; continue; }
                case 12:
                    iA1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l4), Double.longBitsToDouble(l8));
                    if (iA1 > 0) { block = 15; continue; }
                case 13:
                    lA1 = 4643176031446892544L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(lA1));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(lA1));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(lA1));
                    i8 = bridge.Runtime.cmpg(Double.longBitsToDouble(l6), Double.longBitsToDouble(l8));
                    if (i8 > 0) { block = 15; continue; }
                case 14:
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(lA1));
                case 15:
                    iA1 = (int) Double.longBitsToDouble(l6);
                    bits2 = (int) Double.longBitsToDouble(l0);
                    i0 = (int) Double.longBitsToDouble(l2);
                    i1 = (int) Double.longBitsToDouble(l4);
                    iA1 = api.android.graphics.Color.argb(iA1, bits2, i0, i1);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
            }
        }
    }
}
