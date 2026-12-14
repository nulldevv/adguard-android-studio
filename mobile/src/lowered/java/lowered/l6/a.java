package lowered.l6;

/** l6.a */
public final class a {

    /** a([B)[B */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 16;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Arrays.copyOf$4(arg1, i1);
                    iA0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = -128;
                    ((byte[]) o0)[iA0] = (byte) i1;
                    return o0;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "x must be smaller than a block.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b([B)[B */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 16;
                    if (i0 != i1) { block = 7; continue; }
                case 1:
                    o0 = new byte[i1];
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 2:
                    i4 = 15;
                    if (i3 >= i1) { block = 6; continue; }
                case 3:
                    i5 = ((byte[]) arg1)[i3];
                    i5 = i5 << 1;
                    i5 = i5 & 254;
                    i5 = (byte) i5;
                    ((byte[]) o0)[i3] = (byte) i5;
                    if (i3 >= i4) { block = 5; continue; }
                case 4:
                    i4 = i3 + 1;
                    i4 = ((byte[]) arg1)[i4];
                    i4 = i4 >> 7;
                    i4 = i4 & 1;
                    i4 = (byte) i4;
                    i4 = i4 | i5;
                    i4 = (byte) i4;
                    ((byte[]) o0)[i3] = (byte) i4;
                case 5:
                    i3 = i3 + 1;
                    block = 2; continue;
                case 6:
                    i1 = ((byte[]) o0)[i4];
                    iA0 = ((byte[]) arg1)[i2];
                    iA0 = iA0 >> 7;
                    iA0 = iA0 & 135;
                    iA0 = (byte) iA0;
                    iA0 = iA0 ^ i1;
                    iA0 = (byte) iA0;
                    ((byte[]) o0)[i4] = (byte) iA0;
                    return o0;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "value must be a block.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
