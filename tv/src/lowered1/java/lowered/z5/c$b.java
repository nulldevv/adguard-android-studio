package lowered.z5;

/** z5.c$b */
public final class c$b {
    public int a;
    /** [Lz5/c$a; */
    public Object[] b;

    /** <init>(I[Lz5/c$a;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.z5.c$b) self).a = arg1;
        ((api.z5.c$b) self).b = arg2;
        return;
    }

    /** a()[Lz5/c$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z5.c$b) self).b;
        return o0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.z5.c$b) self).a;
        return i0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z5.c$b) self).b;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    i4 = ((api.z5.c$a) o4).a();
                    i3 = i3 + i4;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return i3;
            }
        }
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.z5.c$b) self).a;
        i1 = ((api.z5.c$b) self).c();
        i0 = i0 * i1;
        return i0;
    }
}
