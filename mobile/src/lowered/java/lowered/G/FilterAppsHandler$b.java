package lowered.G;

/** FilterAppsHandler.kt (G.b$b) */
public final class FilterAppsHandler$b {
    /** LG/b; */
    public Object e;

    /** <init>(LG/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.G.FilterAppsHandler$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.G.FilterAppsHandler$b) self).invoke();
        o0 = api.e7.Unit.a;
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
                        o0 = ((api.G.FilterAppsHandler$b) self).e;
                        ((api.G.FilterAppsHandler) o0).e();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.G.FilterAppsHandler.a();
                    o2 = "Failed to reconcile filter apps";
                    ((api.C3.Logger) o1).error(o2, o0);
                case 3:
                    return;
            }
        }
    }
}
