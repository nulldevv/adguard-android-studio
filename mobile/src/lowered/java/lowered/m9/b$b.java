package lowered.m9;

/** m9.b$b */
public final class b$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.m9.b) self).$init();
        return;
    }

    /** <init>(Ljava/util/Collection;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.m9.b) self).$init();
                    i0 = ((api.m9.b) self).b;
                    i1 = 1;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.m9.b) self).a;
                    o1 = api.m9.b$a.$allocate();
                    ((api.m9.b$a) o1).$init(arg1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.m9.b) self).a;
                    ((api.java.util.ArrayList) o0).addAll(arg1);
                case 3:
                    ((api.m9.b) self).d();
                    return;
            }
        }
    }

    /** <init>([Lm9/d;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        arg1 = api.java.util.Arrays.asList(arg1);
        ((api.m9.b$b) self).$init(arg1);
        return;
    }

    /** a(Ll9/h;Ll9/h;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.m9.b) self).b;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.m9.b) self).a;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.m9.d.class);
                    i2 = ((api.m9.d) o2).a(arg1, arg2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** e(Lm9/d;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.m9.b) self).a;
        ((api.java.util.ArrayList) o0).add(arg1);
        ((api.m9.b) self).d();
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.m9.b) self).a;
        o1 = ", ";
        o0 = api.k9.c.j(o0, o1);
        return o0;
    }
}
