package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** QuickActionsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$a) */
public final class QuickActionsFragment$j$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.QuickActionsViewModel$e.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$a) self).i;
                    o1 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.I(o1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.A2.TransitiveWarningHandler) o1).c();
                case 4:
                    o0 = ((api.I2.QuickActionsViewModel$e) o0).a();
                    o1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$a) self).i;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.I2.QuickActionsViewModel$f.class);
                    o4 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e.$allocate();
                    o5 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.F(o1);
                    o6 = ((api.I2.QuickActionsViewModel$f) o3).getPackageName();
                    o7 = ((api.I2.QuickActionsViewModel$f) o3).getColorStrategy();
                    o5 = api.X4.ViewColorStrategyExtensions.c(o5, o6, o7);
                    o6 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment.S(o1, o3);
                    ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e) o4).$init(o1, o3, o5, o6);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 5; continue;
                case 7:
                    ((api.java.util.List) arg1).addAll(o2);
                    return;
            }
        }
    }
}
