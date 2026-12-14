package lowered.K0;

/** K0.b$a */
public final class b$a {
    /** LN0/k; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.K0.b$a) self).$init(o0, i1, o0);
        return;
    }

    /** <init>(LN0/k;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "defaultCachedPlusState";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.K0.b$a) self).a = arg1;
        return;
    }

    /** <init>(LN0/k;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.N0.k$t.e;
                case 2:
                    ((api.K0.b$a) self).$init(arg1);
                    return;
            }
        }
    }

    /** a()LN0/k; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K0.b$a) self).a;
        return o0;
    }
}
