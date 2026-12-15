package lowered.com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt (com.adguard.android.ui.viewmodel.browser.BrowserViewModel$H) */
public final class BrowserViewModel$H {
    /** Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$H) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$H) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$H) self).e;
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.n(o0);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$H) self).e;
                    o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.p(o1);
                    i2 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.s1.Tab.class);
                    i2 = ((api.s1.Tab) o2).getPendingDelete();
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    i3 = i3 + 1;
                    if (i3 >= 0) { block = 4; continue; }
                case 7:
                    api.f7.q.v();
                    block = 4; continue;
                case 8:
                    ((api.K2.HomeTabAssistant) o0).v(i3);
                    return;
            }
        }
    }
}
