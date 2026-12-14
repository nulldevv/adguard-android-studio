package lowered.x5;

/** x5.b */
public final class b {
    /** [B */
    public byte[] a;
    public int b;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.java.lang.Object) self).$init();
        oA1 = new byte[arg1];
        ((api.x5.b) self).a = oA1;
        arg1 = 0;
        oA1 = null;
        ((api.x5.b) self).b = arg1;
        return;
    }

    /** a(ZI)V */
    public static void a(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= arg2) { block = 3; continue; }
                case 2:
                    i1 = ((api.x5.b) self).b;
                    i2 = i1 + 1;
                    ((api.x5.b) self).b = i2;
                    ((api.x5.b) self).c(i1, arg1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** b(I)[B */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x5.b) self).a;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 * arg1;
                    o1 = new byte[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.x5.b) self).a;
                    i4 = i2 / arg1;
                    i3 = ((byte[]) o3)[i4];
                    ((byte[]) o1)[i2] = (byte) i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** c(IZ)V */
    public static void c(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.x5.b) self).a;
        arg2 = (byte) arg2;
        ((byte[]) o0)[arg1] = (byte) arg2;
        return;
    }
}
