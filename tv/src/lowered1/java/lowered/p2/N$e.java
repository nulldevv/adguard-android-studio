package lowered.p2;

/** p2.N$e */
public final class N$e {
    /** Lp2/N; */
    public Object e;
    /** Lp2/N$c; */
    public Object i;
    /** Lkotlin/jvm/internal/D; */
    public Object j;

    /** <init>(Lp2/N;Lp2/N$c;Lkotlin/jvm/internal/D;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.p2.N$e) self).e = arg1;
        ((api.p2.N$e) self).i = arg2;
        ((api.p2.N$e) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.p2.N$e) self).invoke();
        o0 = api.m6.E.a;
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
                    o0 = ((api.p2.N$e) self).e;
                    o1 = ((api.p2.N$e) self).j;
                    o2 = ((api.p2.N$e) self).i;
                    o3 = api.p2.N.c(o0);
                    ((api.p2.v) o3).b();
                    i3 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.internal.D) o1).e = i3;
                        o1 = api.p2.N.b(o0);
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
                        o1 = ((api.p2.N$c) o2).b();
                        if (o1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        o5 = api.p2.N.d(o0);
                        if (o5 != o1) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i5 = ((api.p2.N$b) o1).b();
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
                        api.p2.N.g(o0, o4);
                        o5 = ((api.p2.N$b) o1).a();
                        ((api.p2.N$c) o2).e(o5);
                        ((api.p2.N$b) o1).d(o4);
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
                        ((api.p2.N$c) o2).f(i3);
                        o1 = ((api.p2.N$c) o2).a();
                        ((api.p2.N$c) o2).e(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    o4 = o1;
                case 11:
                    o0 = api.p2.N.c(o0);
                    ((api.p2.v) o0).d();
                    if (o4 != null) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    o0 = ((api.p2.N$e) self).e;
                    o1 = ((api.p2.N$e) self).i;
                    api.p2.N.f(o0, o1, o4);
                    return;
                case 14:
                    o0 = api.p2.N.c(o0);
                    ((api.p2.v) o0).d();
                    throw (Throwable) o1;
            }
        }
    }
}
