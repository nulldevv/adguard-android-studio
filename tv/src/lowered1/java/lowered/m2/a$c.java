package lowered.m2;

/** m2.a$c */
public final class a$c {
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;
    /** Lm2/a; */
    public Object i;

    /** <init>(Lkotlin/jvm/functions/Function1;Lm2/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.m2.a$c) self).e = arg1;
        ((api.m2.a$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.m2.a$c) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.m2.a$c) self).e;
                        o1 = ((api.m2.a$c) self).i;
                        o1 = ((api.m2.a) o1).b();
                        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.m2.a.g;
                    o1 = api.m2.a$b.a(o1);
                    o2 = "Error occurred while data processing";
                    ((api.F2.n) o1).error(o2, o0);
                case 3:
                    return;
            }
        }
    }
}
