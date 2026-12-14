package lowered.C1;

/** C1.g */
public final class g {

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "threadName";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.C1.g$a.e;
        ((api.v3.a) self).$init(arg1, o0);
        return;
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z2.f.a;
                    o1 = api.V1.a.a(self);
                    o0 = ((api.Z2.f) o0).g(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.r) o0).c();
                case 2:
                    return;
            }
        }
    }

    /** E()V */
    public static void E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Z2.f.a;
        o1 = api.V1.a.a(self);
        ((api.Z2.f) o0).g(o1);
        return;
    }
}
