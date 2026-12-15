package lowered.com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt (com.adguard.android.ui.viewmodel.browser.BrowserViewModel$h) */
public final class BrowserViewModel$h {
    public String e;
    /** Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public Object i;

    /** <init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$h) self).e = arg1;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$h) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$h) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$h) self).e;
                    if (o0 != null) { block = 10; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$h) self).i;
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.n(o0);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$h) self).i;
                    o1 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.p(o1);
                    i2 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.s1.Tab.class);
                    i2 = ((api.s1.Tab) o2).getPendingDelete();
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 5; continue; }
                case 7:
                    i3 = i3 + 1;
                    if (i3 >= 0) { block = 5; continue; }
                case 8:
                    api.f7.q.v();
                    block = 5; continue;
                case 9:
                    ((api.K2.HomeTabAssistant) o0).v(i3);
                    block = 15; continue;
                case 10:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$h) self).i;
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.y(o0);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$h) self).e;
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.K2.TabAssistant.class);
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.K2.TabAssistant) o0).D();
                    o0 = api.e7.Unit.a;
                    block = 13; continue;
                case 12:
                    i0 = 0;
                    o0 = null;
                case 13:
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$h) self).e;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot find assistant for session ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = " to cancel search for";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1);
                case 15:
                    return;
            }
        }
    }
}
