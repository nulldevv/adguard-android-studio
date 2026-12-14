package lowered.o2;

/** o2.c0$c$a */
public final class c0$c$a {
    /** Lt7/a; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object i;

    /** <init>(Lt7/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.o2.c0$c$a) self).e = arg1;
        ((api.o2.c0$c$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.c0$c$a) self).invoke();
        o0 = api.e7.E.a;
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
                        o0 = ((api.o2.c0$c$a) self).e;
                        o0 = ((api.t7.a) o0).invoke();
                        o0 = bridge.Runtime.cast(o0, api.o2.N0.class);
                        o1 = ((api.o2.c0$c$a) self).i;
                        ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.o2.c0$c$a) self).i;
                    o2 = api.o2.N0$e.$allocate();
                    ((api.o2.N0$e) o2).$init(o0);
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                case 3:
                    return;
            }
        }
    }
}
