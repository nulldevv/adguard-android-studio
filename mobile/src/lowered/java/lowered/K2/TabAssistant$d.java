package lowered.K2;

/** TabAssistant.kt (K2.g$d) */
public final class TabAssistant$d {
    /** LK2/g; */
    public Object e;
    public String i;

    /** <init>(LK2/g;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.K2.TabAssistant$d) self).e = arg1;
        ((api.K2.TabAssistant$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.K2.TabAssistant$d) self).invoke();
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
                    o0 = ((api.K2.TabAssistant$d) self).e;
                    o0 = ((api.K2.SearchAndSuggestionsAssistant) o0).getSync();
                    o1 = ((api.K2.TabAssistant$d) self).e;
                    o2 = ((api.K2.TabAssistant$d) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.K2.SearchAndSuggestionsAssistant) o1).f();
                        api.K2.TabAssistant.B(o1, o2);
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
