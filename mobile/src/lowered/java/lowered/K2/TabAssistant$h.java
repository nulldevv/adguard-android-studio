package lowered.K2;

/** TabAssistant.kt (K2.g$h) */
public final class TabAssistant$h {
    /** LK2/g; */
    public Object e;

    /** <init>(LK2/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.K2.TabAssistant$h) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.K2.TabAssistant$h) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.TabAssistant$h) self).e;
                    o0 = ((api.K2.SearchAndSuggestionsAssistant) o0).getSync();
                    o1 = ((api.K2.TabAssistant$h) self).e;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o2 = api.K2.TabAssistant.s(o1);
                        o3 = api.K2.TabConfiguration$e.a;
                        ((api.C5.OptionalHolder) o2).e(o3);
                        o2 = ((api.K2.TabAssistant) o1).getConfigurationLiveData();
                        o1 = api.K2.TabAssistant.s(o1);
                        ((api.androidx.lifecycle.MutableLiveData) o2).postValue(o1);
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
