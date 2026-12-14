package lowered.d3;

/** d3.b */
public final class b {
    /** Ljava/util/List; */
    public Object e;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.d3.b) self).$init(o0, i1, o0);
        return;
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "items";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.d3.b) self).e = arg1;
        return;
    }

    /** <init>(Ljava/util/List;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                case 2:
                    ((api.d3.b) self).$init(arg1);
                    return;
            }
        }
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.d3.b) self).e;
        ((api.f3.b) arg1).j(o0);
        return;
    }
}
