package lowered.y4;

/** y4.e */
public final class e {
    /** Ly4/e$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** Lm3/L; */
    public Object a;
    /** Ljava/util/Set; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.y4.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.y4.e$a) o0).$init(o1);
        api.y4.e.c = o0;
        o0 = api.C3.q.a;
        o1 = api.y4.e.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.y4.e.d = o0;
        return;
    }

    /** <init>(Lm3/L;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.y4.e) self).a = arg1;
        arg1 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) arg1).$init();
        ((api.y4.e) self).b = arg1;
        return;
    }

    /** <init>(Lm3/N;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "dialog-guard";
        arg1 = ((api.m3.N) arg1).b(o0);
        ((api.y4.e) self).$init(arg1);
        return;
    }

    /** a(Ly4/e;)Ljava/util/Set; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.y4.e) arg1).b;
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
                    o0 = ((api.y4.e) self).a;
                    o1 = api.y4.e$b.$allocate();
                    ((api.y4.e$b) o1).$init(self, arg1);
                    ((api.m3.P) o0).d(o1);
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
                    o0 = ((api.y4.e) self).a;
                    o1 = api.y4.e$c.$allocate();
                    ((api.y4.e$c) o1).$init(self, arg1);
                    o0 = api.m3.F.a(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o1 = api.y4.e.d;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Dialog launch already active for view ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = ", skipping duplicate";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).warn(arg1);
                case 4:
                    return i0;
            }
        }
    }
}
