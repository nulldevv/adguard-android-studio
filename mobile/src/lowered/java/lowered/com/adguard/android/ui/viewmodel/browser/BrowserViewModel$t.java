package lowered.com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt (com.adguard.android.ui.viewmodel.browser.BrowserViewModel$t) */
public final class BrowserViewModel$t {
    /** Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$t) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$t) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                    o1 = "Request \'remove all sessions and close proxy filter in onCleared\' received";
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$t) self).e;
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.y(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Map) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$t) self).e;
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.N(o0, o2);
                    block = 4; continue;
                case 6:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$t) self).e;
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.u(o0);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    api.x3.CloseableExtensions.a(o0);
                case 8:
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                    o1 = "Request \'remove all sessions and close proxy filter in onCleared\' processed";
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    return;
            }
        }
    }
}
