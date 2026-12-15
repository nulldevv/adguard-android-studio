package lowered.p2;

/** ThrottleDebouncer.kt (p2.N$d) */
public final class ThrottleDebouncer$d {
    /** Lp2/N; */
    public Object e;
    /** Lp2/N$b; */
    public Object i;
    public boolean j;
    /** Lkotlin/jvm/internal/D; */
    public Object k;

    /** <init>(Lp2/N;Lp2/N$b;ZLkotlin/jvm/internal/D;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.p2.ThrottleDebouncer$d) self).e = arg1;
        ((api.p2.ThrottleDebouncer$d) self).i = arg2;
        ((api.p2.ThrottleDebouncer$d) self).j = arg3;
        ((api.p2.ThrottleDebouncer$d) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.p2.ThrottleDebouncer$d) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.ThrottleDebouncer$d) self).e;
                    o1 = ((api.p2.ThrottleDebouncer$d) self).k;
                    o2 = api.p2.ThrottleDebouncer.c(o0);
                    ((api.p2.Lock) o2).b();
                    i2 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.internal.Ref$D) o1).e = i2;
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = api.p2.ThrottleDebouncer.c(o0);
                    ((api.p2.Lock) o0).d();
                    o0 = ((api.p2.ThrottleDebouncer$d) self).e;
                    o1 = ((api.p2.ThrottleDebouncer$d) self).i;
                    i2 = ((api.p2.ThrottleDebouncer$d) self).j;
                    api.p2.ThrottleDebouncer.e(o0, o1, i2);
                    return;
                case 3:
                    o1 = caughtError;
                    o0 = api.p2.ThrottleDebouncer.c(o0);
                    ((api.p2.Lock) o0).d();
                    throw (Throwable) o1;
            }
        }
    }
}
