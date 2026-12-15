package lowered.K2;

/** SearchAndSuggestionsAssistant.kt (K2.d$f) */
public final class SearchAndSuggestionsAssistant$f {
    /** LK2/d; */
    public Object e;
    public String i;

    /** <init>(LK2/d;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.K2.SearchAndSuggestionsAssistant$f) self).e = arg1;
        ((api.K2.SearchAndSuggestionsAssistant$f) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.K2.SearchAndSuggestionsAssistant$f) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.SearchAndSuggestionsAssistant$f) self).e;
                    o0 = ((api.K2.SearchAndSuggestionsAssistant) o0).getSync();
                    o1 = ((api.K2.SearchAndSuggestionsAssistant$f) self).e;
                    o2 = ((api.K2.SearchAndSuggestionsAssistant$f) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o3 = api.K2.SearchAndSuggestionsAssistant.b(o1);
                        i4 = 1;
                        ((api.O0.PrivateBrowserManager) o3).e7(i4);
                        if (o2 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.lang.CharSequence) o2).length();
                        if (i3 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        ((api.K2.SearchAndSuggestionsAssistant) o1).j(o2);
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    o1 = caughtError;
                    block = 8; continue;
                case 7:
                    bridge.Runtime.unlock(o0);
                    return;
                case 8:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
