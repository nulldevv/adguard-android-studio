package lowered.i7;

/** i7.k */
public final class k {
    /** Li7/q; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 3;
        ((api.i7.k) self).$init(o0, o0, i1, o0);
        return;
    }

    /** <init>(Li7/q;Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "parametersInfo";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.i7.k) self).a = arg1;
        ((api.i7.k) self).b = arg2;
        return;
    }

    /** <init>(Li7/q;Ljava/util/List;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg3 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.n6.q.m();
                case 4:
                    ((api.i7.k) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i7.k) self).b;
        return o0;
    }

    /** b()Li7/q; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i7.k) self).a;
        return o0;
    }
}
