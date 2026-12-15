package lowered.K2;

/** SearchAndSuggestionsAssistant.kt (K2.d$c) */
public final class SearchAndSuggestionsAssistant$c {
    /** LK2/d; */
    public Object e;
    public String i;

    /** <init>(LK2/d;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.K2.SearchAndSuggestionsAssistant$c) self).e = arg1;
        ((api.K2.SearchAndSuggestionsAssistant$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.K2.SearchAndSuggestionsAssistant$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.SearchAndSuggestionsAssistant$c) self).e;
                    o0 = ((api.K2.SearchAndSuggestionsAssistant) o0).getSync();
                    o1 = ((api.K2.SearchAndSuggestionsAssistant$c) self).e;
                    o2 = ((api.K2.SearchAndSuggestionsAssistant$c) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.K2.SearchAndSuggestionsAssistant) o1).l(o2);
                        o3 = api.K2.SearchAndSuggestionsAssistant.b(o1);
                        i3 = ((api.O0.PrivateBrowserManager) o3).f3();
                        if (i3 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        ((api.K2.SearchAndSuggestionsAssistant) o1).f();
                        if (o2 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i3 = ((api.java.lang.CharSequence) o2).length();
                        if (i3 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o3 = api.java.lang.Object.$allocate();
                        ((api.java.lang.Object) o3).$init();
                        api.K2.SearchAndSuggestionsAssistant.e(o1, o3);
                        o4 = api.K2.SearchAndSuggestionsAssistant.a(o1);
                        o5 = api.K2.SearchAndSuggestionsAssistant$c$a.$allocate();
                        ((api.K2.SearchAndSuggestionsAssistant$c$a) o5).$init(o1, o2, o3);
                        l2 = 300L;
                        o2 = ((api.m3.WorkExecutor$P) o4).a(l2, o5);
                        api.K2.SearchAndSuggestionsAssistant.d(o1, o2);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(o0);
                    return;
                case 9:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
