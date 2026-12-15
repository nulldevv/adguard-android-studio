package lowered.R2;

/** Fallback.kt (R2.a$a) */
public final class Fallback$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.R2.Fallback$a) self).$init();
        return;
    }

    /** a()LR2/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.R2.Fallback.a();
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        o0 = api.R2.Fallback.a();
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o0 = api.R2.Fallback.$allocate();
                        i1 = 0;
                        o1 = null;
                        ((api.R2.Fallback) o0).$init(o1);
                        api.R2.Fallback.b(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                    block = 7; continue;
                case 6:
                    bridge.Runtime.unlock(self);
                    block = 8; continue;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
                case 8:
                    return o0;
            }
        }
    }
}
