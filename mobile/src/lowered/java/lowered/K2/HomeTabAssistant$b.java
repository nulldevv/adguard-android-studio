package lowered.K2;

/** HomeTabAssistant.kt (K2.c$b) */
public final class HomeTabAssistant$b {
    /** LK2/c; */
    public Object e;
    public int i;

    /** <init>(LK2/c;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.K2.HomeTabAssistant$b) self).e = arg1;
        ((api.K2.HomeTabAssistant$b) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.K2.HomeTabAssistant$b) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.HomeTabAssistant$b) self).e;
                    o0 = ((api.K2.SearchAndSuggestionsAssistant) o0).getSync();
                    o1 = ((api.K2.HomeTabAssistant$b) self).e;
                    i2 = ((api.K2.HomeTabAssistant$b) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.K2.SearchAndSuggestionsAssistant) o1).f();
                        o3 = api.g5.Navigation.a;
                        o4 = api.K2.HomeTabAssistant.t(o1);
                        i3 = ((api.g5.Navigation) o3).g(o4);
                        i4 = 0;
                        o4 = null;
                        i5 = 1;
                        if (i3 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o3 = api.K2.HomeTabAssistant.u(o1);
                        i3 = ((api.O0.PrivateBrowserManager) o3).o0();
                        if (i3 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = api.K2.HomeTabAssistant.u(o1);
                        i3 = ((api.O0.PrivateBrowserManager) o3).v3();
                        i6 = 3;
                        if (i3 != i6) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        i4 = i5;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o3 = api.K2.HomeTabAssistant.u(o1);
                        i3 = ((api.O0.PrivateBrowserManager) o3).S1();
                        i3 = i3 ^ i5;
                        o5 = api.K2.HomeTabAssistant.u(o1);
                        i5 = ((api.O0.PrivateBrowserManager) o5).A2();
                        if (i2 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o2 = api.K2.HomeTabAssistant.r(o1);
                        o6 = api.K2.BrowserHomeConfiguration$a$b.$allocate();
                        ((api.K2.BrowserHomeConfiguration$a$b) o6).$init(i4, i3, i5);
                        ((api.C5.OptionalHolder) o2).e(o6);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o5 = api.K2.HomeTabAssistant.r(o1);
                        o6 = api.K2.BrowserHomeConfiguration$a$a.$allocate();
                        ((api.K2.BrowserHomeConfiguration$a$a) o6).$init(i4, i2, i3);
                        ((api.C5.OptionalHolder) o5).e(o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o2 = api.K2.HomeTabAssistant.s(o1);
                        o1 = api.K2.HomeTabAssistant.r(o1);
                        ((api.androidx.lifecycle.MutableLiveData) o2).postValue(o1);
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(o0);
                    return;
                case 11:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
