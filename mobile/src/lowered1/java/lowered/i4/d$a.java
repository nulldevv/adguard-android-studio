package lowered.i4;

/** i4.d$a */
public final class d$a {
    public double a;

    /** a()D */
    public static double a(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.i4.d$a) self).a);
        return Double.longBitsToDouble(l0);
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.i4.d$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.i4.d$a.class);
                    l3 = Double.doubleToRawLongBits(((api.i4.d$a) self).a);
                    l5 = Double.doubleToRawLongBits(((api.i4.d$a) arg1).a);
                    iA1 = api.java.lang.Double.compare(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5));
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.i4.d$a) self).a);
        i0 = api.java.lang.Double.$hashCode(Double.longBitsToDouble(l0));
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.i4.d$a) self).a);
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Double(value=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(Double.longBitsToDouble(l0));
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
