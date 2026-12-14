package lowered.j6;

/** j6.e */
public final class e {
    /** Lj6/o; */
    public Object a;

    /** <init>(Lj6/o;Lb6/y;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.b6.g) self).$init();
        api.j6.e.a(arg1, arg2);
        ((api.j6.e) self).a = arg1;
        return;
    }

    /** a(Lj6/o;Lb6/y;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j6.e$a.b;
                    arg1 = ((api.j6.o) arg1).d();
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 3; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 == i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    api.b6.y.b(arg2);
                case 4:
                    return;
            }
        }
    }
}
