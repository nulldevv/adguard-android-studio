package lowered.u9;

/** u9.n */
public final class n {
    /** [Lu9/n$a; */
    public Object[] a;
    public boolean b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = "verbosecompression";
        i0 = api.u9.n0.a(o0);
        ((api.u9.n) self).b = i0;
        i0 = 17;
        o0 = new api.u9.n$a[i0];
        ((api.u9.n) self).a = o0;
        return;
    }

    /** a(ILu9/j0;)V */
    public static void a(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16383;
                    if (arg1 <= i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.u9.j0) arg2).$hashCode();
                    i1 = 0x7fffffff;
                    i0 = i0 & i1;
                    i0 = i0 % 17;
                    o1 = api.u9.n$a.$allocate();
                    i2 = 0;
                    o2 = null;
                    ((api.u9.n$a) o1).$init(o2);
                    ((api.u9.n$a) o1).a = arg2;
                    ((api.u9.n$a) o1).b = arg1;
                    o2 = ((api.u9.n) self).a;
                    o3 = ((Object[]) o2)[i0];
                    ((api.u9.n$a) o1).c = o3;
                    ((Object[]) o2)[i0] = o1;
                    i0 = ((api.u9.n) self).b;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.System.err;
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = "Adding ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    ((api.java.lang.StringBuffer) o1).append$2(arg2);
                    arg2 = " at ";
                    ((api.java.lang.StringBuffer) o1).append(arg2);
                    ((api.java.lang.StringBuffer) o1).append$2(arg1);
                    oA1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.io.PrintStream) o0).println(oA1);
                case 4:
                    return;
            }
        }
    }

    /** b(Lu9/j0;)I */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u9.j0) arg1).$hashCode();
                    i1 = 0x7fffffff;
                    i0 = i0 & i1;
                    i0 = i0 % 17;
                    o1 = ((api.u9.n) self).a;
                    o0 = ((Object[]) o1)[i0];
                    i1 = -1;
                case 1:
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o2 = ((api.u9.n$a) o0).a;
                    i2 = ((api.u9.j0) o2).$equals(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.u9.n$a) o0).b;
                case 4:
                    o0 = ((api.u9.n$a) o0).c;
                    block = 1; continue;
                case 5:
                    i0 = ((api.u9.n) self).b;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.java.lang.System.err;
                    o2 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o2).$init();
                    o3 = "Looking for ";
                    ((api.java.lang.StringBuffer) o2).append(o3);
                    ((api.java.lang.StringBuffer) o2).append$2(arg1);
                    arg1 = ", found ";
                    ((api.java.lang.StringBuffer) o2).append(arg1);
                    ((api.java.lang.StringBuffer) o2).append$2(i1);
                    arg1 = ((api.java.lang.StringBuffer) o2).$toString();
                    ((api.java.io.PrintStream) o0).println(arg1);
                case 7:
                    return i1;
            }
        }
    }
}
