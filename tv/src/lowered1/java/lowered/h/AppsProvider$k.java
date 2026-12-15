package lowered.h;

/** AppsProvider.kt (h.d$k) */
public final class AppsProvider$k {
    /** Lh/d; */
    public Object e;
    /** Ll1/d$b; */
    public Object i;

    /** <init>(Lh/d;Ll1/d$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.h.AppsProvider$k) self).e = arg1;
        ((api.h.AppsProvider$k) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.h.AppsProvider$k) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h.AppsProvider$k) self).e;
                    o0 = api.h.AppsProvider.c(o0);
                    o1 = ((api.h.AppsProvider$k) self).e;
                    o2 = ((api.h.AppsProvider$k) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o3 = api.h.AppsProvider.e();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    try {
                        o4 = api.h.AppsProvider.c(o1);
                        i4 = ((api.m2.CacheBox) o4).d();
                        if (i4 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.h.AppsProvider.e();
                        o2 = "No need to handle the package receiver event, the apps box is not yet requested";
                        ((api.F2.Logger) o1).debug(o2);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o4 = api.h.AppsProvider.c(o1);
                        o5 = api.h.AppsProvider$k$a.$allocate();
                        ((api.h.AppsProvider$k$a) o5).$init(o2, o1);
                        ((api.m2.CacheBox) o4).f(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    try {
                        o2 = "Error occurred while method running safe with sync";
                        ((api.F2.Logger) o3).error(o2, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(o0);
                    return;
                case 10:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
