package lowered.N1;

/** N1.t */
public final class t {

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "threadName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.N1.t$a.e;
        ((api.s4.a) self).$init(arg1, o0);
        return;
    }

    /** L()V */
    public static void L(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W3.f.a;
                    o1 = api.G2.c.a(self);
                    o0 = ((api.W3.f) o0).g(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.m3.s) o0).c();
                case 2:
                    return;
            }
        }
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.W3.f.a;
        o1 = api.G2.c.a(self);
        ((api.W3.f) o0).g(o1);
        return;
    }
}
