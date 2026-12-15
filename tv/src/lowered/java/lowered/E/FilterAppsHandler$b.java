package lowered.E;

/** FilterAppsHandler.kt (E.b$b) */
public final class FilterAppsHandler$b {
    /** LE/b; */
    public Object e;

    /** <init>(LE/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.E.FilterAppsHandler$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.E.FilterAppsHandler$b) self).invoke();
        o0 = api.m6.Unit.a;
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
                        o0 = ((api.E.FilterAppsHandler$b) self).e;
                        ((api.E.FilterAppsHandler) o0).e();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.E.FilterAppsHandler.a();
                    o2 = "Failed to reconcile filter apps";
                    ((api.F2.Logger) o1).error(o2, o0);
                case 3:
                    return;
            }
        }
    }
}
