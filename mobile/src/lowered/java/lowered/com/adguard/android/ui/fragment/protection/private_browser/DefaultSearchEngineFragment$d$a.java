package lowered.com.adguard.android.ui.fragment.protection.private_browser;

/** DefaultSearchEngineFragment.kt (com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$d$a) */
public final class DefaultSearchEngineFragment$d$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$d$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$d$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$d$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$d$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.DefaultSearchEngineViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.I2.DefaultSearchEngineViewModel$a) o0).a();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$d$a) self).i;
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.android.model.private_browser.SearchEngine.class);
                    o4 = api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a.$allocate();
                    o5 = api.C5.Holder.$allocate();
                    o6 = ((api.I2.DefaultSearchEngineViewModel$a) o0).b();
                    if (o3 != o6) { block = 6; continue; }
                case 5:
                    i6 = 1;
                    block = 7; continue;
                case 6:
                    i6 = 0;
                    o6 = null;
                case 7:
                    o6 = api.java.lang.Boolean.valueOf(i6);
                    ((api.C5.Holder) o5).$init(o6);
                    ((api.com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a) o4).$init(o2, o3, o5);
                    ((api.java.util.List) arg1).add(o4);
                    block = 3; continue;
                case 8:
                    return;
            }
        }
    }
}
