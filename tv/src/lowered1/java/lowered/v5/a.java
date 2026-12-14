package lowered.v5;

/** v5.a */
public final class a {
    /** [C */
    public static char[] d;
    /** [I */
    public static int[] e;
    /** [C */
    public static char[] f;
    /** Ljava/lang/StringBuilder; */
    public Object a;
    /** [I */
    public int[] b;
    public int c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "0123456789-$:/.+ABCD";
        o0 = ((api.java.lang.String) o0).toCharArray();
        api.v5.a.d = o0;
        i0 = 20;
        o0 = new int[i0];
        ((int[]) o0)[0] = 3;
        ((int[]) o0)[1] = 6;
        ((int[]) o0)[2] = 9;
        ((int[]) o0)[3] = 96;
        ((int[]) o0)[4] = 18;
        ((int[]) o0)[5] = 66;
        ((int[]) o0)[6] = 33;
        ((int[]) o0)[7] = 36;
        ((int[]) o0)[8] = 48;
        ((int[]) o0)[9] = 72;
        ((int[]) o0)[10] = 12;
        ((int[]) o0)[11] = 24;
        ((int[]) o0)[12] = 69;
        ((int[]) o0)[13] = 81;
        ((int[]) o0)[14] = 84;
        ((int[]) o0)[15] = 21;
        ((int[]) o0)[16] = 26;
        ((int[]) o0)[17] = 41;
        ((int[]) o0)[18] = 11;
        ((int[]) o0)[19] = 14;
        api.v5.a.e = o0;
        i0 = 4;
        o0 = new char[i0];
        ((char[]) o0)[0] = (char) 65;
        ((char[]) o0)[1] = (char) 66;
        ((char[]) o0)[2] = (char) 67;
        ((char[]) o0)[3] = (char) 68;
        api.v5.a.f = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.v5.n) self).$init();
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 20;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        ((api.v5.a) self).a = o0;
        i0 = 80;
        o0 = new int[i0];
        ((api.v5.a) self).b = o0;
        i0 = 0;
        o0 = null;
        ((api.v5.a) self).c = i0;
        return;
    }

    /** a([CC)Z */
    public static int a(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i0;
                case 2:
                    if (i2 >= i1) { block = 6; continue; }
                case 3:
                    i3 = ((char[]) arg1)[i2];
                    if (i3 != arg2) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    return iA0;
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    return i0;
            }
        }
    }
}
