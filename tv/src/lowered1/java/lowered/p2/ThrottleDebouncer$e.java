package lowered.p2;

/** ThrottleDebouncer.kt (p2.N$e) */
public final class ThrottleDebouncer$e {
    /** Lp2/N; */
    public Object e;
    /** Lp2/N$c; */
    public Object i;
    /** Lkotlin/jvm/internal/D; */
    public Object j;

    /** <init>(Lp2/N;Lp2/N$c;Lkotlin/jvm/internal/D;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.p2.ThrottleDebouncer$e) self).e = arg1;
        ((api.p2.ThrottleDebouncer$e) self).i = arg2;
        ((api.p2.ThrottleDebouncer$e) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.p2.ThrottleDebouncer$e) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.ThrottleDebouncer$e) self).e;
                    o1 = ((api.p2.ThrottleDebouncer$e) self).j;
                    o2 = ((api.p2.ThrottleDebouncer$e) self).i;
                    o3 = api.p2.ThrottleDebouncer.c(o0);
                    ((api.p2.Lock) o3).b();
                    i3 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.internal.Ref$D) o1).e = i3;
                        o1 = api.p2.ThrottleDebouncer.b(o0);
                        i4 = 0;
                        o4 = null;
                        if (o1 == o2) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.p2.ThrottleDebouncer$c) o2).getInput();
                        if (o1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o5 = api.p2.ThrottleDebouncer.d(o0);
                        if (o5 != o1) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i5 = ((api.p2.ThrottleDebouncer$b) o1).b();
                        if (i5 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        api.p2.ThrottleDebouncer.g(o0, o4);
                        o5 = ((api.p2.ThrottleDebouncer$b) o1).a();
                        ((api.p2.ThrottleDebouncer$c) o2).setBlock(o5);
                        ((api.p2.ThrottleDebouncer$b) o1).d(o4);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        ((api.p2.ThrottleDebouncer$c) o2).setStarted(i3);
                        o1 = ((api.p2.ThrottleDebouncer$c) o2).getBlock();
                        ((api.p2.ThrottleDebouncer$c) o2).setBlock(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    o4 = o1;
                case 11:
                    o0 = api.p2.ThrottleDebouncer.c(o0);
                    ((api.p2.Lock) o0).d();
                    if (o4 != null) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    o0 = ((api.p2.ThrottleDebouncer$e) self).e;
                    o1 = ((api.p2.ThrottleDebouncer$e) self).i;
                    api.p2.ThrottleDebouncer.f(o0, o1, o4);
                    return;
                case 14:
                    o0 = api.p2.ThrottleDebouncer.c(o0);
                    ((api.p2.Lock) o0).d();
                    throw (Throwable) o1;
            }
        }
    }
}
