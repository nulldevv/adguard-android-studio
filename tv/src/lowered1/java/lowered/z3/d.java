package lowered.z3;

/** z3.d */
public final class d {
    /** Lz3/d$a; */
    public static Object c;
    /** LF2/n; */
    public static Object d;
    /** Lp2/K; */
    public Object a;
    /** Ljava/util/Set; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.z3.d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.z3.d$a) o0).$init(o1);
        api.z3.d.c = o0;
        o0 = api.F2.q.a;
        o1 = api.z3.d.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.z3.d.d = o0;
        return;
    }

    /** <init>(Lp2/K;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.z3.d) self).a = arg1;
        arg1 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) arg1).$init();
        ((api.z3.d) self).b = arg1;
        return;
    }

    /** <init>(Lp2/M;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "dialog-guard";
        arg1 = ((api.p2.M) arg1).b(o0);
        ((api.z3.d) self).$init(arg1);
        return;
    }

    /** a(Lz3/d;)Ljava/util/Set; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.z3.d) arg1).b;
        return arg1;
    }

    /** b(Ljava/lang/Integer;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.z3.d) self).a;
                    o1 = api.z3.d$b.$allocate();
                    ((api.z3.d$b) o1).$init(self, arg1);
                    ((api.p2.O) o0).a(o1);
                    return;
            }
        }
    }

    /** c(Ljava/lang/Integer;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    o0 = ((api.z3.d) self).a;
                    o1 = api.z3.d$c.$allocate();
                    ((api.z3.d$c) o1).$init(self, arg1);
                    o0 = api.p2.E.a(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o1 = api.z3.d.d;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Dialog launch already active for view ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = ", skipping duplicate";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o1).warn(arg1);
                case 4:
                    return i0;
            }
        }
    }
}
