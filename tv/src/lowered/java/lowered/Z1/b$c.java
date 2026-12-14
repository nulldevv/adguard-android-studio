package lowered.Z1;

/** Z1.b$c */
public final class b$c {
    /** LZ1/b; */
    public Object e;

    /** <init>(LZ1/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.Z1.b$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.Z1.b$c) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z1.b$c) self).e;
                    i0 = api.Z1.b.f(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = api.Z1.b.c();
                    o1 = ((api.Z1.b$c) self).e;
                case 2:
                    try {
                        o2 = api.Z1.b.e(o1);
                        o2 = ((api.B6.a) o2).invoke();
                        o2 = bridge.Runtime.cast(o2, api.m0.i.class);
                        ((api.m0.i) o2).b();
                        i2 = 0;
                        o2 = null;
                        api.Z1.b.k(o1, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    o2 = "Failed to retire the migration receipt";
                    ((api.F2.n) o0).error(o2, o1);
                case 5:
                    o0 = ((api.Z1.b$c) self).e;
                    o1 = api.Z1.b.h(o0);
                    api.Z1.b.g(o0, o1);
                    return;
            }
        }
    }
}
