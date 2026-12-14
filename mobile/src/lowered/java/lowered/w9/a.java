package lowered.w9;

/** w9.a */
public final class a {

    /** a([B)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    i2 = ((byte[]) arg1)[i1];
                    i2 = i2 & 255;
                    i2 = (short) i2;
                    i3 = i2 >> 4;
                    i3 = (byte) i3;
                    i2 = i2 & 15;
                    i2 = (byte) i2;
                    o4 = "0123456789ABCDEF";
                    i3 = ((api.java.lang.String) o4).charAt(i3);
                    ((api.java.io.ByteArrayOutputStream) o0).write(i3);
                    i2 = ((api.java.lang.String) o4).charAt(i2);
                    ((api.java.io.ByteArrayOutputStream) o0).write(i2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = api.java.lang.String.$allocate();
                    o0 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    ((api.java.lang.String) arg1).$init$3(o0);
                    return arg1;
            }
        }
    }
}
