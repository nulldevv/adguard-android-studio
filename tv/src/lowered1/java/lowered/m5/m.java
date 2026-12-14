package lowered.m5;

/** m5.m */
public final class m {

    /** a(Ljava/lang/String;)[B */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i0 = i0 % 2;
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    i0 = i0 / 2;
                    o1 = new byte[i0];
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i0) { block = 7; continue; }
                case 3:
                    i3 = i2 * 2;
                    i4 = ((api.java.lang.String) arg1).charAt(i3);
                    i5 = 16;
                    i4 = api.java.lang.Character.digit(i4, i5);
                    i3 = i3 + 1;
                    i3 = ((api.java.lang.String) arg1).charAt(i3);
                    i3 = api.java.lang.Character.digit(i3, i5);
                    i5 = -1;
                    if (i4 == i5) { block = 6; continue; }
                case 4:
                    if (i3 == i5) { block = 6; continue; }
                case 5:
                    i4 = i4 * 16;
                    i4 = i4 + i3;
                    i3 = (byte) i4;
                    ((byte[]) o1)[i2] = (byte) i3;
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "input is not hexadecimal";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    return o1;
                case 8:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Expected a string of even length";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b([B)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 * 2;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    i3 = ((byte[]) arg1)[i2];
                    i3 = i3 & 255;
                    i4 = i3 / 16;
                    o5 = "0123456789abcdef";
                    i4 = ((api.java.lang.String) o5).charAt(i4);
                    ((api.java.lang.StringBuilder) o0).append$2(i4);
                    i3 = i3 % 16;
                    i3 = ((api.java.lang.String) o5).charAt(i3);
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }
}
