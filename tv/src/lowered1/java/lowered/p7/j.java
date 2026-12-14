package lowered.p7;

/** p7.j */
public final class j {

    /** a([Ljava/lang/String;)[B */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "strings";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i2];
                    i4 = ((api.java.lang.String) o4).length();
                    i3 = i3 + i4;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o0 = new byte[i3];
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i1;
                    i4 = i3;
                case 4:
                    if (i3 >= i2) { block = 9; continue; }
                case 5:
                    o5 = ((Object[]) arg1)[i3];
                    i6 = ((api.java.lang.String) o5).length();
                    i7 = i1;
                case 6:
                    if (i7 >= i6) { block = 8; continue; }
                case 7:
                    i8 = i4 + 1;
                    i9 = ((api.java.lang.String) o5).charAt(i7);
                    i9 = (byte) i9;
                    ((byte[]) o0)[i4] = (byte) i9;
                    i7 = i7 + 1;
                    i4 = i8;
                    block = 6; continue;
                case 8:
                    i3 = i3 + 1;
                    block = 4; continue;
                case 9:
                    return o0;
            }
        }
    }
}
