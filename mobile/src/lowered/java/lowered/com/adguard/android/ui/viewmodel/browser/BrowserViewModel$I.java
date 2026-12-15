package lowered.com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt (com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) */
public final class BrowserViewModel$I {
    /** Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public Object e;
    public String i;
    public String j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;
    /** Lv2/l; */
    public Object l;

    /** <init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).e = arg1;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).i = arg2;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).j = arg3;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).k = arg4;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).l = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i1 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).e;
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.r(o0);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).e;
                    o3 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.q(o1, o0);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).e;
                    o2 = ((api.K2.BrowserProtectionConfiguration) o0).e();
                    o0 = ((api.K2.BrowserProtectionConfiguration) o0).d();
                    o4 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.g(o1, o2, o0);
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).e;
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.y(o0);
                    o1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).i;
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.K2.TabAssistant.class);
                    if (o2 == null) { block = 10; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).e;
                    o0 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.p(o0);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i5 = 0;
                    o5 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.s1.Tab.class);
                    i1 = ((api.s1.Tab) o1).getPendingDelete();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 5; continue; }
                case 7:
                    i5 = i5 + 1;
                    if (i5 >= 0) { block = 5; continue; }
                case 8:
                    api.f7.q.v();
                    block = 5; continue;
                case 9:
                    o0 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).e;
                    i7 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.A(o0);
                    o6 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).j;
                    o8 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).k;
                    o9 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I) self).l;
                    ((api.K2.TabAssistant) o2).P(o3, o4, i5, o6, i7, o8, o9);
                case 10:
                    return;
            }
        }
    }
}
