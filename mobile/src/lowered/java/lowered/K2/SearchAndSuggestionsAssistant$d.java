package lowered.K2;

/** SearchAndSuggestionsAssistant.kt (K2.d$d) */
public final class SearchAndSuggestionsAssistant$d {
    /** LK2/d; */
    public Object e;

    /** <init>(LK2/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.K2.SearchAndSuggestionsAssistant$d) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.K2.SearchAndSuggestionsAssistant$d) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.SearchAndSuggestionsAssistant$d) self).e;
                    o0 = ((api.K2.SearchAndSuggestionsAssistant) o0).getSync();
                    o1 = ((api.K2.SearchAndSuggestionsAssistant$d) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.K2.SearchAndSuggestionsAssistant.b(o1);
                        i2 = 1;
                        ((api.O0.PrivateBrowserManager) o1).v8(i2);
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
