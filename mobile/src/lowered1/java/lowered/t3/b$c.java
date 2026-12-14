package lowered.t3;

/** t3.b$c */
public final class b$c {
    /** Lt3/b; */
    public Object e;

    /** <init>(Lt3/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.t3.b$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.t3.b$c) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t3.b$c) self).e;
                    o0 = api.t3.b.g(o0);
                    i0 = ((api.t3.c) o0).i();
                    o1 = ((api.t3.b$c) self).e;
                    o1 = ((api.t3.b) o1).n();
                    i1 = ((api.t3.e) o1).isEnabled();
                    if (i0 != i1) { block = 5; continue; }
                case 1:
                    o1 = api.t3.b.f();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = "enabled";
                    block = 4; continue;
                case 3:
                    o0 = "disabled";
                case 4:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Sentry is already ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ". Do nothing";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).debug(o0);
                    block = 14; continue;
                case 5:
                    if (i0 == 0) { block = 10; continue; }
                case 6:
                    o0 = api.t3.b.f();
                    o1 = ((api.t3.b$c) self).e;
                case 7:
                    try {
                        api.t3.b.h(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 14; continue;
                case 9:
                    o1 = caughtError;
                    o2 = "Sentry can\'t be initialized";
                    ((api.C3.n) o0).error(o2, o1);
                    block = 14; continue;
                case 10:
                    o0 = api.t3.b.f();
                    o1 = ((api.t3.b$c) self).e;
                case 11:
                    try {
                        api.t3.b.d(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    o1 = caughtError;
                    o2 = "Sentry can\'t be closed";
                    ((api.C3.n) o0).error(o2, o1);
                case 14:
                    return;
            }
        }
    }
}
