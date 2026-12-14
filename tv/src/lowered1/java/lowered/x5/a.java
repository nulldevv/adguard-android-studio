package lowered.x5;

/** x5.a */
public final class a {
    /** [Lx5/b; */
    public Object[] a;
    public int b;
    public int c;
    public int d;

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = new api.x5.b[arg1];
                    ((api.x5.a) self).a = o0;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.x5.a) self).a;
                    o3 = api.x5.b.$allocate();
                    i4 = arg2 + 4;
                    i4 = i4 * 17;
                    i4 = i4 + 1;
                    ((api.x5.b) o3).$init(i4);
                    ((Object[]) o2)[i1] = o3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg2 = arg2 * 17;
                    ((api.x5.a) self).d = arg2;
                    ((api.x5.a) self).c = arg1;
                    arg1 = -1;
                    ((api.x5.a) self).b = arg1;
                    return;
            }
        }
    }

    /** a()Lx5/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.x5.a) self).a;
        i1 = ((api.x5.a) self).b;
        o0 = ((Object[]) o0)[i1];
        return o0;
    }

    /** b(II)[[B */
    public static Object b(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x5.a) self).c;
                    i0 = i0 * arg2;
                    i1 = ((api.x5.a) self).d;
                    i1 = i1 * arg1;
                    i2 = 2;
                    o2 = new int[i2];
                    i3 = 1;
                    ((int[]) o2)[i3] = i1;
                    i1 = 0;
                    o1 = null;
                    ((int[]) o2)[i1] = i0;
                    o0 = api.java.lang.Byte.TYPE;
                    o0 = api.java.lang.reflect.Array.newInstance(o0, o2);
                    o0 = bridge.Runtime.cast(o0, byte[][].class);
                    i2 = ((api.x5.a) self).c;
                    i2 = i2 * arg2;
                case 1:
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    i4 = i2 - i1;
                    i4 = i4 - i3;
                    o5 = ((api.x5.a) self).a;
                    i6 = i1 / arg2;
                    o5 = ((Object[]) o5)[i6];
                    o5 = ((api.x5.b) o5).b(arg1);
                    ((Object[]) o0)[i4] = o5;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.x5.a) self).b;
        i0 = i0 + 1;
        ((api.x5.a) self).b = i0;
        return;
    }
}
