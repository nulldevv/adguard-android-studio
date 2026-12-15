package lowered.com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt (com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o) */
public final class BrowserViewModel$o {
    public String e;
    /** Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public Object i;

    /** <init>(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o) self).e = arg1;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o) self).e;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Request \'close tab for session ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = " and provide opened tabs\' received";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o) self).i;
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.p(o0);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o) self).e;
                    i2 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    i2 = ((api.java.util.Collection) o0).isEmpty();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i2 = 0;
                    o2 = null;
                case 4:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.s1.Tab.class);
                    i5 = ((api.s1.Tab) o4).getPendingDelete();
                    if (i5 != 0) { block = 4; continue; }
                case 6:
                    o4 = ((api.s1.Tab) o4).getSessionId();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o1);
                    if (i4 != 0) { block = 4; continue; }
                case 7:
                    i2 = i2 + 1;
                    if (i2 >= 0) { block = 4; continue; }
                case 8:
                    api.f7.q.v();
                    block = 4; continue;
                case 9:
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o) self).i;
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o) self).e;
                    api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.C(o0, o1);
                    block = 12; continue;
                case 11:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o) self).i;
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o) self).e;
                    api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.D(o0, o1);
                case 12:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o) self).e;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = " and provide opened tabs\' processed";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    return;
            }
        }
    }
}
